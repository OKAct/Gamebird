import "./Home.css"
import Game from "./Game.jsx"

const Home=()=>{

  return(

    <div className="box">

    <div className="gamegrid">

    <Game name="Hollow Knight" img="https://assets1.ignimgs.com/2018/06/21/hollowknight-1280-1529623462572_160w.jpg?width=1280&format=jpg&auto=webp&quality=80"/>
    <Game name="Dark souls" img="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS7U9aP9-5joy06DKbVT8DmydEJ3krWB9xmaE8HLEgpVZ8hYN3cA8Ym7SwV&s=10"/>

    </div>

    </div>
    

  );
}
export default Home;
