import { useState } from "react";
import { BrowserRouter, Routes, Route } from "react-router";
import { invoke } from "@tauri-apps/api/core";
import Home from './Home/Home.jsx'
import Gamepage from './GamePage/gamepage.jsx'
import "./App.css";

function App() {
  return(

    <BrowserRouter>

    <Routes>
    <Route path="/gamepage/:id" element={<Gamepage/>} />
    <Route path="/" element={<Home/>}/>

    </Routes>

    </BrowserRouter>

  );
}
export default App;
