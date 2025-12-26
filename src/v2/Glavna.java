package v2;

import java.util.Scanner;

public class Glavna {
	public static void main ( String[] args ) {
		Promenlivite zbirni = new Promenlivite();
		Scanner t = new Scanner(System.in);
		
		
		System.out.print("Vnesi go prviot broj: ");
		zbirni.setX(t.nextInt());
		System.out.print("Vnesi go vtoriot broj: ");
		zbirni.setY(t.nextInt());
		zbirni.setZ(zbirni.getX() + zbirni.getY());
		
		System.out.println(zbirni.getZ());
	}

}
