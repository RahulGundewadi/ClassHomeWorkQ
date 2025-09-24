package HasAEmployee;

public class Experience {

	private int experience;
	
	private String position;

	public int getExperience() {
		return experience;
	}

	public void setExperience(int experience) {
		this.experience = experience;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
	}

	@Override
	public String toString() {
		return "Experience [experience=" + experience + ", position=" + position + "]";
	}
}
