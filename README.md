# Healthcare Monorepo

프론트엔드와 백엔드를 한 저장소에서 관리하기 위한 통합 프로젝트입니다.

## Structure

```text
healthcare-monorepo/
  frontend/  # Next.js frontend, based on front-main
  backend/   # Spring Boot backend, based on back_health
```

## Selected Repositories

- `frontend/`: `front-main` 기준
- `backend/`: `back_health` 기준

`front`는 `front-main`보다 오래된 프론트 후보이고, `back`은 `back_health`보다 기능이 적은 백엔드 후보입니다. `backend`는 별도 도메인/데모 데이터 구현이 있어 참고용으로만 분류했습니다.

## Run Frontend

```bash
cd frontend
copy .env.local.example .env.local
npm install
npm run dev
```

기본 주소는 `http://localhost:3000`입니다.

## Run Backend

PostgreSQL에 아래 DB 접속 정보가 필요합니다.

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/healthcare
spring.datasource.username=health
spring.datasource.password=1234
```

실행:

```bash
cd backend
.\gradlew.bat bootRun
```

기본 API 주소는 `http://localhost:8080`입니다.

PostgreSQL 없이 빠르게 테스트할 때는 H2 인메모리 DB를 쓰는 local 프로필로 실행합니다.

```bash
cd backend
.\gradlew.bat bootRun --args="--spring.profiles.active=local"
```

## Main API Used By Frontend

- `POST /api/users/signup`
- `POST /api/users/login`
- `GET /api/users/{userId}`
- `PATCH /api/users/{userId}`
- `POST /api/users/password-reset`
- `POST /api/medical_records`
- `GET /api/medical_records/user/{userId}`
- `DELETE /api/medical_records/{recordId}`
- `PATCH /api/medical_records/{recordId}/prediction`
- `GET /api/health-data/user/{userId}`
- `POST /api/health-data`
- `POST /api/ocr/simulate`
- `POST /api/ai/predict`
- `GET /api/hospitals/search?location={location}`
