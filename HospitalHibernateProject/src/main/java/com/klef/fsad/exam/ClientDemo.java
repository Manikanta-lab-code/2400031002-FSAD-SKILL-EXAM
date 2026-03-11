package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;
import java.util.Scanner;

public class ClientDemo 
{

    public static void main(String[] args) 
    {

        Scanner sc = new Scanner(System.in);

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        System.out.println("1.Insert Record");
        System.out.println("2.View Record");

        int choice = sc.nextInt();

        if(choice == 1)
        {
            sc.nextLine();

            System.out.println("Enter Hospital Name:");
            String name = sc.nextLine();

            System.out.println("Enter Description:");
            String desc = sc.nextLine();

            System.out.println("Enter Status:");
            String status = sc.nextLine();

            Hospital h = new Hospital(name, desc, new Date(), status);

            session.persist(h);

            tx.commit();

            System.out.println("Record Inserted Successfully");
        }

        else if(choice == 2)
        {
            System.out.println("Enter Hospital ID:");
            int id = sc.nextInt();

            Hospital h = session.get(Hospital.class, id);

            if(h != null)
            {
                System.out.println("ID : " + h.getId());
                System.out.println("Name : " + h.getName());
                System.out.println("Description : " + h.getDescription());
                System.out.println("Date : " + h.getDate());
                System.out.println("Status : " + h.getStatus());
            }
            else
            {
                System.out.println("Record Not Found");
            }
        }

        session.close();
    }
}