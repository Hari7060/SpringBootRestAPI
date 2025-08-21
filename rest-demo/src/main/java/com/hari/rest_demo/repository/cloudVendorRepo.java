package com.hari.rest_demo.repository;

import com.hari.rest_demo.model.cloudvendor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface cloudVendorRepo extends JpaRepository<cloudvendor, String> {
    // This interface will automatically provide CRUD operations for cloudvendor entities
    // No additional methods are needed unless custom queries are required
}
