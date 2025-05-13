package com.springboot.sqlserver.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "rationcard_variation")
public class RationCardVariationPojo {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "rno")
	private UUID rno;
	
	private String refId,timestamp;
	private String value,reportedDate;
	
	public UUID getRno() {
		return rno;
	}
	public void setRno(UUID rno) {
		this.rno = rno;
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
		return "RationCardVariationPojo [rno=" + rno + ", refId=" + refId + ", timestamp=" + timestamp + ", value="
				+ value + ", reportedDate=" + reportedDate + "]";
	}
	
}
