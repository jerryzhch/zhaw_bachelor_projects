import { Card, CardFooter } from "framework7-react";
import React from "react";
import { IFeedback } from "../../../utils/IFeedback";

const FeedbackCard = ({ feedback }) => {
  const f = feedback as IFeedback;
  const time = new Date(f.createdAt);

  const dateBuilder = (obj: Date) => {
    const date = `${obj.getDate()}.${obj.getMonth()}.${obj.getFullYear()}`;
    const time = `${obj.getHours()}:${obj.getMinutes()}:${obj.getSeconds()}`;
    return `${time} | ${date} `;
  };
  return (
    <Card title={"Name: " + f.name} content={f.text}>
      <CardFooter>{"Created At: " + dateBuilder(time)}</CardFooter>
    </Card>
  );
};

export default FeedbackCard;
