import { Block, Button, f7, List, ListInput } from "framework7-react";
import React, { useEffect, useState } from "react";
import axios from "axios";

const FeedbackForm = () => {
  const [feedbackSent, setFeedbackSent] = useState({ state: false, statusCode: 0 });
  const [inputNameValid, setInputNameValid] = useState(false);
  const [inputTextValid, setInputTextValid] = useState(false);

  const sendFeeback = async () => {
    var formData = f7.form.convertToData("#my-form");
    console.log(formData);
    //const status = await postData("https://europe-west6-scadbuddy.cloudfunctions.net/FeedbackCreate", formData);
    axios
      .post("https://europe-west6-scadbuddy.cloudfunctions.net/FeedbackCreate", formData)
      .then((response) => {
        setFeedbackSent({ state: true, statusCode: response.status });
      })
      .catch((err) => {
        f7.dialog.alert("Api Call did not go through", "Something went wrong", () => {});
        console.log(err);
      });
  };

  useEffect(() => {
    if (feedbackSent.state) {
      if (feedbackSent.statusCode == 201) {
        f7.dialog.alert("Feedback sent", "Confirmation", () => {
          setFeedbackSent({ state: false, statusCode: feedbackSent.statusCode });
        });
      } else {
        f7.dialog.alert("Feedback not sent: Status Code: " + feedbackSent.statusCode, "Something went wrong", () => {
          setFeedbackSent({ state: false, statusCode: feedbackSent.statusCode });
        });
      }
    }
  }, [feedbackSent]);
  return (
    <Block inset strong>
      <p>Provide your opinion below</p>
      <form id="my-form">
        <List inset>
          <ListInput
            id="form-name"
            label="Your Name"
            name="name"
            type="text"
            placeholder="Your name"
            clearButton
            required
            validate
            onValidate={(isValid: boolean) => setInputNameValid(isValid)}
          />
          <ListInput
            label="Your Opinion"
            name="text"
            floatingLabel
            type="textarea"
            resizable
            placeholder="Your Opinion"
            required
            validate
            onValidate={(isValid: boolean) => setInputTextValid(isValid)}
          ></ListInput>
        </List>
      </form>
      <Button onClick={sendFeeback} disabled={!(inputNameValid && inputTextValid)} fill>
        Send Feedback
      </Button>
    </Block>
  );
};

export default FeedbackForm;
