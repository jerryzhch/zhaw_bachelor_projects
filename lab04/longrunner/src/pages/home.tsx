import React, { useCallback, useState } from "react";
import {
  Page,
  Navbar,
  NavTitle,
  Block,
  ListInput,
  List,
  Button,
  f7,
  AccordionContent,
  ListItem,
} from "framework7-react";
const baseUrl = "http://localhost:8081/?query=";
type WeatherData = {
  cityName: string;
  elevation: number;
  latitude: number;
  longitude: number;
  temperature: number;
};
const HomePage = () => {
  const [disableSendBtn, setDisableSendBtn] = useState(true);
  const [userInput, setUserInput] = useState<string>("");
  const [weatherData, setWeatherData] = useState<WeatherData[]>([]);

  const fetchData = useCallback(() => {
    fetch(baseUrl + userInput.replace(/, /g, ","), {
      headers: {
        "Access-Control-Allow-Origin": "*",
      },
    })
      .then((response) => response.json())
      .then((data) => {
        console.log(data);
        setWeatherData(data["currentWeatherResults"]);
      });
  }, [weatherData]);

  return (
    <Page name="home">
      {/* Top Navbar */}
      <Navbar>
        <NavTitle>Weather App</NavTitle>
      </Navbar>
      {/* Toolbar */}
      {/* Page content */}
      <Block strong className="main-block">
        <List inset>
          <h2 className="input-text">Enter Your desired city</h2>
          <ListInput
            className="input-field"
            outline
            label="City"
            floatingLabel
            type="text"
            placeholder="City"
            onInputEmpty={() => setDisableSendBtn(true)}
            onInputNotEmpty={() => setDisableSendBtn(false)}
            onChange={(val) => setUserInput(val.target.value)}
            clearButton
          ></ListInput>
          <Button
            large
            fill
            disabled={disableSendBtn}
            onClick={() => fetchData()}
          >
            Send
          </Button>
        </List>
        <List accordionList>
          {weatherData.map((weatherInfo) => (
            <ListItem
              key={weatherInfo.cityName}
              accordionItem
              title={weatherInfo.cityName}
            >
              <AccordionContent>
                <Block>
                  <p>Temperature: {weatherInfo.temperature + " °C"}</p>
                  <p>Elevation: {weatherInfo.elevation + " meters"}</p>
                  <p>
                    Longitude // Latitude:{" "}
                    {weatherInfo.longitude + " // " + weatherInfo.latitude}
                  </p>
                </Block>
              </AccordionContent>
            </ListItem>
          ))}
        </List>
      </Block>
      <Block></Block>
    </Page>
  );
};

export default HomePage;
