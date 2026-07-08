package com.Matrimony_Management_System_Backend.service;

import java.util.List;

import com.Matrimony_Management_System_Backend.entities.ProfileInterest;

public interface ProfileInterestService {

    ProfileInterest saveProfileInterest(ProfileInterest profileInterest);

    List<ProfileInterest> getAllProfileInterests();

    ProfileInterest getProfileInterestById(Long id);

    void deleteProfileInterestById(Long id);

    List<ProfileInterest> getMutualMatches(Integer customerId);

}