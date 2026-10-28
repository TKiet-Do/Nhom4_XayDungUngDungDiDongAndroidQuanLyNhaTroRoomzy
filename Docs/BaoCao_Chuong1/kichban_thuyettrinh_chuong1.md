# KỊCH BẢN THUYẾT TRÌNH BÁO CÁO ONLINE - CHƯƠNG 1
## ĐỒ ÁN: ỨNG DỤNG ANDROID QUẢN LÝ NHÀ TRỌ "ROOMZY"

- **Giảng viên hướng dẫn:** ThS. Nguyễn Kim Duy  
- **Nhóm thực hiện (Nhóm 4):** Huỳnh Đăng Khoa & Đỗ Tuấn Kiệt  
- **Hình thức:** Báo cáo trực tuyến (Online)  
- **Mục đích:** Lời thoại văn nói tự nhiên, mượt mà, không đọc cú pháp code, dùng để copy trực tiếp vào ô **Notes (Ghi chú)** dưới từng Slide trong PowerPoint khi chiếu chế độ Presenter View.

---

## SLIDE 01: GIỚI THIỆU ĐỀ TÀI (01/10)

### Lời thoại (Speaker Note):
> "Dạ em xin kính chào Thầy Nguyễn Kim Duy cùng toàn thể các bạn đang theo dõi buổi báo cáo online ngày hôm nay.
> 
> Em tên là Đỗ Tuấn Kiệt, đại diện cho Nhóm 4 cùng với bạn Huỳnh Đăng Khoa, xin phép được báo cáo nội dung Chương 1 của đồ án môn học Phát triển ứng dụng di động với đề tài: **Xây dựng ứng dụng Android quản lý nhà trọ Roomzy**.
> 
> Trong buổi báo cáo hôm nay, nhóm em xin phép được trình bày qua 4 nội dung trọng tâm: Thứ nhất là thực trạng và bài toán thực tế; thứ hai là sơ đồ ca sử dụng và các chức năng hệ thống; thứ ba là thiết kế các màn hình giao diện; và cuối cùng là sơ đồ cơ sở dữ liệu SQLite được chuẩn hóa đạt chuẩn 3NF. Sau đây, em xin phép bắt đầu đi vào chi tiết bài toán ạ."

---

## SLIDE 02: MÔ TẢ BÀI TOÁN & MỤC TIÊU CỦA ROOMZY (02/10)

### Lời thoại (Speaker Note):
> "Dạ thưa Thầy, qua quá trình khảo sát thực tế tại các khu nhà trọ sinh viên và người đi làm, nhóm em nhận thấy các chủ trọ hiện nay vẫn quản lý chủ yếu theo cách truyền thống và gặp phải 4 vấn đề rất nan giải:
> 
> Một là, hồ sơ khách thuê còn rất rời rạc, ghi sổ tay hoặc lưu file bảng tính riêng lẻ nên rất dễ thất lạc và khó khăn khi cần đối chiếu thông tin làm tạm trú với địa phương.
> Hai là, việc báo hỏng hóc cơ sở vật chất qua tin nhắn thông thường rất dễ bị trôi tin, khiến việc sửa chữa chậm trễ và khách thuê không nắm được tiến độ xử lý.
> Ba là, việc ghi chỉ số điện nước cuối tháng hoàn toàn làm thủ công, chủ nhà phải đi từng phòng xem đồng hồ rồi tính nhẩm nên rất dễ xảy ra sai sót.
> Và bốn là, khách thuê không có công cụ xem lại lịch sử tiêu thụ điện nước của các tháng trước, chỉ nhận thông báo tổng tiền nên rất dễ nảy sinh nghi ngờ hoặc mâu thuẫn tài chính.
> 
> Xuất phát từ thực tế đó, **mục tiêu của Roomzy** là trở thành công cụ hỗ trợ toàn diện:
> - Giúp bên quản lý số hóa toàn bộ phòng trọ, hợp đồng, tự động tính tiền điện nước và phát hành hóa đơn chỉ với vài thao tác.
> - Giúp người thuê chủ động tra cứu hợp đồng, xem chi tiết từng khoản thu và gửi phản ánh hư hỏng kèm ảnh chụp hiện trường.
> - Đồng thời hệ thống chú trọng bảo mật với cơ chế xác thực OTP, mã hóa mật khẩu an toàn và phân quyền chặt chẽ giữa chủ nhà và khách thuê."

---

## SLIDE 03: BIỂU ĐỒ USE CASE TỔNG QUÁT (03/10)

### Lời thoại (Speaker Note):
> "Dạ trên màn hình là Biểu đồ ca sử dụng tổng quát của ứng dụng Roomzy. Hệ thống phục vụ cho 2 đối tượng người dùng chính:
> 
> - Phía bên trái là **Người thuê**: sử dụng tài khoản được cấp để đăng nhập, tra cứu hợp đồng thuê phòng, xem chi tiết hóa đơn tháng, theo dõi chỉ số điện nước và gửi phản ánh sự cố kỹ thuật.
> - Phía bên phải là **Quản lý** hay chủ trọ: có thể tự đăng ký tài khoản, quản lý danh sách phòng, hồ sơ khách thuê, lập hợp đồng mới, chốt số điện nước, xuất hóa đơn và theo dõi báo cáo thống kê doanh thu.
> 
> Ở khu vực trung tâm là các chức năng xác thực và dùng chung như đăng nhập, quên mật khẩu qua OTP, đổi mật khẩu và quản lý hồ sơ cá nhân. Mọi luồng xử lý đều được nhóm thiết kế chặt chẽ thông qua các ràng buộc nghiệp vụ bắt buộc đi kèm hoặc các chức năng mở rộng tùy chọn."

---

## SLIDE 04: CHỨC NĂNG THEO TÁC NHÂN (04/10)

### Lời thoại (Speaker Note):
> "Đi sâu vào chi tiết chức năng của từng đối tượng:
> 
> - Đối với **Người thuê**, ứng dụng cung cấp 5 chức năng thiết thực. Điểm đặc biệt là ở chức năng gửi phản ánh sự cố, người thuê có thể gửi mô tả bằng chữ hoặc chọn mở rộng thêm thao tác chụp ảnh hiện trường thực tế gửi cho chủ trọ để dễ hình dung mức độ hư hỏng.
> 
> - Đối với **Quản lý**, chủ trọ điều hành 9 chức năng xuyên suốt quá trình vận hành nhà trọ. Nhóm em đã cài đặt các quy tắc nghiệp vụ bắt buộc: ví dụ khi lập hợp đồng mới thì bắt buộc phải kiểm tra xem phòng đó còn trống hay không; khi ghi số điện nước thì hệ thống bắt buộc phải kiểm tra số mới lớn hơn hoặc bằng số cũ để tránh chủ trọ nhập nhầm; và khi lập hóa đơn thì tiền điện nước sẽ được hệ thống tự động tính toán dựa trên số lượng tiêu thụ thực tế.
> 
> - Còn ở nhóm **Xác thực**, quy trình quên mật khẩu bắt buộc phải đi qua bước nhập mã xác thực OTP gửi về điện thoại trước khi cho phép thiết lập mật khẩu mới, giúp bảo vệ an toàn cho tài khoản người dùng."

---

## SLIDE 05: GIAO DIỆN ỨNG DỤNG – PHÂN HỆ XÁC THỰC (05/10)

### Lời thoại (Speaker Note):
> "Dạ thưa Thầy, toàn bộ giao diện của Roomzy được thiết kế theo chuẩn Material Design 3 của Google, mang phong cách hiện đại và dễ thao tác trên màn hình điện thoại:
> 
> - Đầu tiên là **Màn hình Đăng nhập**: người dùng có thể linh hoạt đăng nhập bằng Tên tài khoản hoặc Số điện thoại. Sau khi bấm đăng nhập, hệ thống sẽ tự nhận diện người đó là chủ trọ hay người thuê để chuyển đến đúng trang chủ phù hợp.
> - Kế tiếp là **Màn hình Đăng ký**: dành riêng cho các chủ trọ mới, có sẵn tính năng kiểm tra tính hợp lệ của dữ liệu ngay khi nhập, ví dụ như số điện thoại phải đủ 10 số và mật khẩu phải đủ độ an toàn.
> - Và thứ ba là **Màn hình Xác thực OTP**: được thiết kế với 6 ô nhập mã số trực quan cùng đồng hồ đếm ngược hiệu lực trong vòng 5 phút, giúp quá trình khôi phục mật khẩu diễn ra thuận tiện và an toàn."

---

## SLIDE 06: GIAO DIỆN ỨNG DỤNG – PHÂN HỆ NGƯỜI THUÊ (06/10)

### Lời thoại (Speaker Note):
> "Tiếp theo là phân hệ giao diện dành cho khách thuê phòng:
> 
> - Bên trái là **Trang chủ người thuê**: vừa đăng nhập vào là khách sẽ thấy ngay số phòng mình đang ở, các nút bấm tắt và đặc biệt là tình trạng hóa đơn tháng này – đã đóng hay chưa đóng tiền.
> - Ở giữa là **Màn hình Chi tiết hóa đơn**: đây là điểm rất minh bạch của ứng dụng. Hóa đơn không chỉ báo tổng số tiền, mà bóc tách rõ ràng từng khoản: tiền phòng bao nhiêu, số điện dùng bao nhiêu ký, nước dùng bao nhiêu khối, tiền rác, tiền wifi đơn giá ra sao. Khách thuê nhìn vào là hiểu ngay số tiền mình cần thanh toán.
> - Bên phải là **Màn hình Hợp đồng**: lưu toàn bộ điều khoản thuê phòng, số tiền cọc đã đóng và ngày bắt đầu cũng như kết thúc hợp đồng để khách dễ đối chiếu khi cần."

---

## SLIDE 07: GIAO DIỆN ỨNG DỤNG – PHÂN HỆ QUẢN LÝ (07/10)

### Lời thoại (Speaker Note):
> "Dành cho chủ nhà trọ, giao diện được tối ưu để nắm bắt thông tin nhanh chóng:
> 
> - Đầu tiên là **Bảng điều khiển quản lý (Dashboard)**: đây là màn hình trung tâm, hiển thị nhanh các con số quan trọng nhất: bao nhiêu phòng còn trống, bao nhiêu phòng đang thuê, có bao nhiêu hóa đơn chưa thu tiền và bao nhiêu sự cố đang cần đi sửa chữa.
> - Màn hình thứ hai là **Báo cáo thống kê**: tổng hợp doanh thu thực tế đã thu được, số tiền còn nợ và tỷ lệ lấp đầy phòng trọ theo từng tháng.
> - Màn hình thứ ba là **Ghi chỉ số điện nước**: khi chủ nhà đi xem đồng hồ, màn hình sẽ hiện sẵn chỉ số tháng trước. Chủ nhà chỉ việc gõ số mới vào, ứng dụng sẽ tự động trừ ra sản lượng, nhân với đơn giá và lập ngay hóa đơn tháng cho phòng đó, giúp tiết kiệm rất nhiều thời gian ghi chép sổ sách."

---

## SLIDE 08: SƠ ĐỒ LIÊN KẾT MÀN HÌNH (08/10)

### Lời thoại (Speaker Note):
> "Dạ thưa Thầy, sơ đồ này thể hiện luồng điều hướng giữa toàn bộ 25 màn hình trong ứng dụng:
> 
> - Khởi đầu ứng dụng luôn là màn hình Đăng nhập. Nếu chưa có tài khoản, chủ trọ sẽ rẽ sang nhánh Đăng ký. Nếu quên mật khẩu, người dùng sẽ đi theo nhánh: nhập số điện thoại, sang xác nhận mã OTP, rồi đến đặt lại mật khẩu mới trước khi quay trở lại đăng nhập.
> - Điểm mấu chốt là sau khi đăng nhập thành công, ứng dụng sẽ phân luồng tự động:
>   + Nếu là người thuê, người dùng sẽ vào thẳng trang chủ người thuê để xem hợp đồng, xem hóa đơn và gửi báo hỏng.
>   + Nếu là chủ trọ, ứng dụng sẽ mở Bảng điều khiển quản lý. Đây là trạm điều hướng trung tâm kết nối trực tiếp đến 7 khu vực nghiệp vụ: quản lý phòng, quản lý khách thuê, hợp đồng, chốt điện nước, hóa đơn, giải quyết sự cố và xem báo cáo doanh thu.
> 
> Nhờ phân luồng rõ ràng như vậy, người dùng thuộc vai trò nào sẽ chỉ thao tác đúng các chức năng của vai trò đó, không bị rối rắm hay nhầm lẫn."

---

## SLIDE 09: CƠ SỞ DỮ LIỆU SQLITE & CHUẨN HÓA 3NF (09/10)

### Lời thoại (Speaker Note):
> "Dạ về phần cơ sở dữ liệu, ứng dụng Roomzy sử dụng SQLite nhúng trực tiếp trên Android, được thiết kế gồm 8 bảng dữ liệu quan hệ và đã được chuẩn hóa đạt chuẩn 3NF:
> 
> 1. **Bảng Tài khoản:** dùng để quản lý thông tin đăng nhập và phân định quyền hạn là Quản lý hay Người thuê. Bảng này cũng lưu mã xác thực OTP cùng thời hạn 5 phút để phục vụ việc lấy lại mật khẩu. Về bảo mật, toàn bộ mật khẩu đều được băm một chiều bằng thuật toán BCrypt kèm chuỗi muối ngẫu nhiên, nên kể cả khi trích xuất được file dữ liệu ra ngoài cũng không thể nào đọc được mật khẩu gốc.
> 
> 2. **Bảng Phòng trọ:** dùng để lưu danh sách các phòng thuộc sở hữu của từng chủ trọ, gồm số phòng, giá thuê gốc, diện tích, sức chứa tối đa và trạng thái phòng là đang trống, đang cho thuê hay đang bảo trì sửa chữa. Nhóm đã đặt ràng buộc để mỗi chủ trọ không thể tạo trùng số phòng với nhau.
> 
> 3. **Bảng Khách thuê:** dùng để quản lý lý lịch nhân thân của khách trọ gồm họ tên, số điện thoại, quê quán, ngày sinh và số Căn cước công dân 12 số duy nhất. Bảng này giúp chủ trọ nhanh chóng trích xuất thông tin khi cơ quan công an yêu cầu đăng ký tạm trú, đồng thời liên kết trực tiếp với tài khoản người dùng của khách.
> 
> 4. **Bảng Hợp đồng:** đóng vai trò như bản thỏa thuận pháp lý giữa một phòng trọ và người khách thuê đại diện. Bảng lưu ngày bắt đầu, ngày hết hạn thuê, số tiền đặt cọc giữ chỗ, chu kỳ đóng tiền theo từng tháng và trạng thái hợp đồng là còn hiệu lực hay đã thanh lý.
> 
> 5. **Bảng Dịch vụ:** dùng để lưu danh mục các khoản thu tiện ích do từng chủ trọ tự định giá, như tiền điện, nước, wifi, tiền rác hay giữ xe. Trong bảng có một cờ phân loại để phân biệt rõ dịch vụ nào tính theo số đồng hồ đo lường như điện nước, và dịch vụ nào thu phí cố định hàng tháng.
> 
> 6. **Bảng Hóa đơn:** dùng để theo dõi tổng số tiền cần thanh toán theo từng chu kỳ tháng của hợp đồng thuê. Bảng lưu tổng số tiền, trạng thái đã thanh toán hay chưa và ngày nộp tiền thực tế. Để đạt chuẩn 3NF, bảng này không lưu chỉ số điện nước để tránh trùng lặp dữ liệu, đồng thời có ràng buộc mỗi hợp đồng chỉ phát sinh đúng một hóa đơn trong một tháng.
> 
> 7. **Bảng Chi tiết hóa đơn:** đây là bảng bóc tách rõ từng dòng dịch vụ trong hóa đơn tổng. Với điện nước, bảng sẽ ghi nhận rõ chỉ số cũ, chỉ số mới và số lượng tiêu thụ thực tế. Điểm rất đặc biệt là nhóm lưu luôn đơn giá tại thời điểm lập hóa đơn vào bảng này. Nhờ lưu đơn giá tức thời, dữ liệu vừa đạt chuẩn 3NF không bị phụ thuộc bắc cầu, vừa đảm bảo sau này nếu chủ trọ có tăng giá điện nước thì các hóa đơn tháng cũ trong quá khứ vẫn giữ nguyên số tiền chuẩn xác.
> 
> 8. **Bảng Phản hồi:** là kênh tiếp nhận phản ánh hư hỏng cơ sở vật chất từ khách thuê gửi cho chủ nhà, lưu phòng bị sự cố, người gửi, tiêu đề, nội dung chi tiết, đường dẫn ảnh chụp hiện trường thực tế và tiến độ xử lý như chờ xử lý, đang sửa hay đã hoàn thành.
> 
> Bên cạnh đó, toàn bộ các câu lệnh truy vấn dữ liệu trong mã nguồn đều được truyền theo dạng tham số để chống hoàn toàn nguy cơ bị tấn công chèn mã độc SQL Injection. Đồng thời, mọi câu truy vấn của chủ trọ đều được khóa theo mã quản lý của người đó, đảm bảo chủ trọ này tuyệt đối không thể xem hay can thiệp vào phòng trọ của chủ trọ khác."

---

## SLIDE 10: PHÂN CÔNG THỰC HIỆN & LỜI KẾT (10/10)

### Lời thoại (Speaker Note):
> "Dạ thưa Thầy, để hoàn thành nội dung báo cáo Chương 1, hai thành viên trong nhóm đã có sự phân chia công việc rất cụ thể:
> 
> - Bạn **Huỳnh Đăng Khoa** giữ vai trò Trưởng nhóm kiêm phụ trách cơ sở dữ liệu: Bạn chịu trách nhiệm thiết kế mô hình CSDL SQLite chuẩn 3NF, xây dựng các giải pháp an toàn bảo mật mật khẩu BCrypt, chống SQL Injection, lập trình các lớp thao tác dữ liệu và phân hệ quản lý phòng trọ, chốt điện nước và hóa đơn.
> - Còn em là **Đỗ Tuấn Kiệt** giữ vai trò Thuyết trình và Báo cáo: Em chịu trách nhiệm khảo sát nghiệp vụ các ca sử dụng, thiết kế toàn bộ hệ thống giao diện theo chuẩn Material Design 3, lập trình phân hệ xác thực OTP, quản lý khách thuê, hợp đồng, báo cáo doanh thu và chuẩn bị tài liệu báo cáo.
> 
> Hiện tại nhóm cũng đã nạp sẵn một bộ dữ liệu mẫu đầy đủ gồm 2 chủ trọ, 60 khách thuê và 20 phòng trọ để phục vụ kiểm thử.
> 
> Phần trình bày Chương 1 của Nhóm 4 chúng em đến đây xin phép được kết thúc. Em xin chân thành cảm ơn Thầy Nguyễn Kim Duy cùng các bạn đã chú ý lắng nghe. Nhóm em rất mong nhận được những lời nhận xét, góp ý quý báu của Thầy để hoàn thiện đồ án tốt hơn trong Chương 2 ạ. Em xin kính mời Thầy đặt câu hỏi phản biện ạ!"

---

## TỔNG HỢP CÂU HỎI PHẢN BIỆN NHANH (Q&A REF)

Dành cho người thuyết trình đọc nhanh khi Giảng viên hỏi:

1. **Tại sao dùng SQLite cục bộ mà không dùng Firebase hay API online?**  
   $\rightarrow$ Dạ vì đồ án nhằm làm chủ kiến trúc cốt lõi của Android với SQLite và con trỏ Cursor; đồng thời giúp ứng dụng chạy ổn định ngay cả khi chủ trọ đi xuống tầng hầm chốt điện nước bị mất mạng. Sau này nếu cần đồng bộ đám mây thì nhóm chỉ việc bổ sung tầng gọi API mà không ảnh hưởng giao diện.

2. **Tại sao bảng Chi tiết hóa đơn lại lưu lại cột Đơn giá? Có bị thừa không?**  
   $\rightarrow$ Dạ không bị thừa mà rất cần thiết ạ. Vì giá điện nước hay dịch vụ có thể thay đổi theo thời gian. Nếu không lưu đơn giá lúc xuất hóa đơn, thì sau này chủ nhà đổi giá dịch vụ, các hóa đơn tháng cũ trong lịch sử sẽ bị nhảy sai số tiền. Lưu đơn giá dạng này vừa chuẩn 3NF vừa bảo toàn lịch sử chứng từ.

3. **Nhóm chống tấn công SQL Injection bằng cách nào?**  
   $\rightarrow$ Dạ nhóm tuyệt đối không cộng chuỗi lệnh SQL, mà 100% câu truy vấn đều dùng dấu hỏi chấm truyền qua mảng tham số, cùng các hàm chuẩn của Android như insert, update, delete để hệ thống tự động lọc mã độc.

4. **Nếu kẻ gian lấy được file database thì mật khẩu có bị lộ không?**  
   $\rightarrow$ Dạ hoàn toàn không ạ, vì mật khẩu đã được băm một chiều bằng thuật toán BCrypt kèm chuỗi muối ngẫu nhiên, không thể giải mã ngược lại được.

5. **Làm sao để chủ nhà này không xem lén được phòng của chủ nhà khác?**  
   $\rightarrow$ Dạ khi đăng nhập thành công, hệ thống lưu mã quản lý vào phiên làm việc. Mọi câu lệnh lấy danh sách phòng hay hóa đơn đều bắt buộc phải kèm điều kiện kiểm tra đúng mã quản lý đó, nên không thể xem dữ liệu của người khác được.
