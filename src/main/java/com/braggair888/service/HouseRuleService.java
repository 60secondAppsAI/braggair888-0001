package com.braggair888.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggair888.domain.HouseRule;
import com.braggair888.dto.HouseRuleDTO;
import com.braggair888.dto.HouseRuleSearchDTO;
import com.braggair888.dto.HouseRulePageDTO;
import com.braggair888.dto.HouseRuleConvertCriteriaDTO;
import com.braggair888.service.GenericService;
import com.braggair888.dto.common.RequestDTO;
import com.braggair888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface HouseRuleService extends GenericService<HouseRule, Integer> {

	List<HouseRule> findAll();

	ResultDTO addHouseRule(HouseRuleDTO houseRuleDTO, RequestDTO requestDTO);

	ResultDTO updateHouseRule(HouseRuleDTO houseRuleDTO, RequestDTO requestDTO);

    Page<HouseRule> getAllHouseRules(Pageable pageable);

    Page<HouseRule> getAllHouseRules(Specification<HouseRule> spec, Pageable pageable);

	ResponseEntity<HouseRulePageDTO> getHouseRules(HouseRuleSearchDTO houseRuleSearchDTO);
	
	List<HouseRuleDTO> convertHouseRulesToHouseRuleDTOs(List<HouseRule> houseRules, HouseRuleConvertCriteriaDTO convertCriteria);

	HouseRuleDTO getHouseRuleDTOById(Integer houseRuleId);



	
}
