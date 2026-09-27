package ClassAndObjects;

public class Main {
	
	public static void main(String[] args) {
		
		Sports footballSports = new Sports(11, "NEYAMR", 45.5f);
		System.out.println(footballSports.person_Can_Play);
		System.out.println(footballSports.captain_Name);
		System.out.println(footballSports.half_Time);

		System.out.println();
		
		
		Sports cricketSports = new Sports();
		System.out.println(cricketSports.person_Can_Play);
		System.out.println(cricketSports.captain_Name);
		System.out.println(cricketSports.half_Time);
	}
	
	public static void greeting() {
		System.out.println("this is the imported method ");
	}

}


class Sports{
	int person_Can_Play;
	String captain_Name;
	float half_Time;
	
	
	
	void values_For_Instance_Varable() {
		
		this.person_Can_Play = 11;
		this.captain_Name = "Neyamr";
		this.half_Time = 42.4f;
	}
	
	Sports(int person, String captain, float time) {
		this.person_Can_Play = person;
		this.captain_Name = captain;
		this.half_Time = time;
		
	}
	
	Sports(){
		this(11, "ROHIT SHARMA", 12.3f);
	}
	
	private void finalized() {
		System.out.println("My obj is destroyed !!! ");

	}
	
}

