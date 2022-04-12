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
        <TextField onChange={handleChange} margin="normal" autoFocus required fullWidth id="outlined-basic" label="Enter Search Query" variant="outlined" />
        <Link to={`/result/${searchText}`}>
          <Button variant="contained">Start Search</Button>
        </Link>
      </Box>
    </div>
  );
};

export default Search;
