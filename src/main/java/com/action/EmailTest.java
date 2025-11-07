package com.action;


import java.util.Map;
import java.util.Properties;
import java.util.Random;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.servlet.http.HttpServletResponse;

import com.dao.UserDao;
import com.daoimpl.UserDaoimpl;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;

import com.model.User;
import org.mindrot.jbcrypt.BCrypt;

public class EmailTest extends ActionSupport {

	String from = "akash48978@gmail.com";
	String password = "axmucayditqduinb";
	private String inputCode;


	private String email;
	private String password1;
	private String name;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword1() {
		return password1;
	}

	public void setPassword1(String password1) {
		this.password1 = password1;
	}

	UserDao dao=new UserDaoimpl();

	HttpServletResponse response;


	public String getInputCode() {
		return inputCode;
	}

	public void setInputCode(String inputCode) {
		this.inputCode = inputCode;
	}

	public String register() {


		return "SUCCESS";
	}


	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String checkUser() {
		String code = String.format("%06d", new Random().nextInt(999999));

		System.out.println(getName()+getEmail()+getPassword1());
		Map<String, Object> session = ActionContext.getContext().getSession();
		session.put("verificationCode", code);

		String subject = "Your Verification Code";
		String messageText = "Your verification code is: " + code;

		System.out.println(code);
		Properties props = new Properties();
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		props.put("mail.smtp.host", "smtp.gmail.com");
		props.put("mail.smtp.port", "587");
// Force TLS v1.2
		props.put("mail.smtp.ssl.protocols", "TLSv1.2");
		props.put("mail.smtp.ssl.trust", "smtp.gmail.com");


		Session mailSession = Session.getInstance(props, new Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
				return new PasswordAuthentication(from, password);
			}
		});

		try {
			Message message = new MimeMessage(mailSession);
			message.setFrom(new InternetAddress(from));
			message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(email));
			message.setSubject(subject);
			message.setText(messageText);
			Transport.send(message);
			System.out.println("Verification code sent to: " + email);
		} catch (MessagingException e) {
			e.printStackTrace();
		}

		return "SUCCESS";
	}


	public String verifyCode() {
		Map<String, Object> session = ActionContext.getContext().getSession();
		String storedCode = (String) session.get("verificationCode");

		System.out.println("Stored Code: " + storedCode);
		System.out.println("Input Code: " + inputCode);

		if (inputCode != null && inputCode.equals(storedCode)) {
			User user = new User();
			user.setName(name);
			user.setEmail(email);
			System.out.println(name+email);
			System.out.println(name+email+"pass"+password1);
			String secreatKey= BCrypt.gensalt();
			String hashedPassword = BCrypt.hashpw(password,secreatKey);
			user.setPassword(hashedPassword);

			user.setSecretKey(secreatKey);

			dao.addUser(user);
			return "SUCCESS";
		} else {
			return "ERROR";
		}
	}

}