# University Exam Seat Allocation System

Full-stack project with:

- `backend/`: Spring Boot REST API
- `frontend/`: React + Vite UI

Default admin login:

- `admin / admin123`

CSV format:

```csv
usn,name,branch,year,subject
1CS101,Aarav Kumar,CSE,3,Operating Systems
1EC201,Diya Menon,ECE,3,Signals
```

Sample files:

- `sample-data/students.csv`
- `sample-data/rooms.csv`

Run backend:

1. Configure MySQL using `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` if needed
2. Run `mvn spring-boot:run` from `backend/`

Run frontend:

1. Run `npm install` from `frontend/`
2. Run `npm run dev`
