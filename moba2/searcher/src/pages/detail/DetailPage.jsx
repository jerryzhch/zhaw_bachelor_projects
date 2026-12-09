import React from "react";
import Card from "@mui/material/Card";
import CardContent from "@mui/material/CardContent";
import CardMedia from "@mui/material/CardMedia";
import Button from "@mui/material/Button";
import Typography from "@mui/material/Typography";
import { Link, useNavigate, useParams } from "react-router-dom";

import "./DetailPage.css";
import { useBetween } from "use-between";
import { useImages, useQuotes } from "../../utils/use-between";

const Detail = () => {
  const navigate = useNavigate();
  const { searchtext, resultId } = useParams();
  const { images, setImages } = useBetween(useImages);
  const { quotes, setQuotes } = useBetween(useQuotes);
  console.log(resultId);
  return (
    <div className="detail-page">
      <Card sx={{ maxWidth: "100%" }} className="detail-card">
        <CardMedia component="img" image={images[resultId].urls.small} alt="green iguana" />
        <CardContent>
          <Typography gutterBottom variant="h5" component="div">
            {`Quote for ${searchtext} by ${quotes[resultId].author}`}
          </Typography>
          <Typography variant="body2" color="text.secondary">
          {`${quotes[resultId].content}`}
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
