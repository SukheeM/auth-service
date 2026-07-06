package com.avisus.auth_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegistroRequest {

    @NotBlank(message = "El nombre es obligatorio")
    private String name;
    
    @NotBlank (message = "El correo es obligatorio")
    @Email(message =  "El formato del correo no es correcto")
    private String email;
   
    
    @NotBlank (message = "La contraseña es obligatoria")
    @Size(min = 8, message = "La contraseña debe tener minimo 8 caracteres")
    private String password;

    //Void Constructor

    public RegistroRequest(){

    }
    ///
    /// 
    /// 
    /// 
    /// 
    public void setName(String name){
        this.name =  name;

    }

    public String getName(){
        return name;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getEmail(){
        return email;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public String getPassword(){
        return password;
    }
}
