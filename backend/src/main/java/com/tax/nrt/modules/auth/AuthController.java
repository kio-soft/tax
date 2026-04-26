package com.tax.nrt.modules.auth;

import com.tax.nrt.common.ApiResponse;
import com.tax.nrt.modules.auth.dto.LoginRequest;
import com.tax.nrt.modules.auth.dto.LoginResponse;
import com.tax.nrt.modules.user.SysUser;
import com.tax.nrt.modules.user.SysUserRepository;
import com.tax.nrt.security.UserContextHolder;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final SysUserRepository userRepository;

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@RequestBody @Valid LoginRequest req) {
        return ApiResponse.ok(authService.login(req));
    }

    @GetMapping("/me")
    public ApiResponse<Map<String, Object>> me() {
        Long uid = UserContextHolder.get().getUserId();
        SysUser user = userRepository.findById(uid).orElseThrow();
        Map<String, Object> info = new HashMap<>();
        info.put("id", user.getId());
        info.put("username", user.getUsername());
        info.put("realName", user.getRealName());
        info.put("email", user.getEmail());
        info.put("phone", user.getPhone());
        info.put("role", user.getRole());
        info.put("lastLoginAt", user.getLastLoginAt());
        return ApiResponse.ok(info);
    }

    @PostMapping("/logout")
    public ApiResponse<Void> logout() {
        return ApiResponse.ok();
    }
}
