package Lessons.Constructor.Person;

public class Name
{
	private String firstName, lastName, initial;

	public Name()
	{
		/*
	    firstName = "";
	    lastName = "";
	    initial = "";
	    */
		this ("", "", "");  //calls a constructor with 3 parameters from the same class
	}

	public Name(String firstName, String initial, String lastName)
	{
		this.firstName = firstName;
		this.lastName = lastName;
		this.initial = initial;
	}

	public Name(String firstName, String lastName)
	{
		this.firstName = firstName;
		this.lastName = lastName;
	}

	public void setFirstName(String firstName)
	{
		this.firstName = firstName;
	}
	public String getFirstName()
	{
		return this.firstName;
	}
	public void setLastName(String lastName)
	{
		this.lastName = lastName;
	}
	public String getLastName()
	{
		return this.lastName;
	}
	public void setInitial(String initial)
	{
		this.initial = initial;
	}
	public String getInitial()
	{
		return this.initial;
	}

	public String toString()
	{
		if (initial == null)
			return (firstName + " " + lastName);
		else
			return (firstName + " " + initial + " " + lastName);
	}

	public boolean equals(Object obj)
	{
		Name n = (Name) obj;
		return (this.getFirstName() == n.firstName && this.getLastName() == n.getLastName() && this.getInitial() == n.getInitial());
	}
}
