package com.deloitte.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.deloitte.entity.RegDealerMaster;
import com.deloitte.repository.RegDealerMasterRepository;

import lombok.extern.log4j.Log4j2;

@Service
@Log4j2
public class RegDealerMasterService {

	private final RegDealerMasterRepository repository;

	public RegDealerMasterService(RegDealerMasterRepository repository) {
		this.repository = repository;
	}

	/**
	 * Fetch all dealers
	 */
	public List<RegDealerMaster> getAllDealers() {
		long startTime = System.currentTimeMillis();
		log.info("START: getAllDealers()");

		List<RegDealerMaster> dealers = repository.findAll();

		long duration = System.currentTimeMillis() - startTime;
		log.info("END: getAllDealers() | fetched {} dealers | executionTime={}ms", dealers.size(), duration);

		if (dealers.isEmpty()) {
			log.warn("No dealers found in the database");
		} else {
			log.debug("Sample dealer info: {}", dealers.size() > 0 ? dealers.get(0).toString() : "No sample available");
		}

		return dealers;
	}

	/**
	 * Fetch dealer by ID
	 */
	public RegDealerMaster getDealerById(Long id) {
		long startTime = System.currentTimeMillis();
		log.info("START: getDealerById(id={})", id);

		RegDealerMaster dealer = repository.findById(id).map(d -> {
			log.debug("Dealer found: {}", d.toString());
			return d;
		}).orElseGet(() -> {
			log.warn("Dealer not found for ID: {}", id);
			return null;
		});

		long duration = System.currentTimeMillis() - startTime;
		log.info("END: getDealerById(id={}) | executionTime={}ms", id, duration);

		return dealer;
	}

	/**
	 * Fetch dealers with pagination
	 */
	public Page<RegDealerMaster> getDealersPaginated(Pageable pageable) {
		long startTime = System.currentTimeMillis();
		log.info("START: getDealersPaginated(page={}, size={})", pageable.getPageNumber(), pageable.getPageSize());

		Page<RegDealerMaster> page = repository.findAll(pageable);

		long duration = System.currentTimeMillis() - startTime;
		log.info("END: getDealersPaginated(page={}, size={}) | fetched {} dealers | executionTime={}ms",
				pageable.getPageNumber(), pageable.getPageSize(), page.getNumberOfElements(), duration);

		if (page.isEmpty()) {
			log.warn("No dealers found in this page: page={}, size={}", pageable.getPageNumber(),
					pageable.getPageSize());
		} else {
			log.debug("First dealer in page: {}", page.getContent().get(0).toString());
		}

		return page;
	}
}