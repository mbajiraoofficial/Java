import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

	private static SessionFactory sessionFactory;
	
	static {
		try {
			sessionFactory=new Configuration()
					.configure("hibernate.cfg.xml")
					.buildSessionFactory();
		}
		catch(Exception ex)
		{
			System.out.println("Error While Getting Session Factory");
			ex.printStackTrace();
			System.out.println(ex);
		}
	}
	public static SessionFactory getSessionFactory()
	{
		return sessionFactory;
	}
	
	public static void Shutdown()
	{
		sessionFactory.close();
	}
}
