# architecture.md

### [Baseline persistence cho service Spring Boot]
- **Ngày**: 2026-05-10
- **Task**: Config PostgreSQL + dependencies để bắt đầu dự án
- **Chi tiết**:
  Tối thiểu nên có: `spring-boot-starter-data-jpa` (ORM), PostgreSQL driver (runtime), `flyway-core` để quản lý migration (đảm bảo schema có thể reproduce), và `spring-boot-starter-validation` cho validate request/DTO. Đặt `ddl-auto=validate` để tránh Hibernate tự ý thay đổi schema.
- **File liên quan**: `upload-service/pom.xml`, `upload-service/src/main/resources/application.yaml`
