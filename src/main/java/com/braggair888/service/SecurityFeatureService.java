package com.braggair888.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggair888.domain.SecurityFeature;
import com.braggair888.dto.SecurityFeatureDTO;
import com.braggair888.dto.SecurityFeatureSearchDTO;
import com.braggair888.dto.SecurityFeaturePageDTO;
import com.braggair888.dto.SecurityFeatureConvertCriteriaDTO;
import com.braggair888.service.GenericService;
import com.braggair888.dto.common.RequestDTO;
import com.braggair888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface SecurityFeatureService extends GenericService<SecurityFeature, Integer> {

	List<SecurityFeature> findAll();

	ResultDTO addSecurityFeature(SecurityFeatureDTO securityFeatureDTO, RequestDTO requestDTO);

	ResultDTO updateSecurityFeature(SecurityFeatureDTO securityFeatureDTO, RequestDTO requestDTO);

    Page<SecurityFeature> getAllSecurityFeatures(Pageable pageable);

    Page<SecurityFeature> getAllSecurityFeatures(Specification<SecurityFeature> spec, Pageable pageable);

	ResponseEntity<SecurityFeaturePageDTO> getSecurityFeatures(SecurityFeatureSearchDTO securityFeatureSearchDTO);
	
	List<SecurityFeatureDTO> convertSecurityFeaturesToSecurityFeatureDTOs(List<SecurityFeature> securityFeatures, SecurityFeatureConvertCriteriaDTO convertCriteria);

	SecurityFeatureDTO getSecurityFeatureDTOById(Integer securityFeatureId);



	
}
