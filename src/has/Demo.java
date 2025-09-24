package has;

public class Demo {

	public static void main(String[] args) {
	
		Student s = new Student();
		s.setName("asd");
		s.setRollNo(101);
		s.setAddress("salagare");
		s.setDegree("ELE");
		
		DegreeS d = new DegreeS();
		d.setUniversity(" Shivaji University , kolhapur ");
		d.setCGPA("6.40");
		
		s.setDeg(d);
		System.out.println(s.toString());
		
		System.out.println(s.getName());
		System.out.println(s.getRollNo());
		System.out.println(s.getAddress());
		System.out.println(s.getDegree());
		System.out.println(s.getDeg().getUniversity());
		System.out.println(s.getDeg().getCGPA());
	}
}
