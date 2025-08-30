package com.braggair888.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.braggair888.dao.GenericDAO;
import com.braggair888.service.GenericService;
import com.braggair888.service.impl.GenericServiceImpl;
import com.braggair888.dao.SecurityFeatureDAO;
import com.braggair888.domain.SecurityFeature;
import com.braggair888.dto.SecurityFeatureDTO;
import com.braggair888.dto.SecurityFeatureSearchDTO;
import com.braggair888.dto.SecurityFeaturePageDTO;
import com.braggair888.dto.SecurityFeatureConvertCriteriaDTO;
import com.braggair888.dto.common.RequestDTO;
import com.braggair888.dto.common.ResultDTO;
import com.braggair888.service.SecurityFeatureService;
import com.braggair888.util.ControllerUtils;


@Service
public class SecurityFeatureServiceImpl extends GenericServiceImpl<SecurityFeature, Integer> implements SecurityFeatureService {

    private final static Logger logger = LoggerFactory.getLogger(SecurityFeatureServiceImpl.class);

	@Autowired
	SecurityFeatureDAO securityFeatureDao;

	

	@Override
	public GenericDAO<SecurityFeature, Integer> getDAO() {
		return (GenericDAO<SecurityFeature, Integer>) securityFeatureDao;
	}
	
	public List<SecurityFeature> findAll () {
		List<SecurityFeature> securityFeatures = securityFeatureDao.findAll();
		
		return securityFeatures;	
		
	}

	public ResultDTO addSecurityFeature(SecurityFeatureDTO securityFeatureDTO, RequestDTO requestDTO) {

		SecurityFeature securityFeature = new SecurityFeature();

		securityFeature.setSecurityFeatureId(securityFeatureDTO.getSecurityFeatureId());

		securityFeature.setName(securityFeatureDTO.getName());

		securityFeature.setDescription(securityFeatureDTO.getDescription());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		securityFeature = securityFeatureDao.save(securityFeature);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<SecurityFeature> getAllSecurityFeatures(Pageable pageable) {
		return securityFeatureDao.findAll(pageable);
	}

	public Page<SecurityFeature> getAllSecurityFeatures(Specification<SecurityFeature> spec, Pageable pageable) {
		return securityFeatureDao.findAll(spec, pageable);
	}

	public ResponseEntity<SecurityFeaturePageDTO> getSecurityFeatures(SecurityFeatureSearchDTO securityFeatureSearchDTO) {
	
			Integer securityFeatureId = securityFeatureSearchDTO.getSecurityFeatureId(); 
 			String name = securityFeatureSearchDTO.getName(); 
 			String description = securityFeatureSearchDTO.getDescription(); 
 			String sortBy = securityFeatureSearchDTO.getSortBy();
			String sortOrder = securityFeatureSearchDTO.getSortOrder();
			String searchQuery = securityFeatureSearchDTO.getSearchQuery();
			Integer page = securityFeatureSearchDTO.getPage();
			Integer size = securityFeatureSearchDTO.getSize();

	        Specification<SecurityFeature> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, securityFeatureId, "securityFeatureId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<SecurityFeature> securityFeatures = this.getAllSecurityFeatures(spec, pageable);
		
		//System.out.println(String.valueOf(securityFeatures.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(securityFeatures.getTotalPages()));
		
		List<SecurityFeature> securityFeaturesList = securityFeatures.getContent();
		
		SecurityFeatureConvertCriteriaDTO convertCriteria = new SecurityFeatureConvertCriteriaDTO();
		List<SecurityFeatureDTO> securityFeatureDTOs = this.convertSecurityFeaturesToSecurityFeatureDTOs(securityFeaturesList,convertCriteria);
		
		SecurityFeaturePageDTO securityFeaturePageDTO = new SecurityFeaturePageDTO();
		securityFeaturePageDTO.setSecurityFeatures(securityFeatureDTOs);
		securityFeaturePageDTO.setTotalElements(securityFeatures.getTotalElements());
		return ResponseEntity.ok(securityFeaturePageDTO);
	}

	public List<SecurityFeatureDTO> convertSecurityFeaturesToSecurityFeatureDTOs(List<SecurityFeature> securityFeatures, SecurityFeatureConvertCriteriaDTO convertCriteria) {
		
		List<SecurityFeatureDTO> securityFeatureDTOs = new ArrayList<SecurityFeatureDTO>();
		
		for (SecurityFeature securityFeature : securityFeatures) {
			securityFeatureDTOs.add(convertSecurityFeatureToSecurityFeatureDTO(securityFeature,convertCriteria));
		}
		
		return securityFeatureDTOs;

	}
	
	public SecurityFeatureDTO convertSecurityFeatureToSecurityFeatureDTO(SecurityFeature securityFeature, SecurityFeatureConvertCriteriaDTO convertCriteria) {
		
		SecurityFeatureDTO securityFeatureDTO = new SecurityFeatureDTO();

		securityFeatureDTO.setSecurityFeatureId(securityFeature.getSecurityFeatureId());

		securityFeatureDTO.setName(securityFeature.getName());

		securityFeatureDTO.setDescription(securityFeature.getDescription());
		
		return securityFeatureDTO;
	}

	public ResultDTO updateSecurityFeature(SecurityFeatureDTO securityFeatureDTO, RequestDTO requestDTO) {
		
		SecurityFeature securityFeature = securityFeatureDao.getById(securityFeatureDTO.getSecurityFeatureId());
		
		securityFeature.setSecurityFeatureId(ControllerUtils.setValue(securityFeature.getSecurityFeatureId(), securityFeatureDTO.getSecurityFeatureId()));
		
		securityFeature.setName(ControllerUtils.setValue(securityFeature.getName(), securityFeatureDTO.getName()));
		
		securityFeature.setDescription(ControllerUtils.setValue(securityFeature.getDescription(), securityFeatureDTO.getDescription()));

        securityFeature = securityFeatureDao.save(securityFeature);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public SecurityFeatureDTO getSecurityFeatureDTOById(Integer securityFeatureId) {
	
		SecurityFeature securityFeature = securityFeatureDao.getById(securityFeatureId);
		
		SecurityFeatureConvertCriteriaDTO convertCriteria = new SecurityFeatureConvertCriteriaDTO();
		return(this.convertSecurityFeatureToSecurityFeatureDTO(securityFeature,convertCriteria));
	}

}
