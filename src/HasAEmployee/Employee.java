package HasAEmployee;

public class Employee {

		private String name;
		
		private int id;
		
		private String Address;

		private Experience ex;
		
		
		@Override
		public String toString() {
			return "Employee [name=" + name + ", id=" + id + ", Address=" + Address + ", ex=" + ex + "]";
		}

		public Experience getEx() {
			return ex;
		}

		public void setEx(Experience ex) {
			this.ex = ex;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public String getAddress() {
			return Address;
		}

		public void setAddress(String address) {
			Address = address;
		}
}
