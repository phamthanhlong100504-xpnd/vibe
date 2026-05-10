<!-- # AGENTIC WORKFLOW: XÂY DỰNG TÍNH NĂNG HOÀN CHỈNH

---
## Pha 1: BRAINSTORM (Bắt buộc)

Trước khi code bất kỳ thứ gì, AI **PHẢI** thực hiện quy trình brainstorming.

### Bước 1.1: Load Learnings liên quan

1. Đọc tất cả file trong `Agent/java-backend/learning/`:
   - `patterns.md` - Coding patterns & conventions (Ví dụ: DDD, Constructor Injection).
   - `architecture.md` - Quyết định kiến trúc (Ví dụ: Microservices, Kafka).
   - `bugs-solutions.md` - Bugs đã gặp & cách fix (Ví dụ: N+1 Query, LazyInitializationException).
   - `howto.md` - Quy trình/bước thực hiện.
2. Xác định các learnings liên quan đến task hiện tại.
3. Tóm tắt ngắn: "Đã load X learnings liên quan đến task này: [danh sách ngắn]".

### Bước 1.2: Gọi Brainstorming Skill

 Mở và đọc file skill brainstorming tại `Agent/java-backend/skill/brainstorming/skill.md`.

Tuân thủ **toàn bộ** quy trình brainstorming skill:

1. **Understand Context**: Đọc các file liên quan trong project (Controller, Service, Repository), hiểu trạng thái hiện tại.
2. **Ask Questions**: Hỏi 1 câu/lần, ưu tiên multiple-choice, cho đến khi hiểu rõ yêu cầu.
3. **Non-Functional Requirements**: Làm rõ performance, scale, security (JWT, CORS) nếu relevant.
4. **Understanding Lock**: Tổng hợp 5-7 bullet points, liệt kê assumptions, hỏi xác nhận.
   - **KHÔNG được tiếp tục nếu chưa có xác nhận.**
5. **Design Approaches**: Đề xuất 2-3 phương án, nêu trade-offs (Ví dụ: REST vs gRPC, Polling vs Webhook).
6. **Present Design**: Trình bày thiết kế chi tiết theo từng phần nhỏ (200-300 từ), hỏi xác nhận sau mỗi phần.
7. **Decision Log**: Ghi lại mọi quyết định đã thống nhất.

### Gate: Không được chuyển sang Pha 2 nếu chưa hoàn thành Understanding Lock và chưa có design được xác nhận.

---

## Pha 2: EXECUTE

### Bước 2.1: Tạo Task Checklist

Dựa trên design đã được xác nhận ở Pha 1, tạo checklist chi tiết:

- [ ] Task 1: Tạo JPA Entity và Repository.
- [ ] Task 2: Cấu hình Request/Response DTO và Mapper.
- [ ] Task 3: Viết logic tại Application Service.
- [ ] Task 4: Mở REST API Endpoint tại Controller.

### Bước 2.2: Thực thi từng bước

Với mỗi task trong checklist:

1. Đánh dấu `[/]` khi bắt đầu.
2. Thực hiện context audit theo quy trình:
   - Context Scan -> Variable & State Tracing -> Function & Dependency Check -> Impact Verification
3. Viết code theo đúng conventions của project (Ưu tiên: Clean Architecture, SOLID).
4. Đánh dấu `[x]` khi hoàn thành.

### Bước 2.3: Verify (Spring Boot Standard)

Sau khi hoàn thành tất cả tasks, sử dụng Skill Command Line để chạy:

1. Kiểm tra biên dịch (Build check): `./mvnw clean compile` (hoặc `mvn clean compile`).
2. Nếu có test (Unit Test/Integration Test): `./mvnw test` (hoặc `mvn test`).
3. Đọc log kết quả. Nếu có lỗi (Compilation Error, Test Failed) -> quay lại Bước 2.2 để fix.

### Gate: Không được chuyển sang Pha 3 nếu build/test còn lỗi.

---

## Pha 3: SAVE LEARNINGS (Bán tự động)

### Bước 3.1: Hỏi xác nhận

Sau khi task hoàn thành và verify thành công, AI **PHẢI** hỏi:

> "Task hoàn thành. Bạn có muốn lưu learnings từ task này không? (Có/Không)"

- Nếu **Không** -> Kết thúc workflow.
- Nếu **Có** -> Tiếp tục Bước 3.2.

### Bước 3.2: Trích xuất Learnings

AI phân tích toàn bộ conversation trong task này và trích xuất thông tin có giá trị tái sử dụng, phân loại vào các nhóm:

| File | Loại nội dung | Ví dụ (Spring Boot) |
|---|---|---|
| `patterns.md` | Coding patterns, conventions | "Luôn dùng @RequiredArgsConstructor cho Service class" |
| `architecture.md` | Quyết định kiến trúc | "Dùng Outbox Pattern cho giao tiếp Kafka để tránh mất message" |
| `bugs-solutions.md` | Lỗi đã gặp, root cause, cách fix | "Lỗi JPA N+1 Query -> Fix bằng cách thêm @EntityGraph vào method Repository" |
| `howto.md` | Quy trình step-by-step | "Cách thêm Custom Validator: 1. Tạo annotation... 2. Tạo class implement ConstraintValidator..." |

### Bước 3.3: Ghi vào file

- **Luôn dùng append mode** - KHÔNG BAO GIỜ ghi đè nội dung cũ.
- Mỗi entry theo format chuẩn:

### [Tiêu đề ngắn gọn]
- **Ngày**: YYYY-MM-DD
- **Task**: [Mô tả task gốc]
- **Chi tiết**:
  [Nội dung learning - ngắn gọn, tập trung vào giá trị tái sử dụng]
- **File liên quan**: `path/to/file1.java`, `path/to/file2.java`

- Mỗi entry tối đa **150 từ** - chỉ giữ những gì thực sự cần thiết.
- Báo kết quả: "Đã lưu X entries vào: [danh sách file]".

---
## Kết thúc Workflow -->
