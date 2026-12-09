import React from "react";
import {
  Page,
  Navbar,
  NavTitle,
  NavTitleLarge,
  Link,
  Toolbar,
  Block,
  Icon,
  List,
  ListInput,
} from "framework7-react";

const HomePage = () => (
  <Page name="home">
    {/* Top Navbar */}
    <Navbar large>
      <NavTitle>CleverCIS</NavTitle>
      <NavTitleLarge>CleverCIS</NavTitleLarge>
    </Navbar>
    {/* Toolbar */}
    <Toolbar bottom>
      <Link>Left Link</Link>
      <Link>Right Link</Link>
    </Toolbar>
    {/* Page content */}
    <Block>
      <p>Plan your trip</p>
      <List noHairlines>
        <ListInput
          outline
          label="Departure Location"
          floatingLabel
          type="text"
          placeholder="Departure Location"
          clearButton
        ></ListInput>
        <ListInput
          outline
          label="Destination Location"
          floatingLabel
          type="text"
          placeholder="Destination Location"
          clearButton
        ></ListInput>
      </List>
    </Block>
  </Page>
);
export default HomePage;
