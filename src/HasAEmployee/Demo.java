package HasAEmployee;

public class Demo {

	public static void main(String[] args) {
		
		Employee e = new Employee();
		
		e.setName("Rahul");
		e.setId(101);
		e.setAddress("salagare");
		
		Experience s = new Experience();
		s.setExperience(10);
		s.setPosition("manager");
		
		e.setEx(s);
		
		System.out.println(s.toString());
		
		System.out.println(e.getName());
		System.out.println(e.getId());
		System.out.println(e.getAddress());
		System.out.println(e.getEx().getExperience());
		System.out.println(e.getEx().getPosition());
	}
}
