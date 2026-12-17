package com.manireddy.employees;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity
@Table(name="employees", uniqueConstraints=@UniqueConstraint(name="uk_employee_email",columnNames="email"))
public class Employee {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false,length=100) private String name;
    @Column(nullable=false,length=254) private String email;
    @Column(nullable=false,length=80) private String department;
    @Column(nullable=false,length=100) private String jobTitle;
    @Column(nullable=false) private LocalDate hireDate;
    @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private Status status;
    protected Employee() {}
    Employee(EmployeeRequest r) { update(r); }
    void update(EmployeeRequest r) {
        name=r.name().trim(); email=r.email().trim().toLowerCase(java.util.Locale.ROOT);
        department=r.department().trim(); jobTitle=r.jobTitle().trim();
        hireDate=r.hireDate(); status=r.status();
    }
    public Long getId(){return id;}
    public String getName(){return name;}
    public String getEmail(){return email;}
    public String getDepartment(){return department;}
    public String getJobTitle(){return jobTitle;}
    public LocalDate getHireDate(){return hireDate;}
    public Status getStatus(){return status;}
    public enum Status { ACTIVE, INACTIVE }
}
