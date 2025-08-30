package com.braggair888.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggair888.domain.HostReview;
import com.braggair888.dto.HostReviewDTO;
import com.braggair888.dto.HostReviewSearchDTO;
import com.braggair888.dto.HostReviewPageDTO;
import com.braggair888.dto.HostReviewConvertCriteriaDTO;
import com.braggair888.service.GenericService;
import com.braggair888.dto.common.RequestDTO;
import com.braggair888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface HostReviewService extends GenericService<HostReview, Integer> {

	List<HostReview> findAll();

	ResultDTO addHostReview(HostReviewDTO hostReviewDTO, RequestDTO requestDTO);

	ResultDTO updateHostReview(HostReviewDTO hostReviewDTO, RequestDTO requestDTO);

    Page<HostReview> getAllHostReviews(Pageable pageable);

    Page<HostReview> getAllHostReviews(Specification<HostReview> spec, Pageable pageable);

	ResponseEntity<HostReviewPageDTO> getHostReviews(HostReviewSearchDTO hostReviewSearchDTO);
	
	List<HostReviewDTO> convertHostReviewsToHostReviewDTOs(List<HostReview> hostReviews, HostReviewConvertCriteriaDTO convertCriteria);

	HostReviewDTO getHostReviewDTOById(Integer hostReviewId);



	
}
