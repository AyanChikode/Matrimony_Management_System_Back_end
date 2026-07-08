package com.Matrimony_Management_System_Backend.dtos;

import java.time.LocalDateTime;

import com.Matrimony_Management_System_Backend.entities.Caste;
import com.Matrimony_Management_System_Backend.entities.Customer;
import com.Matrimony_Management_System_Backend.entities.District;
import com.Matrimony_Management_System_Backend.entities.Religion;
import com.Matrimony_Management_System_Backend.entities.State;
import com.Matrimony_Management_System_Backend.entities.Subcaste;
import com.Matrimony_Management_System_Backend.entities.Taluka;
import com.Matrimony_Management_System_Backend.entities.Village;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CustomerProfileDto {

    @NotNull(message = "Customer is required")
    private Integer customer_id;

    @NotBlank(message = "Customer Name is required")
    @Size(min = 3, max = 100, message = "Customer Name must be between 3 and 100 characters")
    private String customerName;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Age must be at least 18")
    private Integer age;

    @NotBlank(message = "Gender is required")
    private String gender;

    @NotBlank(message = "Education is required")
    @Size(max = 100, message = "Education must not exceed 100 characters")
    private String education;

    @NotBlank(message = "Occupation is required")
    @Size(max = 100, message = "Occupation must not exceed 100 characters")
    private String occupation;

    private String profilePhoto;

    @NotNull(message = "Religion is required")
    private Integer religion_id;

    @NotNull(message = "Caste is required")
    private Integer caste_id;

    @NotNull(message = "Subcaste is required")
    private Integer subcaste_id;

    @NotNull(message = "State is required")
    private Integer state_id;

    @NotNull(message = "District is required")
    private Integer district_id;

    @NotNull(message = "Taluka is required")
    private Integer taluka_id;

    @NotNull(message = "Village is required")
    private Integer village_id;

    @NotBlank(message = "Marital Status is required")
    private String maritalStatus;

    @Size(max = 1000, message = "Bio must not exceed 1000 characters")
    private String bio;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @NotBlank(message = "Height is required")
    private String height;

    @NotNull(message = "Income is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Income must be greater than 0")
    private Double income;

    @NotBlank(message = "Phone Number is required")
    @Pattern(
        regexp = "^[6-9]\\d{9}$",
        message = "Phone Number must be a valid 10-digit Indian mobile number"
    )
    private String phoneNo;

    @NotBlank(message = "City is required")
    @Size(max = 100, message = "City must not exceed 100 characters")
    private String city;
}