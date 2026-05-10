# howto.md

### [Cách set DB env để chạy local]
- **Ngày**: 2026-05-10
- **Task**: Config PostgreSQL + dependencies để bắt đầu dự án
- **Chi tiết**:
  PowerShell (session hiện tại):
  ` $env:DB_HOST='localhost'`
  ` $env:DB_PORT='5434'`
  ` $env:DB_NAME='postgres'` (hoặc `account-db`, `payment-db`, ...)
  ` $env:DB_USER='your_user'`
  ` $env:DB_PASSWORD='your_password'`
  Sau đó chạy: `./mvnw spring-boot:run`.
- **File liên quan**: `upload-service/src/main/resources/application.yaml`
