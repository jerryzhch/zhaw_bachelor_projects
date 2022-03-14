import React from "react";
import TextField from "@mui/material/TextField";
import Box from "@mui/material/Box";
import Button from "@mui/material/Button";
import { Link } from "react-router-dom";
import "./SearchPage.css";

const Search = () => {
  return (
    <div className="search-page">
      <Box
        sx={{
          width: "80vw",
          maxWidth: "100%",
        }}
      >
        <TextField margin="normal" autoFocus required fullWidth id="outlined-basic" label="Enter Search Query" variant="outlined" />
        <Link to={"/result"}>
          <Button variant="contained">Start Search</Button>
        </Link>
      </Box>
    </div>
  );
};

export default Search;
