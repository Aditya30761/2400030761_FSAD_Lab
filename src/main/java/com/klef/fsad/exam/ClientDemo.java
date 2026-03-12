
package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {

 public static void main(String[] args) {

  Configuration cfg=new Configuration();
  cfg.configure();

  SessionFactory sf=cfg.buildSessionFactory();
  Session session=sf.openSession();

  Transaction tx=session.beginTransaction();

  Movie m=new Movie();
  m.setName("Avengers");
  m.setDate("2019");
  m.setStatus("Released");

  session.save(m);
  tx.commit();

  System.out.println("Movie inserted successfully");

  session.beginTransaction();

  String hql="update Movie set name=?1,status=?2 where id=?3";

  Query q=session.createQuery(hql);
  q.setParameter(1,"Avengers Endgame");
  q.setParameter(2,"Super Hit");
  q.setParameter(3,1);

  int r=q.executeUpdate();
  session.getTransaction().commit();

  System.out.println("Rows updated: "+r);

  session.close();
  sf.close();
 }
}
