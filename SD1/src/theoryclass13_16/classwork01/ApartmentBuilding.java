package theoryclass13_16.classwork01;

public class ApartmentBuilding extends Building {
	public int totalUnits;
	
	public ApartmentBuilding(Address address,int area,int totalUnits) {
		super(address,area);
		this.totalUnits = totalUnits;
	}

}
