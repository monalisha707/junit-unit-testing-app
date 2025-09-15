package com.ait;

public class Contract {

	private String fname;

	private String lname;

	private String contractNo;

	public Contract() {

	}

	public Contract(String fname, String lname, String contractNo) {
		this.fname = fname;
		this.lname = lname;
		this.contractNo = contractNo;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getLname() {
		return lname;
	}

	public void setLname(String lname) {
		this.lname = lname;
	}

	public String getContractNo() {
		return contractNo;
	}

	public void setContractNo(String contractNo) {
		this.contractNo = contractNo;
	}

	public void validateFname() {
		if (this.fname.isBlank()) {
			throw new RuntimeException(" First name can not be blank");
		}
	}

	public void validateLname() {
		if (this.lname.isBlank()) {
			throw new RuntimeException("Last name can not be blank");
		}
	}

	public void validateContractNo() {
		if (this.contractNo.isBlank()) {
			throw new RuntimeException("contractNo can not be blank");
		}

		if (this.contractNo.length() != 10) {
			throw new RuntimeException("contractNo must be 10 digit ");

		}
		if (!this.contractNo.startsWith("0")) {
			throw new RuntimeException("contractNo must be starts with 0");

		}
	}

}
