package vn.iostar.springsecurity.web;

import vn.iostar.springsecurity.entity.Role;
import vn.iostar.springsecurity.entity.User;
import vn.iostar.springsecurity.repo.RoleRepository;
import vn.iostar.springsecurity.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthRestController {
    private final UserRepository userRepo;
    private final RoleRepository roleRepo;
    private final PasswordEncoder encoder;

    // { "username":"admin", "email":"a@a.com", "password":"123456", "role":"ADMIN" }
    @PostMapping("/register")
    public User register(@RequestBody RegReq req){
        if (userRepo.existsByUsername(req.username) || userRepo.existsByEmail(req.email))
            throw new RuntimeException("User/Email đã tồn tại");

        var roleName = ("ADMIN".equalsIgnoreCase(req.role) ? "ROLE_ADMIN" : "ROLE_USER");
        var role = roleRepo.findByName(roleName)
                .orElseGet(() -> roleRepo.save(Role.builder().name(roleName).build()));

        var u = User.builder()
                .username(req.username)
                .email(req.email)
                .password(encoder.encode(req.password))
                .roles(Set.of(role))
                .build();

        return userRepo.save(u);
    }

    record RegReq(String username, String email, String password, String role){}
}
