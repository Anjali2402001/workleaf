import React from "react";
import { Card } from "react-bootstrap";

const HelpSupport = () => {
  return (
    <div className="container mt-5">
      <Card className="p-4 shadow-sm">
        <h4>Help & Support</h4>

        <div className="mt-3">
          <p><strong>Contact HR:</strong> hr@company.com</p>
          <p><strong>Raise a Query:</strong> support@company.com</p>
          <p><strong>FAQs:</strong> Coming soon...</p>
        </div>
      </Card>
    </div>
  );
};

export default HelpSupport;
