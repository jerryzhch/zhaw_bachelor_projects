import { Card, Col, List, Row } from "framework7-react";
import React from "react";
import { IConnection } from "./IConnection";

const timeStyle: React.CSSProperties = {
  padding: "1em",
};

const Connections = ({ connections }: { connections: IConnection[] }) => {
  return (
    <List>
      <Card>
        <Row style={timeStyle}>
          <Col width={30} className="departure-time">
            19:30
          </Col>
          <Col width={40}>ETA: 22 min</Col>
          <Col
            width={30}
            style={{ textAlign: "right" }}
            className="arrival-time"
          >
            22:00
          </Col>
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
