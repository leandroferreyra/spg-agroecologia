package spg.agroecologia.tesina.services.implementation;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import spg.agroecologia.tesina.services.EmailSenderService;

@RequiredArgsConstructor
@Service
public class EmailSenderServiceImpl implements EmailSenderService{

	
	private final JavaMailSender javaMailSender;
	
	@Value("${spring.mail.username}")
	String username;
	
	@Transactional
	@Override
	public void sendEmail(String to, String subject, String message) {
		SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
		simpleMailMessage.setFrom(username);
		simpleMailMessage.setTo(to);
		simpleMailMessage.setSubject(subject);
		simpleMailMessage.setText(message);
		
		this.javaMailSender.send(simpleMailMessage);
	}

}
