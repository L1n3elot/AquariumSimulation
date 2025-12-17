// in Cory constructor set superclass to 3
// in swim method return the string "Cory just hanging out"
// in getOxygenConsumption method return the integer 18
package cop2251.spring25.week2.medina;

public class Cory extends Fish {

	public Cory() {
		super(3);
	}

	public String swim() {
		return "Cory just hanging out";
	}

	public int getOxygenConsumption() {
		return 18;
	}
}
