package com.example.back.API;

import com.example.back.modules.GSync.*;
import com.example.back.modules.Database.*;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;


@RestController
public class upload{

  @Autowired
  gamedb repo;

  @PostMapping("/upload")
  public int uploadfile(@RequestPart("gamefile") String name,
      @RequestPart(value="mainfile" , required = false) MultipartFile mainfile,
      @RequestPart(value="savefile",required = false) MultipartFile[] savefile) throws Exception{

      //searching the data in the database
      Optional<gamedbentity> check = repo.findByName(name);
      game gamefile=new game();

      // setting up name for the object
      gamefile.setName(name);
      
      int update_flag_m=0;
      int update_flag_s=0;
      
      if(check.isEmpty()){
      //gamedbentity is the template for saving data to the database
      gamedbentity db=new gamedbentity();
      db.setName(name);
      repo.save(db);

      //setting up folder for the relevant database
      gamefile.file.createFile(name);

      }

      if(mainfile!=null){
          gamefile.setMainfile(mainfile);
          gamefile.maindata();
          update_flag_m=1;
      }

      if(savefile!=null){
        gamefile.setSavefile(savefile);
        gamefile.savedata();
         update_flag_s=1;
      }

      if(update_flag_s ==1 && update_flag_m==1){
        //both files has been updated
        update_flag_s =0 ;
        update_flag_m =0 ;
        return 2;
      }
      else if(update_flag_s ==1 && update_flag_m==0){
        //only save file has been updated
        update_flag_s =0 ;
        return 1;
      }
      else if(update_flag_s ==0 && update_flag_m==1){
        //only main file has been updated
        update_flag_m =0 ;
        return 0;
      }
      else{
        // failure
        return -1;
      }
  } 
}



