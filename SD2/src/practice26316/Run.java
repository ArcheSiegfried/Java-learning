package practice26316;
import java.util.*;

public class Run {

	public static void main(String[] args) {
		ArrayList<Person> people = new ArrayList<Person>();

		Professor Newton = new Professor("Isaac Newton", 85000); // it's possible to construct a professor by just giving name and salary
		Newton.addExpertise("calculus"); // this is how we can add expertise to professors
		Newton.addExpertise("optics");   
		Newton.addTeachingCompetency("geometry"); // this is how we can add teaching competency to professors

		people.add(Newton); 

		Professor Noether = new Professor("Emmy Noether", 90000);
		Noether.addExpertise("topology");
		Noether.addExpertise("algebra");
		Noether.addExpertise("dynamical systems");

		people.add(Noether);

		Professor Tao = new Professor("Terrence Tao", 85000);
		Tao.addExpertise("calculus");
		Tao.addExpertise("combinatorics");
		Tao.addTeachingCompetency("topology");

		people.add(Tao);

		people.add(new Staff("John Doe", 50000, "secretary"));              // staff have name, salary, and job description
		people.add(new Staff("Hanna Stein", 55000, "student coordinator"));

		UndergraduateStudent s1 = new UndergraduateStudent("Anna Ivanova", 2, "computer science"); // Anna Ivanova is a 2nd year student at the computer science department

		people.add(s1);

		GraduateStudent s2 = new GraduateStudent("Sarah Johnson", 1); 
		s2.addSpecialization("topology");

		people.add(s2);

		// calculating the total salary of the employees in the list:
		int total = 0;
		for(Person p : people) {
		    if(p instanceof Employee) {
		        Employee e = (Employee) p;
		        total += e.getSalary();
		    }
		}
		System.out.println("Total salary: " + total);

		System.out.println("\n\nThese are the people who can teach topology:");
		for(Person p : people) {
		    if(p instanceof Teacher) {
		        Teacher t = (Teacher) p;
		        if(t.canTeach("topology")) {
		            System.out.println(t.getName());
		        }
		    }
		}
}
}
