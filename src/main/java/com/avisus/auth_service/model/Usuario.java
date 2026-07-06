package com.avisus.auth_service.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "users")
public class  Usuario {

    //pra el autoincrement del id
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    //
    @Column(nullable = false, unique = true)
    private String email;
    //
    @Column(nullable = false)
    private String password;
    //
    private String role;



    public  Usuario(){

    }


    //get
    public long getId() {
        return id;
    }


    //set
    public void setId(long id) {
        this.id = id;
    }


    //get
    public String getName() {
        return name;
    }


    //set
    public void setName(String name) {
        this.name = name;
    }


    //get
    public String getEmail() {
        return email;
    }


    //set
    public void setEmail(String email) {
        this.email = email;
    }


    //get
    public String getPassword() {
        return password;
    }


    //set
    public void setPassword(String password) {
        this.password = password;
    }


    //get
    public String getRole() {
        return role;
    }


    //set
    public void setRole(String role) {
        this.role = role;
    }

    
    
}
