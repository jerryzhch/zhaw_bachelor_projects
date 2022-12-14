import { Card, Col, List, Row } from "framework7-react";
import React from "react";
import { IConnection } from "./IConnection";

const Connections = ({ connections }: { connections: IConnection[] }) => {
  return (
    <List>
      <Card>
        <Row>
          <Col></Col>
          <Col></Col>
          <Col></Col>
        </Row>
        <Row>
          <Col></Col>
          <Col></Col>
          <Col></Col>
        </Row>
      </Card>
    </List>
  );
};

export default Connections;
