package spg.agroecologia.tesina.services;

public interface EmailSenderService {
	
	void sendEmail(String to, String subject, String message);

}
