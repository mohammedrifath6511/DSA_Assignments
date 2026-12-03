package nestedInterface;

public class B implements A.NestedInterface{
	
	@Override
	public int value(int num) {
		return num;
	}

}