package com.Matrimony_Management_System_Backend.service;

import com.Matrimony_Management_System_Backend.dtos.BioDataDto;

public interface BioDataService {

    byte[] generateBiodata(BioDataDto dto);

}