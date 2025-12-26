package v1;

public class Glavna {
	public static void main ( String[] args ) {
		Promenlivite zbirni = new Promenlivite();
		
		zbirni.setX(16);
		zbirni.setY(32);
		zbirni.setZ(zbirni.getX() + zbirni.getY());
		
		System.out.println(zbirni.getZ());
	}
}
