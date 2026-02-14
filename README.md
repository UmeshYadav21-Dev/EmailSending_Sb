# 📧 Email Sending Project - Spring Boot

This is a Spring Boot project that sends emails using **Spring MailSender**.

---

## 🚀 Features

- Send email notifications
- Gmail SMTP configuration
- Secure App Password support
- Environment variable based setup

---

## 🛠 Technologies Used

- Java 17
- Spring Boot
- Spring MailSender
- Maven

---

## ⚙️ Setup Instructions

### Step 1: Enable Gmail 2-Step Verification

Go to:

Google Account → Security → 2-Step Verification

---

### Step 2: Generate App Password

Google Account → App Passwords → Generate

---

### Step 3: Configure Environment Variables

Create a `.env` file:

```env
MAIL_USERNAME=yourmail@gmail.com
MAIL_PASSWORD=your-app-password
