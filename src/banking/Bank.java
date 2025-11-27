package banking;

public class Bank {
	private String name;
	private long phno;
	private String email;
	private long aadharNo;
	private String Password;
	
	public String getname() {
		return name;
	}
	public void setname(String name) {
		this.name = name;
	}
	public long getphno() {
		return phno;
	}
	public void setphno(long phno) {
		this.phno=phno;
	}
	public String getemail() {
		return email;
	}
	public void setemail(String email) {
		this.email=email;
	}
	public long getaadharNo() {
		return aadharNo;
	}
	public void setaadharNo(long aadharNo) {
		this.aadharNo=aadharNo;
	}
	public String getPassword() {
		return Password;
	}
	public void setPassword(String Password) {
		this.Password=Password;
	}
}
