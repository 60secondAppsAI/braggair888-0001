package com.braggair888.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.braggair888.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.braggair888.domain.SecurityFeature;
import com.braggair888.dto.SecurityFeatureDTO;
import com.braggair888.dto.SecurityFeatureSearchDTO;
import com.braggair888.dto.SecurityFeaturePageDTO;
import com.braggair888.service.SecurityFeatureService;
import com.braggair888.dto.common.RequestDTO;
import com.braggair888.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/securityFeature")
@RestController
public class SecurityFeatureController {

	private final static Logger logger = LoggerFactory.getLogger(SecurityFeatureController.class);

	@Autowired
	SecurityFeatureService securityFeatureService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<SecurityFeature> getAll() {

		List<SecurityFeature> securityFeatures = securityFeatureService.findAll();
		
		return securityFeatures;	
	}

	@GetMapping(value = "/{securityFeatureId}")
	@ResponseBody
	public SecurityFeatureDTO getSecurityFeature(@PathVariable Integer securityFeatureId) {
		
		return (securityFeatureService.getSecurityFeatureDTOById(securityFeatureId));
	}

 	@RequestMapping(value = "/addSecurityFeature", method = RequestMethod.POST)
	public ResponseEntity<?> addSecurityFeature(@RequestBody SecurityFeatureDTO securityFeatureDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = securityFeatureService.addSecurityFeature(securityFeatureDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/securityFeatures")
	public ResponseEntity<SecurityFeaturePageDTO> getSecurityFeatures(SecurityFeatureSearchDTO securityFeatureSearchDTO) {
 
		return securityFeatureService.getSecurityFeatures(securityFeatureSearchDTO);
	}	

	@RequestMapping(value = "/updateSecurityFeature", method = RequestMethod.POST)
	public ResponseEntity<?> updateSecurityFeature(@RequestBody SecurityFeatureDTO securityFeatureDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = securityFeatureService.updateSecurityFeature(securityFeatureDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
