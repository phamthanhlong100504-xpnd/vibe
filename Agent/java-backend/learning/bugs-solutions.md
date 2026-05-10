# bugs-solutions.md

### [Lỗi kết nối DB do thiếu driver]
- **Ngày**: 2026-05-10
- **Task**: Config PostgreSQL + dependencies để bắt đầu dự án
- **Chi tiết**:
  Nếu app báo không tạo được `DataSource` hoặc không tìm thấy driver: đảm bảo đã thêm dependency `org.postgresql:postgresql` với scope `runtime` và `driver-class-name` là `org.postgresql.Driver`.
- **File liên quan**: `upload-service/pom.xml`, `upload-service/src/main/resources/application.yaml`
