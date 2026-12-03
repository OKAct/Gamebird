import "./Home.css"
import { useNavigate } from "react-router";

const Game=({img,name,id})=>{

  const navigate=useNavigate();

  return(
  <div className="game" style={{ 
    backgroundImage:`url("${img}")`,
    backgroundSize:"cover",
    backgroundPosition:"center",
    backgroundRepeat:"no-repeat"
    }} onClick={()=>navigate(`/gamepage/${id}`)}>
    <div style={{backgroundColor:"rgba(0,0,0,0.4)"}}>{name}</div>
    </div>
  );
};
export default Game;
