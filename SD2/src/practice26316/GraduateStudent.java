package practice26316;

import java.util.ArrayList;

public class GraduateStudent extends Student implements Teacher{
	public ArrayList<String> subjects = new ArrayList<String>();
	
	public GraduateStudent() {}
	
	public GraduateStudent(String name,int y) {
		super(name,y);
	}
	
	public void addSpecialization(String expertise) {
		subjects.add(expertise);
	}
	
	public boolean canTeach(String expertise_maybe_teach) {
		if (subjects.contains(expertise_maybe_teach)) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public String getName() {
		return this.name;
	}
}

