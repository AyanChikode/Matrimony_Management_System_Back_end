package com.Matrimony_Management_System_Backend.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Matrimony_Management_System_Backend.dtos.BioDataDto;
import com.Matrimony_Management_System_Backend.service.BioDataService;

@RestController
@RequestMapping("/api/biodata")
@CrossOrigin(origins = "*")
public class BiodataController {

    @Autowired
    private BioDataService biodataService;

    @PostMapping("/download")
    public ResponseEntity<byte[]> downloadBiodata(@RequestBody BioDataDto dto) {

        try {

            byte[] pdf = biodataService.generateBiodata(dto);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "biodata.pdf");

            return new ResponseEntity<>(pdf, headers, HttpStatus.OK);

        } catch (Exception e) {

            e.printStackTrace();

            throw e;
        }
    }
}