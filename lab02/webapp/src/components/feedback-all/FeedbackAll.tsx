import { Block, Button, Col, List, Preloader, Row } from 'framework7-react'
import React, { useState } from 'react'
import { IFeedback } from '../../utils/IFeedback'
import FeedbackCard from './feedback-card/FeedbackCard'

const FeedbackAll = () => {
  const [feedbacks, setFeedbacks] = useState<IFeedback[]>([])
  const [fetchingFeedbacks, setFetchingFeedbacks] = useState(false)
  const getFeedbacks = () => {
    setFetchingFeedbacks(true)
    setFeedbacks([])
    setFetchingFeedbacks(false)
  }
  return (
    <Block inset strong>
      <Row className="feedback-fetch feedback-all">
        <Col>
          <p>See all feedbacks</p>
        </Col>
        <Col>
          <Button onClick={getFeedbacks} fill>
            Fetch
          </Button>
        </Col>
      </Row>
      {fetchingFeedbacks && <Preloader></Preloader>}
      {feedbacks && feedbacks.map((f) => <FeedbackCard feedback={f}></FeedbackCard>)}
    </Block>
  )
}

export default FeedbackAll
