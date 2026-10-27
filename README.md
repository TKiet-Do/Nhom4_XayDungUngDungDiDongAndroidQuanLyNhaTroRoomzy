# 🏠 Roomzy — Ứng Dụng Quản Lý Nhà Trọ Thông Minh Trên Android

[![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?style=flat&logo=android&logoColor=white)](https://developer.android.com)
[![Language](https://img.shields.io/badge/Language-Java%2011-ED8B00?style=flat&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Min SDK](https://img.shields.io/badge/Min%20SDK-26%20(Android%208.0)-blue?style=flat)]()
[![Target SDK](https://img.shields.io/badge/Target%20SDK-37-informational?style=flat)]()
[![Compile SDK](https://img.shields.io/badge/Compile%20SDK-37-informational?style=flat)]()
[![UI](https://img.shields.io/badge/UI-Material%20Design%203-7F52FF?style=flat&logo=material-design&logoColor=white)](https://m3.material.io)
[![Database](https://img.shields.io/badge/Database-SQLite%20(3NF%20--%20v4)-003B57?style=flat&logo=sqlite&logoColor=white)](https://www.sqlite.org)
[![Build](https://img.shields.io/badge/Build-Gradle%209.8%20%7C%20AGP%209.4.1-02303A?style=flat&logo=gradle&logoColor=white)](https://gradle.org)

> **Roomzy** là giải pháp số hóa toàn diện quy trình vận hành và quản lý nhà trọ độc lập trên nền tảng di động Android. Ứng dụng kết nối trực tiếp hai tác nhân cốt lõi: **Quản lý (Chủ nhà trọ)** và **Người thuê (Khách thuê phòng trọ)**, loại bỏ hoàn toàn sổ sách thủ công, minh bạch hóa số liệu tài chính và tối ưu hóa thời gian tương tác.

---

## 📑 Tài liệu Đồ án & Báo cáo

Mọi phân tích chi tiết về bài toán nghiệp vụ, ca sử dụng hệ thống, quy trình điều hướng và thiết kế cơ sở dữ liệu đã được biên soạn đầy đủ tại thư mục `Docs/`:

* 📖 **[Báo cáo Chi tiết — Chương 1: Mô tả bài toán và Sơ đồ chức năng](Docs/Report.md)**:
  * **1.1. Mô tả bài toán:** Đặt vấn đề, tính cấp thiết và mục tiêu cụ thể đối với Quản lý, Người thuê và An toàn thông tin.
  * **1.2. Sơ đồ chức năng (Use Case Diagram):** Biểu đồ UML 2.5 phân định rõ 2 tác nhân và các mối quan hệ `<<include>>`, `<<extend>>`.
  * **1.3. Màn hình ứng dụng & Screen Flow Diagram:** Danh mục 21 màn hình chức năng và sơ đồ liên kết điều hướng trực quan.
  * **1.4. Cơ sở dữ liệu SQLite & Bảo mật:** Sơ đồ ERD chuẩn 3NF, đặc tả 8 bảng dữ liệu quan hệ, cơ chế băm mật khẩu BCrypt, phòng chống SQL Injection, phân quyền RBAC và bộ dữ liệu thử nghiệm từ Excel.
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
    NT["NGƯỜI THUÊ (Khách trọ)<br>• Đăng nhập tài khoản được cấp<br>• Tra cứu hợp đồng thuê phòng<br>• Kiểm tra chi tiết hóa đơn tháng<br>• Theo dõi chỉ số điện nước<br>• Gửi phản ánh sự cố kèm hình ảnh"]
    
    ROOMZY(("HỆ THỐNG<br>ROOMZY"))
    
    QL["QUẢN LÝ (Chủ nhà trọ)<br>• Tự chủ đăng ký tài khoản<br>• Quản lý phòng và hồ sơ khách<br>• Lập hợp đồng và chốt số điện nước<br>• Phát hành hóa đơn và theo dõi thu chi<br>• Tiếp nhận và xử lý báo hỏng"]

    NT -->|1. Tra cứu hợp đồng và hóa đơn| ROOMZY
    NT -->|2. Báo hỏng cơ sở vật chất| ROOMZY
    
    QL -->|3. Cấu hình phòng và hợp đồng| ROOMZY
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
| **Quản lý (Chủ trọ 1)** | `chutro1` | `Password123@` | `0901234567` | Toàn quyền quản lý 20 phòng trọ 4 tầng, hợp đồng, bảng giá 6 dịch vụ, lập & thu hóa đơn tháng, duyệt báo hỏng và xem thống kê báo cáo. |
| **Quản lý (Chủ trọ 2)** | `chutro2` | `Password123@` | `0901234568` | Tài khoản quản trị viên thứ 2 (Huỳnh Đăng Khoa) để kiểm thử tính năng cô lập dữ liệu nhiều chủ trọ. |
| **Người thuê (Khách trọ mẫu)** | `khach1` | `Password123@` | `0987654321` | Xem thông tin phòng đang thuê (P.101), tra cứu hợp đồng thuê, xem hóa đơn tháng 09 và tháng 10/2026, gửi phản ánh sửa chữa cơ sở vật chất. |
| **Người thuê (59 sinh viên)** | `khach2` $\rightarrow$ `khach60` | `Password123@` | `098xxxxxxx` | 59 tài khoản người thuê tương ứng với các bạn sinh viên trong danh sách lớp học phần (Cao Hoàng Anh Vũ, Phạm Minh Đức, Trần Duy Long, v.v.). |

> 💡 **Dữ liệu khởi tạo mẫu hoàn chỉnh bao gồm:**
> - **20 phòng trọ (P.101 $\rightarrow$ P.405):** 13 phòng đang thuê (`DANG_THUE`), 5 phòng trống (`TRONG`), 2 phòng đang sửa chữa (`SUA_CHUA`).
> - **6 loại dịch vụ tiện ích:** Điện sinh hoạt (3.500 đ/kWh), Nước máy (15.000 đ/m³), Wifi cáp quang (50.000 đ/phòng), Rác sinh hoạt (30.000 đ/phòng), Giữ xe máy (100.000 đ/xe), Phí quản lý (50.000 đ/phòng).
> - **17 hợp đồng:** 13 hợp đồng đang có hiệu lực (`HIEU_LUC`) và 4 hợp đồng lịch sử đã thanh lý (`DA_THANH_LY`).
> - **Hóa đơn & Bảng kê chi tiết:** Hóa đơn tháng 09/2026 (đã thu toàn bộ) và tháng 10/2026 (gồm cả hóa đơn đã thu và chưa thu) kèm chỉ số điện nước cũ/mới và chi tiết dịch vụ (`chitiethoadon`).
> - **10 phản ánh sự cố kỹ thuật:** Đầy đủ 3 trạng thái `CHO_XU_LY` (Chờ xử lý), `DANG_SUA` (Đang sửa) và `HOAN_TAT` (Hoàn tất).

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
│   │   │   │   ├── AndroidManifest.xml      # Khai báo cấu hình ứng dụng, 21 Activity, Theme
│   │   │   │   ├── java/com/rbys/roomzy/    # Toàn bộ mã nguồn Java của ứng dụng (49 lớp)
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

Mã nguồn ứng dụng bao gồm **49 lớp Java** được tổ chức theo cấu trúc phân tầng (Package Modular Layout) rõ ràng, khoa học:

```
com.rbys.roomzy/
│
├── MainActivity.java                        # Entry point: Nạp dữ liệu mẫu ban đầu, kiểm tra Session điều hướng
│
├── model/                                   # CÁC LỚP THỰC THỂ DỮ LIỆU (8 POJO MODELS)
│   ├── TaiKhoan.java                        # Model tài khoản người dùng và vai trò (QUANLY / NGUOITHUE)
│   ├── PhongTro.java                        # Model thông tin phòng, giá thuê gốc, diện tích, sức chứa
│   ├── KhachThue.java                       # Model thông tin cá nhân khách thuê, số CCCD, ngày sinh, quê quán
│   ├── HopDong.java                         # Model điều khoản hợp đồng, ngày bắt đầu/kết thúc, tiền cọc
│   ├── DichVu.java                          # Model dịch vụ, đơn giá, đơn vị tính, cờ phân loại dịch vụ đồng hồ
│   ├── HoaDon.java                          # Model hóa đơn tổng hợp tháng, chỉ số điện nước cũ/mới, tiền thanh toán
│   ├── ChiTietHoaDon.java                   # Model từng dòng chi tiết dịch vụ cấu thành nên tổng hóa đơn
│   └── PhanHoi.java                         # Model phiếu báo cáo sự cố kỹ thuật cơ sở vật chất
│
├── data/                                    # TẦNG DỮ LIỆU & NẠP SEED DATA (9 DATA CLASSES)
│   ├── DBHelper.java                        # Quản lý vòng đời SQLite (roomzy.db, v4, 8 bảng, bật foreign_keys)
│   ├── DatabaseSeeder.java                  # Tự động nạp 60 tài khoản, 20 phòng, hợp đồng, hóa đơn, sự cố
│   ├── TaiKhoanDataSource.java              # Nghiệp vụ tài khoản: Đăng ký, đăng nhập (BCrypt), OTP, đổi mật khẩu
│   ├── PhongTroDataSource.java              # Thao tác phòng trọ: CRUD, lọc phòng trống/đang thuê, thống kê số lượng
│   ├── KhachThueDataSource.java             # Quản lý khách thuê: Thêm/sửa, kiểm tra trùng CCCD, tìm kiếm hồ sơ
│   ├── HopDongDataSource.java               # Hợp đồng thuê: Lập hợp đồng, cập nhật trạng thái phòng, kiểm tra hiệu lực
│   ├── DichVuDataSource.java                # Danh mục dịch vụ: Đơn giá điện, nước, internet, rác theo chủ trọ
│   ├── HoaDonDataSource.java                # Hóa đơn & chi tiết: Tính tiền điện nước, lập hóa đơn, xác nhận thu tiền
│   └── PhanHoiDataSource.java               # Phản hồi sự cố: Tiếp nhận báo hỏng, đổi trạng thái Đang/Đã xử lý
│
├── adapter/                                 # CÁC BỘ ADAPTER HIỂN THỊ RECYCLERVIEW (5 ADAPTERS)
│   ├── PhongTroAdapter.java                 # Adapter hiển thị danh sách thẻ phòng trọ kèm badge màu trạng thái
│   ├── KhachThueAdapter.java                # Adapter hiển thị danh sách thẻ khách thuê kèm SĐT và CCCD
│   ├── HopDongAdapter.java                  # Adapter hiển thị danh sách hợp đồng thuê nhà
│   ├── HoaDonAdapter.java                   # Adapter hiển thị thẻ hóa đơn tháng kèm trạng thái thanh toán
│   └── PhanHoiAdapter.java                  # Adapter hiển thị phiếu phản ánh sự cố kèm tiến độ xử lý
│
├── util/                                    # TIỆN ÍCH DÙNG CHUNG (1 UTILITY)
│   └── SessionManager.java                  # Quản lý phiên làm việc bằng EncryptedSharedPreferences (AES-256)
│
└── ui/                                      # TẦNG GIAO DIỆN & ĐIỀU KHIỂN (25 ACTIVITIES)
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
    ├── manager/                             # PHÂN HỆ QUẢN LÝ / CHỦ TRỌ (13 ACTIVITIES)
    │   ├── ManagerDashboardActivity.java    # Dashboard trung tâm: Chỉ số nhanh (phòng, hóa đơn, sự cố), menu điều hướng
    │   ├── DanhSachPhongActivity.java       # Quản lý danh mục phòng: Tìm kiếm, lọc theo trạng thái (Trống / Đang thuê)
    │   ├── ThemSuaPhongActivity.java        # Form thêm mới hoặc cập nhật thông tin phòng trọ
    │   ├── ChiTietPhongActivity.java        # Xem chi tiết cấu hình phòng, giá thuê, hợp đồng và khách đang thuê
    │   ├── DanhSachKhachThueActivity.java   # Danh bạ khách thuê: Tìm kiếm theo tên, CCCD, số điện thoại
    │   ├── ThemSuaKhachThueActivity.java    # Form thêm mới / cập nhật hồ sơ khách thuê và số CCCD
    │   ├── DanhSachHopDongActivity.java     # Danh sách hợp đồng thuê nhà kèm trạng thái hiệu lực
    │   ├── LapHopDongActivity.java          # Form lập hợp đồng thuê mới, liên kết phòng trống và khách thuê
    │   ├── GhiChiSoDienNuocActivity.java    # Chốt chỉ số điện nước định kỳ, tự động kiểm tra chống ghi lùi số
    │   ├── DanhSachHoaDonActivity.java      # Danh sách hóa đơn tháng, lọc theo trạng thái Đã thu / Chưa thu
    │   ├── ChiTietHoaDonActivity.java       # Bảng kê chi tiết từng khoản mục và nút bấm xác nhận thu tiền
    │   ├── XuLyPhanHoiActivity.java         # Danh sách báo hỏng từ khách và cập nhật tiến độ xử lý sửa chữa
    │   └── ThongKeBaoCaoActivity.java       # Báo cáo tài chính: Doanh thu đã thu, còn nợ và tỷ lệ lấp đầy phòng trọ
    │
    └── tenant/                              # PHÂN HỆ NGƯỜI THUÊ / KHÁCH TRỌ (4 ACTIVITIES)
        ├── NguoiThueTrangChuActivity.java   # Trang chủ khách thuê: Thông tin phòng đang ở, tiện ích và lối tắt
        ├── NguoiThueHopDongActivity.java    # Tra cứu điều khoản hợp đồng thuê nhà đã ký kết
        ├── NguoiThueHoaDonActivity.java     # Tra cứu danh sách và bảng chi tiết hóa đơn tháng của phòng mình
        └── GuiPhanHoiActivity.java          # Biểu mẫu gửi phiếu báo sự cố hư hỏng kèm hình ảnh hiện trường
```

---

### 3. Chi tiết Tài Nguyên Giao Diện (`Roomzy/app/src/main/res/`)

Giao diện ứng dụng được thiết kế hoàn toàn bằng XML theo ngôn ngữ thiết kế **Material Design 3**:

```
res/
├── layout/                                  # 30 BỐ CỤC GIAO DIỆN XML CHUẨN FLAT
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
│   │   ├── activity_manager_dashboard.xml   # Dashboard tổng quan với thẻ thống kê CardView
│   │   ├── activity_danh_sach_phong.xml     # Danh sách phòng kèm ô tìm kiếm & chip lọc
│   │   ├── activity_them_sua_phong.xml      # Biểu mẫu nhập liệu phòng trọ
│   │   ├── activity_chi_tiet_phong.xml      # Bảng chi tiết phòng và thông tin người ở
│   │   ├── activity_danh_sach_khach_thue.xml# Danh sách khách thuê
│   │   ├── activity_them_sua_khach_thue.xml # Biểu mẫu thêm / sửa hồ sơ khách thuê
│   │   ├── activity_danh_sach_hop_dong.xml  # Danh sách hợp đồng thuê
│   │   ├── activity_lap_hop_dong.xml        # Form lập hợp đồng mới với Spinner phòng & khách
│   │   ├── activity_ghi_chi_so_dien_nuoc.xml# Form ghi chỉ số điện nước kỳ mới
│   │   ├── activity_danh_sach_hoa_don.xml   # Danh sách hóa đơn tháng
│   │   ├── activity_chi_tiet_hoa_don.xml    # Bảng kê chi tiết từng dòng dịch vụ
│   │   ├── activity_xu_ly_phan_hoi.xml      # Giao diện tiếp nhận & cập nhật xử lý sự cố
│   │   └── activity_thong_ke_bao_cao.xml    # Báo cáo doanh thu & tỷ lệ lấp đầy
│   │
│   ├── [GIAO DIỆN NGƯỜI THUÊ / KHÁCH TRỌ]
│   │   ├── activity_nguoi_thue_trang_chu.xml# Trang chủ khách trọ với thông tin phòng & hóa đơn gần nhất
│   │   ├── activity_nguoi_thue_hop_dong.xml # Tra cứu điều khoản hợp đồng của người thuê
│   │   ├── activity_nguoi_thue_hoa_don.xml  # Xem chi tiết hóa đơn tháng của phòng trọ
│   │   └── activity_gui_phan_hoi.xml        # Form gửi sự cố hỏng hóc kỹ thuật
│   │
│   └── [ITEM BỐ CỤC CHO RECYCLERVIEW]
│       ├── item_phong_tro.xml               # Layout thẻ phòng trọ (số phòng, giá, trạng thái)
│       ├── item_khach_thue.xml              # Layout thẻ khách thuê (họ tên, SĐT, CCCD)
│       ├── item_hop_dong.xml                # Layout thẻ hợp đồng (phòng, khách, thời hạn, cọc)
│       ├── item_hoa_don.xml                 # Layout thẻ hóa đơn (tháng/năm, tổng tiền, trạng thái)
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
| **Cơ sở dữ liệu** | **SQLite nhúng (`SQLiteOpenHelper` v4)** | Thiết kế CSDL quan hệ chuẩn 3NF, lưu trữ cục bộ không phụ thuộc Internet, toàn vẹn dữ liệu với `PRAGMA foreign_keys=ON;`. |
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
