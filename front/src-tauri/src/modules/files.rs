use std::fs;

#[tauri::command]
pub fn files(){

    let os = std::env::consts::OS;
    let home = dirs::home_dir().unwrap();

    if os=="linux"{

        let path = home.join(".local").join("share").join("gamebird_client");

        fs::create_dir_all("path").unwrap();
        fs::create_dir_all(path.join("mainfile")).unwrap();
        fs::create_dir_all(path.join("savefile")).unwrap();

        

    }
    else if os=="windows"{

        let path =home.join("AppData").join("Local").join("Gamebird");

        fs::create_dir_all("path").unwrap();
        fs::create_dir_all(path.join("mainfile")).unwrap();
        fs::create_dir_all(path.join("savefile")).unwrap();

    }

}
