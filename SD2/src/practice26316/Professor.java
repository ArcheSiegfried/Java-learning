package practice26316;
import java.util.*;

public class Professor extends Employee implements Teacher{
	public ArrayList<String> subjects = new ArrayList<String>();
	
	public Professor() {
		super();
	}
	
	public Professor(String name,int s) {
		super(name,s);
	}
	
	public void addExpertise(String expertise) {
		subjects.add(expertise);
	}
	
	public void addTeachingCompetency(String expertise) {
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
