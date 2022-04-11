import React from "react";
import TextField from "@mui/material/TextField";
import Box from "@mui/material/Box";
import Button from "@mui/material/Button";
import { Link } from "react-router-dom";
import "./SearchPage.css";

const Search = () => {
  async function handleClick() {
    const [norris, quotes, images] = await Promise.all([
      await fetch(`https://api.chucknorris.io/jokes/random`),
      await fetch(`https://api.quotable.io/random?tags=technology`),
      await fetch(`https//imsea.herokuapp.com/api/1?q=dinosaur`, { mode: "no-cors" }),
    ]);
    const jsonRes = await quotes.json();
    const jsonRes2 = await norris.json();
    const jsonRes3 = await images.text();
    console.log(jsonRes);
    console.log(jsonRes2);
    console.log(jsonRes3);
  }
  return (
    <div className="search-page">
      <Box
        sx={{
          width: "80vw",
          maxWidth: "100%",
        }}
      >
        <TextField margin="normal" autoFocus required fullWidth id="outlined-basic" label="Enter Search Query" variant="outlined" />
        <Link to={"/result"} onClick={handleClick}>
          <Button variant="contained">Start Search</Button>
        </Link>
      </Box>
    </div>
  );
};

export default Search;
