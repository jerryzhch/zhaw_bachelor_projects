"use strict";

import React, { Component } from "react";
import { StyleSheet, Text, View } from "react-native";

const Forecast = ({ main, description, temp }) => {
  return (
    <View>
      <Text style={styles.bigText}>
        Humidity: {main.humidity},{"\n"}
        Pressure: {main.pressure},{"\n"}
        Temp max: {main.temp_max} K,{"\n"}
        Temp min: {main.temp_min} K{"\n"}
        {"\n"}
      </Text>
      <Text style={styles.mainText}>Current conditions: {description}</Text>
      <Text style={styles.bigText}>{temp} K</Text>
    </View>
  );
};

const styles = StyleSheet.create({
  bigText: {
    fontSize: 20,
    textAlign: "center",
    margin: 10,
    color: "#FFFFFF",
  },
  mainText: {
    fontSize: 16,
    textAlign: "center",
    color: "#FFFFFF",
  },
});

export default Forecast;
