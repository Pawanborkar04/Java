package Vector.com;

import java.util.Collections;
import java.util.Vector;

public class oldSortTechnique 
{
	public static void main(String[] args) 
	{
		Vector<Integer> listofNumber = new Vector<>();
		
		listofNumber.add(67);
		listofNumber.add(54);
		listofNumber.add(23);
		listofNumber.add(90);
		listofNumber.add(45);
		listofNumber.add(81);
		
		System.out.println("");
		System.out.println("====================================================");

		System.out.println("Maximum number :"+Collections.max(listofNumber));
		
		System.out.println("====================================================");

		System.out.println("Minimumm Number :"+Collections.min(listofNumber));
		
		System.out.println("====================================================");

		
		System.out.println("Sorting technique is Old Approatch ");
		System.out.println("Sort the Element in Assending Order : ");
		
		Collections.sort(listofNumber, (i1,i2)->i1.compareTo(i2));
		
		System.out.println(listofNumber);
		
		System.out.println("====================================================");

		System.out.println("Sort the Element in Descending Order : ");
		
		Collections.sort(listofNumber, (i1,i2)->i2.compareTo(i1));
		
		System.out.println(listofNumber);
		
		System.out.println("====================================================");

		System.out.println("New Sorting Technique :");
		
		System.out.println();
		
		listofNumber.sort((i1,i2)->i1.compareTo(i2));
		System.out.println("Sort Element in assending Order :"+listofNumber);
		
		System.out.println("====================================================");

		listofNumber.sort((i1,i2) -> i2.compareTo(i1));
		
		System.out.println("Sort Element in Descending Order :"+listofNumber);
	
		
		
		
		
	}

}
