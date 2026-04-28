package com.myCompany.tenant_service.service;

import com.myCompany.tenant_service.entity.Tenant;
import com.myCompany.tenant_service.repository.TenantRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;

import org.springframework.transaction.annotation.Transactional;



@Service
@RequiredArgsConstructor
@Slf4j
public class TenantService {

    private final TenantRepository tenantRepository;
    private final JdbcTemplate jdbcTemplate;


    @Transactional
    public Tenant createTenant(String tenantName){

        log.info("Starting tenant creation for {}",tenantName);

        String schemaName=
                "tenant_" +
                        tenantName.toLowerCase();

        log.info("Creating schema {}",schemaName);

        jdbcTemplate.execute(
                "CREATE SCHEMA IF NOT EXISTS "
                        +schemaName
        );

        log.info("Schema {} created successfully",schemaName);

        jdbcTemplate.execute(
                "CREATE TABLE IF NOT EXISTS "
                        +schemaName+
                        ".users("+
                        "id BIGSERIAL PRIMARY KEY,"+
                        "username VARCHAR(100),"+
                        "email VARCHAR(100))"
        );

        log.info("Users table created inside schema {}",schemaName);

        Tenant tenant=new Tenant();
        tenant.setTenantName(tenantName);
        tenant.setSchemaName(schemaName);
        tenant.setActive(true);
        Tenant saved=tenantRepository.save(tenant);

        log.info("Tenant saved with id {}",saved.getId());
        return saved;
    }



    public List<Tenant> getAllTenants(){

        log.info("Fetching all tenants");

        return tenantRepository.findAll();
    }

}