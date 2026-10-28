# CHƯƠNG 1. MÔ TẢ BÀI TOÁN VÀ SƠ ĐỒ CHỨC NĂNG

## 1.1. Mô tả bài toán

### 1.1.1. Đặt vấn đề và tính cấp thiết
Tại các khu đô thị và các địa phương tập trung nhiều trường đại học, khu chế xuất lớn như TP. Hồ Chí Minh và Bình Dương, nhu cầu thuê nhà trọ, căn hộ dịch vụ và phòng trọ lưu trú của sinh viên, người lao động luôn duy trì ở mức cao. Quy mô các cơ sở kinh doanh dịch vụ lưu trú ngày càng phát triển đa dạng, từ các dãy nhà trọ truyền thống đến những mô hình nhà chung cư mini có quy mô từ 15 đến hơn 40 phòng.

Tuy nhiên, qua khảo sát thực tế tại các cơ sở cho thuê phòng trọ, phương thức quản lý vận hành hiện nay vẫn còn mang nặng tính thủ công hoặc bán thủ công, bộc lộ nhiều hạn chế đáng kể:
- Việc quản lý hồ sơ nhân thân người thuê chủ yếu thực hiện qua sổ ghi chép hoặc bảng tính cá nhân rời rạc. Theo quy định pháp luật hiện hành về cư trú, chủ cơ sở có nghĩa vụ đăng ký và quản lý thông tin lưu trú của khách thuê; việc lưu trữ giấy tờ tùy thân như Căn cước công dân (CCCD) trên hồ sơ giấy vừa gây trở ngại khi đối soát nhân khẩu với cơ quan chức năng, vừa tiềm ẩn rủi ro lộ lọt dữ liệu cá nhân của người thuê.
- Quy trình chốt chỉ số công tơ điện và đồng hồ nước định kỳ hàng tháng đòi hỏi chủ cơ sở hoặc người quản lý phải trực tiếp đến từng phòng ghi chép vào sổ tay, sau đó tính toán thủ công cùng các khoản chi phí cố định (tiền rác, dịch vụ vệ sinh, internet). Thao tác thủ công này rất dễ dẫn đến sai sót số liệu, thiếu cơ chế lưu trữ lịch sử tiêu thụ để đối chiếu giữa các chu kỳ, từ đó dễ làm phát sinh mâu thuẫn tài chính giữa chủ trọ và khách thuê.
- Kênh giao tiếp và phản hồi thông tin giữa người thuê và bên quản lý còn thiếu tính hệ thống. Khách thuê thường ở vị thế bị động, chỉ nhận thông báo tổng số tiền thanh toán qua giấy báo hoặc tin nhắn ngắn mà không thể kiểm tra chi tiết các thành phần cấu thành giá. Đồng thời, khi cơ sở vật chất gặp sự cố kỹ thuật (hỏng khóa cửa, cháy bóng đèn, rò rỉ nước, thiết bị điện quá tải), việc phản ánh qua các kênh nhắn tin thông thường dễ bị trôi thông tin, khiến tiến độ xử lý bị chậm trễ và thiếu công cụ theo dõi trạng thái khắc phục.
- Thiết bị di động thông minh chạy hệ điều hành Android hiện nay đã trở thành phương tiện phổ biến hàng ngày của cả chủ cơ sở lưu trú và khách thuê. Do đó, việc xây dựng một ứng dụng di động độc lập, hoạt động ổn định, giao diện trực quan và lưu trữ dữ liệu an toàn trên thiết bị là giải pháp cấp thiết nhằm chuẩn hóa toàn diện quy trình vận hành nhà trọ.

Xuất phát từ yêu cầu thực tiễn đó, đề tài tập trung nghiên cứu và phát triển ứng dụng di động **Roomzy** trên môi trường Android. Ứng dụng cung cấp giải pháp số hóa quy trình quản lý nhà trọ, kết nối hai nhóm tác nhân cốt lõi: **Quản lý (Chủ nhà trọ / người trực tiếp vận hành cơ sở)** và **Người thuê (Khách thuê phòng trọ)**.

### 1.1.2. Mục tiêu của ứng dụng
Đề tài hướng tới việc giải quyết các bất cập nêu trên thông qua các mục tiêu cụ thể:
- **Đối với Quản lý (Chủ nhà trọ):** Tin học hóa toàn bộ nghiệp vụ quản lý trực tiếp trên thiết bị Android; chủ động quản lý danh mục phòng trọ kèm trạng thái thời gian thực, lưu trữ hồ sơ pháp lý của khách thuê, thiết lập hợp đồng thuê phòng, cấu hình biểu giá dịch vụ, ghi nhận chỉ số công tơ điện nước với cơ chế ràng buộc logic (chỉ số mới bắt buộc lớn hơn hoặc bằng chỉ số cũ), tự động kết xuất hóa đơn hàng tháng, quản lý dòng tiền và theo dõi tiến độ xử lý sự cố cơ sở vật chất.
- **Đối với Người thuê (Khách thuê phòng trọ):** Cung cấp phương tiện tra cứu dữ liệu minh bạch; cho phép tra cứu thông tin hợp đồng thuê phòng đã ký kết, theo dõi lịch sử và sản lượng tiêu thụ điện nước, kiểm tra chi tiết từng khoản phụ thu trên hóa đơn và gửi phiếu phản ánh sự cố kỹ thuật kèm hình ảnh hiện trường tới ban quản lý.
- **Mục tiêu kỹ thuật và an toàn thông tin:** Hiện thực cơ chế xác thực người dùng hoàn chỉnh (đăng nhập, đăng ký tài khoản quản lý, khôi phục mật khẩu hai bước qua mã xác thực OTP, đổi mật khẩu); áp dụng thuật toán băm mật khẩu một chiều BCrypt kết hợp chuỗi muối (Salt); phòng chống tấn công chèn mã SQL (SQL Injection); phân quyền truy cập nghiêm ngặt dựa trên vai trò (RBAC) và cô lập dữ liệu theo từng tài khoản quản lý.

---

## 1.2. Sơ đồ chức năng (UseCase Diagram)

### 1.2.1. Xác định tác nhân hệ thống (Actors)
Hệ thống phân định rõ hai tác nhân chính tham gia tương tác:
1. **Quản lý (Chủ nhà trọ):** Tác nhân đại diện cho bên cho thuê, sở hữu hoặc vận hành cơ sở lưu trú. Tác nhân này thực hiện đăng ký tài khoản quản lý, khởi tạo danh mục phòng trọ, tiếp nhận hồ sơ khách thuê, lập hợp đồng cho thuê, chốt số công tơ điện nước, phát hành hóa đơn hàng tháng, xác nhận thanh toán và điều phối xử lý phản ánh kỹ thuật.
2. **Người thuê (Khách thuê phòng trọ):** Tác nhân đại diện cho khách hàng cư trú tại phòng trọ. Tác nhân này sử dụng tài khoản được cấp để đăng nhập vào ứng dụng, tra cứu các điều khoản hợp đồng thuê, theo dõi sản lượng điện nước tiêu thụ, kiểm tra chi tiết hóa đơn tháng và gửi phản ánh sự cố kèm hình ảnh hiện trường.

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
        UC_DangKy(["Đăng ký tài khoản quản lý"]):::authStyle
        UC_QuenMatKhau(["Quên mật khẩu"]):::authStyle
        UC_XacMinh_OTP(["Xác minh mã OTP"]):::helpStyle
        UC_DatLaiMatKhau(["Đặt lại mật khẩu"]):::helpStyle
        UC_DoiMatKhau(["Đổi mật khẩu"]):::authStyle
        UC_HoSo(["Quản lý hồ sơ cá nhân"]):::authStyle

        %% Use Cases của Người thuê (bên trái)
        UC_NT_XemHD(["Tra cứu hợp đồng"]):::tntStyle
        UC_NT_XemHDon(["Xem chi tiết hóa đơn"]):::tntStyle
        UC_NT_TheoDoi(["Theo dõi chỉ số điện nước"]):::tntStyle
        UC_NT_GuiPhanHoi(["Gửi phản ánh sự cố"]):::tntStyle
        UC_DinhKem_Anh(["Đính kèm ảnh hiện trường"]):::helpStyle

        %% Use Cases của Quản lý (bên phải)
        UC_QL_Phong(["Quản lý danh mục phòng"]):::mngStyle
        UC_QL_Khach(["Quản lý hồ sơ khách thuê"]):::mngStyle
        UC_QL_HopDong(["Lập hợp đồng cho thuê"]):::mngStyle
        UC_KiemTra_Phong(["Kiểm tra phòng trống"]):::helpStyle
        UC_ThanhLy_HD(["Thanh lý hợp đồng"]):::mngStyle
        UC_Ghi_ChiSo(["Ghi số điện nước"]):::mngStyle
        UC_KiemTra_ChiSo(["Kiểm tra số mới >= cũ"]):::helpStyle
        UC_Lap_HoaDon(["Khởi tạo hóa đơn tháng"]):::mngStyle
        UC_Tinh_Tien(["Tính tiền điện nước & phụ phí"]):::helpStyle
        UC_XacNhan_TT(["Xác nhận thanh toán"]):::mngStyle
        UC_XuLy_PhanHoi(["Cập nhật tiến độ sự cố"]):::mngStyle
        UC_ThongKe(["Báo cáo thống kê"]):::mngStyle
    end

    %% Tương tác Người thuê
    NguoiThue ---> UC_DangNhap
    NguoiThue ---> UC_QuenMatKhau
    NguoiThue ---> UC_DoiMatKhau
    NguoiThue ---> UC_HoSo
    NguoiThue ---> UC_NT_XemHD
    NguoiThue ---> UC_NT_XemHDon
    NguoiThue ---> UC_NT_TheoDoi
    NguoiThue ---> UC_NT_GuiPhanHoi

    %% Tương tác Quản lý
    QuanLy ---> UC_DangNhap
    QuanLy ---> UC_DangKy
    QuanLy ---> UC_QuenMatKhau
    QuanLy ---> UC_DoiMatKhau
    QuanLy ---> UC_HoSo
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
    UC_XacMinh_OTP -.->|"<<include>>"| UC_DatLaiMatKhau
    UC_QL_HopDong -.->|"<<include>>"| UC_KiemTra_Phong
    UC_Ghi_ChiSo -.->|"<<include>>"| UC_KiemTra_ChiSo
    UC_Lap_HoaDon -.->|"<<include>>"| UC_Tinh_Tien

    %% Mối quan hệ <<extend>>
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

### 1.3.1. Danh sách các màn hình ứng dụng
Giao diện người dùng của Roomzy được xây dựng theo chuẩn Material Design 3 trên Android, được tổ chức thành ba phân hệ màn hình tương ứng với từng nhóm nghiệp vụ:

1. **Phân hệ Xác thực và Quản lý tài khoản (7 Activities):**
   - **`DangNhapActivity` (Màn hình Đăng nhập):** Tiếp nhận thông tin đăng nhập (tên đăng nhập hoặc số điện thoại kèm mật khẩu), thực hiện kiểm tra băm BCrypt và điều hướng người dùng tới Bảng điều khiển quản lý hoặc Trang chủ người thuê.
   - **`DangKyActivity` (Màn hình Đăng ký):** Cho phép chủ cơ sở tạo tài khoản quản lý mới với đầy đủ thông tin cá nhân và số điện thoại.
   - **`QuenMatKhauActivity` (Màn hình Quên mật khẩu):** Tiếp nhận số điện thoại đã đăng ký để khởi tạo mã xác thực OTP 6 số.
   - **`XacThucOtpActivity` (Màn hình Xác thực OTP):** Kiểm tra tính hợp lệ và thời hạn hiệu lực của mã xác thực OTP.
   - **`DatLaiMatKhauActivity` (Màn hình Đặt lại mật khẩu):** Cho phép thiết lập mật khẩu mới sau khi xác thực OTP thành công.
   - **`DoiMatKhauActivity` (Màn hình Đổi mật khẩu):** Cho phép người dùng chủ động cập nhật mật khẩu định kỳ sau khi đăng nhập.
   - **`HoSoCaNhanActivity` (Màn hình Hồ sơ cá nhân):** Hiển thị và cập nhật thông tin cá nhân của người dùng.

2. **Phân hệ chức năng dành cho Quản lý (13 Activities):**
   - **`ManagerDashboardActivity` (Bảng điều khiển Quản lý):** Trung tâm tổng hợp số liệu vận hành khu trọ: tổng số phòng, số phòng trống, số phòng đang thuê, số hóa đơn chưa thanh toán và các phản ánh sự cố đang chờ xử lý.
   - **`DanhSachPhongActivity` (Danh sách phòng trọ):** Hiển thị danh mục toàn bộ phòng trọ kèm huy hiệu trạng thái (Trống, Đang thuê, Sửa chữa) cùng thanh lọc theo trạng thái.
   - **`ChiTietPhongActivity` (Chi tiết phòng trọ):** Cung cấp thông số cấu hình phòng, giá thuê gốc, hợp đồng hiện hành và thông tin khách thuê đại diện.
   - **`ThemSuaPhongActivity` (Thêm / Sửa phòng trọ):** Biểu mẫu tạo mới hoặc cập nhật thông số phòng (số phòng, giá thuê gốc, diện tích, sức chứa tối đa, ghi chú nội thất).
   - **`DanhSachKhachThueActivity` (Danh sách khách thuê):** Danh bạ quản lý hồ sơ nhân thân khách thuê, hỗ trợ tìm kiếm nhanh theo họ tên, số điện thoại hoặc số CCCD.
   - **`ThemSuaKhachThueActivity` (Thêm / Sửa khách thuê):** Biểu mẫu tiếp nhận và chỉnh sửa thông tin nhân thân khách thuê (họ tên, số điện thoại, số CCCD, quê quán, ngày sinh).
   - **`DanhSachHopDongActivity` (Danh sách hợp đồng):** Theo dõi danh sách hợp đồng cho thuê, phân loại hợp đồng đang có hiệu lực và hợp đồng đã thanh lý.
   - **`LapHopDongActivity` (Lập hợp đồng mới):** Biểu mẫu thiết lập hợp đồng thuê: chọn phòng còn trống, chọn khách thuê đại diện, ấn định ngày bắt đầu, ngày kết thúc, tiền đặt cọc và chu kỳ đóng tiền.
   - **`GhiChiSoDienNuocActivity` (Ghi chỉ số điện nước & Tạo hóa đơn):** Giao diện ghi nhận chỉ số công tơ điện nước định kỳ của từng phòng, tự động tính sản lượng tiêu thụ, kiểm tra số mới lớn hơn hoặc bằng số cũ và khởi tạo hóa đơn tháng kèm chi tiết dịch vụ.
   - **`DanhSachHoaDonActivity` (Danh sách hóa đơn):** Danh mục hóa đơn theo từng tháng, lọc theo trạng thái Chưa thu hoặc Đã thu.
   - **`ChiTietHoaDonActivity` (Chi tiết hóa đơn):** Bảng kê chi tiết từng khoản thu cấu thành hóa đơn (tiền phòng, tiền điện, tiền nước, wifi, rác), hỗ trợ xác nhận thu tiền và chia sẻ thông tin thanh toán.
   - **`XuLyPhanHoiActivity` (Xử lý phản ánh kỹ thuật):** Tiếp nhận danh sách phiếu báo hỏng cơ sở vật chất từ người thuê và cập nhật tiến độ xử lý (Chờ xử lý, Đang sửa, Hoàn tất).
   - **`ThongKeBaoCaoActivity` (Báo cáo thống kê):** Tổng hợp doanh thu thực tế, doanh thu chờ thu và tỷ lệ lấp đầy phòng trọ.

3. **Phân hệ chức năng dành cho Người thuê (4 Activities):**
   - **`NguoiThueTrangChuActivity` (Trang chủ người thuê):** Trang tổng quan hiển thị thông tin phòng đang cư trú, hợp đồng hiện tại và tình trạng hóa đơn tháng mới nhất.
   - **`NguoiThueHopDongActivity` (Tra cứu hợp đồng):** Xem chi tiết điều khoản hợp đồng thuê phòng số hóa đã ký kết với ban quản lý.
   - **`NguoiThueHoaDonActivity` (Tra cứu hóa đơn):** Xem bảng kê chi tiết tiền phòng, sản lượng điện nước tiêu thụ và các khoản phí dịch vụ theo từng tháng.
   - **`GuiPhanHoiActivity` (Gửi phản ánh sự cố):** Biểu mẫu báo hỏng thiết bị, cho phép nhập tiêu đề, nội dung mô tả chi tiết và đính kèm hình ảnh chụp hiện trường gửi tới bên quản lý.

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

    %% Phân nhánh 1: Người thuê phòng (Tenant)
    Login ==>|Vai trò: NGUOITHUE| TenHome["NguoiThueTrangChuActivity<br>(Trang chủ người thuê)"]
    TenHome --> TenContract["NguoiThueHopDongActivity<br>(Tra cứu hợp đồng)"]
    TenHome --> TenInvoice["NguoiThueHoaDonActivity<br>(Chi tiết hóa đơn)"]
    TenHome --> SendFeedback["GuiPhanHoiActivity<br>(Báo hỏng sự cố)"]
    TenHome --> ProfileTenant["HoSoCaNhanActivity<br>(Hồ sơ & Đổi mật khẩu)"]

    %% Phân nhánh 2: Quản lý nhà trọ (Manager)
    Login ==>|Vai trò: QUANLY| MngHome["ManagerDashboardActivity<br>(Bảng điều khiển quản lý)"]
    MngHome --> RoomList["DanhSachPhongActivity<br>(Danh mục phòng)"]
    RoomList --> RoomDetail["ChiTietPhongActivity<br>(Chi tiết phòng)"]
    RoomList --> RoomEdit["ThemSuaPhongActivity<br>(Thêm/Sửa phòng)"]
    
    MngHome --> TenantList["DanhSachKhachThueActivity<br>(Danh bạ khách thuê)"]
    TenantList --> TenantEdit["ThemSuaKhachThueActivity<br>(Thêm/Sửa khách thuê)"]
    
    MngHome --> ContractList["DanhSachHopDongActivity<br>(Quản lý hợp đồng)"]
    ContractList --> CreateContract["LapHopDongActivity<br>(Lập hợp đồng mới)"]
    
    MngHome --> MeterInput["GhiChiSoDienNuocActivity<br>(Chốt số điện nước)"]
    MeterInput --> InvoiceDetailDirect["ChiTietHoaDonActivity<br>(Hóa đơn vừa tạo)"]
    
    MngHome --> InvoiceList["DanhSachHoaDonActivity<br>(Quản lý hóa đơn)"]
    InvoiceList --> InvoiceDetail["ChiTietHoaDonActivity<br>(Chi tiết hóa đơn)"]
    
    MngHome --> FeedbackMng["XuLyPhanHoiActivity<br>(Xử lý phản ánh)"]
    MngHome --> ReportStat["ThongKeBaoCaoActivity<br>(Báo cáo doanh thu)"]
    MngHome --> ProfileMng["HoSoCaNhanActivity<br>(Hồ sơ & Đổi mật khẩu)"]

    classDef mainStyle fill:#e1f5fe,stroke:#0288d1,stroke-width:2px,color:#01579b
    classDef authStyle fill:#fffde7,stroke:#fbc02d,stroke-width:1.5px,color:#5d4037
    classDef tntStyle fill:#fff3e0,stroke:#fb8c00,stroke-width:1.5px,color:#bf360c
    classDef mngStyle fill:#e8f5e9,stroke:#43a047,stroke-width:1.5px,color:#1b5e20

    class Start,Login mainStyle
    class Register,ForgotPass,VerifyOtp,ResetPass,ProfileTenant,ProfileMng authStyle
    class TenHome,TenContract,TenInvoice,SendFeedback tntStyle
    class MngHome,RoomList,RoomDetail,RoomEdit,TenantList,TenantEdit,ContractList,CreateContract,MeterInput,InvoiceDetailDirect,InvoiceList,InvoiceDetail,FeedbackMng,ReportStat mngStyle
```

---

## 1.4. Cơ sở dữ liệu của ứng dụng

Cơ sở dữ liệu của ứng dụng được xây dựng trên hệ quản trị cơ sở dữ liệu quan hệ nhúng **SQLite** có sẵn trong Android SDK, được quản lý thông qua lớp `DBHelper` (kế thừa từ `SQLiteOpenHelper`). Hệ thống áp dụng phiên bản cơ sở dữ liệu `DATABASE_VERSION = 6` với 8 bảng dữ liệu quan hệ được chuẩn hóa đạt **Dạng chuẩn 3 (3NF)** nhằm loại bỏ dư thừa thông tin, duy trì tính toàn vẹn tham chiếu và tối ưu hóa hiệu năng truy vấn trên thiết bị di động.

### 1.4.1. Sơ đồ thực thể - mối quan hệ (ERD Diagram)

```mermaid
erDiagram
    taikhoan ||--o{ phongtro : "so_huu"
    taikhoan ||--o{ khachthue : "lien_ket_tai_khoan"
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
        string so_dien_thoai UK
        string email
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
    }

    chitiethoadon {
        int id PK
        int id_hoa_don FK
        int id_dich_vu FK
        real so_luong
        real thanh_tien
        real don_gia
        real chi_so_cu
        real chi_so_moi
    }

    phanhoi {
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

### 1.4.2. Thiết kế chi tiết các bảng cơ sở dữ liệu

#### 1. Bảng `taikhoan` (Tài khoản người dùng & phân quyền)
Lưu trữ thông tin xác thực, bảo mật và phân quyền của người dùng trong hệ thống (Quản lý và Người thuê).

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh tài khoản tự tăng |
| `ten_dang_nhap` | `TEXT` | NOT NULL UNIQUE | Tên đăng nhập duy nhất |
| `mat_khau` | `TEXT` | NOT NULL | Mật khẩu tài khoản (chuỗi băm BCrypt + Salt) |
| `ho_ten` | `TEXT` | NOT NULL | Họ và tên người sử dụng |
| `so_dien_thoai` | `TEXT` | NOT NULL UNIQUE | Số điện thoại liên lạc chính thức (duy nhất) |
| `email` | `TEXT` | NULL | Địa chỉ email liên lạc (phục vụ gửi OTP khôi phục mật khẩu) |
| `vai_tro` | `TEXT` | NOT NULL | Quyền hạn: `'QUANLY'`, `'NGUOITHUE'` |
| `trang_thai` | `TEXT` | NOT NULL DEFAULT 'HOAT_DONG' | Trạng thái: `'HOAT_DONG'`, `'KHOA'` |
| `ma_otp` | `TEXT` | NULL | Mã xác thực OTP 6 số phục vụ quên/đặt lại mật khẩu |
| `thoi_gian_otp` | `TEXT` | NULL | Thời hạn hiệu lực của mã OTP (`YYYY-MM-DD HH:MM:SS`) |

#### 2. Bảng `phongtro` (Danh mục phòng trọ)
Quản lý các phòng trọ thuộc quyền sở hữu của từng tài khoản quản lý.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh phòng trọ |
| `id_quan_ly` | `INTEGER` | NOT NULL, FK(`taikhoan.id`) ON DELETE CASCADE | Khóa ngoại xác định quản lý sở hữu phòng |
| `so_phong` | `TEXT` | NOT NULL | Ký hiệu số phòng (VD: "P.101", "P.202") |
| `gia_thue_goc` | `REAL` | NOT NULL | Đơn giá thuê phòng mỗi tháng (VNĐ) |
| `dien_tich` | `REAL` | NULL | Diện tích sử dụng (m²) |
| `suc_chua_toi_da`| `INTEGER` | NOT NULL DEFAULT 2 | Số lượng người ở tối đa |
| `trang_thai` | `TEXT` | NOT NULL DEFAULT 'TRONG' | Tình trạng: `'TRONG'`, `'DANG_THUE'`, `'SUA_CHUA'` |
| `ghi_chu` | `TEXT` | NULL | Mô tả trang thiết bị, tiện nghi phòng |

*Ràng buộc kết hợp:* `UNIQUE(id_quan_ly, so_phong)` đảm bảo mỗi chủ trọ không bị trùng lặp số phòng.

#### 3. Bảng `khachthue` (Hồ sơ khách thuê trọ)
Lưu trữ thông tin căn cước công dân và nhân thân của khách thuê phòng.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh khách thuê |
| `id_tai_khoan` | `INTEGER` | UNIQUE, FK(`taikhoan.id`) ON DELETE SET NULL | Khóa ngoại liên kết tài khoản đăng nhập (nếu có) |
| `ho_va_ten` | `TEXT` | NOT NULL | Họ và tên khách thuê |
| `so_dien_thoai` | `TEXT` | NOT NULL | Số điện thoại liên lạc |
| `so_cccd` | `TEXT` | NOT NULL UNIQUE | Số Căn cước công dân (12 chữ số duy nhất) |
| `que_quan` | `TEXT` | NULL | Quê quán ghi trên CCCD |
| `ngay_sinh` | `TEXT` | NULL | Ngày sinh (`YYYY-MM-DD`) |

#### 4. Bảng `hopdong` (Hợp đồng thuê phòng)
Thiết lập thỏa thuận pháp lý giữa bên Quản lý và Khách thuê đối với phòng trọ cụ thể.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh hợp đồng thuê |
| `id_phong` | `INTEGER` | NOT NULL, FK(`phongtro.id`) ON DELETE CASCADE | Khóa ngoại mã phòng trọ cho thuê |
| `id_khach_thue`| `INTEGER` | NOT NULL, FK(`khachthue.id`) ON DELETE CASCADE | Khóa ngoại khách thuê đại diện ký hợp đồng |
| `ngay_bat_dau` | `TEXT` | NOT NULL | Ngày bắt đầu hiệu lực (`YYYY-MM-DD`) |
| `ngay_ket_thuc`| `TEXT` | NOT NULL | Ngày kết thúc thời hạn (`YYYY-MM-DD`) |
| `tien_dat_coc` | `REAL` | NOT NULL DEFAULT 0 | Tiền đặt cọc giữ chỗ và đảm bảo tài sản (VNĐ) |
| `ky_han_dong_tien`| `INTEGER` | NOT NULL DEFAULT 1 | Chu kỳ thu tiền (1 tháng / 3 tháng) |
| `trang_thai` | `TEXT` | NOT NULL DEFAULT 'HIEU_LUC' | Trạng thái: `'HIEU_LUC'`, `'DA_THANH_LY'` |

#### 5. Bảng `dichvu` (Biểu giá dịch vụ và tiện ích đi kèm)
Quản lý các loại hình dịch vụ phát sinh, phân định rõ dịch vụ đo lường theo công tơ và dịch vụ định mức cố định.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh dịch vụ |
| `id_quan_ly` | `INTEGER` | NOT NULL, FK(`taikhoan.id`) ON DELETE CASCADE | Quản lý thiết lập biểu giá dịch vụ này |
| `ten_dich_vu` | `TEXT` | NOT NULL | Tên dịch vụ (Điện sinh hoạt, Nước máy, Wifi, Rác) |
| `don_gia` | `REAL` | NOT NULL | Đơn giá cho một đơn vị tính (VNĐ) |
| `don_vi_tinh` | `TEXT` | NOT NULL | Đơn vị tính: `'kWh'`, `'Khối'`, `'Phòng'`, `'Xe'` |
| `la_dich_vu_dong_ho`| `INTEGER`| NOT NULL DEFAULT 0 | 1: Tính theo công tơ (điện, nước); 0: Phí cố định |

*Ràng buộc kết hợp:* `UNIQUE(id_quan_ly, ten_dich_vu)` ngăn trùng lặp tên dịch vụ của cùng một chủ trọ.

#### 6. Bảng `hoadon` (Hóa đơn thanh toán định kỳ hàng tháng)
Lưu tổng hợp tài chính phát sinh theo từng chu kỳ tháng của hợp đồng thuê.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh duy nhất của hóa đơn |
| `id_hop_dong` | `INTEGER` | NOT NULL, FK(`hopdong.id`) ON DELETE CASCADE | Khóa ngoại hợp đồng thuê tương ứng |
| `thang_nam` | `TEXT` | NOT NULL | Chu kỳ tính cước hóa đơn (`YYYY-MM`) |
| `tong_tien` | `REAL` | NOT NULL DEFAULT 0 | Tổng tiền phải thanh toán (VNĐ) |
| `trang_thai_thanh_toan`| `TEXT` | NOT NULL DEFAULT 'CHUA_THU' | Tình trạng: `'CHUA_THU'`, `'DA_THU'` |
| `ngay_thanh_toan` | `TEXT` | NULL | Thời điểm thanh toán (`YYYY-MM-DD HH:MM:SS`) |

*Ràng buộc kết hợp:* `UNIQUE(id_hop_dong, thang_nam)` đảm bảo mỗi hợp đồng chỉ có một hóa đơn trong cùng một chu kỳ tháng.

#### 7. Bảng `chitiethoadon` (Bảng kê chi tiết từng dòng hóa đơn)
Bóc tách chi tiết từng dịch vụ cấu thành hóa đơn, lưu trữ sản lượng tiêu thụ thực tế, đơn giá tại thời điểm lập hóa đơn (snapshot), chỉ số đồng hồ và thành tiền để phục vụ đối chiếu minh bạch.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh dòng chi tiết hóa đơn |
| `id_hoa_don` | `INTEGER` | NOT NULL, FK(`hoadon.id`) ON DELETE CASCADE | Khóa ngoại trỏ về hóa đơn tổng |
| `id_dich_vu` | `INTEGER` | NOT NULL, FK(`dichvu.id`) ON DELETE CASCADE | Khóa ngoại trỏ về danh mục dịch vụ |
| `so_luong` | `REAL` | NOT NULL DEFAULT 1 | Sản lượng sử dụng thực tế trong kỳ |
| `thanh_tien` | `REAL` | NOT NULL | Thành tiền chi tiết của dịch vụ (VNĐ) |
| `don_gia` | `REAL` | NOT NULL DEFAULT 0 | Đơn giá dịch vụ tại thời điểm lập hóa đơn (VNĐ/đơn vị) — snapshot loại bỏ phụ thuộc bắc cầu vào bảng `dichvu` |
| `chi_so_cu` | `REAL` | DEFAULT 0 | Chỉ số công tơ đầu kỳ (đối với dịch vụ đồng hồ) |
| `chi_so_moi` | `REAL` | DEFAULT 0 | Chỉ số công tơ cuối kỳ (đối với dịch vụ đồng hồ) |

*Ràng buộc kết hợp:* `UNIQUE(id_hoa_don, id_dich_vu)` đảm bảo mỗi dịch vụ chỉ xuất hiện một lần trong một hóa đơn.

#### 8. Bảng `phanhoi` (Phiếu phản ánh sự cố kỹ thuật)
Kênh tiếp nhận chính thức các yêu cầu sửa chữa, khắc phục cơ sở vật chất từ khách thuê tới bên quản lý.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh phiếu phản ánh |
| `id_phong` | `INTEGER` | NOT NULL, FK(`phongtro.id`) ON DELETE CASCADE | Khóa ngoại phòng phát sinh sự cố |
| `id_khach_thue`| `INTEGER` | NOT NULL, FK(`khachthue.id`) ON DELETE CASCADE | Khóa ngoại khách thuê gửi phiếu báo hỏng |
| `tieu_de` | `TEXT` | NOT NULL | Tóm tắt sự cố (VD: "Vòi nước bồn rửa chén rò rỉ") |
| `noi_dung` | `TEXT` | NOT NULL | Mô tả chi tiết hiện tượng hư hỏng |
| `hinh_anh` | `TEXT` | NULL | Đường dẫn tệp ảnh / Base64 ảnh hiện trường chụp đính kèm |
| `ngay_gui` | `TEXT` | NOT NULL | Thời điểm gửi phiếu (`YYYY-MM-DD HH:MM:SS`) |
| `trang_thai_xu_ly`| `TEXT` | NOT NULL DEFAULT 'CHO_XU_LY' | Tiến độ: `'CHO_XU_LY'`, `'DANG_SUA'`, `'HOAN_TAT'` |

### 1.4.3. Đánh giá chuẩn hóa cơ sở dữ liệu (Chuẩn 3NF - Third Normal Form)
Hệ thống cơ sở dữ liệu SQLite của Roomzy được thiết kế và kiểm chứng tuân thủ nghiêm ngặt **Dạng chuẩn 3 (3NF)**:
1. **Dạng chuẩn 1 (1NF - First Normal Form):**
   - Mọi thuộc tính trong tất cả các bảng đều có giá trị nguyên tố (Atomic values), không chứa thuộc tính phức hợp hoặc danh sách giá trị lặp (Repeating groups).
   - Mỗi bảng đều sở hữu khóa chính định danh duy nhất (`id` kiểu `INTEGER PRIMARY KEY AUTOINCREMENT`).
2. **Dạng chuẩn 2 (2NF - Second Normal Form):**
   - Đạt chuẩn 1NF.
   - Toàn bộ các bảng sử dụng khóa chính đơn thuộc tính (`id`), do đó không tồn tại phụ thuộc hàm bộ phận vào một phần của khóa chính (Partial functional dependency). Mọi thuộc tính không khóa đều phụ thuộc hàm đầy đủ vào khóa chính của bảng.
3. **Dạng chuẩn 3 (3NF - Third Normal Form):**
   - Đạt chuẩn 2NF.
   - Không tồn tại phụ thuộc hàm bắc cầu (Transitive functional dependency) giữa các thuộc tính không khóa. Mọi thuộc tính không khóa đều phụ thuộc trực tiếp vào khóa chính.
   - Bảng `hoadon` chỉ lưu thông tin tổng hợp tài chính của chu kỳ (tổng tiền, trạng thái thanh toán) mà **không lưu trữ chỉ số công tơ điện nước** — toàn bộ dữ liệu chỉ số đồng hồ được quản lý tập trung tại bảng `chitiethoadon` thông qua các cột `chi_so_cu` và `chi_so_moi`, loại bỏ hoàn toàn dư thừa dữ liệu trùng lặp giữa hai bảng.
   - Bảng `chitiethoadon` lưu trữ cột `don_gia` (đơn giá snapshot tại thời điểm lập hóa đơn) nhằm loại bỏ phụ thuộc hàm bắc cầu `id_chi_tiet → id_dich_vu → don_gia`. Khi chủ trọ thay đổi biểu giá dịch vụ trong bảng `dichvu`, các hóa đơn lịch sử vẫn phản ánh chính xác đơn giá áp dụng tại thời điểm phát hành.
   - Cột `tong_tien` trong bảng `hoadon` được lưu trữ như một giá trị snapshot bất biến (Immutable Financial Snapshot) phục vụ mục đích bảo toàn chứng từ tài chính lịch sử, đảm bảo giá trị thanh toán thực tế không bị thay đổi khi cấu hình dịch vụ hoặc biểu giá được cập nhật sau thời điểm phát hành hóa đơn.

### 1.4.4. Kiến trúc tổ chức mã nguồn và quản lý dữ liệu
Mã nguồn ứng dụng bao gồm **49 lớp Java** được tổ chức theo cấu trúc phân tầng rõ ràng (Modular Package Layout):
1. **Gói mô hình thực thể (`com.rbys.roomzy.model` - 8 POJO Models):**
   - Định nghĩa các lớp thực thể: `TaiKhoan`, `PhongTro`, `KhachThue`, `HopDong`, `DichVu`, `HoaDon`, `ChiTietHoaDon`, `PhanHoi`.
   - Các lớp hiện thực giao diện `Serializable`, hỗ trợ truyền/nhận đối tượng nguyên vẹn giữa các `Activity` thông qua `Intent` và `Bundle`.
2. **Gói truy xuất dữ liệu (`com.rbys.roomzy.data` - 9 Classes):**
   - `DBHelper`: Kế thừa `SQLiteOpenHelper`, quản lý vòng đời tạo bảng, nâng cấp phiên bản (`DATABASE_VERSION = 4`) và bật ràng buộc khóa ngoại `PRAGMA foreign_keys=ON;`.
   - `DatabaseSeeder`: Cung cấp hàm `seedIfEmpty()`, tự động nạp dữ liệu khởi tạo phong phú và tối ưu băm mật khẩu một lần.
   - Các lớp nguồn dữ liệu chuyên trách (`*DataSource`): `TaiKhoanDataSource`, `PhongTroDataSource`, `KhachThueDataSource`, `HopDongDataSource`, `DichVuDataSource`, `HoaDonDataSource`, `PhanHoiDataSource`. Đảm bảo đóng mở kết nối rõ ràng (`open()`, `close()`), thao tác với `ContentValues`, `Cursor` theo các phương thức CRUD an toàn.
3. **Gói giao diện (`com.rbys.roomzy.ui` - 25 Classes):**
   - `BaseActivity`: Lớp nền quản lý trạng thái chung.
   - `ui.auth` (7 Activities): Phân hệ xác thực, đăng nhập, đăng ký, OTP và hồ sơ cá nhân.
   - `ui.manager` (13 Activities): Phân hệ nghiệp vụ dành cho chủ nhà trọ.
   - `ui.tenant` (4 Activities): Phân hệ nghiệp vụ dành cho người thuê trọ.
4. **Gói bộ tiếp hợp danh sách (`com.rbys.roomzy.adapter` - 5 Adapters):**
   - Quản lý hiển thị `RecyclerView`: `PhongTroAdapter`, `KhachThueAdapter`, `HopDongAdapter`, `HoaDonAdapter`, `PhanHoiAdapter`.
5. **Gói tiện ích (`com.rbys.roomzy.util` - 1 Class):**
   - `SessionManager`: Quản lý phiên làm việc của người dùng bằng `SharedPreferences`, lưu thông tin đăng nhập, vai trò và trạng thái phiên.

### 1.4.5. Giải pháp an toàn thông tin và bảo mật cơ sở dữ liệu
Hệ thống triển khai các giải pháp an toàn thông tin kỹ thuật sau:
1. **Bảo mật lưu trữ mật khẩu (BCrypt Password Hashing with Salt):**
   - Mật khẩu người dùng hoàn toàn không lưu dưới dạng văn bản rõ (plaintext).
   - Hệ thống áp dụng thuật toán băm một chiều an toàn `BCrypt` kết hợp chuỗi muối ngẫu nhiên (Salt) với độ phức tạp `cost = 12` trước khi lưu vào cột `mat_khau`. Khi đăng nhập, phương thức `BCrypt.verifyer().verify()` được sử dụng để xác thực, triệt tiêu nguy cơ lộ mật khẩu ngay cả khi tệp CSDL SQLite bị trích xuất.
2. **Phòng chống tấn công chèn mã SQL (SQL Injection Prevention):**
   - Tuyệt đối không nối chuỗi trực tiếp vào câu lệnh SQL. Mọi thao tác truy vấn và cập nhật dữ liệu với `SQLiteDatabase` đều thực thi thông qua cơ chế tham số hóa dữ liệu (Parameterized Queries) sử dụng mảng `selectionArgs` hoặc các phương thức chuẩn của Android SDK (`insertWithOnConflict()`, `update()`, `delete()`, `query()`).
3. **Kiểm soát truy cập dựa trên vai trò (RBAC) & Cô lập dữ liệu:**
   - Phân quyền nghiêm ngặt giữa hai vai trò: `QUANLY` và `NGUOITHUE`.
   - Ngăn ngừa lỗ hổng tham chiếu đối tượng trực tiếp không an toàn (IDOR): Mọi câu lệnh truy vấn dữ liệu phòng, khách thuê, hợp đồng và hóa đơn của chủ trọ đều bắt buộc kèm điều kiện `WHERE id_quan_ly = ?`, đảm bảo không thể xem hoặc can thiệp trái phép vào dữ liệu ngoài phạm vi cho phép.
4. **Xác thực khôi phục mật khẩu hai bước qua OTP:**
   - Quy trình khôi phục mật khẩu bắt buộc phải trải qua bước xác minh mã OTP 6 chữ số có giới hạn thời gian hiệu lực (thời hạn 5 phút kể từ lúc khởi tạo) được kiểm soát qua cột `ma_otp` và `thoi_gian_otp`. Mật khẩu chỉ được phép cập nhật mới khi mã OTP còn hạn và trùng khớp chính xác.
5. **Kiểm định dữ liệu đầu vào (Input Validation):**
   - Kiểm tra định dạng số điện thoại (10 chữ số), số CCCD (12 chữ số) và độ mạnh mật khẩu ngay tại tầng giao diện trước khi lưu vào cơ sở dữ liệu.

### 1.4.6. Bộ dữ liệu thử nghiệm và kiểm thử hệ thống (Dataset Seeding)
Để phục vụ công tác kiểm thử toàn diện các chức năng ứng dụng, lớp [DatabaseSeeder.java](file:///c:/Personal/School/Android/Android_RoomRentalManagement/Roomzy/app/src/main/java/com/rbys/roomzy/data/DatabaseSeeder.java) tích hợp bộ dữ liệu thực tế được trích xuất trực tiếp từ tệp bảng tính [source_data.xlsx](file:///c:/Personal/School/Android/Android_RoomRentalManagement/Docs/source_data.xlsx):
1. **Dữ liệu tài khoản & khách thuê:**
   - 2 tài khoản Quản lý: `chutro1` (Nguyễn Văn Quản Lý - SĐT `0901234567`) và `chutro2` (Huỳnh Đăng Khoa - SĐT `0901234568`).
   - 60 tài khoản Người thuê: Gồm tài khoản mặc định `khach1` (Trần Thị Thuê Phòng) và 59 tài khoản `khach2` đến `khach60` tương ứng với 59 sinh viên trong danh sách lớp học phần (Cao Hoàng Anh Vũ, Phạm Minh Đức, Trần Duy Long, Nguyễn Việt Tiến, Nguyễn Trọng Hiếu, v.v.). Mật khẩu đồng bộ cho toàn bộ tài khoản thử nghiệm là `Password123@`.
   - Mỗi khách thuê đều sở hữu mã định danh CCCD 12 số duy nhất (dựa trên MSSV), quê quán tại các tỉnh thành thực tế và ngày sinh hợp lệ.
2. **Dữ liệu phòng trọ:**
   - Khởi tạo 20 phòng trọ thuộc 4 tầng (P.101 đến P.405) với diện tích từ 16m² đến 35m², đơn giá thuê từ 2.000.000đ đến 3.800.000đ/tháng, bao gồm 13 phòng đang thuê (`DANG_THUE`), 5 phòng còn trống (`TRONG`) và 2 phòng đang sửa chữa (`SUA_CHUA`).
3. **Dữ liệu hợp đồng:**
   - 13 hợp đồng đang có hiệu lực (`HIEU_LUC`) liên kết các phòng đang thuê với khách thuê đại diện.
   - 4 hợp đồng đã thanh lý (`DA_THANH_LY`) trong năm 2025 phục vụ kiểm thử tính năng tra cứu lịch sử hợp đồng.
4. **Dữ liệu dịch vụ & hóa đơn:**
   - 6 loại dịch vụ tiện ích hoàn chỉnh: Điện sinh hoạt (3.500 đ/kWh), Nước máy (15.000 đ/Khối), Wifi cáp quang (50.000 đ/Phòng), Vệ sinh - Rác (30.000 đ/Phòng), Giữ xe máy (100.000 đ/Xe), Phí quản lý & bảo trì (50.000 đ/Phòng).
   - Hóa đơn tháng `2026-09` đã thu toàn bộ (`DA_THU`) và hóa đơn tháng `2026-10` kết hợp trạng thái `DA_THU` và `CHUA_THU`, kèm đầy đủ bản ghi bóc tách chi tiết dịch vụ (`chitiethoadon`) để kiểm thử tính năng tính toán dòng tiền và xác nhận thanh toán.
5. **Dữ liệu phản hồi sự cố kỹ thuật:**
   - 10 phiếu phản ánh sự cố thực tế với đầy đủ 3 trạng thái: `CHO_XU_LY` (Chờ xử lý), `DANG_SUA` (Đang sửa chữa) và `HOAN_TAT` (Hoàn tất).

---

## 1.5. Vai trò các thành viên

*Tên nhóm: Nhóm Roomzy (Nhóm 4)*  
*Học phần: Phát triển ứng dụng di động*  
*Giảng viên hướng dẫn: ThS. Nguyễn Kim Duy*

Kế hoạch phân công nhiệm vụ của các thành viên trong nhóm được xác định dựa trên thế mạnh chuyên môn và vai trò trong đồ án:

| STT | MSSV | Họ tên | Vai trò | Nội dung thực hiện |
|:---:|:---:|:---|:---|:---|
| **1** | **2324802010254** | **Huỳnh Đăng Khoa** | **Leader**<br>**Database Developer**<br>**Android Developer** | - Chịu trách nhiệm điều phối tiến độ, phân chia nhiệm vụ cho các thành viên trong nhóm.<br>- Khảo sát yêu cầu nghiệp vụ và thiết kế mô hình cơ sở dữ liệu quan hệ SQLite chuẩn 3NF.<br>- Thiết lập kiến trúc an toàn thông tin: Băm mật khẩu BCrypt, phòng chống SQL Injection, phân quyền RBAC và kiểm soát dữ liệu theo tài khoản quản lý (`id_quan_ly`).<br>- Xây dựng các lớp khởi tạo CSDL (`DBHelper` v4) và các lớp nguồn dữ liệu (`*DataSource`).<br>- Hiện thực lập trình các màn hình: Bảng điều khiển Quản lý, Quản lý danh mục phòng trọ, Ghi nhận chỉ số điện nước, Khởi tạo và quản lý hóa đơn tháng.<br>- Quản lý kho mã nguồn dự án trên GitHub và thực hiện tích hợp mã nguồn. |
| **2** | **2324802010265** | **Đỗ Tuấn Kiệt** | **Reporter**<br>**Presenter**<br>**Android Developer** | - Khảo sát thực tế nghiệp vụ, xây dựng hệ thống ca sử dụng (Use Case UML) và làm rõ các mối quan hệ `<<include>>`, `<<extend>>`.<br>- Thiết kế layout giao diện người dùng (XML) theo quy chuẩn Material Design 3 trên Android Studio.<br>- Hiện thực lập trình phân hệ Xác thực & Bảo mật: Màn hình Đăng nhập, Đăng ký, Quên mật khẩu, Xác thực OTP, Đặt lại mật khẩu, Đổi mật khẩu và Quản lý hồ sơ cá nhân.<br>- Hiện thực các màn hình: Quản lý khách thuê, Quản lý hợp đồng, Phản ánh sự cố và Báo cáo thống kê thu chi.<br>- Soạn thảo toàn văn tài liệu báo cáo Đồ án môn học theo đúng mẫu quy định của nhà trường.<br>- Thiết kế slide thuyết trình và chuẩn bị kịch bản demo ứng dụng trong buổi báo cáo bảo vệ đồ án. |
