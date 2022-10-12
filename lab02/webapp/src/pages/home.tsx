import React from "react";
import { Page, Navbar, NavTitle, Block, List, ListInput, Row, Col, Button } from "framework7-react";
import FeedbackAll from "../components/feedback-all/FeedbackAll";
import FeedbackAnalytics from "../components/feedback-analytics/feedbackAnalytics";
import FeedbackForm from "../components/feedbock-form/FeedbackForm";

const HomePage = () => (
  <Page name="home">
    {/* Top Navbar */}
    <Navbar>
      <NavTitle>Functional Feedback Form</NavTitle>
    </Navbar>
    {/* Toolbar */}
    {/* Page content */}
    <Row>
      <Col width="100" small="50">
        <FeedbackForm />
      </Col>
      <Col width="100" small="50">
        <FeedbackAnalytics />
      </Col>
      <Col width="100" small="50" style={{ maxHeight: "50vh", overflow: "auto" }}>
        <FeedbackAll />
      </Col>
    </Row>
  </Page>
);
export default HomePage;
