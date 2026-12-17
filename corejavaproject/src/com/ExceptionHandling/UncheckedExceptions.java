package com.ExceptionHandling;



public class UncheckedExceptions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10;
		int b=0;
		int[] arr = new int[4];

		String name = "Java is simple";

		try{
			String name1 = null;
			System.out.println(name.charAt(45));
			arr[4]=5;
			int c=a/b;

			System.out.println(c);
			
		}catch(NullPointerException e){
			System.out.println("Catch");
			System.err.println(e.getMessage());
			System.out.println(e.toString());
					
		}
		catch(ArithmeticException e){
			System.out.println("Catch");
		}
		catch(StringIndexOutOfBoundsException e){
			System.out.println("Catch");
			System.err.println(e.getMessage());
			System.out.println(e.toString());
					
		}finally {
			System.out.println("Gracefull Exception");
		}
	}

}
