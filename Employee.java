 public class Employee{
 	//cirud using setters and getters;
 	private int id;
 	private String firstName;
 	private String lastName;
 	private String role;

 	public void setId(int id){
 		this.id = id;
 	}

 	public void setFirstName(String firstName){
 		this.firstName = firstName;
 	}

 	public void setLastName(String lastName){
 		this.lastName = lastName;
 	} 

 	public void setRole(String role){
 		this.role = role;
 	}

 	public int getId(){
 		return id;
 	}

 	public String getFirstName(){
 		return firstName;
 	}

 	public String getLastName(){
 		return lastName;
 	}

 	public String getRole(){
 		return role;
 	}
 }