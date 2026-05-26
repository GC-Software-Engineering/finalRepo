"use client"

import { useState } from "react"
import { AlertCircle, AlertTriangle, Brain, CheckCircle, Dumbbell, FileText, Heart, Sparkles, Utensils } from "lucide-react"
import { toast } from "sonner"
import { predictRecord } from "@/lib/api"
import { cn } from "@/lib/utils"
import type { MedicalRecord, PredictionResult } from "@/lib/types"
import { Badge } from "@/components/ui/badge"
import { Button } from "@/components/ui/button"
import { Card, CardContent, CardDescription, CardHeader, CardTitle } from "@/components/ui/card"
import { Select, SelectContent, SelectItem, SelectTrigger, SelectValue } from "@/components/ui/select"
import { Separator } from "@/components/ui/separator"

interface RecordPredictionProps {
  records: MedicalRecord[]
  selectedRecord: MedicalRecord | null
  onSelectRecord: (record: MedicalRecord | null) => void
  onPredictionComplete: (recordId: string, prediction: PredictionResult) => void
}

const riskColors = {
  low: "bg-green-100 text-green-800 border-green-200",
  medium: "bg-yellow-100 text-yellow-800 border-yellow-200",
  high: "bg-red-100 text-red-800 border-red-200",
}

const riskIcons = {
  low: CheckCircle,
  medium: AlertCircle,
  high: AlertTriangle,
}

export function RecordPrediction({ records, selectedRecord, onSelectRecord, onPredictionComplete }: RecordPredictionProps) {
  const [isAnalyzing, setIsAnalyzing] = useState(false)

  const handleAnalyze = async () => {
    if (!selectedRecord) return

    setIsAnalyzing(true)
    try {
      const prediction = await predictRecord(selectedRecord.extractedText)
      onPredictionComplete(selectedRecord.id, { ...prediction, analyzedAt: new Date().toISOString() })
      toast.success("AI analysis complete")
    } catch (error) {
      toast.error(error instanceof Error ? error.message : "AI analysis failed")
    } finally {
      setIsAnalyzing(false)
    }
  }

  return (
    <div className="flex flex-col gap-6">
      <Card>
        <CardHeader>
          <CardTitle className="flex items-center gap-2">
            <Brain className="h-5 w-5 text-primary" />
            AI Health Prediction
          </CardTitle>
          <CardDescription>Select a medical record to analyze through the backend AI endpoint</CardDescription>
        </CardHeader>
        <CardContent className="flex flex-col gap-4">
          <div className="flex flex-col gap-2">
            <label className="text-sm font-medium">Select Medical Record</label>
            <Select
              value={selectedRecord?.id || ""}
              onValueChange={(value) => onSelectRecord(records.find((record) => record.id === value) || null)}
            >
              <SelectTrigger>
                <SelectValue placeholder="Choose a record to analyze" />
              </SelectTrigger>
              <SelectContent>
                {records.map((record) => (
                  <SelectItem key={record.id} value={record.id}>
                    <span className="flex items-center gap-2">
                      <FileText className="h-4 w-4" />
                      {record.fileName}
                      {record.prediction ? <Badge variant="secondary" className="ml-2">Analyzed</Badge> : null}
                    </span>
                  </SelectItem>
                ))}
              </SelectContent>
            </Select>
          </div>

          {selectedRecord ? (
            <div className="rounded-lg bg-muted p-4">
              <h4 className="mb-2 font-medium">Extracted Text Preview</h4>
              <p className="text-sm text-muted-foreground">{selectedRecord.extractedText}</p>
            </div>
          ) : null}

          <Button onClick={handleAnalyze} disabled={!selectedRecord || isAnalyzing} className="w-full">
            {isAnalyzing ? (
              <>
                <Sparkles className="mr-2 h-4 w-4 animate-pulse" />
                Analyzing...
              </>
            ) : (
              <>
                <Brain className="mr-2 h-4 w-4" />
                {selectedRecord?.prediction ? "Re-analyze Record" : "Analyze Record"}
              </>
            )}
          </Button>
        </CardContent>
      </Card>

      {selectedRecord?.prediction ? (
        <>
          <Card>
            <CardHeader>
              <CardTitle>Possible Health Conditions</CardTitle>
              <CardDescription>Based on backend AI analysis of your medical record</CardDescription>
            </CardHeader>
            <CardContent className="flex flex-col gap-4">
              {selectedRecord.prediction.diseases.map((disease, index) => {
                const RiskIcon = riskIcons[disease.riskLevel]
                return (
                  <div key={index} className={cn("rounded-lg border p-4", riskColors[disease.riskLevel])}>
                    <div className="flex items-start gap-3">
                      <RiskIcon className="mt-0.5 h-5 w-5" />
                      <div className="flex-1">
                        <div className="mb-1 flex items-center gap-2">
                          <h4 className="font-semibold">{disease.name}</h4>
                          <Badge variant="outline" className={cn("capitalize", riskColors[disease.riskLevel])}>
                            {disease.riskLevel} Risk
                          </Badge>
                        </div>
                        <p className="text-sm">{disease.explanation}</p>
                      </div>
                    </div>
                  </div>
                )
              })}
            </CardContent>
          </Card>

          <Card>
            <CardHeader>
              <CardTitle>Health Recommendations</CardTitle>
              <CardDescription>Personalized suggestions based on your analysis</CardDescription>
            </CardHeader>
            <CardContent className="flex flex-col gap-6">
              <RecommendationList icon={Utensils} title="Diet Suggestions" items={selectedRecord.prediction.recommendations.diet} color="green" />
              <Separator />
              <RecommendationList icon={Dumbbell} title="Exercise Suggestions" items={selectedRecord.prediction.recommendations.exercise} color="blue" />
              <Separator />
              <RecommendationList icon={Heart} title="Lifestyle Advice" items={selectedRecord.prediction.recommendations.lifestyle} color="purple" />
            </CardContent>
          </Card>

          <Card className="border-yellow-200 bg-yellow-50">
            <CardContent className="py-4">
              <div className="flex items-start gap-3">
                <AlertTriangle className="mt-0.5 h-5 w-5 text-yellow-600" />
                <div>
                  <h4 className="font-medium text-yellow-800">Important Disclaimer</h4>
                  <p className="mt-1 text-sm text-yellow-700">
                    This AI analysis is for informational purposes only. Please consult with a qualified healthcare professional for diagnosis and treatment.
                  </p>
                </div>
              </div>
            </CardContent>
          </Card>
        </>
      ) : null}

      {!selectedRecord && records.length > 0 ? (
        <Card>
          <CardContent className="py-12 text-center">
            <Brain className="mx-auto mb-4 h-12 w-12 text-muted-foreground" />
            <p className="text-muted-foreground">Select a medical record above to start AI analysis</p>
          </CardContent>
        </Card>
      ) : null}

      {records.length === 0 ? (
        <Card>
          <CardContent className="py-12 text-center">
            <FileText className="mx-auto mb-4 h-12 w-12 text-muted-foreground" />
            <p className="mb-4 text-muted-foreground">Upload a medical record first to use AI prediction</p>
            <Button variant="outline" asChild>
              <a href="/records">Go to Records</a>
            </Button>
          </CardContent>
        </Card>
      ) : null}
    </div>
  )
}

function RecommendationList({ icon: Icon, title, items, color }: { icon: typeof Utensils; title: string; items: string[]; color: "green" | "blue" | "purple" }) {
  const colors = {
    green: "bg-green-100 text-green-600",
    blue: "bg-blue-100 text-blue-600",
    purple: "bg-purple-100 text-purple-600",
  }

  return (
    <div>
      <div className="mb-3 flex items-center gap-2">
        <div className={cn("rounded-lg p-2", colors[color])}>
          <Icon className="h-5 w-5" />
        </div>
        <h4 className="font-semibold">{title}</h4>
      </div>
      <ul className="ml-11 space-y-2">
        {items.map((item, index) => (
          <li key={index} className="flex items-start gap-2 text-sm text-muted-foreground">
            <span>-</span>
            {item}
          </li>
        ))}
      </ul>
    </div>
  )
}
