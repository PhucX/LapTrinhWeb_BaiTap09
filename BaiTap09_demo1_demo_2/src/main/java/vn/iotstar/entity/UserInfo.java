package vn.iotstar.entity; // Gói của bạn có thể khác

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity // Dùng để khai báo với Spring Boot rằng đây là 1 entity.
@Data // Tự động tạo getter và setter cho class.
@AllArgsConstructor // Tự động tạo constructor với tất cả các thuộc tính.
@NoArgsConstructor // Tự động tạo constructor rỗng.
public class UserInfo {

    @Id // Đánh dấu đây là khóa chính.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Giá trị của khóa chính sẽ được database tự động tạo.
    private int id;
    private String name;
    private String email;
    private String password;
    private String roles;
}