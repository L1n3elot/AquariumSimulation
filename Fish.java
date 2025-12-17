// set zone as private integer type
// in Fish method with zone as parameter, initialize zone reference
// in getZone method return zone variable
// create abstract method getOxygenConsumption as public integer
// create abstract method swim as public string
package cop2251.spring25.week2.medina;

public abstract class Fish implements Comparable<Fish> {
	private int zone;

	public Fish(int zone) {
		this.zone = zone;
	}

	public int getZone() {
		return zone;
	}

	@Override // Implement the compareTo method defined in Comparable
	public int compareTo(Fish o) {
		if (getZone() > o.getZone())
			return 1;
		else if (getZone() < o.getZone())
			return -1;
		else
			return 0;
	}

	public abstract int getOxygenConsumption();

	public abstract String swim();
}