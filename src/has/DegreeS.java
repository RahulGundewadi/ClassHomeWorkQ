package has;

public class DegreeS {

	@Override
	public String toString() {
		return "DegreeS [University=" + University + ", CGPA=" + CGPA + "]";
	}

	private String University;
	
	private String CGPA;

	public String getUniversity() {
		return University;
	}

	public void setUniversity(String university) {
		University = university;
	}

	public String getCGPA() {
		return CGPA;
	}

	public void setCGPA(String cGPA) {
		CGPA = cGPA;
	}

	
	
}
