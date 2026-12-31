package statementifall;

import java.util.*;
public class Checkpostive {

	public static void main(String[] args) 
	{
	    Scanner sc=new Scanner(System.in);
	    
	    System.out.println("inter a number");
	    int num =sc.nextInt();
	    
	    if(num>0)
	    {
	    	System.out.println( "postive number");
	    }
	    else if(num<0)
	    {
	    	System.out.println("negative number"+num);
	    }
	    else {
	    	
	    	System.out.println("zeo");
	    }
	   
	  
	}

}
