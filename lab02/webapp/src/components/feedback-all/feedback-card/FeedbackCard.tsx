import { Card } from 'framework7-react'
import React from 'react'
import { IFeedback } from '../../../utils/IFeedback'

const FeedbackCard = ({ feedback }) => {
  const f = feedback as IFeedback
  return <Card title={'Name: ' + f.name} content={f.text} />
}

export default FeedbackCard
