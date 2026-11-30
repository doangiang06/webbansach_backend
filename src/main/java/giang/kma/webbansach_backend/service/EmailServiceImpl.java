package giang.kma.webbansach_backend.service;
import org.springframework.stereotype.Service;
import java.util.AbstractMap.SimpleEntry;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
@Service
public class EmailServiceImpl implements EmailService {

private JavaMailSender emailSender;
@Autowired 
public EmailServiceImpl(JavaMailSender emailSender){
    this.emailSender=emailSender;
}
    @Override
    public void sendMessage(String from, String to, String subject, String text) {
      //MimeMailMessage cho phpes đính kèm file vd hình ảnh ..
      //SimpleMailMessage chỉ text
      SimpleMailMessage message = new SimpleMailMessage();
      message.setFrom(from);
      message.setTo(to);
      message.setSubject(subject);
      message.setText(text);
      // gửi email
      emailSender.send(message);

    }

}
