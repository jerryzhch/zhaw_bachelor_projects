import React, { useState } from "react";
import {
  Page,
  Navbar,
  NavTitle,
  Block,
  ListInput,
  List,
  Button,
} from "framework7-react";

const HomePage = () => {
  const [disableSendBtn, setDisableSendBtn] = useState(true);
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
            clearButton
          ></ListInput>
          <Button large fill disabled={disableSendBtn}>
            Send
          </Button>
        </List>
      </Block>
    </Page>
  );
};

export default HomePage;
