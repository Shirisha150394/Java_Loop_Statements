package Loop;

public class Palindrome {

	public static void main(String[] args) {
		int num=191;
		int originalNum=num;
		int reverseNum=0;
		int remainder;
		while(num!=0)
		{
			
			remainder=num%10;
			reverseNum=reverseNum*10+remainder;
			num=num/10;
		}
		if(originalNum==reverseNum)
		{
			System.out.println(originalNum + "is palindrome");
		}
		else {
			System.out.println(originalNum + "not palindrome");
		}
		}	
		

}
