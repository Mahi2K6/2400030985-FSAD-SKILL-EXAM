package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

public static void main(String[] args)
{

SessionFactory sf = new Configuration().configure().buildSessionFactory();
Session session = sf.openSession();

session.beginTransaction();

Inventory inv = new Inventory("mahidhar","cse","pass");

session.save(inv);

session.getTransaction().commit();

System.out.println("Record Inserted");

session.close();
sf.close();

}

}