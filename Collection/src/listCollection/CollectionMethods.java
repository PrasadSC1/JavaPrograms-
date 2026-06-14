package listCollection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionMethods {

	public static void main(String[] args) {
		List<Integer> list=new ArrayList();
		List<String>s=Collections.emptyList();
		
		System.out.println(s);
		
		list.add(10);
		list.add(40);
		list.add(60);
		list.add(20);
		list.add(20);
		
		Collections.sort(list);
	
		
		System.out.println(list);
	}

}
