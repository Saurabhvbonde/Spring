package DBOperation;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

import Person.Person;

public class DBOperationImpl implements DBOperationInterface {
		JdbcTemplate jd;
	
	public JdbcTemplate getJd() {
			return jd;
		}

		public void setJd(JdbcTemplate jd) {
			this.jd = jd;
		}

	@Override
	public int addPerson(Person p) {
		String qry="insert into person values("+p.getPid()+",'"+p.getName()+"','"+p.getCity()+"','"+p.getAdhar()+"',"+p.getAnnual_income()+",'"+p.getEmail()+"')";
		int  cnt=jd.update(qry);
		return cnt ;
	}

	@Override
	public int updatePerson(Person p) {
		String qry="update person set email='"+p.getEmail()+"',city='"+p.getCity()+"' where p_id="+p.getPid();
		int  cnt=jd.update(qry);
		return cnt ;
	}

	@Override
	public int deletePerson(int id) {
		String qry="delete from person where p_id="+id;
		int  cnt=jd.update(qry);
		return cnt ;
	}

	@Override
	public List<Person> displayList() {
		
		return jd.query("select * from person", new PersonMapper());
	}

}
