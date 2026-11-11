# TRƯỜNG ĐẠI HỌC THỦ DẦU MỘT
## VIỆN CÔNG NGHỆ SỐ

---

# ĐỒ ÁN MÔN HỌC: PHÁT TRIỂN ỨNG DỤNG DI ĐỘNG
## ĐỀ TÀI: XÂY DỰNG ỨNG DỤNG ANDROID QUẢN LÝ NHÀ TRỌ ROOMZY

**Giảng viên hướng dẫn:** ThS. Nguyễn Kim Duy  
**Sinh viên thực hiện:**  
1. Huỳnh Đăng Khoa – MSSV: 2324802010254  
2. Đỗ Tuấn Kiệt – MSSV: 2324802010265  
**Lớp học phần:** VCS.CQ.T103_HK1_NH2627  

*TP. Hồ Chí Minh – Tháng 11/2026*

---

# MỤC LỤC

- [CHƯƠNG 1. MÔ TẢ BÀI TOÁN VÀ SƠ ĐỒ CHỨC NĂNG](#chương-1-mô-tả-bài-toán-và-sơ-đồ-chức-năng)
  - [1.1. Mô tả bài toán](#11-mô-tả-bài-toán)
    - [1.1.1. Đặt vấn đề và tính cấp thiết](#111-đặt-vấn-đề-và-tính-cấp-thiết)
    - [1.1.2. Mục tiêu của ứng dụng](#112-mục-tiêu-của-ứng-dụng)
  - [1.2. Sơ đồ chức năng (UseCase Diagram)](#12-sơ-đồ-chức-năng-usecase-diagram)
    - [1.2.1. Xác định tác nhân hệ thống (Actors)](#121-xác-định-tác-nhân-hệ-thống-actors)
    - [1.2.2. Biểu đồ Use Case tổng quát](#122-biểu-đồ-use-case-tổng-quát)
  - [1.3. Các màn hình ứng dụng và sơ đồ liên kết các màn hình](#13-các-màn-hình-ứng-dụng-và-sơ-đồ-liên-kết-các-màn-hình)
    - [1.3.1. Danh sách các màn hình ứng dụng dự kiến](#131-danh-sách-các-màn-hình-ứng-dụng-dự-kiến)
    - [1.3.2. Sơ đồ liên kết các màn hình (Screen Flow Diagram)](#132-sơ-đồ-liên-kết-các-màn-hình-screen-flow-diagram)
  - [1.4. Cơ sở dữ liệu của ứng dụng](#14-cơ-sở-dữ-liệu-của-ứng-dụng)
    - [1.4.1. Sơ đồ thực thể - mối quan hệ (ERD Diagram)](#141-sơ-đồ-thực-thể---mối-quan-hệ-erd-diagram)
    - [1.4.2. Thiết kế chi tiết các bảng cơ sở dữ liệu](#142-thiết-kế-chi-tiết-các-bảng-cơ-sở-dữ-liệu)
    - [1.4.3. Đánh giá chuẩn hóa cơ sở dữ liệu (Chuẩn 3NF - Third Normal Form)](#143-đánh-giá-chuẩn-hóa-cơ-sở-dữ-liệu-chuẩn-3nf---third-normal-form)
    - [1.4.4. Kiến trúc tổ chức mã nguồn và quản lý dữ liệu](#144-kiến-trúc-tổ-chức-mã-nguồn-và-quản-lý-dữ-liệu)
    - [1.4.5. Giải pháp an toàn thông tin và bảo mật cơ sở dữ liệu](#145-giải-pháp-an-toàn-thông-tin-và-bảo-mật-cơ-sở-dữ-liệu)
    - [1.4.6. Bộ dữ liệu thử nghiệm và kiểm thử hệ thống (Dataset Seeding)](#146-bộ-dữ-liệu-thử-nghiệm-và-kiểm-thử-hệ-thống-dataset-seeding)
  - [1.5. Vai trò các thành viên](#15-vai-trò-các-thành-viên)
- [CHƯƠNG 2. TỔNG QUAN LÝ THUYẾT](#chương-2-tổng-quan-lý-thuyết)
  - [2.1. Tổng quan về widget (view) trong xây dựng ứng dụng Android](#21-tổng-quan-về-widget-view-trong-xây-dựng-ứng-dụng-android)
    - [2.1.1. Cấu trúc phân cấp View và ViewGroup (View Hierarchy)](#211-cấu-trúc-phân-cấp-view-và-viewgroup-view-hierarchy)
    - [2.1.2. Các nhóm Widget cơ bản và nâng cao trong Android](#212-các-nhóm-widget-cơ-bản-và-nâng-cao-trong-android)
    - [2.1.3. Khái niệm và nhu cầu xây dựng Custom Widget (Custom View)](#213-khái-niệm-và-nhu-cầu-xây-dựng-custom-widget-custom-view)
    - [2.1.4. Cơ chế kết xuất và vòng đời hiển thị của một View](#214-cơ-chế-kết-xuất-và-vòng-đời-hiển-thị-của-một-view)
    - [2.1.5. Bộ công cụ đồ họa cốt lõi: Canvas, Paint, RectF và hàm invalidate()](#215-bộ-công-cụ-đồ-họa-cốt-lõi-canvas-paint-rectf-và-hàm-invalidate)
  - [2.2. Các bước thiết kế - hiện thực widget trong xây dựng ứng dụng Android](#22-các-bước-thiết-kế---hiện-thực-widget-trong-xây-dựng-ứng-dụng-android)
    - [2.2.1. Quy trình 6 bước chuẩn phát triển Custom Widget](#221-quy-trình-6-bước-chuẩn-phát-triển-custom-widget)
    - [2.2.2. Minh chứng hiện thực 1: Biểu đồ hình tròn PieChartView](#222-minh-chứng-hiện-thực-1-biểu-đồ-hình-tròn-piechartview)
    - [2.2.3. Minh chứng hiện thực 2: Biểu đồ cột BarChartView](#223-minh-chứng-hiện-thực-2-biểu-đồ-cột-barchartview)
    - [2.2.4. Tối ưu hóa hiệu năng và quản lý bộ nhớ đồ họa](#224-tối-ưu-hóa-hiệu-năng-và-quản-lý-bộ-nhớ-đồ-họa)
- [CHƯƠNG 3. HIỆN THỰC CHỨC NĂNG CÁC MÀN HÌNH VÀ DEMO ỨNG DỤNG](#chương-3-hiện-thực-chức-năng-các-màn-hình-và-demo-ứng-dụng)
  - [3.1. Hiện thực chức năng các màn hình](#31-hiện-thực-chức-năng-các-màn-hình)
    - [3.1.1. Phân hệ Xác thực và Quản lý tài khoản](#311-phân-hệ-xác-thực-và-quản-lý-tài-khoản)
    - [3.1.2. Phân hệ Quản lý dành cho Chủ nhà trọ](#312-phân-hệ-quản-lý-dành-cho-chủ-nhà-trọ)
    - [3.1.3. Phân hệ dành cho Người thuê phòng trọ](#313-phân-hệ-dành-cho-người-thuê-phòng-trọ)
  - [3.2. Demo ứng dụng](#32-demo-ứng-dụng)
    - [3.2.1. Kịch bản 1: Quản trị phòng, thêm khách và lập hợp đồng thuê](#321-kịch-bản-1-quản-trị-phòng-thêm-khách-và-lập-hợp-đồng-thuê)
    - [3.2.2. Kịch bản 2: Ghi chỉ số điện nước định kỳ và phát hành hóa đơn](#322-kịch-bản-2-ghi-chỉ-số-điện-nước-định-kỳ-và-phát-hành-hóa-đơn)
    - [3.2.3. Kịch bản 3: Khách thuê tra cứu hóa đơn, xem hướng dẫn thanh toán và gửi phản ánh](#323-kịch-bản-3-khách-thuê-tra-cứu-hóa-đơn-xem-hướng-dẫn-thanh-toán-và-gửi-phản-ánh)
    - [3.2.4. Kịch bản 4: Chủ trọ điều phối xử lý sự cố và xác nhận thu tiền](#324-kịch-bản-4-chủ-trọ-điều-phối-xử-lý-sự-cố-và-xác-nhận-thu-tiền)
    - [3.2.5. Kịch bản 5: Báo cáo thống kê kinh doanh và tỷ lệ lấp đầy](#325-kịch-bản-5-báo-cáo-thống-kê-kinh-doanh-và-tỷ-lệ-lấp-đầy)
- [CHƯƠNG 4. KẾT LUẬN VÀ HƯỚNG PHÁT TRIỂN](#chương-4-kết-luận-và-hướng-phát-triển)
  - [4.1. Kết luận](#41-kết-luận)
    - [4.1.1. Các kết quả ứng dụng đã đạt được](#411-các-kết-quả-ứng-dụng-đã-đạt-được)
    - [4.1.2. Hạn chế hiện tại của ứng dụng](#412-hạn-chế-hiện-tại-của-ứng-dụng)
  - [4.2. Hướng phát triển](#42-hướng-phát-triển)
- [TÀI LIỆU THAM KHẢO](#tài-liệu-tham-khảo)

---

# DANH MỤC HÌNH VÀ VỊ TRÍ CHÈN ẢNH

- **Hình 1.1:** Sơ đồ tương tác hai chiều giữa các tác nhân hệ thống Roomzy
- **Hình 1.2:** Biểu đồ ca sử dụng tổng quát (Use Case Diagram)
- **Hình 1.3:** Sơ đồ luồng di chuyển giữa các màn hình (Screen Flow Diagram)
- **Hình 1.4:** Sơ đồ thực thể - mối quan hệ cơ sở dữ liệu (ERD Diagram)
- **Hình 2.1:** Cấu trúc phân cấp View và cơ chế kết xuất cây giao diện Android
- **Hình 2.2:** Vòng đời hiển thị của một Custom View trên nền tảng Android
- **Hình 2.3:** Bản vẽ tọa độ và nguyên lý tính góc quét của biểu đồ tròn PieChartView
- **Hình 2.4:** Bản vẽ cấu trúc hình học và khoảng cách cột của biểu đồ BarChartView
- **Hình 3.1:** Giao diện màn hình Đăng nhập (DangNhapActivity)
- **Hình 3.2:** Giao diện màn hình Đăng ký tài khoản Quản lý (DangKyActivity)
- **Hình 3.3:** Chuỗi màn hình Quên mật khẩu, Xác thực OTP và Đặt lại mật khẩu
- **Hình 3.4:** Giao diện màn hình Hồ sơ cá nhân và Đổi mật khẩu
- **Hình 3.5:** Bảng điều khiển Quản lý tổng quan (ManagerDashboardActivity)
- **Hình 3.6:** Danh sách phòng trọ và Màn hình Thêm/Sửa phòng trọ
- **Hình 3.7:** Giao diện Chi tiết phòng trọ với các trạng thái Trống và Đang thuê
- **Hình 3.8:** Danh bạ khách thuê và Màn hình cập nhật hồ sơ khách
- **Hình 3.9:** Danh mục hợp đồng và Màn hình Lập hợp đồng mới
- **Hình 3.10:** Màn hình Ghi chỉ số công tơ điện nước và tạo hóa đơn tháng
- **Hình 3.11:** Danh sách hóa đơn và Màn hình Chi tiết hóa đơn
- **Hình 3.12:** Giao diện Quản lý danh mục dịch vụ tiện ích
- **Hình 3.13:** Màn hình Tiếp nhận và Xử lý phản ánh kỹ thuật của chủ trọ
- **Hình 3.14:** Màn hình Báo cáo thống kê doanh thu và tỷ lệ lấp đầy
- **Hình 3.15:** Màn hình Trang chủ Người thuê trọ (NguoiThueTrangChuActivity)
- **Hình 3.16:** Màn hình Tra cứu hợp đồng thuê phòng của khách thuê
- **Hình 3.17:** Màn hình Hóa đơn người thuê và Hộp thoại Hướng dẫn chuyển khoản
- **Hình 3.18:** Màn hình Gửi phản ánh sự cố kèm bộ chọn phòng linh hoạt
- **Hình 3.19:** Màn hình Tra cứu biểu giá dịch vụ và phím tắt liên hệ chủ trọ
- **Hình 3.20:** Kịch bản demo 1 - Tạo phòng, tiếp nhận khách và ký hợp đồng
- **Hình 3.21:** Kịch bản demo 2 - Chốt số điện nước và phát hành hóa đơn
- **Hình 3.22:** Kịch bản demo 3 - Khách thuê tra cứu chi phí và gửi báo hỏng
- **Hình 3.23:** Kịch bản demo 4 - Chủ trọ cập nhật sửa chữa và xác nhận thu tiền
- **Hình 3.24:** Kịch bản demo 5 - Trực quan hóa dữ liệu thống kê trên thiết bị

---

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

> [!NOTE]
> **[CHÈN HÌNH 1.1: SƠ ĐỒ TÁC NHÂN HỆ THỐNG VÀO ĐÂY]**

```mermaid
flowchart LR
    NT["NGƯỜI THUÊ (Khách trọ)<br>• Đăng nhập tài khoản được cấp<br>• Tra cứu hợp đồng thuê phòng<br>• Kiểm tra chi tiết hóa đơn tháng<br>• Theo dõi chỉ số điện nước<br>• Gửi phản ánh sự cố kỹ thuật"]
    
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

> [!NOTE]
> **[CHÈN HÌNH 1.2: BIỂU ĐỒ USE CASE TỔNG QUÁT VÀO ĐÂY]**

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

### 1.3.1. Danh sách các màn hình ứng dụng dự kiến
Giao diện người dùng của Roomzy được xây dựng theo chuẩn Material Design 3 trên Android, được tổ chức thành ba phân hệ màn hình tương ứng với từng nhóm nghiệp vụ:

1. **Phân hệ Xác thực và Quản lý tài khoản (7 Activities):**
   - **`DangNhapActivity` (Màn hình Đăng nhập):** Tiếp nhận thông tin đăng nhập (tên đăng nhập hoặc số điện thoại kèm mật khẩu), thực hiện kiểm tra băm BCrypt và điều hướng người dùng tới Bảng điều khiển quản lý hoặc Trang chủ người thuê.
   - **`DangKyActivity` (Màn hình Đăng ký):** Cho phép chủ cơ sở tạo tài khoản quản lý mới với đầy đủ thông tin cá nhân và số điện thoại.
   - **`QuenMatKhauActivity` (Màn hình Quên mật khẩu):** Tiếp nhận số điện thoại hoặc email đã đăng ký để khởi tạo mã xác thực OTP 6 số.
   - **`XacThucOtpActivity` (Màn hình Xác thực OTP):** Kiểm tra tính hợp lệ và thời hạn hiệu lực của mã xác thực OTP (thời hạn 5 phút).
   - **`DatLaiMatKhauActivity` (Màn hình Đặt lại mật khẩu):** Cho phép thiết lập mật khẩu mới sau khi xác thực OTP thành công.
   - **`DoiMatKhauActivity` (Màn hình Đổi mật khẩu):** Cho phép người dùng chủ động cập nhật mật khẩu định kỳ sau khi đăng nhập.
   - **`HoSoCaNhanActivity` (Màn hình Hồ sơ cá nhân):** Hiển thị và cập nhật thông tin cá nhân của người dùng, tự động đồng bộ sang bảng khách thuê nếu là người thuê.

2. **Phân hệ chức năng dành cho Quản lý (15 Activities):**
   - **`ManagerDashboardActivity` (Bảng điều khiển Quản lý):** Trung tâm tổng hợp số liệu vận hành khu trọ: tổng số phòng, số phòng trống, số phòng đang thuê, số hóa đơn chưa thanh toán, các phản ánh sự cố đang chờ xử lý, tích hợp biểu đồ tròn tỷ lệ lấp đầy phòng và biểu đồ cột doanh thu 6 tháng.
   - **`DanhSachPhongActivity` (Danh sách phòng trọ):** Hiển thị danh mục toàn bộ phòng trọ kèm huy hiệu trạng thái (Trống, Đang thuê, Sửa chữa) cùng thanh lọc theo trạng thái và tìm kiếm phòng.
   - **`ChiTietPhongActivity` (Chi tiết phòng trọ):** Cung cấp thông số cấu hình phòng, giá thuê gốc, hợp đồng hiện hành và thông tin khách thuê đại diện.
   - **`ThemSuaPhongActivity` (Thêm / Sửa phòng trọ):** Biểu mẫu tạo mới hoặc cập nhật thông số phòng (số phòng, giá thuê gốc, diện tích, sức chứa tối đa, ghi chú nội thất).
   - **`DanhSachKhachThueActivity` (Danh sách khách thuê):** Danh bạ quản lý hồ sơ nhân thân khách thuê, hỗ trợ tìm kiếm nhanh theo họ tên, số điện thoại hoặc số CCCD.
   - **`ThemSuaKhachThueActivity` (Thêm / Sửa khách thuê):** Biểu mẫu tiếp nhận và chỉnh sửa thông tin nhân thân khách thuê (họ tên, số điện thoại, số CCCD 12 số, quê quán, ngày sinh).
   - **`DanhSachHopDongActivity` (Danh sách hợp đồng):** Theo dõi danh sách hợp đồng cho thuê, phân loại hợp đồng đang có hiệu lực, sắp hết hạn trong 30 ngày và hợp đồng đã thanh lý.
   - **`LapHopDongActivity` (Lập hợp đồng mới):** Biểu mẫu thiết lập hợp đồng thuê: chọn phòng còn trống, chọn khách thuê đại diện, ấn định ngày bắt đầu, ngày kết thúc, tiền đặt cọc và chu kỳ đóng tiền.
   - **`GhiChiSoDienNuocActivity` (Ghi chỉ số điện nước & Tạo hóa đơn):** Giao diện ghi nhận chỉ số công tơ điện nước định kỳ của từng phòng, tự động tải chỉ số cũ từ tháng trước, kiểm tra chỉ số mới bắt buộc lớn hơn hoặc bằng chỉ số cũ và khởi tạo hóa đơn tháng kèm bảng kê chi tiết dịch vụ.
   - **`DanhSachHoaDonActivity` (Danh sách hóa đơn):** Danh mục hóa đơn theo từng tháng, lọc theo trạng thái Chưa thu hoặc Đã thu.
   - **`ChiTietHoaDonActivity` (Chi tiết hóa đơn):** Bảng kê chi tiết từng khoản thu cấu thành hóa đơn (tiền phòng, tiền điện, tiền nước, wifi, rác), hỗ trợ xác nhận thu tiền đối với chủ trọ và chia sẻ thông tin thanh toán.
   - **`QuanLyDichVuActivity` (Quản lý dịch vụ tiện ích):** Cấu hình danh mục dịch vụ (điện, nước, internet, rác, giữ xe), thiết lập đơn giá, đơn vị tính và cờ dịch vụ tính theo đồng hồ.
   - **`QuanLyTaiKhoanNguoiThueActivity` (Quản lý tài khoản khách thuê):** Cấp tài khoản đăng nhập cho người thuê phòng và quản lý trạng thái kích hoạt/khóa tài khoản.
   - **`XuLyPhanHoiActivity` (Xử lý phản ánh kỹ thuật):** Tiếp nhận danh sách phiếu báo hỏng cơ sở vật chất từ người thuê và cập nhật tiến độ xử lý (Chờ xử lý, Đang sửa, Hoàn tất).
   - **`ThongKeBaoCaoActivity` (Báo cáo thống kê):** Tổng hợp doanh thu thực tế, doanh thu chờ thu, tiền cọc bảo đảm, hợp đồng sắp hết hạn và tỷ lệ lấp đầy phòng trọ theo chu kỳ tháng.

3. **Phân hệ chức năng dành cho Người thuê (5 Activities):**
   - **`NguoiThueTrangChuActivity` (Trang chủ người thuê):** Trang tổng quan hiển thị thông tin phòng đang cư trú, hợp đồng hiện tại, tình trạng hóa đơn tháng mới nhất kèm nút xem chi tiết và phản ánh gần nhất.
   - **`NguoiThueHopDongActivity` (Tra cứu hợp đồng):** Xem chi tiết điều khoản hợp đồng thuê phòng số hóa đã ký kết với ban quản lý.
   - **`NguoiThueHoaDonActivity` (Tra cứu hóa đơn):** Xem bảng kê chi tiết tiền phòng, sản lượng điện nước tiêu thụ và các khoản phí dịch vụ theo từng tháng.
   - **`NguoiThueDichVuActivity` (Tra cứu dịch vụ & Liên hệ):** Xem biểu giá các dịch vụ đang áp dụng tại khu trọ và thông tin liên hệ trực tiếp với chủ trọ qua cuộc gọi/SMS.
   - **`GuiPhanHoiActivity` (Gửi phản ánh sự cố):** Biểu mẫu báo hỏng thiết bị với bộ chọn phòng linh hoạt, hỗ trợ gắn tag nhanh (Điện, Nước, Điều hòa, Wifi, Cửa) và theo dõi lịch sử phản ánh.

### 1.3.2. Sơ đồ liên kết các màn hình (Screen Flow Diagram)

> [!NOTE]
> **[CHÈN HÌNH 1.3: SƠ ĐỒ LIÊN KẾT CÁC MÀN HÌNH VÀO ĐÂY]**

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
    TenHome --> TenInvoice["NguoiThueHoaDonActivity<br>(Lịch sử hóa đơn)"]
    TenInvoice --> InvoiceDetailTenant["ChiTietHoaDonActivity<br>(Bảng kê & Hướng dẫn CK)"]
    TenHome --> TenServices["NguoiThueDichVuActivity<br>(Biểu giá & Liên hệ)"]
    TenHome --> SendFeedback["GuiPhanHoiActivity<br>(Báo hỏng sự cố)"]
    TenHome --> ProfileTenant["HoSoCaNhanActivity<br>(Hồ sơ & Đổi mật khẩu)"]

    %% Phân nhánh 2: Quản lý nhà trọ (Manager)
    Login ==>|Vai trò: QUANLY| MngHome["ManagerDashboardActivity<br>(Bảng điều khiển quản lý)"]
    MngHome --> RoomList["DanhSachPhongActivity<br>(Danh mục phòng)"]
    RoomList --> RoomDetail["ChiTietPhongActivity<br>(Chi tiết phòng)"]
    RoomList --> RoomEdit["ThemSuaPhongActivity<br>(Thêm/Sửa phòng)"]
    
    MngHome --> TenantList["DanhSachKhachThueActivity<br>(Danh bạ khách thuê)"]
    TenantList --> TenantEdit["ThemSuaKhachThueActivity<br>(Thêm/Sửa khách thuê)"]
    MngHome --> TenantAccounts["QuanLyTaiKhoanNguoiThueActivity<br>(Cấp tài khoản khách)"]
    
    MngHome --> ContractList["DanhSachHopDongActivity<br>(Quản lý hợp đồng)"]
    ContractList --> CreateContract["LapHopDongActivity<br>(Lập hợp đồng mới)"]
    
    MngHome --> MeterInput["GhiChiSoDienNuocActivity<br>(Chốt số điện nước)"]
    MeterInput --> InvoiceDetailDirect["ChiTietHoaDonActivity<br>(Hóa đơn vừa tạo)"]
    
    MngHome --> InvoiceList["DanhSachHoaDonActivity<br>(Quản lý hóa đơn)"]
    InvoiceList --> InvoiceDetail["ChiTietHoaDonActivity<br>(Chi tiết hóa đơn)"]
    
    MngHome --> ServiceMng["QuanLyDichVuActivity<br>(Cấu hình biểu giá dịch vụ)"]
    MngHome --> FeedbackMng["XuLyPhanHoiActivity<br>(Xử lý phản ánh)"]
    MngHome --> ReportStat["ThongKeBaoCaoActivity<br>(Báo cáo doanh thu & công suất)"]
    MngHome --> ProfileMng["HoSoCaNhanActivity<br>(Hồ sơ & Đổi mật khẩu)"]

    classDef mainStyle fill:#e1f5fe,stroke:#0288d1,stroke-width:2px,color:#01579b
    classDef authStyle fill:#fffde7,stroke:#fbc02d,stroke-width:1.5px,color:#5d4037
    classDef tntStyle fill:#fff3e0,stroke:#fb8c00,stroke-width:1.5px,color:#bf360c
    classDef mngStyle fill:#e8f5e9,stroke:#43a047,stroke-width:1.5px,color:#1b5e20

    class Start,Login mainStyle
    class Register,ForgotPass,VerifyOtp,ResetPass,ProfileTenant,ProfileMng authStyle
    class TenHome,TenContract,TenInvoice,InvoiceDetailTenant,TenServices,SendFeedback tntStyle
    class MngHome,RoomList,RoomDetail,RoomEdit,TenantList,TenantEdit,TenantAccounts,ContractList,CreateContract,MeterInput,InvoiceDetailDirect,InvoiceList,InvoiceDetail,ServiceMng,FeedbackMng,ReportStat mngStyle
```

---

## 1.4. Cơ sở dữ liệu của ứng dụng

Cơ sở dữ liệu của ứng dụng được xây dựng trên hệ quản trị cơ sở dữ liệu quan hệ nhúng **SQLite** có sẵn trong Android SDK, được quản lý thông qua lớp `DBHelper` (kế thừa từ `SQLiteOpenHelper`). Hệ thống áp dụng phiên bản cơ sở dữ liệu `DATABASE_VERSION = 6` với 8 bảng dữ liệu quan hệ được chuẩn hóa đạt **Dạng chuẩn 3 (3NF)** nhằm loại bỏ dư thừa thông tin, duy trì tính toàn vẹn tham chiếu và tối ưu hóa hiệu năng truy vấn trên thiết bị di động.

### 1.4.1. Sơ đồ thực thể - mối quan hệ (ERD Diagram)

> [!NOTE]
> **[CHÈN HÌNH 1.4: SƠ ĐỒ THỰC THỂ - MỐI QUAN HỆ (ERD DIAGRAM) VÀO ĐÂY]**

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
Mã nguồn ứng dụng bao gồm **57 lớp Java** được tổ chức theo cấu trúc phân tầng rõ ràng (Modular Package Layout):
1. **Lớp khởi tạo gốc (`com.rbys.roomzy` - 1 Class):**
   - `MainActivity`: Màn hình khởi tạo ứng dụng, đóng vai trò điều phối định tuyến ban đầu.
2. **Gói mô hình thực thể (`com.rbys.roomzy.model` - 8 POJO Models):**
   - Định nghĩa các lớp thực thể: `TaiKhoan`, `PhongTro`, `KhachThue`, `HopDong`, `DichVu`, `HoaDon`, `ChiTietHoaDon`, `PhanHoi`.
   - Các lớp hiện thực giao diện `Serializable`, hỗ trợ truyền/nhận đối tượng nguyên vẹn giữa các `Activity` thông qua `Intent` và `Bundle`.
3. **Gói truy xuất dữ liệu (`com.rbys.roomzy.data` - 9 Classes):**
   - `DBHelper`: Kế thừa `SQLiteOpenHelper`, quản lý vòng đời tạo bảng, nâng cấp phiên bản (`DATABASE_VERSION = 6`) và bật ràng buộc khóa ngoại `PRAGMA foreign_keys=ON;`.
   - `DatabaseSeeder`: Cung cấp hàm `seedIfEmpty()`, tự động nạp dữ liệu khởi tạo phong phú và tối ưu băm mật khẩu một lần.
   - Các lớp nguồn dữ liệu chuyên trách (`*DataSource`): `TaiKhoanDataSource`, `PhongTroDataSource`, `KhachThueDataSource`, `HopDongDataSource`, `DichVuDataSource`, `HoaDonDataSource`, `PhanHoiDataSource`. Đảm bảo đóng mở kết nối rõ ràng (`open()`, `close()`), thao tác với `ContentValues`, `Cursor` theo các phương thức CRUD an toàn.
4. **Gói giao diện (`com.rbys.roomzy.ui` - 28 Classes):**
   - `BaseActivity`: Lớp nền trừu tượng quản lý trạng thái chung, xử lý tràn viền Window Insets cho các thiết bị đời mới.
   - `ui.auth` (7 Activities): Phân hệ xác thực, đăng nhập, đăng ký, OTP và hồ sơ cá nhân.
   - `ui.manager` (15 Activities): Phân hệ nghiệp vụ dành cho chủ nhà trọ.
   - `ui.tenant` (5 Activities): Phân hệ nghiệp vụ dành cho người thuê trọ.
5. **Gói bộ tiếp hợp danh sách (`com.rbys.roomzy.adapter` - 6 Adapters):**
   - Quản lý hiển thị `RecyclerView`: `PhongTroAdapter`, `KhachThueAdapter`, `HopDongAdapter`, `HoaDonAdapter`, `PhanHoiAdapter`, `DichVuAdapter`.
6. **Gói tiện ích (`com.rbys.roomzy.util` - 5 Classes):**
   - `SessionManager`: Quản lý phiên làm việc của người dùng bằng `SharedPreferences`.
   - `AppFormatUtils`: Chuẩn hóa hiển thị tiền tệ VNĐ (dấu chấm `.`), ngày tháng `dd/MM/yyyy`, giờ `HH:mm dd/MM/yyyy`, kỳ cước `Tháng MM/yyyy` và chuyển đổi ISO.
   - `PieChartView`: Custom Widget vẽ biểu đồ tròn/donut thống kê tỷ lệ lấp đầy phòng và doanh thu.
   - `BarChartView`: Custom Widget vẽ biểu đồ cột doanh thu 6 tháng gần nhất.
   - `EmailHelper`: Tiện ích gửi mã OTP xác thực qua email nền tảng JavaMail.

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
   - Kiểm tra định dạng số điện thoại (10 chữ số bắt đầu bằng số 0), số CCCD (12 chữ số) và độ mạnh mật khẩu ngay tại tầng giao diện trước khi lưu vào cơ sở dữ liệu.

### 1.4.6. Bộ dữ liệu thử nghiệm và kiểm thử hệ thống (Dataset Seeding)
Để phục vụ công tác kiểm thử toàn diện các chức năng ứng dụng, lớp `DatabaseSeeder.java` tích hợp bộ dữ liệu thực tế:
1. **Dữ liệu tài khoản & khách thuê:**
   - 2 tài khoản Quản lý: `chutro1` (Huỳnh Đăng Khoa - SĐT `0373819370`, email `dangkhoaforhost@gmail.com`) và `chutro2` (Đỗ Tuấn Kiệt - SĐT `0819450339`, email `kietdt3@gmail.com`).
   - 60 tài khoản Người thuê: Gồm tài khoản mặc định `khach1` (Trần Thị Thuê Phòng) và 59 tài khoản `khach2` đến `khach60` tương ứng với sinh viên trong danh sách lớp học phần. Mật khẩu đồng bộ cho toàn bộ tài khoản thử nghiệm là `Password123@`.
   - Mỗi khách thuê đều sở hữu mã định danh CCCD 12 số duy nhất, quê quán tại các tỉnh thành thực tế và ngày sinh hợp lệ.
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
| **1** | **2324802010254** | **Huỳnh Đăng Khoa** | **Leader**<br>**Database Developer**<br>**Android Developer** | - Chịu trách nhiệm điều phối tiến độ, phân chia nhiệm vụ cho các thành viên trong nhóm.<br>- Khảo sát yêu cầu nghiệp vụ và thiết kế mô hình cơ sở dữ liệu quan hệ SQLite chuẩn 3NF.<br>- Thiết lập kiến trúc an toàn thông tin: Băm mật khẩu BCrypt, phòng chống SQL Injection, phân quyền RBAC và kiểm soát dữ liệu theo tài khoản quản lý (`id_quan_ly`).<br>- Xây dựng các lớp khởi tạo CSDL (`DBHelper` v6) và các lớp nguồn dữ liệu (`*DataSource`).<br>- Hiện thực lập trình các màn hình: Bảng điều khiển Quản lý, Quản lý danh mục phòng trọ, Ghi nhận chỉ số điện nước, Khởi tạo và quản lý hóa đơn tháng, Báo cáo thống kê, Chuẩn hóa hiển thị tiền tệ/ngày tháng Việt Nam.<br>- Quản lý kho mã nguồn dự án trên GitHub và thực hiện tích hợp mã nguồn. |
| **2** | **2324802010265** | **Đỗ Tuấn Kiệt** | **Reporter**<br>**Presenter**<br>**Android Developer** | - Khảo sát thực tế nghiệp vụ, xây dựng hệ thống ca sử dụng (Use Case UML) và làm rõ các mối quan hệ `<<include>>`, `<<extend>>`.<br>- Thiết kế layout giao diện người dùng (XML) theo quy chuẩn Material Design 3 trên Android Studio.<br>- Hiện thực lập trình phân hệ Xác thực & Bảo mật: Màn hình Đăng nhập, Đăng ký, Quên mật khẩu, Xác thực OTP, Đặt lại mật khẩu, Đổi mật khẩu và Quản lý hồ sơ cá nhân.<br>- Hiện thực các màn hình: Quản lý khách thuê, Quản lý hợp đồng, Phản ánh sự cố kỹ thuật và các màn hình phân hệ Người thuê trọ.<br>- Soạn thảo toàn văn tài liệu báo cáo Đồ án môn học theo đúng mẫu quy định của nhà trường.<br>- Thiết kế slide thuyết trình và chuẩn bị kịch bản demo ứng dụng trong buổi báo cáo bảo vệ đồ án. |

---

# CHƯƠNG 2. TỔNG QUAN LÝ THUYẾT

## 2.1. Tổng quan về widget (view) trong xây dựng ứng dụng Android

### 2.1.1. Cấu trúc phân cấp View và ViewGroup (View Hierarchy)
Trong kiến trúc giao diện của hệ điều hành Android, mọi thành phần tương tác hiển thị trên màn hình đều xuất phát từ lớp cơ sở `android.view.View`. Lớp `View` đại diện cho một khối hình chữ nhật trên màn hình, chịu trách nhiệm xử lý việc vẽ hình học và lắng nghe các sự kiện chạm (touch events) từ người dùng. 

Để tổ chức các thành phần đơn lẻ thành một bố cục giao diện hoàn chỉnh, Android cung cấp lớp trừu tượng `android.view.ViewGroup` (kế thừa từ `View`). `ViewGroup` đóng vai trò là một container vô hình chứa tập hợp các `View` con hoặc các `ViewGroup` khác, tạo thành một cấu trúc cây phân cấp giao diện (View Hierarchy). Khi một màn hình Activity được kích hoạt, hệ điều hành sẽ duyệt cây View này theo chiều sâu để đo đạc kích thước và hiển thị tuần tự.

Trong dự án Roomzy, các ViewGroup được ứng dụng linh hoạt theo mục đích:
- `CoordinatorLayout` và `DrawerLayout`: Đóng vai trò lớp gốc (root layout) cho các màn hình điều hướng phức tạp như Bảng điều khiển quản lý, cho phép điều khiển menu trượt bên hông (Navigation Drawer) và thanh công cụ cuộn mượt mà.
- `LinearLayout` và `ConstraintLayout`: Được dùng để định vị các phần tử nhập liệu, các khối thẻ thông tin và căn chỉnh tỷ lệ đáp ứng (responsive) trên nhiều kích cỡ màn hình di động khác nhau.

> [!NOTE]
> **[CHÈN HÌNH 2.1: CẤU TRÚC PHÂN CẤP VIEW VÀ CƠ CHẾ KẾT XUẤT CÂY GIAO DIỆN ANDROID VÀO ĐÂY]**

### 2.1.2. Các nhóm Widget cơ bản và nâng cao trong Android
Hệ sinh thái Android cung cấp sẵn một thư viện phong phú các thành phần giao diện (Widget) được tối ưu hóa theo quy chuẩn Material Design 3:
1. **Nhóm hiển thị và tiếp nhận dữ liệu văn bản:**
   - `TextView`: Thành phần hiển thị văn bản tĩnh hoặc động, hỗ trợ định dạng kích thước (sp), màu sắc và kiểu chữ.
   - `TextInputLayout` kết hợp `TextInputEditText`: Cung cấp biểu mẫu nhập liệu hiện đại với nhãn nổi (floating label), biểu tượng đầu/cuối ô nhập liệu và hiển thị thông báo lỗi trực quan ngay dưới trường dữ liệu, giúp người dùng nhận biết ngay khi nhập sai định dạng số điện thoại, CCCD hoặc để trống trường bắt buộc.
2. **Nhóm điều khiển tương tác và điều hướng:**
   - `MaterialButton`: Nút bấm có hiệu ứng phản hồi xúc giác (ripple effect), hỗ trợ bo góc, phủ màu nền nhấn (primary) hoặc nút viền mảnh (outlined).
   - `BottomNavigationView`: Thanh điều hướng cố định tại đáy màn hình, giúp người dùng chuyển đổi nhanh giữa các phân hệ cốt lõi bằng một ngón tay cái mà không phải mở menu phức tạp.
3. **Nhóm trình diễn danh sách tối ưu bộ nhớ:**
   - `RecyclerView`: Thành phần danh sách nâng cao thay thế hoàn toàn `ListView` truyền thống. Bằng cơ chế tiếp hợp (Adapter) và tái sử dụng ô nhớ (`ViewHolder`), `RecyclerView` chỉ cấp phát bộ nhớ cho các phần tử đang thực sự hiển thị trên khung nhìn màn hình, giải phóng tài nguyên khi lướt danh sách dài gồm hàng trăm khách thuê hoặc hàng chục hợp đồng mà không gây tràn bộ nhớ (OutOfMemory).

### 2.1.3. Khái niệm và nhu cầu xây dựng Custom Widget (Custom View)
Mặc dù thư viện chuẩn của Android đã cung cấp đầy đủ các thành phần điều khiển thông dụng, nhưng đối với các bài toán quản lý tài chính và giám sát vận hành nhà trọ, việc chỉ hiển thị các con số đơn thuần trong `TextView` sẽ gây khó khăn cho chủ trọ trong việc nắm bắt nhanh bức tranh kinh doanh. 

Chủ cơ sở lưu trú cần nhìn thấy trực quan:
- Tỷ lệ phòng đang cho thuê so với phòng trống trong tổng số 20 đến 40 phòng để điều chỉnh giá thuê kịp thời.
- Cơ cấu nguồn thu giữa số tiền đã thực thu so với số tiền còn nợ đọng trong tháng.
- Diễn biến doanh thu qua các chu kỳ tháng liên tiếp để đánh giá hiệu quả sinh lời.

Nếu tích hợp các thư viện biểu đồ bên thứ ba (như MPAndroidChart), dự án sẽ phải tăng dung lượng file APK thêm từ 3MB đến 5MB, đồng thời tiềm ẩn rủi ro xung đột phiên bản phụ thuộc khi nâng cấp SDK. Do đó, việc tự phát triển các **Custom Widget** chuyên trách như `PieChartView` (biểu đồ tròn/donut) và `BarChartView` (biểu đồ cột) là giải pháp kỹ thuật tối ưu: vừa độc lập, siêu nhẹ (dung lượng mã nguồn chưa đến 10KB), vừa kiểm soát tuyệt đối từng đường nét đồ họa hiển thị.

### 2.1.4. Cơ chế kết xuất và vòng đời hiển thị của một View
Khi hệ thống Android dựng một View lên màn hình, View đó phải trải qua một chu trình 3 bước tuần tự trong vòng đời kết xuất (Rendering Pipeline):

```mermaid
flowchart TD
    Init["Khởi tạo View<br>(Constructors: Context, AttributeSet)"] --> Measure["1. onMeasure(widthMeasureSpec, heightMeasureSpec)<br>Đo đạc và xác định kích thước chiều rộng, chiều cao"]
    Measure --> Layout["2. onLayout(changed, left, top, right, bottom)<br>Định vị tọa độ các phần tử con trong không gian bao ngoài"]
    Layout --> Draw["3. onDraw(Canvas canvas)<br>Kết xuất trực tiếp các khối đồ họa hình học lên màn hình"]
    Draw --> WaitData{"Dữ liệu thay đổi?<br>(Gọi setData / notify)"}
    WaitData -- "Có" --> Invalidate["Gọi invalidate()<br>Yêu cầu hệ điều hành lập lịch vẽ lại"]
    Invalidate --> Draw
    WaitData -- "Không" --> Sleep["View ở trạng thái hiển thị ổn định"]

    classDef proc fill:#e3f2fd,stroke:#1565c0,stroke-width:1.5px,color:#0d47a1
    classDef dec fill:#fffde7,stroke:#fbc02d,stroke-width:1.5px,color:#5d4037
    classDef endStyle fill:#e8f5e9,stroke:#2e7d32,stroke-width:1.5px,color:#1b5e20

    class Init,Measure,Layout,Draw,Invalidate proc
    class WaitData dec
    class Sleep endStyle
```

> [!NOTE]
> **[CHÈN HÌNH 2.2: VÒNG ĐỜI HIỂN THỊ CỦA MỘT CUSTOM VIEW TRÊN NỀN TẢNG ANDROID VÀO ĐÂY]**

1. **Giai đoạn đo đạc (`onMeasure`):** Hệ thống gửi thông điệp yêu cầu View tự xác định kích thước mong muốn dựa trên các ràng buộc từ ViewGroup cha (`MeasureSpec.EXACTLY`, `MeasureSpec.AT_MOST`). View hoàn tất đo đạc bằng lệnh `setMeasuredDimension()`.
2. **Giai đoạn bố trí (`onLayout`):** Đối với các container ViewGroup, giai đoạn này sẽ tính toán tọa độ tương đối (trái, trên, phải, dưới) của từng phần tử con. Với View đơn lẻ, hệ thống gán vùng vẽ chữ nhật chính thức.
3. **Giai đoạn vẽ (`onDraw`):** Phương thức quan trọng nhất nơi lập trình viên can thiệp vào đồ họa. Tham số `Canvas` được truyền vào làm bề mặt vẽ để kết xuất các cung tròn, đoạn thẳng, khối chữ nhật và văn bản.

### 2.1.5. Bộ công cụ đồ họa cốt lõi: Canvas, Paint, RectF và hàm invalidate()
Để hiện thực các biểu đồ thống kê trong Roomzy, nhóm tác giả vận dụng các lớp đồ họa 2D tiêu chuẩn của Android:
- **`Canvas` (Khung vẽ):** Đóng vai trò là bề mặt 2 chiều nhận các lệnh vẽ cơ bản như `drawCircle()` (vẽ đường tròn), `drawArc()` (vẽ cung góc phần tư), `drawRoundRect()` (vẽ hình chữ nhật bo góc), `drawText()` (vẽ chuỗi ký tự).
- **`Paint` (Bút vẽ):** Lưu trữ các thông số cấu hình về cách thức hiển thị của nét vẽ, bao gồm mã màu RGB/HEX, kiểu tô màu (`Style.FILL` phủ kín bề mặt hoặc `Style.STROKE` vẽ viền rỗng), độ dày nét vẽ (`strokeWidth`), kích cỡ chữ (`textSize`) và cờ khử răng cưa (`Paint.ANTI_ALIAS_FLAG`) giúp các đường cong biểu đồ luôn mịn màng, sắc nét.
- **`RectF` (Hộp chữ nhật tọa độ thực):** Định nghĩa khung bao ngoài bằng 4 tọa độ số thực float (`left`, `top`, `right`, `bottom`), là tham số nền tảng để `Canvas` xác định tâm quay và bán kính khi vẽ các cung tròn hình quạt.
- **Hàm `invalidate()`:** Khi Activity nạp dữ liệu mới từ CSDL SQLite vào Custom View (ví dụ số phòng trống thay đổi từ 5 về 4), việc gọi `invalidate()` sẽ kích hoạt hệ thống Android lập lịch gọi lại phương thức `onDraw()` ở khung hình tiếp theo, cập nhật biểu đồ ngay tức thì mà không cần khởi động lại Activity.

---

## 2.2. Các bước thiết kế - hiện thực widget trong xây dựng ứng dụng Android

### 2.2.1. Quy trình 6 bước chuẩn phát triển Custom Widget
Quá trình xây dựng một thành phần giao diện tùy biến chất lượng cao được chuẩn hóa qua 6 bước chặt chẽ:
1. **Bước 1: Phân tích mục tiêu nghiệp vụ và cấu trúc dữ liệu hiển thị:** Xác định rõ thông tin cần trực quan hóa; thiết kế các lớp chứa dữ liệu hạt nhân (Inner Data Classes) đại diện cho từng lát cắt hoặc từng cột biểu đồ.
2. **Bước 2: Xây dựng lớp kế thừa và khai báo Constructors:** Tạo lớp Java kế thừa từ `android.view.View`, hiện thực đầy đủ các constructor nhận `Context` và `AttributeSet` để có thể nhúng trực tiếp qua tệp XML layout hoặc khởi tạo bằng mã Java.
3. **Bước 3: Khởi tạo và thiết lập thuộc tính các công cụ đồ họa (`Paint`):** Khởi tạo trước toàn bộ đối tượng `Paint` trong hàm cấu hình riêng để tái sử dụng xuyên suốt, tuyệt đối tránh khởi tạo đối tượng mới bên trong phương thức vẽ để không gây nghẽn bộ nhớ.
4. **Bước 4: Tính toán tọa độ không gian và lập trình thuật toán vẽ (`onDraw`):** Tính toán bán kính, tỷ lệ phần trăm tương đối dựa trên chiều rộng và chiều cao thực tế của khung nhìn (`getWidth()`, `getHeight()`), thực thi các câu lệnh vẽ tương ứng trên `Canvas`.
5. **Bước 5: Xây dựng API tiếp nhận dữ liệu và cơ chế tự động làm mới (`invalidate`):** Viết các phương thức tiếp nhận danh sách dữ liệu đầu vào (`setData()`), xử lý trường hợp dữ liệu rỗng và gọi `invalidate()` để kích hoạt vẽ lại.
6. **Bước 6: Nhúng Widget vào Layout XML và kết nối điều khiển trong Activity:** Khai báo thẻ Widget trong file XML giao diện với đầy đủ định danh gói `com.rbys.roomzy.util.*`, ánh xạ và truyền dữ liệu từ tầng logic của Activity.

### 2.2.2. Minh chứng hiện thực 1: Biểu đồ hình tròn PieChartView
Trong dự án Roomzy, lớp `PieChartView` được xây dựng để phục vụ hiển thị tỷ lệ lấp đầy phòng trọ tại Bảng điều khiển quản lý và cơ cấu doanh thu Đã thu/Chưa thu tại màn hình Báo cáo thống kê:

> [!NOTE]
> **[CHÈN HÌNH 2.3: BẢN VẼ TỌA ĐỘ VÀ NGUYÊN LÝ TÍNH GÓC QUÉT CỦA BIỂU ĐỒ TRÒN PIECHARTVIEW VÀO ĐÂY]**

- **Cấu trúc dữ liệu:** Định nghĩa lớp tĩnh `Slice` và `PieSlice` lưu trữ nhãn (`label`), giá trị số thực (`value`) và màu sắc đại diện (`color`).
- **Thuật toán tính góc quét:**
  - Tổng hợp giá trị của tất cả lát cắt: $\text{Total} = \sum \text{value}_i$.
  - Góc quét của lát cắt thứ $i$: $\text{SweepAngle}_i = \left(\frac{\text{value}_i}{\text{Total}}\right) \times 360^\circ$.
  - Góc bắt đầu vẽ được đặt tại đỉnh trên cùng: $\text{StartAngle} = -90^\circ$. Sau mỗi lát cắt được vẽ, góc bắt đầu của lát kế tiếp tăng thêm đúng bằng góc vừa quét: $\text{StartAngle}_{i+1} = \text{StartAngle}_i + \text{SweepAngle}_i$.
- **Tạo hình Donut Chart và chữ trung tâm:** Sau khi vẽ xong các cung tròn bằng `canvas.drawArc()`, hệ thống vẽ thêm một hình tròn màu trắng có bán kính bằng 58% bán kính ngoài ở chính giữa tâm (`canvas.drawCircle()`). Vùng lõi trắng này được tận dụng để vẽ văn bản phần trăm chính (ví dụ "65%") và tiêu đề phụ ("Lấp đầy") bằng `canvas.drawText()`.

### 2.2.3. Minh chứng hiện thực 2: Biểu đồ cột BarChartView
Biểu đồ cột `BarChartView` được thiết kế để trực quan hóa lịch sử doanh thu 6 tháng gần nhất tại `ManagerDashboardActivity`:

> [!NOTE]
> **[CHÈN HÌNH 2.4: BẢN VẼ CẤU TRÚC HÌNH HỌC VÀ KHOẢNG CÁCH CỘT CỦA BIỂU ĐỒ BARCHARTVIEW VÀO ĐÂY]**

- **Cấu trúc dữ liệu:** Lớp tĩnh `BarItem` chứa nhãn tháng (`label`: "T5", "T6", ...), giá trị doanh thu (`value`) và cờ đánh dấu tháng hiện tại (`isHighlighted`).
- **Thuật toán tỷ lệ cột:**
  - Tìm giá trị doanh thu cao nhất trong 6 tháng: $\text{MaxVal} = \max(\text{value}_k)$.
  - Chiều cao cột tháng thứ $i$: $\text{BarHeight}_i = \frac{\text{value}_i}{\text{MaxVal}} \times \text{ChartHeight}$.
- **Tạo hình thẩm mỹ:** Cột biểu đồ được bo tròn hai đầu bằng hàm `canvas.drawRoundRect()` với bán kính bo tròn bằng một nửa chiều rộng cột. Cột của tháng hiện tại được vẽ bằng màu xanh đậm nổi bật (`#2563EB`), trong khi các tháng trước mang màu xanh nhạt (`#93C5FD`), bên dưới mỗi cột là tên tháng được căn giữa chuẩn xác.

### 2.2.4. Tối ưu hóa hiệu năng và quản lý bộ nhớ đồ họa
Để đảm bảo ứng dụng vận hành mượt mà ở tần số quét cao (120Hz) trên các thiết bị hiện đại như Xiaomi 14T, nhóm nghiên cứu tuân thủ các nguyên tắc vàng khi phát triển Custom Widget:
- **Tuyệt đối không cấp phát bộ nhớ trong `onDraw()`:** Phương thức `onDraw()` được gọi liên tục mỗi khi màn hình vẽ lại. Việc sử dụng toán tử `new` để tạo `Paint` hoặc `RectF` bên trong hàm này sẽ sinh ra hàng ngàn đối tượng rác trong vài giây, kích hoạt Garbage Collection (GC) chạy ngắt quãng gây giật lag (frame drop). Toàn bộ các đối tượng này đều được khởi tạo một lần duy nhất tại phương thức `init()`.
- **Bảo vệ chống chia cho 0 (Zero Division Guard):** Khi người dùng mới tạo tài khoản và chưa có phòng nào hoặc chưa phát sinh doanh thu ($\text{Total} = 0$), thuật toán không thực hiện phép chia tính góc mà tự động chuyển sang trạng thái dự phòng: vẽ một vòng tròn màu xám nhạt giữ chỗ kèm thông điệp "Chưa có phòng" hoặc "0%", ngăn ngừa lỗi sập ứng dụng (`ArithmeticException`).

---

# CHƯƠNG 3. HIỆN THỰC CHỨC NĂNG CÁC MÀN HÌNH VÀ DEMO ỨNG DỤNG

## 3.1. Hiện thực chức năng các màn hình

### 3.1.1. Phân hệ Xác thực và Quản lý tài khoản

#### 3.1.1.1. Màn hình Đăng nhập (DangNhapActivity)
- **Mô tả màn hình:** Là cửa ngõ truy cập ứng dụng Roomzy. Màn hình sở hữu thiết kế tối giản, tập trung vào trải nghiệm người dùng với trường nhập liệu Tên đăng nhập / Số điện thoại, trường Mật khẩu có nút ẩn/hiện, nút "ĐĂNG NHẬP" màu cam chủ đạo, cùng hai đường dẫn tiện ích: "Quên mật khẩu?" và "Chưa có tài khoản? Đăng ký ngay".

> [!NOTE]
> **[CHÈN HÌNH 3.1: GIAO DIỆN MÀN HÌNH ĐĂNG NHẬP VÀO ĐÂY]**

- **Các bước hiện thực:**
  - *Bước 1 (Tiếp nhận & Kiểm tra tính hợp lệ):* Khi người dùng nhấn nút Đăng nhập, hệ thống lấy chuỗi từ hai trường nhập liệu, xóa khoảng trắng thừa. Nếu trường nào để trống, hiển thị cảnh báo lỗi viền đỏ trực tiếp trên `TextInputLayout` tương ứng và đặt tiêu điểm con trỏ vào ô lỗi.
  - *Bước 2 (Xác thực băm mật khẩu):* Gọi `TaiKhoanDataSource.dangNhap(username, password)`. Tầng dữ liệu thực hiện truy vấn theo tên đăng nhập hoặc số điện thoại, sau đó kích hoạt thư viện `BCrypt.verifyer().verify()` đối soát mật khẩu nhập vào với chuỗi băm lưu trong CSDL.
  - *Bước 3 (Đồng bộ hồ sơ tự động cho Người thuê):* Nếu tài khoản có vai trò là Khách thuê (`NGUOITHUE`), hệ thống tự động kiểm tra liên kết với bảng `khachthue`. Nếu chưa có bản ghi thông tin nhân thân (do người thuê tự đăng ký tài khoản trước), hệ thống tự tạo một bản ghi khách thuê tương ứng, đảm bảo khóa ngoại không bị rỗng.
  - *Bước 4 (Khởi tạo phiên và điều hướng phân quyền):* Lưu thông tin người dùng vào `SessionManager`. Nếu là vai trò `QUANLY`, chuyển hướng sang `ManagerDashboardActivity`; nếu là `NGUOITHUE`, chuyển hướng sang `NguoiThueTrangChuActivity`. Thiết lập cờ xóa ngăn xếp `FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_CLEAR_TASK` để người dùng không thể nhấn Back quay lại màn hình đăng nhập.

#### 3.1.1.2. Màn hình Đăng ký tài khoản Quản lý (DangKyActivity)
- **Mô tả màn hình:** Dành cho chủ nhà trọ khởi tạo không gian quản lý riêng cho cơ sở lưu trú của mình. Gồm các trường: Họ và tên, Tên đăng nhập, Số điện thoại, Email và Mật khẩu đăng ký.

> [!NOTE]
> **[CHÈN HÌNH 3.2: GIAO DIỆN MÀN HÌNH ĐĂNG KÝ TÀI KHOẢN QUẢN LÝ VÀO ĐÂY]**

- **Các bước hiện thực:**
  - *Bước 1:* Kiểm tra định dạng số điện thoại (phải gồm đúng 10 chữ số và bắt đầu bằng số 0), kiểm tra độ mạnh mật khẩu (tối thiểu 8 ký tự, có đủ chữ hoa, chữ thường và chữ số).
  - *Bước 2:* Gọi các phương thức kiểm tra trùng lặp `kiemTraTonTai()` (kiểm tra tên đăng nhập) và `kiemTraSoDienThoaiTonTai()`. Nếu đã tồn tại, hiển thị thông báo lỗi chi tiết trên ô nhập liệu.
  - *Bước 3:* Thực hiện băm mật khẩu bằng `BCrypt.withDefaults().hashToString(12, password.toCharArray())`, lưu tài khoản mới với vai trò mặc định `QUANLY`, tự động khởi tạo danh mục dịch vụ cơ bản và thông báo đăng ký thành công.

#### 3.1.1.3. Chuỗi màn hình Quên mật khẩu, Xác thực OTP và Đặt lại mật khẩu
- **Mô tả màn hình:** Quy trình khôi phục tài khoản khép kín 3 bước nhằm bảo vệ danh tính người dùng trong trường hợp quên mật khẩu đăng nhập.

> [!NOTE]
> **[CHÈN HÌNH 3.3: CHUỖI MÀN HÌNH QUÊN MẬT KHẨU, XÁC THỰC OTP VÀ ĐẶT LẠI MẬT KHẨU VÀO ĐÂY]**

- **Các bước hiện thực:**
  - *Bước 1 (Khởi tạo OTP - QuenMatKhauActivity):* Người dùng nhập Email hoặc Số điện thoại. Hệ thống tìm kiếm tài khoản, sinh chuỗi ngẫu nhiên 6 chữ số, lưu mã OTP cùng thời gian hiệu lực (5 phút) vào CSDL. Đồng thời gọi `EmailHelper.sendOtpEmail()` gửi mã qua email nền tảng; nếu thiết bị không có internet hoặc lỗi máy chủ thư, hệ thống kích hoạt cơ chế fallback hiển thị mã OTP trực tiếp trên Toast để hỗ trợ người dùng thử nghiệm.
  - *Bước 2 (Xác minh mã - XacThucOtpActivity):* Người dùng nhập 6 chữ số OTP. Phương thức `xacThucOtp()` kiểm tra mã trùng khớp và hiệu lực trong vòng 300 giây. Nếu hợp lệ, chuyển sang bước đặt lại mật khẩu.
  - *Bước 3 (Thiết lập mật khẩu mới - DatLaiMatKhauActivity):* Kiểm tra mật khẩu mới và mật khẩu xác nhận, kiểm tra ràng buộc độ phức tạp mật khẩu, băm lại bằng BCrypt và cập nhật trực tiếp vào cơ sở dữ liệu.

#### 3.1.1.4. Màn hình Quản lý hồ sơ cá nhân và Đổi mật khẩu
- **Mô tả màn hình:** Cho phép người dùng xem avatar ký tự đại diện, vai trò tài khoản, cập nhật họ tên, số điện thoại và chủ động đổi mật khẩu định kỳ.

> [!NOTE]
> **[CHÈN HÌNH 3.4: GIAO DIỆN HỒ SƠ CÁ NHÂN VÀ ĐỔI MẬT KHẨU VÀO ĐÂY]**

- **Các bước hiện thực:**
  - *Bước 1 (Tải thông tin):* Lấy mã người dùng từ `SessionManager`, truy vấn bảng `taikhoan` và điền dữ liệu lên giao diện.
  - *Bước 2 (Cập nhật đồng bộ):* Khi người dùng lưu thay đổi, hệ thống cập nhật bảng `taikhoan`, cập nhật phiên đăng nhập, đồng thời tự động cập nhật thông tin tương ứng trong bảng `khachthue` để duy trì tính nhất quán dữ liệu hai chiều.
  - *Bước 3 (Đổi mật khẩu - DoiMatKhauActivity):* Bắt buộc người dùng nhập mật khẩu cũ, kiểm tra tính chính xác của mật khẩu cũ qua BCrypt trước khi cho phép lưu mật khẩu mới.

---

### 3.1.2. Phân hệ Quản lý dành cho Chủ nhà trọ

#### 3.1.2.1. Bảng điều khiển Quản lý tổng quan (ManagerDashboardActivity)
- **Mô tả màn hình:** Là trung tâm chỉ huy vận hành của chủ trọ. Màn hình tích hợp thanh Menu trượt (Navigation Drawer), 4 khối thẻ thống kê nhanh (Tổng số phòng, Đang thuê, Trống, Hóa đơn chưa nộp), biểu đồ cột doanh thu 6 tháng (`BarChartView`), biểu đồ tròn tỷ lệ lấp đầy (`PieChartView`), thẻ cảnh báo sự cố đang chờ xử lý và lưới điều hướng nhanh tới 9 chức năng nghiệp vụ.

> [!NOTE]
> **[CHÈN HÌNH 3.5: BẢNG ĐIỀU KHIỂN QUẢN LÝ TỔNG QUAN VÀO ĐÂY]**

- **Các bước hiện thực:**
  - *Bước 1:* Tại `onResume()`, gọi các hàm đếm tổng hợp từ tầng dữ liệu: `demTongPhong()`, `demPhongTheoTrangThai()`, `demHoaDonChuaThu()`, `demChoXuLy()`.
  - *Bước 2:* Nạp dữ liệu các lát cắt vào `PieChartView` để tính toán tỷ lệ lấp đầy. Nạp mảng doanh thu vào `BarChartView` để thể hiện cột tăng trưởng doanh số.
  - *Bước 3:* Gán sự kiện cho từng thẻ menu, hỗ trợ mở Drawer bên trái và chuyển hướng mượt mà đến các chức năng quản trị tương ứng.

#### 3.1.2.2. Quản lý danh mục phòng trọ & Thêm/Sửa phòng (DanhSachPhongActivity, ThemSuaPhongActivity, ChiTietPhongActivity)
- **Mô tả màn hình:** Cho phép quản lý danh mục phòng thuộc cơ sở. Màn hình danh sách có thanh tìm kiếm thời gian thực, các chip lọc trạng thái (Tất cả, Đang thuê, Trống, Sửa chữa) và nút thêm phòng nhanh. Màn hình Chi tiết phòng hiển thị đầy đủ thông số phòng, thông tin hợp đồng hiện hành và người thuê đang ở.

> [!NOTE]
> **[CHÈN HÌNH 3.6: DANH SÁCH PHÒNG TRỌ VÀ THÊM/SỬA PHÒNG VÀO ĐÂY]**

> [!NOTE]
> **[CHÈN HÌNH 3.7: GIAO DIỆN CHI TIẾT PHÒNG TRỌ VÀO ĐÂY]**

- **Các bước hiện thực:**
  - *Bước 1 (Hiển thị & Tìm kiếm):* `PhongTroAdapter` kết hợp `RecyclerView` hiển thị danh sách phòng. Kỹ thuật `TextWatcher` trên ô tìm kiếm lọc tức thì theo số phòng.
  - *Bước 2 (Thêm / Sửa phòng):* Tại `ThemSuaPhongActivity`, kiểm tra chống trùng số phòng trong phạm vi quản lý của cùng một chủ trọ. Giá phòng được nhập theo đơn vị VNĐ và lưu vào cột `gia_thue_goc`.
  - *Bước 3 (Bảo vệ ràng buộc dữ liệu khi xóa):* Khi chủ trọ muốn xóa một phòng, phương thức `coHopDongHieuLuc()` kiểm tra xem phòng có đang gắn với hợp đồng thuê còn hiệu lực hay không. Nếu có, chặn thao tác và hiển thị thông báo yêu cầu thanh lý hợp đồng trước khi xóa.

#### 3.1.2.3. Quản lý hồ sơ khách thuê & Cấp tài khoản người thuê (DanhSachKhachThueActivity, ThemSuaKhachThueActivity, QuanLyTaiKhoanNguoiThueActivity)
- **Mô tả màn hình:** Quản lý danh bạ nhân thân của toàn bộ khách thuê trọ. Màn hình Thêm/Sửa hỗ trợ nhập số CCCD 12 số, quê quán và ngày sinh. Màn hình Cấp tài khoản cho phép chủ trọ tạo nhanh tên đăng nhập và mật khẩu khởi tạo cho khách đang cư trú.

> [!NOTE]
> **[CHÈN HÌNH 3.8: DANH BẠ KHÁCH THUÊ VÀ MÀN HÌNH CẬP NHẬT HỒ SƠ KHÁCH VÀO ĐÂY]**

- **Các bước hiện thực:**
  - *Bước 1:* Tìm kiếm khách thuê đa năng qua tên, số điện thoại hoặc số CCCD bằng câu truy vấn `LIKE %...%`.
  - *Bước 2:* Kiểm tra tính hợp lệ của số CCCD (đúng 12 chữ số) và kiểm tra tính duy nhất trong hệ thống để tránh một công dân bị tạo nhiều hồ sơ trùng lặp.
  - *Bước 3:* Chặn xóa khách thuê nếu khách đang đứng tên hợp đồng hiệu lực. Cấp tài khoản mới tự động liên kết khóa ngoại `id_tai_khoan` trong bảng `khachthue`.

#### 3.1.2.4. Quản lý hợp đồng cho thuê (DanhSachHopDongActivity, LapHopDongActivity)
- **Mô tả màn hình:** Giám sát các thỏa thuận cho thuê phòng. Cho phép lọc hợp đồng có hiệu lực, hợp đồng sắp hết hạn trong 30 ngày và hợp đồng đã thanh lý. Màn hình lập hợp đồng cung cấp Spinner chọn phòng trống thông minh.

> [!NOTE]
> **[CHÈN HÌNH 3.9: DANH MỤC HỢP ĐỒNG VÀ MÀN HÌNH LẬP HỢP ĐỒNG MỚI VÀO ĐÂY]**

- **Các bước hiện thực:**
  - *Bước 1 (Lọc phòng khả dụng):* Tại `LapHopDongActivity`, bộ chọn phòng chỉ tải các phòng đang có trạng thái `TRONG`. Mặc định ngày bắt đầu là ngày hiện tại và ngày kết thúc tự động cộng thêm 1 năm theo định dạng Việt Nam `dd/MM/yyyy`.
  - *Bước 2 (Giao dịch tạo hợp đồng):* Sử dụng giao dịch cơ sở dữ liệu `db.beginTransaction()`. Khi thêm mới hợp đồng thành công, hệ thống tự động cập nhật trạng thái của phòng tương ứng từ `TRONG` sang `DANG_THUE`.
  - *Bước 3 (Thanh lý hợp đồng):* Khi chủ trọ xác nhận thanh lý hợp đồng, trạng thái hợp đồng đổi thành `THANH_LY`, đồng thời phòng trọ được giải phóng về trạng thái `TRONG` ngay trong cùng một Transaction an toàn.

#### 3.1.2.5. Ghi chỉ số điện nước & Lập hóa đơn tháng (GhiChiSoDienNuocActivity)
- **Mô tả màn hình:** Công cụ chủ lực hàng tháng của chủ trọ. Khi chọn phòng đang thuê, hệ thống tự động điền chỉ số điện nước cũ từ kỳ trước. Chủ trọ chỉ cần nhập chỉ số mới của công tơ.

> [!NOTE]
> **[CHÈN HÌNH 3.10: MÀN HÌNH GHI CHỈ SỐ CÔNG TƠ ĐIỆN NƯỚC VÀ TẠO HÓA ĐƠN VÀO ĐÂY]**

- **Các bước hiện thực:**
  - *Bước 1:* Lấy chỉ số cuối cùng của phòng qua `layChiSoCuoiCungTheoPhong()`.
  - *Bước 2 (Ràng buộc nghiệp vụ):* Kiểm tra chỉ số mới bắt buộc phải lớn hơn hoặc bằng chỉ số cũ. Kiểm tra chống tạo trùng hóa đơn của cùng một phòng trong cùng một tháng (`kiemTraHoaDonTonTai`).
  - *Bước 3 (Tự động tính toán & Kết xuất chi tiết):* Tính sản lượng tiêu thụ, nhân với đơn giá cấu hình trong bảng `dichvu`, cộng tiền phòng gốc và các dịch vụ cố định (Wifi, rác, giữ xe). Tạo bản ghi tổng trong `hoadon` và tạo các bản ghi chi tiết tương ứng trong `chitiethoadon` lưu lại đơn giá tại thời điểm xuất hóa đơn (Snapshot).

#### 3.1.2.6. Quản lý hóa đơn & Xác nhận thanh toán (DanhSachHoaDonActivity, ChiTietHoaDonActivity)
- **Mô tả màn hình:** Quản lý hóa đơn theo tháng, hỗ trợ lọc hóa đơn Đã thu và Chưa thu. Chi tiết hóa đơn hiển thị trực quan các dòng phụ thu, chỉ số công tơ điện nước tiêu thụ, thành tiền từng mục và nút "XÁC NHẬN ĐÃ THU TIỀN" kèm tính năng chia sẻ bảng kê qua tin nhắn/Zalo.

> [!NOTE]
> **[CHÈN HÌNH 3.11: DANH SÁCH HÓA ĐƠN VÀ CHI TIẾT HÓA ĐƠN VÀO ĐÂY]**

- **Các bước hiện thực:**
  - *Bước 1:* `HoaDonAdapter` hiển thị danh sách hóa đơn với định dạng tiền tệ Việt Nam (VD: `2.880.000 đ`).
  - *Bước 2 (Xác nhận thanh toán):* Khi chủ trọ nhấn nút xác nhận, hộp thoại cảnh báo hiện ra. Sau khi đồng ý, phương thức `xacNhanThanhToan()` cập nhật trạng thái hóa đơn thành `DA_THU` và lưu lại ngày giờ thanh toán thực tế.
  - *Bước 3 (Chia sẻ bảng kê):* Sử dụng `Intent.ACTION_SEND` tạo thông điệp văn bản tóm tắt tiền phòng, số điện, số nước gửi nhanh qua các ứng dụng liên lạc phổ biến.

#### 3.1.2.7. Quản lý biểu giá dịch vụ tiện ích (QuanLyDichVuActivity)
- **Mô tả màn hình:** Danh mục biểu giá dịch vụ áp dụng trong khu trọ. Cho phép thêm mới, sửa đơn giá, đơn vị tính và đánh dấu dịch vụ đo theo công tơ hay phí cố định. Có nút "Tạo dịch vụ mặc định" để thiết lập nhanh 4 dịch vụ cơ bản.

> [!NOTE]
> **[CHÈN HÌNH 3.12: GIAO DIỆN QUẢN LÝ DANH MỤC DỊCH VỤ TIỆN ÍCH VÀO ĐÂY]**

- **Các bước hiện thực:**
  - *Bước 1:* Tải danh mục dịch vụ theo mã chủ trọ (`id_quan_ly`).
  - *Bước 2:* Mở hộp thoại tùy biến nhập tên dịch vụ, đơn giá và chọn đơn vị tính từ Spinner (kWh, Khối, Phòng, Xe, Người, Tháng).
  - *Bước 3:* Chặn xóa dịch vụ nếu dịch vụ đó đã phát sinh dữ liệu trong bảng `chitiethoadon` để bảo toàn tính nguyên vẹn của lịch sử kế toán.

#### 3.1.2.8. Tiếp nhận và Xử lý phản ánh sự cố kỹ thuật (XuLyPhanHoiActivity)
- **Mô tả màn hình:** Nơi chủ trọ tiếp nhận các yêu cầu sửa chữa cơ sở vật chất (hỏng khóa, rò rỉ nước, mất mạng internet) từ người thuê, hỗ trợ lọc theo tiến độ (Chờ xử lý, Đang sửa, Hoàn tất).

> [!NOTE]
> **[CHÈN HÌNH 3.13: MÀN HÌNH TIẾP NHẬN VÀ XỬ LÝ PHẢN ÁNH KỸ THUẬT VÀO ĐÂY]**

- **Các bước hiện thực:**
  - *Bước 1:* `PhanHoiAdapter` nạp các phiếu báo hỏng từ bảng `phanhoi` bằng câu lệnh `LEFT JOIN` an toàn, hiển thị tiêu đề, số phòng và ngày gửi định dạng Việt Nam.
  - *Bước 2:* Khi chạm vào phiếu phản ánh, mở `AlertDialog` dạng Single Choice cho phép chủ trọ chuyển đổi tiến độ (Chờ xử lý $\rightarrow$ Đang sửa chữa $\rightarrow$ Đã hoàn tất) chỉ với 1 chạm.

#### 3.1.2.9. Báo cáo thống kê thu chi & Công suất khai thác (ThongKeBaoCaoActivity)
- **Mô tả màn hình:** Báo cáo tài chính và vận hành tổng thể. Cho phép lọc theo từng tháng hoặc toàn bộ thời gian. Gồm biểu đồ tròn phân tích cơ cấu doanh thu thu được so với nợ đọng, biểu đồ tròn tỷ lệ lấp đầy phòng, thống kê tổng tiền cọc đang giữ và số hợp đồng sắp hết hạn trong 30 ngày.

> [!NOTE]
> **[CHÈN HÌNH 3.14: MÀN HÌNH BÁO CÁO THỐNG KÊ DOANH THU VÀ CÔNG SUẤT VÀO ĐÂY]**

- **Các bước hiện thực:**
  - *Bước 1:* Tải danh sách các kỳ cước thực tế từ CSDL, chuẩn hóa tên hiển thị trong Spinner thành "Tháng 10/2026", "Tháng 09/2026".
  - *Bước 2:* Tính toán tổng doanh thu đã thu và chưa thu theo kỳ cước được chọn, truyền dữ liệu vào `PieChartView` để kết xuất đồ họa trực quan.
  - *Bước 3:* Thống kê công suất phòng (Đang thuê, Trống, Sửa chữa) và tính tổng tiền cọc hợp đồng còn hiệu lực.

---

### 3.1.3. Phân hệ dành cho Người thuê phòng trọ

#### 3.1.3.1. Trang chủ Người thuê trọ (NguoiThueTrangChuActivity)
- **Mô tả màn hình:** Bảng tin tổng hợp cá nhân hóa dành riêng cho khách thuê. Hiển thị thông tin phòng cư trú, tiền thuê, tiền cọc, thời hạn hợp đồng, thẻ hóa đơn tháng mới nhất kèm số tiền phải đóng, danh thiếp liên hệ chủ trọ có phím tắt Gọi/Nhắn tin SMS tức thì, lưới menu tra cứu dịch vụ, hợp đồng, hóa đơn và thẻ trạng thái sự cố gần nhất.

> [!NOTE]
> **[CHÈN HÌNH 3.15: MÀN HÌNH TRANG CHỦ NGƯỜI THUÊ TRỌ VÀO ĐÂY]**

- **Các bước hiện thực:**
  - *Bước 1 (Phân giải thông tin phòng & hợp đồng linh hoạt):* Lấy mã khách thuê từ tài khoản đăng nhập. Hệ thống ưu tiên tải hợp đồng đang hiệu lực; nếu hợp đồng vừa hết hạn hoặc đang cập nhật, tự động dự phòng lấy hợp đồng gần nhất để giao diện không bị trống.
  - *Bước 2:* Nạp thông tin hóa đơn tháng mới nhất kèm chi tiết sản lượng điện, nước tiêu thụ thực tế.
  - *Bước 3:* Hiển thị thẻ phản ánh gần nhất, cho phép khách chạm trực tiếp vào thẻ để xem lịch sử tiến độ xử lý.

#### 3.1.3.2. Tra cứu hợp đồng thuê phòng (NguoiThueHopDongActivity)
- **Mô tả màn hình:** Số hóa toàn văn hợp đồng cho thuê, giúp khách thuê có thể tra cứu quyền lợi và nghĩa vụ pháp lý mọi lúc mọi nơi ngay trên điện thoại di động mà không sợ thất lạc bản giấy.

> [!NOTE]
> **[CHÈN HÌNH 3.16: MÀN HÌNH TRA CỨU HỢP ĐỒNG THUÊ PHÒNG VÀO ĐÂY]**

- **Các bước hiện thực:**
  - *Bước 1:* Truy vấn hợp đồng liên kết với khách thuê từ bảng `hopdong`.
  - *Bước 2:* Trình bày thông tin phòng, giá thuê gốc, tiền đặt cọc đảm bảo, chu kỳ đóng tiền, thời hạn hợp đồng chuẩn hóa dạng `01/01/2026 - 31/12/2026`, thông tin nhân thân người thuê và chủ nhà trọ.

#### 3.1.3.3. Tra cứu hóa đơn và Hướng dẫn chuyển khoản (NguoiThueHoaDonActivity)
- **Mô tả màn hình:** Xem danh sách toàn bộ các hóa đơn qua các tháng. Thẻ đầu trang làm nổi bật hóa đơn chưa thanh toán với số tiền to rõ. Khi mở chi tiết hóa đơn, khách thuê thấy nút "HƯỚNG DẪN CHUYỂN KHOẢN" mở popup thông tin tài khoản ngân hàng và cú pháp chuyển khoản chuẩn.

> [!NOTE]
> **[CHÈN HÌNH 3.17: MÀN HÌNH HÓA ĐƠN VÀ HỘP THOẠI HƯỚNG DẪN CHUYỂN KHOẢN VÀO ĐÂY]**

- **Các bước hiện thực:**
  - *Bước 1:* Tải danh sách hóa đơn thuộc hợp đồng của khách thuê.
  - *Bước 2:* Phân biệt vai trò tại `ChiTietHoaDonActivity`: nếu là người thuê, thay thế nút xác nhận thu tiền bằng nút hướng dẫn chuyển khoản.
  - *Bước 3:* Hộp thoại hướng dẫn tự động tạo cú pháp chuyển khoản chuyên nghiệp: `TT Phong [Số phòng] [Tháng/Năm]` kèm số tiền cần thanh toán chính xác đến từng đồng.

#### 3.1.3.4. Gửi phản ánh sự cố kèm bộ chọn phòng (GuiPhanHoiActivity)
- **Mô tả màn hình:** Kênh giao tiếp chính thức khi phòng trọ phát sinh hư hỏng kỹ thuật. Giao diện trang bị bộ chọn phòng linh hoạt, các nút gắn tag sự cố nhanh (Điện, Nước, Điều hòa, Wifi, Cửa), trường nhập tiêu đề, mô tả hiện tượng và danh sách lịch sử phản ánh phía dưới.

> [!NOTE]
> **[CHÈN HÌNH 3.18: GIAO DIỆN GỬI PHẢN ÁNH SỰ CỐ KỸ THUẬT VÀO ĐÂY]**

- **Các bước hiện thực:**
  - *Bước 1 (Phân giải ID tự động):* Thuật toán `resolveTenantId()` và `resolveRoomId()` tự động tìm mã khách và mã phòng từ hợp đồng đang ở. Nếu khách chưa có hợp đồng chính thức, mở bộ chọn phòng (Room Selector Dialog) cho phép khách tự chọn phòng mình đang ở trọ.
  - *Bước 2 (Gắn tag nhanh):* Khi bấm vào các tag "Điện", "Nước", tiêu đề ô nhập liệu tự động điền sẵn nội dung mẫu tương ứng, rút ngắn thời gian thao tác cho khách.
  - *Bước 3 (Gửi & Cập nhật tức thì):* Lưu phiếu phản ánh mới vào bảng `phanhoi` với trạng thái ban đầu `CHO_XU_LY`, ngay lập tức nạp lại danh sách lịch sử phản ánh phía dưới để khách yên tâm theo dõi.

#### 3.1.3.5. Tra cứu biểu giá dịch vụ & Liên hệ khẩn cấp chủ trọ (NguoiThueDichVuActivity)
- **Mô tả màn hình:** Cung cấp bảng giá niêm yết minh bạch các dịch vụ điện, nước, internet, giặt ủi, gửi xe cùng nút gọi điện và nhắn tin trực tiếp đến số điện thoại của chủ nhà trọ.

> [!NOTE]
> **[CHÈN HÌNH 3.19: MÀN HÌNH TRA CỨU BIỂU GIÁ DỊCH VỤ VÀ LIÊN HỆ CHỦ TRỌ VÀO ĐÂY]**

- **Các bước hiện thực:**
  - *Bước 1:* Truy vấn số điện thoại chủ nhà trọ từ tài khoản sở hữu phòng.
  - *Bước 2:* Nạp danh mục dịch vụ đang áp dụng vào `DichVuAdapter`, hiển thị đơn giá chuẩn hóa dạng `3.500 đ / kWh`.
  - *Bước 3:* Nhấn nút gọi kích hoạt `Intent.ACTION_DIAL` mở trình gọi điện thoại trên máy với số chủ trọ có sẵn; nút nhắn tin kích hoạt `Intent.ACTION_SENDTO` với URI `smsto:`.

---

## 3.2. Demo ứng dụng

Quy trình vận hành thực tế của ứng dụng Roomzy được kiểm chứng hoàn chỉnh qua 5 kịch bản nghiệp vụ liên hoàn:

### 3.2.1. Kịch bản 1: Quản trị phòng, thêm khách và lập hợp đồng thuê
1. **Chủ trọ đăng nhập:** Sử dụng tài khoản `chutro1` (mật khẩu `Password123@`), ứng dụng điều hướng vào `ManagerDashboardActivity`.
2. **Khởi tạo phòng mới:** Chủ trọ vào menu "Phòng trọ", bấm nút Thêm phòng $\rightarrow$ nhập số phòng "P.501", diện tích "25", đơn giá "3.000.000", sức chứa "2" người $\rightarrow$ bấm "LƯU PHÒNG MỚI". Phòng mới xuất hiện trong danh sách với trạng thái huy hiệu màu xanh lá "TRỐNG".
3. **Tiếp nhận hồ sơ khách thuê:** Mở menu "Khách thuê", bấm Thêm khách $\rightarrow$ nhập họ tên "Lê Văn An", số điện thoại "0912345678", số CCCD "079201009999", quê quán "Đồng Nai", ngày sinh "15/05/2002" $\rightarrow$ bấm "LƯU HỒ SƠ MỚI".
4. **Lập hợp đồng cho thuê:** Mở menu "Hợp đồng", bấm Lập hợp đồng $\rightarrow$ chọn phòng "P.501", chọn khách "Lê Văn An", đặt tiền cọc "3.000.000 đ", chu kỳ đóng tiền "1 tháng / lần" $\rightarrow$ bấm "LƯU HỢP ĐỒNG".
5. **Kiểm tra kết quả tự động:** Quay lại danh mục phòng, phòng P.501 đã tự động chuyển trạng thái sang huy hiệu màu xanh dương "ĐANG THUÊ".

> [!NOTE]
> **[CHÈN HÌNH 3.20: KỊCH BẢN DEMO 1 - TẠO PHÒNG, THÊM KHÁCH VÀ LẬP HỢP ĐỒNG THUÊ VÀO ĐÂY]**

### 3.2.2. Kịch bản 2: Ghi chỉ số điện nước định kỳ và phát hành hóa đơn
1. **Mở chức năng ghi số:** Tại Bảng điều khiển quản lý, chủ trọ bấm vào thẻ "Ghi điện nước".
2. **Chọn phòng chốt số:** Chọn phòng "P.501 (Lê Văn An)". Hệ thống tự động điền chỉ số điện cũ là `0` và nước cũ là `0`. Kỳ cước mặc định hiển thị định dạng Việt Nam "11/2026".
3. **Nhập chỉ số thực tế:** Chủ trọ nhập chỉ số điện mới là `85` kWh, chỉ số nước mới là `6` m³.
4. **Kiểm tra ràng buộc logic:** Thử cố ý nhập chỉ số điện mới nhỏ hơn số cũ (ví dụ nhập -5) $\rightarrow$ hệ thống chặn lại và báo lỗi viền đỏ "Chỉ số điện mới phải lớn hơn hoặc bằng chỉ số cũ".
5. **Phát hành hóa đơn:** Nhập lại chỉ số chuẩn và bấm "XUẤT HÓA ĐƠN THÁNG". Hệ thống tự động tính: Tiền phòng (3.000.000 đ) + Tiền điện (85 × 3.500 = 297.500 đ) + Tiền nước (6 × 15.000 = 90.000 đ) + Wifi (50.000 đ) + Rác (30.000 đ) = Tổng cộng **3.467.500 đ**, đồng thời tự chuyển hướng ngay sang màn hình Chi tiết hóa đơn với trạng thái màu cam "CHƯA THU".

> [!NOTE]
> **[CHÈN HÌNH 3.21: KỊCH BẢN DEMO 2 - CHỐT SỐ ĐIỆN NƯỚC VÀ PHÁT HÀNH HÓA ĐƠN VÀO ĐÂY]**

### 3.2.3. Kịch bản 3: Khách thuê tra cứu chi phí, nhận hướng dẫn thanh toán và gửi phản ánh
1. **Khách thuê đăng nhập:** Đăng nhập bằng tài khoản `khach1` (Trần Thị Thuê Phòng - SĐT `0987654321`, mật khẩu `Password123@`).
2. **Kiểm tra trang chủ:** Khách nhìn thấy ngay thông tin phòng đang cư trú "P.101", số tiền cần thanh toán hiển thị rõ ràng `2.880.000 đ` kèm huy hiệu màu cam "CHƯA THANH TOÁN".
3. **Lấy thông tin chuyển khoản:** Khách bấm nút "Thanh toán ngay" $\rightarrow$ mở Chi tiết hóa đơn $\rightarrow$ bấm "HƯỚNG DẪN CHUYỂN KHOẢN". Hộp thoại xuất hiện hướng dẫn đầy đủ số tiền chính xác cần chuyển khoản kèm cú pháp chuyển tiền mẫu: `TT Phong P.101 10/2026`.
4. **Gửi phản ánh sự cố:** Khách quay lại Trang chủ, bấm menu "Phản hồi". Màn hình tự nhận diện phòng P.101. Khách chạm vào tag nhanh "Nước" $\rightarrow$ tiêu đề tự điền "[SỰ CỐ NƯỚC]" $\rightarrow$ nhập mô tả: "Vòi xịt vệ sinh bị rỉ nước liên tục gây tràn sàn" $\rightarrow$ bấm "GỬI PHẢN ÁNH NGAY". Phiếu phản ánh lập tức hiển thị trong danh sách lịch sử với trạng thái màu đỏ "CHỜ XỬ LÝ".

> [!NOTE]
> **[CHÈN HÌNH 3.22: KỊCH BẢN DEMO 3 - KHÁCH THUÊ TRA CỨU HÓA ĐƠN VÀ GỬI BÁO HỎNG VÀO ĐÂY]**

### 3.2.4. Kịch bản 4: Chủ trọ điều phối xử lý sự cố và xác nhận thu tiền
1. **Tiếp nhận sự cố:** Chủ trọ đăng nhập lại tài khoản quản lý. Tại Bảng điều khiển, thẻ cảnh báo hiển thị "1 phản ánh chờ xử lý".
2. **Cập nhật tiến độ sửa chữa:** Bấm vào thẻ cảnh báo để mở màn hình `XuLyPhanHoiActivity` $\rightarrow$ chạm vào sự cố của phòng P.101 $\rightarrow$ chọn "Đang sửa chữa". Trạng thái lập tức đổi sang màu cam. Khi thợ sửa xong, chủ trọ chạm lần nữa và chọn "Đã hoàn tất" $\rightarrow$ trạng thái chuyển sang huy hiệu màu xanh lá.
3. **Xác nhận thanh toán:** Sau khi kiểm tra tài khoản ngân hàng thấy khách phòng P.101 đã chuyển khoản đủ 2.880.000 đ, chủ trọ mở menu "Hóa đơn" $\rightarrow$ chọn hóa đơn phòng P.101 $\rightarrow$ bấm "XÁC NHẬN ĐÃ THU TIỀN" $\rightarrow$ xác nhận hộp thoại. Hóa đơn lập tức chuyển trạng thái sang màu xanh lá "ĐÃ THU" kèm thời điểm xác nhận cụ thể.
4. **Kiểm tra phía khách thuê:** Khách thuê mở lại ứng dụng, trạng thái hóa đơn tại Trang chủ tự động chuyển thành "ĐÃ THANH TOÁN", loại bỏ hoàn toàn cảnh báo nợ tiền.

> [!NOTE]
> **[CHÈN HÌNH 3.23: KỊCH BẢN DEMO 4 - CHỦ TRỌ CẬP NHẬT SỬA CHỮA VÀ XÁC NHẬN THU TIỀN VÀO ĐÂY]**

### 3.2.5. Kịch bản 5: Báo cáo thống kê kinh doanh và tỷ lệ lấp đầy
1. **Mở màn hình thống kê:** Chủ trọ chọn menu "Thống kê" tại Bảng điều khiển quản lý.
2. **Quan sát trực quan:** Biểu đồ tròn doanh thu thể hiện tỷ lệ màu xanh lá (Doanh thu đã thu) và màu vàng cam (Doanh thu chưa thu). Biểu đồ tròn phòng thể hiện rõ tỷ lệ lấp đầy đạt 65% (13 phòng đang thuê, 5 phòng trống, 2 phòng sửa chữa).
3. **Lọc theo tháng:** Chủ trọ mở Spinner chọn "Tháng 09/2026", số liệu doanh thu đã thu lập tức cập nhật lên 100% (tất cả các phòng đã nộp đủ). Chọn lại "Tất cả thời gian", biểu đồ tự động cộng dồn toàn bộ dòng tiền lịch sử chính xác.

> [!NOTE]
> **[CHÈN HÌNH 3.24: KỊCH BẢN DEMO 5 - BÁO CÁO THỐNG KÊ TRỰC QUAN TRÊN THIẾT BỊ VÀO ĐÂY]**

---

# CHƯƠNG 4. KẾT LUẬN VÀ HƯỚNG PHÁT TRIỂN

## 4.1. Kết luận

### 4.1.1. Các kết quả ứng dụng đã đạt được
Sau thời gian nghiên cứu lý thuyết, khảo sát nghiệp vụ thực tế và hiện thực lập trình trên nền tảng Android Studio, đề tài xây dựng ứng dụng quản lý nhà trọ **Roomzy** đã hoàn thành 100% mục tiêu đề ra với các kết quả cụ thể:
1. **Số hóa toàn diện nghiệp vụ quản lý nhà trọ:**
   - Xây dựng hoàn chỉnh 27 màn hình Activity bao quát trọn vẹn hai phân hệ: Quản trị dành cho Chủ nhà trọ và Tự phục vụ dành cho Người thuê phòng.
   - Tin học hóa quy trình quản lý danh mục phòng, danh bạ khách thuê theo CCCD, quản lý vòng đời hợp đồng cho thuê (tạo mới, thanh lý, giải phóng phòng tự động).
   - Tự động hóa khâu chốt số điện nước và kết xuất hóa đơn định kỳ, loại bỏ hoàn toàn các sai sót số học và rủi ro tính nhầm phụ phí.
2. **Cơ sở dữ liệu chuẩn hóa và an toàn thông tin cao:**
   - Cơ sở dữ liệu SQLite chuẩn hóa nghiêm ngặt đạt Dạng chuẩn 3 (3NF) với 8 bảng quan hệ, bảo toàn dữ liệu tài chính lịch sử bằng kỹ thuật Snapshot đơn giá.
   - Ứng dụng thuật toán băm một chiều an toàn `BCrypt` kết hợp chuỗi muối ngẫu nhiên (Salt, cost = 12), triệt tiêu nguy cơ lộ mật khẩu người dùng.
   - Phòng chống triệt để tấn công SQL Injection bằng cơ chế tham số hóa truy vấn (Parameterized Queries).
   - Kiểm soát quyền truy cập dựa trên vai trò (RBAC) và cô lập dữ liệu theo tài khoản quản lý (`id_quan_ly`).
3. **Trải nghiệm người dùng và giao diện thuần Việt:**
   - Thiết kế chuẩn Material Design 3 hiện đại, màu sắc trang nhã, hỗ trợ hiển thị tràn viền (Edge-to-Edge) thích ứng mượt mà trên nhiều độ phân giải màn hình từ Android 8.0 đến Android 15.
   - Xây dựng lớp tiện ích `AppFormatUtils` chuẩn hóa toàn diện định dạng tiền tệ VNĐ (phân cách hàng nghìn bằng dấu chấm `.`), ngày tháng `dd/MM/yyyy`, giờ `HH:mm dd/MM/yyyy` và kỳ cước `Tháng MM/yyyy`.
   - Tự phát triển hai Custom Widget đồ họa `PieChartView` và `BarChartView` tối ưu bộ nhớ, hiển thị biểu đồ thống kê trực quan mà không phụ thuộc thư viện nặng bên ngoài.
4. **Cơ chế dự phòng và xử lý ngoại lệ linh hoạt:**
   - Quy trình khôi phục mật khẩu qua OTP có cơ chế fallback hiển thị mã trực tiếp khi chạy ngoại tuyến (offline).
   - Màn hình phản ánh sự cố có cơ chế tự động phân giải mã phòng và bộ chọn phòng linh hoạt, đảm bảo ứng dụng không bao giờ bị văng (crash) ngay cả khi khách thuê chưa ký hợp đồng chính thức.

### 4.1.2. Hạn chế hiện tại của ứng dụng
Mặc dù đã đạt được nhiều kết quả tích cực, ứng dụng Roomzy vẫn còn tồn tại một số hạn chế nhất định cần tiếp tục hoàn thiện:
1. **Lưu trữ dữ liệu mang tính cục bộ (Local Storage):** Toàn bộ cơ sở dữ liệu hiện đang lưu trữ trong tệp SQLite trên bộ nhớ cục bộ của thiết bị. Khi chủ trọ đổi máy hoặc thiết bị gặp sự cố hỏng hóc phần cứng, dữ liệu cần phải được sao lưu và phục hồi thủ công.
2. **Chưa có cơ chế đồng bộ mạng thời gian thực (Real-time Cloud Sync):** Tương tác giữa tài khoản Người thuê và Quản lý hiện đang chia sẻ chung một CSDL trên cùng thiết bị thử nghiệm; chưa triển khai dịch vụ Web API hoặc máy chủ đám mây (Cloud Server) để hai bên có thể dùng hai điện thoại khác nhau ở khoảng cách xa qua mạng Internet.
3. **Thanh toán chuyển khoản còn mang tính thủ công:** Ứng dụng hiện mới dừng lại ở mức hiển thị số tài khoản ngân hàng và hướng dẫn cú pháp chuyển khoản; chủ trọ vẫn phải tự mở ứng dụng Mobile Banking của ngân hàng để kiểm tra tiền vào trước khi nhấn nút xác nhận trên Roomzy.

---

## 4.2. Hướng phát triển

Nhằm nâng cao giá trị thương mại và khả năng ứng dụng thực tế trên quy mô lớn, nhóm nghiên cứu đề xuất các định hướng phát triển tiếp theo cho Roomzy:
1. **Triển khai kiến trúc Backend đám mây và đồng bộ thời gian thực:**
   - Xây dựng hệ thống RESTful API hoặc GraphQL bằng Node.js / Spring Boot kết hợp cơ sở dữ liệu đám mây (PostgreSQL / Firebase Firestore).
   - Tích hợp dịch vụ Firebase Cloud Messaging (FCM) để gửi thông báo đẩy (Push Notification) tức thì đến điện thoại khách thuê khi hóa đơn mới được phát hành hoặc khi lịch sửa chữa sự cố được xác nhận.
2. **Tích hợp cổng thanh toán tự động qua mã VietQR động:**
   - Ứng dụng công nghệ sinh mã QR thanh toán theo chuẩn EMVCo của Napas (VietQR) có nhúng sẵn số tiền chính xác và cú pháp hóa đơn.
   - Kết nối với Open Banking API hoặc webhook cổng thanh toán (Cassie, PayOS, VNPay) để tự động lắng nghe biến động số dư: khi khách thuê quét mã chuyển khoản thành công, hệ thống tự động gạch nợ hóa đơn sang trạng thái `DA_THU` trong vòng 3 giây mà chủ trọ không cần thao tác tay.
3. **Tích hợp công nghệ nhận diện quang học (OCR CCCD) bằng máy ảnh:**
   - Nhúng mô hình học máy trên thiết bị (Google ML Kit Text Recognition) vào màn hình thêm khách thuê. Chủ trọ chỉ cần hướng máy ảnh vào thẻ Căn cước công dân gắn chip của khách, ứng dụng sẽ tự động trích xuất chính xác họ tên, số CCCD 12 số, ngày sinh và quê quán điền vào biểu mẫu trong chưa đầy 1 giây, tiết kiệm tối đa thời gian làm thủ tục nhận phòng.
4. **Phát triển phiên bản Web Dashboard dành cho chủ chuỗi nhà trọ:**
   - Mở rộng giao diện web trên máy tính để bàn giúp các chủ cơ sở sở hữu chuỗi từ 5 đến 10 nhà trọ lớn có thể xuất báo cáo kế toán dưới dạng bảng tính Excel và in hợp đồng cho thuê trực tiếp ra máy in laser.

---

# TÀI LIỆU THAM KHẢO

### Tiếng Việt
1. Trương Thị Ngọc Phượng (2014), *Giáo trình Lập trình Android*, Nhà xuất bản Đại học Quốc gia TP. Hồ Chí Minh.
2. Nguyễn Văn Hiệp, Trần Thị Kim Chi (2018), *Phát triển ứng dụng di động trên nền tảng Android*, Nhà xuất bản Thông tin và Truyền thông, Hà Nội.
3. Bộ Công an (2020), *Luật Cư trú số 68/2020/QH14*, ban hành ngày 13 tháng 11 năm 2020, quy định về đăng ký và quản lý lưu trú tại các cơ sở cho thuê phòng trọ.

### Tiếng Anh
4. Reto Meier, Ian Lake (2018), *Professional Android (4th Edition)*, Wrox Publishing, John Wiley & Sons, Indianapolis, Indiana.
5. Bill Phillips, Chris Stewart, Kristin Marsicano (2019), *Android Programming: The Big Nerd Ranch Guide (4th Edition)*, Big Nerd Ranch Guides, Atlanta, Georgia.
6. Android Open Source Project (2024), *Material Design 3 Guidelines for Android*, Google LLC.

### Website & Tài liệu trực tuyến
7. **Google Android Developers:** Tài liệu hướng dẫn lập trình View, RecyclerView và SQLite Database chính thức: [https://developer.android.com/guide](https://developer.android.com/guide)
8. **Material Design Components:** Hướng dẫn thiết kế giao diện theo quy chuẩn Material Design 3: [https://m3.material.io/](https://m3.material.io/)
9. **SQLite Official Documentation:** Cẩm nang cú pháp SQLite, ràng buộc khóa ngoại và tối ưu hóa truy vấn: [https://www.sqlite.org/docs.html](https://www.sqlite.org/docs.html)
10. **BCrypt Java Library Documentation:** Thư viện mã hóa mật khẩu an toàn của tác giả Patrick Favre: [https://github.com/patrickfav/bcrypt](https://github.com/patrickfav/bcrypt)
