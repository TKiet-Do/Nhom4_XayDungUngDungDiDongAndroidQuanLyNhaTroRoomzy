# 🏠 Roomzy — Ứng Dụng Quản Lý Nhà Trọ Thông Minh Trên Android

[![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?style=flat&logo=android&logoColor=white)](https://developer.android.com)
[![Language](https://img.shields.io/badge/Language-Java%2011-ED8B00?style=flat&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Min SDK](https://img.shields.io/badge/Min%20SDK-26%20(Android%208.0)-blue?style=flat)]()
[![Target SDK](https://img.shields.io/badge/Target%20SDK-37-informational?style=flat)]()
[![Compile SDK](https://img.shields.io/badge/Compile%20SDK-37-informational?style=flat)]()
[![UI](https://img.shields.io/badge/UI-Material%20Design%203-7F52FF?style=flat&logo=material-design&logoColor=white)](https://m3.material.io)
[![Database](https://img.shields.io/badge/Database-SQLite%20(3NF%20--%20v7)-003B57?style=flat&logo=sqlite&logoColor=white)](https://www.sqlite.org)
[![Build](https://img.shields.io/badge/Build-Gradle%209.8%20%7C%20AGP%209.4.1-02303A?style=flat&logo=gradle&logoColor=white)](https://gradle.org)

> **Roomzy** là giải pháp số hóa toàn diện quy trình vận hành và quản lý nhà trọ độc lập trên nền tảng di động Android. Ứng dụng kết nối trực tiếp hai tác nhân cốt lõi: **Quản lý (Chủ nhà trọ)** và **Người thuê (Khách thuê phòng trọ)**, loại bỏ hoàn toàn sổ sách thủ công, minh bạch hóa số liệu tài chính và tối ưu hóa thời gian tương tác.

---

## 📑 Tài liệu Đồ án & Báo cáo

Mọi phân tích chi tiết về bài toán nghiệp vụ, ca sử dụng hệ thống, quy trình điều hướng và thiết kế cơ sở dữ liệu đã được biên soạn đầy đủ tại thư mục `Docs/`:

* 📖 **[Báo cáo Chi tiết — Chương 1: Mô tả bài toán và Sơ đồ chức năng](Docs/Report.md)**:
  * **1.1. Mô tả bài toán:** Đặt vấn đề, tính cấp thiết và mục tiêu cụ thể đối với Quản lý, Người thuê và An toàn thông tin.
  * **1.2. Sơ đồ chức năng (Use Case Diagram):** Biểu đồ UML 2.5 phân định rõ 2 tác nhân và các mối quan hệ `<<include>>`, `<<extend>>`.
  * **1.3. Màn hình ứng dụng & Screen Flow Diagram:** Danh mục 28 màn hình chức năng và sơ đồ liên kết điều hướng trực quan.
  * **1.4. Cơ sở dữ liệu SQLite & Bảo mật:** Sơ đồ ERD chuẩn 3NF, đặc tả 9 bảng dữ liệu quan hệ, cơ chế băm mật khẩu BCrypt, phòng chống SQL Injection, phân quyền RBAC và bộ dữ liệu thử nghiệm từ Excel.
  * **1.5. Phân công vai trò & nhiệm vụ:** Bảng phân chia công việc chi tiết giữa các thành viên theo quy chuẩn đồ án.
* 📊 **[Dữ liệu Nguồn Excel (source_data.xlsx)](Docs/source_data.xlsx):** Danh sách 59 sinh viên trong lớp học phần được dùng để nạp vào CSDL SQLite phục vụ kiểm thử ứng dụng.
* 📋 **[Quy tắc Lập trình Dự án (Coding Rules)](Docs/CODING_RULES.md):** Bộ tiêu chuẩn mã nguồn, quy chuẩn bảo mật, xử lý lỗi và tính toàn vẹn của dự án.
* 📊 **[Biểu đồ Use Case Diagram (Draw.io)](Docs/Roomzy_UseCase_1.drawio):** Tệp thiết kế biểu đồ ca sử dụng hệ thống mở trên diagrams.net / draw.io.
* 📝 **[Bản thảo Báo cáo Chương 1 (Word)](Docs/Nhom4_Chuong1.docx):** Văn bản báo cáo đồ án định dạng `.docx`.
* 📚 **[Giáo trình Lập trình di động trên môi trường Android (TS. Lê Văn Hành)](Docs/LapTrinhDiDongTrenMoiTruongAndroid_LeVanHanh.md)** ([Bản PDF](Docs/LapTrinhDiDongTrenMoiTruongAndroid_LeVanHanh.pdf)): Tài liệu tham khảo học thuật chính thống.

---

## 👥 Hai Tác Nhân Hệ Thống (Actors)

```mermaid
flowchart LR
    NT["NGƯỜI THUÊ (Khách trọ)<br>• Đăng nhập tài khoản được cấp<br>• Tra cứu hợp đồng thuê phòng<br>• Kiểm tra chi tiết hóa đơn tháng<br>• Theo dõi chỉ số điện nước<br>• Gửi phản ánh sự cố kèm tag nhanh"]
    
    ROOMZY(("HỆ THỐNG<br>ROOMZY"))
    
    QL["QUẢN LÝ (Chủ nhà trọ)<br>• Tự chủ đăng ký tài khoản<br>• Quản lý phòng và hồ sơ khách<br>• Lập hợp đồng và chốt số điện nước<br>• Phát hành hóa đơn và theo dõi thu chi<br>• Cấp tài khoản và tiếp nhận báo hỏng"]

    NT -->|1. Tra cứu hợp đồng và hóa đơn| ROOMZY
    NT -->|2. Báo hỏng cơ sở vật chất| ROOMZY
    
    QL -->|3. Cấu hình phòng, hợp đồng & dịch vụ| ROOMZY
    QL -->|4. Chốt số điện nước và hóa đơn| ROOMZY
    QL -->|5. Xác nhận thu tiền và sự cố| ROOMZY

    NT <==>|Tương tác hai chiều số hóa và minh bạch| QL

    classDef ntStyle fill:#fff3e0,stroke:#f57c00,stroke-width:2px,color:#e65100
    classDef sysStyle fill:#e8eaf6,stroke:#3f51b5,stroke-width:2px,color:#1a237e
    classDef qlStyle fill:#e8f5e9,stroke:#2e7d32,stroke-width:2px,color:#1b5e20

    class NT ntStyle
    class ROOMZY sysStyle
    class QL qlStyle
```

---

## 🔑 Tài Khoản Thử Nghiệm Mẫu (Demo Accounts)

Hệ thống tích hợp sẵn cơ chế tự động nạp dữ liệu mẫu ban đầu qua lớp `DatabaseSeeder.seedIfEmpty()`. Dữ liệu được trích xuất trực tiếp từ tệp [Docs/source_data.xlsx](Docs/source_data.xlsx) (gồm 59 sinh viên trong lớp học phần). Bạn có thể đăng nhập ngay với mật khẩu mặc định **`Password123@`**:

| Vai trò | Tên đăng nhập | Mật khẩu mặc định | Số điện thoại | Quyền hạn & Chức năng kiểm thử |
|:---|:---|:---|:---|:---|
| **Quản lý (Chủ trọ 1)** | `chutro1` | `Password123@` | `0373819370` | Quản trị chính: 20 phòng trọ 4 tầng, hợp đồng, bảng giá 6 dịch vụ, lập & thu hóa đơn tháng, cấp/khóa tài khoản khách, duyệt báo hỏng và xem biểu đồ thống kê. |
| **Quản lý (Chủ trọ 2)** | `chutro2` | `Password123@` | `0819450339` | Quản trị viên thứ 2 (Đỗ Tuấn Kiệt) để kiểm thử tính năng cô lập dữ liệu độc lập giữa các chủ trọ. |
| **Người thuê (Khách trọ mẫu)** | `khach1` | `Password123@` | `0987654321` | Xem thông tin phòng đang thuê (P.101), tra cứu hợp đồng thuê, xem hóa đơn tháng 09 và tháng 10/2026, gửi phản ánh sửa chữa cơ sở vật chất. |
| **Người thuê (59 sinh viên)** | `khach2` $\rightarrow$ `khach60` | `Password123@` | `098xxxxxxx` | 59 tài khoản người thuê tương ứng với các bạn sinh viên trong danh sách lớp học phần (Cao Hoàng Anh Vũ, Phạm Minh Đức, Trần Duy Long, Bùi Thị Yến Nhi, v.v.). |

> 💡 **Dữ liệu khởi tạo mẫu hoàn chỉnh bao gồm:**
> - **20 phòng trọ (P.101 $\rightarrow$ P.405):** 13 phòng đang thuê (`DANG_THUE`), 5 phòng trống (`TRONG`), 2 phòng đang sửa chữa (`SUA_CHUA`).
> - **6 loại dịch vụ tiện ích:** Điện sinh hoạt (3.500 đ/kWh), Nước máy (15.000 đ/Khối), Wifi cáp quang (50.000 đ/Phòng), Vệ sinh - Rác (30.000 đ/Phòng), Giữ xe máy (100.000 đ/Xe), Phí quản lý & bảo trì (50.000 đ/Phòng).
> - **17 hợp đồng:** 13 hợp đồng đang có hiệu lực (`HIEU_LUC`) và 4 hợp đồng lịch sử đã thanh lý (`DA_THANH_LY`).
> - **Hóa đơn & Bảng kê chi tiết:** Hóa đơn tháng 09/2026 (đã thu toàn bộ) và tháng 10/2026 (gồm cả hóa đơn đã thu và chưa thu) kèm chỉ số điện nước cũ/mới và chi tiết dịch vụ (`chitiethoadon`).
> - **10 phản ánh sự cố kỹ thuật:** Đầy đủ 3 trạng thái `CHO_XU_LY` (Chờ xử lý), `DANG_SUA` (Đang sửa) và `HOAN_TAT` (Hoàn tất).

---

## 🗄️ Thiết Kế Cơ Sở Dữ Liệu SQLite & Đặc Tả 9 Bảng (Database Architecture & Data Dictionary)

Hệ thống cơ sở dữ liệu của **Roomzy** được xây dựng trên nền tảng **SQLite nhúng** (`roomzy.db`, phiên bản `DATABASE_VERSION = 7`), tuân thủ nghiêm ngặt chuẩn chuẩn hóa **3NF (Third Normal Form)**, kích hoạt kiểm tra toàn vẹn khóa ngoại bằng chỉ thị `PRAGMA foreign_keys=ON;` tại thời điểm mở kết nối.

### 1. Sơ đồ quan hệ thực thể (ERD Diagram)

```mermaid
erDiagram
    TAIKHOAN ||--o{ PHONGTRO : "sở hữu và quản lý (1-N)"
    TAIKHOAN ||--o{ DICHVU : "cấu hình bảng giá (1-N)"
    TAIKHOAN ||--o| KHACHTHUE : "định danh đăng nhập (1-1)"
    
    PHONGTRO ||--o{ HOPDONG : "được cho thuê qua (1-N)"
    PHONGTRO ||--o{ PHONGTRO_DICHVU : "đăng ký dịch vụ (1-N)"
    PHONGTRO ||--o{ PHANHOI : "nơi phát sinh sự cố (1-N)"
    
    KHACHTHUE ||--o{ HOPDONG : "đại diện ký kết (1-N)"
    KHACHTHUE ||--o{ PHANHOI : "gửi phiếu báo hỏng (1-N)"
    
    DICHVU ||--o{ PHONGTRO_DICHVU : "gán vào phòng (1-N)"
    DICHVU ||--o{ CHITIETHOADON : "tính cước theo dòng (1-N)"
    
    HOPDONG ||--o{ HOADON : "phát sinh cước định kỳ (1-N)"
    HOADON ||--o{ CHITIETHOADON : "chứa bảng kê chi tiết (1-N)"

    TAIKHOAN {
        int id PK
        string ten_dang_nhap UK
        string mat_khau
        string ho_ten
        string so_dien_thoai UK
        string email
        string vai_tro
        string trang_thai
        string ma_otp
        string thoi_gian_otp
    }

    PHONGTRO {
        int id PK
        int id_quan_ly FK
        string so_phong
        real gia_thue_goc
        real dien_tich
        int suc_chua_toi_da
        string trang_thai
        string ghi_chu
    }

    KHACHTHUE {
        int id PK
        int id_tai_khoan FK,UK
        string ho_va_ten
        string so_dien_thoai
        string so_cccd UK
        string que_quan
        string ngay_sinh
    }

    HOPDONG {
        int id PK
        int id_phong FK
        int id_khach_thue FK
        string ngay_bat_dau
        string ngay_ket_thuc
        real tien_dat_coc
        int ky_han_dong_tien
        string trang_thai
    }

    DICHVU {
        int id PK
        int id_quan_ly FK
        string ten_dich_vu
        real don_gia
        string don_vi_tinh
        int la_dich_vu_dong_ho
    }

    PHONGTRO_DICHVU {
        int id PK
        int id_phong FK
        int id_dich_vu FK
        real so_luong
        string ghi_chu
    }

    HOADON {
        int id PK
        int id_hop_dong FK
        string thang_nam
        real tong_tien
        string trang_thai_thanh_toan
        string ngay_thanh_toan
    }

    CHITIETHOADON {
        int id PK
        int id_hoa_don FK
        int id_dich_vu FK
        real so_luong
        real thanh_tien
        real don_gia
        real chi_so_cu
        real chi_so_moi
    }

    PHANHOI {
        int id PK
        int id_phong FK
        int id_khach_thue FK
        string tieu_de
        string noi_dung
        string hinh_anh
        string ngay_gui
        string trang_thai_xu_ly
    }
```

---

### 2. Chi tiết tác dụng & đặc tả kỹ thuật của 9 bảng dữ liệu

#### 📋 Bảng 1: `taikhoan` — Quản lý Danh tính & Phân quyền Người dùng
* **Tác dụng nghiệp vụ:** Lưu trữ toàn bộ thông tin đăng nhập, vai trò hệ thống (`QUANLY` hoặc `NGUOITHUE`), trạng thái tài khoản (`HOAT_DONG` hoặc `BI_KHOA`), mã hóa mật khẩu an toàn và hỗ trợ quy trình xác thực mã OTP khi quên mật khẩu.
* **Cơ chế bảo vệ:** Băm một chiều BCrypt với Work Factor 12 rounds. Khi tài khoản bị đổi sang trạng thái `BI_KHOA`, người dùng sẽ bị chặn đăng nhập ngay lập tức.

| Tên trường | Kiểu dữ liệu | Ràng buộc | Ý nghĩa & Quy chuẩn lưu trữ |
|:---|:---|:---|:---|
| `id` | `INTEGER` | `PRIMARY KEY AUTOINCREMENT` | Mã định danh duy nhất của tài khoản. |
| `ten_dang_nhap` | `TEXT` | `NOT NULL UNIQUE` | Tên đăng nhập duy nhất (tối thiểu 4 ký tự). |
| `mat_khau` | `TEXT` | `NOT NULL` | Chuỗi mã hóa BCrypt hash an toàn (độ dài 60 ký tự). |
| `ho_ten` | `TEXT` | `NOT NULL` | Họ và tên đầy đủ của chủ nhà hoặc người thuê. |
| `so_dien_thoai` | `TEXT` | `NOT NULL UNIQUE` | Số điện thoại duy nhất, dùng nhận OTP và liên lạc. |
| `email` | `TEXT` | | Địa chỉ thư điện tử nhận thông báo. |
| `vai_tro` | `TEXT` | `NOT NULL` | Phân quyền: `QUANLY` (Chủ trọ) hoặc `NGUOITHUE` (Khách trọ). |
| `trang_thai` | `TEXT` | `NOT NULL DEFAULT 'HOAT_DONG'` | Trạng thái: `HOAT_DONG` (Hoạt động) hoặc `BI_KHOA` (Bị khóa). |
| `ma_otp` | `TEXT` | | Mã xác thực 6 chữ số ngẫu nhiên khi yêu cầu cấp lại mật khẩu. |
| `thoi_gian_otp` | `TEXT` | | Thời điểm tạo mã OTP (hiệu lực trong 5 phút). |

---

#### 📋 Bảng 2: `phongtro` — Quản lý Danh mục Phòng trọ
* **Tác dụng nghiệp vụ:** Quản lý không gian vật lý của từng căn phòng trong khu trọ. Lưu trữ số phòng, diện tích, sức chứa tối đa, đơn giá niêm yết cơ bản, tiện nghi có sẵn và trạng thái vận hành thực tế.
* **Cơ chế toàn vẹn:** Khóa ngoại `id_quan_ly` tham chiếu `taikhoan(id)` có `ON DELETE CASCADE`. Ràng buộc `UNIQUE(id_quan_ly, so_phong)` ngăn chặn việc đặt trùng số phòng trong cùng một khu trọ của một chủ nhà.

| Tên trường | Kiểu dữ liệu | Ràng buộc | Ý nghĩa & Quy chuẩn lưu trữ |
|:---|:---|:---|:---|
| `id` | `INTEGER` | `PRIMARY KEY AUTOINCREMENT` | Mã định danh duy nhất của phòng trọ. |
| `id_quan_ly` | `INTEGER` | `NOT NULL, FK(taikhoan.id)` | Mã tài khoản chủ trọ sở hữu phòng này. |
| `so_phong` | `TEXT` | `NOT NULL` | Ký hiệu số phòng (VD: `P.101`, `P.202`). |
| `gia_thue_goc` | `REAL` | `NOT NULL` | Đơn giá thuê gốc mỗi tháng (VNĐ). |
| `dien_tich` | `REAL` | | Diện tích sử dụng thực tế ($m^2$). |
| `suc_chua_toi_da`| `INTEGER` | `NOT NULL DEFAULT 2` | Số lượng người ở tối đa cho phép. |
| `trang_thai` | `TEXT` | `NOT NULL DEFAULT 'TRONG'` | Trạng thái: `TRONG` (Phòng trống), `DANG_THUE` (Đang thuê), `SUA_CHUA` (Đang sửa chữa). |
| `ghi_chu` | `TEXT` | | Mô tả trang thiết bị, nội thất đi kèm. |

---

#### 📋 Bảng 3: `khachthue` — Hồ sơ Thông tin Khách thuê
* **Tác dụng nghiệp vụ:** Lưu trữ hồ sơ lý lịch công dân của khách thuê để phục vụ quản lý nhân khẩu, đăng ký tạm trú tạm vắng và đối soát pháp lý hợp đồng thuê.
* **Cơ chế toàn vẹn:** Khóa ngoại `id_tai_khoan` tham chiếu `taikhoan(id)` có thuộc tính `UNIQUE` (quan hệ 1-1) và `ON DELETE SET NULL` (khi xóa tài khoản, hồ sơ lý lịch vẫn được bảo lưu). Số `so_cccd` là duy nhất trên toàn hệ thống.

| Tên trường | Kiểu dữ liệu | Ràng buộc | Ý nghĩa & Quy chuẩn lưu trữ |
|:---|:---|:---|:---|
| `id` | `INTEGER` | `PRIMARY KEY AUTOINCREMENT` | Mã định danh duy nhất của hồ sơ khách thuê. |
| `id_tai_khoan` | `INTEGER` | `UNIQUE, FK(taikhoan.id)` | Liên kết tới tài khoản đăng nhập app của khách trọ. |
| `ho_va_ten` | `TEXT` | `NOT NULL` | Họ và tên khách thuê. |
| `so_dien_thoai` | `TEXT` | `NOT NULL` | Số điện thoại liên lạc của khách. |
| `so_cccd` | `TEXT` | `NOT NULL UNIQUE` | Số Căn cước công dân (12 chữ số) dùng định danh. |
| `que_quan` | `TEXT` | | Nơi cư trú / quê quán thường trú. |
| `ngay_sinh` | `TEXT` | | Ngày tháng năm sinh định dạng `YYYY-MM-DD`. |

---

#### 📋 Bảng 4: `hopdong` — Hợp đồng Thuê phòng & Tiền Đặt cọc
* **Tác dụng nghiệp vụ:** Thiết lập quan hệ pháp lý ràng buộc giữa một phòng trọ và một khách thuê đại diện. Ghi nhận thời hạn thuê, số tiền đặt cọc giữ phòng và chu kỳ thu tiền.
* **Cơ chế toàn vẹn:** Khóa ngoại `id_phong` và `id_khach_thue` có ràng buộc `ON DELETE CASCADE`. Trạng thái chuyển đổi nhịp nhàng: Khi hợp đồng có hiệu lực (`HIEU_LUC`), phòng trọ tự động chuyển sang `DANG_THUE`; khi hợp đồng được thanh lý (`DA_THANH_LY`), phòng trọ được trả về trạng thái `TRONG`.

| Tên trường | Kiểu dữ liệu | Ràng buộc | Ý nghĩa & Quy chuẩn lưu trữ |
|:---|:---|:---|:---|
| `id` | `INTEGER` | `PRIMARY KEY AUTOINCREMENT` | Mã định danh hợp đồng thuê nhà. |
| `id_phong` | `INTEGER` | `NOT NULL, FK(phongtro.id)` | Phòng trọ đang được thuê trong hợp đồng này. |
| `id_khach_thue`| `INTEGER` | `NOT NULL, FK(khachthue.id)` | Khách thuê đại diện đứng tên trên hợp đồng. |
| `ngay_bat_dau` | `TEXT` | `NOT NULL` | Ngày bắt đầu tính tiền thuê (`YYYY-MM-DD`). |
| `ngay_ket_thuc`| `TEXT` | `NOT NULL` | Ngày kết thúc hợp đồng thuê (`YYYY-MM-DD`). |
| `tien_dat_coc` | `REAL` | `NOT NULL DEFAULT 0` | Số tiền khách đã nộp để cọc giữ phòng (VNĐ). |
| `ky_han_dong_tien`| `INTEGER`| `NOT NULL DEFAULT 1` | Chu kỳ đóng tiền phòng (mặc định 1 tháng/lần). |
| `trang_thai` | `TEXT` | `NOT NULL DEFAULT 'HIEU_LUC'`| `HIEU_LUC` (Đang có hiệu lực) hoặc `DA_THANH_LY` (Đã thanh lý trả phòng). |

---

#### 📋 Bảng 5: `dichvu` — Biểu phí Dịch vụ Tiện ích
* **Tác dụng nghiệp vụ:** Định nghĩa danh mục các loại dịch vụ tiện ích của từng chủ nhà trọ (Điện, Nước, Internet, Vệ sinh rác, Giữ xe, Quản lý). Phân loại rõ dịch vụ tính cước theo chỉ số đồng hồ công tơ và dịch vụ tính theo mức phí khoán cố định.
* **Cơ chế toàn vẹn:** Ràng buộc `UNIQUE(id_quan_ly, ten_dich_vu)` ngăn chặn việc trùng lặp tên dịch vụ trong cùng một nhà trọ.

| Tên trường | Kiểu dữ liệu | Ràng buộc | Ý nghĩa & Quy chuẩn lưu trữ |
|:---|:---|:---|:---|
| `id` | `INTEGER` | `PRIMARY KEY AUTOINCREMENT` | Mã định danh dịch vụ tiện ích. |
| `id_quan_ly` | `INTEGER` | `NOT NULL, FK(taikhoan.id)` | Chủ trọ thiết lập bảng giá dịch vụ này. |
| `ten_dich_vu` | `TEXT` | `NOT NULL` | Tên dịch vụ (VD: `Điện sinh hoạt`, `Nước máy`, `Wifi`). |
| `don_gia` | `REAL` | `NOT NULL` | Đơn giá tiền tính cho một đơn vị sử dụng (VNĐ). |
| `don_vi_tinh` | `TEXT` | `NOT NULL` | Đơn vị đo lường: `kWh`, `Khối`, `Phòng`, `Xe`, `Người`. |
| `la_dich_vu_dong_ho`| `INTEGER`| `NOT NULL DEFAULT 0` | Cờ phân loại: `1` (Dịch vụ theo đồng hồ chỉ số), `0` (Dịch vụ cố định định kỳ). |

---

#### 📋 Bảng 6: `phongtro_dichvu` — Cấu hình Dịch vụ áp dụng theo từng Phòng
* **Tác dụng nghiệp vụ:** Bảng liên kết trung gian nhiều - nhiều (N-N) giữa `phongtro` và `dichvu`. Cho phép chủ trọ cấu hình linh hoạt từng phòng trọ sử dụng những loại dịch vụ nào kèm số lượng đăng ký cụ thể (VD: Phòng 101 có 2 xe máy, 1 gói Wifi, 1 suất Rác sinh hoạt, điện nước theo công tơ).
* **Cơ chế toàn vẹn:** Ràng buộc `UNIQUE(id_phong, id_dich_vu)` đảm bảo một dịch vụ chỉ được gán một lần vào mỗi phòng trọ.

| Tên trường | Kiểu dữ liệu | Ràng buộc | Ý nghĩa & Quy chuẩn lưu trữ |
|:---|:---|:---|:---|
| `id` | `INTEGER` | `PRIMARY KEY AUTOINCREMENT` | Mã định danh cấu hình dịch vụ phòng. |
| `id_phong` | `INTEGER` | `NOT NULL, FK(phongtro.id)` | Phòng trọ đăng ký dịch vụ. |
| `id_dich_vu` | `INTEGER` | `NOT NULL, FK(dichvu.id)` | Dịch vụ được áp dụng. |
| `so_luong` | `REAL` | `NOT NULL DEFAULT 1` | Hệ số / Số lượng sử dụng (VD: 2 chiếc xe máy). |
| `ghi_chu` | `TEXT` | | Ghi chú thêm về việc sử dụng dịch vụ của phòng. |

---

#### 📋 Bảng 7: `hoadon` — Hóa đơn Tiền phòng & Tổng hợp Tiền tháng
* **Tác dụng nghiệp vụ:** Quản lý các phiếu thu tiền tổng hợp định kỳ theo từng tháng của hợp đồng thuê. Lưu tổng tiền cần thu (gồm tiền phòng + tiền điện nước + các phí dịch vụ), trạng thái thu tiền và ngày thu thực tế.
* **Cơ chế toàn vẹn:** Khóa ngoại `id_hop_dong` tham chiếu `hopdong(id)` có `ON DELETE CASCADE`. Ràng buộc `UNIQUE(id_hop_dong, thang_nam)` đảm bảo mỗi hợp đồng thuê chỉ phát hành duy nhất 1 hóa đơn cho mỗi kỳ cước (tuyệt đối không tạo trùng lặp hóa đơn trong cùng một tháng).

| Tên trường | Kiểu dữ liệu | Ràng buộc | Ý nghĩa & Quy chuẩn lưu trữ |
|:---|:---|:---|:---|
| `id` | `INTEGER` | `PRIMARY KEY AUTOINCREMENT` | Mã định danh hóa đơn. |
| `id_hop_dong` | `INTEGER` | `NOT NULL, FK(hopdong.id)` | Hợp đồng thuê phát sinh hóa đơn này. |
| `thang_nam` | `TEXT` | `NOT NULL` | Kỳ cước định dạng chuẩn `YYYY-MM` (VD: `2026-10`). |
| `tong_tien` | `REAL` | `NOT NULL DEFAULT 0` | Tổng số tiền khách phải thanh toán (VNĐ). |
| `trang_thai_thanh_toan`| `TEXT` | `NOT NULL DEFAULT 'CHUA_THU'`| `CHUA_THU` (Chưa thanh toán) hoặc `DA_THU` (Đã thanh toán). |
| `ngay_thanh_toan`| `TEXT` | | Thời điểm chủ trọ xác nhận đã thu đủ tiền (`YYYY-MM-DD HH:mm:ss`). |

---

#### 📋 Bảng 8: `chitiethoadon` — Bảng kê Chi tiết Dòng cấu thành Hóa đơn
* **Tác dụng nghiệp vụ:** Lưu trữ bảng kê minh bạch từng khoản chi phí cấu thành nên tổng số tiền trên hóa đơn. Đối với điện và nước, bảng kê ghi nhận chính xác chỉ số công tơ cũ, chỉ số công tơ mới, lượng tiêu thụ thực tế, đơn giá áp dụng và thành tiền.
* **Cơ chế toàn vẹn:** Ràng buộc `UNIQUE(id_hoa_don, id_dich_vu)` đảm bảo mỗi dịch vụ chỉ xuất hiện một dòng kê chi tiết trên một hóa đơn.

| Tên trường | Kiểu dữ liệu | Ràng buộc | Ý nghĩa & Quy chuẩn lưu trữ |
|:---|:---|:---|:---|
| `id` | `INTEGER` | `PRIMARY KEY AUTOINCREMENT` | Mã định danh dòng chi tiết hóa đơn. |
| `id_hoa_don` | `INTEGER` | `NOT NULL, FK(hoadon.id)` | Hóa đơn tổng mà dòng chi tiết này trực thuộc. |
| `id_dich_vu` | `INTEGER` | `NOT NULL, FK(dichvu.id)` | Loại dịch vụ được tính cước. |
| `so_luong` | `REAL` | `NOT NULL DEFAULT 1` | Số lượng tiêu thụ (hoặc số kWh điện / số khối nước). |
| `don_gia` | `REAL` | `NOT NULL DEFAULT 0` | Đơn giá tại thời điểm lập hóa đơn (VNĐ). |
| `thanh_tien` | `REAL` | `NOT NULL` | Số tiền thành tiền của khoản mục: $Số lượng \times Đơn giá$. |
| `chi_so_cu` | `REAL` | `DEFAULT 0` | Chỉ số công tơ đầu kỳ (chỉ áp dụng cho Điện/Nước). |
| `chi_so_moi` | `REAL` | `DEFAULT 0` | Chỉ số công tơ cuối kỳ (chỉ áp dụng cho Điện/Nước). |

---

#### 📋 Bảng 9: `phanhoi` — Phiếu Phản ánh Báo hỏng & Tiến độ Kỹ thuật
* **Tác dụng nghiệp vụ:** Kênh tương tác hai chiều số hóa giữa khách thuê và ban quản lý nhà trọ. Người thuê gửi yêu cầu sửa chữa cơ sở vật chất bị hư hại; Chủ trọ tiếp nhận và cập nhật tiến độ xử lý kỹ thuật qua từng giai đoạn để người thuê theo dõi.
* **Cơ chế toàn vẹn:** Ràng buộc khóa ngoại `id_phong` và `id_khach_thue` giúp xác định rõ sự cố diễn ra tại phòng nào và do khách nào báo cáo.

| Tên trường | Kiểu dữ liệu | Ràng buộc | Ý nghĩa & Quy chuẩn lưu trữ |
|:---|:---|:---|:---|
| `id` | `INTEGER` | `PRIMARY KEY AUTOINCREMENT` | Mã định danh phiếu phản ánh sự cố. |
| `id_phong` | `INTEGER` | `NOT NULL, FK(phongtro.id)` | Phòng trọ xảy ra sự cố cần bảo dưỡng. |
| `id_khach_thue`| `INTEGER` | `NOT NULL, FK(khachthue.id)`| Khách thuê tạo phiếu yêu cầu. |
| `tieu_de` | `TEXT` | `NOT NULL` | Tóm tắt sự cố (VD: `Vòi nước bồn rửa chén rò rỉ`). |
| `noi_dung` | `TEXT` | `NOT NULL` | Mô tả chi tiết hiện trạng hư hỏng. |
| `hinh_anh` | `TEXT` | | Đường dẫn ảnh hiện trường sự cố (nếu có). |
| `ngay_gui` | `TEXT` | `NOT NULL` | Thời điểm gửi phiếu (`YYYY-MM-DD HH:mm:ss`). |
| `trang_thai_xu_ly`| `TEXT`| `NOT NULL DEFAULT 'CHO_XU_LY'`| Tiến độ: `CHO_XU_LY` (Chờ tiếp nhận) $\rightarrow$ `DANG_SUA` (Đang sửa chữa) $\rightarrow$ `HOAN_TAT` (Đã hoàn tất). |

---

## 🎬 Kịch Bản Demo Ứng Dụng Từng Bước Chi Tiết (Live Demo Script)

Kịch bản dưới đây được thiết kế bài bản theo đúng quy trình vận hành thực tế của nhà trọ, chia thành 3 phân hệ rõ ràng: **Xác thực**, **Quản lý (Chủ trọ)** và **Người thuê (Khách trọ)**. Mỗi bước hướng dẫn chi tiết người kiểm thử: **Bấm vào đâu $\rightarrow$ Nhập dữ liệu gì $\rightarrow$ Hệ thống xử lý gì $\rightarrow$ Kết quả trực quan hiển thị ra sao**.

```mermaid
flowchart TD
    A["🎬 BẮT ĐẦU DEMO"] --> B["PHÂN HỆ XÁC THỰC<br>• Đăng nhập phân quyền<br>• Đăng ký Quản lý mới<br>• Quên mật khẩu OTP"]
    
    B -->|Đăng nhập chutro1| C["PHÂN HỆ CHỦ NHÀ TRỌ<br>1. Dashboard & Thống kê nhanh<br>2. CRUD Phòng trọ & Cấu hình dịch vụ<br>3. Quản lý Bảng giá dịch vụ<br>4. Quản lý Khách thuê & Cấp tài khoản<br>5. Lập Hợp đồng thuê phòng mới<br>6. Chốt chỉ số Điện Nước tự động<br>7. Quản lý Hóa đơn & Xác nhận Thu tiền<br>8. Tiếp nhận & Xử lý Báo hỏng sự cố<br>9. Báo cáo Tài chính & Tỷ lệ Lấp đầy"]
    
    B -->|Đăng nhập khach1| D["PHÂN HỆ KHÁCH THUÊ TRỌ<br>1. Trang chủ thông tin phòng đang ở<br>2. Xem Điều khoản Hợp đồng thuê<br>3. Xem Bảng kê Hóa đơn & Hướng dẫn CK<br>4. Tra cứu Bảng giá dịch vụ tòa nhà<br>5. Gửi Báo hỏng nhanh bằng Chip Tag<br>6. Cập nhật Hồ sơ cá nhân"]

    C --> E["KẾT THÚC DEMO THÀNH CÔNG"]
    D --> E
```

---

### PHẦN A: Phân Hệ Xác Thực & Phân Quyền (Authentication Flow)

#### 🔹 Bước A1: Khởi động ứng dụng & Điều hướng phiên thông minh
* **Màn hình:** Màn hình Splash (`MainActivity.java`) $\rightarrow$ Màn hình Đăng nhập (`DangNhapActivity.java`).
* **Thao tác thực hiện:** Mở ứng dụng Roomzy trên thiết bị hoặc máy ảo Android.
* **Cơ chế xử lý hệ thống:**
  * Lớp `DatabaseSeeder.seedIfEmpty()` kiểm tra nếu CSDL trống thì nạp ngay toàn bộ 60 tài khoản, 20 phòng, hợp đồng, hóa đơn và sự cố mẫu.
  * `SessionManager` kiểm tra xem thiết bị đã có phiên đăng nhập hợp lệ lưu trong `EncryptedSharedPreferences` chưa. Nếu chưa có, chuyển ngay đến `DangNhapActivity`.
* **Kết quả hiển thị trực quan:** Màn hình đăng nhập xuất hiện với biểu tượng thương hiệu Roomzy, 2 trường nhập Tên đăng nhập / Mật khẩu, nút "ĐĂNG NHẬP", liên kết "Quên mật khẩu?" và "Đăng ký tài khoản chủ trọ mới".

#### 🔹 Bước A2: Đăng ký tài khoản Quản lý mới (Validation & Chống trùng)
* **Màn hình:** `DangNhapActivity` $\rightarrow$ Nhấn vào *"Đăng ký tài khoản chủ trọ mới"* $\rightarrow$ Mở `DangKyActivity`.
* **Thao tác thực hiện:**
  1. Nhập Họ và tên: `Nguyễn Văn Quản Lý`
  2. Nhập Số điện thoại: `0909999888`
  3. Nhập Email: `quanlymoi@gmail.com`
  4. Nhập Tên đăng nhập: `chutro99`
  5. Nhập Mật khẩu: `Admin123@`
  6. Nhấn nút **"ĐĂNG KÝ NGAY"**.
* **Cơ chế xử lý hệ thống:**
  * Kiểm tra định dạng dữ liệu: SĐT đúng 10 số bắt đầu bằng 0, mật khẩu tối thiểu 8 ký tự.
  * Kiểm tra trong bảng `taikhoan` xem `ten_dang_nhap` hoặc `so_dien_thoai` đã tồn tại chưa.
  * Băm mật khẩu bằng BCrypt (`work factor = 12`) và tạo mới tài khoản với vai trò `QUANLY`.
* **Kết quả hiển thị trực quan:** Hiển thị thông báo Toast xanh *"Đăng ký tài khoản thành công! Vui lòng đăng nhập"*, tự động đóng màn hình và điền sẵn username vào màn hình đăng nhập.

#### 🔹 Bước A3: Quên mật khẩu & Quy trình xác thực OTP 6 số
* **Màn hình:** `DangNhapActivity` $\rightarrow$ Nhấn *"Quên mật khẩu?"* $\rightarrow$ Mở `QuenMatKhauActivity`.
* **Thao tác thực hiện:**
  1. Nhập Số điện thoại: `0373819370` (SĐT của `chutro1`).
  2. Nhấn nút **"GỬI MÃ OTP"**.
  3. Hệ thống tạo mã OTP mẫu ngẫu nhiên 6 chữ số và hiển thị Dialog thông báo giả lập (VD: `Mã OTP xác thực của bạn là: 123456`).
  4. Màn hình tự động chuyển sang `XacThucOtpActivity`. Nhập đúng 6 chữ số `123456` $\rightarrow$ Nhấn **"XÁC NHẬN OTP"**.
  5. Màn hình chuyển tiếp sang `DatLaiMatKhauActivity`. Nhập Mật khẩu mới: `NewPassword123@` $\rightarrow$ Nhập lại mật khẩu $\rightarrow$ Nhấn **"CẬP NHẬT MẬT KHẨU"**.
* **Cơ chế xử lý hệ thống:** Lưu mã OTP và thời gian tạo vào 2 cột `ma_otp`, `thoi_gian_otp` của bảng `taikhoan`. Kiểm tra thời hạn hiệu lực không quá 5 phút. Khi người dùng nhập đúng mã, băm lại mật khẩu mới bằng BCrypt và lưu vào CSDL.
* **Kết quả hiển thị trực quan:** Thông báo Toast *"Đặt lại mật khẩu thành công! Vui lòng đăng nhập lại"* và quay trở về màn hình đăng nhập.

---

### PHẦN B: Kịch Bản Demo Dành Cho QUẢN LÝ / CHỦ NHÀ TRỌ

> 🔑 **Tài khoản đăng nhập demo:** `chutro1` | Mật khẩu: `Password123@`

#### 🔹 Bước B1: Khám phá Dashboard Trung tâm & Biểu đồ Trực quan
* **Màn hình:** `DangNhapActivity` $\rightarrow$ Nhập `chutro1` / `Password123@` $\rightarrow$ Nhấn "ĐĂNG NHẬP" $\rightarrow$ Mở `ManagerDashboardActivity`.
* **Thao tác thực hiện:**
  * Quan sát dòng chào đón: *"Xin chào, Huỳnh Đăng Khoa"*.
  * Xem 3 thẻ chỉ số nhanh ở phần đầu: **Tổng phòng (20)**, **Đang thuê (13)**, **Phòng trống (5)**.
  * Quan sát biểu đồ tròn **PieChartView** tỷ lệ lấp đầy phòng trọ: Hiển thị rõ **65% Lấp đầy** (với các lát màu: Đang thuê - xanh lá, Trống - cam, Đang sửa - đỏ).
  * Quan sát biểu đồ cột **BarChartView** thể hiện doanh thu các tháng gần nhất.
  * Xem thẻ cảnh báo đỏ/cam: Số lượng hóa đơn chưa thu tiền và phản ánh sự cố kỹ thuật đang chờ xử lý.
  * Thử chạm vào nút **Menu Drawer** (góc trên bên trái): Mở ngăn kéo điều hướng nhanh tất cả 10 phân hệ nghiệp vụ.
* **Cơ chế xử lý hệ thống:** Truy vấn tổng hợp từ các bảng `phongtro`, `hoadon`, `phanhoi` với điều kiện cô lập dữ liệu `WHERE id_quan_ly = ?`.

#### 🔹 Bước B2: Quản lý Phòng trọ — Lọc trạng thái, Tìm kiếm & Thêm phòng mới (CRUD)
* **Màn hình:** Tại Dashboard, chạm vào thẻ **"Phòng trọ"** (hoặc Bottom Navigation "Phòng trọ") $\rightarrow$ Mở `DanhSachPhongActivity`.
* **Thao tác thực hiện:**
  1. **Lọc trạng thái bằng Chip Filter:** Chạm lần lượt vào các chip:
     * Chạm Chip *"Phòng trống"*: Danh sách lọc tức thì chỉ còn 5 phòng (P.102, P.203, P.302, P.402, P.405) với badge cam `TRỐNG`.
     * Chạm Chip *"Đang thuê"*: Danh sách lọc chỉ còn 13 phòng có badge xanh dương `ĐANG THUÊ`.
     * Chạm Chip *"Tất cả"*: Danh sách phục hồi đầy đủ 20 phòng.
  2. **Tìm kiếm thời gian thực:** Nhập `10` vào ô tìm kiếm: Danh sách tự động lọc ra các phòng P.101, P.102, P.103, P.104, P.105.
  3. **Thêm phòng trọ mới (Create):**
     * Nhấn nút **"+"** trên thanh Toolbar hoặc nút **FloatingActionButton (+)** góc phải dưới $\rightarrow$ Mở `ThemSuaPhongActivity`.
     * Nhập Số phòng: `P.501`
     * Nhập Giá thuê gốc: `3200000` (Hệ thống tự động hiển thị gợi ý định dạng tiền tệ)
     * Nhập Diện tích: `28`
     * Nhập Sức chứa tối đa: `3`
     * Chọn Trạng thái: `Phòng trống (TRONG)`
     * Nhập Tiện nghi / Ghi chú: `Phòng tầng 5 thoáng mát, có ban công view đẹp, máy lạnh mới`
     * Nhấn nút **"LƯU PHÒNG TRỌ"**.
* **Cơ chế xử lý hệ thống:** Kiểm tra tính duy nhất qua ràng buộc `UNIQUE(id_quan_ly, so_phong)`. Nếu số phòng đã tồn tại, hiển thị cảnh báo lỗi. Thêm mới bản ghi vào bảng `phongtro` qua phương thức an toàn `insertWithOnConflict`.
* **Kết quả hiển thị trực quan:** Toast thông báo *"Thêm phòng trọ thành công!"*, màn hình quay lại danh sách phòng, phòng `P.501` xuất hiện ngay trong danh sách với badge màu cam `TRỐNG`.

#### 🔹 Bước B3: Chi tiết Phòng, Sửa đổi thông tin & Cấu hình Dịch vụ phòng
* **Màn hình:** Tại `DanhSachPhongActivity`, chạm vào thẻ phòng `P.501` vừa tạo $\rightarrow$ Mở `ChiTietPhongActivity`.
* **Thao tác thực hiện:**
  1. Xem chi tiết thông số phòng: Giá 3.200.000 đ/tháng, diện tích 28 m², sức chứa 3 người, trạng thái Trống.
  2. **Cấu hình dịch vụ cho phòng:** Chạm vào dòng *"Cài đặt dịch vụ phòng"* $\rightarrow$ Hộp thoại cài đặt dịch vụ mở ra:
     * Đánh dấu chọn: `Điện sinh hoạt` (Số lượng: 1)
     * Đánh dấu chọn: `Nước máy` (Số lượng: 1)
     * Đánh dấu chọn: `Wifi cáp quang` (Số lượng: 1)
     * Đánh dấu chọn: `Vệ sinh - Rác` (Số lượng: 1)
     * Đánh dấu chọn: `Giữ xe máy` $\rightarrow$ Nhập số lượng: `2`
     * Nhấn **"LƯU CẤU HÌNH"**.
  3. **Chỉnh sửa thông tin phòng (Update):**
     * Nhấn biểu tượng nút **Bút chì (Sửa)** trên thanh Toolbar $\rightarrow$ Mở `ThemSuaPhongActivity` với dữ liệu P.501 điền sẵn.
     * Sửa Giá thuê thành `3500000`.
     * Nhấn **"CẬP NHẬT PHÒNG TRỌ"**.
* **Cơ chế xử lý hệ thống:** Cập nhật bảng `phongtro` và lưu các liên kết dịch vụ vào bảng trung gian `phongtro_dichvu` qua Transaction an toàn.
* **Kết quả hiển thị trực quan:** Màn hình `ChiTietPhongActivity` tự động cập nhật: Đơn giá phòng hiển thị `3.500.000 đ/tháng`, danh sách dịch vụ đi kèm hiển thị đầy đủ Điện, Nước, Wifi, Rác và 2 xe máy.

#### 🔹 Bước B4: Quản lý Biểu phí Dịch vụ Tiện ích & Nút "Mẫu mặc định"
* **Màn hình:** Quay lại Dashboard $\rightarrow$ Chạm vào thẻ **"Dịch vụ"** $\rightarrow$ Mở `QuanLyDichVuActivity`.
* **Thao tác thực hiện:**
  1. Xem danh sách 6 dịch vụ hiện có: Điện sinh hoạt (3.500 đ/kWh), Nước máy (15.000 đ/Khối), Wifi cáp quang (50.000 đ/Phòng), Vệ sinh - Rác (30.000 đ/Phòng), Giữ xe máy (100.000 đ/Xe), Phí quản lý (50.000 đ/Phòng).
  2. **Thêm dịch vụ mới:** Nhấn nút **"+ Thêm mới"**:
     * Nhập Tên dịch vụ: `Giặt sấy tự động`
     * Chọn Đơn vị tính: `Tháng`
     * Nhập Đơn giá: `120000`
     * Để trống checkbox *"Dịch vụ đồng hồ"* (vì thu phí cố định hàng tháng).
     * Nhấn **"Lưu"**.
  3. **Khôi phục bộ dịch vụ chuẩn nhanh chóng:** Nhấn nút **"Mẫu mặc định"** trên thanh tiêu đề Toolbar $\rightarrow$ Hệ thống tự động kiểm tra và bù đắp các dịch vụ cơ bản thiết yếu nếu bị thiếu mà không làm mất dữ liệu hiện có.
* **Cơ chế xử lý hệ thống:** Thao tác trực tiếp với bảng `dichvu`. Ràng buộc `la_dich_vu_dong_ho = 1` được áp dụng cho Điện/Nước để sau này phục vụ tính toán chốt chỉ số công tơ.
* **Kết quả hiển thị trực quan:** Dịch vụ `Giặt sấy tự động` hiển thị ngay trên danh sách với mức giá `120.000 đ / Tháng`. Nút bấm "Mẫu mặc định" hiển thị rõ ràng, không bị che khuất chữ.

#### 🔹 Bước B5: Quản lý Hồ sơ Khách thuê & Cấp tài khoản Đăng nhập
* **Màn hình:** Quay lại Dashboard $\rightarrow$ Chạm thẻ **"Khách thuê"** $\rightarrow$ Mở `DanhSachKhachThueActivity`.
* **Thao tác thực hiện:**
  1. **Tìm kiếm khách thuê:** Nhập `Trần Duy Long` hoặc số CCCD `079203010280` $\rightarrow$ Thẻ khách thuê P.104 lập tức xuất hiện kèm số điện thoại liên hệ.
  2. **Thêm khách thuê mới:** Nhấn nút **"+"** $\rightarrow$ Mở `ThemSuaKhachThueActivity`:
     * Nhập Họ và tên: `Võ Hoàng Yến`
     * Nhập Số điện thoại: `0989112233`
     * Nhập Số CCCD: `079203099999`
     * Nhập Quê quán: `Tiền Giang`
     * Nhập Ngày sinh: `2003-09-15`
     * Nhấn **"LƯU HỒ SƠ MỚI"**.
  3. **Cấp tài khoản đăng nhập cho khách:**
     * Quay lại Dashboard $\rightarrow$ Chạm thẻ **"Tài khoản khách"** $\rightarrow$ Mở `QuanLyTaiKhoanNguoiThueActivity`.
     * Nhấn nút **"+ Cấp TK"** trên thanh Toolbar $\rightarrow$ Hộp thoại cấp tài khoản mở ra:
       * Nhập Họ tên: `Võ Hoàng Yến`
       * Nhập SĐT: `0989112233`
       * Nhập Tên đăng nhập: `khach99`
       * Nhập Mật khẩu: `Password123@`
       * Nhấn **"Cấp tài khoản"**.
  4. **Thử nghiệm tính năng Khóa / Mở khóa tài khoản:**
     * Tìm tài khoản `Bùi Thị Yến Nhi` (`khach18`). Nhận thấy dòng chữ trạng thái phòng hiển thị xám nghiêng: *"Chưa có phòng"*.
     * Nhấn nút màu đỏ **"Khóa TK"** $\rightarrow$ Xác nhận hộp thoại $\rightarrow$ Nút đổi màu xanh lá thành **"Mở khóa"** và trạng thái tài khoản chuyển sang `BI_KHOA`.
* **Cơ chế xử lý hệ thống:** Khi cấp tài khoản, hệ thống tự động băm mật khẩu bằng BCrypt, lưu vào `taikhoan`, đồng thời tự động dò theo số điện thoại để gán khóa ngoại `id_tai_khoan` vào hồ sơ trong bảng `khachthue`.
* **Kết quả hiển thị trực quan:** Tài khoản `khach99` được tạo thành công; tài khoản `khach18` bị khóa ngay lập tức và sẽ bị từ chối nếu cố tình đăng nhập.

#### 🔹 Bước B6: Lập Hợp đồng Thuê mới — Tự động cập nhật Trạng thái phòng
* **Màn hình:** Quay lại Dashboard $\rightarrow$ Chạm thẻ **"Hợp đồng"** $\rightarrow$ Mở `DanhSachHopDongActivity`.
* **Thao tác thực hiện:**
  1. Quan sát danh sách 17 hợp đồng (13 hợp đồng có badge xanh lá `HIỆU LỰC`, 4 hợp đồng có badge xám `ĐÃ THANH LÝ`).
  2. Nhấn nút **"+"** trên thanh Toolbar $\rightarrow$ Mở `LapHopDongActivity`.
  3. **Chọn Phòng trọ:** Mở Spinner Phòng trọ $\rightarrow$ Nhận thấy hệ thống chỉ hiển thị các phòng đang TRỐNG (P.102, P.203, P.302, P.402, P.405, P.501). Chọn phòng `P.501`.
  4. **Chọn Khách thuê:** Mở Spinner Khách thuê $\rightarrow$ Chọn khách `Võ Hoàng Yến`.
  5. **Nhập điều khoản:**
     * Ngày bắt đầu: `2026-11-01`
     * Ngày kết thúc: `2027-10-31` (Thời hạn 12 tháng)
     * Tiền đặt cọc: `3500000` (Tương đương 1 tháng tiền phòng)
     * Kỳ hạn đóng tiền: `1` (Hàng tháng)
     * Nhấn nút **"LẬP HỢP ĐỒNG THUÊ"**.
* **Cơ chế xử lý hệ thống:** Chạy Transaction SQLite: Thêm bản ghi mới vào bảng `hopdong` với trạng thái `HIEU_LUC`; đồng thời thực thi câu lệnh SQL cập nhật trạng thái của phòng `P.501` trong bảng `phongtro` từ `TRONG` sang `DANG_THUE`.
* **Kết quả hiển thị trực quan:** Toast *"Lập hợp đồng thành công!"*. Khi quay lại danh sách phòng, phòng `P.501` đã tự động đổi sang badge màu xanh dương `ĐANG THUÊ`.

#### 🔹 Bước B7: Chốt Chỉ số Điện Nước & Tự động Tính toán Tạo Hóa đơn tháng
* **Màn hình:** Quay lại Dashboard $\rightarrow$ Chạm thẻ **"Chốt điện nước"** $\rightarrow$ Mở `GhiChiSoDienNuocActivity`.
* **Thao tác thực hiện:**
  1. **Chọn phòng chốt cước:** Chọn Spinner phòng `Phòng P.101 (Trần Thị Thuê Phòng)`.
  2. **Kiểm tra tự động điền chỉ số cũ:** Hệ thống tự động truy vấn chỉ số tháng 10 của P.101 và tự điền: Điện cũ = `180`, Nước cũ = `36`!
  3. **Kiểm tra cơ chế chống ghi lùi số:** Thử nhập Điện mới = `150` (< 180) $\rightarrow$ Nhấn Tạo hóa đơn $\rightarrow$ Trường nhập liệu báo lỗi đỏ: *"Chỉ số điện mới phải lớn hơn hoặc bằng chỉ số cũ (180)"*.
  4. **Nhập chỉ số hợp lệ:**
     * Điện mới: `250` (Tiêu thụ: $250 - 180 = 70$ kWh)
     * Nước mới: `44` (Tiêu thụ: $44 - 36 = 8$ khối)
     * Kỳ cước: `11/2026`
     * Nhấn nút **"TẠO HÓA ĐƠN THÁNG"**.
* **Cơ chế xử lý hệ thống:**
  * Tính tiền điện: $70 \times 3.500 = 245.000$ đ.
  * Tính tiền nước: $8 \times 15.000 = 120.000$ đ.
  * Tiền phòng gốc P.101: $2.500.000$ đ.
  * Phí Wifi ($50.000$) + Rác ($30.000$) + 2 Xe máy ($200.000$).
  * Tổng hóa đơn: $2.500.000 + 245.000 + 120.000 + 50.000 + 30.000 + 200.000 = 3.145.000$ đ.
  * Thực thi Transaction chèn 1 dòng vào bảng `hoadon` và 5 dòng chi tiết tương ứng vào bảng `chitiethoadon`.
* **Kết quả hiển thị trực quan:** Thông báo Toast *"Tạo hóa đơn tháng 11/2026 thành công!"*, màn hình tự động chuyển sang `ChiTietHoaDonActivity` hiển thị chi tiết hóa đơn vừa lập.

#### 🔹 Bước B8: Quản lý Hóa đơn, Xác nhận Thu tiền & Chia sẻ Hóa đơn
* **Màn hình:** Quay lại Dashboard $\rightarrow$ Chạm thẻ **"Hóa đơn"** $\rightarrow$ Mở `DanhSachHoaDonActivity`.
* **Thao tác thực hiện:**
  1. Quan sát danh sách hóa đơn: Chuyển tab **"Chưa thu"** $\rightarrow$ Thấy hóa đơn tháng 11/2026 của P.101 với tổng tiền `3.145.000 đ` và badge cam `CHƯA THU`.
  2. Chạm vào hóa đơn này $\rightarrow$ Mở `ChiTietHoaDonActivity`:
     * Xem bảng kê minh bạch: Tiền phòng, Điện (180 $\rightarrow$ 250: 70 kWh = 245.000 đ), Nước (36 $\rightarrow$ 44: 8 m³ = 120.000 đ).
  3. **Thu tiền phòng (Update trạng thái thanh toán):**
     * Nhấn nút **"XÁC NHẬN ĐÃ THU TIỀN"** $\rightarrow$ Hộp thoại xác nhận *"Bạn có chắc chắn đã nhận đủ số tiền 3.145.000 đ cho phòng P.101?"*.
     * Nhấn **"Xác nhận đã thu"**.
  4. **Chia sẻ hóa đơn:** Nhấn nút **"Chia sẻ"** $\rightarrow$ Mở trình chia sẻ Android Share Sheet để gửi nội dung sao kê tiền phòng qua Zalo hoặc tin nhắn cho khách.
* **Cơ chế xử lý hệ thống:** Cập nhật cột `trang_thai_thanh_toan = 'DA_THU'` và gán `ngay_thanh_toan` bằng thời điểm hiện tại.
* **Kết quả hiển thị trực quan:** Badge hóa đơn chuyển ngay sang màu xanh lá `ĐÃ THU`, nút xác nhận thu tiền tự động ẩn đi, ghi nhận ngày thanh toán chính xác.

#### 🔹 Bước B9: Tiếp nhận & Cập nhật Xử lý Báo hỏng từ Khách trọ
* **Màn hình:** Quay lại Dashboard $\rightarrow$ Chạm thẻ **"Sự cố báo hỏng"** $\rightarrow$ Mở `XuLyPhanHoiActivity`.
* **Thao tác thực hiện:**
  1. Xem danh sách các phiếu phản ánh: Lọc tab *"Chờ xử lý"*, thấy phiếu: *"Vòi nước bồn rửa chén rò rỉ"* của phòng P.101.
  2. Chạm vào phiếu phản ánh này $\rightarrow$ Hộp thoại cập nhật tiến độ mở ra:
     * Chọn trạng thái mới: `Đang sửa chữa (DANG_SUA)`.
     * Nhấn **"Cập nhật"**.
  3. Khi sửa chữa xong, tiếp tục chạm vào phiếu $\rightarrow$ Chọn `Đã hoàn tất (HOAN_TAT)` $\rightarrow$ Nhấn **"Cập nhật"**.
* **Cơ chế xử lý hệ thống:** Cập nhật trường `trang_thai_xu_ly` trong bảng `phanhoi`.
* **Kết quả hiển thị trực quan:** Phiếu báo hỏng chuyển badge từ cam `CHỜ TIẾP NHẬN` sang xanh dương `ĐANG SỬA CHỮA`, và cuối cùng là xanh lá `ĐÃ XỬ LÝ XONG`.

#### 🔹 Bước B10: Báo cáo Thống kê Doanh thu & Tỷ lệ Lấp đầy
* **Màn hình:** Quay lại Dashboard $\rightarrow$ Chạm thẻ **"Báo cáo"** $\rightarrow$ Mở `ThongKeBaoCaoActivity`.
* **Thao tác thực hiện:**
  1. Xem biểu đồ Donut Doanh thu: So sánh trực quan giữa **Doanh thu đã thu thực tế** và **Số tiền còn nợ đọng chưa thu**.
  2. Xem biểu đồ Tỷ lệ phòng: Thống kê số lượng phòng đang thuê, phòng trống và phòng sửa chữa.
  3. Lọc theo tháng: Mở Spinner chọn kỳ cước cụ thể (VD: Tháng 09/2026, Tháng 10/2026 hoặc Tất cả thời gian) $\rightarrow$ Các số liệu tự động tính toán lại tức thì.
  4. Xem thông số rủi ro: Tổng tiền đặt cọc đang giữ của khách và số lượng hợp đồng sắp hết hạn trong vòng 30 ngày tới để chủ trọ chủ động gia hạn.
* **Cơ chế xử lý hệ thống:** Thực thi các câu lệnh SQL Aggregate (`SUM(tong_tien)`, `COUNT(*)`) nhóm theo điều kiện lọc thời gian.
* **Kết quả hiển thị trực quan:** Biểu đồ vẽ mượt mà, số liệu tài chính rõ ràng, hỗ trợ quản lý dòng tiền chuẩn xác.

---

### PHẦN C: Kịch Bản Demo Dành Cho NGƯỜI THUÊ / KHÁCH TRỌ

> 🔑 **Tài khoản đăng nhập demo:** `khach1` | Mật khẩu: `Password123@`

#### 🔹 Bước C1: Đăng nhập Người thuê & Trải nghiệm Trang chủ Khách trọ
* **Màn hình:** Đăng xuất khỏi tài khoản chủ trọ $\rightarrow$ Tại `DangNhapActivity`, nhập `khach1` / `Password123@` $\rightarrow$ Nhấn **"ĐĂNG NHẬP"** $\rightarrow$ Ứng dụng tự động chuyển đến `NguoiThueTrangChuActivity`.
* **Thao tác thực hiện:**
  1. Quan sát dòng chào đón: *"Xin chào, Trần Thị Thuê Phòng"*.
  2. Xem Thẻ thông tin phòng đang ở: Badge nổi bật **P.101**, giá thuê 2.500.000 đ/tháng, tiền đặt cọc 2.500.000 đ, diện tích 20 m², tiện nghi phòng có gác lửng, máy lạnh inverter.
  3. Quan sát thông tin Chủ trọ: Hiển thị tên chủ trọ và số điện thoại `0373819370`.
  4. Thử tính năng liên lạc nhanh:
     * Nhấn nút **"Gọi điện"**: Tự động mở ứng dụng cuộc gọi Android với số điện thoại chủ trọ điền sẵn.
     * Nhấn nút **"Nhắn tin"**: Tự động mở ứng dụng tin nhắn SMS gửi đến chủ trọ.
  5. Quan sát thẻ Hóa đơn gần nhất và tiến độ xử lý phản ánh mới nhất của phòng mình.
* **Cơ chế xử lý hệ thống:** Tự động đối soát tài khoản khách với hợp đồng đang có hiệu lực trong bảng `hopdong` để truy xuất phòng trọ và dữ liệu liên quan.

#### 🔹 Bước C2: Tra cứu Chi tiết Hợp đồng Thuê phòng
* **Màn hình:** Tại trang chủ khách trọ, chạm vào thẻ **"Hợp đồng thuê"** $\rightarrow$ Mở `NguoiThueHopDongActivity`.
* **Thao tác thực hiện:**
  * Xem toàn văn các thông số thỏa thuận thuê nhà: Phòng thuê (P.101), Ngày bắt đầu (01/01/2026), Ngày kết thúc (31/12/2026), Tiền đặt cọc (2.500.000 đ), Chu kỳ thanh toán (1 tháng/kỳ), Trạng thái (Đang có hiệu lực).
* **Kết quả hiển thị trực quan:** Giao diện thẻ phẳng rõ ràng, giúp khách thuê nắm rõ quyền lợi và thời hạn hợp đồng.

#### 🔹 Bước C3: Tra cứu Hóa đơn, Xem Bảng kê & Hướng dẫn Chuyển khoản
* **Màn hình:** Chạm vào thẻ **"Hóa đơn"** $\rightarrow$ Mở `NguoiThueHoaDonActivity` $\rightarrow$ Chạm xem hóa đơn tháng 10/2026 $\rightarrow$ Mở `ChiTietHoaDonActivity`.
* **Thao tác thực hiện:**
  1. Khách thuê xem bảng kê chi tiết minh bạch:
     * Chỉ số điện cũ: 120, chỉ số mới: 180 $\rightarrow$ Tiêu thụ 60 kWh $\times$ 3.500 đ = 210.000 đ.
     * Chỉ số nước cũ: 30, chỉ số mới: 36 $\rightarrow$ Tiêu thụ 6 khối $\times$ 15.000 đ = 90.000 đ.
     * Tiền phòng: 2.500.000 đ; Tiền Wifi: 50.000 đ; Tiền Rác: 30.000 đ.
  2. **Thanh toán chuyển khoản:** Nhấn nút **"HƯỚNG DẪN CHUYỂN KHOẢN"** $\rightarrow$ Hộp thoại hướng dẫn hiện ra:
     * Số tiền chính xác cần chuyển: `3.080.000 ₫`.
     * Cú pháp nội dung chuyển khoản rõ ràng: `TT Phong P.101 10/2026`.
     * Ghi chú: Sau khi chuyển tiền, chủ trọ sẽ kiểm tra và xác nhận hóa đơn.
* **Cơ chế xử lý hệ thống:** Tự động phân định vai trò người dùng trong `SessionManager`: Nếu là Quản lý thì hiện nút *"Xác nhận đã thu"*; nếu là Khách thuê thì chuyển thành nút *"Hướng dẫn chuyển khoản"*.

#### 🔹 Bước C4: Tra cứu Bảng giá Dịch vụ Tòa nhà
* **Màn hình:** Tại trang chủ, chạm vào thẻ **"Bảng giá dịch vụ"** $\rightarrow$ Mở `NguoiThueDichVuActivity`.
* **Thao tác thực hiện:** Xem danh sách toàn bộ các loại phí đang được chủ nhà áp dụng: Đơn giá điện (3.500 đ/kWh), Đơn giá nước (15.000 đ/Khối), Wifi (50.000 đ/Phòng), Giữ xe máy (100.000 đ/Xe)...
* **Kết quả hiển thị trực quan:** Minh bạch thông tin, ngăn chặn tình trạng thu tiền dịch vụ sai quy định.

#### 🔹 Bước C5: Gửi Báo hỏng Sự cố Cơ sở vật chất bằng Tag nhanh & Theo dõi Tiến độ
* **Màn hình:** Tại trang chủ, chạm vào thẻ **"Gửi phản ánh"** $\rightarrow$ Mở `GuiPhanHoiActivity`.
* **Thao tác thực hiện:**
  1. Thử chạm vào các nút Tag phân loại nhanh ở trên:
     * Chạm tag `[Máy lạnh]`: Ô tiêu đề tự động điền: *"[Máy lạnh] Sự cố máy lạnh"*.
     * Chạm tag `[Nước]`: Ô tiêu đề đổi thành: *"[Nước] Sự cố đường nước"*.
     * Chạm tag `[Điện]`: Ô tiêu đề đổi thành: *"[Điện] Sự cố hệ thống điện"*.
  2. Nhập Nội dung chi tiết: `Bóng đèn ban công phòng 101 bị chớp tắt liên tục, nhờ chú chủ trọ qua thay giúp con bóng mới.`
  3. Nhấn nút **"GỬI PHẢN ÁNH SỰ CỐ"**.
  4. Quan sát danh sách *"Lịch sử phản ánh của bạn"* ở nửa dưới màn hình.
* **Cơ chế xử lý hệ thống:** Lưu phiếu phản ánh mới vào bảng `phanhoi` với trạng thái mặc định `CHO_XU_LY` gắn liền với mã phòng và mã khách thuê.
* **Kết quả hiển thị trực quan:** Toast *"Gửi phản ánh sự cố thành công!"*, phiếu báo hỏng lập tức xuất hiện ngay đầu danh sách lịch sử với badge cam `CHỜ TIẾP NHẬN`.

#### 🔹 Bước C6: Hồ sơ Cá nhân, Đổi mật khẩu & Đăng xuất
* **Màn hình:** Chạm vào biểu tượng Avatar góc trên bên phải $\rightarrow$ Mở `HoSoCaNhanActivity`.
* **Thao tác thực hiện:**
  * Xem thông tin cá nhân: Họ tên, Tên đăng nhập, Số điện thoại, Vai trò (Khách thuê).
  * Chạm nút **"Đổi mật khẩu"** $\rightarrow$ Nhập mật khẩu hiện tại và mật khẩu mới $\rightarrow$ Cập nhật mật khẩu an toàn.
  * Nhấn nút **"ĐĂNG XUẤT"** $\rightarrow$ Ứng dụng xóa sạch dữ liệu phiên mã hóa trong Keystore và đưa người dùng an toàn trở lại màn hình Đăng nhập.

---

## 🏗️ Cấu Trúc Thư Mục Dự Án (Project Architecture)

Dự án được tổ chức gọn gàng, rõ ràng theo chuẩn Android Studio Gradle Kotlin DSL, phân tách mạch lạc giữa tầng Dữ liệu (SQLite / DataSources), Mô hình thực thể (Models), Tầng giao diện (Activities & Adapters) và Quản lý phiên (Session Management).

### 1. Tổng quan thư mục gốc (Root Workspace)

```
Android_RoomRentalManagement/
│
├── Docs/                                    # Thư mục lưu trữ tài liệu báo cáo & nghiên cứu
│   ├── Report.md                            # Báo cáo toàn văn Chương 1 (Bài toán, Use Case, Screen Flow, ERD)
│   ├── source_data.xlsx                     # Dữ liệu nguồn Excel (danh sách sinh viên nạp vào SQLite)
│   ├── Nhom4_Chuong1.docx                   # Bản thảo tài liệu đồ án định dạng Word
│   ├── CODING_RULES.md                      # Quy tắc lập trình và tiêu chuẩn kỹ thuật
│   ├── Roomzy_UseCase_1.drawio              # Sơ đồ Use Case thiết kế trên Draw.io
│   ├── LapTrinhDiDongTrenMoiTruongAndroid_LeVanHanh.md   # Bản Markdown giáo trình Android tham khảo
│   └── LapTrinhDiDongTrenMoiTruongAndroid_LeVanHanh.pdf  # Bản PDF giáo trình Android tham khảo
│
├── Roomzy/                                  # Mã nguồn dự án Android Studio
│   ├── app/                                 # Module ứng dụng chính
│   │   ├── src/
│   │   │   ├── main/
│   │   │   │   ├── AndroidManifest.xml      # Khai báo cấu hình ứng dụng, 28 Activity, Theme Material 3
│   │   │   │   ├── java/com/rbys/roomzy/    # Toàn bộ mã nguồn Java của ứng dụng (59 lớp)
│   │   │   │   └── res/                     # Tài nguyên giao diện (Layouts, Drawables, Values)
│   │   │   ├── androidTest/                 # Kiểm thử tự động trên thiết bị (Espresso)
│   │   │   └── test/                        # Kiểm thử đơn vị cục bộ (JUnit)
│   │   └── build.gradle.kts                 # Cấu hình build & thư viện phụ thuộc của module app
│   │
│   ├── gradle/
│   │   ├── libs.versions.toml               # Gradle Version Catalog tập trung phiên bản thư viện
│   │   └── wrapper/                         # Gradle Wrapper (Gradle 9.8)
│   ├── build.gradle.kts                     # Cấu hình build cấp dự án (Project level)
│   ├── settings.gradle.kts                  # Cấu hình repositories và module liên kết (:app)
│   ├── gradle.properties                    # Thuộc tính cấu hình JVM arguments và bộ nhớ
│   ├── gradlew / gradlew.bat                # Kịch bản dòng lệnh chạy Gradle Wrapper
│   └── .gitignore                           # Quy tắc loại trừ tệp đẩy lên Git
│
├── .gitignore                               # Quy tắc loại trừ tệp ở cấp workspace
└── README.md                                # Tài liệu hướng dẫn tổng quan dự án
```

---

### 2. Chi tiết Gói Mã Nguồn Java (`Roomzy/app/src/main/java/com/rbys/roomzy/`)

Mã nguồn ứng dụng bao gồm **59 lớp Java** được tổ chức theo cấu trúc phân tầng (Package Modular Layout) rõ ràng, khoa học:

```
com.rbys.roomzy/
│
├── MainActivity.java                        # Entry point: Nạp dữ liệu mẫu ban đầu, kiểm tra Session điều hướng
│
├── model/                                   # CÁC LỚP THỰC THỂ DỮ LIỆU (9 POJO MODELS)
│   ├── TaiKhoan.java                        # Model tài khoản người dùng và vai trò (QUANLY / NGUOITHUE)
│   ├── PhongTro.java                        # Model thông tin phòng, giá thuê gốc, diện tích, sức chứa
│   ├── KhachThue.java                       # Model thông tin cá nhân khách thuê, số CCCD, ngày sinh, quê quán
│   ├── HopDong.java                         # Model điều khoản hợp đồng, ngày bắt đầu/kết thúc, tiền cọc
│   ├── DichVu.java                          # Model dịch vụ tiện ích, đơn giá, đơn vị tính, cờ dịch vụ đồng hồ
│   ├── PhongTroDichVu.java                  # Model liên kết phòng trọ và dịch vụ tiện ích kèm số lượng
│   ├── HoaDon.java                          # Model hóa đơn tổng hợp tháng, tiền thanh toán, trạng thái thu
│   ├── ChiTietHoaDon.java                   # Model từng dòng chi tiết dịch vụ cấu thành nên tổng hóa đơn
│   └── PhanHoi.java                         # Model phiếu báo cáo sự cố kỹ thuật cơ sở vật chất
│
├── data/                                    # TẦNG DỮ LIỆU & NẠP SEED DATA (10 DATA CLASSES)
│   ├── DBHelper.java                        # Quản lý vòng đời SQLite (roomzy.db, v7, 9 bảng, bật foreign_keys)
│   ├── DatabaseSeeder.java                  # Tự động nạp 60 tài khoản, 20 phòng, hợp đồng, hóa đơn, sự cố
│   ├── TaiKhoanDataSource.java              # Nghiệp vụ tài khoản: Đăng ký, đăng nhập (BCrypt), OTP, khóa/mở khóa
│   ├── PhongTroDataSource.java              # Thao tác phòng trọ: CRUD, lọc phòng trống/đang thuê, thống kê số lượng
│   ├── KhachThueDataSource.java             # Quản lý khách thuê: CRUD hồ sơ, kiểm tra trùng CCCD, tìm kiếm
│   ├── HopDongDataSource.java               # Hợp đồng thuê: Lập hợp đồng, cập nhật trạng thái phòng, thanh lý
│   ├── DichVuDataSource.java                # Danh mục dịch vụ: CRUD đơn giá điện, nước, internet, rác theo chủ trọ
│   ├── PhongTroDichVuDataSource.java        # Quản lý gán cấu hình dịch vụ theo từng phòng trọ
│   ├── HoaDonDataSource.java                # Hóa đơn & chi tiết: Tính tiền điện nước, lập hóa đơn, xác nhận thu tiền
│   └── PhanHoiDataSource.java               # Phản hồi sự cố: Tiếp nhận báo hỏng, cập nhật tiến độ xử lý
│
├── adapter/                                 # CÁC BỘ ADAPTER HIỂN THỊ RECYCLERVIEW (6 ADAPTERS)
│   ├── PhongTroAdapter.java                 # Adapter hiển thị thẻ phòng trọ kèm badge màu trạng thái
│   ├── KhachThueAdapter.java                # Adapter hiển thị thẻ khách thuê kèm SĐT và CCCD
│   ├── HopDongAdapter.java                  # Adapter hiển thị danh sách hợp đồng thuê nhà
│   ├── HoaDonAdapter.java                   # Adapter hiển thị thẻ hóa đơn tháng kèm trạng thái thanh toán
│   ├── DichVuAdapter.java                   # Adapter hiển thị danh sách biểu phí dịch vụ tiện ích
│   └── PhanHoiAdapter.java                  # Adapter hiển thị phiếu phản ánh sự cố kèm tiến độ xử lý
│
├── util/                                    # TIỆN ÍCH DÙNG CHUNG (5 UTILITIES)
│   ├── SessionManager.java                  # Quản lý phiên làm việc bằng EncryptedSharedPreferences (AES-256)
│   ├── AppFormatUtils.java                  # Tiện ích định dạng tiền tệ VNĐ, ngày tháng, số đo lường
│   ├── BarChartView.java                    # Custom View vẽ biểu đồ cột doanh thu trực quan
│   ├── PieChartView.java                    # Custom View vẽ biểu đồ tròn / Donut tỷ lệ phòng và doanh thu
│   └── EmailHelper.java                     # Hỗ trợ gửi thư điện tử thông báo
│
└── ui/                                      # TẦNG GIAO DIỆN & ĐIỀU KHIỂN (28 ACTIVITIES)
    ├── BaseActivity.java                    # Lớp Activity cơ sở: Tự động ẩn bàn phím ảo khi chạm ngoài EditText
    │
    ├── auth/                                # PHÂN HỆ XÁC THỰC & HỒ SƠ (7 ACTIVITIES)
    │   ├── DangNhapActivity.java            # Màn hình đăng nhập, phân luồng theo vai trò người dùng
    │   ├── DangKyActivity.java              # Màn hình đăng ký tài khoản Quản lý mới (kiểm tra trùng username/SĐT)
    │   ├── QuenMatKhauActivity.java         # Màn hình nhập số điện thoại để tạo mã OTP ngẫu nhiên 6 chữ số
    │   ├── XacThucOtpActivity.java          # Màn hình đối soát mã OTP 6 số (thời hạn hiệu lực 5 phút)
    │   ├── DatLaiMatKhauActivity.java       # Màn hình thiết lập mật khẩu mới sau khi xác thực OTP thành công
    │   ├── DoiMatKhauActivity.java          # Màn hình đổi mật khẩu định kỳ trong ứng dụng
    │   └── HoSoCaNhanActivity.java          # Màn hình xem và cập nhật thông tin cá nhân (họ tên, số điện thoại)
    │
    ├── manager/                             # PHÂN HỆ QUẢN LÝ / CHỦ TRỌ (15 ACTIVITIES)
    │   ├── ManagerDashboardActivity.java    # Dashboard trung tâm: Thống kê nhanh, biểu đồ Donut/Bar, Menu ngăn kéo
    │   ├── DanhSachPhongActivity.java       # Quản lý danh mục phòng: Tìm kiếm, lọc theo chip trạng thái (Trống/Thuê)
    │   ├── ThemSuaPhongActivity.java        # Form thêm mới hoặc cập nhật thông tin phòng trọ
    │   ├── ChiTietPhongActivity.java        # Bảng chi tiết phòng, khách thuê, cài đặt dịch vụ áp dụng cho phòng
    │   ├── DanhSachKhachThueActivity.java   # Danh bạ khách thuê: Tìm kiếm theo tên, CCCD, số điện thoại
    │   ├── ThemSuaKhachThueActivity.java    # Form thêm mới / cập nhật hồ sơ khách thuê và số CCCD
    │   ├── DanhSachHopDongActivity.java     # Danh sách hợp đồng thuê nhà kèm trạng thái hiệu lực
    │   ├── LapHopDongActivity.java          # Form lập hợp đồng thuê mới, liên kết phòng trống và khách thuê
    │   ├── GhiChiSoDienNuocActivity.java    # Chốt chỉ số điện nước định kỳ, tự động kiểm tra chống ghi lùi số
    │   ├── DanhSachHoaDonActivity.java      # Danh sách hóa đơn tháng, lọc theo trạng thái Đã thu / Chưa thu
    │   ├── ChiTietHoaDonActivity.java       # Bảng kê chi tiết từng khoản mục, xác nhận thu tiền & chia sẻ hóa đơn
    │   ├── QuanLyDichVuActivity.java        # Quản lý biểu phí dịch vụ, thêm/sửa dịch vụ, nút mẫu mặc định
    │   ├── QuanLyTaiKhoanNguoiThueActivity.java # Quản lý tài khoản khách trọ, cấp tài khoản mới, khóa/mở khóa TK
    │   ├── XuLyPhanHoiActivity.java         # Danh sách báo hỏng từ khách và cập nhật tiến độ xử lý sửa chữa
    │   └── ThongKeBaoCaoActivity.java       # Báo cáo tài chính: Doanh thu đã thu, còn nợ và tỷ lệ lấp đầy phòng trọ
    │
    └── tenant/                              # PHÂN HỆ NGƯỜI THUÊ / KHÁCH TRỌ (5 ACTIVITIES)
        ├── NguoiThueTrangChuActivity.java   # Trang chủ khách thuê: Thông tin phòng đang ở, liên hệ chủ trọ, tiện ích
        ├── NguoiThueHopDongActivity.java    # Tra cứu điều khoản hợp đồng thuê nhà đã ký kết
        ├── NguoiThueHoaDonActivity.java     # Tra cứu danh sách hóa đơn, xem chi tiết và hướng dẫn chuyển khoản
        ├── NguoiThueDichVuActivity.java     # Xem biểu phí dịch vụ tiện ích đang áp dụng của tòa nhà
        └── GuiPhanHoiActivity.java          # Biểu mẫu gửi phiếu báo sự cố hỏng hóc kèm các tag phân loại nhanh
```

---

### 3. Chi tiết Tài Nguyên Giao Diện (`Roomzy/app/src/main/res/`)

Giao diện ứng dụng được thiết kế hoàn toàn bằng XML theo ngôn ngữ thiết kế **Material Design 3**:

```
res/
├── layout/                                  # 34 BỐ CỤC GIAO DIỆN XML CHUẨN FLAT
│   ├── [MÀN HÌNH CHÍNH & XÁC THỰC]
│   │   ├── activity_main.xml                # Màn hình Splash / Loader khởi tạo
│   │   ├── activity_dang_nhap.xml           # Giao diện đăng nhập
│   │   ├── activity_dang_ky.xml             # Giao diện đăng ký tài khoản quản lý
│   │   ├── activity_quen_mat_khau.xml       # Giao diện nhập SĐT lấy lại mật khẩu
│   │   ├── activity_xac_thuc_otp.xml        # Giao diện nhập mã OTP 6 số
│   │   ├── activity_dat_lai_mat_khau.xml    # Giao diện tạo mật khẩu mới
│   │   ├── activity_doi_mat_khau.xml        # Giao diện đổi mật khẩu
│   │   └── activity_ho_so_ca_nhan.xml       # Giao diện xem / sửa hồ sơ cá nhân
│   │
│   ├── [GIAO DIỆN QUẢN LÝ / CHỦ TRỌ]
│   │   ├── activity_manager_dashboard.xml   # Dashboard tổng quan với thẻ thống kê CardView & Biểu đồ
│   │   ├── activity_danh_sach_phong.xml     # Danh sách phòng kèm ô tìm kiếm & chip lọc
│   │   ├── activity_them_sua_phong.xml      # Biểu mẫu nhập liệu phòng trọ
│   │   ├── activity_chi_tiet_phong.xml      # Bảng chi tiết phòng, người ở & cài đặt dịch vụ
│   │   ├── activity_danh_sach_khach_thue.xml# Danh sách khách thuê
│   │   ├── activity_them_sua_khach_thue.xml # Biểu mẫu thêm / sửa hồ sơ khách thuê
│   │   ├── activity_danh_sach_hop_dong.xml  # Danh sách hợp đồng thuê
│   │   ├── activity_lap_hop_dong.xml        # Form lập hợp đồng mới với Spinner phòng & khách
│   │   ├── activity_ghi_chi_so_dien_nuoc.xml# Form ghi chỉ số điện nước kỳ mới
│   │   ├── activity_danh_sach_hoa_don.xml   # Danh sách hóa đơn tháng
│   │   ├── activity_chi_tiet_hoa_don.xml    # Bảng kê chi tiết từng dòng dịch vụ
│   │   ├── activity_quan_ly_dich_vu.xml     # Quản lý biểu phí dịch vụ & nút Mẫu mặc định
│   │   ├── activity_quan_ly_tai_khoan_nguoi_thue.xml # Quản lý tài khoản khách thuê & cấp tài khoản
│   │   ├── activity_xu_ly_phan_hoi.xml      # Giao diện tiếp nhận & cập nhật xử lý sự cố
│   │   └── activity_thong_ke_bao_cao.xml    # Báo cáo doanh thu & tỷ lệ lấp đầy
│   │
│   ├── [GIAO DIỆN NGƯỜI THUÊ / KHÁCH TRỌ]
│   │   ├── activity_nguoi_thue_trang_chu.xml# Trang chủ khách trọ với thông tin phòng & hóa đơn gần nhất
│   │   ├── activity_nguoi_thue_hop_dong.xml # Tra cứu điều khoản hợp đồng của người thuê
│   │   ├── activity_nguoi_thue_hoa_don.xml  # Xem chi tiết hóa đơn tháng của phòng trọ
│   │   ├── activity_nguoi_thue_dich_vu.xml  # Xem biểu phí dịch vụ tòa nhà của khách thuê
│   │   └── activity_gui_phan_hoi.xml        # Form gửi sự cố hỏng hóc kỹ thuật kèm tag nhanh
│   │
│   ├── [HỘP THOẠI DIALOG TÙY BIẾN]
│   │   ├── dialog_cap_tai_khoan.xml         # Dialog nhập thông tin cấp tài khoản người thuê
│   │   └── dialog_them_sua_dich_vu.xml      # Dialog nhập thông tin biểu phí dịch vụ
│   │
│   └── [ITEM BỐ CỤC CHO RECYCLERVIEW]
│       ├── item_phong_tro.xml               # Layout thẻ phòng trọ (số phòng, giá, trạng thái)
│       ├── item_khach_thue.xml              # Layout thẻ khách thuê (họ tên, SĐT, CCCD)
│       ├── item_hop_dong.xml                # Layout thẻ hợp đồng (phòng, khách, thời hạn, cọc)
│       ├── item_hoa_don.xml                 # Layout thẻ hóa đơn (tháng/năm, tổng tiền, trạng thái)
│       ├── item_dich_vu.xml                 # Layout thẻ dịch vụ (tên dịch vụ, đơn giá, đơn vị tính)
│       ├── item_tai_khoan_nguoi_thue.xml    # Layout thẻ tài khoản khách (username, phòng, nút khóa)
│       └── item_phan_hoi.xml                # Layout thẻ phản ánh (tiêu đề, ngày gửi, trạng thái)
│
├── drawable/                                # HÌNH NỀN VECTOR & CARD STYLING
│   ├── bg_card_rounded.xml                  # Nền bo góc CardView với viền nhẹ
│   ├── bg_circle_primary.xml                # Nền tròn điểm nhấn màu thương hiệu
│   ├── bg_gradient_primary.xml              # Nền chuyển sắc Gradient thanh tiêu đề AppBar
│   ├── bg_status_blue.xml                   # Badge trạng thái màu xanh dương (Chờ xử lý / Đang thuê)
│   ├── bg_status_green.xml                  # Badge trạng thái màu xanh lá (Trống / Đã thu / Hoàn tất)
│   ├── bg_status_orange.xml                 # Badge trạng thái màu cam (Sửa chữa / Chưa thu)
│   └── bg_status_red.xml                    # Badge trạng thái màu đỏ (Hết hạn / Khẩn cấp)
│
└── values/                                  # TÀI NGUYÊN GIÁ TRỊ TẬP TRUNG
    ├── colors.xml                           # Bảng màu Material 3 (primary: #1565C0, secondary: #00897B)
    ├── strings.xml                          # Khai báo tên ứng dụng (`Roomzy`)
    ├── themes.xml                           # Theme Material 3 sáng (`Theme.Roomzy`)
    └── values-night/themes.xml              # Cấu hình Theme chế độ tối (Night Mode)
```

---

## 🛠️ Công Nghệ & Thư Viện Sử Dụng (Tech Stack)

| Thành phần | Phiên bản / Thư viện | Vai trò kỹ thuật & Lý do sử dụng |
|:---|:---|:---|
| **Ngôn ngữ lập trình** | **Java 11 (JDK 11)** | Ngôn ngữ nền tảng theo chuẩn giáo trình Android đại học, cú pháp tường minh, ổn định cao. |
| **Android SDK** | **Min SDK 26 $\rightarrow$ Target SDK 37** | Tương thích từ Android 8.0 Oreo đến phiên bản Android mới nhất (Android 15+ / API 37). |
| **Giao diện (UI)** | **Material Design 3 (`1.14.0`)** | Cung cấp hệ thống Material Component chuẩn Google: `MaterialCardView`, `TextInputEditText`, `LinearProgressIndicator`, màu sắc hài hòa. |
| **Bố cục màn hình** | **ConstraintLayout (`2.2.2`)** | Thiết kế giao diện phẳng, tối ưu hiệu năng render không lồng ghép View sâu, hỗ trợ responsive tốt. |
| **Danh sách cuộn** | **RecyclerView + Custom Adapters** | Tái sử dụng ViewHolder mượt mà cho danh sách phòng, hợp đồng, hóa đơn và sự cố. |
| **Cơ sở dữ liệu** | **SQLite nhúng (`SQLiteOpenHelper` v7)** | Thiết kế CSDL quan hệ chuẩn 3NF, lưu trữ cục bộ không phụ thuộc Internet, toàn vẹn dữ liệu với `PRAGMA foreign_keys=ON;`. |
| **Bảo mật mật khẩu** | **BCrypt (`at.favre.lib:bcrypt:0.10.2`)** | Thuật toán băm một chiều mật khẩu an toàn với Salt tự sinh (work factor = 12), chống tấn công Rainbow Table. |
| **Bảo mật phiên lưu trữ** | **AndroidX Security Crypto (`1.1.0-alpha06`)** | Quản lý phiên đăng nhập an toàn bằng `EncryptedSharedPreferences` bảo vệ bởi Android Keystore (AES-256). |
| **Build System** | **Gradle 9.8 + AGP 9.4.1** | Hệ thống biên dịch hiện đại nhất với Kotlin DSL (`.gradle.kts`) và Gradle Version Catalog (`libs.versions.toml`). |

---

## 🔒 Quy Chuẩn An Toàn & Bảo Mật Ứng Dụng

1. **Phân quyền vai trò người dùng (RBAC):** Tách bạch hoàn toàn không gian làm việc giữa **Quản lý (`QUANLY`)** và **Người thuê (`NGUOITHUE`)**. Hệ thống kiểm tra vai trò lưu trong `SessionManager` trước khi cho phép truy cập bất kỳ màn hình nào.
2. **Cô lập dữ liệu nhiều chủ trọ (`id_quan_ly`):** Mọi truy vấn về phòng trọ, biểu phí dịch vụ, hợp đồng và hóa đơn đều bắt buộc kiểm tra điều kiện `WHERE id_quan_ly = ?`, ngăn chặn rủi ro lộ dữ liệu chéo giữa các nhà trọ.
3. **Phòng chống tấn công SQL Injection:** 100% các câu lệnh truy vấn dữ liệu được thực thi thông qua **Parameterized Queries** với mảng đối số `selectionArgs`, hoặc sử dụng phương thức an toàn của SQLite (`db.query()`, `db.insertWithOnConflict()`, `db.update()`, `db.delete()`). Tuyệt đối không nối chuỗi thô.
4. **Mã hóa băm mật khẩu một chiều:** Sử dụng thư viện BCrypt tiêu chuẩn công nghiệp với hệ số phức tạp 12 rounds (`hashToString(12, password.toCharArray())`), đảm bảo mật khẩu người dùng không bao giờ lưu trữ dưới dạng văn bản thuần (plain-text).
5. **Bảo vệ an toàn phiên làm việc:** Dữ liệu phiên được mã hóa hai lớp bằng `EncryptedSharedPreferences` (AES-256-SIV cho khóa và AES-256-GCM cho giá trị). Tự động xóa sạch phiên khi người dùng chọn Đăng xuất.
6. **Ràng buộc toàn vẹn cơ sở dữ liệu:** Kích hoạt tính năng khóa ngoại của SQLite (`PRAGMA foreign_keys=ON;`), thiết lập quy tắc xóa tầng liên đới (`ON DELETE CASCADE`) cho các bảng phụ thuộc và cơ chế chống ghi lùi chỉ số công tơ điện nước.

---

## 🚀 Hướng Dẫn Cài Đặt & Khởi Chạy (Getting Started)

### Yêu cầu môi trường
* **Android Studio:** Phiên bản Hedgehog (2023.1.1+), Ladybug (2024.2+) hoặc mới hơn.
* **JDK:** Java Development Kit phiên bản 11 hoặc 17 (khuyến nghị dùng JetBrains Runtime tích hợp sẵn trong Android Studio).
* **Android SDK:** Đã cài đặt Android SDK Platform 34 hoặc 35+ qua SDK Manager.
* **Thiết bị:** Máy ảo Android Emulator (Android 8.0 / API 26 trở lên) hoặc Thiết bị thật bật chế độ *USB Debugging*.

### Các bước khởi chạy chi tiết
1. **Clone repository về máy tính:**
   ```bash
   git clone https://github.com/imkhoaformrbys/Android_RoomRentalManagement.git
   ```
2. **Mở dự án trong Android Studio:**
   * Khởi động Android Studio, chọn **File** $\rightarrow$ **Open...**
   * **Lưu ý quan trọng:** Hãy chọn trực tiếp thư mục `Roomzy/` (thư mục con chứa tệp `settings.gradle.kts` và `build.gradle.kts`) để Android Studio nhận diện đúng cấu trúc dự án.
3. **Đồng bộ hóa Gradle (Gradle Sync):**
   * Chờ Android Studio tự động tải các gói phụ thuộc từ Google Maven và Maven Central.
   * Khi thanh tiến trình hoàn tất với thông báo `BUILD SUCCESSFUL`, dự án đã sẵn sàng.
4. **Biên dịch và Chạy ứng dụng:**
   * Chọn thiết bị máy ảo hoặc thiết bị thật trên thanh công cụ.
   * Nhấn nút **Run** (biểu tượng ▶️ xanh lá) hoặc nhấn tổ hợp phím `Shift + F10`.
   * Đăng nhập với tài khoản mẫu `chutro1` / `Password123@` (Chủ trọ) hoặc `khach1` / `Password123@` (Khách thuê) để bắt đầu trải nghiệm!

---

## 👨‍💻 Thành Viên Thực Hiện Đề Tài

*Đơn vị: Trường Đại học Thủ Dầu Một — Khoa Công nghệ Thông tin*  
*Học phần: Phát triển ứng dụng trên thiết bị di động (PT_UDDD)*  
*Nhóm thực hiện: Nhóm 4 — Roomzy*

| STT | MSSV | Họ và tên | Vai trò chính | Trách nhiệm chính trong dự án |
|:---:|:---:|:---|:---|:---|
| 1 | **2324802010254** | **Huỳnh Đăng Khoa** | **Nhóm trưởng (Leader)**<br>Database Developer<br>Android Developer | • Thiết kế cấu trúc CSDL SQLite `DBHelper` đạt chuẩn 3NF và khóa ngoại `PRAGMA`.<br>• Xây dựng toàn bộ các tầng `*DataSource` thao tác cơ sở dữ liệu.<br>• Hiện thực cơ chế bảo mật: Mã hóa mật khẩu BCrypt, SessionManager AES-256.<br>• Hiện thực toàn diện phân hệ Quản lý: Phòng trọ, Điện nước, Lập & thu hóa đơn.<br>• Xây dựng bộ nạp dữ liệu mẫu `DatabaseSeeder`, quản lý mã nguồn Git. |
| 2 | **2324802010265** | **Đỗ Tuấn Kiệt** | **Thư ký (Reporter)**<br>Presenter<br>Android Developer | • Phân tích yêu cầu bài toán, xây dựng tài liệu Use Case và kịch bản luồng màn hình.<br>• Thiết kế toàn bộ hệ thống giao diện Layout XML theo chuẩn Material Design 3.<br>• Hiện thực phân hệ Xác thực (Đăng nhập, Đăng ký, Quên mật khẩu OTP, Đổi mật khẩu).<br>• Hiện thực phân hệ Khách thuê, Danh bạ khách, Hợp đồng & Phản ánh sự cố.<br>• Biên soạn tài liệu thuyết minh báo cáo đồ án và slide thuyết trình. |

---

> 📌 *Chi tiết đầy đủ về toàn bộ nội dung thuyết minh học thuật, sơ đồ ca sử dụng và đặc tả dữ liệu, vui lòng xem tại:* **[Docs/Report.md](Docs/Report.md)**
