Thiếu CascadeType.ALL lại gây ra lỗi trên vì:
Ta đang cố gắng lưu một đối tượng "Cha" đang tham chiếu đến các đối tượng "Con" chưa từng tồn tại trong Database
Mặc định, Hibernate sẽ không tự động lưu các đối tượng liên quan. Khi gọi session.save(prescription), Hibernate thấy danh sách details chứa các đối tượng mới nhưng nó không biết phải làm gì với chúng, dẫn đến xung đột và ném ra lỗi.

Tại sao nên dùng FetchType.LAZY cho danh sách chi tiết thuốc?
Cải thiện hiệu năng: Nếu dùng EAGER (Tải ngay), nếu chỉ muốn lấy thông tin cơ bản của đơn thuốc (như tên bệnh nhân, ngày kê), Hibernate vẫn sẽ cố gắng JOIN để lấy hết tất cả chi tiết thuốc, gây tốn bộ nhớ và chậm hệ thống.
Với LAZY, chi tiết thuốc chỉ được truy vấn từ DB khi và chỉ khi bạn thực sự gọi đến hàm lấy thông tin