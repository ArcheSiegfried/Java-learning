package theoryclass.week1_4;

public class exercise1 {
	 public static void main(String[] args) {
       double a = 120;
        int qa = 2;
       double b = 80.5;
        int qb = 3;
       double c = 200;
        int qc = 1;
        
     double pricea = a*qa*0.9*1.08;
     double priceb = b*qb*0.9*1.08;
     double pricec = c*qc*0.9*1.08;
     
     System.out.println(pricea + priceb + pricec - 30);
	 }
}
