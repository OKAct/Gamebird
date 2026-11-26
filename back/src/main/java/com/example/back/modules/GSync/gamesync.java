package com.example.back.modules.GSync;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.springframework.web.multipart.MultipartFile;

public class gamesync{


  //saving the save files
  public void saveupdate(String filename,MultipartFile[] savefile){

    for(int i =0;i<10;i++){

        Path src=Path.of(System.getProperty("user.home"),".local","share","gamebird", 
        filename,
        "saves",
        i+"_"+savefile[i].getOriginalFilename());

        try{

       try(InputStream input=savefile[i].getInputStream()){

       Files.copy(input,src,
           StandardCopyOption.
           REPLACE_EXISTING);
       }
    }
        catch(Exception e){
       System.out.println("Error at the main saving the file:"+e.getMessage());
    }


    }

  }

  //function for saving the primary file
public void save_main_file(String filename,MultipartFile maindata){

    Path src=Path.of(System.getProperty("user.home"),".local","share","gamebird", 
        filename,
        "mainfile",
        maindata.getOriginalFilename());
    
    System.out.println(maindata.getOriginalFilename());

    try{

        try(InputStream input = maindata.getInputStream()){
          Files.copy(input,
          src,
          StandardCopyOption.REPLACE_EXISTING);
      }
    }
    catch(Exception e){
      System.out.println("Error at saving the file:"+e.getMessage());
    }

}



//method to setup files on the server 
  public void createFile(String filename) throws IOException{

    try{


            Path src = Path.of(System.getProperty("user.home"),".local","share","gamebird");
            
            if(!Files.exists(src)){

              Files.createDirectory(src);
            } 

            Path files = src.resolve(filename);
            Path saves=files.resolve("saves");
            Path mainfile=files.resolve("mainfile");

            if(!Files.exists(files)){

              Files.createDirectory(files);
              Files.createDirectory(saves);             
              Files.createDirectory(mainfile);
            }

    }
    catch(Exception e){

      System.out.println("Something went wrong:"+e.getMessage());
      throw e; }

    }
}

