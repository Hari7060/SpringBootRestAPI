package com.hari.rest_demo.controller;

import com.hari.rest_demo.model.cloudvendor;
import org.springframework.web.bind.annotation.*;
import com.hari.rest_demo.service.cloudvendorservice;

import java.util.List;

@RestController
@RequestMapping("/cloudvendor")
public class cloudvendorcontroller {

    cloudvendorservice cloundvendorservice;
    public cloudvendorcontroller(cloudvendorservice cloundvendorservice) {
        this.cloundvendorservice = cloundvendorservice;
    }
    @GetMapping("{vendorId}")
    public cloudvendor GetCloudVendorDetails(@PathVariable("vendorId") String vendorId){
        return cloundvendorservice.GetCloudVendorDetails(vendorId);

    }

    @PostMapping
    public void AddCloudVendorDetails(@RequestBody cloudvendor vendor){
       cloundvendorservice.CreateCloudVendorDetails(vendor);
    }

    @PutMapping
    public void updateCloudVendorDetails(@RequestBody cloudvendor vendor){
        cloundvendorservice.UpdateCloudVendorDetails(vendor);
    }

    @DeleteMapping("{vendorId}")
    public void updateCloudVendorDetails(@PathVariable("vendorId") String vendorId){
        cloundvendorservice.DeleteCloudVendorDetails(vendorId);

    }

    @GetMapping("/all")
    public List<cloudvendor> getAllCloudVendors(){
        return cloundvendorservice.getAllCloudVendors();
    }
}
