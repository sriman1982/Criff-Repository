package com.springboot.sqlserver.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "dl_variation")
public class DrivingLicenseVariationPojo {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "dno")
	private UUID dno;
	
	private String refId,timestamp;

	private String value,reportedDate;

	

	public UUID getDno() {
		return dno;
	}

	public void setDno(UUID dno) {
		this.dno = dno;
	}

	public String getRefId() {
		return refId;
	}

	public void setRefId(String refId) {
		this.refId = refId;
	}

	public String getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getReportedDate() {
		return reportedDate;
	}

	public void setReportedDate(String reportedDate) {
		this.reportedDate = reportedDate;
	}

	@Override
	public String toString() {
		return "DrivingLicenseVariationPojo [dno=" + dno + ", refId=" + refId + ", timestamp=" + timestamp + ", value="
				+ value + ", reportedDate=" + reportedDate + "]";
	}
	
}
