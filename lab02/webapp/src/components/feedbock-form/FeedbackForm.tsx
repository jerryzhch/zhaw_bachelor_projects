import { Block, Button, f7, List, ListInput } from 'framework7-react'
import React, { useEffect, useState } from 'react'

const FeedbackForm = () => {
  const [feedbackSent, setFeedbackSent] = useState(false)
  const sendFeeback = () => {
    var formData = f7.form.convertToData('#my-form')
    console.log(formData)
    setFeedbackSent(true)
  }

  useEffect(() => {
    if (feedbackSent) {
      f7.dialog.alert('Feedback sent', 'Confirmation', () => {
        setFeedbackSent(false)
      })
    }
  }, [feedbackSent])
  return (
    <Block inset strong>
      <p>Provide your opinion below</p>
      <form id="my-form">
        <List inset>
          <ListInput label="Your Name" name="name" type="text" placeholder="Your name" clearButton />
          <ListInput label="Your Opinion" name="text" floatingLabel type="textarea" resizable placeholder="Your Opinion"></ListInput>
        </List>
      </form>
      <Button onClick={sendFeeback} fill>
        Send Feedback
      </Button>
    </Block>
  )
}

export default FeedbackForm
