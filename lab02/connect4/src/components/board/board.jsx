import React, { useEffect, useState } from "react";
import Field from "../field/field";

var colorA = [],
  colorB = [];
var rows, cols;
var nextColor = 0;

const initBoard = (numRows, numCols) => {
  for (let i = 0; i < numRows; i += 1) {
    colorA[i] = 0;
    colorB[i] = 0;
  }
  rows = numRows;
  cols = numCols;
};
const dropPiece = (col, type) => {
  for (let i = rows - 1; i >= 0; i -= 1) {
    if (((colorA[i] | colorB[i]) & (1 << col)) == 0) {
      if (type == 0) {
        colorA[i] |= 1 << col;
        return true;
      } else {
        colorB[i] |= 1 << col;
        return true;
      }
    }
  }
  return false;
};
const showBoard = (handleClick, board) => {
  let arr = [];
  let counter = 0;
  for (let i = 0; i < rows; i += 1) {
    for (let j = 0; j < cols; j += 1) {
      if (board[i][j] == "b") {
        arr.push(<Field key={counter++} handleClick={handleClick} color={"color-a"} />);
      } else if (board[i][j] == "r") {
        arr.push(<Field key={counter++} handleClick={handleClick} color={"color-b"} />);
      } else {
        arr.push(<Field key={counter++} handleClick={handleClick} color={""} />);
      }
      console.log(counter);
    }
  }
  return arr;
};
function connect4Winner(state) {
  function checkPath(a, b, c, d) {
    return a != "" && a == b && a == c && a == d;
  }
  let board = state.board;
  // vertical
  for (let i = 0; i < 3; i++)
    for (let j = 0; j < 7; j++)
      if (checkPath(board[i][j], board[i + 1][j], board[i + 2][j], board[i + 3][j])) {
        return board[i][j];
      }

  // horizontal
  for (let i = 0; i < 6; i++)
    for (let j = 0; j < 4; j++)
      if (checkPath(board[i][j], board[i][j + 1], board[i][j + 2], board[i][j + 3])) {
        return board[i][j];
      }

  // right-diagonal
  for (let i = 0; i < 3; i++)
    for (let j = 0; j < 4; j++)
      if (checkPath(board[i][j], board[i + 1][j + 1], board[i + 2][j + 2], board[i + 3][j + 3])) {
        return board[i][j];
      }

  // left-diagonal
  for (let i = 3; i < 6; i++)
    for (let j = 0; j < 4; j++)
      if (checkPath(board[i][j], board[i - 1][j + 1], board[i - 2][j + 2], board[i - 3][j + 3])) {
        return board[i][j];
      }

  return undefined;
}
const Board = () => {
  const [boardState, setBoardState] = useState({
    board: [
      ["", "", "", "", "", "", ""],
      ["", "", "", "", "", "", ""],
      ["", "", "", "", "", "", ""],
      ["", "", "", "", "", "", ""],
      ["", "", "", "", "", "", ""],
      ["", "", "", "", "", "", ""],
    ],
    next: "b",
  });

  const handleClick = function (e) {
    let clickedField = e.target;
    if (clickedField.classList.contains("piece")) clickedField = clickedField.parentNode;
    let allFields = Array.from(document.querySelector(".board").children);
    let n = allFields.findIndex((node) => node === clickedField);

    // find next free field in column
    let amountOfFreeColFields = boardState.board.map((row) => row[n % 7]).findIndex((field) => field != "");
    amountOfFreeColFields = amountOfFreeColFields == -1 ? 5 : amountOfFreeColFields - 1;
    // place piece
    if (amountOfFreeColFields >= 0) {
      let current = Object.create(boardState);
      current.board[amountOfFreeColFields][n % 7] = boardState.next;
      current.next = boardState.next == "r" ? "b" : "r";
      setBoardState(current);
    }
    let winningPlayer = connect4Winner(boardState);
    if (winningPlayer) {
      winningPlayer = winningPlayer == "b" ? "Player Blue" : "Player Red";
      alert(winningPlayer + " has won");
      setBoardState({
        board: [
          ["", "", "", "", "", "", ""],
          ["", "", "", "", "", "", ""],
          ["", "", "", "", "", "", ""],
          ["", "", "", "", "", "", ""],
          ["", "", "", "", "", "", ""],
          ["", "", "", "", "", "", ""],
        ],
        next: "b",
      });
    }
  };

  const resetGame = () => {
    setBoardState({
      board: [
        ["", "", "", "", "", "", ""],
        ["", "", "", "", "", "", ""],
        ["", "", "", "", "", "", ""],
        ["", "", "", "", "", "", ""],
        ["", "", "", "", "", "", ""],
        ["", "", "", "", "", "", ""],
      ],
      next: "b",
    })
  }

  initBoard(6, 7);

  return (
    <>
      <button onClick={resetGame}>Reset Game</button>
      <div className="board">{showBoard(handleClick, boardState.board)}</div>
    </>
  );
};

export default Board;
