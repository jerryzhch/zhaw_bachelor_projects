import React from 'react'
import { Page, Navbar, NavTitle, Block, List, ListInput, Row, Col, Button } from 'framework7-react'
import FeedbackAll from '../components/feedback-all/FeedbackAll'
import FeedbackAnalytics from '../components/feedback-analytics/feedbackAnalytics'
import FeedbackForm from '../components/feedbock-form/FeedbackForm'

const HomePage = () => (
  <Page name="home">
    {/* Top Navbar */}
    <Navbar>
      <NavTitle>Functional Feedback Form</NavTitle>
    </Navbar>
    {/* Toolbar */}
    {/* Page content */}
    <Row>
      <Col width="100" medium="33">
        <FeedbackForm />
      </Col>
      <Col width="100" medium="33">
        <FeedbackAll />
      </Col>
      <Col width="100" medium="33">
        <FeedbackAnalytics />
      </Col>
    </Row>
  </Page>
)
export default HomePage
