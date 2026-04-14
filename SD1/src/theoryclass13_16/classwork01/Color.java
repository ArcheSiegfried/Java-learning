package theoryclass13_16.classwork01;

public class Color {
	
	public int r;
	public int g;
	public int b;
	public String colors;
	
	public Color(int r,int g,int b) {
		this.r = r;
		this.g = g;
		this.b = b;
	}
	
	public Color() {
	}
	
	public String getColorName() {
		if (r == 255 && g == 0 && b == 0) return "red";
        if (r == 0 && g == 255 && b == 0) return "green";
        if (r == 0 && g == 0 && b == 255) return "blue";
        if (r == 255 && g == 255 && b == 0) return "yellow";
        if (r == 0 && g == 0 && b == 0) return "black";
        if (r == 255 && g == 255 && b == 255) return "white";
        return null;
	}

}
