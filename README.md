 Automated Job Application Email Sender

##  Overview

This project is a **Java-based automated email sender** designed to simplify the process of applying for job opportunities. It allows users to send personalized job application emails with their resume attached to multiple recruiters or hiring managers efficiently.

The application uses **Jakarta Mail API** to connect with Gmail's SMTP server and send emails securely. It also includes features such as batch processing, delays between emails, and daily sending limits to prevent spam detection and comply with email service provider guidelines.

---

##  Features

*  Send job application emails to multiple recipients.
*  Automatically attach your resume (PDF format).
*  Secure SMTP authentication using Gmail App Password.
*  Random delay between emails to mimic human behavior.
*  Batch processing to avoid sending too many emails at once.
*  Configurable daily email sending limit.
*  Detailed console logs showing successful and failed email deliveries.


##  Technologies Used

* **Java**
* **Jakarta Mail API**
* **Gmail SMTP Server**
* **Maven** (Dependency Management)

---

##  Project Structure

```
src/
└── main/
    └── java/
        └── org/example/
            └── Main.java




##  Configuration

Before running the application, update the following fields in the `Main.java` file:

### SMTP Configuration

```java
private static final String SMTP_HOST = "smtp.gmail.com";
private static final String SMTP_PORT = "587";
```

### Sender Email

```java
private static final String FROM_EMAIL = "your-email@gmail.com";
```

### Gmail App Password

Generate an **App Password** from your Google Account settings and configure it:

```java
private static final String APP_PASSWORD = "your-app-password";
```

> **Important:** Never hardcode your credentials in production applications. It is recommended to use environment variables.

Example:

```java
private static final String APP_PASSWORD = System.getenv("EMAIL_APP_PASSWORD");
```

### Resume Path

Specify the absolute path of your resume:

```java
private static final String RESUME_PATH =
        "C:\\Users\\YourName\\Desktop\\Resume.pdf";
```

### Email Limits

Customize email sending behavior:

```java
private static final int MAX_EMAILS_PER_DAY = 150;
private static final int BATCH_SIZE = 5;
private static final int BATCH_DELAY_MS = 30000;
```

---

##  How to Run

### 1. Clone the Repository

```bash
git clone https://github.com/your-username/Automated-Email-Sender.git
cd Automated-Email-Sender
```

### 2. Add Jakarta Mail Dependency

For Maven:

```xml
<dependency>
    <groupId>com.sun.mail</groupId>
    <artifactId>jakarta.mail</artifactId>
    <version>2.0.1</version>
</dependency>
```

### 3. Add Recipient Emails

Update the recipient list:

```java
List<String> recipients = Arrays.asList(
    "hr1@company.com",
    "hr2@company.com",
    "recruiter@company.com"
);
```

### 4. Run the Application

Execute the `Main.java` file from your IDE or use Maven:

```bash
mvn compile
mvn exec:java
```

---

##  Email Template

The application sends a professional email containing:

* Introduction about the candidate.
* Technical skills and expertise.
* Interest in Software Development opportunities.
* Resume attachment.
* Contact information including GitHub and LinkedIn profiles.

---

##  Security Recommendations

* Never commit your email password or App Password to GitHub.
* Use environment variables or external configuration files.
* Consider implementing encrypted configuration management for production use.

---

##  Usage Guidelines

* Respect Gmail's sending limits and policies.
* Use this tool responsibly for genuine job applications.
* Avoid mass unsolicited emailing (spam).

---

##  Future Enhancements

* Read recipient emails from CSV or Excel files.
* Personalized email templates for different companies.
* Email tracking and delivery reports.
* GUI interface using JavaFX or Swing.
* Database integration for application history.
* Support for multiple email providers.

---

##  Author

**Shubham Kumar Gupta**

* GitHub: https://github.com/shubhamgupta8899
* LinkedIn: https://www.linkedin.com/in/shubham-gupta-314a54257/
* Email: [shubhamkrgupta2026@gmail.com](mailto:shubhamkrgupta2026@gmail.com)

This project is intended for educational and personal job application purposes. Feel free to modify and enhance it according to your needs.
