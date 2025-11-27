package com.senac.pjavamail.controller;

import com.senac.pjavamail.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Properties;

@RestController
public class EmailController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/enviar")
    public String dispararEmail(@RequestParam String para, @RequestParam String nome) {
        try {
            emailService.enviarEmailComConteudoDoArquivo(para, nome);
            return "<h1>Sucesso!</h1><p>E-mail enviado.</p>";
        } catch (Exception e) {
            e.printStackTrace(); // Olhe o console se der erro
            return "Erro ao enviar: " + e.getMessage();
        }
    }

    @GetMapping("/teste-final")
    public String testeHardcoded() {
        JavaMailSenderImpl sender = new JavaMailSenderImpl();
        sender.setHost("smtp.gmail.com");
        sender.setPort(587);

        // 1. SEU EMAIL (COM DOIS Z, CONFIRMADO)
        sender.setUsername("gustavodinizz966@gmail.com");

        // 2. A SENHA DE APP (COLE AQUI AS 16 LETRAS QUE O GOOGLE TE DEU)
        // NÃO COLOQUE "abcdefghijklmnop"
        // NÃO COLOQUE A SUA SENHA DE LOGIN DO EMAIL
        // COLOQUE A SENHA DA TELA AMARELA
        sender.setPassword("fcmu hffc aoiu kdur ");

        Properties props = sender.getJavaMailProperties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.debug", "true");

        // --- CORREÇÃO DO ERRO PKIX (ANTIVIRUS/REDE) ---
        // Isso impede que o erro de certificado bloqueie o envio
        props.put("mail.smtp.ssl.trust", "*");
        props.put("mail.smtp.ssl.checkserveridentity", "false");
        // ----------------------------------------------

        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setFrom("gustavodinizz966@gmail.com");
            msg.setTo("gustavodinizz966@gmail.com");
            msg.setSubject("Teste Final - Vai funcionar");
            msg.setText("Se você está lendo isso, a saga acabou! Funcionou!");

            sender.send(msg);
            return "<h1>SUCESSO!</h1> <p>Verifique sua caixa de entrada (ou Spam).</p>";
        } catch (Exception e) {
            e.printStackTrace();
            return "<h1>FALHA</h1> Causa: " + e.getMessage();
        }
    }
}