package tu.assign.pojo;

public class EmployeeComp implements Comparable<EmployeeComp>
{

	private int id ;
	private String firstname ;
	private String lastname ;
	
	
	public EmployeeComp(int id, String firstName, String lastName) {
        this.id = id;
        this.firstname = firstName;
        this.lastname = lastName;
    }
	
	// Natural ordering (by id)
    @Override
    public int compareTo(EmployeeComp other) {
        return Integer.compare(this.id, other.id);
    }
    
    @Override
    public String toString() {
        return id + " - " + firstname + " " + lastname;
    }

    // equals() & hashCode() for completeness
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EmployeeComp)) return false;
        EmployeeComp other = (EmployeeComp) o;
        return id == other.id &&
                firstname.equals(other.firstname) &&
                lastname.equals(other.lastname);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, firstname, lastname);
    }
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getLastname() {
		return lastname;
	}
	public void setLastname(String lastname) {
		this.lastname = lastname;
	}
	
	
}
