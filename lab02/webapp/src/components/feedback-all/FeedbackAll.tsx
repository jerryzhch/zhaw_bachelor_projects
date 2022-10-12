import axios from "axios";
import { Block, Button, Col, List, Preloader, Row } from "framework7-react";
import React, { useState } from "react";
import { IFeedback } from "../../utils/IFeedback";
import FeedbackCard from "./feedback-card/FeedbackCard";

const FeedbackAll = () => {
  const [feedbacks, setFeedbacks] = useState<IFeedback[]>([]);
  const [fetchingFeedbacks, setFetchingFeedbacks] = useState(false);
  const getFeedbacks = () => {
    setFetchingFeedbacks(true);

    axios
      .get("https://europe-west6-scadbuddy.cloudfunctions.net/FeedbackList", {
        auth: {
          username: "admin",
          password: "admin",
        },
        headers: {
          "Access-Control-Allow-Origin": "*",
        },
      })
      .then((response) => {
        setFetchingFeedbacks(false);
        setFeedbacks(mapResultsToStructure(response.data));
      });
  };
  const mapResultsToStructure = (array: []) => {
    const feedbackArray: IFeedback[] = array.map<IFeedback>((el) => {
      return { createdAt: el["CreateTime"], name: el["Name"], text: el["Text"] } as unknown as IFeedback;
    });
    feedbackArray.sort((a, b) => new Date(a.createdAt).getTime() - new Date(b.createdAt).getTime()).reverse();
    return feedbackArray;
  };
  return (
    <Block inset strong>
      <Row className="feedback-fetch feedback-all">
        <Col>
          <p>See all feedbacks (newest first)</p>
        </Col>
        <Col>
          <Button onClick={getFeedbacks} fill>
            Fetch
          </Button>
        </Col>
      </Row>
      {fetchingFeedbacks && <Preloader></Preloader>}
      {feedbacks && feedbacks.map((f) => <FeedbackCard key={f.createdAt} feedback={f}></FeedbackCard>)}
    </Block>
  );
};

export default FeedbackAll;
