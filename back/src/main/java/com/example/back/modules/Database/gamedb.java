package com.example.back.modules.Database;

import java.util.Optional;


import org.springframework.data.repository.Repository;

public interface gamedb extends Repository<gamedbentity,Long>{


  Optional <gamedbentity> findByName(String name);
  gamedbentity save(gamedbentity game);

}
  
  
  
  


