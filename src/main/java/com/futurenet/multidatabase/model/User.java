package com.futurenet.multidatabase.model;

import lombok.Data;

@Data
public class User {
  private Long userId;
  private String username;
  private String email;
  private String password;
  private String address;
  private String phoneNumber;
  private String firstName;
  private String lastName;
}
