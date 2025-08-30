package com.braggair888.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseSecurityFeatureDTO {

	private Integer ownerId;

	private Integer securityFeatureId;

	private Integer securityFeatureStatus;
	
	private Integer nextOrPrevious;
}

