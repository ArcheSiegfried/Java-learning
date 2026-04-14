package theoryclass13_16.classwork01;
import java.util.Arrays;

public class Student {
	String name;
	int[] score = new int[5];
	
	public Student(String name,int[] score) {
		this.name = name;
		for (int i = 0 ; i < score.length ; i ++) {
			this.score[i] = score[i];
		}
	}
	
	public Student() {
		name = "aaa";
		score = new int[5];
	}
	
	public int[] shallowCopy(int[] score,int[] newscore) {
		for (int j = 0 ; j < score.length ; j ++) {
			newscore[j] = score[j];
		}
		return newscore;
	}
	
	public int[] deepCopy(int[] score,int[] newscore) {
		newscore = Arrays.copyOf(score, 5);
		return newscore;
	}
}


