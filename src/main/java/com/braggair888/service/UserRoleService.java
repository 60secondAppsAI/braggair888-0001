package com.braggair888.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggair888.domain.UserRole;
import com.braggair888.dto.UserRoleDTO;
import com.braggair888.dto.UserRoleSearchDTO;
import com.braggair888.dto.UserRolePageDTO;
import com.braggair888.dto.UserRoleConvertCriteriaDTO;
import com.braggair888.service.GenericService;
import com.braggair888.dto.common.RequestDTO;
import com.braggair888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface UserRoleService extends GenericService<UserRole, Integer> {

	List<UserRole> findAll();

	ResultDTO addUserRole(UserRoleDTO userRoleDTO, RequestDTO requestDTO);

	ResultDTO updateUserRole(UserRoleDTO userRoleDTO, RequestDTO requestDTO);

    Page<UserRole> getAllUserRoles(Pageable pageable);

    Page<UserRole> getAllUserRoles(Specification<UserRole> spec, Pageable pageable);

	ResponseEntity<UserRolePageDTO> getUserRoles(UserRoleSearchDTO userRoleSearchDTO);
	
	List<UserRoleDTO> convertUserRolesToUserRoleDTOs(List<UserRole> userRoles, UserRoleConvertCriteriaDTO convertCriteria);

	UserRoleDTO getUserRoleDTOById(Integer userRoleId);



	
}
