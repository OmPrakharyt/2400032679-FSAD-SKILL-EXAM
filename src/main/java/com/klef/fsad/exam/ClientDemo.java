package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.List;

public class ClientDemo
{

public static void main(String[] args)
{

Configuration cfg=new Configuration();
cfg.configure("hibernate.cfg.xml");

SessionFactory sf=cfg.buildSessionFactory();
Session s=sf.openSession();

Transaction t=s.beginTransaction();

Transport tr=new Transport();

tr.setId(1);
tr.setName("Bus");
tr.setDate("13-03-2026");
tr.setStatus("Active");

s.save(tr);

t.commit();

System.out.println("Record Inserted");

Query q=s.createQuery("from Transport");

List<Transport> list=q.list();

for(Transport x:list)
{
System.out.println(x.getId()+" "+x.getName()+" "+x.getDate()+" "+x.getStatus());
}

s.close();
sf.close();

}

}