export const bodyData = {
  head: [
    { name: "Eyes", status: "monitoring", detail: "Mild eye dryness. Artificial tears and screen break guidance." },
    { name: "Nose", status: "normal", detail: "No active symptom. Routine ENT check completed." },
    { name: "Mouth", status: "follow_up", detail: "Dental scaling recommended. Follow-up in 6 months." },
    { name: "Brain", status: "recovered", detail: "Headache evaluation completed. MRI normal, symptoms improved." },
    { name: "Ears", status: "needs_test", detail: "Intermittent tinnitus reported. Hearing test recommended." },
    { name: "Throat", status: "medication", detail: "Sore throat treated with short-term medication." },
  ],

  chest: [
    { name: "Heart", status: "monitoring", detail: "Blood pressure elevated. ECG completed, daily BP monitoring advised." },
    { name: "Lungs", status: "normal", detail: "Chest X-ray normal. No respiratory symptoms." },
    { name: "Stomach", status: "medication", detail: "Gastritis medication prescribed for 10 days." },
    { name: "Kidney", status: "needs_test", detail: "Urinalysis follow-up recommended due to trace protein." },
    { name: "Pancreas", status: "normal", detail: "Blood sugar within normal range." },
    { name: "Liver", status: "monitoring", detail: "Slight liver enzyme elevation. Avoid alcohol and recheck labs." },
    { name: "Blood", status: "follow_up", detail: "Vitamin D low. Supplementation and lab recheck planned." },
    { name: "Small intestine", status: "none", detail: "No medical record" },
    { name: "Large intestine", status: "scheduled", detail: "Routine colon screening scheduled." },
  ],

  back: [
    { name: "Neck", status: "monitoring", detail: "Posture-related stiffness. Stretching and ergonomic guidance." },
    { name: "Shoulder", status: "recovered", detail: "Previous muscle strain improved after physical therapy." },
    { name: "Spine", status: "follow_up", detail: "Posture check and X-ray history. Follow-up if pain returns." },
    { name: "Lower back", status: "medication", detail: "Muscle pain treated with medication and stretching guidance." },
    { name: "Pelvis", status: "none", detail: "No medical record" },
  ],

  leg: [
    { name: "Leg", status: "normal", detail: "No swelling or circulation issue reported." },
    { name: "Calf", status: "monitoring", detail: "Exercise-related tightness. Hydration and stretching advised." },
    { name: "Thigh", status: "none", detail: "No medical record" },
    { name: "Knee", status: "treatment", detail: "X-ray normal. Physical therapy and rest recommended." },
    { name: "Ankle", status: "recovered", detail: "Past sprain recovered. Home balance exercise advised." },
    { name: "Toes", status: "needs_test", detail: "Numbness reported once. Check again if symptoms persist." },
  ],
} as const
