package com.example.back.API;

import org.springframework.core.io.Resource;
import org.springframework.core.io.FileSystemResource;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.aspectj.lang.reflect.CatchClauseSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
  public ResponseEntity<Resource> mainfile(@RequestParam("gamefile") String name){


    Optional<gamedbentity> check = repo.findByName(name);

    if(check.isEmpty()){

      return ResponseEntity.notFound().build();
    }
    else{
        
        Path path=src.resolve(name).resolve("mainfile");
        System.out.println(path.toString());

        File[] file = path.toFile().listFiles();

        Resource src = new FileSystemResource(file[0]);

        return ResponseEntity.ok().body(src);
    }

  }
  
  @GetMapping("/download/savefile")
  public ResponseEntity<Resource> savefile(@RequestParam("savefile")String name) throws IOException{

    Optional<gamedbentity> check = repo.findByName(name);

    if(check.isEmpty()){

      return ResponseEntity.notFound().build();
    }
     else{


       Path zipPath = src.resolve(name).resolve("saves.zip");

       Path path = src.resolve(name).resolve("saves");

       File[] file = path.toFile().listFiles();

       try(ZipOutputStream zip = new ZipOutputStream(Files.newOutputStream(zipPath))){

       for(int i = 0;i<10;i++){
         ZipEntry entry=new ZipEntry(file[i].getName());
         zip.putNextEntry(entry);
         Files.newInputStream(file[i].toPath()).transferTo(zip);
         zip.closeEntry();
       }
       }
       catch(Exception e){
         System.out.println("Error:"+e.getMessage());
       }

       Resource fileToSend=new FileSystemResource(zipPath);

        return ResponseEntity.ok().body(fileToSend);
  

        }

    }

}



