import React, { useCallback, useState } from "react";
import {
  Page,
  Navbar,
  NavTitle,
  NavTitleLarge,
  Link,
  Toolbar,
  Progressbar,
  Block,
} from "framework7-react";
import SearchForm from "../components/SearchForm";
import Connections from "../components/Connections";
import { baseUrl, calcDepartureTime } from "../components/constants";

const HomePage = () => {
  const [loadingConnections, setLoadingConnections] = useState<boolean>(false);

  const [departureTime, setDepartureTime] = useState(
    calcDepartureTime(new Date())
  );
  const [departure, setDeparture] = useState("");
  const [arrivale, setDestination] = useState("");

  const findConnections = useCallback(() => {
    console.log(departure, arrivale)
    setLoadingConnections(true);
    fetch(
      baseUrl +
        `?von=${departure}&bis=${arrivale}&abfahrtszeit=${departureTime}`
    ).then((res) => res.json().then((el) => console.log(el)));
  }, []);

  return (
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
      <Block inset>
        <SearchForm
          findConnections={findConnections}
          departure={departure}
          setDeparture={setDeparture}
          destination={arrivale}
          setDestination={setDestination}
          departureTime={departureTime}
          setDepartureTime={setDepartureTime}
        />
        <li className="item-divider"></li>
        <Progressbar infinite />

        <Connections connections={[]} />
      </Block>
    </Page>
  );
};

export default HomePage;
