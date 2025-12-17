// in Tetra constructor set superclass to 2
// in swim method return the string "Tetra gliding"
// in getOxygenConsumption method return the integer 10
package cop2251.spring25.week2.medina;

public class Tetra extends Fish {
	
	public Tetra() {
		super(2);
	}

	public String swim() {
		return "Tetra gliding";
	}

	public int getOxygenConsumption() {
		return 10;
	}
}
