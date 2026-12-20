package Vector.com;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;
import java.util.Vector;

public class RetrivebjectByVector 
{
	public static void main(String[] args) 
	{
		
		List<String> s1 = new Vector<String>();
		
		s1.add("Hydrabad");
		s1.add("Pune");
		s1.add("Ameerpeth");
		s1.add("Thane");
		System.out.println("====================================");
		
		System.out.println("1) By using to toString method :");
		System.out.println(s1.toString());
		
		System.out.println("====================================");
		
		System.out.println("2) By using Ordinary For Loop");
		
		for(int i=0;i<s1.size();i++)
		{
			System.out.println(s1.get(i));
		}
		
		System.out.println("====================================");
		
		System.out.println("3) By using Enumeration method :");
		
		Enumeration<String> e1 = ((Vector<String>) s1).elements();
		
		while(e1.hasMoreElements())
		{
			System.out.println(e1.nextElement());
		}
		
		System.out.println("====================================");
		
		System.out.println("4) By using Iterator Inteface");
		
		Iterator<String> itr = s1.iterator();
		
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
		System.out.println("====================================");
		
		System.out.println("5. By using list Iterator Interface :");
		
		System.out.println("Forword Direction");
		
		ListIterator<String> listitr = s1.listIterator();
		while(listitr.hasNext())
		{
			System.out.println(listitr.next());
		}
		
		
		System.out.println();
		System.out.println("BackWord Direction ");
		
		while(listitr.hasPrevious())
		{
			System.out.println(listitr.previous());
		}
		
		System.out.println("====================================");
		
		System.out.println("6. By using forEach(Consumer ) method ");
		
		s1.forEach(city -> System.out.println(city));
		
		System.out.println("====================================");
		
		System.out.println("7. By using splitertor :");
		
		Spliterator<String> sp = s1.spliterator();
		
		sp.forEachRemaining(city -> System.out.println(city));	
		
		System.out.println("====================================");
		
		System.out.println("8. By using forEach loop");
		
		for(String str : s1)
		{
			System.out.println(str);
		}
		
		
		
		
		System.out.println("====================================");
		
		System.out.println("9 .Method Reference ");
		
		s1.forEach(IO::println);
		
		
	}

}
