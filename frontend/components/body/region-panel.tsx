import { bodyData } from "./body-data"

const regionTitle: Record<string, string> = {
  head: "Head",
  chest: "Chest",
  back: "Back",
  leg: "Leg",
}

const statusMeta: Record<string, { label: string; className: string }> = {
  treatment: { label: "Treatment", className: "bg-red-100 text-red-700" },
  medication: { label: "Medication", className: "bg-orange-100 text-orange-700" },
  monitoring: { label: "Monitoring", className: "bg-yellow-100 text-yellow-800" },
  follow_up: { label: "Follow-up", className: "bg-blue-100 text-blue-700" },
  needs_test: { label: "Needs test", className: "bg-purple-100 text-purple-700" },
  scheduled: { label: "Scheduled", className: "bg-cyan-100 text-cyan-700" },
  recovered: { label: "Recovered", className: "bg-green-100 text-green-700" },
  normal: { label: "Normal", className: "bg-emerald-100 text-emerald-700" },
  none: { label: "No record", className: "bg-slate-100 text-slate-600" },
}

export default function RegionPanel({ region }: { region: string }) {
  if (!region) {
    return <div className="p-6 text-slate-400">Select a body region</div>
  }

  const organs = bodyData[region as keyof typeof bodyData] || []

  return (
    <div className="p-6">
      <div className="mb-5">
        <div className="inline-flex rounded-full bg-cyan-50 px-3 py-1 text-xs font-medium text-cyan-700">
          Selected Region
        </div>
        <h2 className="mt-3 text-2xl font-bold text-slate-800">
          {regionTitle[region] || region}
        </h2>
        <p className="mt-1 text-sm text-slate-500">
          Related organs and treatment history
        </p>
      </div>

      <div className="space-y-3 max-h-[70vh] overflow-y-auto pr-1">
        {organs.map((o, i) => {
          const meta = statusMeta[o.status] || statusMeta.none

          return (
            <div
              key={i}
              className="rounded-2xl border border-slate-200 bg-white p-4 shadow-sm transition-all hover:-translate-y-0.5 hover:shadow-md"
            >
              <div className="flex items-start justify-between gap-3">
                <div>
                  <h3 className="text-base font-semibold text-slate-800">
                    {o.name}
                  </h3>
                  <p className="mt-2 text-sm leading-6 text-slate-500">
                    {o.detail}
                  </p>
                </div>

                <span
                  className={`shrink-0 rounded-full px-3 py-1 text-xs font-medium ${meta.className}`}
                >
                  {meta.label}
                </span>
              </div>
            </div>
          )
        })}
      </div>
    </div>
  )
}
