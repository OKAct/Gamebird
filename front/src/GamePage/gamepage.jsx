import "./../Home/Home.css";
import "./gamepage.css";
import Button from "./Button.jsx";
import game from "./../game.js"
import { useNavigate, useParams } from "react-router";

const Gamepage=()=>{

    const navigate=useNavigate();
    
    const { id }=useParams();

    
  return(
    <div className="box">

    <div className="gamefile" style={{
      backgroundImage:`url("${game[id].backimage}")` ,
      backgroundSize:"cover",
      backgroundPosition:"center",
      backgroundRepeat:"no-repeat"
    }}>

    <button className="back" onClick={()=>navigate(-1)}>back</button>

    <div className="descrip">{game[id].name}</div>

    <div className="down">

    <Button Buttoname="Play"></Button>

    <Button Buttoname="ROM"></Button>

    <Button Buttoname="Saves"></Button>

    </div>

    </div>


    </div>
    
  );

}
export default Gamepage;
