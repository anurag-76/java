package week3Workshop3;

final class Name {
	
	private final String firstName;
	private final String lastName;
	
	Name(String firstName, String lastName){
		this.firstName = firstName;
		this.lastName = lastName;
	}
	
	public String getFirstName() {
		return this.firstName;
	}
	
	public String getLastName() {
		return this.lastName;
	}
	
	@Override
    public String toString() {
        return firstName +" "+ lastName;
    }

}
