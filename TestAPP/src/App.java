
public class App {

	public static void main(String[] args) {
		Employee emp=new Employee();
		emp.setId(1);
		emp.setName("Harry");
		emp.setLocation("Delhi");
		System.out.println(emp);
		
		Employee emp1=new Employee(2,"John","Mumbai");
		System.out.println(emp1);

	}

}
