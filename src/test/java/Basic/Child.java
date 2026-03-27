package Basic;

public class Child  extends Parent{
	
	@Override
	public void nokia()
	{
		System.out.println("I am nokia from child");
	}
	@Override
	public void royalEnfield()
	{
		System.out.println("I am royalenfield from child");
	}
	@Override
	public void house()
	{
		System.out.println("I am house from child");
	}
	public static void main(String[] args) {
		Parent p=new Child();
		
	}

}