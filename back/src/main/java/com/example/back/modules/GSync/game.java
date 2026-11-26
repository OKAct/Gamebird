package com.example.back.modules.GSync;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

public class game{

  //name of the game or the file
  private String name;

  //files which are loaded as a  memory block  
  private  MultipartFile mainfile;
  private  MultipartFile[] savefile=new MultipartFile[10];
  
  //object which saves the files 
  public  gamesync file=new  gamesync();


  public void setName(String name){
    this.name=name;
  }

  public String getName(){
    return name;
  }

  public void setSavefile(MultipartFile[] savefile){
    for(int i = 0;i<10;i++){
      this.savefile[i]=savefile[i];
    }
  }

  public void setMainfile(MultipartFile mainfile){
    this.mainfile=mainfile;
  }

   //saving the maindata and keeping it seperate becasue it will not we getting updated often
   public void maindata(){
    file.save_main_file(name,mainfile); 

   }

   //saving the savedata is a seperate method because it will be called often as save data of game is updated all the time
   public void savedata(){

    file.saveupdate(name,savefile);

   }

   
}

