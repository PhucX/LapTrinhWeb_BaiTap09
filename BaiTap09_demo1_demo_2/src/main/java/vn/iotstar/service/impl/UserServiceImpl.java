package vn.iotstar.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import vn.iotstar.entity.UserInfo;
import vn.iotstar.repository.UserInfoRepository;
import vn.iotstar.service.UserService; // Import interface

@Service // Annotation @Service được đặt ở lớp triển khai
public class UserServiceImpl implements UserService { // Triển khai từ interface

    private final UserInfoRepository repository;
    private final PasswordEncoder passwordEncoder;

    // Dùng constructor injection
    public UserServiceImpl(UserInfoRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override // Thêm annotation @Override
    public String addUser(UserInfo userInfo) {
        // Mã hóa mật khẩu trước khi lưu vào DB
        userInfo.setPassword(passwordEncoder.encode(userInfo.getPassword()));
        repository.save(userInfo);
        return "Thêm user thành công!";
    }
}