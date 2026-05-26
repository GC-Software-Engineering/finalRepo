# Merge Notes

## Decision

| Source repo | Decision | Reason |
| --- | --- | --- |
| `front-main` | Use as `frontend/` | Latest frontend candidate with auth API integration and all current pages |
| `front` | Do not merge | Nearly the same app, but older auth/package state than `front-main` |
| `back_health` | Use as `backend/` | Superset of `back`; includes user auth and medical record APIs |
| `back` | Do not merge | Older backend with only user-related code |
| `backend` | Keep as reference only | Separate domain/demo implementation, not directly wired to current frontend |

## Notes

- Nested `.git` folders were intentionally not copied into the monorepo.
- Frontend API base URL was changed from a hard-coded URL to `NEXT_PUBLIC_API_BASE_URL`.
- The original cloned repositories are still present one level above this folder for comparison.
