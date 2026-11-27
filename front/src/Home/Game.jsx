import "./Home.css"

const Game=({img,name})=>{

  return(
  <div className="game" style={{ 
    backgroundImage:`url("${img}")`,
    backgroundSize:"cover",
    backgroundPosition:"center",
    backgroundRepeat:"no-repeat"
  }}>{name}</div>
  );
};
export default Game;
