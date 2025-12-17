// set life variable to ArrayList as Fish type
// set capacity to as private integer type
// Create Aquarium constructor with width and height as parameter
//	 in constructor set capacity to reference the area
// in add method with instance of Fish as parameter
// 	set total integer to 0
//	for each element in life
//		calculate total oxygen consumption
//	if capacity is greater than or equal to added fish plus existing fish
//		add fish to ArrayList and return true
//		else return false
//	in getFish method return life ArrayList
//	in getNumberOfFish method return size of ArrayList
//	in empty method remove all elements from ArrayList
//	in watch method sort ArrayList and print strings from swim method in foreach loop
package cop2251.spring25.week2.medina;

import java.util.ArrayList;

public class Aquarium {
	ArrayList<Fish> life = new ArrayList<>();
	private int capacity;

	public Aquarium(int width, int length) {
		this.capacity = width * length;
	}

	public boolean add(Fish fish) {
		int total = 0;
		// calculate total existing oxygen consumption
		for (Fish e : life) {
			total += e.getOxygenConsumption();
		}
		// add fish to list if capacity is greater than or equal to added fish plus
		// existing fish
		if (capacity >= fish.getOxygenConsumption() + total) {
			life.add(fish);
			return true;
		} else {
			return false;

		}

	}

	public ArrayList<Fish> getFish() {
		return life;
	}

	public int getNumberOfFish() {
		return life.size();
	}

	public void empty() {
		life.removeAll(life);
	}

	public void watch() {
		java.util.Collections.sort(life);
		// display list of strings in ArrayList from the swim method
		for (Fish e : life) {
			System.out.println(e.swim());
		}

	}

}
