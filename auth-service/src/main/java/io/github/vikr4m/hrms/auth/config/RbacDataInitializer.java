package io.github.vikr4m.hrms.auth.config;

import io.github.vikr4m.hrms.auth.entity.Permission;
import io.github.vikr4m.hrms.auth.entity.Role;
import io.github.vikr4m.hrms.auth.entity.UserAccount;
import io.github.vikr4m.hrms.auth.repository.PermissionRepository;
import io.github.vikr4m.hrms.auth.repository.RoleRepository;
import io.github.vikr4m.hrms.auth.repository.UserAccountRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class RbacDataInitializer implements CommandLineRunner {

    private final PermissionRepository permissionRepository;
    private final RoleRepository roleRepository;
    private final UserAccountRepository userAccountRepository;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        //1. create permissions
        Permission userRead = createPermission("USER_READ", "Read user information");
        Permission userCreate = createPermission("USER_CREATE", "Create user");
        Permission userUpdate = createPermission("USER_UPDATE", "Update user information");
        Permission userDelete = createPermission("USER_DELETE", "Delete user ");

        Permission employeeRead = createPermission("EMPLOYEE_READ", "Fetch employee information");
        Permission employeeCreate = createPermission("EMPLOYEE_CREATE", "Create employee");
        Permission employeeUpdate = createPermission("EMPLOYEE_UPDATE", "Update employee");
        Permission employeeDelete = createPermission("EMPLOYEE_DELETE", "Delete employee");

        //2. create roles
        Role admin = createRole("ADMIN", "Full system administrator");
        Role hr = createRole("HR", "Human resources administrator");
        Role employee = createRole("EMPLOYEE", "Standard employee");

        //3. assigning permissions to role
        admin.addPermission(userRead);
        admin.addPermission(userCreate);
        admin.addPermission(userUpdate);
        admin.addPermission(userDelete);

        admin.addPermission(employeeRead);
        admin.addPermission(employeeCreate);
        admin.addPermission(employeeUpdate);
        admin.addPermission(employeeDelete);

        hr.addPermission(employeeRead);
        hr.addPermission(employeeCreate);
        hr.addPermission(employeeUpdate);

        employee.addPermission(employeeRead);

        roleRepository.save(admin);
        roleRepository.save(hr);
        roleRepository.save(employee);

        userAccountRepository.findByUsername("vikram")
                .ifPresent(user -> assignAdminRole(user, admin));
    }

    private Role createRole(String name, String description) {
        return roleRepository.findByName(name)
                .orElseGet(() ->
                        roleRepository.save(
                                new Role(name, description)
                        ));
    }


    private Permission createPermission(String name, String description) {
        return permissionRepository.findByName(name)
                .orElseGet(() ->
                        permissionRepository.save(
                                new Permission(name, description)
                        )
                );
    }

    private void assignAdminRole(UserAccount user, Role admin) {
        if (!user.getRoles().contains(admin)) {
            user.addRole(admin);
            userAccountRepository.save(user);
        }
    }
}
