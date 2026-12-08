package com.supply_chain_easy.supply_chain_base_operations.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import com.supply_chain_easy.supply_chain_base_operations.enums.ApplicationCode;
import com.supply_chain_easy.supply_chain_base_operations.models.Company;
import com.supply_chain_easy.supply_chain_base_operations.models.Employee;
import com.supply_chain_easy.supply_chain_base_operations.models.Role;
import com.supply_chain_easy.supply_chain_base_operations.transformers.SystemTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CompanyService {

    private final RoleService roleService;
    private final EmployeeService employeeService;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public CompanyService(RoleService roleService,
                          EmployeeService employeeService,
                          PasswordEncoder passwordEncoder) {
        this.roleService = roleService;
        this.employeeService = employeeService;
        this.passwordEncoder = passwordEncoder;
    }

    public Employee createAdminUserForCompany(
            Company company,
            ApplicationCode applicationCode,
            String rawPassword) {

        Role adminRole = roleService.createAdminRole(company.getLegalName(), applicationCode);
        Employee adminUser = SystemTransformer.mapCompanyToAdminEmployee(company, adminRole);
        adminUser.setPassword(passwordEncoder.encode(rawPassword));

        return employeeService.save(adminUser);
    }
}
