package com.myCompany.tenant_service.controller;

import com.myCompany.tenant_service.entity.Tenant;
import com.myCompany.tenant_service.service.TenantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tenants")
@RequiredArgsConstructor
public class TenantController {

    private final TenantService tenantService;


    @PostMapping
    public ResponseEntity<Tenant> createTenant(
            @RequestParam String name){

        return ResponseEntity.ok(
                tenantService.createTenant(name)
        );

    }


    @GetMapping
    public List<Tenant> all(){
        return tenantService.getAllTenants();
    }

}
