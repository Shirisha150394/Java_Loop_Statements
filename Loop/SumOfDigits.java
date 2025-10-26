package Loop;

public class SumOfDigits {

	public static void main(String[] args) {
		int num=9162;
		int sum=0;
		while (num!=0)
		{  
			int dig=num%10;
			sum=sum+dig;
			num=num/10;
			
		}
		System.out.println(sum);

	}

}
