package com.conceptandcoding.Spring.Security.JWT.dto;

// Record 

public record LoginRequest(String username, String password){

}

// commenting the Traditional DTO for using record 
// public class LoginRequest {

//     private String username;
//     private String password;
    
//     public String getUsername() {
//         return username;
//     }
//     public void setUsername(String username) {
//         this.username = username;
//     }
//     public String getPassword() {
//         return password;
//     }
//     public void setPassword(String password) {
//         this.password = password;
//     }

    


// }
