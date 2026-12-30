package Task;

public class StaticMethodCallingAnotherStaticMethod {
	static int a=10;
	static int b=4;
	public static void  multiply() {
		int result=a*b;
		System.out.println("result="+ result);
	}
		public static void showResult() {
			multiply();
			System.out.println("calculation is done");
		}
	public static void main(String[] args) {
		showResult();
	}

}
