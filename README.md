# CHƯƠNG 1. MÔ TẢ BÀI TOÁN VÀ SƠ ĐỒ CHỨC NĂNG

## 1.1. Mô tả bài toán

### 1.1.1. Đặt vấn đề và tính cấp thiết
Trong bối cảnh đô thị hóa nhanh chóng và sự tập trung của các khu công nghiệp, trường đại học tại các đô thị vệ tinh như Bình Dương và TP. Hồ Chí Minh, nhu cầu lưu trú của sinh viên, người lao động và chuyên gia tăng cao. Điều này thúc đẩy sự phát triển mạnh mẽ của thị trường nhà trọ, chung cư mini và căn hộ dịch vụ cho thuê. 

Tuy nhiên, theo khảo sát thực tế tại các khu trọ dân sinh, công tác vận hành của các chủ cơ sở hiện nay vẫn tồn tại nhiều bất cập lớn:
- **Phương thức lưu trữ thủ công và phân mảnh:** Đa số các cơ sở vẫn ghi chép hồ sơ khách thuê trên sổ sách giấy hoặc bảng tính Excel ngoại tuyến. Theo quy định tại Luật Cư trú số 68/2020/QH14, chủ cơ sở cho thuê có trách nhiệm khai báo và quản lý thông tin lưu trú của người thuê; việc lưu trữ thủ công dễ dẫn đến rủi ro thất lạc thông tin CCCD, gây khó khăn cho việc quản lý nhân khẩu và đối soát khi có sự kiểm tra của cơ quan chức năng.
- **Sai lệch và tranh chấp chi phí định kỳ:** Cuối mỗi tháng, người quản lý phải trực tiếp đi từng phòng ghi chỉ số công tơ điện và đồng hồ nước, sau đó cộng dồn tiền phòng và các khoản dịch vụ (rác, internet, vệ sinh). Việc tính toán cơ học dễ xảy ra nhầm lẫn số liệu, không thể hiện rõ lịch sử tiêu thụ điện nước lũy tiến, gây mất lòng tin và phát sinh tranh chấp tài chính.
- **Bất đối xứng thông tin và thiếu kênh tương tác hai chiều:** Khách thuê ở vào thế bị động khi nhận thông báo chi phí và không có công cụ số hóa để theo dõi lịch sử chỉ số sử dụng hàng tháng. Đồng thời, khi xảy ra sự cố cơ sở vật chất (hỏng đèn, rò rỉ nước, thiết bị vệ sinh hư hại), khách thuê không có kênh chính thức để gửi yêu cầu sửa chữa và theo dõi tiến độ khắc phục từ người quản lý.
- **Nhu cầu về mô hình phần mềm dạng dịch vụ (SaaS):** Các chủ trọ vừa và nhỏ không có khả năng đầu tư hệ thống máy chủ chuyên biệt phức tạp, họ cần một ứng dụng di động hoàn chỉnh có thể thuê lại quyền sử dụng để vận hành cơ sở lưu trú của mình một cách chuyên nghiệp, độc lập và chi phí tối ưu.

Xuất phát từ thực tiễn trên, đề tài tập trung xây dựng ứng dụng di động Android mang tên **Roomzy**, ứng dụng mô hình nền tảng dịch vụ kết nối ba đối tượng: **Admin (Nhà cung cấp dịch vụ app)**, **Quản lý (Bên thứ ba thuê app để quản lý dãy trọ)** và **Người thuê (Khách thuê phòng trọ từ Quản lý)**.

### 1.1.2. Mục tiêu của ứng dụng
- **Đối với Admin:** Cung cấp công cụ quản trị tài khoản đối tác, cấp phát và quản lý thời hạn các gói dịch vụ cho các chủ trọ thuê nền tảng, giám sát trạng thái kích hoạt trên toàn hệ thống.
- **Đối với Quản lý:** Số hóa toàn diện nghiệp vụ nhà trọ trên thiết bị Android: quản lý thông tin phòng trọ, lưu trữ hồ sơ pháp lý khách thuê, quản lý hợp đồng thuê, thiết lập biểu giá dịch vụ, ghi nhận chỉ số công tơ có kiểm định logic, tự động khởi tạo hóa đơn hàng tháng, tiếp nhận và điều phối sửa chữa sự cố hạ tầng.
- **Đối với Người thuê:** Cung cấp giao diện tra cứu minh bạch: xem điều khoản hợp đồng thuê, theo dõi lịch sử số điện nước đã tiêu thụ, tra cứu chi tiết bảng kê hóa đơn và gửi phiếu phản ánh sự cố kèm hình ảnh hiện trường trực tiếp tới người quản lý.

---

## 1.2. Sơ đồ chức năng (UseCase Diagram)

### 1.2.1. Xác định tác nhân hệ thống (Actors)
Hệ thống gồm 3 tác nhân chính tham gia tương tác:
1. **Admin (Nhà cung cấp dịch vụ app):** Đơn vị giữ bản quyền ứng dụng Roomzy, chịu trách nhiệm quản trị tài khoản, cấp quyền và gia hạn thời gian sử dụng dịch vụ cho các bên thứ ba thuê app.
2. **Quản lý (Bên thứ ba thuê app để quản lý dãy trọ):** Các chủ nhà trọ hoặc người được ủy quyền vận hành trực tiếp, sử dụng tài khoản được cấp để quản lý phòng, hợp đồng, chỉ số dịch vụ, lập hóa đơn và quản lý tài chính khu trọ.
3. **Người thuê (Khách thuê phòng từ Quản lý):** Khách hàng cư trú tại phòng trọ, sử dụng ứng dụng để tra cứu hợp đồng, theo dõi mức độ tiêu thụ điện nước, kiểm tra hóa đơn và gửi phiếu yêu cầu hỗ trợ sửa chữa cơ sở vật chất.

### 1.2.2. Biểu đồ Use Case tổng quát

Biểu đồ được xây dựng theo chuẩn UML 2.5, trình bày theo chiều ngang từ trái sang phải, thể hiện các phân hệ chức năng cùng các mối quan hệ ngữ nghĩa `<<include>>` (ràng buộc bắt buộc) và `<<extend>>` (mở rộng có điều kiện):

```mermaid
flowchart LR
    %% Tác nhân phía bên trái
    subgraph Left_Actors["Tác nhân vận hành"]
        Admin["Admin<br>(Nhà cung cấp app)"]
        QuanLy["Quản lý<br>(Bên thứ 3 thuê app)"]
    end

    %% Ranh giới hệ thống Roomzy
    subgraph System["HỆ THỐNG QUẢN LÝ NHÀ TRỌ ROOMZY"]
        %% Chức năng dùng chung
        UC_Auth(["Đăng nhập & Phân quyền"]):::authStyle

        %% Phân hệ Admin
        subgraph Group_Admin["Phân hệ Quản trị nền tảng"]
            UC_Adm_Partner(["Quản lý tài khoản bên thuê"]):::admStyle
            UC_Adm_GoiCuoc(["Cấp & Gia hạn gói dịch vụ"]):::admStyle
        end

        %% Phân hệ Quản lý
        subgraph Group_QuanLy["Phân hệ Quản lý nhà trọ"]
            UC_QL_Phong(["Quản lý danh mục phòng"]):::mngStyle
            UC_QL_Khach(["Quản lý hồ sơ khách thuê"]):::mngStyle
            UC_QL_HopDong(["Lập hợp đồng thuê phòng"]):::mngStyle
            UC_KiemTra_Phong(["Kiểm tra phòng trống"]):::helpStyle
            UC_XacThuc_CCCD(["Xác thực CCCD khách thuê"]):::helpStyle
            UC_ThanhLy_HD(["Thanh lý hợp đồng"]):::mngStyle
            UC_QuyetToan_Coc(["Quyết toán cọc & công nợ"]):::helpStyle
            
            UC_Ghi_ChiSo(["Ghi nhận chỉ số điện / nước"]):::mngStyle
            UC_KiemTra_ChiSo(["Kiểm tra hợp lệ chỉ số mới >= cũ"]):::helpStyle
            
            UC_Lap_HoaDon(["Khởi tạo hóa đơn tháng"]):::mngStyle
            UC_Tinh_Tien(["Tính toán điện, nước & dịch vụ"]):::helpStyle
            UC_ApDung_GiamTru(["Áp dụng giảm trừ / Phụ thu"]):::helpStyle
            UC_Gui_ThongBao(["Gửi thông báo hóa đơn tới khách"]):::helpStyle
            
            UC_XacNhan_TT(["Xác nhận thanh toán"]):::mngStyle
            UC_XuLy_PhanHoi(["Xử lý phản ánh sửa chữa"]):::mngStyle
            UC_ThongKe(["Báo cáo thống kê thu chi"]):::mngStyle
        end

        %% Phân hệ Người thuê
        subgraph Group_NguoiThue["Phân hệ Người thuê phòng"]
            UC_NT_XemHD(["Tra cứu hợp đồng phòng"]):::tntStyle
            UC_NT_XemHDon(["Xem chi tiết hóa đơn"]):::tntStyle
            UC_NT_KhieuNai(["Gửi khiếu nại sai lệch số liệu"]):::helpStyle
            UC_NT_TheoDoi(["Theo dõi tiêu thụ điện / nước"]):::tntStyle
            UC_NT_GuiPhanHoi(["Gửi yêu cầu báo hỏng/sửa chữa"]):::tntStyle
            UC_DinhKem_Anh(["Đính kèm ảnh hiện trường"]):::helpStyle
        end
    end

    %% Tác nhân phía bên phải
    subgraph Right_Actors["Tác nhân thụ hưởng"]
        NguoiThue["Người thuê<br>(Khách thuê trọ)"]
    end

    %% Kết hợp Association
    Admin --- UC_Adm_Partner
    Admin --- UC_Adm_GoiCuoc

    QuanLy --- UC_QL_Phong
    QuanLy --- UC_QL_Khach
    QuanLy --- UC_QL_HopDong
    QuanLy --- UC_ThanhLy_HD
    QuanLy --- UC_Ghi_ChiSo
    QuanLy --- UC_Lap_HoaDon
    QuanLy --- UC_XacNhan_TT
    QuanLy --- UC_XuLy_PhanHoi
    QuanLy --- UC_ThongKe

    NguoiThue --- UC_NT_XemHD
    NguoiThue --- UC_NT_XemHDon
    NguoiThue --- UC_NT_TheoDoi
    NguoiThue --- UC_NT_GuiPhanHoi

    %% Quan hệ <<include>>
    UC_Adm_Partner -.->|"<<include>>"| UC_Auth
    UC_QL_Phong -.->|"<<include>>"| UC_Auth
    UC_QL_HopDong -.->|"<<include>>"| UC_Auth
    UC_NT_XemHDon -.->|"<<include>>"| UC_Auth

    UC_QL_HopDong -.->|"<<include>>"| UC_KiemTra_Phong
    UC_QL_HopDong -.->|"<<include>>"| UC_XacThuc_CCCD
    UC_ThanhLy_HD -.->|"<<include>>"| UC_QuyetToan_Coc
    UC_Ghi_ChiSo -.->|"<<include>>"| UC_KiemTra_ChiSo
    UC_Lap_HoaDon -.->|"<<include>>"| UC_Tinh_Tien

    %% Quan hệ <<extend>>
    UC_ApDung_GiamTru -.->|"<<extend>>"| UC_Lap_HoaDon
    UC_Gui_ThongBao -.->|"<<extend>>"| UC_Lap_HoaDon
    UC_NT_KhieuNai -.->|"<<extend>>"| UC_NT_XemHDon
    UC_DinhKem_Anh -.->|"<<extend>>"| UC_NT_GuiPhanHoi

    classDef authStyle fill:#fff9c4,stroke:#fbc02d,stroke-width:2px,color:#000
    classDef admStyle fill:#e1f5fe,stroke:#0288d1,stroke-width:1.5px,color:#01579b
    classDef mngStyle fill:#e8f5e9,stroke:#388e3c,stroke-width:1.5px,color:#1b5e20
    classDef tntStyle fill:#fff3e0,stroke:#f57c00,stroke-width:1.5px,color:#e65100
    classDef helpStyle fill:#f3e5f5,stroke:#8e24aa,stroke-width:1px,stroke-dasharray: 4 2,color:#4a148c
```

### 1.2.3. Bảng phân tích và luận chứng các mối quan hệ Use Case

| STT | Use Case nguồn | Quan hệ | Use Case đích | Luận cứ khoa học và điều kiện nghiệp vụ |
|:---:|:---|:---:|:---|:---|
| **1** | Các chức năng quản lý / tra cứu | `<<include>>` | `Đăng nhập & Phân quyền` | Kiểm soát truy cập (Access Control) bắt buộc; đảm bảo chỉ người dùng hợp lệ mới được truy xuất dữ liệu trong phân vùng của mình. |
| **2** | `Lập hợp đồng thuê phòng` | `<<include>>` | `Kiểm tra phòng trống` | Ràng buộc toàn vẹn dữ liệu: một phòng chỉ được lập hợp đồng khi trường `trang_thai` là `'TRONG'`, ngăn ngừa trùng lặp người thuê. |
| **3** | `Lập hợp đồng thuê phòng` | `<<include>>` | `Xác thực CCCD khách thuê` | Tuân thủ Luật Cư trú số 68/2020/QH14: thông tin người đại diện ký hợp đồng bắt buộc phải có số định danh CCCD 12 chữ số hợp lệ. |
| **4** | `Thanh lý hợp đồng` | `<<include>>` | `Quyết toán cọc & công nợ` | Bắt buộc đối soát cấn trừ giữa tiền cọc ban đầu với tiền phòng, điện nước tồn đọng và phí bồi thường hư hỏng (nếu có) trước khi đóng hợp đồng. |
| **5** | `Ghi nhận chỉ số điện / nước` | `<<include>>` | `Kiểm tra hợp lệ chỉ số mới >= cũ` | Ràng buộc kiểm định số học: công tơ điện và đồng hồ nước tăng tịnh tiến theo thời gian; hệ thống chặn lưu nếu chỉ số chốt mới nhỏ hơn chỉ số cũ. |
| **6** | `Khởi tạo hóa đơn tháng` | `<<include>>` | `Tính toán điện, nước & dịch vụ` | Thuật toán bắt buộc tính tổng tiền: `Tổng = Tiền phòng + (Chỉ số mới - Chỉ số cũ) * Đơn giá + Tổng phí dịch vụ`. |
| **7** | `Khởi tạo hóa đơn tháng` | `<<extend>>` | `Áp dụng giảm trừ / Phụ thu` | Điểm mở rộng: thực hiện khi quản lý chủ động chiết khấu giá phòng (khuyến mãi, hỗ trợ mùa dịch) hoặc cộng tiền phạt vi phạm nội quy. |
| **8** | `Khởi tạo hóa đơn tháng` | `<<extend>>` | `Gửi thông báo hóa đơn tới khách` | Điểm mở rộng: kích hoạt sau khi hóa đơn được lập thành công và người quản lý bấm gửi thông báo cho khách trọ qua hệ thống. |
| **9** | `Xem chi tiết hóa đơn` | `<<extend>>` | `Gửi khiếu nại sai lệch số liệu` | Điểm mở rộng: kích hoạt khi khách thuê đối chiếu hóa đơn và phát hiện sự sai lệch giữa số điện/nước trên ứng dụng so với thực tế công tơ. |
| **10**| `Gửi yêu cầu báo hỏng/sửa chữa`| `<<extend>>` | `Đính kèm ảnh hiện trường` | Điểm mở rộng: khách thuê có thể tùy chọn chụp và đính kèm ảnh thiết bị hư hỏng để quản lý nắm rõ hiện trường trước khi điều phối thợ sửa. |

---

## 1.3. Các màn hình ứng dụng và sơ đồ liên kết các màn hình

### 1.3.1. Danh sách các màn hình ứng dụng dự kiến
Ứng dụng được thiết kế trên môi trường Android Studio sử dụng ngôn ngữ Java và Material Components, phân định thành các nhóm màn hình chuyên biệt:

1. **Màn hình Đăng nhập & Xác thực (`LoginActivity`):** Giao diện đăng nhập tập trung, cho phép lựa chọn vai trò (Admin, Quản lý, Người thuê), kiểm tra tính hợp lệ của tài khoản và điều hướng vào không gian tương ứng.
2. **Nhóm màn hình dành cho Admin:**
   - `AdminDashboardActivity`: Thống kê tổng số bên thuê ứng dụng, hạn sử dụng các gói dịch vụ và tổng quan trạng thái tài khoản.
   - `PartnerManagementActivity`: Danh sách các bên quản lý thuê app, hỗ trợ kích hoạt, khóa hoặc gia hạn thời gian sử dụng.
   - `CreatePartnerActivity`: Biểu mẫu cấp phát tài khoản mới cho chủ trọ đăng ký thuê giải pháp.
3. **Nhóm màn hình dành cho Quản lý (Chủ trọ bên thứ ba):**
   - `ManagerDashboardActivity`: Bảng điều khiển trung tâm hiển thị số phòng trống, phòng đang thuê, số tiền cần thu trong tháng, số phiếu sửa chữa chờ xử lý.
   - `RoomListActivity`: Danh sách phòng dạng thẻ trực quan (CardView), phân loại theo màu trạng thái (Trống, Đang thuê, Đang sửa chữa).
   - `RoomDetailActivity`: Xem thông tin chi tiết phòng, giá thuê gốc, danh sách người đang ở và hợp đồng hiện hành.
   - `AddEditRoomActivity`: Biểu mẫu thêm mới hoặc chỉnh sửa thông số phòng (số phòng, diện tích, giá thuê, trang thiết bị).
   - `TenantListActivity`: Quản lý danh sách khách thuê, tra cứu nhanh theo họ tên, số CCCD hoặc số điện thoại.
   - `ContractListActivity`: Danh sách hợp đồng thuê trọ, lọc các hợp đồng sắp hết hạn trong vòng 30 ngày.
   - `CreateContractActivity`: Biểu mẫu lập hợp đồng mới (chọn phòng trống, chọn khách thuê, nhập ngày bắt đầu, ngày kết thúc, tiền đặt cọc).
   - `MeterInputActivity`: Giao diện nhập nhanh chỉ số điện nước cuối kỳ của từng phòng, tự động hiển thị mức tiêu thụ.
   - `InvoiceListActivity`: Quản lý danh sách hóa đơn theo từng tháng, lọc theo trạng thái `CHUA_THU` và `DA_THU`.
   - `InvoiceDetailActivity`: Bảng kê chi tiết từng khoản thu, nút xác nhận thanh toán và tính năng chia sẻ bảng kê hóa đơn.
   - `FeedbackManagementActivity`: Tiếp nhận danh sách phiếu báo hỏng hóc từ khách thuê và cập nhật tiến độ khắc phục.
   - `StatisticReportActivity`: Biểu đồ thống kê doanh thu theo tháng và báo cáo tỷ lệ lấp đầy phòng trọ.
4. **Nhóm màn hình dành cho Người thuê:**
   - `TenantHomeActivity`: Trang chủ người thuê, xem trạng thái phòng đang ở và hóa đơn tháng hiện tại cần thanh toán.
   - `TenantContractActivity`: Tra cứu nội dung chi tiết của hợp đồng thuê phòng đã ký kết.
   - `TenantInvoiceActivity`: Xem bảng phân tích chi tiết tiền phòng, số điện nước và các loại phí dịch vụ theo từng tháng.
   - `SubmitFeedbackActivity`: Biểu mẫu gửi phản ánh hư hỏng thiết bị phòng, đính kèm ảnh chụp hiện trường gửi tới quản lý.

### 1.3.2. Sơ đồ liên kết các màn hình (Screen Flow Diagram)

```mermaid
flowchart LR
    Start([Khởi động Ứng dụng]) --> Login["LoginActivity<br>(Đăng nhập hệ thống)"]

    %% Luồng Admin
    subgraph Flow_Admin["Không gian làm việc Admin"]
        AdmHome["AdminDashboardActivity<br>(Tổng quan đối tác)"]
        PartnerList["PartnerManagementActivity<br>(Quản lý bên thuê app)"]
        CreatePartner["CreatePartnerActivity<br>(Cấp tài khoản mới)"]

        AdmHome --> PartnerList
        PartnerList --> CreatePartner
    end

    %% Luồng Quản lý
    subgraph Flow_QuanLy["Không gian làm việc Quản lý"]
        MngHome["ManagerDashboardActivity<br>(Bảng điều khiển)"]
        RoomList["RoomListActivity<br>(Danh mục phòng)"]
        RoomDetail["RoomDetailActivity<br>(Chi tiết phòng)"]
        AddRoom["AddEditRoomActivity<br>(Thêm/Sửa phòng)"]
        TenantList["TenantListActivity<br>(Danh sách khách thuê)"]
        ContractList["ContractListActivity<br>(Quản lý hợp đồng)"]
        CreateContract["CreateContractActivity<br>(Lập hợp đồng mới)"]
        MeterInput["MeterInputActivity<br>(Ghi số điện nước)"]
        InvoiceList["InvoiceListActivity<br>(Quản lý hóa đơn)"]
        InvoiceDetail["InvoiceDetailActivity<br>(Chi tiết hóa đơn)"]
        FeedbackMng["FeedbackManagementActivity<br>(Xử lý phản ánh)"]
        ReportStat["StatisticReportActivity<br>(Báo cáo thống kê)"]

        MngHome --> RoomList
        MngHome --> TenantList
        MngHome --> ContractList
        MngHome --> MeterInput
        MngHome --> InvoiceList
        MngHome --> FeedbackMng
        MngHome --> ReportStat

        RoomList --> RoomDetail
        RoomList --> AddRoom
        ContractList --> CreateContract
        MeterInput --> InvoiceList
        InvoiceList --> InvoiceDetail
    end

    %% Luồng Người thuê
    subgraph Flow_NguoiThue["Không gian làm việc Người thuê"]
        TenHome["TenantHomeActivity<br>(Trang chủ người thuê)"]
        TenContract["TenantContractActivity<br>(Hợp đồng phòng)"]
        TenInvoice["TenantInvoiceActivity<br>(Chi tiết hóa đơn)"]
        SendFeedback["SubmitFeedbackActivity<br>(Gửi báo hỏng)"]

        TenHome --> TenContract
        TenHome --> TenInvoice
        TenHome --> SendFeedback
    end

    %% Rẽ nhánh sau khi đăng nhập theo vai trò
    Login -->|Vai trò: Admin| AdmHome
    Login -->|Vai trò: Quản lý| MngHome
    Login -->|Vai trò: Người thuê| TenHome
```

---

## 1.4. Cơ sở dữ liệu của ứng dụng

Ứng dụng sử dụng hệ quản trị cơ sở dữ liệu quan hệ nhúng **SQLite** có sẵn trong hệ điều hành Android, được thao tác thông qua lớp `SQLiteOpenHelper`. Cấu trúc các bảng được chuẩn hóa đạt **Dạng chuẩn 3 (3NF)** nhằm đảm bảo tính toàn vẹn dữ liệu, loại bỏ dư thừa và tối ưu hóa tốc độ truy vấn cục bộ.

Toàn bộ tên bảng và tên cột thuộc tính được định danh bằng **tiếng Việt viết thường không dấu**, sử dụng dấu gạch dưới (`_`) để phân cách từ. Trường `id_quan_ly` tại các thực thể giúp phân vùng logic độc lập dữ liệu giữa các bên thuê ứng dụng trên cùng thiết bị.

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

#### 1. Bảng `taikhoan` (Tài khoản người dùng & phân quyền)
Lưu thông tin đăng nhập và vai trò của 3 tác nhân trong hệ thống.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh tài khoản tự tăng |
| `ten_dang_nhap` | `TEXT` | NOT NULL UNIQUE | Tên đăng nhập hoặc số điện thoại |
| `mat_khau` | `TEXT` | NOT NULL | Mật khẩu tài khoản (lưu dạng mã hóa) |
| `ho_ten` | `TEXT` | NOT NULL | Họ và tên người sử dụng |
| `so_dien_thoai` | `TEXT` | NOT NULL | Số điện thoại liên lạc chính thức |
| `vai_tro` | `TEXT` | NOT NULL | Quyền hạn: `'ADMIN'`, `'QUANLY'`, `'NGUOITHUE'` |
| `trang_thai` | `TEXT` | NOT NULL DEFAULT 'HOAT_DONG' | Trạng thái: `'HOAT_DONG'`, `'KHOA'`, `'HET_HAN'` |

#### 2. Bảng `phongtro` (Danh mục phòng trọ)
Quản lý các phòng trọ thuộc quyền quản lý của từng đơn vị thuê app.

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
Lưu trữ thông tin căn cước công dân và nhân thân của khách thuê.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh khách thuê |
| `id_tai_khoan` | `INTEGER` | NULL, FK(`taikhoan.id`) | Khóa ngoại trỏ về tài khoản đăng nhập (nếu có) |
| `ho_va_ten` | `TEXT` | NOT NULL | Họ và tên khách thuê |
| `so_dien_thoai` | `TEXT` | NOT NULL | Số điện thoại liên lạc |
| `so_cccd` | `TEXT` | NOT NULL UNIQUE | Số Căn cước công dân (12 chữ số) |
| `que_quan` | `TEXT` | NULL | Quê quán hoặc địa chỉ thường trú |
| `ngay_sinh` | `TEXT` | NULL | Ngày sinh định dạng `YYYY-MM-DD` |

#### 4. Bảng `hopdong` (Hợp đồng thuê phòng)
Xác lập quan hệ thuê phòng giữa Quản lý và Khách thuê đại diện.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh hợp đồng |
| `id_phong` | `INTEGER` | NOT NULL, FK(`phongtro.id`) | Mã phòng trọ cho thuê |
| `id_khach_thue`| `INTEGER` | NOT NULL, FK(`khachthue.id`)| Mã khách thuê đại diện ký hợp đồng |
| `ngay_bat_dau` | `TEXT` | NOT NULL | Ngày bắt đầu hiệu lực (`YYYY-MM-DD`) |
| `ngay_ket_thuc`| `TEXT` | NOT NULL | Ngày kết thúc hợp đồng (`YYYY-MM-DD`) |
| `tien_dat_coc` | `REAL` | NOT NULL DEFAULT 0 | Tiền đặt cọc phòng (VNĐ) |
| `ky_han_dong_tien`| `INTEGER` | NOT NULL DEFAULT 1 | Kỳ hạn thu tiền phòng (1, 3, 6 tháng) |
| `trang_thai` | `TEXT` | NOT NULL DEFAULT 'HIEU_LUC' | Trạng thái: `'HIEU_LUC'`, `'HET_HAN'`, `'THANH_LY'` |

#### 5. Bảng `dichvu` (Biểu giá dịch vụ tiện ích)
Quản lý các loại dịch vụ tiện ích của từng dãy trọ.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh dịch vụ |
| `id_quan_ly` | `INTEGER` | NOT NULL, FK(`taikhoan.id`) | Mã người quản lý cấu hình dịch vụ |
| `ten_dich_vu` | `TEXT` | NOT NULL | Tên dịch vụ (Điện, Nước, Wifi, Rác) |
| `don_gia` | `REAL` | NOT NULL | Giá tiền cho 1 đơn vị tính (VNĐ) |
| `don_vi_tinh` | `TEXT` | NOT NULL | Đơn vị: `'kWh'`, `'Khối'`, `'Phòng'`, `'Người'` |
| `la_dich_vu_dong_ho`| `INTEGER`| NOT NULL DEFAULT 0 | 1: Dịch vụ công tơ (điện, nước); 0: Phí cố định |

#### 6. Bảng `hoadon` (Hóa đơn tiền phòng và dịch vụ định kỳ)
Lưu tổng tiền phải thu theo từng tháng của hợp đồng.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã định danh hóa đơn |
| `id_hop_dong` | `INTEGER` | NOT NULL, FK(`hopdong.id`) | Mã hợp đồng tương ứng |
| `thang_nam` | `TEXT` | NOT NULL | Tháng tính hóa đơn (VD: `2026-10`) |
| `tong_tien` | `REAL` | NOT NULL DEFAULT 0 | Tổng tiền cần thanh toán (VNĐ) |
| `trang_thai_thanh_toan`| `TEXT` | NOT NULL DEFAULT 'CHUA_THU' | Trạng thái: `'CHUA_THU'`, `'DA_THU'` |
| `ngay_thanh_toan` | `TEXT` | NULL | Thời điểm thanh toán thực tế |
| `chi_so_dien_cu` | `REAL` | NOT NULL DEFAULT 0 | Chỉ số điện đầu kỳ (kWh) |
| `chi_so_dien_moi`| `REAL` | NOT NULL DEFAULT 0 | Chỉ số điện chốt cuối kỳ (kWh) |
| `chi_so_nuoc_cu` | `REAL` | NOT NULL DEFAULT 0 | Chỉ số nước đầu kỳ (m³) |
| `chi_so_nuoc_moi`| `REAL` | NOT NULL DEFAULT 0 | Chỉ số nước chốt cuối kỳ (m³) |

#### 7. Bảng `chitiethoadon` (Chi tiết các mục thu trên hóa đơn)
Bóc tách chi tiết từng dòng dịch vụ tính tiền trong hóa đơn.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã chi tiết hóa đơn |
| `id_hoa_don` | `INTEGER` | NOT NULL, FK(`hoadon.id`) | Mã hóa đơn cha |
| `id_dich_vu` | `INTEGER` | NOT NULL, FK(`dichvu.id`) | Mã dịch vụ được tính |
| `so_luong` | `REAL` | NOT NULL DEFAULT 1 | Số lượng / Sản lượng tiêu thụ trong kỳ |
| `thanh_tien` | `REAL` | NOT NULL | Thành tiền chi tiết = `so_luong * don_gia` (VNĐ) |

#### 8. Bảng `phanhoi` (Phiếu phản ánh sự cố kỹ thuật hạ tầng)
Kênh trao đổi tiếp nhận yêu cầu sửa chữa cơ sở vật chất từ người thuê.

| Tên cột | Kiểu dữ liệu | Ràng buộc | Diễn giải |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Mã phiếu phản ánh |
| `id_phong` | `INTEGER` | NOT NULL, FK(`phongtro.id`) | Phòng xảy ra sự cố |
| `id_khach_thue`| `INTEGER` | NOT NULL, FK(`khachthue.id`)| Người gửi yêu cầu phản hồi |
| `tieu_de` | `TEXT` | NOT NULL | Tiêu đề sự cố hư hỏng |
| `noi_dung` | `TEXT` | NOT NULL | Mô tả chi tiết hiện trạng thiết bị |
| `ngay_gui` | `TEXT` | NOT NULL | Thời điểm gửi phiếu |
| `trang_thai_xu_ly`| `TEXT` | NOT NULL DEFAULT 'CHO_XU_LY' | Trạng thái: `'CHO_XU_LY'`, `'DANG_SUA'`, `'HOAN_TAT'` |

---

## 1.5. Vai trò các thành viên

*Tên nhóm: Nhóm Roomzy*

Căn cứ theo mẫu phân công nhiệm vụ đồ án của Trường Đại học Thủ Dầu Một, vai trò (Roles) và nội dung công việc cụ thể của các thành viên trong nhóm được phân định như sau:

| STT | MSSV | Họ tên | Vai trò (Roles) | Nội dung thực hiện |
|:---:|:---:|:---|:---|:---|
| **1** | **2324802010254** | **Huỳnh Đăng Khoa** | **Leader**<br>**Database Developer**<br>**Android Developer** | - Chịu trách nhiệm điều phối tiến độ, phân chia nhiệm vụ cho các thành viên trong nhóm.<br>- Khảo sát yêu cầu nghiệp vụ và thiết kế mô hình cơ sở dữ liệu quan hệ SQLite chuẩn 3NF.<br>- Xây dựng các lớp khởi tạo CSDL (`SQLiteOpenHelper`) và các lớp thao tác dữ liệu (Data Access Object - DAO).<br>- Hiện thực lập trình các màn hình chính: Bảng điều khiển Quản lý, Quản lý danh mục phòng trọ, Ghi nhận chỉ số điện nước, Khởi tạo và quản lý hóa đơn tháng.<br>- Quản lý kho mã nguồn dự án trên GitHub và thực hiện tích hợp mã nguồn. |
| **2** | **2324802010265** | **Đỗ Tuấn Kiệt** | **Reporter**<br>**Presenter**<br>**Android Developer** | - Khảo sát thực tế nghiệp vụ, xây dựng hệ thống ca sử dụng (Use Case UML) và làm rõ các mối quan hệ `<<include>>`, `<<extend>>`.<br>- Thiết kế layout giao diện người dùng (XML) theo quy chuẩn Material Design 3 trên Android Studio.<br>- Hiện thực lập trình các màn hình: Đăng nhập & phân quyền, Quản lý khách thuê, Quản lý hợp đồng, Phản ánh sự cố và Báo cáo thống kê thu chi.<br>- Soạn thảo toàn văn tài liệu báo cáo Đồ án môn học theo đúng mẫu quy định của nhà trường.<br>- Thiết kế slide thuyết trình và chuẩn bị kịch bản demo ứng dụng trong buổi báo cáo bảo vệ đồ án. |
