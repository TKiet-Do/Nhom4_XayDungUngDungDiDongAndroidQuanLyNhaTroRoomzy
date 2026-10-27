# CHƯƠNG 1. MÔ TẢ BÀI TOÁN VÀ SƠ ĐỒ CHỨC NĂNG

## 1.1. Mô tả bài toán

### 1.1.1. Đặt vấn đề và tính cấp thiết
Tại các khu đô thị và khu vực tập trung nhiều khu công nghiệp, trường đại học lớn như Bình Dương và TP. Hồ Chí Minh, nhu cầu thuê nhà trọ, căn hộ mini và phòng dịch vụ của sinh viên và người lao động luôn ở mức rất cao. Quy mô các cơ sở kinh doanh dịch vụ lưu trú ngày càng mở rộng, từ các hộ gia đình kinh doanh vài phòng đơn lẻ đến những khu trọ tập trung có từ 20 đến hơn 50 phòng.

Tuy nhiên, qua khảo sát thực tế tại các dãy trọ sinh viên và người lao động, phần lớn các chủ cơ sở hiện nay vẫn duy trì phương thức quản lý thủ công hoặc bán thủ công, bộc lộ nhiều điểm hạn chế:
- Việc ghi chép hồ sơ người thuê bằng sổ tay hoặc các tệp bảng tính cá nhân tiềm ẩn nguy cơ thất lạc dữ liệu theo thời gian. Theo quy định pháp luật về cư trú, chủ cơ sở có trách nhiệm đăng ký và quản lý thông tin lưu trú của khách thuê; việc lưu trữ giấy tờ tùy thân như Căn cước công dân (CCCD) trên hồ sơ giấy vừa gây khó khăn khi đối soát nhân khẩu với cơ quan chức năng, vừa dễ làm phát sinh nguy cơ rò rỉ thông tin cá nhân của người thuê.
- Cuối mỗi chu kỳ thanh toán, chủ trọ hoặc người quản lý phải trực tiếp đến từng phòng chốt chỉ số công tơ điện và đồng hồ nước, sau đó cộng dồn tiền phòng cùng các khoản phụ phí (tiền rác, dịch vụ vệ sinh, internet). Quy trình tính toán thủ công rất dễ xảy ra nhầm lẫn, không lưu trữ được dữ liệu đối chứng sản lượng tiêu thụ giữa các tháng, từ đó dễ làm phát sinh tranh chấp tài chính giữa chủ trọ và khách thuê.
- Kênh trao đổi và phản ánh thông tin giữa hai bên còn nhiều bất cập. Khách thuê thường ở vị thế bị động, chỉ nhận được thông báo tổng số tiền phải nộp qua giấy báo hoặc tin nhắn ngắn mà không kiểm tra được chi tiết từng khoản thu. Đồng thời, khi cơ sở vật chất gặp sự cố (cháy bóng đèn, rò rỉ nước, hỏng thiết bị vệ sinh), khách thuê phải gọi điện hoặc nhắn tin trực tiếp; việc này khiến thông tin dễ bị trôi, chủ trọ chậm tiếp nhận và thiếu công cụ theo dõi tiến độ khắc phục.
- Thiết bị di động thông minh chạy hệ điều hành Android hiện nay đã trở thành công cụ phổ biến hàng ngày của cả chủ nhà trọ lẫn người thuê. Do đó, nhu cầu xây dựng một ứng dụng di động gọn nhẹ, dễ sử dụng, hoạt động ổn định và xử lý dữ liệu trực tiếp trên thiết bị là giải pháp thiết thực nhằm giải quyết triệt để các tồn tại trên.

Xuất phát từ thực tiễn đó, đề tài tập trung xây dựng ứng dụng di động **Roomzy** trên môi trường Android. Ứng dụng cung cấp giải pháp số hóa toàn diện quy trình vận hành nhà trọ, kết nối trực tiếp hai nhóm đối tượng cốt lõi: **Quản lý (Chủ nhà trọ / người trực tiếp vận hành cơ sở)** và **Người thuê (Khách thuê phòng trọ)**.

### 1.1.2. Mục tiêu của ứng dụng
Đề tài hướng tới việc giải quyết các tồn tại trên thông qua các mục tiêu cụ thể:
- **Đối với Quản lý (Chủ nhà trọ):** Tin học hóa toàn diện nghiệp vụ quản lý nhà trọ trực tiếp trên điện thoại Android; chủ động đăng ký tài khoản quản lý, quản lý thông tin danh mục phòng, lưu trữ hồ sơ pháp lý khách thuê, tạo lập hợp đồng thuê phòng, cấu hình biểu giá dịch vụ, ghi nhận chỉ số công tơ với cơ chế kiểm tra hợp lệ (chỉ số mới phải lớn hơn hoặc bằng chỉ số cũ), tự động tính tiền và lập hóa đơn hàng tháng, tiếp nhận và theo dõi tiến độ sửa chữa sự cố kỹ thuật.
- **Đối với Người thuê:** Cung cấp ứng dụng tra cứu thông tin minh bạch; hỗ trợ tra cứu điều khoản hợp đồng thuê đã ký kết, theo dõi lịch sử tiêu thụ điện nước qua từng chu kỳ, kiểm tra bảng kê chi tiết từng khoản thu trên hóa đơn và gửi phiếu phản ánh sự cố kèm hình ảnh hiện trường tới người quản lý.
- **Mục tiêu kỹ thuật và an toàn thông tin:** Hiện thực cơ chế xác thực người dùng hoàn chỉnh (đăng nhập, đăng ký, khôi phục mật khẩu bằng mã OTP, đổi mật khẩu); bảo mật thông tin nhạy cảm trên cơ sở dữ liệu SQLite cục bộ; áp dụng kỹ thuật băm mật khẩu một chiều BCrypt kết hợp chuỗi muối (Salt); phòng chống tấn công chèn mã SQL (SQL Injection); phân quyền truy cập nghiêm ngặt giữa hai vai trò và bảo vệ an toàn phiên làm việc của người dùng.

---

## 1.2. Sơ đồ chức năng (UseCase Diagram)

### 1.2.1. Xác định tác nhân hệ thống (Actors)
Hệ thống xác định 2 tác nhân chính tham gia tương tác:
1. **Quản lý (Chủ nhà trọ):** Người sở hữu hoặc trực tiếp vận hành cơ sở lưu trú, chủ động đăng ký tài khoản trên ứng dụng để quản lý danh mục phòng, thông tin khách thuê, hợp đồng, biểu giá dịch vụ, ghi nhận chỉ số công tơ, khởi tạo hóa đơn và theo dõi dòng tiền khu trọ.
2. **Người thuê (Khách thuê phòng trọ):** Khách hàng cư trú tại phòng trọ, được cấp tài khoản để sử dụng ứng dụng tra cứu hợp đồng, theo dõi mức độ tiêu thụ điện nước, kiểm tra chi tiết hóa đơn và gửi phiếu yêu cầu hỗ trợ sửa chữa cơ sở vật chất.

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

### 1.2.2. Biểu đồ Use Case tổng quát

```mermaid
flowchart LR
    %% Tác nhân Người thuê phía bên trái
    NguoiThue["Người thuê<br>(Khách thuê trọ)"]:::tntActor

    %% Tác nhân Quản lý phía bên phải
    QuanLy["Quản lý<br>(Chủ nhà trọ)"]:::mngActor

    %% Ranh giới hệ thống Roomzy
    subgraph System["HỆ THỐNG QUẢN LÝ NHÀ TRỌ ROOMZY"]
        %% Use Cases Xác thực dùng chung (ở giữa)
        UC_DangNhap(["Đăng nhập hệ thống"]):::authStyle
        UC_DangKy(["Đăng ký tài khoản"]):::authStyle
        UC_QuenMatKhau(["Quên mật khẩu"]):::authStyle
        UC_XacMinh_OTP(["Xác minh mã OTP"]):::helpStyle
        UC_DoiMatKhau(["Đổi mật khẩu"]):::authStyle

        %% Use Cases của Người thuê (bố trí lệch trái)
        UC_NT_XemHD(["Tra cứu hợp đồng"]):::tntStyle
        UC_NT_XemHDon(["Xem chi tiết hóa đơn"]):::tntStyle
        UC_NT_KhieuNai(["Gửi khiếu nại số liệu"]):::helpStyle
        UC_NT_TheoDoi(["Theo dõi điện nước"]):::tntStyle
        UC_NT_GuiPhanHoi(["Gửi phản ánh sự cố"]):::tntStyle
        UC_DinhKem_Anh(["Đính kèm ảnh hiện trường"]):::helpStyle

        %% Use Cases của Quản lý (bố trí lệch phải)
        UC_QL_Phong(["Quản lý danh mục phòng"]):::mngStyle
        UC_QL_Khach(["Quản lý hồ sơ khách"]):::mngStyle
        UC_QL_HopDong(["Lập hợp đồng thuê"]):::mngStyle
        UC_KiemTra_Phong(["Kiểm tra phòng trống"]):::helpStyle
        UC_XacThuc_CCCD(["Xác thực CCCD"]):::helpStyle
        UC_ThanhLy_HD(["Thanh lý hợp đồng"]):::mngStyle
        UC_QuyetToan_Coc(["Quyết toán cọc"]):::helpStyle
        UC_Ghi_ChiSo(["Ghi số điện nước"]):::mngStyle
        UC_KiemTra_ChiSo(["Kiểm tra số mới >= cũ"]):::helpStyle
        UC_Lap_HoaDon(["Khởi tạo hóa đơn"]):::mngStyle
        UC_Tinh_Tien(["Tính tiền điện, nước"]):::helpStyle
        UC_ApDung_GiamTru(["Giảm trừ / Phụ thu"]):::helpStyle
        UC_XacNhan_TT(["Xác nhận thanh toán"]):::mngStyle
        UC_XuLy_PhanHoi(["Xử lý phản ánh"]):::mngStyle
        UC_ThongKe(["Báo cáo thống kê"]):::mngStyle
    end

    %% Tương tác Người thuê: từ TRÁI qua PHẢI
    NguoiThue ---> UC_DangNhap
    NguoiThue ---> UC_QuenMatKhau
    NguoiThue ---> UC_DoiMatKhau
    NguoiThue ---> UC_NT_XemHD
    NguoiThue ---> UC_NT_XemHDon
    NguoiThue ---> UC_NT_TheoDoi
    NguoiThue ---> UC_NT_GuiPhanHoi

    %% Tương tác Quản lý: từ PHẢI qua TRÁI
    QuanLy ---> UC_DangNhap
    QuanLy ---> UC_DangKy
    QuanLy ---> UC_QuenMatKhau
    QuanLy ---> UC_DoiMatKhau
    QuanLy ---> UC_QL_Phong
    QuanLy ---> UC_QL_Khach
    QuanLy ---> UC_QL_HopDong
    QuanLy ---> UC_ThanhLy_HD
    QuanLy ---> UC_Ghi_ChiSo
    QuanLy ---> UC_Lap_HoaDon
    QuanLy ---> UC_XacNhan_TT
    QuanLy ---> UC_XuLy_PhanHoi
    QuanLy ---> UC_ThongKe

    %% Mối quan hệ <<include>>
    UC_DangKy -.->|"<<include>>"| UC_XacMinh_OTP
    UC_QuenMatKhau -.->|"<<include>>"| UC_XacMinh_OTP
    UC_QL_HopDong -.->|"<<include>>"| UC_KiemTra_Phong
    UC_QL_HopDong -.->|"<<include>>"| UC_XacThuc_CCCD
    UC_ThanhLy_HD -.->|"<<include>>"| UC_QuyetToan_Coc
    UC_Ghi_ChiSo -.->|"<<include>>"| UC_KiemTra_ChiSo
    UC_Lap_HoaDon -.->|"<<include>>"| UC_Tinh_Tien

    %% Mối quan hệ <<extend>>
    UC_ApDung_GiamTru -.->|"<<extend>>"| UC_Lap_HoaDon
    UC_NT_KhieuNai -.->|"<<extend>>"| UC_NT_XemHDon
    UC_DinhKem_Anh -.->|"<<extend>>"| UC_NT_GuiPhanHoi

    classDef tntActor fill:#fff3e0,stroke:#f57c00,stroke-width:2px,color:#e65100
    classDef mngActor fill:#e8f5e9,stroke:#2e7d32,stroke-width:2px,color:#1b5e20
    classDef authStyle fill:#fffde7,stroke:#fbc02d,stroke-width:1.5px,color:#5d4037
    classDef mngStyle fill:#e8f5e9,stroke:#43a047,stroke-width:1.5px,color:#1b5e20
    classDef tntStyle fill:#fff3e0,stroke:#fb8c00,stroke-width:1.5px,color:#bf360c
    classDef helpStyle fill:#f3e5f5,stroke:#8e24aa,stroke-width:1px,stroke-dasharray: 4 2,color:#4a148c
```

---

## 1.3. Các màn hình ứng dụng và sơ đồ liên kết các màn hình

### 1.3.1. Danh sách các màn hình ứng dụng dự kiến
Giao diện người dùng của Roomzy được xây dựng theo ngôn ngữ thiết kế Material Design 3 trên Android, tổ chức thành ba phân hệ chính tương ứng với các nhóm nghiệp vụ:

1. **Nhóm màn hình Xác thực và Bảo mật tài khoản:**
   - **Màn hình Đăng nhập (`DangNhapActivity`):** Tiếp nhận thông tin định danh (tên đăng nhập hoặc số điện thoại và mật khẩu), xác thực quyền truy cập và điều hướng người dùng tới giao diện tương ứng theo vai trò Quản lý hoặc Người thuê.
   - **Màn hình Đăng ký (`DangKyActivity`):** Cho phép chủ nhà trọ tạo tài khoản quản lý mới trong hệ thống.
   - **Màn hình Quên mật khẩu (`QuenMatKhauActivity`):** Tiếp nhận số điện thoại đã đăng ký để gửi yêu cầu khởi tạo mã xác thực OTP.
   - **Màn hình Xác thực OTP (`XacThucOtpActivity`):** Kiểm tra tính hợp lệ và thời hạn hiệu lực của mã xác thực OTP 6 chữ số.
   - **Màn hình Đặt lại mật khẩu (`DatLaiMatKhauActivity`):** Cho phép thiết lập mật khẩu mới sau khi xác thực OTP thành công.
   - **Màn hình Đổi mật khẩu (`DoiMatKhauActivity`):** Cho phép người dùng chủ động cập nhật mật khẩu định kỳ sau khi đăng nhập.
   - **Màn hình Hồ sơ cá nhân (`HoSoCaNhanActivity`):** Hiển thị và cập nhật thông tin cá nhân của người dùng.

2. **Nhóm màn hình dành cho Quản lý (Chủ nhà trọ):**
   - **Màn hình Bảng điều khiển Quản lý (`ManagerDashboardActivity`):** Trung tâm tổng hợp số liệu vận hành khu trọ: tổng số phòng, số phòng trống, số phòng đang cho thuê, hóa đơn chờ thanh toán và phản ánh kỹ thuật chưa xử lý.
   - **Màn hình Danh sách phòng (`DanhSachPhongActivity`):** Hiển thị danh mục toàn bộ phòng trọ kèm trạng thái trực quan (Trống, Đang thuê, Đang sửa chữa) cùng bộ lọc tìm kiếm nhanh.
   - **Màn hình Chi tiết phòng (`ChiTietPhongActivity`):** Cung cấp thông số cấu hình phòng, giá thuê niêm yết, hợp đồng hiện hành và lịch sử thuê phòng.
   - **Màn hình Thêm/Sửa phòng (`ThemSuaPhongActivity`):** Biểu mẫu tạo mới hoặc chỉnh sửa thông số phòng trọ (số phòng, giá thuê gốc, diện tích, sức chứa tối đa).
   - **Màn hình Quản lý khách thuê (`DanhSachKhachThueActivity`):** Danh bạ hồ sơ nhân thân khách thuê, hỗ trợ tra cứu thông tin theo số CCCD và số điện thoại liên hệ.
   - **Màn hình Quản lý hợp đồng (`DanhSachHopDongActivity`):** Theo dõi danh sách hợp đồng cho thuê, lọc danh sách các hợp đồng sắp đến hạn thanh lý trong vòng 30 ngày.
   - **Màn hình Lập hợp đồng mới (`LapHopDongActivity`):** Biểu mẫu thiết lập hợp đồng thuê: chọn phòng trống, chọn khách thuê đại diện, định ngày hiệu lực, thời hạn thuê và số tiền đặt cọc.
   - **Màn hình Ghi số điện nước (`GhiChiSoDienNuocActivity`):** Giao diện ghi nhận chỉ số công tơ điện và đồng hồ nước định kỳ của từng phòng, tự động tính sản lượng tiêu thụ và kiểm tra logic chống ghi lùi số.
   - **Màn hình Quản lý hóa đơn (`DanhSachHoaDonActivity`):** Danh sách hóa đơn tổng hợp theo từng tháng, phân loại theo trạng thái chưa thanh toán và đã thanh toán.
   - **Màn hình Chi tiết hóa đơn (`ChiTietHoaDonActivity`):** Bảng kê chi tiết từng khoản thu cấu thành hóa đơn, hỗ trợ xác nhận thu tiền và chia sẻ thông tin thanh toán.
   - **Màn hình Xử lý phản ánh sửa chữa (`XuLyPhanHoiActivity`):** Tiếp nhận danh sách phiếu báo hỏng cơ sở vật chất từ khách thuê và cập nhật tiến độ khắc phục (Chờ xử lý, Đang sửa, Hoàn tất).
   - **Màn hình Báo cáo thống kê (`ThongKeBaoCaoActivity`):** Biểu đồ thể hiện biến động doanh thu theo thời gian và tỷ lệ lấp đầy phòng trọ.

3. **Nhóm màn hình dành cho Người thuê (Khách thuê trọ):**
   - **Màn hình Trang chủ người thuê (`NguoiThueTrangChuActivity`):** Trang tổng quan hiển thị thông tin phòng đang cư trú và thông báo hóa đơn mới nhất cần thanh toán.
   - **Màn hình Tra cứu hợp đồng (`NguoiThueHopDongActivity`):** Xem chi tiết điều khoản hợp đồng thuê phòng số hóa đã ký kết với bên quản lý.
   - **Màn hình Tra cứu chi tiết hóa đơn (`NguoiThueHoaDonActivity`):** Bảng phân tích chi tiết tiền phòng, tiền điện, tiền nước và các khoản phí dịch vụ theo từng tháng.
   - **Màn hình Gửi yêu cầu sửa chữa (`GuiPhanHoiActivity`):** Biểu mẫu tiếp nhận thông tin báo hỏng thiết bị, cho phép đính kèm ảnh chụp hiện trường gửi tới bên quản lý.

### 1.3.2. Sơ đồ liên kết các màn hình (Screen Flow Diagram)

```mermaid
flowchart LR
    Start([Khởi động ứng dụng]) --> Login["DangNhapActivity<br>(Đăng nhập hệ thống)"]

    %% Nhánh Xác thực & Phục hồi tài khoản
    Login -->|Chưa có tài khoản| Register["DangKyActivity<br>(Đăng ký tài khoản)"]
    Register --> Login
    Login -->|Quên mật khẩu| ForgotPass["QuenMatKhauActivity<br>(Quên mật khẩu)"]
    ForgotPass --> VerifyOtp["XacThucOtpActivity<br>(Xác thực mã OTP)"]
    VerifyOtp --> ResetPass["DatLaiMatKhauActivity<br>(Đặt lại mật khẩu)"]
    ResetPass --> Login

    %% Phân nhánh 1: Người thuê phòng
    Login ==>|Vai trò: Người thuê| TenHome["NguoiThueTrangChuActivity<br>(Trang chủ người thuê)"]
    TenHome --> TenContract["NguoiThueHopDongActivity<br>(Tra cứu hợp đồng)"]
    TenHome --> TenInvoice["NguoiThueHoaDonActivity<br>(Chi tiết hóa đơn)"]
    TenHome --> SendFeedback["GuiPhanHoiActivity<br>(Báo hỏng sự cố)"]
    TenHome --> Profile["HoSoCaNhanActivity<br>(Hồ sơ & Đổi mật khẩu)"]

    %% Phân nhánh 2: Quản lý nhà trọ
    Login ==>|Vai trò: Quản lý| MngHome["ManagerDashboardActivity<br>(Bảng điều khiển quản lý)"]
    MngHome --> RoomList["DanhSachPhongActivity<br>(Danh mục phòng)"]
    RoomList --> RoomAction["ChiTietPhong / ThemSuaPhong"]
    MngHome --> TenantList["DanhSachKhachThueActivity<br>(Danh bạ khách thuê)"]
    MngHome --> ContractList["DanhSachHopDongActivity<br>(Quản lý hợp đồng)"]
    ContractList --> CreateContract["LapHopDongActivity<br>(Lập hợp đồng mới)"]
    MngHome --> MeterInput["GhiChiSoDienNuocActivity<br>(Chốt số điện nước)"]
    MeterInput --> InvoiceList
    MngHome --> InvoiceList["DanhSachHoaDonActivity<br>(Quản lý hóa đơn)"]
    InvoiceList --> InvoiceDetail["ChiTietHoaDonActivity<br>(Chi tiết hóa đơn)"]
    MngHome --> FeedbackMng["XuLyPhanHoiActivity<br>(Xử lý phản ánh)"]
    MngHome --> ReportStat["ThongKeBaoCaoActivity<br>(Báo cáo doanh thu)"]
    MngHome --> Profile

    classDef mainStyle fill:#e1f5fe,stroke:#0288d1,stroke-width:2px,color:#01579b
    classDef authStyle fill:#fffde7,stroke:#fbc02d,stroke-width:1.5px,color:#5d4037
    classDef tntStyle fill:#fff3e0,stroke:#fb8c00,stroke-width:1.5px,color:#bf360c
    classDef mngStyle fill:#e8f5e9,stroke:#43a047,stroke-width:1.5px,color:#1b5e20

    class Start,Login mainStyle
    class Register,ForgotPass,VerifyOtp,ResetPass,Profile authStyle
    class TenHome,TenContract,TenInvoice,SendFeedback tntStyle
    class MngHome,RoomList,RoomAction,TenantList,ContractList,CreateContract,MeterInput,InvoiceList,InvoiceDetail,FeedbackMng,ReportStat mngStyle
```

---

## 1.4. Cơ sở dữ liệu của ứng dụng
Cơ sở dữ liệu của ứng dụng được xây dựng trên hệ quản trị cơ sở dữ liệu quan hệ nhúng **SQLite** có sẵn trong hệ điều hành Android, được thao tác thông qua lớp trợ giúp `SQLiteOpenHelper`. Cấu trúc các bảng dữ liệu được chuẩn hóa đạt **Dạng chuẩn 3 (3NF)** nhằm loại bỏ dư thừa thông tin, duy trì tính toàn vẹn tham chiếu và tối ưu hóa hiệu năng truy vấn trên thiết bị di động.

### 1.4.1. Sơ đồ thực thể - mối quan hệ (ERD Diagram)

```mermaid
erDiagram
    taikhoan ||--o{ phongtro : "so_huu"
    taikhoan ||--o{ khachthue : "lien_ket_dang_nhap"
    taikhoan ||--o{ dichvu : "thiet_lap_bieu_gia"
    phongtro ||--o{ hopdong : "duoc_thue_trong"
    khachthue ||--o{ hopdong : "dai_dien_ky"
    hopdong ||--o{ hoadon : "phat_sinh_chu_ky"
    hoadon ||--o{ chitiethoadon : "chua_cac_khoan"
    dichvu ||--o{ chitiethoadon : "cung_cap_don_gia"
    phongtro ||--o{ phanhoi : "dia_diem_su_co"
    khachthue ||--o{ phanhoi : "gui_yeu_cau"

    taikhoan {
        int id PK
        string ten_dang_nhap UK
        string mat_khau
        string ho_ten
        string so_dien_thoai
        string vai_tro
        string trang_thai
        string ma_otp
        string thoi_gian_otp
    }

    phongtro {
        int id PK
        int id_quan_ly FK
        string so_phong
        real gia_thue_goc
        real dien_tich
        int suc_chua_toi_da
        string trang_thai
        string ghi_chu
    }

    khachthue {
        int id PK
        int id_tai_khoan FK
        string ho_va_ten
        string so_dien_thoai
        string so_cccd UK
        string que_quan
        string ngay_sinh
    }

    hopdong {
        int id PK
        int id_phong FK
        int id_khach_thue FK
        string ngay_bat_dau
        string ngay_ket_thuc
        real tien_dat_coc
        int ky_han_dong_tien
        string trang_thai
    }

    dichvu {
        int id PK
        int id_quan_ly FK
        string ten_dich_vu
        real don_gia
        string don_vi_tinh
        int la_dich_vu_dong_ho
    }

    hoadon {
        int id PK
        int id_hop_dong FK
        string thang_nam
        real tong_tien
        string trang_thai_thanh_toan
        string ngay_thanh_toan
        real chi_so_dien_cu
        real chi_so_dien_moi
        real chi_so_nuoc_cu
        real chi_so_nuoc_moi
    }

    chitiethoadon {
        int id PK
        int id_hoa_don FK
        int id_dich_vu FK
        real so_luong
        real thanh_tien
    }

    phanhoi {
        int id PK
        int id_phong FK
        int id_khach_thue FK
        string tieu_de
        string noi_dung
        string ngay_gui
        string trang_thai_xu_ly
    }
```

### 1.4.2. Thiết kế chi tiết các bảng cơ sở dữ liệu

#### 1. Bảng `taikhoan` (Tài khoản người dùng & bảo mật phân quyền)
Lưu trữ thông tin xác thực, bảo mật và vai trò của hai nhóm người dùng trong hệ thống (Quản lý và Người thuê).

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh tài khoản tự tăng |
| `ten_dang_nhap` | `TEXT` | NOT NULL UNIQUE | Tên đăng nhập hoặc số điện thoại |
| `mat_khau` | `TEXT` | NOT NULL | Mật khẩu tài khoản (lưu dạng băm BCrypt + Salt) |
| `ho_ten` | `TEXT` | NOT NULL | Họ và tên người sử dụng |
| `so_dien_thoai` | `TEXT` | NOT NULL | Số điện thoại liên lạc chính thức |
| `vai_tro` | `TEXT` | NOT NULL | Quyền hạn: `'QUANLY'`, `'NGUOITHUE'` |
| `trang_thai` | `TEXT` | NOT NULL DEFAULT 'HOAT_DONG' | Trạng thái: `'HOAT_DONG'`, `'KHOA'` |
| `ma_otp` | `TEXT` | NULL | Mã xác thực OTP 6 số phục vụ quên/đặt lại mật khẩu |
| `thoi_gian_otp` | `TEXT` | NULL | Thời hạn hiệu lực của mã OTP (`YYYY-MM-DD HH:MM:SS`) |

#### 2. Bảng `phongtro` (Danh mục phòng trọ)
Quản lý các phòng trọ thuộc quyền sở hữu của từng chủ nhà trọ.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh phòng trọ |
| `id_quan_ly` | `INTEGER` | NOT NULL, FK(`taikhoan.id`) | Khóa ngoại xác định quản lý sở hữu phòng |
| `so_phong` | `TEXT` | NOT NULL | Ký hiệu số phòng (VD: "P.101", "P.202") |
| `gia_thue_goc` | `REAL` | NOT NULL | Đơn giá thuê phòng mỗi tháng (VNĐ) |
| `dien_tich` | `REAL` | NULL | Diện tích sử dụng (m²) |
| `suc_chua_toi_da`| `INTEGER` | NOT NULL DEFAULT 2 | Số lượng người ở tối đa |
| `trang_thai` | `TEXT` | NOT NULL DEFAULT 'TRONG' | Tình trạng: `'TRONG'`, `'DANG_THUE'`, `'SUA_CHUA'` |
| `ghi_chu` | `TEXT` | NULL | Mô tả trang thiết bị, nội thất đi kèm |

#### 3. Bảng `khachthue` (Hồ sơ khách thuê trọ)
Lưu trữ thông tin căn cước công dân và nhân thân của khách thuê phòng.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh khách thuê |
| `id_tai_khoan` | `INTEGER` | NULL, FK(`taikhoan.id`) | Khóa ngoại trỏ về tài khoản đăng nhập (nếu có) |
| `ho_va_ten` | `TEXT` | NOT NULL | Họ và tên khách thuê |
| `so_dien_thoai` | `TEXT` | NOT NULL | Số điện thoại liên lạc |
| `so_cccd` | `TEXT` | NOT NULL UNIQUE | Số Căn cước công dân (12 chữ số) |
| `que_quan` | `TEXT` | NULL | Quê quán ghi trên CCCD |
| `ngay_sinh` | `TEXT` | NULL | Ngày sinh (`YYYY-MM-DD`) |

#### 4. Bảng `hopdong` (Hợp đồng thuê phòng)
Thiết lập thỏa thuận pháp lý giữa bên Quản lý và Khách thuê đối với phòng trọ cụ thể.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh hợp đồng thuê |
| `id_phong` | `INTEGER` | NOT NULL, FK(`phongtro.id`) | Mã phòng trọ cho thuê |
| `id_khach_thue`| `INTEGER` | NOT NULL, FK(`khachthue.id`)| Khách thuê đại diện ký hợp đồng |
| `ngay_bat_dau` | `TEXT` | NOT NULL | Ngày bắt đầu hiệu lực (`YYYY-MM-DD`) |
| `ngay_ket_thuc`| `TEXT` | NOT NULL | Ngày kết thúc thời hạn (`YYYY-MM-DD`) |
| `tien_dat_coc` | `REAL` | NOT NULL DEFAULT 0 | Tiền đặt cọc giữ chỗ và đảm bảo tài sản (VNĐ) |
| `ky_han_dong_tien`| `INTEGER` | NOT NULL DEFAULT 1 | Chu kỳ thu tiền (1 tháng / 3 tháng / 6 tháng) |
| `trang_thai` | `TEXT` | NOT NULL DEFAULT 'HIEU_LUC' | Trạng thái: `'HIEU_LUC'`, `'HET_HAN'`, `'THANH_LY'` |

#### 5. Bảng `dichvu` (Biểu giá dịch vụ và tiện ích đi kèm)
Quản lý các loại hình dịch vụ phát sinh, phân định rõ dịch vụ đo lường theo công tơ và dịch vụ định mức cố định.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh dịch vụ |
| `id_quan_ly` | `INTEGER` | NOT NULL, FK(`taikhoan.id`) | Quản lý thiết lập biểu giá dịch vụ này |
| `ten_dich_vu` | `TEXT` | NOT NULL | Tên dịch vụ (Điện sinh hoạt, Nước máy, Wifi, Rác) |
| `don_gia` | `REAL` | NOT NULL | Đơn giá cho một đơn vị tính (VNĐ) |
| `don_vi_tinh` | `TEXT` | NOT NULL | Đơn vị tính: `'kWh'`, `'Khối'`, `'Phòng'`, `'Người'` |
| `la_dich_vu_dong_ho`| `INTEGER`| NOT NULL DEFAULT 0 | 1: Tính theo công tơ (điện, nước); 0: Phí cố định |

#### 6. Bảng `hoadon` (Hóa đơn thanh toán định kỳ hàng tháng)
Lưu tổng hợp tài chính phát sinh theo từng chu kỳ tháng của hợp đồng.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh duy nhất của hóa đơn |
| `id_hop_dong` | `INTEGER` | NOT NULL, FK(`hopdong.id`) | Hợp đồng thuê tương ứng |
| `thang_nam` | `TEXT` | NOT NULL | Chu kỳ tính cước hóa đơn (`YYYY-MM`) |
| `tong_tien` | `REAL` | NOT NULL DEFAULT 0 | Tổng tiền phải thanh toán (VNĐ) |
| `trang_thai_thanh_toan`| `TEXT` | NOT NULL DEFAULT 'CHUA_THU' | Tình trạng: `'CHUA_THU'`, `'DA_THU'` |
| `ngay_thanh_toan` | `TEXT` | NULL | Thời điểm thanh toán (`YYYY-MM-DD HH:MM:SS`) |
| `chi_so_dien_cu` | `REAL` | NOT NULL DEFAULT 0 | Chỉ số điện đầu kỳ (kWh) |
| `chi_so_dien_moi`| `REAL` | NOT NULL DEFAULT 0 | Chỉ số điện cuối kỳ (kWh, >= chỉ số cũ) |
| `chi_so_nuoc_cu` | `REAL` | NOT NULL DEFAULT 0 | Chỉ số nước đầu kỳ (m³) |
| `chi_so_nuoc_moi`| `REAL` | NOT NULL DEFAULT 0 | Chỉ số nước cuối kỳ (m³, >= chỉ số cũ) |

#### 7. Bảng `chitiethoadon` (Bảng kê chi tiết từng dòng hóa đơn)
Bóc tách chi tiết từng khoản phụ thu trên hóa đơn, phục vụ công tác đối soát và minh bạch tài chính. Thiết kế hỗ trợ lưu vết lịch sử biến động đơn giá và chỉ số đo lường công tơ.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh dòng chi tiết hóa đơn |
| `id_hoa_don` | `INTEGER` | NOT NULL, FK(`hoadon.id`) | Khóa ngoại trỏ về hóa đơn tổng |
| `id_dich_vu` | `INTEGER` | NOT NULL, FK(`dichvu.id`) | Khóa ngoại trỏ về danh mục dịch vụ |
| `so_luong` | `REAL` | NOT NULL DEFAULT 1 | Sản lượng sử dụng thực tế trong kỳ |
| `don_gia` | `REAL` | NOT NULL | Đơn giá dịch vụ tại thời điểm lập hóa đơn |
| `chi_so_cu` | `REAL` | NOT NULL DEFAULT 0 | Chỉ số công tơ đầu kỳ (đối với dịch vụ đồng hồ) |
| `chi_so_moi` | `REAL` | NOT NULL DEFAULT 0 | Chỉ số công tơ cuối kỳ (đối với dịch vụ đồng hồ) |
| `thanh_tien` | `REAL` | NOT NULL | Thành tiền chi tiết = `so_luong * don_gia` (VNĐ) |

#### 8. Bảng `phanhoi` (Phiếu phản ánh sự cố kỹ thuật hạ tầng)
Kênh tiếp nhận chính thức các yêu cầu sửa chữa, khắc phục cơ sở vật chất từ khách thuê tới bên quản lý.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh phiếu phản ánh |
| `id_phong` | `INTEGER` | NOT NULL, FK(`phongtro.id`) | Phòng phát sinh sự cố |
| `id_khach_thue`| `INTEGER` | NOT NULL, FK(`khachthue.id`)| Khách thuê gửi phiếu báo hỏng |
| `tieu_de` | `TEXT` | NOT NULL | Tóm tắt sự cố (VD: "Cháy bóng đèn", "Rò rỉ vòi nước") |
| `noi_dung` | `TEXT` | NOT NULL | Mô tả chi tiết mức độ hư hại thiết bị |
| `ngay_gui` | `TEXT` | NOT NULL | Thời điểm gửi phiếu (`YYYY-MM-DD HH:MM:SS`) |
| `trang_thai_xu_ly`| `TEXT` | NOT NULL DEFAULT 'CHO_XU_LY' | Tiến độ: `'CHO_XU_LY'`, `'DANG_SUA'`, `'HOAN_TAT'` |

### 1.4.3. Đánh giá chuẩn hóa cơ sở dữ liệu (Chuẩn 3NF - Third Normal Form)
Hệ thống cơ sở dữ liệu SQLite của Roomzy được thiết kế và kiểm chứng tuân thủ nghiêm ngặt **Dạng chuẩn 3 (3NF)**:
1. **Dạng chuẩn 1 (1NF - First Normal Form):**
   - Mọi thuộc tính trong tất cả các bảng đều có giá trị nguyên tố (Atomic values), không chứa thuộc tính phức hợp hoặc danh sách giá trị lặp (Repeating groups).
   - Mỗi bảng đều sở hữu khóa chính định danh duy nhất (`id` kiểu `INTEGER PRIMARY KEY AUTOINCREMENT`).
2. **Dạng chuẩn 2 (2NF - Second Normal Form):**
   - Đạt chuẩn 1NF.
   - Toàn bộ các bảng sử dụng khóa chính đơn tính chất (`id`), do đó không tồn tại phụ thuộc hàm bộ phận vào một phần của khóa chính (Partial functional dependency). Mọi thuộc tính không khóa đều phụ thuộc đầy đủ vào khóa chính của bảng.
3. **Dạng chuẩn 3 (3NF - Third Normal Form):**
   - Đạt chuẩn 2NF.
   - Không tồn tại phụ thuộc hàm bắc cầu (Transitive functional dependency) giữa các thuộc tính không khóa. Mọi thuộc tính không khóa đều phụ thuộc trực tiếp vào khóa chính.
   - Cụ thể: Bảng `chitiethoadon` lưu trữ chỉ số tiêu thụ (`chi_so_cu`, `chi_so_moi`) gắn liền với bản ghi dịch vụ phát sinh của từng kỳ, độc lập với các dịch vụ khác. Nếu khu trọ mở rộng bổ sung đồng hồ sạc xe điện, nước nóng năng lượng mặt trời, cấu trúc bảng không bị xáo trộn. Bảng `hoadon` lưu trữ tổng giá trị thanh toán thực tế của chu kỳ để duy trì tính bất biến của chứng từ tài chính mà không suy diễn bắc cầu từ các bảng cấu hình hiện tại.

### 1.4.4. Kiến trúc tổ chức mã nguồn và quản lý dữ liệu (Kế thừa từ dự án mẫu EmployeeManagement)
Để đảm bảo tính nhất quán, đơn giản, dễ đọc và dễ bảo trì, dự án áp dụng mô hình tổ chức phẳng chuẩn mực như dự án tham chiếu `EmployeeManagement`:
1. **Bố trí gói mã nguồn phẳng (Flat Package Layout):**
   - Toàn bộ các lớp giao diện (`Activity`), mô hình (`Model`), nguồn dữ liệu (`*DataSource`), bộ tiếp hợp (`*Adapter`) và tiện ích hệ thống được đặt trực tiếp trong package gốc `com.rbys.roomzy`, không chia tách thành các subpackage con phân mảnh.
2. **Lớp trợ giúp CSDL `DBHelper`:**
   - Kế thừa trực tiếp `SQLiteOpenHelper`, khai báo các hằng số tên bảng (`TABLE_*`), tên cột (`FIELD_*`), câu lệnh `CREATE TABLE` trong mảng `query_list` và hàm `seedDefaultData()` khởi tạo dữ liệu quản trị viên mẫu.
3. **Mô hình truy xuất dữ liệu `*DataSource`:**
   - Thay thế mô hình DAO truyền thống bằng các lớp quản lý nguồn dữ liệu trực tiếp: `TaiKhoanDataSource`, `PhongTroDataSource`, `KhachThueDataSource`, `HopDongDataSource`, `DichVuDataSource`, `HoaDonDataSource`, `PhanHoiDataSource`.
   - Mỗi DataSource đảm bảo cơ chế đóng/mở kết nối rõ ràng (`open()`, `close()`), kích hoạt ràng buộc khóa ngoại `PRAGMA foreign_keys=ON;`, và thao tác với `ContentValues`, `Cursor` theo các phương thức CRUD an toàn.
4. **Mô hình dữ liệu (Models):**
   - Hiện thực giao diện `Serializable`, hỗ trợ truyền/nhận đối tượng nguyên vẹn giữa các `Activity` thông qua `Intent` và `Bundle`.

### 1.4.5. Giải pháp an toàn thông tin và bảo mật cơ sở dữ liệu
Để đảm bảo an toàn cho ứng dụng và bảo vệ dữ liệu nhạy cảm của khách thuê trên thiết bị di động, hệ thống triển khai các giải pháp bảo mật kỹ thuật sau:

1. **Bảo mật lưu trữ mật khẩu (Password Hashing with Salt):**
   - Mật khẩu người dùng không lưu trữ dưới dạng văn bản rõ (plaintext).
   - Hệ thống áp dụng thuật toán băm một chiều an toàn `BCrypt` kết hợp chuỗi muối (Salt) ngẫu nhiên trước khi lưu vào cột `mat_khau` của bảng `taikhoan`. Khi đăng nhập, hệ thống xác thực chuỗi băm, triệt tiêu nguy cơ lộ mật khẩu ngay cả khi tệp tin CSDL SQLite bị trích xuất ngoài ý muốn.

2. **Phòng chống tấn công chèn mã SQL (SQL Injection Prevention):**
   - Nghiêm cấm hoàn toàn hành vi nối chuỗi văn bản trực tiếp vào câu lệnh SQL (`rawQuery("SELECT ... WHERE user = '" + input + "'")`).
   - Mọi thao tác truy vấn và cập nhật dữ liệu với `SQLiteDatabase` đều được thực thi thông qua cơ chế tham số hóa dữ liệu (Parameterized Queries) sử dụng mảng `selectionArgs` hoặc các phương thức chuẩn của Android SDK (`insert()`, `update()`, `delete()`, `query()`).

3. **Kiểm soát truy cập dựa trên vai trò (RBAC) & Cô lập dữ liệu:**
   - Hệ thống thực thi phân quyền nghiêm ngặt giữa hai vai trò: `QUANLY` và `NGUOITHUE`.
   - Ngăn ngừa lỗ hổng tham chiếu đối tượng trực tiếp không an toàn (IDOR - Insecure Direct Object References): Mọi câu lệnh truy vấn dữ liệu phòng, khách thuê, hợp đồng và hóa đơn của chủ trọ đều bắt buộc gán kèm điều kiện `WHERE id_quan_ly = current_user_id` của tài khoản quản lý đang đăng nhập, đảm bảo không thể xem hoặc can thiệp trái phép vào dữ liệu ngoài phạm vi cho phép.

4. **Bảo mật lưu trữ phiên đăng nhập cục bộ (Secure Local Storage):**
   - Thông tin phiên làm việc và trạng thái ghi nhớ đăng nhập được lưu trữ an toàn bằng thư viện `androidx.security.crypto.EncryptedSharedPreferences`.
   - Cơ chế này tận dụng hệ thống lưu trữ khóa phần cứng **Android Keystore System** với chuẩn mã hóa AES-256-GCM, bảo vệ thông tin đăng nhập không bị trích xuất ngay cả trên các thiết bị đã bị can thiệp quyền quản trị (Rooted devices).

5. **Xác thực khôi phục mật khẩu hai bước qua OTP:**
   - Quy trình khôi phục mật khẩu bắt buộc phải trải qua bước xác minh mã OTP 6 chữ số có giới hạn thời gian hiệu lực (thời hạn 5 phút kể từ lúc khởi tạo) được kiểm soát qua cột `ma_otp` và `thoi_gian_otp`. Mật khẩu chỉ được phép cập nhật mới khi mã OTP còn hạn và trùng khớp chính xác.

6. **Kiểm định dữ liệu đầu vào (Input Validation):**
   - Thiết lập quy tắc kiểm tra nghiêm ngặt ngay tại tầng giao diện và tầng logic:
     - Mật khẩu: Tối thiểu 8 ký tự, bao gồm ít nhất một chữ hoa, một chữ thường, một chữ số.
     - Số điện thoại: Định dạng chuẩn 10 chữ số của các nhà mạng viễn thông Việt Nam.
     - Số CCCD: Đúng định dạng 12 chữ số định danh cá nhân hợp lệ.

---

## 1.5. Vai trò các thành viên

*Tên nhóm: Nhóm Roomzy*

Kế hoạch phân công nhiệm vụ của các thành viên trong nhóm được xác định dựa trên thế mạnh chuyên môn và vai trò trong đồ án:

| STT | MSSV | Họ tên | Vai trò | Nội dung thực hiện |
|:---:|:---:|:---|:---|:---|
| **1** | **2324802010254** | **Huỳnh Đăng Khoa** | **Leader**<br>**Database Developer**<br>**Android Developer** | - Chịu trách nhiệm điều phối tiến độ, phân chia nhiệm vụ cho các thành viên trong nhóm.<br>- Khảo sát yêu cầu nghiệp vụ và thiết kế mô hình cơ sở dữ liệu quan hệ SQLite chuẩn 3NF.<br>- Thiết lập kiến trúc an toàn thông tin: Mã hóa băm mật khẩu BCrypt, phòng chống SQL Injection, phân quyền RBAC và kiểm soát dữ liệu theo tài khoản quản lý (`id_quan_ly`).<br>- Xây dựng các lớp khởi tạo CSDL (`SQLiteOpenHelper`) và các lớp thao tác dữ liệu (Data Access Object - DAO).<br>- Hiện thực lập trình các màn hình chính: Bảng điều khiển Quản lý, Quản lý danh mục phòng trọ, Ghi nhận chỉ số điện nước, Khởi tạo và quản lý hóa đơn tháng.<br>- Quản lý kho mã nguồn dự án trên GitHub và thực hiện tích hợp mã nguồn. |
| **2** | **2324802010265** | **Đỗ Tuấn Kiệt** | **Reporter**<br>**Presenter**<br>**Android Developer** | - Khảo sát thực tế nghiệp vụ, xây dựng hệ thống ca sử dụng (Use Case UML) và làm rõ các mối quan hệ `<<include>>`, `<<extend>>`.<br>- Thiết kế layout giao diện người dùng (XML) theo quy chuẩn Material Design 3 trên Android Studio.<br>- Hiện thực lập trình phân hệ Xác thực & Bảo mật: Màn hình Đăng nhập, Đăng ký, Quên mật khẩu, Xác thực OTP, Đặt lại mật khẩu, Đổi mật khẩu và Quản lý hồ sơ cá nhân.<br>- Hiện thực các màn hình: Quản lý khách thuê, Quản lý hợp đồng, Phản ánh sự cố và Báo cáo thống kê thu chi.<br>- Soạn thảo toàn văn tài liệu báo cáo Đồ án môn học theo đúng mẫu quy định của nhà trường.<br>- Thiết kế slide thuyết trình và chuẩn bị kịch bản demo ứng dụng trong buổi báo cáo bảo vệ đồ án. |
