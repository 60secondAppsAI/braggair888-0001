package com.braggair888.dao;

import java.util.List;
import java.util.Date;

import com.braggair888.dao.GenericDAO;
import com.braggair888.domain.CancellationPolicy;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface CancellationPolicyDAO extends GenericDAO<CancellationPolicy, Integer> {
  
	List<CancellationPolicy> findAll();
	


}

