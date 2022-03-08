import React from "react";

const Field = ({ color }) => {
  return (
    <div className="field">
      <div className={`piece ${color}`}></div>
    </div>
  );
};

export default Field;
