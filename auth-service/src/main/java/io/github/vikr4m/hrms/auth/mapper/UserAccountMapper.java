package io.github.vikr4m.hrms.auth.mapper;
import io.github.vikr4m.hrms.auth.dto.UserResponse;
import io.github.vikr4m.hrms.auth.entity.UserAccount;
import org.springframework.stereotype.Component;

@Component
public class UserAccountMapper {

    public UserResponse toResponse(UserAccount userAccount){
        return new UserResponse(
                userAccount.getId(),
                userAccount.getUsername(),
                userAccount.getEmail(),
                userAccount.isEnabled(),
                userAccount.isAccountLocked()
        );
    }
}
