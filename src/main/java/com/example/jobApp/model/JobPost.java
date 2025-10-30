package com.example.jobApp.model;

import java.util.List;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Component
@Data
@NoArgsConstructor
@AllArgsConstructor

public class JobPost {

     private int postID;
     private String postProfile;
     private String postDesc;
     private int reqExperience;
      private List<String> postTechStack;
     

}
