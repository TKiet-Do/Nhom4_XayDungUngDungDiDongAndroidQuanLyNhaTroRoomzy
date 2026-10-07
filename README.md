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

### 1.1.1. Đặt vấn đề và bối cảnh thực tiễn
Trong xu thế chuyển đổi số mạnh mẽ hiện nay, việc ứng dụng công nghệ thông tin vào công tác vận hành và quản lý bất động sản cho thuê (nhà trọ, chung cư mini, phòng cho thuê) đã trở thành một nhu cầu cấp thiết. Tại các đô thị lớn cũng như các khu công nghiệp tập trung, số lượng người nhập cư, sinh viên và người lao động có nhu cầu thuê trọ là rất lớn, kéo theo sự bùng nổ của các mô hình kinh doanh nhà trọ với quy mô đa dạng.

Tuy nhiên, qua khảo sát thực tế của nhóm tác giả, công tác quản lý tại phần lớn các cơ sở nhà trọ hiện nay vẫn gặp phải nhiều rào cản và bất cập lớn:
1. **Phương thức ghi chép thủ công và phân tán:** Đa số các chủ nhà trọ vẫn duy trì việc quản lý sổ sách viết tay hoặc ứng dụng các bảng tính Excel một cách rời rạc. Cách làm này tiềm ẩn nguy cơ thất lạc dữ liệu, rách hỏng sổ sách và khó khăn khi cần tra cứu lịch sử lưu trú của khách thuê.
2. **Sai sót trong tính toán chi phí định kỳ:** Vào mỗi chu kỳ thanh toán cuối tháng, việc chốt chỉ số công tơ điện, đồng hồ nước, tổng hợp phí dịch vụ (rác, vệ sinh, internet, gửi xe) thường tốn rất nhiều thời gian và dễ nảy sinh nhầm lẫn, dẫn đến sự thiếu minh bạch và phát sinh tranh chấp không đáng có giữa chủ trọ và người thuê.
3. **Thiếu kênh giao tiếp và tương tác hai chiều:** Người thuê phòng thường ở vào thế bị động khi nhận thông báo đóng tiền, không theo dõi được lịch sử tiêu thụ điện nước của phòng mình, cũng như gặp khó khăn khi muốn gửi phản ánh về các sự cố hỏng hóc cơ sở vật chất (điện, nước, khóa cửa) đến người quản lý.
4. **Nhu cầu về một mô hình dịch vụ quản lý tiện ích (Software as a Service - SaaS):** Nhiều chủ trọ mong muốn có một giải pháp phần mềm chuyên nghiệp mà không cần phải đầu tư chi phí lớn để tự xây dựng hệ thống riêng. Họ sẵn sàng thuê lại quyền sử dụng một ứng dụng di động hoàn chỉnh từ một đơn vị phát triển để vận hành dãy trọ của mình một cách chuyên nghiệp.

Xuất phát từ thực trạng trên, nhóm chúng em quyết định nghiên cứu và thực hiện đề tài **"Xây dựng ứng dụng Android Quản lý nhà trọ Roomzy"**. Ứng dụng được thiết kế theo hướng nền tảng dịch vụ, đóng vai trò là cầu nối quản lý toàn diện giữa ba đối tượng: **Đơn vị cung cấp ứng dụng (Admin)**, **Bên thuê giải pháp quản lý (Quản lý/Chủ trọ)** và **Khách thuê phòng (Người thuê)**.

### 1.1.2. Mục tiêu nghiên cứu của đề tài
Đề tài hướng tới việc giải quyết triệt để các hạn chế của phương pháp quản lý truyền thống, với các mục tiêu cụ thể như sau:
- **Xây dựng giải pháp phần mềm di động khép kín:** Cung cấp ứng dụng di động chạy trên hệ điều hành Android, giao diện thân thiện, dễ thao tác cho cả người lớn tuổi (chủ trọ) và các bạn trẻ (sinh viên, người thuê phòng).
- **Tự động hóa quy trình nghiệp vụ thuê trọ:** Chuẩn hóa toàn bộ vòng đời thuê phòng từ khâu tiếp nhận thông tin khách, lập hợp đồng, bàn giao phòng, ghi nhận chỉ số điện nước định kỳ, xuất hóa đơn tự động và theo dõi công nợ.
- **Minh bạch hóa thông tin và tài chính:** Giúp người quản lý nắm bắt chính xác dòng tiền thu chi, tỷ lệ lấp đầy phòng trống; đồng thời cung cấp cho người thuê công cụ tra cứu tức thời chi phí phát sinh hàng tháng kèm lịch sử sử dụng dịch vụ.
- **Tối ưu hóa dữ liệu với hệ quản trị cơ sở dữ liệu nhúng SQLite:** Đảm bảo toàn bộ cấu trúc dữ liệu được thiết kế chuẩn mực, toàn vẹn tham chiếu, truy vấn nhanh chóng và hoạt động ổn định trên thiết bị di động.

### 1.1.3. Phạm vi nghiên cứu và đối tượng áp dụng
- **Phạm vi đối tượng phục vụ:**
  - **Admin (Nhà cung cấp dịch vụ phần mềm Roomzy):** Đơn vị chịu trách nhiệm duy trì ứng dụng, quản lý tài khoản và cấp quyền sử dụng cho các bên quản lý nhà trọ thuê app.
  - **Quản lý (Chủ cơ sở trọ / Người quản lý bên thứ ba):** Đơn vị thuê lại giải pháp Roomzy để trực tiếp vận hành khu trọ của mình (quản lý danh sách phòng, hợp đồng, dịch vụ, xuất hóa đơn và xử lý khiếu nại).
  - **Người thuê (Khách trọ):** Cá nhân thuê phòng trọ từ Quản lý, sử dụng ứng dụng để xem hợp đồng, tra cứu hóa đơn, theo dõi chỉ số điện nước và gửi yêu cầu sửa chữa.
- **Phạm vi kỹ thuật:**
  - Ứng dụng di động cài đặt độc lập trên hệ điều hành Android (tương thích từ phiên bản Android 8.0 Oreo - API 26 trở lên).
  - Sử dụng cơ sở dữ liệu cục bộ **SQLite** lưu trữ dữ liệu an toàn, có khả năng xử lý giao dịch ACID cao, phù hợp cho bài toán quản lý trên thiết bị di động.

---

## 1.2. Sơ đồ chức năng (Use Case Diagram)

### 1.2.1. Xác định tác nhân hệ thống (Actors)
Hệ thống xác định rõ 3 tác nhân chính tham gia tương tác:
1. **Admin (Người quản trị / Nhà cung cấp dịch vụ):** Là tác nhân có thẩm quyền cao nhất trên nền tảng, thực hiện quản trị tài khoản của các đơn vị quản lý thuê ứng dụng, theo dõi hoạt động kích hoạt và cấu hình thông số kỹ thuật toàn hệ thống.
2. **Quản lý (Chủ trọ / Người vận hành nhà trọ bên thứ ba):** Là tác nhân trung tâm vận hành nghiệp vụ nhà trọ, sử dụng tài khoản được cấp để khai báo cơ sở dữ liệu phòng, quản lý hợp đồng khách thuê, thiết lập đơn giá dịch vụ, ghi nhận chỉ số công tơ, khởi tạo hóa đơn hàng tháng và tiếp nhận phản ánh sửa chữa.
3. **Người thuê (Khách thuê phòng):** Là tác nhân trực tiếp cư trú tại phòng trọ, sử dụng ứng dụng để giám sát minh bạch các thông tin liên quan đến phòng mình đang thuê: xem hợp đồng, tra cứu chi tiết hóa đơn, theo dõi lịch sử số điện - nước và gửi phiếu yêu cầu hỗ trợ/sửa chữa.

### 1.2.2. Biểu đồ Use Case tổng quát (Trình bày theo chiều ngang từ trái sang phải)

Dưới đây là sơ đồ Use Case tổng quát mô tả mối quan hệ tương tác giữa 3 tác nhân với các phân hệ chức năng cốt lõi của ứng dụng Roomzy:

```mermaid
flowchart LR
    %% Định nghĩa các Actor
    subgraph Actors_Left["Tác nhân quản trị & vận hành"]
        Admin["Admin<br>(Nhà cung cấp dịch vụ)"]
        QuanLy["Quản lý<br>(Bên thứ ba thuê app)"]
    end

    subgraph System["HỆ THỐNG QUẢN LÝ NHÀ TRỌ ROOMZY"]
        %% Nhóm chức năng của Admin
        subgraph Group_Admin["Phân hệ Quản trị nền tảng"]
            UC_DangNhap(["Đăng nhập & Xác thực"])
            UC_QL_TaiKhoan(["Quản lý tài khoản quản lý"])
            UC_CauHinh_HeThong(["Cấu hình & Giám sát hệ thống"])
        end

        %% Nhóm chức năng của Quản lý
        subgraph Group_QuanLy["Phân hệ Vận hành nhà trọ"]
            UC_QL_Phong(["Quản lý danh mục phòng trọ"])
            UC_QL_KhachThue(["Quản lý hồ sơ khách thuê"])
            UC_QL_HopDong(["Quản lý hợp đồng thuê trọ"])
            UC_QL_DichVu(["Cấu hình biểu giá dịch vụ"])
            UC_Ghi_ChiSo(["Ghi nhận chỉ số điện / nước"])
            UC_Lap_HoaDon(["Khởi tạo & Quản lý hóa đơn"])
            UC_XacNhan_TT(["Xác nhận thanh toán"])
            UC_XuLy_PhanHoi(["Tiếp nhận & Xử lý phản hồi"])
            UC_ThongKe(["Báo cáo thống kê thu chi"])
        end

        %% Nhóm chức năng của Người thuê
        subgraph Group_NguoiThue["Phân hệ Dành cho khách thuê"]
            UC_Xem_HopDong(["Tra cứu hợp đồng phòng"])
            UC_Xem_ChiSo(["Theo dõi chỉ số tiêu thụ"])
            UC_Xem_HoaDon(["Tra cứu chi tiết hóa đơn"])
            UC_Gui_PhanHoi(["Gửi yêu cầu sửa chữa / Phản ánh"])
        end
    end

    subgraph Actors_Right["Tác nhân thụ hưởng"]
        NguoiThue["Người thuê<br>(Khách thuê trọ)"]
    end

    %% Tương tác của Admin
    Admin --> UC_DangNhap
    Admin --> UC_QL_TaiKhoan
    Admin --> UC_CauHinh_HeThong

    %% Tương tác của Quản lý
    QuanLy --> UC_DangNhap
    QuanLy --> UC_QL_Phong
    QuanLy --> UC_QL_KhachThue
    QuanLy --> UC_QL_HopDong
    QuanLy --> UC_QL_DichVu
    QuanLy --> UC_Ghi_ChiSo
    QuanLy --> UC_Lap_HoaDon
    QuanLy --> UC_XacNhan_TT
    QuanLy --> UC_XuLy_PhanHoi
    QuanLy --> UC_ThongKe

    %% Tương tác của Người thuê
    NguoiThue --> UC_DangNhap
    NguoiThue --> UC_Xem_HopDong
    NguoiThue --> UC_Xem_ChiSo
    NguoiThue --> UC_Xem_HoaDon
    NguoiThue --> UC_Gui_PhanHoi

    %% Quan hệ giữa các chức năng nghiệp vụ
    UC_Ghi_ChiSo -.->|kích hoạt| UC_Lap_HoaDon
    UC_Lap_HoaDon -.->|cung cấp dữ liệu| UC_Xem_HoaDon
    UC_Gui_PhanHoi -.->|gửi tới| UC_XuLy_PhanHoi
```

### 1.2.3. Bảng phân rã và đặc tả chức năng chi tiết

Nhằm làm rõ trách nhiệm và hành vi nghiệp vụ của từng tác nhân, bảng phân rã dưới đây đặc tả chi tiết toàn bộ các trường hợp sử dụng trong hệ thống:

| Tác nhân | Phân hệ chức năng | Tên Use Case | Mô tả chi tiết hành động và ràng buộc nghiệp vụ |
|:---|:---|:---|:---|
| **Admin** | Quản trị nền tảng | Đăng nhập hệ thống | Xác thực danh tính quản trị viên cấp cao bằng tài khoản và mật khẩu được mã hóa an toàn. |
| | | Quản lý tài khoản quản lý | Khởi tạo tài khoản cho các bên thứ ba có nhu cầu thuê app; kích hoạt, tạm dừng hoặc thu hồi quyền truy cập khi hết hạn hợp đồng thuê giải pháp. |
| | | Cấu hình & giám sát | Thiết lập các thông số dùng chung của hệ thống, theo dõi danh sách cơ sở trọ đang hoạt động trên nền tảng. |
| **Quản lý** | Quản lý phòng trọ | Thêm/Sửa/Xóa phòng | Khai báo mã số phòng, đơn giá thuê cơ bản, diện tích, sức chứa tối đa và mô tả tiện nghi kèm theo. |
| | | Quản lý trạng thái phòng | Cập nhật linh hoạt tình trạng: *Còn trống*, *Đang cho thuê*, *Đang bảo trì/sửa chữa*. |
| | Quản lý khách thuê | Khai báo khách thuê mới | Tiếp nhận và số hóa hồ sơ khách trọ: Họ và tên, số điện thoại, số CCCD/CMND, quê quán, năm sinh, ảnh căn cước. |
| | | Tra cứu & Quản lý nhân khẩu | Xem danh sách khách đang cư trú theo từng phòng, cập nhật thay đổi thành viên ở cùng phòng. |
| | Quản lý hợp đồng | Lập hợp đồng mới | Liên kết giữa phòng trọ và khách đại diện thuê; xác lập ngày bắt đầu, ngày kết thúc, kỳ hạn đóng tiền và tiền đặt cọc. |
| | | Thanh lý hợp đồng | Chấm dứt hợp đồng khi khách dọn đi, đối soát tiền cọc, chuyển trạng thái phòng trở về *Còn trống*. |
| | Quản lý dịch vụ | Cấu hình giá dịch vụ | Thiết lập biểu giá điện (VNĐ/kWh), nước (VNĐ/khối hoặc người), internet, phí rác và phụ thu theo tháng. |
| | Quản lý điện nước | Ghi chỉ số công tơ | Nhập số điện/nước đầu kỳ và cuối kỳ mỗi tháng, hệ thống tự động kiểm tra tính hợp lệ (chỉ số mới phải lớn hơn hoặc bằng chỉ số cũ). |
| | Hóa đơn & Thu chi | Tạo hóa đơn chu kỳ | Tự động tính toán tổng tiền: `Tiền phòng + Tiền điện tiêu thụ + Tiền nước tiêu thụ + Phí dịch vụ cố định` và kết xuất hóa đơn chi tiết. |
| | | Xác nhận thanh toán | Ghi nhận thanh toán hóa đơn khi nhận được chuyển khoản hoặc tiền mặt; lưu vết ngày giờ thanh toán. |
| | Tiếp nhận phản hồi | Xử lý yêu cầu sửa chữa | Xem các phiếu báo hỏng hóc từ người thuê gửi lên; cập nhật tiến độ xử lý: *Chờ xử lý*, *Đang sửa*, *Hoàn tất*. |
| | Báo cáo thống kê | Thống kê doanh thu | Biểu đồ tổng kết doanh thu theo từng tháng/quý; thống kê công nợ chưa thu và tỷ lệ lấp đầy phòng. |
| **Người thuê** | Tra cứu thông tin | Xem hợp đồng thuê | Xem chi tiết điều khoản hợp đồng phòng mình đang thuê, giá thuê niêm yết, thời hạn hết hạn và tiền cọc. |
| | | Tra cứu hóa đơn | Xem chi tiết bảng kê tiền phòng, chỉ số điện nước cùng các khoản phí dịch vụ hàng tháng. |
| | | Theo dõi chỉ số tiêu thụ | Giám sát lịch sử mức độ sử dụng điện, nước qua các tháng để chủ động điều chỉnh mức chi tiêu. |
| | Tương tác & Góp ý | Gửi yêu cầu sửa chữa | Điền biểu mẫu báo hỏng thiết bị phòng (bóng đèn, vòi nước, khóa cửa), đính kèm mô tả để Quản lý tiếp nhận xử lý. |

---

## 1.3. Các màn hình ứng dụng và sơ đồ liên kết các màn hình

### 1.3.1. Danh sách các màn hình dự kiến xây dựng
Căn cứ vào phân quyền của 3 tác nhân, giao diện ứng dụng được cấu trúc rõ ràng thành các phân vùng màn hình sau:

1. **Màn hình Đăng nhập & Xác thực (Login Activity):** Màn hình khởi động cho phép lựa chọn vai trò (Admin / Quản lý / Người thuê) và xác thực tài khoản để điều hướng vào đúng không gian làm việc.
2. **Khu vực dành cho Admin:**
   - *Màn hình Quản trị đối tác (Admin Dashboard Activity):* Danh sách các đơn vị thuê app, trạng thái tài khoản kích hoạt và hạn thuê dịch vụ.
   - *Màn hình Cấp mới tài khoản đối tác (Create Partner Activity):* Nhập thông tin chủ trọ, cấp phát thông tin đăng nhập và gói dịch vụ.
3. **Khu vực dành cho Quản lý (Chủ trọ bên thứ ba):**
   - *Màn hình Bảng điều khiển chính (Manager Dashboard Activity):* Thống kê trực quan số phòng trống, phòng đang thuê, cảnh báo công nợ và lối tắt thao tác nhanh.
   - *Màn hình Quản lý danh sách phòng (Room Management Activity):* Hiển thị lưới phòng trọ trực quan kèm bộ lọc trạng thái (Trống / Đang thuê / Bảo trì).
   - *Màn hình Chi tiết phòng trọ (Room Detail Activity):* Thông tin trang thiết bị, hợp đồng hiện tại và danh sách thành viên đang ở.
   - *Màn hình Thêm/Chỉnh sửa phòng (Add/Edit Room Activity):* Biểu mẫu nhập số phòng, diện tích, đơn giá và cấu hình dịch vụ.
   - *Màn hình Quản lý khách thuê (Tenant List Activity):* Danh sách toàn bộ khách trọ, hỗ trợ tìm kiếm nhanh theo tên, số điện thoại, số CCCD.
   - *Màn hình Quản lý hợp đồng (Contract Management Activity):* Danh sách hợp đồng đang hiệu lực, sắp hết hạn; form lập hợp đồng mới.
   - *Màn hình Ghi chỉ số dịch vụ (Meter Input Activity):* Giao diện nhập nhanh số điện, nước cho từng phòng vào ngày chốt số cuối tháng.
   - *Màn hình Quản lý hóa đơn (Invoice Management Activity):* Danh sách hóa đơn chia theo tháng, lọc theo trạng thái *Chưa thanh toán* / *Đã thanh toán*.
   - *Màn hình Chi tiết hóa đơn (Invoice Detail Activity):* Bảng kê chi tiết các khoản thu, tính năng xác nhận đã thanh toán và chia sẻ hóa đơn.
   - *Màn hình Tiếp nhận phản ánh sửa chữa (Feedback Management Activity):* Danh sách phiếu báo hỏng thiết bị từ khách thuê gửi lên và nút cập nhật tiến độ xử lý.
   - *Màn hình Báo cáo thống kê (Statistical Report Activity):* Đồ thị trực quan về doanh thu theo tháng và tỷ lệ lấp đầy phòng.
4. **Khu vực dành cho Người thuê:**
   - *Màn hình Trang chủ người thuê (Tenant Home Activity):* Thông tin tổng quan phòng đang thuê, thông báo hóa đơn mới nhất cần thanh toán.
   - *Màn hình Tra cứu hóa đơn chi tiết (Tenant Invoice View Activity):* Bảng phân tích chi tiết các mục tiền phòng, số điện, số nước đã sử dụng trong tháng.
   - *Màn hình Gửi yêu cầu sửa chữa (Submit Maintenance Activity):* Biểu mẫu gửi tiêu đề sự cố, mô tả chi tiết vị trí hỏng hóc tới người quản lý.

### 1.3.2. Sơ đồ liên kết và điều hướng màn hình (Screen Flow Diagram)

```mermaid
flowchart LR
    Login["Màn hình Đăng nhập<br>(Login Activity)"]

    subgraph Nav_Admin["Luồng màn hình Admin"]
        AdminHome["Dashboard Admin"]
        CreatePartner["Cấp tài khoản Quản lý"]
        PartnerDetail["Chi tiết đối tác"]

        AdminHome --> CreatePartner
        AdminHome --> PartnerDetail
    end

    subgraph Nav_QuanLy["Luồng màn hình Quản lý (Chủ trọ)"]
        ManagerHome["Dashboard Quản lý"]
        RoomList["Quản lý phòng"]
        RoomDetail["Chi tiết phòng"]
        AddRoom["Thêm / Sửa phòng"]
        TenantList["Quản lý khách thuê"]
        ContractList["Quản lý hợp đồng"]
        MeterInput["Ghi chỉ số điện nước"]
        InvoiceList["Quản lý hóa đơn"]
        InvoiceDetail["Chi tiết hóa đơn"]
        FeedbackList["Xử lý phản ánh"]
        ReportView["Báo cáo thống kê"]

        ManagerHome --> RoomList
        ManagerHome --> TenantList
        ManagerHome --> ContractList
        ManagerHome --> MeterInput
        ManagerHome --> InvoiceList
        ManagerHome --> FeedbackList
        ManagerHome --> ReportView

        RoomList --> RoomDetail
        RoomList --> AddRoom
        MeterInput --> InvoiceList
        InvoiceList --> InvoiceDetail
    end

    subgraph Nav_NguoiThue["Luồng màn hình Người thuê"]
        TenantHome["Trang chủ Người thuê"]
        TenantInvoice["Xem hóa đơn phòng"]
        TenantContract["Xem hợp đồng"]
        SubmitFeedback["Gửi báo cáo sửa chữa"]

        TenantHome --> TenantInvoice
        TenantHome --> TenantContract
        TenantHome --> SubmitFeedback
    end

    %% Điều hướng sau đăng nhập dựa vào vai trò
    Login -->|Vai trò: Admin| AdminHome
    Login -->|Vai trò: Quản lý| ManagerHome
    Login -->|Vai trò: Người thuê| TenantHome
```

---

## 1.4. Cơ sở dữ liệu của ứng dụng (SQLite Database)

Hệ thống sử dụng hệ quản trị cơ sở dữ liệu quan hệ nhúng **SQLite** có sẵn trong nhân Android. Cơ sở dữ liệu được quản lý tập trung thông qua lớp dẫn xuất từ `SQLiteOpenHelper`. Cấu trúc các bảng được thiết kế tuân thủ dạng chuẩn (Normal Form), đảm bảo không dư thừa dữ liệu và giữ vững tính toàn vẹn khóa chính - khóa ngoại.

> **Quy ước đặt tên CSDL:** Toàn bộ tên bảng và tên các cột thuộc tính được đặt bằng **tiếng Việt viết thường không dấu**, sử dụng dấu gạch dưới (`_`) để phân cách giữa các từ, mang tính trực quan và gắn liền với nghiệp vụ thuần Việt.

### 1.4.1. Sơ đồ thực thể - mối quan hệ (ERD Diagram)

```mermaid
erDiagram
    taikhoan ||--o{ phongtro : "so_huu_boi"
    taikhoan ||--o{ khachthue : "lien_ket_tai_khoan"
    phongtro ||--o{ hopdong : "duoc_thue_trong"
    khachthue ||--o{ hopdong : "dai_dien_ky"
    hopdong ||--o{ hoadon : "phat_sinh"
    hoadon ||--o{ chitiethoadon : "gom_cac_khoan"
    dichvu ||--o{ chitiethoadon : "ap_dung_gia"
    phongtro ||--o{ phanhoi : "phat_sinh_su_co_tai"
    khachthue ||--o{ phanhoi : "gui_yeu_cau"

    taikhoan {
        int id PK
        string ten_dang_nhap
        string mat_khau
        string ho_ten
        string so_dien_thoai
        string vai_tro
        string trang_thai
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
        string so_cccd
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

### 1.4.2. Thiết kế chi tiết các bảng CSDL (Tên bảng tiếng Việt không dấu)

#### Bảng 1: `taikhoan` (Bảng tài khoản người dùng hệ thống)
Lưu trữ danh sách tài khoản phân quyền cho cả 3 tác nhân: Admin, Quản lý và Người thuê.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Khóa chính tự động tăng |
| `ten_dang_nhap` | `TEXT` | NOT NULL UNIQUE | Tên đăng nhập / Số điện thoại |
| `mat_khau` | `TEXT` | NOT NULL | Mật khẩu tài khoản (lưu dạng băm) |
| `ho_ten` | `TEXT` | NOT NULL | Họ và tên đầy đủ của chủ tài khoản |
| `so_dien_thoai` | `TEXT` | NOT NULL | Số điện thoại liên hệ chính |
| `vai_tro` | `TEXT` | NOT NULL | Vai trò: `'ADMIN'`, `'QUANLY'`, `'NGUOITHUE'` |
| `trang_thai` | `TEXT` | NOT NULL DEFAULT 'HOAT_DONG' | Trạng thái: `'HOAT_DONG'`, `'KHOA'`, `'HET_HAN'` |

#### Bảng 2: `phongtro` (Bảng danh mục phòng trọ)
Lưu thông tin phòng trọ thuộc quyền quản lý của từng đơn vị thuê app bên thứ ba.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Khóa chính tự động tăng |
| `id_quan_ly` | `INTEGER` | NOT NULL, FK(`taikhoan.id`) | Khóa ngoại trỏ về tài khoản Quản lý sở hữu phòng |
| `so_phong` | `TEXT` | NOT NULL | Ký hiệu số phòng (VD: "P.101", "P.202") |
| `gia_thue_goc` | `REAL` | NOT NULL | Giá thuê phòng định kỳ hàng tháng (VNĐ) |
| `dien_tich` | `REAL` | NULL | Diện tích sử dụng của phòng (m²) |
| `suc_chua_toi_da`| `INTEGER` | DEFAULT 2 | Số lượng khách ở tối đa quy định |
| `trang_thai` | `TEXT` | NOT NULL DEFAULT 'TRONG' | Tình trạng phòng: `'TRONG'`, `'DANG_THUE'`, `'SUA_CHUA'` |
| `ghi_chu` | `TEXT` | NULL | Ghi chú thêm về tiện nghi, hiện trạng phòng |

#### Bảng 3: `khachthue` (Bảng hồ sơ khách thuê trọ)
Lưu thông tin nhân thân, pháp lý của từng khách thuê.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Khóa chính tự động tăng |
| `id_tai_khoan` | `INTEGER` | NULL, FK(`taikhoan.id`) | Khóa ngoại liên kết tài khoản đăng nhập của khách thuê |
| `ho_va_ten` | `TEXT` | NOT NULL | Họ và tên khách thuê |
| `so_dien_thoai` | `TEXT` | NOT NULL | Số điện thoại cá nhân |
| `so_cccd` | `TEXT` | NOT NULL UNIQUE | Số Căn cước công dân / CMND |
| `que_quan` | `TEXT` | NULL | Quê quán / Địa chỉ thường trú |
| `ngay_sinh` | `TEXT` | NULL | Ngày tháng năm sinh định dạng `YYYY-MM-DD` |

#### Bảng 4: `hopdong` (Bảng hợp đồng thuê phòng)
Xác lập mối quan hệ thuê phòng giữa Quản lý và Khách thuê đại diện.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Khóa chính tự động tăng |
| `id_phong` | `INTEGER` | NOT NULL, FK(`phongtro.id`) | Mã phòng trọ được thuê |
| `id_khach_thue`| `INTEGER` | NOT NULL, FK(`khachthue.id`)| Mã khách thuê đại diện ký hợp đồng |
| `ngay_bat_dau` | `TEXT` | NOT NULL | Ngày bắt đầu có hiệu lực (`YYYY-MM-DD`) |
| `ngay_ket_thuc`| `TEXT` | NOT NULL | Ngày hết hạn hợp đồng (`YYYY-MM-DD`) |
| `tien_dat_coc` | `REAL` | DEFAULT 0 | Tiền đặt cọc giữ phòng (VNĐ) |
| `ky_han_dong_tien`| `INTEGER` | DEFAULT 1 | Chu kỳ đóng tiền phòng (1 tháng / 3 tháng / 6 tháng) |
| `trang_thai` | `TEXT` | NOT NULL DEFAULT 'HIEU_LUC' | Trạng thái: `'HIEU_LUC'`, `'HET_HAN'`, `'THANH_LY'` |

#### Bảng 5: `dichvu` (Bảng biểu giá dịch vụ tiện ích)
Cấu hình đơn giá các dịch vụ tính kèm của từng khu nhà trọ.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Khóa chính tự động tăng |
| `id_quan_ly` | `INTEGER` | NOT NULL, FK(`taikhoan.id`) | Mã người quản lý sở hữu cấu hình dịch vụ này |
| `ten_dich_vu` | `TEXT` | NOT NULL | Tên dịch vụ: "Điện sinh hoạt", "Nước", "Internet", "Rác" |
| `don_gia` | `REAL` | NOT NULL | Đơn giá cho 1 đơn vị tính (VNĐ) |
| `don_vi_tinh` | `TEXT` | NOT NULL | Đơn vị: `'kWh'`, `'Khối'`, `'Phòng'`, `'Người'` |
| `la_dich_vu_dong_ho`| `INTEGER` | NOT NULL DEFAULT 0 | 1: Tính theo công tơ (điện, nước); 0: Phí cố định hàng tháng |

#### Bảng 6: `hoadon` (Bảng hóa đơn tiền phòng & dịch vụ hàng tháng)
Tổng hợp toàn bộ các khoản phải thu trong một kỳ thanh toán của từng hợp đồng thuê.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Khóa chính tự động tăng |
| `id_hop_dong` | `INTEGER` | NOT NULL, FK(`hopdong.id`) | Mã hợp đồng thuê tương ứng |
| `thang_nam` | `TEXT` | NOT NULL | Chu kỳ tính hóa đơn (VD: `2026-10`) |
| `tong_tien` | `REAL` | NOT NULL DEFAULT 0 | Tổng số tiền cần thanh toán (VNĐ) |
| `trang_thai_thanh_toan`| `TEXT` | NOT NULL DEFAULT 'CHUA_THU' | Trạng thái: `'CHUA_THU'`, `'DA_THU'` |
| `ngay_thanh_toan` | `TEXT` | NULL | Ngày thực tế người thuê hoàn tất đóng tiền |
| `chi_so_dien_cu` | `REAL` | DEFAULT 0 | Chỉ số điện đầu kỳ (kWh) |
| `chi_so_dien_moi`| `REAL` | DEFAULT 0 | Chỉ số điện chốt cuối kỳ (kWh) |
| `chi_so_nuoc_cu` | `REAL` | DEFAULT 0 | Chỉ số nước đầu kỳ (m³) |
| `chi_so_nuoc_moi`| `REAL` | DEFAULT 0 | Chỉ số nước chốt cuối kỳ (m³) |

#### Bảng 7: `chitiethoadon` (Bảng chi tiết các khoản thu trên hóa đơn)
Bóc tách chi tiết từng dòng dịch vụ tính tiền trong hóa đơn nhằm đảm bảo tính minh bạch.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Khóa chính tự động tăng |
| `id_hoa_don` | `INTEGER` | NOT NULL, FK(`hoadon.id`) | Mã hóa đơn cha |
| `id_dich_vu` | `INTEGER` | NOT NULL, FK(`dichvu.id`) | Mã dịch vụ được tính |
| `so_luong` | `REAL` | NOT NULL DEFAULT 1 | Số lượng tiêu thụ thực tế |
| `thanh_tien` | `REAL` | NOT NULL | Thành tiền (`so_luong * don_gia`, tính bằng VNĐ) |

#### Bảng 8: `phanhoi` (Bảng yêu cầu sửa chữa và phản ánh của người thuê)
Kênh tương tác trực tiếp lưu trữ các phiếu báo sự cố từ người thuê gửi tới người quản lý.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Khóa chính tự động tăng |
| `id_phong` | `INTEGER` | NOT NULL, FK(`phongtro.id`) | Phòng phát sinh sự cố |
| `id_khach_thue`| `INTEGER` | NOT NULL, FK(`khachthue.id`)| Người gửi yêu cầu phản hồi |
| `tieu_de` | `TEXT` | NOT NULL | Tiêu đề sự cố (VD: "Hỏng bóng đèn vệ sinh") |
| `noi_dung` | `TEXT` | NOT NULL | Mô tả chi tiết hiện trạng hư hỏng |
| `ngay_gui` | `TEXT` | NOT NULL | Thời điểm gửi phiếu phản ánh |
| `trang_thai_xu_ly`| `TEXT` | NOT NULL DEFAULT 'CHO_XU_LY' | Trạng thái: `'CHO_XU_LY'`, `'DANG_SUA'`, `'HOAN_TAT'` |

---

## 1.5. Công nghệ và môi trường phát triển

Nhằm đảm bảo ứng dụng vận hành mượt mà, ổn định và dễ dàng mở rộng, nhóm nghiên cứu lựa chọn các nền tảng công nghệ tiêu chuẩn trong hệ sinh thái Android:

- **Hệ điều hành mục tiêu:** Android OS. Cấu hình mức tương thích tối thiểu từ `minSdk = 26` (Android 8.0 Oreo) nhằm đảm bảo hoạt động tốt trên đa số các dòng máy điện thoại thông minh hiện nay, và chỉ định `targetSdk = 37` để cập nhật đầy đủ các chính sách bảo mật, quản lý quyền mới nhất của Google.
- **Môi trường phát triển tích hợp (IDE):** Android Studio (phiên bản mới nhất), cung cấp bộ công cụ toàn diện cho việc thiết kế layout trực quan, kiểm thử và dò lỗi (debugging).
- **Ngôn ngữ lập trình:** Java (Java SE 11/17) kết hợp Android Software Development Kit (Android SDK). Java cung cấp nền tảng hướng đối tượng vững chắc, cú pháp rõ ràng, phù hợp cho việc phân tách mô hình mã nguồn thành các tầng kiến trúc riêng biệt (Model - View - Controller / DAO Pattern).
- **Cơ sở dữ liệu nhúng:** SQLite Database (`android.database.sqlite.SQLiteDatabase` và `SQLiteOpenHelper`). SQLite là cơ sở dữ liệu nhẹ, không cần thiết lập máy chủ (serverless), hỗ trợ đầy đủ các tính năng giao dịch ACID, cho phép lưu trữ và xử lý truy vấn dữ liệu cục bộ tức thì với độ tin cậy cao.
- **Thư viện giao diện & Thành phần UI:** 
  - Thư viện Google Material Components (`com.google.android.material:material`), áp dụng ngôn ngữ thiết kế Material Design 3 hiện đại, nhất quán.
  - Bộ bố cục `ConstraintLayout` giúp tối ưu hóa hiệu năng kết xuất giao diện phẳng và thích ứng linh hoạt với đa dạng kích thước màn hình.
  - Hỗ trợ giao diện tràn viền hiện đại (`EdgeToEdge` API) mang lại trải nghiệm hiển thị thị giác cao cấp cho người dùng.
- **Hệ thống tự động hóa build & Quản trị phiên bản mã nguồn:** Gradle với Kotlin DSL (`build.gradle.kts`), hệ thống quản lý mã nguồn phân tán Git kết hợp lưu trữ trên nền tảng GitHub.

---

## 1.6. Vai trò và phân công nhiệm vụ các thành viên

*Đơn vị thực hiện: Nhóm nghiên cứu đề tài Roomzy*

| STT | MSSV | Họ và tên | Vai trò trong nhóm | Nội dung công việc thực hiện chính |
|:---:|:---:|:---|:---|:---|
| **1** | **2324802010254** | **Huỳnh Đăng Khoa** | **Nhóm trưởng (Leader)**<br>Database Developer<br>Android Developer | - Đề xuất ý tưởng, phân tích yêu cầu nghiệp vụ và cấu trúc bài toán đa tác nhân (Admin, Quản lý, Người thuê).<br>- Thiết kế chi tiết lược đồ quan hệ thực thể (ERD) và hiện thực cơ sở dữ liệu nhúng SQLite (`SQLiteOpenHelper`, các lớp Data Access Object - DAO).<br>- Lập trình xây dựng luồng kiến trúc ứng dụng và các phân hệ nòng cốt: Quản lý danh mục phòng, Ghi nhận chỉ số điện nước, Tự động hóa tính toán hóa đơn hàng tháng.<br>- Quản lý kho mã nguồn dự án trên GitHub, phân phối task và rà soát chất lượng code (Code Review). |
| **2** | **2324802010265** | **Đỗ Tuấn Kiệt** | **Thành viên (Member)**<br>Reporter<br>Presenter<br>Android Developer | - Khảo sát quy trình nghiệp vụ thực tế tại các dãy trọ, xây dựng hệ thống ca sử dụng (Use Case) và sơ đồ luồng màn hình.<br>- Thiết kế hệ thống giao diện người dùng (Layout XML) theo chuẩn Material Design cho các tác nhân.<br>- Hiện thực lập trình các phân hệ: Đăng nhập/Phân quyền, Quản lý hồ sơ khách thuê, Quản lý hợp đồng, Xử lý phản hồi sửa chữa và Báo cáo thống kê thu chi.<br>- Chịu trách nhiệm chính trong việc biên soạn tài liệu Báo cáo đồ án (Tiểu luận) theo chuẩn định dạng học thuật của nhà trường và chuẩn bị slide báo cáo, kịch bản thuyết trình bảo vệ đồ án. |
