package com.Matrimony_Management_System_Backend.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Matrimony_Management_System_Backend.Exception.DatabaseException;
import com.Matrimony_Management_System_Backend.Exception.ResourceNotFoundException;
import com.Matrimony_Management_System_Backend.entities.ProfileInterest;
import com.Matrimony_Management_System_Backend.repositories.ProfileInterestRepository;
import com.Matrimony_Management_System_Backend.service.ProfileInterestService;

@Service
public class ProfileInterestserviceIMPL implements ProfileInterestService {

    @Autowired
    private ProfileInterestRepository profileInterestRepository;

    @Override
    public ProfileInterest saveProfileInterest(ProfileInterest profileInterest) {

        try {
            return profileInterestRepository.save(profileInterest);
        } catch (Exception e) {
            throw new DatabaseException("Profile Interest Not Saved.");
        }

    }

    @Override
    public List<ProfileInterest> getAllProfileInterests() {

        return profileInterestRepository.findAll();

    }

    @Override
    public ProfileInterest getProfileInterestById(Long id) {

        return profileInterestRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Profile Interest not found with id : " + id));

    }

    @Override
    public void deleteProfileInterestById(Long id) {

        ProfileInterest interest = profileInterestRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Profile Interest not found with id : " + id));

        profileInterestRepository.delete(interest);

    }

    @Override
    public List<ProfileInterest> getMutualMatches(Integer customerId) {

        List<ProfileInterest> matches = new ArrayList<>();

        matches.addAll(
                profileInterestRepository.findByStatusAndFromCustomer_Id(
                        "ACCEPTED",
                        customerId));

        matches.addAll(
                profileInterestRepository.findByStatusAndToCustomer_Id(
                        "ACCEPTED",
                        customerId));

        return matches;

    }

}