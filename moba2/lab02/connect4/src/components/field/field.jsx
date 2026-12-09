import React from "react";

const Field = ({ color, handleClick }) => {
  return (
    <div className="field" onClick={(e) => handleClick(e)}>
      <div className={`piece ${color}`}></div>
    </div>
  );
};

export default Field;
