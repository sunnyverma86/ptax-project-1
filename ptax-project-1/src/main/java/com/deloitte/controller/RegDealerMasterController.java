package com.deloitte.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import com.deloitte.entity.RegDealerMaster;
import com.deloitte.service.RegDealerMasterService;

import io.micrometer.core.instrument.MeterRegistry;

import java.util.List;

@RestController
@RequestMapping("/api/dealers")
public class RegDealerMasterController {

	private static final Logger log = LoggerFactory.getLogger(RegDealerMasterController.class);

	private final RegDealerMasterService service;
	private final MeterRegistry meterRegistry;

	// Constructor injection for service and metrics
	public RegDealerMasterController(RegDealerMasterService service, MeterRegistry meterRegistry) {
		this.service = service;
		this.meterRegistry = meterRegistry;
	}

	// Fetch all dealers (use carefully in production, prefer pagination)
	@GetMapping
	public List<RegDealerMaster> getAllDealers() {
		log.info("GET /api/dealers called to fetch all dealers");

		meterRegistry.counter("api.requests", "endpoint", "/api/dealers", "method", "GET").increment();

		List<RegDealerMaster> dealers = service.getAllDealers();
		log.debug("Number of dealers fetched: {}", dealers.size());

		if (dealers.isEmpty()) {
			log.warn("No dealers found in the database");
		}

		return dealers;
	}

	// Fetch dealer by ID
	@GetMapping("/{id}")
	public RegDealerMaster getDealerById(@PathVariable Long id) {
		log.info("GET /api/dealers/{} called", id);

		meterRegistry.counter("api.requests", "endpoint", "/api/dealers/{id}", "method", "GET").increment();

		RegDealerMaster dealer = service.getDealerById(id);
		if (dealer == null) {
			log.warn("Dealer not found for ID: {}", id);
		} else {
			log.debug("Dealer fetched: {}", dealer.getDealerId());
		}

		return dealer;
	}

	// Fetch dealers with pagination
	@GetMapping("/page-data")
	public Page<RegDealerMaster> getDealersByPage(@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size) {

		log.info("GET /api/dealers/page-data called with page={} and size={}", page, size);

		meterRegistry.counter("api.requests", "endpoint", "/api/dealers/page-data", "method", "GET").increment();

		Pageable pageable = PageRequest.of(page, size);
		Page<RegDealerMaster> dealerPage = service.getDealersPaginated(pageable);

		log.debug("Fetched {} dealers in current page out of total {} pages", dealerPage.getNumberOfElements(),
				dealerPage.getTotalPages());

		return dealerPage;
	}
}