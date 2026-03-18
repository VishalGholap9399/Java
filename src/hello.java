import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class hello {

	public static void main(String[] args) {
		
		Set<Integer>myset= new HashSet<>();
		myset.add(1);
		myset.add(2);
		myset.add(3);
		myset.add(4);
		myset.add(5);
		myset.add(1);
		
		System.out.println(myset);
		
		List<Integer>mylist = new ArrayList<>();
		
		mylist.add(1);
		mylist.add(2);
		mylist.add(3);
		mylist.add(4);
		mylist.add(5);
		mylist.add(1);
		
		System.out.println(mylist.get(0));
		System.out.println(mylist.toString());
		
		
		

	}

	public static void GetSS() {
	}

}
