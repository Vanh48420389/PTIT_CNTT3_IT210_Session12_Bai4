Spring Boot hoạt động dựa trên triết lý "Convention over Configuration" (Quy ước thay vì Cấu hình).

Quản lý cấu hình mặc định: Các thông số mặc định (như port 8080, log level, cấu hình database mặc định...) được định nghĩa sẵn trong các file cấu hình nằm bên trong thư viện spring-boot-autoconfigure.jar. Khi ứng dụng khởi chạy, Spring Boot sẽ quét các thư viện có trong classpath và tự động nạp các cấu hình này thông qua các lớp @Configuration.

Nơi tìm danh sách cấu hình: * Bạn có thể tìm thấy danh sách đầy đủ tất cả các thuộc tính cấu hình (Common Application Properties) tại trang tài liệu chính thức của Spring: Spring Boot Common Application Properties.