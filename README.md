# ĐỒ ÁN MÔN HỌC: PHÁT TRIỂN ỨNG DỤNG DI ĐỘNG

**TRƯỜNG ĐẠI HỌC THỦ DẦU MỘT — VIỆN CÔNG NGHỆ SỐ**  
**TÊN ĐỀ TÀI:** XÂY DỰNG ỨNG DỤNG ANDROID QUẢN LÝ NHÀ TRỌ (ROOMZY)  
- **Giảng viên hướng dẫn:** ThS. Nguyễn Kim Duy  
- **Sinh viên thực hiện:**  
  1. Huỳnh Đăng Khoa – MSSV: 2324802010254  
  2. Đỗ Tuấn Kiệt – MSSV: 2324802010265  
- **Lớp:** VCS.CQ.T103_HK1_NH2627  

---

# CHƯƠNG 1. MÔ TẢ BÀI TOÁN VÀ SƠ ĐỒ CHỨC NĂNG

## 1.1. Mô tả bài toán

### 1.1.1. Đặt vấn đề và lý do chọn đề tài
Trong bối cảnh đô thị hóa và nhu cầu nhà ở dành cho sinh viên, người đi làm ngày càng tăng cao, việc kinh doanh và vận hành nhà trọ, căn hộ dịch vụ mini diễn ra rất phổ biến. Tuy nhiên, phần lớn các chủ nhà trọ vừa và nhỏ hiện nay vẫn quản lý theo phương pháp thủ công truyền thống:
- Sử dụng sổ sách ghi chép bằng tay hoặc các bảng tính Excel rời rạc.
- Việc tính tiền phòng, chỉ số điện, nước, internet và phụ phí mỗi cuối tháng dễ xảy ra sai sót, nhầm lẫn gây tranh chấp.
- Khó nắm bắt chính xác tình trạng phòng (phòng trống, phòng đang thuê, phòng sắp hết hợp đồng, phòng cần bảo trì sửa chữa).
- Khó khăn trong việc lưu trữ thông tin nhân thân của khách thuê (CCCD/CMND, tạm trú), theo dõi lịch sử đóng tiền và công nợ quá hạn.

Từ những bất cập trên, việc xây dựng một ứng dụng di động gọn nhẹ, trực quan và tiện dụng mang tên **Roomzy** chạy trên nền tảng Android là vô cùng cần thiết. Ứng dụng giúp chủ trọ số hóa toàn bộ quy trình vận hành nhà trọ ngay trên điện thoại di động mọi lúc mọi nơi mà không phụ thuộc vào kết nối mạng phức tạp.

### 1.1.2. Mục tiêu của đề tài
- **Mục tiêu tổng quát:** Xây dựng hoàn chỉnh ứng dụng di động **Roomzy** trên hệ điều hành Android phục vụ công tác quản lý phòng trọ, khách thuê và tài chính minh bạch, chính xác.
- **Mục tiêu cụ thể:**
  - Quản lý danh mục phòng: Thêm, sửa, xóa phòng, theo dõi trạng thái phòng (Trống, Đã thuê, Đang sửa chữa).
  - Quản lý khách thuê & hợp đồng: Lưu trữ lý lịch khách thuê, quản lý thông tin hợp đồng thuê, ngày bắt đầu - kết thúc, tiền cọc.
  - Quản lý dịch vụ & chỉ số định kỳ: Nhập chỉ số điện, nước hàng tháng, tự động tính toán mức tiêu thụ dựa trên chỉ số cũ và mới.
  - Lập và quản lý hóa đơn: Tự động tổng hợp tiền phòng, phí điện nước, dịch vụ phát sinh thành hóa đơn chi tiết hàng tháng; quản lý trạng thái thanh toán (Chưa thanh toán, Đã thanh toán).
  - Thống kê thu chi cơ bản: Báo cáo tổng doanh thu hàng tháng, số phòng trống, số hợp đồng sắp hết hạn.

### 1.1.3. Phạm vi và đối tượng sử dụng
- **Đối tượng sử dụng chính:** Chủ nhà trọ, người quản trị khu nhà trọ hoặc căn hộ dịch vụ mini quy mô từ 5 đến 50 phòng.
- **Phạm vi kỹ thuật:** 
  - Ứng dụng chạy trên nền tảng Android (hỗ trợ từ Android 8.0 Oreo - API 26 trở lên).
  - Sử dụng cơ sở dữ liệu cục bộ **SQLite** để lưu trữ toàn bộ dữ liệu an toàn, bảo mật trên thiết bị, hỗ trợ hoạt động offline mượt mà.

---

## 1.2. Sơ đồ chức năng (Use Case Diagram)

### 1.2.1. Xác định tác nhân (Actor)
- **Chủ trọ / Người quản lý (Landlord / Admin):** Người dùng duy nhất tương tác và thao tác toàn quyền trên ứng dụng: quản lý phòng, khách thuê, hợp đồng, dịch vụ, hóa đơn và xem báo cáo.

### 1.2.2. Biểu đồ Use Case tổng quát

```mermaid
flowchart TD
    Actor["Chủ trọ / Người quản lý"]

    subgraph App["ỨNG DỤNG QUẢN LÝ NHÀ TRỌ ROOMZY"]
        UC1["1. Quản lý phòng trọ"]
        UC2["2. Quản lý khách thuê"]
        UC3["3. Quản lý hợp đồng"]
        UC4["4. Quản lý dịch vụ & điện nước"]
        UC5["5. Quản lý hóa đơn & thanh toán"]
        UC6["6. Thống kê & báo cáo"]

        UC1_1(["Thêm / Sửa / Xóa phòng"])
        UC1_2(["Cập nhật trạng thái phòng"])

        UC2_1(["Thêm / Sửa / Xóa khách thuê"])
        UC2_2(["Tra cứu lý lịch khách thuê"])

        UC3_1(["Lập hợp đồng thuê mới"])
        UC3_2(["Gia hạn / Chấm dứt hợp đồng"])

        UC4_1(["Cấu hình đơn giá dịch vụ"])
        UC4_2(["Ghi chỉ số điện / nước"])

        UC5_1(["Tạo hóa đơn tháng"])
        UC5_2(["Xác nhận thanh toán"])

        UC6_1(["Thống kê doanh thu"])
        UC6_2(["Báo cáo tình trạng lấp đầy"])
    end

    Actor --> UC1
    Actor --> UC2
    Actor --> UC3
    Actor --> UC4
    Actor --> UC5
    Actor --> UC6

    UC1 -.-> UC1_1
    UC1 -.-> UC1_2

    UC2 -.-> UC2_1
    UC2 -.-> UC2_2

    UC3 -.-> UC3_1
    UC3 -.-> UC3_2

    UC4 -.-> UC4_1
    UC4 -.-> UC4_2

    UC5 -.-> UC5_1
    UC5 -.-> UC5_2

    UC6 -.-> UC6_1
    UC6 -.-> UC6_2
```

### 1.2.3. Danh sách phân rã chức năng chi tiết

| STT | Phân hệ chức năng | Chức năng chi tiết | Mô tả hành động |
|:---:|:---|:---|:---|
| **1** | **Quản lý phòng trọ** | Thêm phòng mới | Nhập số phòng/tên phòng, diện tích, giá thuê gốc, số người tối đa, mô tả. |
| | | Cập nhật thông tin phòng | Chỉnh sửa đơn giá, diện tích, trang thiết bị đi kèm. |
| | | Chuyển đổi trạng thái | Đánh dấu: *Còn trống*, *Đang thuê*, *Đang bảo trì*. |
| | | Xóa phòng | Xóa phòng khi không còn hợp đồng kích hoạt liên quan. |
| **2** | **Quản lý khách thuê** | Thêm mới khách thuê | Lưu trữ: Họ tên, Số điện thoại, CCCD/CMND, Ngày sinh, Địa chỉ quê quán. |
| | | Danh sách khách theo phòng | Tra cứu nhanh người đại diện và các thành viên cùng phòng. |
| | | Cập nhật thông tin | Sửa đổi thông tin liên lạc, bổ sung giấy tờ tùy thân. |
| **3** | **Quản lý hợp đồng** | Lập hợp đồng mới | Chọn phòng, chọn người đại diện thuê, ngày bắt đầu, thời hạn thuê, tiền đặt cọc. |
| | | Theo dõi hợp đồng | Cảnh báo hợp đồng sắp hết hạn để chủ trọ chủ động liên hệ gia hạn. |
| | | Kết thúc hợp đồng | Thanh lý hợp đồng, hoàn trả/trừ tiền cọc, chuyển trạng thái phòng sang *Còn trống*. |
| **4** | **Quản lý dịch vụ & điện nước** | Cấu hình dịch vụ | Thiết lập đơn giá điện (đ/kWh), nước (đ/khối hoặc người), internet, vệ sinh, rác. |
| | | Chốt chỉ số điện, nước | Ghi nhận số điện, số nước đầu kỳ và cuối kỳ mỗi tháng để tính sản lượng tiêu thụ. |
| **5** | **Quản lý hóa đơn** | Xuất hóa đơn tháng | Tự động tổng hợp: Tiền phòng + Tiền điện + Tiền nước + Các dịch vụ khác. |
| | | Cập nhật thanh toán | Đánh dấu trạng thái hóa đơn: *Chưa thanh toán*, *Đã thanh toán* (kèm ngày trả tiền). |
| | | Chia sẻ hóa đơn | Định dạng hóa đơn rõ ràng, hỗ trợ sao chép nội dung/gửi thông báo cho người thuê. |
| **6** | **Thống kê & báo cáo** | Thống kê doanh thu | Biểu đồ hoặc bảng số liệu tổng thu theo tháng, theo quý. |
| | | Báo cáo tỷ lệ phòng | Tỷ lệ phòng có người ở so với tổng số phòng hiện có. |
| | | Báo cáo công nợ | Danh sách các phòng chưa hoàn tất đóng tiền phòng tháng hiện tại. |

---

## 1.3. Các màn hình ứng dụng và sơ đồ liên kết các màn hình

### 1.3.1. Danh sách các màn hình dự kiến
1. **Màn hình chính (Dashboard / Trang chủ):** Hiển thị tổng quan số lượng phòng (Trống/Đã thuê), doanh thu dự kiến tháng này, danh sách phòng quá hạn đóng tiền và lối tắt nhanh.
2. **Màn hình Quản lý danh sách phòng (Room List Screen):** Danh sách dạng lưới (Grid/Card) phân loại theo tầng hoặc trạng thái phòng kèm bộ lọc tiện lợi.
3. **Màn hình Chi tiết phòng (Room Detail Screen):** Xem chi tiết cấu hình phòng, thông tin người đang thuê, hợp đồng hiện hành và hóa đơn gần nhất.
4. **Màn hình Thêm/Chỉnh sửa phòng (Add/Edit Room Screen):** Form nhập liệu thông tin phòng.
5. **Màn hình Quản lý khách thuê (Tenant Management Screen):** Danh sách tất cả khách thuê, tìm kiếm nhanh theo tên hoặc số điện thoại.
6. **Màn hình Quản lý hợp đồng (Contract Screen):** Danh sách hợp đồng đang hiệu lực, hết hạn; biểu mẫu tạo hợp đồng mới.
7. **Màn hình Ghi chỉ số dịch vụ (Service Meter Reading Screen):** Giao diện nhập nhanh số điện, nước theo từng phòng vào ngày chốt định kỳ.
8. **Màn hình Quản lý hóa đơn (Invoice List Screen):** Danh sách hóa đơn chia theo tháng và trạng thái thanh toán.
9. **Màn hình Chi tiết hóa đơn (Invoice Detail Screen):** Thể hiện chi tiết từng dòng tính tiền, tiền thanh toán, nút xác nhận trả tiền.
10. **Màn hình Thống kê - Báo cáo (Analytics & Report Screen):** Tổng kết doanh thu, số tiền chưa thu, tỉ lệ lấp đầy phòng.

### 1.3.2. Sơ đồ liên kết các màn hình (Screen Flow Diagram)

```mermaid
flowchart TD
    Home["Màn hình chính (Dashboard)"]

    Home --> RoomList["Danh sách phòng"]
    Home --> TenantList["Quản lý khách thuê"]
    Home --> InvoiceList["Quản lý hóa đơn"]
    Home --> Report["Thống kê - Báo cáo"]
    Home --> MeterReading["Ghi chỉ số điện/nước"]

    RoomList --> RoomDetail["Chi tiết phòng"]
    RoomList --> AddRoom["Thêm / Sửa phòng"]

    RoomDetail --> ContractDetail["Hợp đồng phòng"]
    RoomDetail --> AddTenant["Thêm người ở ghép"]

    TenantList --> TenantDetail["Chi tiết khách thuê"]
    TenantList --> AddTenant

    ContractDetail --> CreateContract["Tạo mới / Gia hạn HĐ"]

    MeterReading --> CreateInvoice["Tạo hóa đơn tháng"]

    InvoiceList --> InvoiceDetail["Chi tiết hóa đơn"]
    CreateInvoice --> InvoiceDetail
    InvoiceDetail --> PayConfirm["Xác nhận thanh toán"]
```

---

## 1.4. Cơ sở dữ liệu của ứng dụng (SQLite Database)

Ứng dụng sử dụng cơ sở dữ liệu quan hệ nhúng **SQLite** có sẵn trong hệ điều hành Android, quản lý thông qua lớp `SQLiteOpenHelper`. Cấu trúc các bảng dữ liệu được chuẩn hóa để đảm bảo tính toàn vẹn dữ liệu.

### 1.4.1. Sơ đồ thực thể - mối quan hệ (ERD Diagram)

```mermaid
erDiagram
    ROOMS ||--o{ CONTRACTS : "được thuê trong"
    TENANTS ||--o{ CONTRACTS : "đại diện ký"
    CONTRACTS ||--o{ INVOICES : "phát sinh định kỳ"
    INVOICES ||--o{ INVOICE_DETAILS : "chứa các mục phí"
    SERVICES ||--o{ INVOICE_DETAILS : "áp dụng cho"

    ROOMS {
        int id PK
        string room_number
        double base_price
        double area
        int max_occupants
        string status
        string description
    }

    TENANTS {
        int id PK
        string full_name
        string phone
        string identity_card
        string hometown
        string birth_date
    }

    CONTRACTS {
        int id PK
        int room_id FK
        int tenant_id FK
        string start_date
        string end_date
        double deposit_amount
        string status
    }

    SERVICES {
        int id PK
        string service_name
        double unit_price
        string unit_type
        int is_metered
    }

    INVOICES {
        int id PK
        int contract_id FK
        string month_year
        double total_amount
        string payment_status
        string payment_date
        double old_electric
        double new_electric
        double old_water
        double new_water
    }

    INVOICE_DETAILS {
        int id PK
        int invoice_id FK
        int service_id FK
        double quantity
        double subtotal
    }
```

### 1.4.2. Thiết kế chi tiết các bảng CSDL

#### Bảng 1: `Rooms` (Bảng phòng trọ)
Lưu thông tin danh sách các phòng trọ.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Khóa chính tự tăng |
| `room_number` | `TEXT` | NOT NULL UNIQUE | Tên hoặc số hiệu phòng (VD: "P101", "P202") |
| `base_price` | `REAL` | NOT NULL | Giá thuê phòng gốc mỗi tháng (VNĐ) |
| `area` | `REAL` | NULL | Diện tích phòng (m²) |
| `max_occupants` | `INTEGER` | DEFAULT 2 | Số lượng người ở tối đa |
| `status` | `TEXT` | NOT NULL DEFAULT 'AVAILABLE' | Trạng thái (`AVAILABLE`, `RENTED`, `MAINTENANCE`) |
| `description` | `TEXT` | NULL | Ghi chú thêm (nội thất, điều hòa, gác lửng...) |

#### Bảng 2: `Tenants` (Bảng khách thuê)
Lưu thông tin hồ sơ của khách thuê.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Khóa chính tự tăng |
| `full_name` | `TEXT` | NOT NULL | Họ và tên khách thuê |
| `phone` | `TEXT` | NOT NULL | Số điện thoại liên hệ |
| `identity_card` | `TEXT` | NOT NULL UNIQUE | Số CCCD/CMND |
| `hometown` | `TEXT` | NULL | Quê quán / Địa chỉ thường trú |
| `birth_date` | `TEXT` | NULL | Ngày tháng năm sinh |

#### Bảng 3: `Contracts` (Bảng hợp đồng thuê)
Lưu thông tin ký kết hợp đồng giữa chủ trọ và khách thuê ứng với phòng cụ thể.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Khóa chính tự tăng |
| `room_id` | `INTEGER` | NOT NULL, FK(`Rooms.id`) | Mã phòng thuê |
| `tenant_id` | `INTEGER` | NOT NULL, FK(`Tenants.id`) | Mã khách thuê đại diện |
| `start_date` | `TEXT` | NOT NULL | Ngày bắt đầu tính tiền phòng (`YYYY-MM-DD`) |
| `end_date` | `TEXT` | NOT NULL | Ngày hết hạn hợp đồng (`YYYY-MM-DD`) |
| `deposit_amount`| `REAL` | DEFAULT 0 | Số tiền đặt cọc giữ chân (VNĐ) |
| `status` | `TEXT` | NOT NULL DEFAULT 'ACTIVE' | Trạng thái hợp đồng (`ACTIVE`, `EXPIRED`, `TERMINATED`)|

#### Bảng 4: `Services` (Bảng dịch vụ phòng trọ)
Lưu đơn giá các dịch vụ tính kèm.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Khóa chính |
| `service_name` | `TEXT` | NOT NULL | Tên dịch vụ (Điện, Nước, Wifi, Rác, Vệ sinh) |
| `unit_price` | `REAL` | NOT NULL | Đơn giá cho 1 đơn vị tính (VNĐ) |
| `unit_type` | `TEXT` | NOT NULL | Đơn vị tính (`kWh`, `Khối`, `Tháng`, `Người`) |
| `is_metered` | `INTEGER` | NOT NULL DEFAULT 0 | 1: Dịch vụ theo đồng hồ số (điện/nước), 0: Cố định |

#### Bảng 5: `Invoices` (Bảng hóa đơn hàng tháng)
Lưu hóa đơn thanh toán tiền phòng và dịch vụ mỗi tháng.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Khóa chính tự tăng |
| `contract_id` | `INTEGER` | NOT NULL, FK(`Contracts.id`) | Mã hợp đồng tương ứng |
| `month_year` | `TEXT` | NOT NULL | Tháng tính hóa đơn (VD: `2026-10`) |
| `total_amount` | `REAL` | NOT NULL DEFAULT 0 | Tổng tiền cần thanh toán (VNĐ) |
| `payment_status`| `TEXT` | NOT NULL DEFAULT 'UNPAID' | Trạng thái (`UNPAID` - Chưa thu, `PAID` - Đã thu) |
| `payment_date` | `TEXT` | NULL | Ngày hoàn tất thanh toán thực tế |
| `old_electric` | `REAL` | DEFAULT 0 | Chỉ số điện đầu kỳ (kWh) |
| `new_electric` | `REAL` | DEFAULT 0 | Chỉ số điện cuối kỳ (kWh) |
| `old_water` | `REAL` | DEFAULT 0 | Chỉ số nước đầu kỳ (m³) |
| `new_water` | `REAL` | DEFAULT 0 | Chỉ số nước cuối kỳ (m³) |

#### Bảng 6: `InvoiceDetails` (Bảng chi tiết dịch vụ trên hóa đơn)
Lưu chi tiết từng khoản phụ thu và dịch vụ phát sinh trên từng hóa đơn.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Khóa chính |
| `invoice_id` | `INTEGER` | NOT NULL, FK(`Invoices.id`) | Mã hóa đơn |
| `service_id` | `INTEGER` | NOT NULL, FK(`Services.id`) | Mã dịch vụ liên quan |
| `quantity` | `REAL` | NOT NULL DEFAULT 1 | Số lượng / Sản lượng tiêu thụ |
| `subtotal` | `REAL` | NOT NULL | Thành tiền (`quantity * unit_price`) |

---

## 1.5. Công nghệ và môi trường phát triển

- **Hệ điều hành mục tiêu:** Android OS (Hỗ trợ từ `minSdk = 26` tương đương Android 8.0 đến `targetSdk = 37`).
- **Môi trường phát triển tích hợp (IDE):** Android Studio (Phiên bản Ladybug / Meerkat mới nhất).
- **Ngôn ngữ lập trình:** Java (Java Version 11/17) kết hợp Android SDK.
- **Cơ sở dữ liệu:** SQLite nhúng cục bộ (Android `SQLiteOpenHelper` / `SQLiteDatabase`).
- **Giao diện & Thành phần UI:** 
  - Android Material Components (`com.google.android.material`).
  - `ConstraintLayout` tối ưu phân cấp View phẳng và đáp ứng mọi kích thước màn hình.
  - Hỗ trợ giao diện tràn viền hiện đại (`EdgeToEdge`).
- **Hệ thống build & Quản lý phiên bản:** Gradle (Kotlin DSL `build.gradle.kts`), Git & GitHub.

---

## 1.6. Vai trò và phân công nhiệm vụ các thành viên

*Nhóm thực hiện: Nhóm Roomzy*

| STT | MSSV | Họ và tên | Vai trò | Nội dung thực hiện chính |
|:---:|:---:|:---|:---|:---|
| **1** | **2324802010254** | **Huỳnh Đăng Khoa** | Nhóm trưởng (Leader)<br>Database Developer<br>Android Developer | - Thiết kế kiến trúc ứng dụng và mô hình cơ sở dữ liệu SQLite.<br>- Hiện thực các bảng CSDL, viết các lớp DAO/Helper xử lý dữ liệu CRUD.<br>- Lập trình các màn hình chính: Quản lý phòng trọ, Ghi chỉ số dịch vụ, Quản lý hóa đơn.<br>- Quản lý mã nguồn dự án trên Git/GitHub. |
| **2** | **2324802010265** | **Đỗ Tuấn Kiệt** | Thành viên (Member)<br>Reporter<br>Presenter<br>Android Developer | - Khảo sát bài toán thực tế, thu thập yêu cầu tính năng.<br>- Thiết kế layout giao diện người dùng (XML, Material Design).<br>- Hiện thực màn hình Quản lý khách thuê, Màn hình Hợp đồng, Màn hình Thống kê doanh thu.<br>- Soạn thảo tài liệu báo cáo Đồ án và chuẩn bị bài thuyết trình (Slide/Demo). |
