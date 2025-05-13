package com.springboot.sqlserver.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "request_address")
public class Address {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "adno")
	private UUID adno;

	private int reqno;

	private String refId, aDDRESS, timestamp;

	public UUID getAdno() {
		return adno;
	}

	public void setAdno(UUID adno) {
		this.adno = adno;
	}

	public int getReqno() {
		return reqno;
	}

	public void setReqno(int reqno) {
		this.reqno = reqno;
	}

	public String getRefId() {
		return refId;
	}

	public void setRefId(String refId) {
		this.refId = refId;
	}

	public String getaDDRESS() {
		return aDDRESS;
	}

	public void setaDDRESS(String aDDRESS) {
		this.aDDRESS = aDDRESS;
	}

	public String getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}

	@Override
	public String toString() {
		return "Address [adno=" + adno + ", reqno=" + reqno + ", refId=" + refId + ", aDDRESS=" + aDDRESS
				+ ", timestamp=" + timestamp + "]";
	}
}
