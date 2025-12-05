package com.example.demo.dao;

import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.bean.DataBean;

import jakarta.transaction.Transactional;
@Repository
public class AdminDao {
	@Autowired
private SessionFactory sessionFactory;
public int addData(DataBean db) {
	Session s=sessionFactory.openSession();
	Transaction t=s.beginTransaction();
	if(db!=null)
	{s.persist(db);
	t.commit();
	return 1;}
	else
		return 0;
}
public ArrayList<DataBean> showData() {
	Session s=sessionFactory.openSession();
	Transaction t=s.beginTransaction();
	ArrayList<DataBean> al=(ArrayList<DataBean>)s.createQuery("from DataBean").list();
	t.commit();
	return al;
}
public void deleteData(int id) {
	Session s=sessionFactory.openSession();
	Transaction t=s.beginTransaction();
	DataBean db=s.get(DataBean.class, id);
	s.remove(db);
	t.commit();
}
public void updateData(DataBean db) {
	Session s=sessionFactory.openSession();
	Transaction t=s.beginTransaction();
	s.persist(db);
	t.commit();
}

//	private JdbcTemplate jdbcTemplate;
//	int i=0;
//	public int addData(DataBean db) {
//		jdbcTemplate.execute("insert into data (name,age)values(?,?)",new PreparedStatementCallback<DataBean>()
//		{
//
//			@Override
//			public DataBean doInPreparedStatement(PreparedStatement ps) throws SQLException, DataAccessException {
//				// TODO Auto-generated method stub
//				ps.setString(1, db.getName());
//				ps.setInt(2,db.getAge());
//				i=ps.executeUpdate();
//				return db;
//			}
//			
//		});
//		return i;
//	}
//	public ArrayList<DataBean> showData() {
//		ArrayList<DataBean> al=new ArrayList<DataBean>();
//		jdbcTemplate.query("select * from data",new RowMapper<DataBean>()
//		{
//
//			@Override
//			public DataBean mapRow(ResultSet rs, int rowNum) throws SQLException {
//				// TODO Auto-generated method stub
//				DataBean db=new DataBean();
//				db.setId(rs.getInt(1));
//				db.setName(rs.getString(2));
//				db.setAge(rs.getInt(3));
//				al.add(db);
//				return db;
//			}	
//		});
//		return al;
//	}
}
