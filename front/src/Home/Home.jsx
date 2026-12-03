import "./Home.css"
import Game from "./Game.jsx"
import game from "./../game.js"

const Home=()=>{

  
  return(

    <div className="box">

    <div className="gamegrid">

    {game.map((games)=>{

    return(
    <Game key={games.id} 
      name={games.name} 
      img={games.frontimage}
      id={games.id}
      />
    )

    })}


    </div>

    </div>
    

  );
}
export default Home;
