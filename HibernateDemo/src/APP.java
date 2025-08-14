import org.hibernate.*;
import org.hibernate.query.Query;

import java.util.*;

import com.sample.User;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class APP {
	
	public static Scanner sc=new Scanner(System.in);
	
	public static void Insert()
	{
		System.out.println("Enter Name:");
		String name=sc.nextLine();
		
		System.out.println("Enter E-Mail:");
		String email=sc.nextLine();
		
		System.out.println("Enter City:");
		String city=sc.nextLine();
		
		Session session=HibernateUtil.getSessionFactory()
				.openSession();
		Transaction transaction=null;
		try {
			transaction=session.beginTransaction();
			User user=new User(0, name, email, city, 0);
			session.persist(user);
			transaction.commit();
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			if(transaction!=null)
			{
				transaction.rollback();
			}
		}
	}

	public static void Update()
	{
		System.out.println("Enter Id:");
		int id=sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter Name:");
		String name=sc.nextLine();
		
		System.out.println("Enter E-Mail:");
		String email=sc.nextLine();
		
		System.out.println("Enter City:");
		String city=sc.nextLine();
		
		Session session=HibernateUtil.getSessionFactory()
				.openSession();
		Transaction transaction=null;
		try {
			transaction=session.beginTransaction();
			User user=session.find(User.class, id);
			user.setName(name);
			user.setCity(city);
			user.setEmail(email);				
			
			transaction.commit();
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			if(transaction!=null)
			{
				transaction.rollback();
			}
		}
	}
	
	
	public static void Delete()
	{
		System.out.println("Enter Id:");
		int id=sc.nextInt();
		sc.nextLine();
		
		Session session=HibernateUtil.getSessionFactory()
				.openSession();
		Transaction transaction=null;
		try {
			transaction=session.beginTransaction();
			User user=session.find(User.class, id);
			if(user!=null)
			{
				session.remove(user);
			}			
			transaction.commit();
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			if(transaction!=null)
			{
				transaction.rollback();
			}
		}
	}
	
	
	public static void GetAllData()
	{		
		
		Session session=HibernateUtil.getSessionFactory()
				.openSession();
		try {
			Query<User> query=session.createQuery("from User",User.class);
			List<User> users=query.list();
			for(User us:users)
			{
				System.out.println(us);
			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
	}
	
	
	public static void GetAll()
	{		
		
		Session session=HibernateUtil.getSessionFactory()
				.openSession();
		try {
			CriteriaBuilder cb=session.getCriteriaBuilder();
			CriteriaQuery<User> cq=cb.createQuery(User.class);
			Root<User> root=cq.from(User.class);
			CriteriaQuery<User> allRecords= cq.select(root);
			List<User> users=session.createQuery(allRecords).getResultList();
			for(User user:users)
			{
				System.out.println(user);
			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
	}
	
	
	public static void GetById(int id)
	{		
		
		Session session=HibernateUtil.getSessionFactory()
				.openSession();
		try {
//			Query<User> query=session.createQuery("from User u where u.id=:uid"
//					,User.class)
//					.setParameter("uid",id);
//			List<User> users=query.list();
//			for(User us:users)
//			{
//				System.out.println(us);
//			}
			
			User user=session.createQuery("from User u where u.id=:uid"
					,User.class)
					.setParameter("uid",id)
					.getSingleResult();
			System.out.println(user);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
	}
	
	
	
	
	public static void main(String[] args) {
//		Insert();
		//Update();
//		GetAll();
		GetById(1);

	}

}
