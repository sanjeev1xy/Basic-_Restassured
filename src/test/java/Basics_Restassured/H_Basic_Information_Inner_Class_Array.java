package Basics_Restassured;

public class H_Basic_Information_Inner_Class_Array 
{
	private String firatName;
	private String lastName;
	private String id;
	private String desigation;
	private H_Address_Information_outer_class [] address;
	
	
	public String getFiratName() 
	{
		return firatName;
	}
	public void setFiratName(String firatName) 
	{
		this.firatName = firatName;
	}
	public String getLastName() 
	{
		return lastName;
	}
	public void setLastName(String lastName)
	{
		this.lastName = lastName;
	}
	public String getId() 
	{
		return id;
	}
	public void setId(String id) 
	{
		this.id = id;
	}
	public String getDesigation() 
	{
		return desigation;
	}
	public void setDesigation(String desigation) 
	{
		this.desigation = desigation;
	}
	public H_Address_Information_outer_class[] getAddress() 
	{
		return address;
	}
	public void setAddress(H_Address_Information_outer_class[] address)
	{
		this.address = address;
	}
	
}

