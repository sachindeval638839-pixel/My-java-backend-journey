package com.phonepay.payment;

public class Product
{
	public void oderDetails(String itemName,String address , String decs,int price,int gst)
	  { 
		  System.out.println("placeing order");
		  System.out.println("itemName :" +itemName);
		  System.out.println("addresss " + address);
		  System.out.println("decs " + decs);
		  
		  
		  int finalprice = price+(price*gst)/100;
		  
		  System.out.println("price : " + price);
		  System.out.println("gst " + gst);
		  System.out.println("finalprice : " +finalprice);
		  
		  
		   
	  }

}
