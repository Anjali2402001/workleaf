import React, { useState, useEffect } from "react";
import {
  Container,
  Row,
  Col,
  Form,
  Button,
  Card,
  Alert,
} from "react-bootstrap";

const EditProfile = () => {

  const [formData, setFormData] = useState({
    fullName: "",
    email: "",
    phone: "",
    address: "",
  });

  const [profileImage, setProfileImage] = useState(null);
  const [previewImage, setPreviewImage] = useState(null);
  const [message, setMessage] = useState({ type: "", text: "" });

  // -------------------------
  // Load employee details from localStorage
  // -------------------------
  useEffect(() => {
    const storedData = {
      fullName: localStorage.getItem("empName") || "",
      email: localStorage.getItem("empEmail") || "",
      phone: localStorage.getItem("empPhone") || "",
      address: localStorage.getItem("empAddress") || "",
    };

    setFormData(storedData);

    const img = localStorage.getItem("empPhoto");
    if (img) setPreviewImage(img);

  }, []);

  // Handle input change
  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  // Handle profile image select
  const handleImageChange = (e) => {
    const file = e.target.files[0];

    if (file) {
      setProfileImage(file);
      const url = URL.createObjectURL(file);
      setPreviewImage(url);
    }
  };

  // Submit update
  const handleSubmit = (e) => {
    e.preventDefault();

    // update localStorage
    localStorage.setItem("empName", formData.fullName);
    localStorage.setItem("empPhone", formData.phone);
    localStorage.setItem("empAddress", formData.address);

    if (previewImage) {
      localStorage.setItem("empPhoto", previewImage);
    }

    setMessage({
      type: "success",
      text: "Profile updated successfully!",
    });
  };

  return (
    <Container className="mt-4">
      <Row className="justify-content-center">
        <Col md={7}>
          <Card className="p-4 shadow-sm">
            <h3 className="text-center mb-3">Edit Profile</h3>

            {message.text && (
              <Alert variant={message.type}>{message.text}</Alert>
            )}

            <Form onSubmit={handleSubmit}>

              {/* Profile Picture */}
              <div className="text-center mb-3">
                <img
                  src={
                    previewImage ||
                    "https://via.placeholder.com/120?text=Profile"
                  }
                  alt="profile_preview"
                  className="rounded-circle"
                  width="120"
                  height="120"
                />

                <Form.Group controlId="profileImage" className="mt-3">
                  <Form.Label className="btn btn-secondary btn-sm">
                    Upload Photo
                  </Form.Label>
                  <Form.Control
                    type="file"
                    accept="image/*"
                    onChange={handleImageChange}
                    style={{ display: "none" }}
                  />
                </Form.Group>
              </div>

              {/* Full Name */}
              <Form.Group className="mb-3">
                <Form.Label>Full Name</Form.Label>
                <Form.Control
                  type="text"
                  name="fullName"
                  value={formData.fullName}
                  onChange={handleChange}
                />
              </Form.Group>

              {/* Email (non-editable) */}
              <Form.Group className="mb-3">
                <Form.Label>Email Address</Form.Label>
                <Form.Control type="email" name="email" value={formData.email} disabled />
              </Form.Group>

              {/* Phone */}
              <Form.Group className="mb-3">
                <Form.Label>Phone Number</Form.Label>
                <Form.Control
                  type="text"
                  name="phone"
                  value={formData.phone}
                  onChange={handleChange}
                />
              </Form.Group>

              {/* Address */}
              <Form.Group className="mb-4">
                <Form.Label>Address</Form.Label>
                <Form.Control
                  as="textarea"
                  rows={3}
                  name="address"
                  value={formData.address}
                  onChange={handleChange}
                />
              </Form.Group>

              <Button type="submit" variant="primary" className="w-100">
                Save Changes
              </Button>
            </Form>
          </Card>
        </Col>
      </Row>
    </Container>
  );
};

export default EditProfile;
