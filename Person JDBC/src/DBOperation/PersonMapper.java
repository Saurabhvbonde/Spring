package DBOperation;


import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import Person.Person;
public class PersonMapper implements RowMapper<Person> {

	@Override
	public Person mapRow(ResultSet rs, int id) throws SQLException {
		Person p=new Person();
		p.setPid(rs.getInt("p_id"));
		p.setName(rs.getString("name"));
		p.setCity(rs.getString("city"));
		p.setAdhar(rs.getString("adhar"));
		p.setAnnual_income(rs.getInt("annual_income"));
		p.setEmail(rs.getString("email"));
		return p;
	}

}
