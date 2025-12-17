// in Danio constructor set superclass to 1
// in swim method return the string "Danio darting"
// in getOxygenConsumption method return the integer 12
package cop2251.spring25.week2.medina;

public class Danio extends Fish {

	public Danio() {
		super(1);
	}

	public String swim() {
		return "Danio darting";
	}

	public int getOxygenConsumption() {
		return 12;
	}

}
