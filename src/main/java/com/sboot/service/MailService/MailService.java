//package com.sboot.service.MailService;
//
//import java.security.SecureRandom;
//import java.util.Map;
//import java.util.concurrent.ConcurrentHashMap;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.mail.SimpleMailMessage;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.stereotype.Service;
//
//@Service
//public class MailService {
//
//    @Autowired
//    private JavaMailSender mailSender;
//
//    public void sendRegistrationEmail(String toEmail, String username, String rawPassword) {
//        String subject = "Welcome to OrderCraft!";
//        String message = String.format(
//                "Hi %s,\n\nYour account has been successfully created.\n\nUsername: %s\nPassword: %s\n\nPlease log in and change your password as soon as possible.\n\nRegards,\nOrderCraft Team",
//                username, username, rawPassword
//        );
//
//        SimpleMailMessage mail = new SimpleMailMessage();
//        mail.setTo(toEmail);
//        mail.setSubject(subject);
//        mail.setText(message);
//        mailSender.send(mail);
//    }
//    
//    
//    public void sendEmail(String to, String subject, String text) {
//        SimpleMailMessage message = new SimpleMailMessage();
//        message.setTo(to);
//        message.setSubject(subject);
//        message.setText(text);
//        mailSender.send(message);
//    }
//    
//    
//    public void OtpService(JavaMailSender mailSender) {
//        this.mailSender = mailSender;
//    }
//
//    private final Map<String, String> otpStorage = new ConcurrentHashMap<>();
//
//    public String generateAndStoreOtp(String email) {
//        String otp = String.valueOf(100000 + new SecureRandom().nextInt(900000));
//        otpStorage.put(email, otp);
//        sendOtpEmail(email, otp);
//        return otp;
//    }
//
//    public boolean verifyOtp(String email, String otp) {
//        String expectedOtp = otpStorage.get(email);
//        if (expectedOtp == null || otp == null) {
//            return false;
//        }
//        return expectedOtp.equals(otp);
//    }
//
//    private void sendOtpEmail(String to, String otp) {
//        SimpleMailMessage message = new SimpleMailMessage();
//        message.setTo(to);
//        message.setSubject("Your OTP Code");
//        message.setText("Your OTP code is: " + otp + "\n\nPlease use this to reset your password. The code will expire shortly.");
//        mailSender.send(message);
//    }
//    
//    
//    public void sendSimpleMessage(String to, String subject, String text) {
//        SimpleMailMessage message = new SimpleMailMessage();
//        message.setFrom("noreply@yourdomain.com"); // or your configured email
//        message.setTo(to);
//        message.setSubject(subject);
//        message.setText(text);
//        mailSender.send(message);
//    }
//}





package com.sboot.service.MailService;
 
import java.nio.charset.StandardCharsets;
import org.springframework.core.io.ByteArrayResource;
import java.security.SecureRandom;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
 
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.util.ByteArrayDataSource;
import jakarta.activation.DataHandler;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.io.ByteArrayInputStream;
 
import java.util.Properties;
 
@Service
public class MailService {
 
    @Autowired
    private JavaMailSender mailSender;
 
    public void sendRegistrationEmail(String toEmail, String username, String rawPassword) {
        String subject = "Welcome to OrderCraft!";
        String message = String.format(
                "Hi %s,\n\nYour account has been successfully created.\n\nUsername: %s\nPassword: %s\n\nPlease log in and change your password as soon as possible.\n\nRegards,\nOrderCraft Team",
                username, username, rawPassword
        );
 
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setTo(toEmail);
        mail.setSubject(subject);
        mail.setText(message);
        mailSender.send(mail);
    }
    
    
    public void sendEmail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        mailSender.send(message);
    }
    
    
    public void OtpService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }
 
    private final Map<String, String> otpStorage = new ConcurrentHashMap<>();
 
    public String generateAndStoreOtp(String email) {
        String otp = String.valueOf(100000 + new SecureRandom().nextInt(900000));
        otpStorage.put(email, otp);
        sendOtpEmail(email, otp);
        return otp;
    }
 
    public boolean verifyOtp(String email, String otp) {
        String expectedOtp = otpStorage.get(email);
        if (expectedOtp == null || otp == null) {
            return false;
        }
        return expectedOtp.equals(otp);
    }
 
    private void sendOtpEmail(String to, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Your OTP Code");
        message.setText("Your OTP code is: " + otp + "\n\nPlease use this to reset your password. The code will expire shortly.");
        mailSender.send(message);
    }
    
    
    public void sendSimpleMessage(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("noreply@yourdomain.com"); // or your configured email
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        mailSender.send(message);
    }

    
    public void sendInvoiceEmail(String toEmail, String subject, String text, String fileName,byte[] pdfBytes) {
        try {
        	
        	if (pdfBytes == null || pdfBytes.length == 0) {
                throw new RuntimeException("PDF content is empty. Cannot send invoice.");
            }
        	
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(toEmail);
            helper.setSubject(subject);
            helper.setText(text,true);

            

            helper.addAttachment(fileName, new ByteArrayResource(pdfBytes));
            mailSender.send(message);

            System.out.println("✅ Invoice email sent to: " + toEmail);

        } catch (Exception e) {
            System.err.println("❌ Error sending invoice email: " + e.getMessage());
            throw new RuntimeException("Failed to send invoice email", e);
        }
    }
    
   
}