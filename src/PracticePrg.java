
public class PracticePrg {

	
		public static void main(String args[]){
		int[]  numbers= {7,3,4,9,5};
		int count=0;
		System.out.println("First number: "+numbers[0]);
		System.out.println("Last number : "+numbers[4]);
		System.out.println("Array Elements in reverse order are as follows: "); 
		for(int i=numbers.length-1; i>=0; i--){
		   System.out.print(numbers[i]+"  "); 
		   count=count+numbers[i];
		}
		System.out.println();
		System.out.println("Count is : "+count);
		}
}
