package com.Matrimony_Management_System_Backend.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.dtos.BioDataDto;
import com.Matrimony_Management_System_Backend.entities.CustomerProfile;
import com.Matrimony_Management_System_Backend.repositories.CustomerProfilerepository;
import com.Matrimony_Management_System_Backend.security.PdfGeneratorUtil;
import com.Matrimony_Management_System_Backend.service.BioDataService;

@Service
public class BiodataServiceIMPL implements BioDataService {

    @Autowired
    private CustomerProfilerepository customerProfilerepository;

    @Autowired
    private PdfGeneratorUtil pdfGeneratorUtil;

    @Override
    public byte[] generateBiodata(BioDataDto dto) {

        CustomerProfile profile =
                customerProfilerepository
                .findById(dto.getProfileId())
                .orElseThrow(() -> new RuntimeException("Profile Not Found"));

        try {

            return pdfGeneratorUtil.generateBiodata(profile);

        } catch (Exception e) {

            throw new RuntimeException("PDF Generation Failed", e);

        }

    }

}