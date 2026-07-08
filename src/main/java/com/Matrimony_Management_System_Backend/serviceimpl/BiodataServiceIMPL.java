package com.Matrimony_Management_System_Backend.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.dtos.BioDataDto;
import com.Matrimony_Management_System_Backend.entities.Customer;
import com.Matrimony_Management_System_Backend.entities.CustomerProfile;
import com.Matrimony_Management_System_Backend.repositories.CustomerProfilerepository;
import com.Matrimony_Management_System_Backend.repositories.CustomerRepository;
import com.Matrimony_Management_System_Backend.security.PdfGeneratorUtil;
import com.Matrimony_Management_System_Backend.service.BioDataService;

@Service
public class BiodataServiceIMPL implements BioDataService {

	@Autowired
    private CustomerRepository customerRepository;
	
	@Autowired
	private CustomerProfilerepository customerProfilerepository;

    @Autowired
    private PdfGeneratorUtil pdfGeneratorUtil;

    public byte[] generateBiodata(BioDataDto bioDataDTO) {


    	CustomerProfile customerProfile = customerProfilerepository.findById(bioDataDTO.getCustomer_id())
    			.orElseThrow(() -> new RuntimeException("Profile not found"));
        try {
        	return pdfGeneratorUtil.generateBiodata(customerProfile);
		}catch (Exception e) {
		    e.printStackTrace();
		    throw new RuntimeException("Pdf Generation failed.", e);
		}
		
    }

}
