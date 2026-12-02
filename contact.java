// Display current year
    document.getElementById("currentYear").textContent = new Date().getFullYear();

    // Form submit
    var inquiryForm = document.getElementById("inquiryForm");
    var statusMessage = document.getElementById("inquiryStatus");

    inquiryForm.addEventListener("submit", function (event) {
      event.preventDefault();

      var name = document.getElementById("inquiryName").value.trim();
      var email = document.getElementById("inquiryEmail").value.trim();
      var category = document.getElementById("inquiryCategory").value;
      var subject = document.getElementById("inquirySubject").value.trim();
      var message = document.getElementById("inquiryMessage").value.trim();

      if (name === "" || email === "" || category === "" || subject === "" || message === "") {
        statusMessage.textContent = "Please complete all fields.";
        statusMessage.className = "feedback-status error";
        return;
      }

      var inquiry = {
        name: name,
        email: email,
        category: category,
        subject: subject,
        message: message,
        date: new Date().toLocaleString()
      };

      var inquiries = JSON.parse(localStorage.getItem("hotWheelsInquiries")) || [];
      inquiries.push(inquiry);
      localStorage.setItem("hotWheelsInquiries", JSON.stringify(inquiries));

      statusMessage.textContent = "✓ Your inquiry has been submitted successfully! Thank you.";
      statusMessage.className = "feedback-status success";
      inquiryForm.reset();
    });