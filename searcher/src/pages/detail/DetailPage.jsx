import React from "react";
import Card from "@mui/material/Card";
import CardContent from "@mui/material/CardContent";
import CardMedia from "@mui/material/CardMedia";
import Button from "@mui/material/Button";
import Typography from "@mui/material/Typography";
import { Link, useNavigate } from "react-router-dom";

import "./DetailPage.css";

const Detail = () => {
  const navigate = useNavigate();
  return (
    <div className="detail-page">
      <Card sx={{ maxWidth: "100%" }} className="detail-card">
        <CardMedia component="img" image="https://tse2.mm.bing.net/th?id=OIP.n1MsJIefw7TAULqPqxNYtQHaFu&amp" alt="green iguana" />
        <CardContent>
          <Typography gutterBottom variant="h5" component="div">
            Lizard
          </Typography>
          <Typography variant="body2" color="text.secondary">
            Lizards are a widespread group of squamate reptiles, with over 6,000 species, ranging across all continents except Antarctica
          </Typography>
        </CardContent>
      </Card>
      <Button variant="contained" onClick={() => navigate(-1)}>
        Go Back
      </Button>
    </div>
  );
};

export default Detail;
