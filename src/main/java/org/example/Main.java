package org.example;

import jakarta.mail.*;
import jakarta.mail.internet.*;

import java.io.File;
import java.util.*;

public class Main {

    // ================= SMTP CONFIG =================
    private static final String SMTP_HOST = "smtp.gmail.com";
    private static final String SMTP_PORT = "587";

    private static final String FROM_EMAIL = "shubhamkrgupta2026@gmail.com";

    // 🔐 Get App Password from Environment Variable
    private static final String APP_PASSWORD = "daui xjom xgln vwtl";  //shubhamkrgupta2026@gmail.com
    //private static final String APP_PASSWORD = "rtws vobm xqxy ayoa";   //shubhamkrgupta004@gmail.com

    // ================= RESUME PATH =================
    private static final String RESUME_PATH =
            "C:\\Users\\ASUS\\Desktop\\shubhamResume6.3.pdf";  //shubhamkrgupta2026@gmail.com
            //"C:\\Users\\ASUS\\Desktop\\shubhamResume6.1.pdf";  //shubhamkrgupta004@gmail.com
    // ================= SAFE LIMITS =================
    private static final int MAX_EMAILS_PER_DAY = 150;
    private static final int BATCH_SIZE = 5;
    private static final int BATCH_DELAY_MS = 30000; // 1 minute

    public static void main(String[] args) {

        List<String> recipients = Arrays.asList(
                // add emails her





        );

        sendEmails(recipients);
    }

    private static void sendEmails(List<String> recipients) {

        if (APP_PASSWORD == null) {
            System.out.println("❌ App password not found in environment variable.");
            return;
        }

        File resume = new File(RESUME_PATH);
        if (!resume.exists()) {
            System.out.println("❌ Resume file NOT FOUND.");
            return;
        }

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", SMTP_HOST);
        props.put("mail.smtp.port", SMTP_PORT);

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(FROM_EMAIL, APP_PASSWORD);
            }
        });

        int sentCount = 0;
        int batchCounter = 0;
        Random random = new Random();

        for (String toEmail : recipients) {

            if (sentCount >= MAX_EMAILS_PER_DAY) break;

            try {

                Message message = new MimeMessage(session);
                message.setFrom(new InternetAddress(FROM_EMAIL));
                message.setRecipients(Message.RecipientType.TO,
                        InternetAddress.parse(toEmail));

                message.setSubject("Application for Software Developer Role");

                // -------- Clean & Short Professional Body --------
                MimeBodyPart textPart = new MimeBodyPart();
                textPart.setText(
                        "Dear Hiring Manager,\n\n" +
                                "I hope you are doing well.\n\n" +
                                "My name is Shubham Kumar Gupta, and I have recently completed my B.Tech in Computer Science Engineering.\n\n" +
                                "I have experience in Java, Spring Boot, and full-stack development using React.js and Node.js, along with strong problem-solving skills (1000+ DSA problems solved). I also have hands-on exposure to GenAI concepts and APIs.\n\n" +
                                "I am actively seeking Software Development opportunities and would be glad to contribute to your team.\n\n" +
                                "Please find my resume attached. I look forward to your response.\n\n" +
                                "Best regards,\n" +
                                "Shubham Kumar Gupta\n" +
                                "GitHub: https://github.com/shubhamgupta8899\n" +
                                "LinkedIn: https://www.linkedin.com/in/shubham-gupta-314a54257/\n" +
                                "Mobile: +91 9905998989"

                );

                MimeBodyPart attachmentPart = new MimeBodyPart();
                attachmentPart.attachFile(resume);

                Multipart multipart = new MimeMultipart();
                multipart.addBodyPart(textPart);
                multipart.addBodyPart(attachmentPart);

                message.setContent(multipart);

                Transport.send(message);

                sentCount++;
                batchCounter++;

                System.out.println("✅ Sent to: " + toEmail);

                // Small random delay between emails (5–10 sec)
                int randomDelay = 5000 + random.nextInt(5000);
                Thread.sleep(randomDelay);

                // After every 5 emails → wait 1 minute
                if (batchCounter == BATCH_SIZE) {
                    System.out.println("⏳ Batch complete. Waiting 1 minute...");
                    Thread.sleep(BATCH_DELAY_MS);
                    batchCounter = 0;
                }

            } catch (Exception e) {
                System.out.println("❌ Failed: " + toEmail);
                e.printStackTrace();
            }
        }

        System.out.println("\n🎯 Total Emails Sent Today: " + sentCount);
    }
}
