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
import { baseUrl } from "../components/constants";

const HomePage = () => {
  const [loadingConnections, setLoadingConnections] = useState<boolean>(false);

  const findConnections = useCallback(() => {
    setLoadingConnections(true);
    fetch(baseUrl).then((res) => res.json().then((el) => console.log(el)));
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
        <SearchForm findConnections={findConnections} />
        <li className="item-divider"></li>
        <Progressbar infinite />

        <Connections connections={[]} />
      </Block>
    </Page>
  );
};

export default HomePage;
