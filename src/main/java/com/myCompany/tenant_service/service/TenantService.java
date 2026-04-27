package com.myCompany.tenant_service.service;

import com.myCompany.tenant_service.entity.Tenant;
import com.myCompany.tenant_service.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class TenantService {

    private final TenantRepository tenantRepository;


    public @Nullable Tenant createTenant(String name) {
    }

    public List<Tenant> getAllTenants() {
    }
}
