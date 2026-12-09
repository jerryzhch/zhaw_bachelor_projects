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
          <Col width={40}>
            <p style={{ textAlign: "center", margin: 0 }}>ETA: 22 min</p>
          </Col>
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
        <Row
          style={{ justifyContent: "space-evenly" }}
          className="wagon-display"
        >
          <Col width={100}>
            <p style={{ textAlign: "center" }}>Wagon occupacy</p>
          </Col>
          <Col
            style={{
              display: "flex",
              alignItems: "center",
              justifyContent: "center",
              backgroundImage:
                "linear-gradient(to bottom, white 70%, rgba(255,0,0,0.7))",
              borderTop: "1px black solid",
              height: "50px",
            }}
          >
            A (2.)
          </Col>
          <Col
            style={{
              display: "flex",
              alignItems: "center",
              justifyContent: "center",
              backgroundImage:
                "linear-gradient(to bottom, white 50%, rgba(255,0,0,0.7))",
              borderTop: "1px black solid",
              height: "50px",
            }}
          >
            B (1.)
          </Col>
          <Col
            style={{
              display: "flex",
              alignItems: "center",
              justifyContent: "center",
              backgroundImage:
                "linear-gradient(to bottom, white 20%, rgba(255,0,0,0.7))",
              borderTop: "1px black solid",
              height: "50px",
            }}
          >
            C (2.)
          </Col>
        </Row>
      </Card>
    </List>
  );
};

export default Connections;
