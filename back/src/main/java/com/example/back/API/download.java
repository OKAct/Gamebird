package com.example.back.API;

import org.springframework.core.io.Resource;
import org.springframework.core.io.FileSystemResource;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import com.example.back.modules.Database.gamedb;
import com.example.back.modules.Database.gamedbentity;

@RestController
public class download{

  @Autowired
  gamedb repo;
  
  Path src= Path.of(System.getProperty("user.home"),".local","share","gamebird");

  @GetMapping("/download/mainfile")
  public ResponseEntity<Resource> mainfile(@RequestPart("gamefile") String name){


    Optional<gamedbentity> check = repo.findByName(name);

    if(check.isEmpty()){

      return ResponseEntity.notFound().build();
    }
    else{
        
        Resource path=new FileSystemResource(src.resolve(name).resolve("mainfile"));

        return ResponseEntity.ok().body(path);
    }

  }
  
  @GetMapping("/download/savefile")
  public ResponseEntity<Resource> savefile(@RequestPart("savefile")String name){

    Optional<gamedbentity> check = repo.findByName(name);

    if(check.isEmpty()){

      return ResponseEntity.notFound().build();
    }
            else{

        Path src= Path.of(
        System.getProperty("user.home"),
        ".local",
        "share",
        "gamebird",
        name,
        "saves");


        for(int i = 0;i<10;i++){


        }

    }

    }

  }


  

}
