package com.hari.rest_demo.service.imp;
import java.util.List;
import com.hari.rest_demo.model.cloudvendor;
import com.hari.rest_demo.service.cloudvendorservice;
import com.hari.rest_demo.repository.cloudVendorRepo;
import org.springframework.stereotype.Service;

@Service
public class cloudvendorserviceimp implements cloudvendorservice {

    cloudVendorRepo cloudVendorRepo;
    public cloudvendorserviceimp(cloudVendorRepo cloudVendorRepo) {
        this.cloudVendorRepo = cloudVendorRepo;
    }
    // Implement the methods defined in the cloudvendorservice interface
    @Override
    public cloudvendor GetCloudVendorDetails(String vendorId) {
        // Logic to retrieve cloud vendor details by vendorId
        return cloudVendorRepo.findById(vendorId).get(); // Placeholder return statement
    }

    @Override
    public String CreateCloudVendorDetails(cloudvendor vendor) {
        // Logic to create a new cloud vendor
        cloudVendorRepo.save(vendor);
        return "Vendor created successfully"; // Placeholder return statement
    }

    @Override
    public String UpdateCloudVendorDetails(cloudvendor vendor) {
        // Logic to update existing cloud vendor details
        cloudVendorRepo.save(vendor);
        return "Vendor updated successfully"; // Placeholder return statement
    }

    @Override
    public String DeleteCloudVendorDetails(String vendorId) {
        // Logic to delete a cloud vendor by vendorId
        cloudVendorRepo.deleteById(vendorId);
        return "Vendor deleted successfully"; // Placeholder return statement
    }

    @Override
    public List<cloudvendor> getAllCloudVendors() {
        // Logic to retrieve all cloud vendors
        return cloudVendorRepo.findAll(); // Placeholder return statement
    }
}
