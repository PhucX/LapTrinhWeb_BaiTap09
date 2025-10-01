package vn.iotstar.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import vn.iotstar.config.UserInfoUserDetails; // Import lớp vừa tạo ở trên
import vn.iotstar.entity.UserInfo;
import vn.iotstar.repository.UserInfoRepository;

import java.util.Optional;

@Component
public class UserInfoService implements UserDetailsService {

    @Autowired
    private UserInfoRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Tìm kiếm thông tin người dùng trong DB
        Optional<UserInfo> userInfo = repository.findByName(username);

        // Nếu tìm thấy, chuyển đổi UserInfo thành UserDetails.
        // Nếu không, ném ra ngoại lệ.
        return userInfo.map(UserInfoUserDetails::new)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
    }
}