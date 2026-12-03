use rusqlite::{Connection,Result};

#[tauri::command]
pub fn createdbs(name:String)->Result<(),String>{


    let db=Connection::open("game.db").map_err(|e|e.to_string())?;

    db.execute("CREATE TABLE IF NOT EXISTS user(
            id INTEGER PRIMARY KEY,
            name TEXT,
            installed boolean
    )",[],).map_err(|e|e.to_string())?;
    
    db.execute("INSERT VALUES INTO user(name,boolean) VALUES(?1,?2)",(name,true),).map_err(|e|e.to_string())?;

    Ok(())
}

#[tauri::command]
pub fn install_uninstall(installed:bool,name:String)->Result<(),String>{


    let db=Connection::open("game.db").map_err(|e|e.to_string())?;

    db.execute("UPDATE user SET installed=?1 where name=?2",(installed,name)).map_err(|e|e.to_string())?;


    Ok(())

}

#[tauri::command]
pub fn searchdb(name:String)->Result<bool,String>{


    let db=Connection::open("game.db").map_err(|e|e.to_string())?;

    let exists=db.query_row(
        "SELECT EXISTS(SELECT 1 FROM user WHERE name=?1)",
        [name],
        |row|row.get(0)
        ).map_err(|e|e.to_string())?;

    Ok(exists)
}
