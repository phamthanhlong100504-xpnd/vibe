# patterns.md

### [Cấu hình DB qua biến môi trường]
- **Ngày**: 2026-05-10
- **Task**: Config PostgreSQL + dependencies để bắt đầu dự án
- **Chi tiết**:
  Dùng biến môi trường để tránh hardcode credentials trong `application.yaml`: `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASSWORD`. Đặt default hợp lý cho host/port/dbname; để trống default cho username/password để tránh chạy nhầm với credential cũ.
- **File liên quan**: `upload-service/src/main/resources/application.yaml`
