import axios from 'axios'
import { Block, Button, Col, Preloader, Row } from 'framework7-react'
import React, { useState } from 'react'
import { IAnalytics } from '../../utils/IAnalytics'

const FeedbackAnalytics = () => {
  const [analytics, setAnalytics] = useState<IAnalytics | undefined>(undefined)
  const [fetchingAnalytics, setFetchinggAnalytics] = useState(false)

  const getAnalytics = () => {
    setFetchinggAnalytics(true)

    axios
      .get("https://europe-west6-scadbuddy.cloudfunctions.net/FeedbackAnalytics", {
        auth: {
          username: "admin",
          password: "admin",
        },
      })
      .then((response) => {
        setAnalytics(response.data)
        setFetchinggAnalytics(false)
      });
  };
  
  return (
    <Block inset strong>
      <Row className="feedback-fetch feedback-analytics">
        <Col>
          <p>See the analytics</p>
        </Col>
        <Col>
          <Button onClick={getAnalytics} fill>
            Fetch
          </Button>
        </Col>
      </Row>
      {fetchingAnalytics && <Preloader></Preloader>}
      {analytics && (
        <>
          <p>{'Total Count: ' + analytics.count}</p>
          <p>{'Average Word Size: ' + analytics.avgWords}</p>
          <p>{'Frequency over 60 minutes: ' + analytics.rate}</p>
        </>
      )}
    </Block>
  )
}

export default FeedbackAnalytics
