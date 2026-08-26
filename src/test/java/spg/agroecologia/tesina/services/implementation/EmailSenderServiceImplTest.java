package spg.agroecologia.tesina.services.implementation;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.test.util.ReflectionTestUtils;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(MockitoExtension.class)
class EmailSenderServiceImplTest {

	@Mock
	private JavaMailSender javaMailSender;

	private EmailSenderServiceImpl service;

	@BeforeEach
	void setUp() {
		service = new EmailSenderServiceImpl(javaMailSender);
		ReflectionTestUtils.setField(service, "username", "agroecologiaspg@gmail.com");
	}

	@Test
	void envioMailConstruyeYEnviaElMensajeCorrecto() {
		service.sendEmail("destino@test.com", "Asunto", "Mensaje de prueba");

		ArgumentCaptor<SimpleMailMessage> captor = ArgumentCaptor.forClass(SimpleMailMessage.class);
		verify(javaMailSender).send(captor.capture());

		SimpleMailMessage enviado = captor.getValue();
		assertThat(enviado.getFrom()).isEqualTo("agroecologiaspg@gmail.com");
		assertThat(enviado.getTo()).containsExactly("destino@test.com");
		assertThat(enviado.getSubject()).isEqualTo("Asunto");
		assertThat(enviado.getText()).isEqualTo("Mensaje de prueba");
	}

}
