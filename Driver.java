
public class Driver {

	public static void main(String[] args)
	{


		String name=args[0];
		
		int quntitity=Integer.parseInt(args[1]);
		
		Order obj =new Order();
		
		obj.plascOrder(name, quntitity);

	}

}
