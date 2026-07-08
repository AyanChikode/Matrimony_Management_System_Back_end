package com.Matrimony_Management_System_Backend.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Matrimony_Management_System_Backend.dtos.BioDataDto;
import com.Matrimony_Management_System_Backend.service.BioDataService;

@RestController
@RequestMapping("/api/biodata")
@CrossOrigin
public class BiodataController {
	
	 @Autowired
	    private BioDataService biodataService;

	    @PostMapping("/download")
	    public ResponseEntity<byte[]> downloadBiodata(@RequestBody BioDataDto  bioDataDTO) {

	        byte[] pdf = biodataService.generateBiodata(bioDataDTO);

	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_PDF);
	        headers.setContentDispositionFormData("attachment", "biodata.pdf");

	        return new ResponseEntity<>(pdf, headers, HttpStatus.OK);
	    }
}
