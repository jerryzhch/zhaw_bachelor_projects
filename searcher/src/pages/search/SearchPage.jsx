import React from "react";
import TextField from "@mui/material/TextField";
import Box from "@mui/material/Box";
import Button from "@mui/material/Button";
import { Link } from "react-router-dom";
import "./SearchPage.css";
import { $ } from "dom7";

const Search = () => {
  const [searchText, setSearchText] = React.useState("");

  const handleChange = (event) => {
    setSearchText(event.target.value);
  };
  return (
    <div className="search-page">
      <Box
        sx={{
          width: "80vw",
          maxWidth: "100%",
        }}
      >
        <Box>Welcome to Searcher</Box>
        <TextField onChange={handleChange} margin="normal" autoFocus required fullWidth id="outlined-basic" label="Enter Search Query" variant="outlined" />

        <Button href={`/result/${searchText}`} disabled={searchText.length == 0} variant="contained">
          Start Search
        </Button>
      </Box>
    </div>
  );
};

export default Search;
