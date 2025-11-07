package com.mail;

import java.util.*;
import javax.mail.*;
import javax.mail.internet.*;

public class TestEmail {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input recipient email
        System.out.print("Enter your email: ");
        String to = scanner.nextLine();

        // Sender email (use your Gmail or another SMTP service)
        String from = "alywajid16@gmail.com";
        String password = "dwnblfzpgixikjkh"; // ⚠️ App password, not Gmail login password

        // Generate 6-digit verification code
        String code = String.format("%06d", new Random().nextInt(999999));
        System.out.println("Generated code: " + code);

        String subject = "Your Verification Code";
        String messageText = "Your verification code is: " + code;

        // SMTP Properties
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        // Create session with authentication
        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, password);
            }
        });

        try {
            // Build message
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
            message.setSubject(subject);
            message.setText(messageText);

            // Send email
            Transport.send(message);
            System.out.println("Verification code sent to: " + to);
        } catch (MessagingException e) {
            e.printStackTrace();
            return;
        }

        // Ask user to verify
        System.out.print("Enter the code you received: ");
        String inputCode = scanner.nextLine();

        if (inputCode.equals(code)) {
            System.out.println("✅ Success: Code matched!");
        } else {
            System.out.println("❌ Failed: Code did not match.");
        }

        scanner.close();
    }
}
