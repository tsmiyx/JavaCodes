package throwThrowsFinally;

public class FinallyEx {
	 public static void main(String[] args) {

	        try {
	            int a = 10, b = 0;
	            int c = a / b;
	            System.out.println(c);
	        } catch (ArithmeticException e) {
	            System.out.println("Exception occurred");
	        } finally {
	            System.out.println("This block always executes");
	        }

	    }
}
