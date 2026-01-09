package src.abstraction;

public class UserServiceImpl implements UserService, CommonService{
@Override
public void addUser() {
	System.out.println("Added success");
}
@Override
	public void deleteUser() {
	System.out.println("Deleted successfully");
	}
@Override
	public void print() {
	System.out.println("....PRINTING");
	}
}
