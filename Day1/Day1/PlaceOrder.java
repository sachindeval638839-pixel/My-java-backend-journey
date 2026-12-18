package com.oops.abstraction1;

public class PlaceOrder 
{
  public void order()
  {
	  System.out.println("order details");
	  validitiyOrder();
	  saveOrder();
	  processOrder();
	 
  }
  private void validitiyOrder()
  {
	  System.out.println("validitiOrder(...)");
  }
  private void saveOrder()
  {
	  System.out.println("saveOrder()....");
  }
  private void processOrder()
  {
	  System.out.println("processOrder()....");
  }
}
