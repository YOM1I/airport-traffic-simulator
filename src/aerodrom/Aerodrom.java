package aerodrom;

public class Aerodrom {

	private String naziv;
	private String JTK;
	private double x;
	private double y;
	
	public Aerodrom(String naziv, String jTK, double x, double y) {
		//super();
		this.naziv = naziv;
		this.JTK = jTK;
		this.x = x;
		this.y = y;
	}
	
	public String getNaziv() {
		return naziv;
	}
	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}
	public String getJTK() {
		return JTK;
	}
	public void setJTK(String jTK) {
		JTK = jTK;
	}
	public double getX() {
		return x;
	}
	public void setX(double x) {
		this.x = x;
	}
	public double getY() {
		return y;
	}
	public void setY(double y) {
		this.y = y;
	}

	@Override
	public String toString() {
		return this.naziv + "|" + this.JTK + "|" + this.x + "|"  + this.y + '\n'; 
	}
	
	
	
	
}
