import React, { useState } from "react";
import { Link, useParams } from "react-router-dom";
import List from "@mui/material/List";
import ListItem from "@mui/material/ListItem";
import Divider from "@mui/material/Divider";
import ListItemText from "@mui/material/ListItemText";
import Typography from "@mui/material/Typography";
import AppBar from "@mui/material/AppBar";
import Toolbar from "@mui/material/Toolbar";
import Button from "@mui/material/Button";
import "./ResultPage.css";
import { useEffect } from "react";
import { createApi } from "unsplash-js";
import { useBetween } from "use-between";
import { useImages, useQuotes } from "../../utils/use-between";

const api = createApi({
  // Don't forget to set your access token here!
  // See https://unsplash.com/developers
  accessKey: "REDACTED_API_KEY",
});

const Result = () => {
  const { searchtext } = useParams();
  const { images, setImages } = useBetween(useImages);
  const { quotes, setQuotes } = useBetween(useQuotes);
  const [norris, setNorris] = useState(null);
  const [iterateQuotes, setIterateQuotes] = useState(false);
  const [foundResult, setFoundResult] = useState(false);

  useEffect(() => {
    async function fetchData() {
      const [norris, quotes, images] = await Promise.all([
        await fetch(`https://api.chucknorris.io/jokes/random`),
        await fetch(`https://api.quotable.io/search/quotes?query=${searchtext}`),
        await api.search
          .getPhotos({ query: searchtext, orientation: "landscape" })
          .then((result) => {
            return result;
          })
          .catch(() => {
            console.log("something went wrong!");
          }),
      ]);
      const quotesResult = await quotes.json();
      const norrisResult = await norris.json();
      const imagesResult = images.response.results;

      console.log(quotesResult);
      console.log(imagesResult.length);
      console.log(imagesResult);
      setQuotes(quotesResult.results);
      setNorris(norrisResult);
      setImages(imagesResult);
      setIterateQuotes(quotesResult.count <= imagesResult.length);
      setFoundResult(quotesResult.cound > 0);
    }
    fetchData();
  }, []);
  return (
    <>
      <AppBar position="sticky">
        <Toolbar>
          <Typography variant="h6" component="div" sx={{ flexGrow: 1 }}>
            Search Result
          </Typography>
          <Button color="inherit" component={Link} to={"/"}>
            Back
          </Button>
        </Toolbar>
      </AppBar>
      <div className="result-page">
        <List sx={{ width: "100%" }}>
          {(foundResult &&
            !iterateQuotes &&
            images &&
            images.map((image) => (
              <React.Fragment key={quotes[images.indexOf(image)].id}>
                <ListItem alignItems="flex-start" component={Link} to={`/result/${searchtext}/${images.indexOf(image)}`}>
                  <ListItemText
                    primary={"Result " + (images.indexOf(image) + 1)}
                    secondary={
                      <React.Fragment>
                        <Typography sx={{ display: "inline" }} component="span" variant="body2" color="text.primary">
                          {quotes[images.indexOf(image)].author}
                        </Typography>
                      </React.Fragment>
                    }
                  />
                </ListItem>
                <Divider component="li" />
              </React.Fragment>
            ))) ||
            (iterateQuotes &&
              quotes &&
              quotes.map((quote) => (
                <React.Fragment key={quote.id}>
                  <ListItem alignItems="flex-start" component={Link} to={`/result/${searchtext}/${quotes.indexOf(quote)}`}>
                    <ListItemText
                      primary={"Result " + (quotes.indexOf(quote) + 1)}
                      secondary={
                        <React.Fragment>
                          <Typography sx={{ display: "inline" }} component="span" variant="body2" color="text.primary">
                            {quote.author}
                          </Typography>
                          {/*" — I'll be in your neighborhood doing errands this…"*/}
                        </React.Fragment>
                      }
                    />
                  </ListItem>
                  <Divider component="li" />
                </React.Fragment>
              ))) || (
              <React.Fragment>
                <ListItem alignItems="flex-start">
                  <ListItemText
                    primary={"nothing was found"}
                    secondary={
                      <React.Fragment>
                        <Typography sx={{ display: "inline" }} component="span" variant="body2" color="text.primary"></Typography>
                      </React.Fragment>
                    }
                  />
                </ListItem>
              </React.Fragment>
            )}
        </List>
      </div>
    </>
  );
};

export default Result;
