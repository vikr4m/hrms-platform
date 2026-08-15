package io.github.vikr4m.hrms.auth.service;

import io.github.vikr4m.hrms.auth.dto.LoginRequest;
import io.github.vikr4m.hrms.auth.dto.LoginResponse;
import io.github.vikr4m.hrms.auth.dto.UserResponse;
import io.github.vikr4m.hrms.auth.entity.Permission;
import io.github.vikr4m.hrms.auth.entity.Role;
import io.github.vikr4m.hrms.auth.exception.AuthenticationException;
import io.github.vikr4m.hrms.auth.mapper.UserAccountMapper;
import io.github.vikr4m.hrms.auth.security.JwtService;
import io.github.vikr4m.hrms.common.exception.BusinessException;
import io.github.vikr4m.hrms.common.exception.ErrorCode;
import io.github.vikr4m.hrms.auth.dto.RegisterUserRequest;
import io.github.vikr4m.hrms.auth.entity.UserAccount;
import io.github.vikr4m.hrms.auth.repository.UserAccountRepository;
import io.github.vikr4m.hrms.common.exception.ResourceAlreadyExistsException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserAccountService {

    private final UserAccountRepository userAccountRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserAccountMapper userAccountMapper;
    private final JwtService jwtService;

    public UserResponse register(RegisterUserRequest request) {
        if (userAccountRepository.existsByUsername(request.username())) {
            throw new ResourceAlreadyExistsException(
                    "Username is already in use."
            );
        }

        if (userAccountRepository.existsByEmail(request.email())) {
            throw new ResourceAlreadyExistsException(
                    "Email is already in use."
            );
        }

        String passwordHash = passwordEncoder.encode(request.password());

        UserAccount userAccount = new UserAccount(
                request.username(),
                request.email(),
                passwordHash
        );

        UserAccount savedUser = userAccountRepository.save(userAccount);

        return userAccountMapper.toResponse(savedUser);
    }

    @Transactional
    public LoginResponse login(LoginRequest request) {

        UserAccount user = userAccountRepository.findByUsernameOrEmail(request.identifier(), request.identifier())
                .orElseThrow(() ->
                        new AuthenticationException(
                                ErrorCode.AUTH_INVALID_CREDENTIALS
                        )
                );

        if (!user.isEnabled() || user.isAccountLocked()) {
            throw new AuthenticationException(
                    ErrorCode.AUTH_ACCESS_DENIED
            );
        }

        if (!passwordEncoder.matches(request.password(), user.getPasswordHash()
        )) {
            throw new AuthenticationException(
                    ErrorCode.AUTH_INVALID_CREDENTIALS
            );
        }

        Set<String> roles = user.getRoles()
                .stream()
                .map(Role::getName)
                .collect(Collectors.toSet());

        Set<String> permissions = user.getRoles()
                .stream()
                .flatMap(role -> role.getPermissions().stream())
                .map(Permission::getName)
                .collect(Collectors.toSet());


        String accessToken = jwtService.generateAccessToken(user.getId(),user.getUsername(),roles,permissions);

        return new LoginResponse(user.getId(), user.getUsername(), accessToken, "Bearer", 3600, roles, permissions
        );
    }

}
