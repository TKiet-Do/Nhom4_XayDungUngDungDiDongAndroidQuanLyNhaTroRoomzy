# ĐỒ ÁN MÔN HỌC: PHÁT TRIỂN ỨNG DỤNG DI ĐỘNG

**TRƯỜNG ĐẠI HỌC THỦ DẦU MỘT — VIỆN CÔNG NGHỆ SỐ**  
**CHUYÊN NGÀNH: KỸ THUẬT PHẦN MỀM / KỸ THUẬT MÁY TÍNH**  

---

### BÁO CÁO ĐỒ ÁN
**ĐỀ TÀI:** **XÂY DỰNG ỨNG DỤNG ANDROID QUẢN LÝ NHÀ TRỌ (ROOMZY)**  
- **Giảng viên hướng dẫn:** ThS. Nguyễn Kim Duy  
- **Sinh viên thực hiện:**  
  1. Huỳnh Đăng Khoa – MSSV: 2324802010254  
  2. Đỗ Tuấn Kiệt – MSSV: 2324802010265  
- **Lớp học phần:** VCS.CQ.T103_HK1_NH2627  
- **Thời gian thực hiện:** Năm học 2026 – 2027  

---

# CHƯƠNG 1. TỔNG QUAN ĐỀ TÀI, MÔ TẢ BÀI TOÁN VÀ SƠ ĐỒ CHỨC NĂNG

## 1.1. Bối cảnh nghiên cứu và mô tả bài toán

### 1.1.1. Tính cấp thiết của đề tài và bối cảnh thực tiễn
Trong tiến trình phát triển kinh tế - xã hội và tốc độ đô thị hóa nhanh chóng tại các đô thị vệ tinh cũng như các khu công nghiệp trọng điểm (điển hình như tỉnh Bình Dương với thành phố Thủ Dầu Một, thị xã Bến Cát, Tân Uyên), nhu cầu về nhà ở cho sinh viên, kỹ sư và lực lượng lao động nhập cư gia tăng đột biến. Sự bùng nổ này kéo theo sự phát triển nhanh chóng của các mô hình kinh doanh phòng trọ, nhà trọ gia đình, chung cư mini và chuỗi căn hộ dịch vụ cho thuê.

Qua quá trình điều tra, khảo sát thực nghiệm tại các cơ sở lưu trú và đối chiếu với các quy định pháp luật hiện hành (cụ thể là **Luật Cư trú số 68/2020/QH14** về trách nhiệm quản lý thông tin lưu trú của công dân và các quy định của Bộ Công Thương về việc tính định mức biểu giá điện, nước sinh hoạt cho người thuê nhà), nhóm tác giả nhận thấy phương thức quản trị truyền thống đang bộc lộ những hạn chế mang tính hệ thống:

1. **Rủi ro phân mảnh và thất thoát dữ liệu lưu trữ:**  
   Khoảng 80% các khu trọ quy mô vừa và nhỏ (dưới 50 phòng) vẫn duy trì phương thức quản trị bằng sổ tay ghi chép vật lý hoặc các tệp tin bảng tính Excel ngoại tuyến. Cách tiếp cận này bộc lộ nhược điểm cố hữu: dữ liệu nhân khẩu (số căn cước công dân, hộ khẩu thường trú, hợp đồng thuê) dễ bị mục nát, rách hỏng do tác động môi trường hoặc thất lạc khi chuyển giao quyền quản lý. Việc tra cứu lịch sử lưu trú của một khách thuê trong quá khứ tốn nhiều thời gian và không đảm bảo tính toàn vẹn dữ liệu.
2. **Sai số cơ học trong tính toán chi phí định kỳ và nguy cơ tranh chấp:**  
   Vào chu kỳ chốt tiền phòng cuối tháng, người quản lý phải đi từng phòng để ghi số công tơ điện và đồng hồ nước, sau đó thực hiện tính toán thủ công bằng máy tính cầm tay. Quy trình cơ học này có tỷ lệ sai sót cao trong các thao tác cộng dồn, nhân đơn giá lũy tiến hoặc áp giá dịch vụ phát sinh (phí thu gom rác thải, phí vệ sinh chung, phí mạng Internet, tiền gửi xe). Bất kỳ sự thiếu chính xác nào trong bảng kê hóa đơn đều là nguyên nhân trực tiếp dẫn tới sự mất niềm tin và tranh chấp quyền lợi giữa người thuê và chủ nhà trọ.
3. **Sự gián đoạn luồng thông tin hai chiều (Information Asymmetry):**  
   Mô hình vận hành thủ công tạo ra sự bất đối xứng thông tin nghiêm trọng: Người thuê phòng hoàn toàn bị động trong việc tiếp nhận thông báo chi phí; không có công cụ giám sát lịch sử biến động tiêu thụ điện - nước; không có kênh kỹ thuật số chính thống để phản ánh nhanh các sự cố kỹ thuật hạ tầng (như hỏng đèn, rò rỉ đường ống nước, chập điện, mất an ninh trật tự). Ngược lại, người quản lý cũng khó theo dõi tiến độ tiếp nhận và xử lý sự cố của nhân sự bảo trì.
4. **Xu hướng chuyển dịch sang mô hình phần mềm dạng dịch vụ (SaaS - Software as a Service):**  
   Đa số các chủ nhà trọ bên thứ ba không có chuyên môn về công nghệ thông tin và không có ngân sách lớn để đầu tư hạ tầng máy chủ máy trạm riêng biệt. Họ có nhu cầu cấp thiết thuê lại một giải pháp ứng dụng di động đã được hoàn thiện hóa, hoạt động độc lập, chi phí thấp, phân quyền chặt chẽ và không đòi hỏi chi phí bảo trì hệ thống phức tạp.

Từ những cơ sở khoa học và thực tiễn nêu trên, đề tài **"Xây dựng ứng dụng Android Quản lý nhà trọ Roomzy"** được triển khai nhằm cung cấp một giải pháp chuyển đổi số toàn diện, chuẩn hóa toàn bộ vòng đời quản lý nhà trọ trên thiết bị di động cầm tay.

### 1.1.2. Mục tiêu nghiên cứu và giải pháp đề xuất
Đề tài hướng tới việc thiết lập một hệ thống quản lý di động khép kín với các mục tiêu kỹ thuật cụ thể:
- **Chuẩn hóa quy trình nghiệp vụ cho thuê:** Xây dựng quy trình khép kín từ khâu tiếp nhận hồ sơ cư trú, số hóa căn cước công dân, tạo lập hợp đồng thuê có ràng buộc thời hạn và đặt cọc, theo dõi chu kỳ thanh toán, lập hóa đơn tự động và thanh lý hợp đồng đúng trình tự pháp lý.
- **Tối ưu hóa thuật toán tính toán và chốt chỉ số dịch vụ:** Thiết lập cơ chế kiểm định dữ liệu đầu vào tự động (Validation Logic), ngăn chặn triệt để lỗi nhập sai số công tơ (chỉ số chốt mới bắt buộc phải lớn hơn hoặc bằng chỉ số cũ), tự động tính lũy tiến và nhân đơn giá theo từng nhóm dịch vụ định lượng và định mức cố định.
- **Tổ chức dữ liệu theo mô hình phân vùng logic (Tenancy Logical Isolation):** Tận dụng hệ quản trị cơ sở dữ liệu quan hệ nhúng **SQLite** trên Android, thiết kế lược đồ quan hệ nhiều người thuê (Multi-tenant structure) thông qua trường định danh `id_quan_ly` tại các thực thể dữ liệu, đảm bảo dữ liệu giữa các bên thuê app hoàn toàn độc lập, an toàn và bảo mật trên thiết bị.
- **Nâng cao trải nghiệm người dùng theo ngôn ngữ thiết kế Material Design 3:** Cung cấp giao diện trực quan, rõ ràng, tốc độ phản hồi dưới 200ms cho các thao tác CRUD cơ bản, hiển thị trực quan thông qua các thành phần điều hướng hiện đại.

### 1.1.3. Phạm vi nghiên cứu và đối tượng thụ hưởng
- **Phạm vi đối tượng nghiên cứu:** 
  Hệ thống thiết lập ranh giới quyền hạn và trách nhiệm rõ ràng cho ba nhóm tác nhân:
  1. **Admin (Nhà cung cấp nền tảng phần mềm Roomzy):** Đơn vị giữ bản quyền ứng dụng, chịu trách nhiệm quản trị việc cấp quyền truy cập, gia hạn hoặc khóa tài khoản dịch vụ của các cơ sở cho thuê bên thứ ba.
  2. **Quản lý (Bên thứ ba thuê giải pháp):** Các chủ nhà trọ, ban quản lý khu chung cư mini trực tiếp thuê bản quyền sử dụng ứng dụng để điều hành toàn bộ hoạt động của dãy trọ do mình sở hữu.
  3. **Người thuê (Khách trọ):** Đối tượng cư trú thực tế tại phòng trọ, được cấp tài khoản liên kết để thực hiện quyền giám sát chi phí minh bạch và tương tác dịch vụ với quản lý.
- **Phạm vi công nghệ áp dụng:**
  - Nền tảng đích: Hệ điều hành Android từ phiên bản Android 8.0 (API Level 26 - Oreo) đến Android 15 (API Level 35/37).
  - Kiến trúc lưu trữ: Cơ sở dữ liệu SQLite cục bộ (Local Relational Database) hoạt động hoàn toàn độc lập, đảm bảo khả năng vận hành offline (Offline-first approach), dữ liệu không bị gián đoạn khi mạng Internet mất kết nối.

---

## 1.2. Sơ đồ chức năng và phân tích Use Case (UML 2.5)

Căn cứ vào chuẩn đặc tả mô hình hóa **UML 2.5 (Unified Modeling Language)** của Tổ chức Quản lý Đối tượng (OMG), hệ thống Use Case của ứng dụng Roomzy được xây dựng nhằm phản ánh đầy đủ mối quan hệ kết hợp (Association), quan hệ bao hàm bắt buộc (`<<include>>`), quan hệ mở rộng có điều kiện (`<<extend>>`) và quan hệ tổng quát hóa (Generalization).

### 1.2.1. Xác định tác nhân hệ thống (System Actors)

```
+---------------------------------------------------------------------------------------+
|                                    HỆ THỐNG ROOMZY                                    |
|                                                                                       |
|   [ Admin ] ------------> Quản lý tài khoản bên thứ ba, Giám sát nền tảng             |
|   [ Quản lý ] ----------> Vận hành dãy trọ: Phòng, Hợp đồng, Chỉ số, Hóa đơn, Thống kê |
|   [ Người thuê ] -------> Giám sát quyền lợi: Xem hợp đồng, Tra cứu hóa đơn, Phản hồi |
+---------------------------------------------------------------------------------------+
```

1. **Admin (Quản trị viên nền tảng):** Đại diện cho đơn vị phát triển Roomzy, có quyền cao nhất trong việc tạo mới, kích hoạt, gia hạn gói thuê phần mềm cho các bên quản lý nhà trọ đối tác.
2. **Quản lý (Chủ trọ / Người vận hành bên thứ ba):** Là tác nhân nghiệp vụ trọng tâm. Quản lý toàn bộ danh mục tài sản phòng trọ, trực tiếp thiết lập quan hệ pháp lý hợp đồng với người thuê, ghi nhận điện nước và quản lý tài chính thu chi.
3. **Người thuê (Khách thuê phòng trọ):** Tác nhân hưởng dụng dịch vụ lưu trú. Tương tác với hệ thống nhằm mục đích tiếp nhận thông tin tài chính minh bạch và phản hồi chất lượng phòng ở.

### 1.2.2. Biểu đồ Use Case tổng quát (Trình bày nằm ngang từ trái sang phải)

Sơ đồ dưới đây thể hiện toàn bộ các ca sử dụng chính của 3 tác nhân, trong đó các quan hệ ngữ nghĩa `<<include>>` (ràng buộc nghiệp vụ bắt buộc thực thi) và `<<extend>>` (hành vi mở rộng chỉ kích hoạt khi thỏa mãn điểm mở rộng - extension point) được đặc tả tường minh theo chiều ngang:

```mermaid
flowchart LR
    %% Định nghĩa các Actor
    subgraph Left_Actors["Tác nhân vận hành"]
        Admin["fa:fa-shield-halved Admin<br>(Nhà cung cấp dịch vụ)"]
        QuanLy["fa:fa-user-tie Quản lý<br>(Bên thứ 3 thuê app)"]
    end

    subgraph Core_System["HỆ THỐNG PHẦN MỀM ROOMZY"]
        %% Ca sử dụng xác thực dùng chung
        UC_Auth(["Đăng nhập & Xác thực quyền"]):::authStyle

        %% Phân hệ Admin
        subgraph Sub_Admin["Phân hệ Quản trị nền tảng"]
            UC_Adm_Partner(["Quản lý tài khoản Quản lý"]):::adminStyle
            UC_Adm_Package(["Cấp phát & Gia hạn gói dịch vụ"]):::adminStyle
            UC_Adm_Config(["Cấu hình tham số hệ thống"]):::adminStyle
        end

        %% Phân hệ Quản lý
        subgraph Sub_QuanLy["Phân hệ Vận hành nghiệp vụ trọ"]
            UC_QL_Phong(["Quản lý phòng trọ"]):::managerStyle
            UC_QL_Khach(["Quản lý khách thuê"]):::managerStyle
            UC_QL_HopDong(["Lập hợp đồng thuê trọ"]):::managerStyle
            UC_KiemTra_Phong(["Kiểm tra phòng trống"]):::helperStyle
            UC_XacThuc_CCCD(["Xác thực CCCD khách thuê"]):::helperStyle
            UC_ThanhLy_HD(["Thanh lý hợp đồng"]):::managerStyle
            UC_QuyetToan_Coc(["Quyết toán tiền cọc & công nợ"]):::helperStyle
            
            UC_Ghi_ChiSo(["Ghi nhận chỉ số điện/nước"]):::managerStyle
            UC_Validate_ChiSo(["Kiểm tra hợp lệ chỉ số mới >= cũ"]):::helperStyle
            
            UC_Lap_HoaDon(["Khởi tạo hóa đơn tháng"]):::managerStyle
            UC_Tinh_Tien(["Tính toán điện, nước & dịch vụ"]):::helperStyle
            UC_ApDung_GiamTru(["Áp dụng giảm trừ / Phụ thu"]):::helperStyle
            UC_Gui_ThongBao(["Gửi thông báo hóa đơn tới khách"]):::helperStyle
            
            UC_XacNhan_TT(["Xác nhận thanh toán"]):::managerStyle
            UC_XuLy_PhanHoi(["Xử lý phản ánh sửa chữa"]):::managerStyle
            UC_ThongKe(["Báo cáo thống kê thu chi"]):::managerStyle
        end

        %% Phân hệ Người thuê
        subgraph Sub_NguoiThue["Phân hệ Tra cứu & Tương tác"]
            UC_NT_XemHD(["Tra cứu hợp đồng phòng"]):::tenantStyle
            UC_NT_XemHDon(["Xem chi tiết hóa đơn"]):::tenantStyle
            UC_NT_KhieuNai(["Gửi khiếu nại sai lệch hóa đơn"]):::helperStyle
            UC_NT_TheoDoi(["Theo dõi tiêu thụ điện/nước"]):::tenantStyle
            UC_NT_GuiPhanHoi(["Gửi yêu cầu báo hỏng/sửa chữa"]):::tenantStyle
            UC_DinhKem_Hinh(["Đính kèm hình ảnh hiện trường"]):::helperStyle
        end
    end

    subgraph Right_Actors["Tác nhân thụ hưởng"]
        NguoiThue["fa:fa-user-group Người thuê<br>(Khách thuê trọ)"]
    end

    %% Tương tác kết hợp (Association)
    Admin --- UC_Adm_Partner
    Admin --- UC_Adm_Package
    Admin --- UC_Adm_Config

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

    %% Quan hệ <<include>> (Bắt buộc)
    UC_Adm_Partner -.->|"<<include>>"| UC_Auth
    UC_QL_Phong -.->|"<<include>>"| UC_Auth
    UC_QL_HopDong -.->|"<<include>>"| UC_Auth
    UC_NT_XemHDon -.->|"<<include>>"| UC_Auth

    UC_QL_HopDong -.->|"<<include>>"| UC_KiemTra_Phong
    UC_QL_HopDong -.->|"<<include>>"| UC_XacThuc_CCCD
    UC_ThanhLy_HD -.->|"<<include>>"| UC_QuyetToan_Coc
    UC_Ghi_ChiSo -.->|"<<include>>"| UC_Validate_ChiSo
    UC_Lap_HoaDon -.->|"<<include>>"| UC_Tinh_Tien

    %% Quan hệ <<extend>> (Mở rộng có điều kiện)
    UC_ApDung_GiamTru -.->|"<<extend>>"| UC_Lap_HoaDon
    UC_Gui_ThongBao -.->|"<<extend>>"| UC_Lap_HoaDon
    UC_NT_KhieuNai -.->|"<<extend>>"| UC_NT_XemHDon
    UC_DinhKem_Hinh -.->|"<<extend>>"| UC_NT_GuiPhanHoi

    %% Định dạng CSS cho node
    classDef authStyle fill:#ffeb3b,stroke:#f57f17,stroke-width:2px,color:#000
    classDef adminStyle fill:#e1f5fe,stroke:#0288d1,stroke-width:1.5px,color:#01579b
    classDef managerStyle fill:#e8f5e9,stroke:#388e3c,stroke-width:1.5px,color:#1b5e20
    classDef tenantStyle fill:#fff3e0,stroke:#f57c00,stroke-width:1.5px,color:#e65100
    classDef helperStyle fill:#f3e5f5,stroke:#8e24aa,stroke-width:1px,stroke-dasharray: 4 2,color:#4a148c
```

### 1.2.3. Bảng phân rã và luận chứng chi tiết các mối quan hệ Use Case

Để đảm bảo tính khoa học và minh chứng logic chặt chẽ cho báo cáo đồ án, bảng phân tích dưới đây lập luận chi tiết các mối quan hệ `<<include>>` và `<<extend>>` trong hệ thống:

| STT | Use Case nguồn | Loại quan hệ | Use Case đích / Phụ thuộc | Luận cứ khoa học và điều kiện kích hoạt |
|:---:|:---|:---:|:---|:---|
| **1** | Mọi ca sử dụng quản trị và tra cứu | `<<include>>` | `Đăng nhập & Xác thực quyền` | **Minh chứng:** Theo nguyên lý kiểm soát truy cập (Access Control), mọi thao tác đọc/ghi vào CSDL SQLite phân vùng đều bắt buộc phải định danh chính xác phiên làm việc của người dùng (`id_quan_ly` hoặc `id_khach_thue`). |
| **2** | `Lập hợp đồng thuê trọ` | `<<include>>` | `Kiểm tra phòng trống` | **Minh chứng:** Ràng buộc toàn vẹn trạng thái phòng. Một hợp đồng chỉ được phép khởi tạo khi trường `trang_thai` của phòng là `'TRONG'`. Hệ thống không cho phép ký đè hợp đồng lên phòng đang thuê (`'DANG_THUE'`). |
| **3** | `Lập hợp đồng thuê trọ` | `<<include>>` | `Xác thực CCCD khách thuê` | **Minh chứng:** Tuân thủ Luật Cư trú số 68/2020/QH14. Hồ sơ người thuê bắt buộc phải có số định danh công dân hợp lệ (12 chữ số) trước khi phát sinh quan hệ dân sự thuê trọ. |
| **4** | `Thanh lý hợp đồng` | `<<include>>` | `Quyết toán tiền cọc & công nợ` | **Minh chứng:** Quy trình hoàn tất hợp đồng đòi hỏi đối soát bù trừ giữa số tiền cọc ban đầu (`tien_dat_coc`) với các khoản nợ tiền phòng/tiền điện nước chưa thanh toán và chi phí bồi thường hư hại tài sản (nếu có). |
| **5** | `Ghi nhận chỉ số điện/nước` | `<<include>>` | `Kiểm tra hợp lệ chỉ số mới >= cũ` | **Minh chứng:** Logic nghiệp vụ đo lường định lượng. Chỉ số công tơ điện và đồng hồ nước luôn tịnh tiến tăng theo thời gian. Nếu $CS_{mới} < CS_{cũ}$, hệ thống lập tức chặn lưu để loại trừ lỗi người dùng nhập nhầm số. |
| **6** | `Khởi tạo hóa đơn tháng` | `<<include>>` | `Tính toán điện, nước & dịch vụ` | **Minh chứng:** Công thức bắt buộc: $\text{Tổng tiền} = \text{Tiền phòng gốc} + (\Delta \text{Điện} \times \text{Đơn giá điện}) + (\Delta \text{Nước} \times \text{Đơn giá nước}) + \sum \text{Phí cố định}$. Không thể tạo hóa đơn mà bỏ qua bước tính toán số học này. |
| **7** | `Khởi tạo hóa đơn tháng` | `<<extend>>` | `Áp dụng giảm trừ / Phụ thu` | **Minh chứng (Điểm mở rộng):** Kích hoạt có điều kiện khi quản lý muốn chiết khấu phòng (dịp lễ/tết), miễn giảm dịch vụ hoặc áp dụng khoản phạt do người thuê vi phạm nội quy khu trọ trong tháng. |
| **8** | `Khởi tạo hóa đơn tháng` | `<<extend>>` | `Gửi thông báo hóa đơn tới khách` | **Minh chứng (Điểm mở rộng):** Kích hoạt sau khi hóa đơn được lập thành công và quản lý tích chọn gửi thông báo tự động (qua Notification hệ thống hoặc sao chép văn bản thông báo) cho khách trọ. |
| **9** | `Xem chi tiết hóa đơn` | `<<extend>>` | `Gửi khiếu nại sai lệch hóa đơn` | **Minh chứng (Điểm mở rộng):** Chỉ kích hoạt khi khách thuê kiểm tra bảng kê hóa đơn và phát hiện sự sai lệch giữa số điện ghi nhận trên app với mặt đồng hồ thực tế tại phòng. |
| **10**| `Gửi yêu cầu báo hỏng/sửa chữa`| `<<extend>>` | `Đính kèm hình ảnh hiện trường` | **Minh chứng (Điểm mở rộng):** Hành vi tùy chọn (Optional). Cho phép khách thuê chụp ảnh trực tiếp thiết bị hỏng (vòi nước vỡ, công tắc cháy) để người quản lý dễ dàng ước tính vật tư sửa chữa trước khi tới phòng. |

---

## 1.3. Các màn hình ứng dụng và sơ đồ liên kết luồng hoạt động

### 1.3.1. Danh sách các màn hình dự kiến xây dựng
Hệ thống giao diện người dùng (UI) được phân tách thành 3 phân hệ tương ứng với 3 tác nhân nhằm tối ưu hóa đường dẫn thao tác (User Journey):

1. **Phân hệ Chung:**
   - `LoginActivity` (Màn hình Đăng nhập & Xác thực): Hỗ trợ chuyển đổi tab linh hoạt giữa 3 vai trò, kiểm tra tài khoản và chuyển hướng tương ứng.
2. **Phân hệ Admin (Nhà cung cấp nền tảng):**
   - `AdminDashboardActivity`: Thống kê tổng số lượng đối tác thuê app, doanh thu phần mềm, trạng thái kích hoạt tài khoản.
   - `PartnerManagementActivity`: Danh sách các bên thứ ba đang thuê ứng dụng, hỗ trợ tìm kiếm, khóa hoặc gia hạn hạn dùng.
   - `CreatePartnerActivity`: Biểu mẫu cấp phát tài khoản mới cho chủ cơ sở trọ thuê dịch vụ.
3. **Phân hệ Quản lý (Chủ trọ vận hành):**
   - `ManagerDashboardActivity`: Bảng điều khiển trung tâm hiển thị chỉ số KPI: Tỷ lệ lấp đầy phòng, doanh thu dự kiến, công nợ tồn đọng, danh sách sự cố chờ sửa chữa.
   - `RoomListActivity`: Hiển thị danh sách phòng trực quan dạng Card/Grid, phân màu theo trạng thái: Xanh (Trống), Đỏ (Đang thuê), Vàng (Bảo trì).
   - `RoomDetailActivity`: Xem chi tiết cấu hình phòng, giá niêm yết, hợp đồng đang chạy và lịch sử khách ở.
   - `AddEditRoomActivity`: Biểu mẫu thêm mới hoặc sửa đổi thông tin phòng trọ.
   - `TenantListActivity`: Quản lý danh bạ khách thuê, tra cứu CCCD, số điện thoại, quê quán.
   - `ContractListActivity`: Quản lý hợp đồng cho thuê, lọc danh sách hợp đồng sắp hết hạn trong vòng 30 ngày.
   - `CreateContractActivity`: Form tạo lập hợp đồng, chọn phòng, gán khách thuê đại diện, định ngày và tiền cọc.
   - `MeterInputActivity`: Bảng nhập chỉ số công tơ điện nước định kỳ hàng tháng với cơ chế tự động tính chênh lệch sản lượng.
   - `InvoiceListActivity`: Quản lý danh sách hóa đơn theo từng tháng, lọc theo trạng thái `'CHUA_THU'` và `'DA_THU'`.
   - `InvoiceDetailActivity`: Thể hiện chi tiết hóa đơn chuẩn in/gửi, nút xác nhận thanh toán một chạm.
   - `FeedbackManagementActivity`: Danh sách phiếu báo hỏng hóc từ khách trọ gửi lên, nút chuyển trạng thái xử lý (*Đang sửa*, *Hoàn tất*).
   - `StatisticReportActivity`: Biểu đồ cột biểu diễn doanh thu qua các tháng, bảng phân tích cơ cấu chi phí.
4. **Phân hệ Người thuê (Khách thuê trọ):**
   - `TenantHomeActivity`: Trang chủ người thuê, xem trạng thái phòng hiện tại, thông tin bạn cùng phòng và thông báo đóng tiền.
   - `TenantContractActivity`: Xem nội dung hợp đồng thuê số hóa đã ký kết với quản lý.
   - `TenantInvoiceActivity`: Xem bảng kê chi tiết tiền phòng, số điện, số nước đã sử dụng trong tháng kèm lịch sử các tháng trước.
   - `SubmitFeedbackActivity`: Giao diện điền đơn báo hỏng hóc hạ tầng, chụp ảnh hiện trường gửi cho quản lý.

### 1.3.2. Sơ đồ liên kết màn hình (Screen Navigation Flow Diagram)

```mermaid
flowchart LR
    Start([Khởi động App]) --> Login["LoginActivity<br>(Đăng nhập hệ thống)"]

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
        RoomList["RoomListActivity<br>(Danh sách phòng)"]
        RoomDetail["RoomDetailActivity<br>(Chi tiết phòng)"]
        AddRoom["AddEditRoomActivity<br>(Thêm/Sửa phòng)"]
        TenantList["TenantListActivity<br>(Danh bạ khách)"]
        ContractList["ContractListActivity<br>(Danh sách hợp đồng)"]
        CreateContract["CreateContractActivity<br>(Tạo hợp đồng)"]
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
        TenHome["TenantHomeActivity<br>(Trang chủ khách thuê)"]
        TenContract["TenantContractActivity<br>(Hợp đồng phòng)"]
        TenInvoice["TenantInvoiceActivity<br>(Chi tiết hóa đơn)"]
        SendFeedback["SubmitFeedbackActivity<br>(Báo hỏng thiết bị)"]

        TenHome --> TenContract
        TenHome --> TenInvoice
        TenHome --> SendFeedback
    end

    %% Phân luồng đăng nhập
    Login -->|Xác thực Admin| AdmHome
    Login -->|Xác thực Quản lý| MngHome
    Login -->|Xác thực Người thuê| TenHome
```

---

## 1.4. Thiết kế cơ sở dữ liệu quan hệ (SQLite Database Specification)

Hệ thống sử dụng cơ sở dữ liệu nhúng **SQLite** được tích hợp sâu trong hệ điều hành Android. Toàn bộ thiết kế tuân thủ nghiêm ngặt **Dạng chuẩn 3 (Third Normal Form - 3NF)** nhằm loại bỏ hoàn toàn các dị thường thêm (insertion anomaly), xóa (deletion anomaly) và cập nhật (update anomaly).

> **Tiêu chuẩn đặt tên thực thể và thuộc tính:**
> - Tên bảng: Sử dụng danh từ số ít hoặc danh từ mô tả, viết bằng **tiếng Việt thường không dấu** (ví dụ: `taikhoan`, `phongtro`, `khachthue`, `hopdong`, `dichvu`, `hoadon`, `chitiethoadon`, `phanhoi`).
> - Tên cột (Attributes): Viết bằng tiếng Việt thường không dấu, dùng dấu gạch dưới (`_`) phân cách từ. Khóa chính luôn định danh là `id`, khóa ngoại có tiền tố `id_` kết hợp với tên bảng tham chiếu.

### 1.4.1. Sơ đồ thực thể - mối quan hệ (Entity Relationship Diagram - ERD)

```mermaid
erDiagram
    taikhoan ||--o{ phongtro : "so_huu"
    taikhoan ||--o{ khachthue : "lien_ket_dang_nhap"
    taikhoan ||--o{ dichvu : "thiet_lap_bieu_gia"
    phongtro ||--o{ hopdong : "duoc_thue_trong"
    khachthue ||--o{ hopdong : "dai_dien_ky"
    hopdong ||--o{ hoadon : "phat_sinh_chu_ky"
    hoadon ||--o{ chitiethoadon : "chua_cac_muc_thu"
    dichvu ||--o{ chitiethoadon : "cung_cap_don_gia"
    phongtro ||--o{ phanhoi : "dia_diem_su_co"
    khachthue ||--o{ phanhoi : "nguoi_gui_don"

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

### 1.4.2. Từ điển dữ liệu và đặc tả chi tiết các bảng CSDL

#### 1. Bảng `taikhoan` (Tài khoản người dùng & Phân quyền hệ thống)
Lưu trữ thông tin xác thực danh tính cho toàn bộ 3 nhóm tác nhân, hỗ trợ phân quyền kiểm soát truy cập (RBAC).

| Tên trường | Kiểu dữ liệu | Ràng buộc | Diễn giải ngữ nghĩa nghiệp vụ |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Định danh duy nhất của tài khoản người dùng |
| `ten_dang_nhap` | `TEXT` | NOT NULL UNIQUE | Tên định danh đăng nhập (hoặc số điện thoại) |
| `mat_khau` | `TEXT` | NOT NULL | Chuỗi mật khẩu băm bảo mật (Bcrypt/SHA-256) |
| `ho_ten` | `TEXT` | NOT NULL | Họ và tên đầy đủ của người sử dụng |
| `so_dien_thoai` | `TEXT` | NOT NULL | Số điện thoại liên hệ chính thức |
| `vai_tro` | `TEXT` | NOT NULL | Quyền truy cập: `'ADMIN'`, `'QUANLY'`, `'NGUOITHUE'` |
| `trang_thai` | `TEXT` | NOT NULL DEFAULT 'HOAT_DONG' | Trạng thái: `'HOAT_DONG'`, `'KHOA'`, `'HET_HAN_THUE'` |

#### 2. Bảng `phongtro` (Danh mục cơ sở vật chất phòng trọ)
Quản lý danh sách các phòng trọ trực thuộc từng tài khoản Quản lý, hỗ trợ mô hình đa khách hàng (Multi-tenancy).

| Tên trường | Kiểu dữ liệu | Ràng buộc | Diễn giải ngữ nghĩa nghiệp vụ |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Định danh duy nhất của phòng trọ |
| `id_quan_ly` | `INTEGER` | NOT NULL, FK(`taikhoan.id`) | Khóa ngoại xác định người quản lý sở hữu phòng |
| `so_phong` | `TEXT` | NOT NULL | Ký hiệu số hiệu phòng (VD: "P.101", "P.202") |
| `gia_thue_goc` | `REAL` | NOT NULL | Giá thuê phòng cơ bản hàng tháng (VNĐ) |
| `dien_tich` | `REAL` | NULL | Diện tích sử dụng thực tế (m²) |
| `suc_chua_toi_da`| `INTEGER` | NOT NULL DEFAULT 2 | Số lượng nhân khẩu tối đa được phép cư trú |
| `trang_thai` | `TEXT` | NOT NULL DEFAULT 'TRONG' | Tình trạng: `'TRONG'`, `'DANG_THUE'`, `'SUA_CHUA'` |
| `ghi_chu` | `TEXT` | NULL | Mô tả trang thiết bị (nội thất, điều hòa, gác lửng) |

#### 3. Bảng `khachthue` (Hồ sơ pháp lý khách thuê trọ)
Lưu trữ thông tin căn cước công dân và nhân thân của khách thuê theo quy định của pháp luật cư trú.

| Tên trường | Kiểu dữ liệu | Ràng buộc | Diễn giải ngữ nghĩa nghiệp vụ |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Định danh hồ sơ khách thuê |
| `id_tai_khoan` | `INTEGER` | NULL, FK(`taikhoan.id`) | Khóa ngoại liên kết tài khoản app (nếu khách có cài app) |
| `ho_va_ten` | `TEXT` | NOT NULL | Họ và tên khách thuê đúng theo giấy khai sinh |
| `so_dien_thoai` | `TEXT` | NOT NULL | Số điện thoại liên hệ cá nhân |
| `so_cccd` | `TEXT` | NOT NULL UNIQUE | Số Căn cước công dân (12 chữ số) |
| `que_quan` | `TEXT` | NULL | Địa chỉ nguyên quán ghi trên thẻ CCCD |
| `ngay_sinh` | `TEXT` | NULL | Ngày tháng năm sinh theo định dạng `YYYY-MM-DD` |

#### 4. Bảng `hopdong` (Hợp đồng thỏa thuận thuê phòng)
Thiết lập cam kết pháp lý giữa bên Quản lý và Khách thuê đối với một phòng trọ cụ thể.

| Tên trường | Kiểu dữ liệu | Ràng buộc | Diễn giải ngữ nghĩa nghiệp vụ |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Định danh hợp đồng thuê |
| `id_phong` | `INTEGER` | NOT NULL, FK(`phongtro.id`) | Mã phòng trọ đang được thuê |
| `id_khach_thue`| `INTEGER` | NOT NULL, FK(`khachthue.id`)| Khóa ngoại trỏ về khách đại diện ký hợp đồng |
| `ngay_bat_dau` | `TEXT` | NOT NULL | Ngày bắt đầu tính hiệu lực (`YYYY-MM-DD`) |
| `ngay_ket_thuc`| `TEXT` | NOT NULL | Ngày kết thúc kỳ hạn hợp đồng (`YYYY-MM-DD`) |
| `tien_dat_coc` | `REAL` | NOT NULL DEFAULT 0 | Tiền đặt cọc giữ chỗ và bảo đảm tài sản (VNĐ) |
| `ky_han_dong_tien`| `INTEGER` | NOT NULL DEFAULT 1 | Chu kỳ thu tiền (1 tháng / 3 tháng / 6 tháng một lần) |
| `trang_thai` | `TEXT` | NOT NULL DEFAULT 'HIEU_LUC' | Trạng thái: `'HIEU_LUC'`, `'HET_HAN'`, `'THANH_LY'` |

#### 5. Bảng `dichvu` (Biểu giá dịch vụ và tiện ích đi kèm)
Quản lý các loại hình dịch vụ phát sinh, phân định rõ dịch vụ đo lường theo công tơ và dịch vụ định mức cố định.

| Tên trường | Kiểu dữ liệu | Ràng buộc | Diễn giải ngữ nghĩa nghiệp vụ |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Định danh dịch vụ |
| `id_quan_ly` | `INTEGER` | NOT NULL, FK(`taikhoan.id`) | Mã người quản lý cấu hình biểu giá dịch vụ này |
| `ten_dich_vu` | `TEXT` | NOT NULL | Tên loại dịch vụ (Điện sinh hoạt, Nước máy, Wifi, Rác) |
| `don_gia` | `REAL` | NOT NULL | Đơn giá niêm yết cho một đơn vị tính (VNĐ) |
| `don_vi_tinh` | `TEXT` | NOT NULL | Đơn vị quy chuẩn: `'kWh'`, `'Khối'`, `'Phòng'`, `'Người'` |
| `la_dich_vu_dong_ho`| `INTEGER`| NOT NULL DEFAULT 0 | 1: Dịch vụ công tơ (điện, nước); 0: Phí trọn gói cố định |

#### 6. Bảng `hoadon` (Hóa đơn thanh toán định kỳ hàng tháng)
Lưu tổng hợp tài chính phát sinh theo từng chu kỳ tháng của hợp đồng.

| Tên trường | Kiểu dữ liệu | Ràng buộc | Diễn giải ngữ nghĩa nghiệp vụ |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Định danh duy nhất của hóa đơn |
| `id_hop_dong` | `INTEGER` | NOT NULL, FK(`hopdong.id`) | Khóa ngoại xác định hợp đồng liên đới |
| `thang_nam` | `TEXT` | NOT NULL | Chu kỳ tính cước hóa đơn (Định dạng: `YYYY-MM`) |
| `tong_tien` | `REAL` | NOT NULL DEFAULT 0 | Tổng nghĩa vụ tài chính phải thanh toán (VNĐ) |
| `trang_thai_thanh_toan`| `TEXT` | NOT NULL DEFAULT 'CHUA_THU' | Tình trạng: `'CHUA_THU'`, `'DA_THU'` |
| `ngay_thanh_toan` | `TEXT` | NULL | Thời điểm thanh toán thực tế (`YYYY-MM-DD HH:MM:SS`) |
| `chi_so_dien_cu` | `REAL` | NOT NULL DEFAULT 0 | Số công tơ điện chốt đầu kỳ (kWh) |
| `chi_so_dien_moi`| `REAL` | NOT NULL DEFAULT 0 | Số công tơ điện chốt cuối kỳ (kWh, $\ge$ chỉ số cũ) |
| `chi_so_nuoc_cu` | `REAL` | NOT NULL DEFAULT 0 | Số đồng hồ nước chốt đầu kỳ (m³) |
| `chi_so_nuoc_moi`| `REAL` | NOT NULL DEFAULT 0 | Số đồng hồ nước chốt cuối kỳ (m³, $\ge$ chỉ số cũ) |

#### 7. Bảng `chitiethoadon` (Bảng kê chi tiết từng dòng hóa đơn)
Bóc tách chi tiết từng khoản phụ thu trên hóa đơn, phục vụ công tác thanh tra và minh bạch tài chính.

| Tên trường | Kiểu dữ liệu | Ràng buộc | Diễn giải ngữ nghĩa nghiệp vụ |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Định danh dòng chi tiết hóa đơn |
| `id_hoa_don` | `INTEGER` | NOT NULL, FK(`hoadon.id`) | Mã hóa đơn tổng tương ứng |
| `id_dich_vu` | `INTEGER` | NOT NULL, FK(`dichvu.id`) | Mã danh mục dịch vụ phát sinh |
| `so_luong` | `REAL` | NOT NULL DEFAULT 1 | Sản lượng sử dụng thực tế trong kỳ |
| `thanh_tien` | `REAL` | NOT NULL | Thành tiền chi tiết = `so_luong * don_gia` (VNĐ) |

#### 8. Bảng `phanhoi` (Phiếu phản ánh sự cố kỹ thuật hạ tầng)
Kênh trao đổi chính thức lưu trữ các yêu cầu sửa chữa, khắc phục cơ sở vật chất từ khách thuê tới quản lý.

| Tên trường | Kiểu dữ liệu | Ràng buộc | Diễn giải ngữ nghĩa nghiệp vụ |
|:---|:---|:---|:---|
| `id` | `INTEGER` | PRIMARY KEY AUTOINCREMENT | Định danh phiếu phản hồi sự cố |
| `id_phong` | `INTEGER` | NOT NULL, FK(`phongtro.id`) | Phòng phát sinh hiện trường sự cố |
| `id_khach_thue`| `INTEGER` | NOT NULL, FK(`khachthue.id`)| Khách thuê đại diện gửi phiếu báo hỏng |
| `tieu_de` | `TEXT` | NOT NULL | Tóm tắt sự cố (VD: "Cháy bóng đèn", "Rò rỉ vòi rửa") |
| `noi_dung` | `TEXT` | NOT NULL | Mô tả chi tiết mức độ hư hại thiết bị |
| `ngay_gui` | `TEXT` | NOT NULL | Thời điểm gửi phiếu báo (`YYYY-MM-DD HH:MM:SS`) |
| `trang_thai_xu_ly`| `TEXT` | NOT NULL DEFAULT 'CHO_XU_LY' | Tiến độ: `'CHO_XU_LY'`, `'DANG_SUA'`, `'HOAN_TAT'` |

---

## 1.5. Nền tảng công nghệ và môi trường thực thi

Quá trình lựa chọn công nghệ được cân nhắc kỹ lưỡng dựa trên tính khả thi, hiệu năng thực thi và sự phù hợp với phạm vi đề tài đồ án chuyên ngành Công nghệ thông tin:

1. **Hệ điều hành di động mục tiêu:**  
   - Android OS với cấu hình `minSdk = 26` (hỗ trợ từ Android 8.0 Oreo), tiếp cận được hơn 95% số thiết bị di động đang lưu hành trên thị trường.
   - Biên dịch tại `compileSdk = 35/37` và `targetSdk = 35/37` nhằm tuân thủ chặt chẽ các chính sách bảo mật vùng nhớ ứng dụng (Scoped Storage), cơ chế quản lý tiến trình nền và quản lý quyền truy cập máy ảnh (Camera Permission).
2. **Môi trường phát triển tích hợp (IDE):**  
   - Google Android Studio (bản phân phối chính thức mới nhất), tích hợp công cụ đo kiểm bộ nhớ Android Profiler, Layout Inspector và Lint Checker giúp phát hiện sớm các nguy cơ rò rỉ bộ nhớ (Memory Leak).
3. **Ngôn ngữ lập trình nòng cốt:**  
   - **Java (Java Standard Edition 11/17)** kết hợp Android SDK. Việc ứng dụng Java giúp hiện thực hóa tường minh các nguyên lý lập trình hướng đối tượng (OOP: Kế thừa, Đóng gói, Đa hình, Trừu tượng), cấu trúc hóa mã nguồn theo mô hình phân lớp rõ ràng (Data Access Object - DAO, Model, Adapter, View).
4. **Hệ quản trị cơ sở dữ liệu nhúng (Embedded DBMS):**  
   - **SQLite Database** (`android.database.sqlite.SQLiteDatabase` và `SQLiteOpenHelper`). SQLite cung cấp cơ chế lưu trữ quan hệ không cần cài đặt máy chủ (Zero-configuration / Serverless), giao dịch tuân thủ chuẩn ACID (Atomicity, Consistency, Isolation, Durability), truy vấn thông qua cú pháp SQL tiêu chuẩn với hiệu năng đọc ghi dữ liệu cục bộ tức thì.
5. **Thư viện giao diện và thiết kế thị giác:**  
   - **Material Components for Android (`com.google.android.material:material`)**: Triển khai hệ thống giao diện chuẩn Material Design 3 (CardView, FloatingActionButton, TextInputLayout, BottomNavigationView).
   - **ConstraintLayout (`androidx.constraintlayout:constraintlayout`)**: Tối ưu hóa cấu trúc cây phân cấp View phẳng (Flat View Hierarchy), giảm thiểu số lần tính toán đo đạc (measure/layout passes), đảm bảo giao diện thích ứng mượt mà trên nhiều độ phân giải màn hình khác nhau.
   - **EdgeToEdge API**: Tận dụng tối đa không gian hiển thị toàn màn hình, tương thích tốt với thanh điều hướng cử chỉ hiện đại.
6. **Hệ thống tự động hóa xây dựng (Build Automation) & Quản trị phiên bản:**  
   - Gradle build tool sử dụng kịch bản Kotlin DSL (`build.gradle.kts`) để quản lý phụ thuộc (Dependency Management) nhất quán.
   - Hệ thống quản lý mã nguồn phân tán Git kết hợp lưu trữ trực tuyến trên GitHub, hỗ trợ kiểm soát lịch sử phiên bản mã nguồn chặt chẽ.

---

## 1.6. Vai trò và phân công nhiệm vụ các thành viên trong nhóm

*Đơn vị thực hiện: Nhóm nghiên cứu đề tài Roomzy — Lớp VCS.CQ.T103_HK1_NH2627*

| STT | Mã số sinh viên | Họ và tên | Vai trò đảm nhiệm | Nhiệm vụ khoa học và nội dung thực hiện chính |
|:---:|:---:|:---|:---|:---|
| **1** | **2324802010254** | **Huỳnh Đăng Khoa** | **Nhóm trưởng (Leader)**<br>Database Architect<br>Core Android Developer | - Phân tích bài toán, xác lập kiến trúc tổng thể của hệ thống đa tác nhân (Admin, Quản lý, Người thuê).<br>- Thiết kế lược đồ quan hệ thực thể (ERD) chuẩn 3NF và trực tiếp viết lớp khởi tạo CSDL SQLite (`SQLiteOpenHelper`, các lớp DAO xử lý truy vấn CRUD).<br>- Hiện thực các phân hệ chức năng phức tạp: Quản lý phòng trọ, Ghi nhận chỉ số điện nước có kiểm tra hợp lệ, Thuật toán tính toán và phát hành hóa đơn tự động.<br>- Quản trị kho mã nguồn Git/GitHub, thực hiện tích hợp liên tục và rà soát chất lượng code (Code Review). |
| **2** | **2324802010265** | **Đỗ Tuấn Kiệt** | **Thành viên (Member)**<br>UI/UX Designer<br>Reporter & Presenter<br>Android Developer | - Khảo sát thực tế nghiệp vụ quản lý nhà trọ, xây dựng hệ thống ca sử dụng (Use Case UML) và luận chứng các mối quan hệ `<<include>>`, `<<extend>>`.<br>- Thiết kế toàn bộ giao diện người dùng (XML Layout) tuân thủ ngôn ngữ Material Design 3 và quy chuẩn hiển thị màn hình.<br>- Hiện thực lập trình các phân hệ: Xác thực đăng nhập, Quản lý hồ sơ khách thuê, Quản lý hợp đồng, Xử lý phản hồi sửa chữa và Báo cáo thống kê thu chi.<br>- Chịu trách nhiệm biên tập toàn văn Báo cáo đồ án môn học theo thể thức văn bản khoa học của Trường Đại học Thủ Dầu Một; xây dựng slide báo cáo và kịch bản thuyết trình bảo vệ đồ án. |
