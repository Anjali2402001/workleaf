import React, { useState } from "react";
import { Card, Form } from "react-bootstrap";

const NotificationSettings = () => {
  const [emailNotify, setEmailNotify] = useState(true);
  const [reminders, setReminders] = useState(true);

  return (
    <div className="container mt-5">
      <Card className="p-4 shadow-sm">
        <h4>Notification Settings</h4>

        <Form className="mt-3">
          <Form.Check
            type="switch"
            label="Email Notifications"
            checked={emailNotify}
            onChange={() => setEmailNotify(!emailNotify)}
          />

          <Form.Check
            type="switch"
            label="Timesheet / Leave Reminders"
            checked={reminders}
            onChange={() => setReminders(!reminders)}
          />
        </Form>
      </Card>
    </div>
  );
};

export default NotificationSettings;
