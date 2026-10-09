# 🏠 Roomzy — Ứng Dụng Quản Lý Nhà Trọ Thông Minh Trên Android

[![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?style=flat&logo=android&logoColor=white)](https://developer.android.com)
[![Language](https://img.shields.io/badge/Language-Java%2011-ED8B00?style=flat&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Min SDK](https://img.shields.io/badge/Min%20SDK-26%20(Android%208.0)-blue?style=flat)]()
[![Target SDK](https://img.shields.io/badge/Target%20SDK-37-informational?style=flat)]()
[![UI](https://img.shields.io/badge/UI-Material%20Design%203-7F52FF?style=flat&logo=material-design&logoColor=white)](https://m3.material.io)
[![Database](https://img.shields.io/badge/Database-SQLite%20(3NF)-003B57?style=flat&logo=sqlite&logoColor=white)](https://www.sqlite.org)
[![Build](https://img.shields.io/badge/Build-Gradle%20Kotlin%20DSL-02303A?style=flat&logo=gradle&logoColor=white)](https://gradle.org)

> **Roomzy** là giải pháp số hóa toàn diện quy trình vận hành và quản lý nhà trọ độc lập trên nền tảng di động Android. Ứng dụng kết nối trực tiếp hai tác nhân cốt lõi: **Quản lý (Chủ nhà trọ)** và **Người thuê (Khách thuê phòng trọ)**, loại bỏ hoàn toàn sổ sách thủ công, minh bạch hóa số liệu tài chính và tối ưu hóa thời gian tương tác.

---

## 📑 Tài liệu Đồ án & Báo cáo

Mọi phân tích chi tiết về bài toán nghiệp vụ, ca sử dụng hệ thống, quy trình điều hướng và thiết kế cơ sở dữ liệu đã được biên soạn đầy đủ tại thư mục `Docs/`:

* 📖 **[Báo cáo Chi tiết — Chương 1: Mô tả bài toán và Sơ đồ chức năng](Docs/Reported.md)**
  * **1.1. Mô tả bài toán:** Đặt vấn đề, tính cấp thiết và mục tiêu cụ thể đối với Quản lý, Người thuê và An toàn thông tin.
  * **1.2. Sơ đồ chức năng (Use Case Diagram):** Biểu đồ UML 2.5 phân định rõ 2 tác nhân và các mối quan hệ `<<include>>`, `<<extend>>`.
  * **1.3. Màn hình ứng dụng & Screen Flow Diagram:** Danh mục 19 màn hình chức năng và sơ đồ liên kết điều hướng trực quan.
  * **1.4. Cơ sở dữ liệu SQLite & Bảo mật:** Sơ đồ ERD chuẩn 3NF, đặc tả 8 bảng dữ liệu quan hệ, cơ chế băm mật khẩu BCrypt, phòng chống SQL Injection và phân quyền RBAC.
  * **1.5. Phân công vai trò & nhiệm vụ:** Bảng phân chia công việc chi tiết giữa các thành viên theo quy chuẩn đồ án.
* 📚 **[Tài liệu tham khảo — Giáo trình Lập trình di động trên môi trường Android (TS. Lê Văn Hành)](Docs/LapTrinhDiDongTrenMoiTruongAndroid_LeVanHanh.md)**

---

## 👥 Hai Tác Nhân Hệ Thống (Actors)

```mermaid
flowchart LR
    NT["NGƯỜI THUÊ (Khách trọ)<br>• Đăng nhập tài khoản được cấp<br>• Tra cứu hợp đồng thuê phòng<br>• Kiểm tra chi tiết hóa đơn tháng<br>• Theo dõi chỉ số điện nước<br>• Gửi phản ánh sự cố kèm hình ảnh"]
    
    ROOMZY(("HỆ THỐNG<br>ROOMZY"))
    
    QL["QUẢN LÝ (Chủ nhà trọ)<br>• Tự chủ đăng ký tài khoản<br>• Quản lý phòng và hồ sơ khách<br>• Lập hợp đồng và chốt số điện nước<br>• Phát hành hóa đơn và theo dõi thu chi<br>• Tiếp nhận và xử lý báo hỏng"]

    NT -->|1. Tra cứu hợp đồng và hóa đơn| ROOMZY
    NT -->|2. Báo hỏng cơ sở vật chất| ROOMZY
    
    ROOMZY <--|3. Cấu hình phòng và hợp đồng| QL
    ROOMZY <--|4. Chốt số điện nước và hóa đơn| QL
    ROOMZY <--|5. Xác nhận thu tiền và sự cố| QL

    NT <===>|Tương tác hai chiều số hóa và minh bạch| QL

    classDef ntStyle fill:#fff3e0,stroke:#f57c00,stroke-width:2px,color:#e65100
    classDef sysStyle fill:#e8eaf6,stroke:#3f51b5,stroke-width:2px,color:#1a237e
    classDef qlStyle fill:#e8f5e9,stroke:#2e7d32,stroke-width:2px,color:#1b5e20

    class NT ntStyle
    class ROOMZY sysStyle
    class QL qlStyle
```

---

## 🏗️ Cấu trúc Thư mục Dự án (Project Architecture)

Dự án được tổ chức theo kiến trúc phân tầng rõ ràng (**Layered Architecture**), phân tách độc lập giữa tầng Dữ liệu (**Data Layer**), tầng Giao diện & Nghiệp vụ điều khiển (**UI / Presentation Layer**) và tầng Tiện ích dùng chung (**Utils / Core Layer**).

### 1. Tổng quan thư mục gốc (Root Workspace)

```
Android_RoomRentalManagement/
│
├── Docs/                                    # Thư mục lưu trữ tài liệu báo cáo & nghiên cứu
│   ├── Reported_01.md                       # Báo cáo toàn văn Chương 1 (Bài toán, UseCase, Screen Flow, ERD)
│   ├── Report_01.docx                       # Bản thảo tài liệu định dạng Word
│   ├── LapTrinhDiDongTrenMoiTruongAndroid_LeVanHanh.md  # Giáo trình Android tham khảo
│   └── Promt_TieuLuan.md                    # Tài liệu ghi chú yêu cầu và prompt đồ án
│
├── Roomzy/                                  # Mã nguồn ứng dụng Android Studio
│   ├── app/                                 # Module ứng dụng chính
│   │   ├── src/
│   │   │   ├── main/
│   │   │   │   ├── AndroidManifest.xml      # Khai báo cấu hình ứng dụng, Activity, Quyền truy cập
│   │   │   │   ├── java/com/rbys/roomzy/    # Toàn bộ mã nguồn Java
│   │   │   │   └── res/                     # Tài nguyên giao diện (Layout, Drawable, Values, Menu)
│   │   │   ├── androidTest/                 # Kiểm thử tự động trên thiết bị (Espresso)
│   │   │   └── test/                        # Kiểm thử đơn vị cục bộ (JUnit)
│   │   └── build.gradle.kts                 # Cấu hình build & thư viện phụ thuộc của module app
│   │
│   ├── gradle/                              # Gradle wrapper
│   ├── build.gradle.kts                     # Cấu hình build cấp dự án (Project level)
│   ├── settings.gradle.kts                  # Cấu hình repositories và module liên kết
│   └── gradle.properties                    # Thuộc tính cấu hình JVM và AndroidX
│
├── .gitignore                               # Quy tắc loại trừ tệp đẩy lên Git
└── README.md                                # Tài liệu hướng dẫn tổng quan dự án
```

---

### 2. Chi tiết Gói Mã Nguồn Java (`Roomzy/app/src/main/java/com/rbys/roomzy/`)

Cấu trúc package nội bộ được phân hoạch module hóa theo chức năng và trách nhiệm:

```
com.rbys.roomzy/
│
├── data/                                    # TẦNG DỮ LIỆU (DATA ACCESS LAYER)
│   ├── db/
│   │   └── DatabaseHelper.java              # Kế thừa SQLiteOpenHelper: khởi tạo bảng, nâng cấp CSDL (3NF)
│   │
│   ├── dao/                                 # CÁC LỚP THAO TÁC CƠ SỞ DỮ LIỆU (DAO)
│   │   ├── TaiKhoanDao.java                 # Thao tác bảng `taikhoan`: đăng ký, đăng nhập, đổi mật khẩu, OTP
│   │   ├── PhongTroDao.java                 # Thao tác bảng `phongtro`: thêm, sửa, xóa, lọc theo trạng thái
│   │   ├── KhachThueDao.java                # Thao tác bảng `khachthue`: hồ sơ khách, đối soát CCCD
│   │   ├── HopDongDao.java                  # Thao tác bảng `hopdong`: lập hợp đồng, kiểm tra phòng trống, thanh lý
│   │   ├── DichVuDao.java                   # Thao tác bảng `dichvu`: quản lý biểu giá điện, nước, internet
│   │   ├── HoaDonDao.java                   # Thao tác bảng `hoadon`: lập hóa đơn tháng, cập nhật thanh toán
│   │   ├── ChiTietHoaDonDao.java            # Thao tác bảng `chitiethoadon`: lưu từng khoản mục cấu thành
│   │   └── PhanHoiDao.java                  # Thao tác bảng `phanhoi`: gửi sự cố, đổi tiến độ xử lý
│   │
│   └── model/                               # CÁC LỚP THỰC THỂ ĐỐI TƯỢNG (POJO ENTITIES)
│       ├── TaiKhoan.java                    # Model thông tin tài khoản & quyền hạn
│       ├── PhongTro.java                    # Model thông số phòng trọ
│       ├── KhachThue.java                   # Model thông tin nhân thân khách thuê
│       ├── HopDong.java                     # Model điều khoản hợp đồng thuê
│       ├── DichVu.java                      # Model cấu hình đơn giá dịch vụ
│       ├── HoaDon.java                      # Model hóa đơn tổng hợp
│       ├── ChiTietHoaDon.java               # Model dòng chi tiết phụ phí
│       └── PhanHoi.java                     # Model phiếu báo hỏng hóc thiết bị
│
├── ui/                                      # TẦNG GIAO DIỆN & ĐIỀU KHIỂN (PRESENTATION LAYER)
│   │
│   ├── auth/                                # PHÂN HỆ XÁC THỰC & BẢO MẬT TÀI KHOẢN
│   │   ├── DangNhapActivity.java            # Màn hình đăng nhập & rẽ nhánh vai trò (Quản lý / Người thuê)
│   │   ├── DangKyActivity.java              # Màn hình đăng ký tài khoản mới cho Chủ trọ
│   │   ├── QuenMatKhauActivity.java         # Màn hình nhập số điện thoại gửi mã OTP
│   │   ├── XacThucOtpActivity.java          # Màn hình nhập và kiểm tra mã OTP 6 chữ số
│   │   ├── DatLaiMatKhauActivity.java       # Màn hình khởi tạo mật khẩu mới sau OTP
│   │   ├── DoiMatKhauActivity.java          # Màn hình đổi mật khẩu định kỳ sau khi đăng nhập
│   │   └── HoSoCaNhanActivity.java          # Màn hình xem và hiệu chỉnh hồ sơ cá nhân
│   │
│   ├── manager/                             # PHÂN HỆ DÀNH CHO QUẢN LÝ (CHỦ TRỌ)
│   │   ├── ManagerDashboardActivity.java    # Bảng điều khiển trung tâm (thống kê phòng, hóa đơn, sự cố)
│   │   │
│   │   ├── room/                            # Quản lý danh mục phòng
│   │   │   ├── DanhSachPhongActivity.java   # Danh sách phòng kèm trạng thái (Trống, Đang thuê, Sửa chữa)
│   │   │   ├── ChiTietPhongActivity.java    # Xem chi tiết cấu hình phòng & lịch sử thuê
│   │   │   └── ThemSuaPhongActivity.java    # Form thêm mới / cập nhật thông tin phòng
│   │   │
│   │   ├── tenant/                          # Quản lý khách thuê
│   │   │   └── DanhSachKhachThueActivity.java # Danh bạ hồ sơ khách thuê, tìm kiếm nhanh theo CCCD/SĐT
│   │   │
│   │   ├── contract/                        # Quản lý hợp đồng cho thuê
│   │   │   ├── DanhSachHopDongActivity.java # Danh sách hợp đồng đang chạy và sắp hết hạn
│   │   │   └── LapHopDongActivity.java      # Form tạo lập hợp đồng, chọn phòng, khách và cọc
│   │   │
│   │   ├── meter/                           # Ghi nhận chỉ số điện nước
│   │   │   └── GhiChiSoDienNuocActivity.java # Giao diện chốt số điện nước, chống ghi lùi số
│   │   │
│   │   ├── invoice/                         # Quản lý hóa đơn thu tiền
│   │   │   ├── DanhSachHoaDonActivity.java  # Danh sách hóa đơn tháng (Chưa thu / Đã thu)
│   │   │   └── ChiTietHoaDonActivity.java   # Bảng kê chi tiết từng mục & xác nhận thu tiền
│   │   │
│   │   ├── feedback/                        # Xử lý phản ánh kỹ thuật
│   │   │   └── XuLyPhanHoiActivity.java     # Tiếp nhận phiếu báo hỏng và cập nhật tiến độ sửa chữa
│   │   │
│   │   └── statistic/                       # Báo cáo thống kê
│   │       └── ThongKeBaoCaoActivity.java   # Biểu đồ doanh thu hàng tháng & tỷ lệ lấp đầy phòng
│   │
│   ├── tenant/                              # PHÂN HỆ DÀNH CHO NGƯỜI THUÊ (KHÁCH TRỌ)
│   │   ├── NguoiThueTrangChuActivity.java   # Trang chủ xem thông tin phòng ở & thông báo hóa đơn
│   │   ├── NguoiThueHopDongActivity.java    # Tra cứu hợp đồng số hóa đã ký
│   │   ├── NguoiThueHoaDonActivity.java     # Tra cứu chi tiết hóa đơn và sản lượng điện nước
│   │   └── GuiPhanHoiActivity.java          # Gửi phiếu yêu cầu sửa chữa cơ sở vật chất
│   │
│   ├── adapter/                             # CÁC ADAPTER HIỂN THỊ RECYCLERVIEW
│   │   ├── PhongAdapter.java                # Adapter danh sách thẻ phòng trọ
│   │   ├── KhachThueAdapter.java            # Adapter danh sách hồ sơ khách thuê
│   │   ├── HopDongAdapter.java              # Adapter danh sách hợp đồng
│   │   ├── HoaDonAdapter.java               # Adapter danh sách hóa đơn
│   │   ├── ChiTietHoaDonAdapter.java        # Adapter bảng kê từng dòng dịch vụ
│   │   └── PhanHoiAdapter.java              # Adapter danh sách phiếu báo hỏng
│   │
│   └── dialog/                              # HỘP THOẠI DIALOG & BOTTOM SHEET TÙY BIẾN
│       ├── ConfirmDialog.java               # Dialog xác nhận thao tác nguy hiểm (Xóa, Thanh lý)
│       └── FilterRoomBottomSheet.java       # BottomSheet lọc danh sách phòng đa tiêu chí
│
└── utils/                                   # TẦNG TIỆN ÍCH DÙNG CHUNG (CORE UTILS & SECURITY)
    ├── SecurityUtils.java                   # Mã hóa băm mật khẩu một chiều BCrypt + Salt
    ├── SessionManager.java                  # Quản lý phiên đăng nhập an toàn bằng EncryptedSharedPreferences
    ├── ValidationUtils.java                 # Kiểm tra tính hợp lệ của CCCD (12 số), SĐT (10 số), mật khẩu
    ├── FormatUtils.java                     # Định dạng tiền tệ VNĐ (ví dụ: "2.500.000 đ"), ngày tháng (dd/MM/yyyy)
    └── Constants.java                       # Khai báo tên bảng SQLite, tên cột, trạng thái và Intent keys
```

---

### 3. Chi tiết Thư mục Tài nguyên Giao diện (`Roomzy/app/src/main/res/`)

```
res/
├── layout/                                  # GIAO DIỆN XML CỦA TỪNG MÀN HÌNH VÀ ITEM
│   ├── activity_dang_nhap.xml               # Layout màn hình đăng nhập
│   ├── activity_dang_ky.xml                 # Layout màn hình đăng ký
│   ├── activity_manager_dashboard.xml       # Layout bảng điều khiển quản lý
│   ├── activity_danh_sach_phong.xml         # Layout màn hình danh sách phòng
│   ├── activity_chi_tiet_hoa_don.xml        # Layout bảng kê chi tiết hóa đơn
│   ├── activity_nguoi_thue_trang_chu.xml    # Layout trang chủ người thuê
│   ├── item_phong.xml                       # Layout item phòng trọ hiển thị trong RecyclerView
│   ├── item_khach_thue.xml                  # Layout item khách thuê
│   ├── item_hoa_don.xml                     # Layout item hóa đơn tháng
│   └── item_phan_hoi.xml                    # Layout item phiếu phản ánh sự cố
│
├── drawable/                                # HÌNH ẢNH VECTOR, SHAPE, BACKGROUND
│   ├── ic_room_24.xml                       # Icon phòng trọ chuẩn Material Vector
│   ├── ic_electric_meter.xml                # Icon công tơ điện
│   ├── ic_water_meter.xml                   # Icon đồng hồ nước
│   ├── ic_invoice.xml                       # Icon hóa đơn
│   ├── bg_card_rounded.xml                  # Background bo góc với elevation/stroke
│   └── bg_status_badge.xml                  # Badge trạng thái phòng (Trống / Đang thuê)
│
├── values/                                  # TÀI NGUYÊN GIÁ TRỊ TẬP TRUNG
│   ├── colors.xml                           # Bảng mã màu theo Material Design 3
│   ├── strings.xml                          # Toàn bộ chuỗi văn bản tiếng Việt
│   ├── dimens.xml                           # Kích thước padding, margin, text size chuẩn
│   └── themes.xml                           # Theme giao diện Material3 Light/Dark
│
└── menu/                                    # MENU ĐIỀU HƯỚNG
    ├── bottom_nav_manager.xml               # Menu thanh điều hướng dưới của Chủ trọ
    ├── bottom_nav_tenant.xml                # Menu thanh điều hướng dưới của Người thuê
    └── toolbar_menu_search.xml              # Menu tìm kiếm & lọc trên AppBar
```

---

## 🛠️ Công Nghệ & Thư Viện Sử Dụng (Tech Stack)

| Thành phần | Công nghệ / Thư viện | Vai trò & Lý do lựa chọn |
|:---|:---|:---|
| **Ngôn ngữ chính** | **Java 11** | Tuân thủ giáo trình *Lập trình di động trên môi trường Android*, cú pháp tường minh, ổn định cao trên Android SDK. |
| **Hệ điều hành mục tiêu** | **Android 8.0 (API 26) → Android 15 (API 35+)** | Tương thích hơn 95% thiết bị Android phổ biến trên thị trường hiện nay. |
| **Giao diện (UI)** | **Material Design 3 (`com.google.android.material:material`)** | Giao diện hiện đại, tối ưu trải nghiệm chạm, hỗ trợ Dynamic Colors, thẻ Card, BottomSheet chuẩn Google. |
| **Bố cục màn hình** | **ConstraintLayout, CoordinatorLayout, RecyclerView** | Tối ưu hóa hiệu năng render layout phẳng, không lồng ghép sâu, hỗ trợ danh sách cuộn mượt mà. |
| **Cơ sở dữ liệu** | **SQLite nhúng cục bộ (`SQLiteOpenHelper`)** | Lưu trữ quan hệ đạt chuẩn 3NF, hoạt động độc lập không cần mạng, tốc độ phản hồi tính bằng mili-giây. |
| **Bảo mật mật khẩu** | **jBcrypt (`org.mindrot:jbcrypt:0.4`)** | Thuật toán băm một chiều an toàn kết hợp Salt ngẫu nhiên, chống tấn công dò bảng cầu vồng (Rainbow Table). |
| **Bảo mật phiên lưu trữ** | **AndroidX Security Crypto (`androidx.security:security-crypto`)** | `EncryptedSharedPreferences` bảo vệ thông tin đăng nhập bằng khóa phần cứng Android Keystore (AES-256-GCM). |
| **Biểu đồ thống kê** | **MPAndroidChart (`com.github.PhilJay:MPAndroidChart`)** | Vẽ biểu đồ cột doanh thu và biểu đồ tròn tỷ lệ lấp đầy phòng trực quan cho Báo cáo thống kê. |
| **Build System** | **Gradle 8.x (Kotlin DSL — `build.gradle.kts`)** | Hệ thống biên dịch hiện đại, khai báo dependencies an toàn qua Version Catalog (`libs.versions.toml`). |

---

## 🔒 Quy Chuẩn An Toàn & Bảo Mật Ứng Dụng

1. **Phân quyền truy cập 2 vai trò (RBAC):** Tách biệt rạch ròi không gian làm việc của **Quản lý** (`QUANLY`) và **Người thuê** (`NGUOITHUE`). Kiểm tra chặt chẽ vai trò trước khi mở Activity.
2. **Cô lập dữ liệu theo Quản lý (`id_quan_ly`):** Toàn bộ truy vấn danh mục phòng, hợp đồng, hóa đơn bắt buộc gắn mệnh đề `WHERE id_quan_ly = ?` sử dụng ID tài khoản đăng nhập hiện tại, ngăn chặn triệt để lỗ hổng tham chiếu đối tượng không an toàn (IDOR).
3. **Phòng chống SQL Injection:** Sử dụng 100% Parameterized Queries thông qua mảng đối số `selectionArgs` trong `SQLiteDatabase` hoặc các phương thức chuẩn `insert()`, `update()`, `delete()`, cấm nối chuỗi thủ công.
4. **Xác thực khôi phục mật khẩu OTP:** Xác thực OTP 6 chữ số với thời hạn hiệu lực 5 phút trước khi cho phép đặt lại mật khẩu mới.

---

## 🚀 Hướng Dẫn Cài Đặt & Khởi Chạy (Getting Started)

### Yêu cầu môi trường
* **Android Studio:** Phiên bản Ladybug (2024.2+) hoặc Koala (2024.1+).
* **JDK:** Java Development Kit phiên bản 11 hoặc 17.
* **Android SDK:** SDK Platform 34 hoặc 35 đã cài đặt qua SDK Manager.
* **Thiết bị:** Máy ảo Android Emulator (Android 8.0 Oreo trở lên) hoặc Thiết bị thật có bật chế độ *USB Debugging*.

### Các bước khởi chạy
1. **Clone repository về máy tính:**
   ```bash
   git clone https://github.com/imkhoaformrbys/Android_RoomRentalManagement.git
   ```
2. **Mở dự án trong Android Studio:**
   * Chọn `File` $\rightarrow$ `Open...`
   * Trỏ đường dẫn đến thư mục `Roomzy` nằm bên trong thư mục dự án vừa clone.
3. **Đồng bộ Gradle:**
   * Chờ Android Studio tự động tải các gói thư viện và hiển thị thông báo `Gradle sync finished successfully`.
4. **Biên dịch và chạy ứng dụng:**
   * Chọn thiết bị máy ảo hoặc thiết bị thật ở thanh công cụ trên cùng.
   * Nhấn nút **Run** (biểu tượng tam giác xanh ▶️) hoặc tổ hợp phím `Shift + F10`.

---

## 👨‍💻 Thành Viên Thực Hiện Đề Tài

*Đơn vị: Trường Đại học Thủ Dầu Một — Khoa Công nghệ Thông tin*  
*Học phần: Phát triển ứng dụng trên thiết bị di động (PT_UDDD)*  
*Nhóm thực hiện: Nhóm Roomzy*

| STT | MSSV | Họ và tên | Vai trò chính | Trách nhiệm chính |
|:---:|:---:|:---|:---|:---|
| 1 | **2324802010254** | **Huỳnh Đăng Khoa** | **Nhóm trưởng (Leader)**<br>Database Developer<br>Android Developer | • Thiết kế & tối ưu hóa CSDL SQLite chuẩn 3NF.<br>• Xây dựng tầng dữ liệu `DatabaseHelper` & các lớp DAO.<br>• Thiết lập kiến trúc bảo mật: BCrypt, RBAC, chống SQL Injection.<br>• Hiện thực phân hệ Quản lý: Phòng, Điện nước, Hóa đơn tháng.<br>• Quản lý kho mã nguồn Git & tích hợp dự án. |
| 2 | **2324802010265** | **Đỗ Tuấn Kiệt** | **Thư ký (Reporter)**<br>Presenter<br>Android Developer | • Xây dựng tài liệu ca sử dụng (Use Case) & luồng màn hình.<br>• Thiết kế toàn bộ layout XML theo chuẩn Material Design 3.<br>• Hiện thực phân hệ Xác thực (Login, Register, OTP, Profile).<br>• Hiện thực phân hệ Người thuê, Hợp đồng & Phản ánh sự cố.<br>• Biên soạn báo cáo tổng hợp & thiết kế slide thuyết trình. |

---

> 📌 *Chi tiết đầy đủ về toàn bộ nội dung thuyết minh học thuật, ca sử dụng và đặc tả dữ liệu, vui lòng xem tại:* **[Docs/Reported.md](Docs/Reported.md)**
