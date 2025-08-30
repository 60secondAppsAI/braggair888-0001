package com.braggair888.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class SecurityFeaturePageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<SecurityFeatureDTO> securityFeatures;
}





