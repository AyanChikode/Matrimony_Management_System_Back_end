package com.Matrimony_Management_System_Backend.service;

import com.Matrimony_Management_System_Backend.Response.EmailResponse;
import com.Matrimony_Management_System_Backend.dtos.EmailRequestDTO;

public interface EmailSendService {

	EmailResponse adminmail(EmailRequestDTO emailRequestDTO );
	EmailResponse customermail(EmailRequestDTO emailRequestDTO );
//	EmailResponse cumail(EmailRequestDTO emailRequestDTO );


}
