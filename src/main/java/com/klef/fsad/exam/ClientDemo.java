package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class ClientDemo 
{
 public static void main(String[] args) 
 {
  SessionFactory sf = new Configuration().configure().buildSessionFactory();
  Session s = sf.openSession();
  Transaction t = s.beginTransaction();

  // INSERT
//FIRST RECORD
Invoice i1 = new Invoice();
i1.setName("1");
i1.setDate("2026-05-02");
i1.setStatus("Paid");
s.save(i1);

//SECOND RECORD
Invoice i2 = new Invoice();
i2.setName("M");
i2.setDate("2026-05-02");
i2.setStatus("Pending");
s.save(i2);

t.commit();


  org.hibernate.query.Query<Invoice> q = s.createQuery("from Invoice", Invoice.class);
  List<Invoice> list = q.getResultList();

  for(Invoice inv : list)
  {
   System.out.println(inv.getId()+" "+inv.getName()+" "+inv.getStatus());
  }

  s.close();
  sf.close();
 }
}