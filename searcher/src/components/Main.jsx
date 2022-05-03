import React from "react";
import { Routes, Route, Link } from "react-router-dom";
import "./Main.css";

import SearchPage from "../pages/search/SearchPage";
import ResultPage from "../pages/result/ResultPage";
import DetailPage from "../pages/detail/DetailPage";

const Main = () => {
  return (
    <div className="page-container">
      <Routes>
        <Route exact path="/" element={<SearchPage />}></Route>
        <Route exact path="/result/:searchtext" element={<ResultPage />}></Route>
        <Route exact path="/result/:searchtext/:resultId" element={<DetailPage />}></Route>
      </Routes>
    </div>
  );
};

export default Main;
