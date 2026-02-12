package com.Jobs.Jobsa;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class controller {

    @Autowired
    SessionFactory sessionFactory;

    @PostMapping("add")
    public String add(){
       Session session=  sessionFactory.openSession();
       joblisting j1=new joblisting(1,"Java dev","35000","Ranjit");
        joblisting j2=new joblisting(2,"Python dev","30000","Raj");
        joblisting j3 =new joblisting(3,"php dev","25000","Tejas");
       session.save(j3);
       session.beginTransaction().commit();
       session.close();
       return "Successfully entered data";

    }

   @GetMapping("getdata")
    public joblisting getdata(){
         Session session = sessionFactory.openSession();
       joblisting joblisting = session.find(joblisting.class, 1);
       session.createQuery("select *from joblisting where employeer==raj");
        return joblisting;

   }
    @GetMapping ("postData1")
    public joblisting postdata1(){
        Session session = sessionFactory.openSession();
        joblisting joblistingobj = session.find(com.Jobs.Jobsa.joblisting.class,2);
        System.out.println(joblistingobj);
        return joblistingobj;
    }

}
