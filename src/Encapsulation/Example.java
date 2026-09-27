package Encapsulation;

public class Example {
	public static void main(String[] args) {
		Tour tour = new Tour();
		Tour tour1 = new Tour();
		System.out.println(tour.hashCode());
		System.out.println(tour1.hashCode());
		
//		tour.setMembers(4);
//		tour.setMonthString("April");
//		
//		System.out.println(tour.getMembers());
//		System.out.println(tour.getMonthString());
	}
}


class Tour { 
	
	private String monthString;
	private int members;
	
	public String getMonthString() {
		return monthString;
	}
	
	public void setMonthString(String monthString) {
		this.monthString = monthString;
	}
	
	public int getMembers() {
		return members;
	}
	
	public void setMembers(int members) {
		this.members = members;
	}
}

