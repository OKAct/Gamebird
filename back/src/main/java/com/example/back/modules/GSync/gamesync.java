package com.example.back.modules.GSync;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class gamesync{


  public void saveupdate(String filename,byte[][] savedata){



    for(int i =0;i<9;i++){

        Path src=Path.of(System.getProperty("user.home"),".local","share","gamebird", 
        filename,
        "saves",
        "slot_"+i
        );

        try{
       Files.write(src,savedata[i]);
    }
        catch(Exception e){
       System.out.println("Error at the main saving the file:"+e.getMessage());
    }


    }

  }

public void save_main_file(String filename,byte[] maindata){

    Path src=Path.of(System.getProperty("user.home"),".local","share","gamebird", 
        filename,
        "mainfile");


    try{
      if(Files.exists(src)){

        Files.write(src,maindata);
      }
    }
    catch(Exception e){
      System.out.println("Error at saving the file:"+e.getMessage());
    }

}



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
              
              for(int i=0;i<9;i++){

                Path saveslot=saves.resolve("slot_"+i);

                Files.createDirectory(saveslot);
              }
            }

    }
    catch(Exception e){

      System.out.println("Something went wrong:"+e.getMessage());
      throw e; }

    }





}

