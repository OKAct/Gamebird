package com.example.back.modules.GSync;

import java.io.IOException;
import java.nio.file.Path;

public class game{

  String name;
  
  byte[] mainfile;
  byte[][] savefile=new byte[9][];


   public game(String name,byte[] mainfile,byte[][] savefiles) throws IOException{

    this.name=name;
    this.mainfile=mainfile;

    for(int i =0;i<10;i++){
      this.savefile[i]=savefile[i];
    }

   }

   public void maindata(byte[] mainfile){
     
     files.save_main_files(name,mainfile);

   }

   public void savedata(bytes[][] savedata){



   }

   
}

