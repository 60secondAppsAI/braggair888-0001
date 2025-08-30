package com.braggair888.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggair888.domain.GuestReview;
import com.braggair888.dto.GuestReviewDTO;
import com.braggair888.dto.GuestReviewSearchDTO;
import com.braggair888.dto.GuestReviewPageDTO;
import com.braggair888.dto.GuestReviewConvertCriteriaDTO;
import com.braggair888.service.GenericService;
import com.braggair888.dto.common.RequestDTO;
import com.braggair888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface GuestReviewService extends GenericService<GuestReview, Integer> {

	List<GuestReview> findAll();

	ResultDTO addGuestReview(GuestReviewDTO guestReviewDTO, RequestDTO requestDTO);

	ResultDTO updateGuestReview(GuestReviewDTO guestReviewDTO, RequestDTO requestDTO);

    Page<GuestReview> getAllGuestReviews(Pageable pageable);

    Page<GuestReview> getAllGuestReviews(Specification<GuestReview> spec, Pageable pageable);

	ResponseEntity<GuestReviewPageDTO> getGuestReviews(GuestReviewSearchDTO guestReviewSearchDTO);
	
	List<GuestReviewDTO> convertGuestReviewsToGuestReviewDTOs(List<GuestReview> guestReviews, GuestReviewConvertCriteriaDTO convertCriteria);

	GuestReviewDTO getGuestReviewDTOById(Integer guestReviewId);



	
}
