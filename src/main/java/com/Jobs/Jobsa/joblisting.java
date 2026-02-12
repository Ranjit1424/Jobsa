package com.Jobs.Jobsa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;


@Entity
public class joblisting {

    @Id
    private int jobid;
    private String jobname;
    private String salary;
    private String jobposted;

    public joblisting(int jobid, String jobname, String salary, String jobposted) {
        this.jobid = jobid;
        this.jobname = jobname;
        this.salary = salary;
        this.jobposted = jobposted;
    }

    public int getJobid() {
        return jobid;
    }

    public void setJobid(int jobid) {
        this.jobid = jobid;
    }

    public String getJobname() {
        return jobname;
    }

    public void setJobname(String jobname) {
        this.jobname = jobname;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public String getJobposted() {
        return jobposted;
    }

    public void setJobposted(String jobposted) {
        this.jobposted = jobposted;
    }

    @Override
    public String toString() {
        return "joblisting{" +
                "jobid=" + jobid +
                ", jobname='" + jobname + '\'' +
                ", salary='" + salary + '\'' +
                ", jobposted='" + jobposted + '\'' +
                '}';
    }

    public joblisting() {

    }
}
