import { Button, Col, Icon, List, ListInput, Row } from "framework7-react";
import React, { useCallback, useEffect, useState } from "react";
import { calcDepartureTime } from "./constants";

const SearchForm = ({ findConnections, departure, setDeparture, destination, setDestination, departureTime, setDepartureTime }) => {

  return (
    <>
      <p>Plan your trip</p>
      <List noHairlines>
        <ListInput
          outline
          label="Departure Location"
          floatingLabel
          type="text"
          placeholder="Departure Location"
          clearButton
          value={departure}
          onChange={(event) => {
            event.preventDefault();
            setDeparture(event.target.value);
          }}
        ></ListInput>
        <ListInput
          outline
          label="Destination Location"
          floatingLabel
          type="text"
          placeholder="Destination Location"
          clearButton
          value={destination}
          onChange={(event) => {
            event.preventDefault();
            setDestination(event.target.value);
          }
          }
        ></ListInput>
        <Row style={{ alignItems: "center" }}>
          <Col width="80">
            <List noHairlines style={{ margin: 0 }}>
              <ListInput
                label="Departure Time"
                type="datetime-local"
                placeholder="Please choose..."
                value={departureTime}
                onChange={(event) => {
                  event.preventDefault();
                  setDepartureTime(event.target.value);
                }}
              >
                <Icon icon="demo-list-icon" slot="media" />
              </ListInput>
            </List>
          </Col>
          <Col width="20">
            <Button round fill large onClick={findConnections}>
              <Icon f7="search"></Icon>
            </Button>
          </Col>
        </Row>
      </List>
    </>
  );
};
export default SearchForm;
