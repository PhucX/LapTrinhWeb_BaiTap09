package vn.iotstar.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vn.iotstar.entity.UserInfo;

@Repository
public interface UserInfoRepository extends JpaRepository<UserInfo, Integer> {
    // Spring Data JPA sẽ tự động tạo một truy vấn để tìm kiếm UserInfo dựa trên trường 'name'.
    Optional<UserInfo> findByName(String username);
}