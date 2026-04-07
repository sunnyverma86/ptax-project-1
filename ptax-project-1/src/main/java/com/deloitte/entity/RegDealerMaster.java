package com.deloitte.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "reg_dealer_master", schema = "taxman")
public class RegDealerMaster {

	@Id
	@Column(name = "reg_dlr_mst_id")
	private Long regDlrMstId;

	@Column(name = "ack_no")
	private BigDecimal ackNo;

	@Column(name = "tin_grn")
	private String tinGrn;

	@Column(name = "dealer_id")
	private BigDecimal dealerId;

	@Column(name = "business_name")
	private String businessName;

	@Column(name = "bussiness_status")
	private String bussinessStatus;

	@Column(name = "pan_number_firm")
	private String panNumberFirm;

	@Column(name = "commencement_dt")
	private LocalDateTime commencementDt;

	@Column(name = "mfg_commencement_dt")
	private LocalDateTime mfgCommencementDt;

	@Column(name = "liability_date")
	private LocalDateTime liabilityDate;

	@Column(name = "app_date_trn_over")
	private BigDecimal appDateTrnOver;

	@Column(name = "estmtd_ann_trn_over")
	private BigDecimal estmtdAnnTrnOver;

	@Column(name = "acc_year_followed")
	private String accYearFollowed;

	@Column(name = "acc_lang")
	private String accLang;

	@Column(name = "comp_acc_yn")
	private String compAccYn;

	@Column(name = "created_by")
	private BigDecimal createdBy;

	@Column(name = "created_dt")
	private LocalDateTime createdDt;

	@Column(name = "updated_by")
	private BigDecimal updatedBy;

	@Column(name = "updated_dt")
	private LocalDateTime updatedDt;

	@Column(name = "bldg_name")
	private String bldgName;

	@Column(name = "locality")
	private String locality;

	@Column(name = "area")
	private String area;

	@Column(name = "town_city")
	private String townCity;

	@Column(name = "state_cd")
	private String stateCd;

	@Column(name = "country")
	private String country;

	@Column(name = "pin_code")
	private String pinCode;

	@Column(name = "mobile")
	private String mobile;

	@Column(name = "fax")
	private String fax;

	@Column(name = "email")
	private String email;

	@Column(name = "landline_no")
	private String landlineNo;

	@Column(name = "audit_trail_id")
	private String auditTrailId;

	@Column(name = "apl_middle_name")
	private String aplMiddleName;

	@Column(name = "apl_last_name")
	private String aplLastName;

	@Column(name = "apl_first_name")
	private String aplFirstName;

	@Column(name = "location_id")
	private BigDecimal locationId;

	@Column(name = "reg_status")
	private String regStatus;

	@Column(name = "tax_type_id")
	private BigDecimal taxTypeId;

	@Column(name = "cin_llpin")
	private String cinLlpin;

	@Column(name = "gstn")
	private String gstn;

	@Column(name = "apl_desig")
	private String aplDesig;

	@Column(name = "apl_father_first_name")
	private String aplFatherFirstName;

	@Column(name = "apl_father_middle_name")
	private String aplFatherMiddleName;

	@Column(name = "apl_father_last_name")
	private String aplFatherLastName;

	@Column(name = "member_assoc")
	private String memberAssoc;

	@Column(name = "no_copies_rc")
	private Integer noCopiesRc;

	@Column(name = "occupancy_status")
	private String occupancyStatus;

	@Column(name = "pan_iss_office")
	private String panIssOffice;

	@Column(name = "rc_eff_date")
	private LocalDateTime rcEffDate;

	@Column(name = "rc_apply_date")
	private LocalDateTime rcApplyDate;

	@Column(name = "regn_section")
	private String regnSection;

	@Column(name = "rc_issue_date")
	private LocalDateTime rcIssueDate;

	@Column(name = "dealer_type")
	private String dealerType;

	@Column(name = "ammend_eff_date")
	private LocalDateTime ammendEffDate;

	@Column(name = "rc_cancel_date")
	private LocalDateTime rcCancelDate;

	@Column(name = "rc_cancel_ord_date")
	private LocalDateTime rcCancelOrdDate;

	@Column(name = "tax_payable_date")
	private LocalDateTime taxPayableDate;

	@Column(name = "old_regn_no")
	private String oldRegnNo;

	@Column(name = "aadhar")
	private String aadhar;

	@Column(name = "remarks")
	private String remarks;

	@Column(name = "reg_refusal_dt")
	private LocalDateTime regRefusalDt;

	@Column(name = "aptce_formii_amount")
	private BigDecimal aptceFormiiAmount;

	@Column(name = "old_address")
	private String oldAddress;

	@Column(name = "appl_phone")
	private String applPhone;

	@Column(name = "appl_email")
	private String applEmail;

	@Column(name = "appl_addr")
	private String applAddr;

	@Column(name = "acbook_lang_other")
	private String acbookLangOther;

	@Column(name = "aed_annual_estimate")
	private BigDecimal aedAnnualEstimate;

	@Column(name = "jrd1_authority_remarks")
	private String jrd1AuthorityRemarks;

	@Column(name = "gst_migrated_yn")
	private String gstMigratedYn;

	@Column(name = "old_tin_no")
	private String oldTinNo;

	@Column(name = "ddc_status")
	private String ddcStatus;

	@Column(name = "form_id")
	private BigDecimal formId;

	@Column(name = "recv_mode")
	private String recvMode;

	@Column(name = "legacy_rc_eff_dt")
	private LocalDateTime legacyRcEffDt;

	@Column(name = "old_firm_address")
	private String oldFirmAddress;

	@Column(name = "legacy_create_by")
	private String legacyCreateBy;

	@Column(name = "legacy_update_by")
	private String legacyUpdateBy;

	@Column(name = "aptce_ref_no")
	private String aptceRefNo;

	@Column(name = "aptce_ref_dept")
	private String aptceRefDept;

	@Column(name = "ubin")
	private String ubin;

	@Column(name = "is_company")
	private String isCompany;
}
