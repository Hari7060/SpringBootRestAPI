package com.hari.rest_demo.service;

import com.hari.rest_demo.model.cloudvendor;

import java.util.List;

public interface cloudvendorservice {
    public cloudvendor GetCloudVendorDetails(String vendorId);
    public String CreateCloudVendorDetails(cloudvendor vendor);
    public String UpdateCloudVendorDetails(cloudvendor vendor);
    public String DeleteCloudVendorDetails(String vendorId);
    public List<cloudvendor> getAllCloudVendors();
}
