import type { MedicalRecord, PredictionResult, RecordType, SourceType, UserProfileData } from "@/lib/types"

export const API_BASE_URL = process.env.NEXT_PUBLIC_API_BASE_URL ?? "http://localhost:8080"

async function request<T>(path: string, options?: RequestInit): Promise<T> {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    ...options,
    headers: {
      "Content-Type": "application/json",
      ...(options?.headers || {}),
    },
  })

  if (!response.ok) {
    const text = await response.text()
    throw new Error(text || `Request failed: ${response.status}`)
  }

  if (response.status === 204) {
    return undefined as T
  }

  return response.json() as Promise<T>
}

interface BackendUser {
  userId: number
  email: string
  name: string
  gender?: "male" | "female" | ""
  phone?: string
  dateOfBirth?: string
  address?: string
  emergencyContact?: string
  medicalNotes?: string
  accessibilityMode?: "default" | "senior"
}

interface BackendMedicalRecord {
  recordId: number
  userId: number
  hospitalId?: number
  fileName?: string
  hospitalName?: string
  hospitalAddress?: string
  visitDate?: string
  department?: string
  diagnosisCode?: string
  bodyPart?: string
  treatmentDetail?: string
  vaccineName?: string
  dose?: number
  nextDueDate?: string
  dosage?: string
  duration?: string
  recordType: string
  sourceType: "MANUAL" | "OCR" | "API" | "WEARABLE"
  note?: string
  extractedText?: string
  predictionJson?: string
  createdAt: string
}

export interface HealthEntry {
  date: string
  steps: number
  calories: number
}

export interface HospitalResult {
  id: string
  name: string
  address: string
  distance: string
  phone: string
  rating: number
  type: "hospital" | "clinic" | "emergency"
  openNow: boolean
  hours: string
}

export function backendUserToProfile(user: BackendUser): UserProfileData {
  return {
    fullName: user.name || "",
    email: user.email || "",
    phone: user.phone || "",
    dateOfBirth: user.dateOfBirth || "",
    gender: user.gender || "",
    address: user.address || "",
    emergencyContact: user.emergencyContact || "",
    medicalNotes: user.medicalNotes || "",
    accessibilityMode: user.accessibilityMode || "default",
  }
}

function toBackendSource(source: SourceType): BackendMedicalRecord["sourceType"] {
  if (source === "ocr") return "OCR"
  if (source === "api") return "API"
  if (source === "smartwatch") return "WEARABLE"
  return "MANUAL"
}

function fromBackendSource(source: BackendMedicalRecord["sourceType"]): SourceType {
  if (source === "OCR") return "ocr"
  if (source === "API") return "api"
  if (source === "WEARABLE") return "smartwatch"
  return "manual"
}

export function backendRecordToMedicalRecord(record: BackendMedicalRecord): MedicalRecord {
  const createdAt = record.createdAt || new Date().toISOString()
  let prediction: PredictionResult | undefined

  if (record.predictionJson) {
    try {
      prediction = JSON.parse(record.predictionJson) as PredictionResult
    } catch {
      prediction = undefined
    }
  }

  return {
    id: String(record.recordId),
    record_id: String(record.recordId),
    user_id: String(record.userId),
    hospital_id: record.hospitalId ? String(record.hospitalId) : undefined,
    hospitalName: record.hospitalName,
    hospitalAddress: record.hospitalAddress,
    record_type: (record.recordType?.toLowerCase() || "treatment") as RecordType,
    source_type: fromBackendSource(record.sourceType),
    source: fromBackendSource(record.sourceType) === "ocr" ? "ocr" : "manual",
    note: record.note || "",
    created_at: createdAt,
    fileName: record.fileName || "Untitled record",
    fileType: fromBackendSource(record.sourceType) === "ocr" ? "image" : "manual",
    uploadDate: createdAt,
    extractedText: record.extractedText || record.note || "",
    department: record.department,
    diagnosisCode: record.diagnosisCode,
    visitDate: record.visitDate,
    treatment: record.bodyPart || record.treatmentDetail
      ? {
          treatment_id: String(record.recordId),
          record_id: String(record.recordId),
          body_part_id: record.bodyPart || "",
          diagnosis: record.diagnosisCode || "",
          treatment_detail: record.treatmentDetail || "",
          treatment_date: record.visitDate || "",
        }
      : undefined,
    vaccination: record.vaccineName
      ? {
          vaccination_id: String(record.recordId),
          record_id: String(record.recordId),
          vaccine_name: record.vaccineName,
          dose: record.dose || 1,
          next_due_date: record.nextDueDate,
          vaccination_date: record.visitDate || "",
        }
      : undefined,
    prescription: record.dosage || record.duration
      ? {
          prescription_id: String(record.recordId),
          treatment_id: String(record.recordId),
          dosage: record.dosage || "",
          duration: record.duration || "",
          issued_date: record.visitDate || "",
        }
      : undefined,
    prediction,
    recommendation: prediction
      ? {
          recommendation_id: String(record.recordId),
          prediction_id: prediction.prediction_id || String(record.recordId),
          content: prediction.recommendations.lifestyle.join(" / "),
          created_at: createdAt,
        }
      : undefined,
  }
}

export async function getProfile(userId: string) {
  return request<BackendUser>(`/api/users/${userId}`)
}

export async function updateProfile(userId: string, profile: UserProfileData) {
  return request<BackendUser>(`/api/users/${userId}`, {
    method: "PATCH",
    body: JSON.stringify({
      name: profile.fullName,
      phone: profile.phone,
      dateOfBirth: profile.dateOfBirth,
      gender: profile.gender,
      address: profile.address,
      emergencyContact: profile.emergencyContact,
      medicalNotes: profile.medicalNotes,
      accessibilityMode: profile.accessibilityMode,
    }),
  })
}

export async function requestPasswordReset(email: string) {
  return request<{ message: string }>("/api/users/password-reset", {
    method: "POST",
    body: JSON.stringify({ email }),
  })
}

export async function listMedicalRecords(userId: string) {
  const records = await request<BackendMedicalRecord[]>(`/api/medical_records/user/${userId}`)
  return records.map(backendRecordToMedicalRecord)
}

export async function createMedicalRecord(userId: string, record: Partial<MedicalRecord>) {
  const source = record.source_type || "manual"
  const response = await request<BackendMedicalRecord>("/api/medical_records", {
    method: "POST",
    body: JSON.stringify({
      userId: Number(userId),
      hospitalId: record.hospital_id ? Number(record.hospital_id) : undefined,
      fileName: record.fileName,
      hospitalName: record.hospitalName,
      hospitalAddress: record.hospitalAddress,
      visitDate: record.visitDate,
      department: record.department,
      diagnosisCode: record.diagnosisCode,
      bodyPart: record.treatment?.body_part_id,
      treatmentDetail: record.treatment?.treatment_detail,
      vaccineName: record.vaccination?.vaccine_name,
      dose: record.vaccination?.dose,
      nextDueDate: record.vaccination?.next_due_date,
      dosage: record.prescription?.dosage,
      duration: record.prescription?.duration,
      recordType: record.record_type || "treatment",
      sourceType: toBackendSource(source),
      note: record.note,
      extractedText: record.extractedText,
      predictionJson: record.prediction ? JSON.stringify(record.prediction) : undefined,
    }),
  })
  return backendRecordToMedicalRecord(response)
}

export async function deleteMedicalRecord(recordId: string) {
  await request<void>(`/api/medical_records/${recordId}`, { method: "DELETE" })
}

export async function updateMedicalRecordPrediction(recordId: string, prediction: PredictionResult) {
  const response = await request<BackendMedicalRecord>(`/api/medical_records/${recordId}/prediction`, {
    method: "PATCH",
    body: JSON.stringify({ predictionJson: JSON.stringify(prediction) }),
  })
  return backendRecordToMedicalRecord(response)
}

export async function simulateOcr(fileName: string) {
  return request<{ extractedText: string }>("/api/ocr/simulate", {
    method: "POST",
    body: JSON.stringify({ fileName }),
  })
}

export async function predictRecord(extractedText: string) {
  return request<PredictionResult>("/api/ai/predict", {
    method: "POST",
    body: JSON.stringify({ extractedText }),
  })
}

export async function listHealthEntries(userId: string) {
  return request<HealthEntry[]>(`/api/health-data/user/${userId}`)
}

export async function saveHealthEntry(userId: string, entry: HealthEntry) {
  return request<HealthEntry>("/api/health-data", {
    method: "POST",
    body: JSON.stringify({ userId: Number(userId), ...entry }),
  })
}

export async function searchHospitals(location: string) {
  return request<HospitalResult[]>(`/api/hospitals/search?location=${encodeURIComponent(location)}`)
}
