package com.deloitte.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.deloitte.entity.RegDealerMaster;

@Repository
public interface RegDealerMasterRepository extends JpaRepository<RegDealerMaster, Long> {

}