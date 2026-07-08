package com.Matrimony_Management_System_Backend.controllers;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Matrimony_Management_System_Backend.dtos.CustomerProfileDto;
import com.Matrimony_Management_System_Backend.entities.Caste;
import com.Matrimony_Management_System_Backend.entities.Customer;
import com.Matrimony_Management_System_Backend.entities.CustomerProfile;
import com.Matrimony_Management_System_Backend.entities.District;
import com.Matrimony_Management_System_Backend.entities.Religion;
import com.Matrimony_Management_System_Backend.entities.State;
import com.Matrimony_Management_System_Backend.entities.Subcaste;
import com.Matrimony_Management_System_Backend.entities.Taluka;
import com.Matrimony_Management_System_Backend.entities.Village;
import com.Matrimony_Management_System_Backend.repositories.CustomerProfilerepository;
import com.Matrimony_Management_System_Backend.service.CasteService;
import com.Matrimony_Management_System_Backend.service.CustomerService;
import com.Matrimony_Management_System_Backend.service.DistrictService;
import com.Matrimony_Management_System_Backend.service.ReligionService;
import com.Matrimony_Management_System_Backend.service.StateService;
import com.Matrimony_Management_System_Backend.service.SubcasteService;
import com.Matrimony_Management_System_Backend.service.TalukaService;
import com.Matrimony_Management_System_Backend.service.VillageService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/customerprofiles")
@CrossOrigin("*")
public class CustomerProfileController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private StateService stateService;

    @Autowired
    private DistrictService districtService;

    @Autowired
    private TalukaService talukaService;

    @Autowired
    private VillageService villageService;

    @Autowired
    private ReligionService religionService;

    @Autowired
    private CasteService casteService;

    @Autowired
    private SubcasteService subcasteService;

    @Autowired
    private CustomerProfilerepository customerProfilerepository;

    @PostMapping("/register")
    public ResponseEntity<CustomerProfile> saveCustomerProfile(
            @Valid @RequestBody CustomerProfileDto customerDto) {

        Customer customerEntity =
                customerService.getCustomerById(customerDto.getCustomer_id());

        State state =
                stateService.getStateById(customerDto.getState_id());

        District district =
                districtService.getDistrictById(customerDto.getDistrict_id());

        Taluka taluka =
                talukaService.getTalukaById(customerDto.getTaluka_id());

        Village village =
                villageService.getVillageById(customerDto.getVillage_id());

        Religion religion =
                religionService.getReligionById(customerDto.getReligion_id());

        Caste caste =
                casteService.getCasteById(customerDto.getCaste_id());

        Subcaste subcaste =
                subcasteService.getSubcasteById(customerDto.getSubcaste_id());

        CustomerProfile profile = new CustomerProfile();

        profile.setCustomer_id(customerEntity);
        profile.setCustomerName(customerDto.getCustomerName());
        profile.setAge(customerDto.getAge());
        profile.setGender(customerDto.getGender());
        profile.setEducation(customerDto.getEducation());
        profile.setOccupation(customerDto.getOccupation());
        profile.setProfilePhoto(customerDto.getProfilePhoto());

        profile.setReligion_id(religion);
        profile.setCaste_id(caste);
        profile.setSubcaste_id(subcaste);

        profile.setState_id(state);
        profile.setDistrict_id(district);
        profile.setTaluka_id(taluka);
        profile.setVillage_id(village);

        profile.setMaritalStatus(customerDto.getMaritalStatus());
        profile.setBio(customerDto.getBio());

        profile.setHeight(customerDto.getHeight());
        profile.setIncome(customerDto.getIncome());

        profile.setPhoneNo(customerDto.getPhoneNo());
        profile.setCity(customerDto.getCity());

        profile.setCreatedAt(LocalDateTime.now());
        profile.setUpdatedAt(LocalDateTime.now());

        CustomerProfile savedProfile =
                customerProfilerepository.save(profile);

        return new ResponseEntity<>(savedProfile, HttpStatus.CREATED);
    }
    
    @GetMapping("/list")
    public ResponseEntity<List<CustomerProfile>> getAllCustomerProfiles() {

        List<CustomerProfile> profiles = customerProfilerepository.findAll();

        return new ResponseEntity<>(profiles, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CustomerProfile> getCustomerProfileById( @PathVariable Integer id) {

        CustomerProfile profile = customerProfilerepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Customer Profile not found with id : " + id));

        return new ResponseEntity<>(profile, HttpStatus.OK);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<CustomerProfile> updateCustomerProfile(
            @PathVariable Integer id,
            @Valid @RequestBody CustomerProfileDto customerDto) {

        CustomerProfile profile = customerProfilerepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Customer Profile not found with id : " + id));

        Customer customerEntity =
                customerService.getCustomerById(customerDto.getCustomer_id());

        State state =
                stateService.getStateById(customerDto.getState_id());

        District district =
                districtService.getDistrictById(customerDto.getDistrict_id());

        Taluka taluka =
                talukaService.getTalukaById(customerDto.getTaluka_id());

        Village village =
                villageService.getVillageById(customerDto.getVillage_id());

        Religion religion =
                religionService.getReligionById(customerDto.getReligion_id());

        Caste caste =
                casteService.getCasteById(customerDto.getCaste_id());

        Subcaste subcaste =
                subcasteService.getSubcasteById(customerDto.getSubcaste_id());

        profile.setCustomer_id(customerEntity);
        profile.setCustomerName(customerDto.getCustomerName());
        profile.setAge(customerDto.getAge());
        profile.setGender(customerDto.getGender());
        profile.setEducation(customerDto.getEducation());
        profile.setOccupation(customerDto.getOccupation());
        profile.setProfilePhoto(customerDto.getProfilePhoto());

        profile.setReligion_id(religion);
        profile.setCaste_id(caste);
        profile.setSubcaste_id(subcaste);

        profile.setState_id(state);
        profile.setDistrict_id(district);
        profile.setTaluka_id(taluka);
        profile.setVillage_id(village);

        profile.setMaritalStatus(customerDto.getMaritalStatus());
        profile.setBio(customerDto.getBio());
        profile.setHeight(customerDto.getHeight());
        profile.setIncome(customerDto.getIncome());
        profile.setPhoneNo(customerDto.getPhoneNo());
        profile.setCity(customerDto.getCity());

        profile.setUpdatedAt(LocalDateTime.now());

        CustomerProfile updatedProfile =
                customerProfilerepository.save(profile);

        return new ResponseEntity<>(updatedProfile, HttpStatus.OK);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCustomerProfile(
            @PathVariable Integer id) {

        CustomerProfile profile = customerProfilerepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Customer Profile not found with id : " + id));

        customerProfilerepository.delete(profile);

        return new ResponseEntity<>(
                "Customer Profile deleted successfully",
                HttpStatus.OK);
    }
    
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<CustomerProfile> getProfileByCustomerId(
            @PathVariable Integer customerId) {

        CustomerProfile profile =
                customerProfilerepository
                        .findProfileByCustomerId(customerId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Profile not found for customer id : "
                                                + customerId));

        return ResponseEntity.ok(profile);
    }
}