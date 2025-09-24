package has;

public class Student {

	private String Name;
	
	private int rollNo;
	
	private String Address;
	
	private String degree;

	private DegreeS deg;
	
	public DegreeS getDeg() {
		return deg;
	}

	public void setDeg(DegreeS deg) {
		this.deg = deg;
	}

	

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public String getAddress() {
		return Address;
	}

	public void setAddress(String address) {
		Address = address;
	}

	@Override
	public String toString() {
		return "Student [Name=" + Name + ", rollNo=" + rollNo + ", Address=" + Address + ", degree=" + degree + ", deg="
				+ deg + "]";
	}
	
}
