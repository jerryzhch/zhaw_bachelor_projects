"use strict";

import React, { Component } from "react";
import { StyleSheet, Text, View, TextInput, ImageBackground, Button, Platform } from "react-native";

import Forecast from "./Forecast";
import mock_api_datajson from "./mock_api_data.json";

const apiKey = "0a4f2ce954f0bc89a32300e9c2394330";

class WeatherProject extends Component {
  constructor(props) {
    super(props);
    this.state = {
      location: "",
      forecast: null,

      // forecast: {
      //   main: 'Clouds',
      //   description: 'few clouds',
      //   temp: 23.5
      // }
    };
  }

  onTextChange(text) {
    this.setState({ location: text });
  }

  onSearch() {
    // call API
    //console.log(mock_api_datajson);
    console.log(this.state.location);
    const url = `https://api.openweathermap.org/data/2.5/weather?q=${this.state.location}&appid=${apiKey}`;

    const getForecastFromApi = () => {
      return fetch(url).then((response) =>
        response
          .json()
          .then((json) => {
            console.log("answer");
            console.log(json);
            //var newForecast = [json.main, json.description, json.temp];
            // let newForecast = [json.main, json.weather[0].description, json.main.temp];
            let newForecast = { location: this.state.location, forecast: { main: json.main, description: json.weather[0].description, temp: json.main.temp } };

            console.log(newForecast);
            this.setState(newForecast);

            return json;
          })
          .catch((error) => {
            console.error(error);
          })
      );
    };

    getForecastFromApi.call();

    /*
    console.log(mock_api_datajson.main)
    var newForecast = [mock_api_datajson.main, mock_api_datajson.description, mock_api_datajson.temp];
    console.log(newForecast);
    this.setState({forecast:newForecast});
    */
  }

  render() {
    var imgsrc = require("./resources/flowers.png");

    const images = ["clear sky", "mist", "rain", "clouds"];

    var content = null;
    if (this.state.forecast !== null) {
      console.log(this.state.forecast);
      content = <Forecast style={styles.forecast} main={this.state.forecast.main} description={this.state.forecast.description} temp={this.state.forecast.temp} />;
      for (let img of images) {
        if (this.state.forecast.description.includes(img)) {
          imgsrc = require("./resources/" + img + ".jpg");
        }
      }
    }
    return (
      <View style={styles.container}>
        <ImageBackground source={imgsrc} imageStyle={{ resizeMode: "cover" }} style={styles.backdrop}>
          <View style={styles.overlay}>
            <View style={styles.row}>
              <Text style={styles.mainText}>Current weather for</Text>
              <View style={styles.locationContainer}>
                <TextInput style={[styles.locationCode, styles.mainText]} onChangeText={this.onTextChange.bind(this)} />
                <Button onPress={this.onSearch.bind(this)} title="Search" />
              </View>
            </View>
            {content}
          </View>
        </ImageBackground>
      </View>
    );
  }
}

var baseFontSize = 16;

const styles = StyleSheet.create({
  container: {
    flex: 1,
    alignItems: "center",
  },
  backdrop: {
    paddingTop: Platform.OS === "ios" ? 50 : 0,
    flex: 1,
    alignSelf: "stretch",
  },
  overlay: {
    paddingTop: 5,
    backgroundColor: "#000000",
    opacity: 0.5,
    flexDirection: "column",
    alignItems: "center",
  },
  mainText: {
    fontSize: baseFontSize,
    color: "#FFFFFF",
  },
  locationContainer: {
    borderBottomColor: "#DDDDDD",
    borderBottomWidth: 1,
    marginLeft: 5,
    marginTop: 3,
    marginBottom: 15,
  },
  locationCode: {
    width: 100,
    height: baseFontSize + 25,
  },
});

export default WeatherProject;
