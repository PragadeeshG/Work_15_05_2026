package com.test1;

public class BigIDConsentRecord {
	private long consentId;
	private String dataSubjectId;
	private String consentType;
	private String consentSource;
	private String grantedDate;
	private String expiryDate;
	private String verifiedBy;
	private String status;

	public BigIDConsentRecord() {

	}

	public BigIDConsentRecord(long consentId, String dataSubjectId, String consentType, String consentSource,
			String grantedDate, String expiryDate, String verifiedBy, String status) {
		super();
		this.consentId = consentId;
		this.dataSubjectId = dataSubjectId;
		this.consentType = consentType;
		this.consentSource = consentSource;
		this.grantedDate = grantedDate;
		this.expiryDate = expiryDate;
		this.verifiedBy = verifiedBy;
		this.status = status;
	}

	public long getConsentId() {
		return consentId;
	}

	public void setConsentId(long consentId) {
		this.consentId = consentId;
	}

	public String getDataSubjectId() {
		return dataSubjectId;
	}

	public void setDataSubjectId(String dataSubjectId) {
		this.dataSubjectId = dataSubjectId;
	}

	public String getConsentType() {
		return consentType;
	}

	public void setConsentType(String consentType) {
		this.consentType = consentType;
	}

	public String getConsentSource() {
		return consentSource;
	}

	public void setConsentSource(String consentSource) {
		this.consentSource = consentSource;
	}

	public String getGrantedDate() {
		return grantedDate;
	}

	public void setGrantedDate(String grantedDate) {
		this.grantedDate = grantedDate;
	}

	public String getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(String expiryDate) {
		this.expiryDate = expiryDate;
	}

	public String getVerifiedBy() {
		return verifiedBy;
	}

	public void setVerifiedBy(String verifiedBy) {
		this.verifiedBy = verifiedBy;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
