package com.Matrimony_Management_System_Backend.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConsultancyResponse {
	
	    private String name;

	   
	    private String email;


	    private String  phoneNo;

	    private String address;

	    private String consultancy_key;

	    private Integer created_by;
	    
		private String role; 

	    private String Password;
	    
	    private String token;

	    private String message;

}
