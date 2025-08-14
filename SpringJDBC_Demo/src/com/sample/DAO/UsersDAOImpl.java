package com.sample.DAO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.*;

import com.sample.Models.User;

@Repository
public class UsersDAOImpl implements UsersDAO {
	
	@Autowired
	JdbcTemplate jdbc;

	@Override
	public int Save(User user) {
		String query="INSERT INTO users (name,city,mobile) values (?,?,?)";
		return jdbc.update(query,user.getName(),user.getCity(),user.getMobile());			
	}

	@Override
	public int Update(User user) {
		String query="update users set name=?,city=?,mobile=? where id=?";
		return jdbc.update(query,user.getName(),user.getCity(),user.getMobile(),user.getId());

	}

	@Override
	public int Delete(int id) {
		return jdbc.update("DELETE FROM users where id=?",id);
	}

	@Override
	public User getById(int id) {
		return jdbc.queryForObject("select * from users where id=?",
				new UserRowMapper(),id);
	}

	@Override
	public List<User> getAll() {
		return jdbc.query("select * from users", new UserRowMapper());
	}

}

class UserRowMapper implements RowMapper<User>
{

	@Override
	public User mapRow(ResultSet rs, int rowNum) throws SQLException {
		int id=rs.getInt("id");
		String name=rs.getString("name");
		String city=rs.getString("city");
		String mobile=rs.getString("mobile");
		User user=new User(id,name,city,mobile);
		return user;
	}
	
}
