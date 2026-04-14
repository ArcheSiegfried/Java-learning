package theoryclass13_16.classwork01;

public class AlphaChannelColor extends Color {
	public int alpha;
	
	@Override
	public String getColorName() {
		if (r == 255 && g == 0 && b == 0) colors = "red";
        if (r == 0 && g == 255 && b == 0) colors = "green";
        if (r == 0 && g == 0 && b == 255) colors = "blue";
        if (r == 255 && g == 255 && b == 0) colors = "yellow";
        if (r == 0 && g == 0 && b == 0) colors = "black";
        if (r == 255 && g == 255 && b == 255) colors = "white";
        
        if (alpha < 100) {
            return "opaque" + " " + colors;
        } else if (alpha < 200) {
            return "semi-transparent" + " " + colors;
        } else {
            return "transparent" + colors;
        }
        
        
	}
}
