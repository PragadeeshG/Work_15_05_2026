package com.test1;

public class BigIdPrivacyPolicy {
	private long privacyPolicyId;
	private String policyName;
	private String policyVersion;
	private String policyOwner;
	private String applicableRegion;
	private String publishedDate;
	private String reviewDate;
	private String status;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public BigIdPrivacyPolicy() {

	}

	public BigIdPrivacyPolicy(long privacyPolicyId, String policyName, String policyVersion, String policyOwner,
			String applicableRegion, String publishedDate, String reviewDate, String status, String creationDate,
			String modifiedDate, String entityState) {
		super();
		this.privacyPolicyId = privacyPolicyId;
		this.policyName = policyName;
		this.policyVersion = policyVersion;
		this.policyOwner = policyOwner;
		this.applicableRegion = applicableRegion;
		this.publishedDate = publishedDate;
		this.reviewDate = reviewDate;
		this.status = status;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public long getPrivacyPolicyId() {
		return privacyPolicyId;
	}

	public void setPrivacyPolicyId(long privacyPolicyId) {
		this.privacyPolicyId = privacyPolicyId;
	}

	public String getPolicyName() {
		return policyName;
	}

	public void setPolicyName(String policyName) {
		this.policyName = policyName;
	}

	public String getPolicyVersion() {
		return policyVersion;
	}

	public void setPolicyVersion(String policyVersion) {
		this.policyVersion = policyVersion;
	}

	public String getPolicyOwner() {
		return policyOwner;
	}

	public void setPolicyOwner(String policyOwner) {
		this.policyOwner = policyOwner;
	}

	public String getApplicableRegion() {
		return applicableRegion;
	}

	public void setApplicableRegion(String applicableRegion) {
		this.applicableRegion = applicableRegion;
	}

	public String getPublishedDate() {
		return publishedDate;
	}

	public void setPublishedDate(String publishedDate) {
		this.publishedDate = publishedDate;
	}

	public String getReviewDate() {
		return reviewDate;
	}

	public void setReviewDate(String reviewDate) {
		this.reviewDate = reviewDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
