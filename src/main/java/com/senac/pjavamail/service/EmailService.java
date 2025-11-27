package com.senac.pjavamail.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.IOException; // Importante para erros de leitura de arquivo
import java.nio.file.Files; // Importante para ler o arquivo
import java.nio.file.Path;  // Importante para achar o caminho

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void enviarEmailComConteudoDoArquivo(String destinatario, String nomeUsuario) throws MessagingException {

        // 1. Preparar a mensagem
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

        helper.setFrom("noreply@escola.com.br");
        helper.setTo(destinatario);
        helper.setSubject("Mensagem Importante do Arquivo");

        // 2. LER O ARQUIVO "exemplo.txt"
        String conteudoDoArquivo = "";
        try {
            // O método readString lê tudo o que está no txt e joga na variável String
            conteudoDoArquivo = Files.readString(Path.of("exemplo.txt"));
        } catch (IOException e) {
            // Se não achar o arquivo, coloca uma mensagem de erro padrão
            conteudoDoArquivo = "Erro: Não foi possível ler o arquivo exemplo.txt";
            e.printStackTrace();
        }

        // 3. MONTAR O CORPO DO E-MAIL
        // Vamos misturar HTML com o texto que veio do arquivo
        String htmlContent = "<html>" +
                "<body>" +
                "<h1 style='color: #2E86C1;'>Olá, Pessoa!</h1>" +
                "<p>Abaixo está o conteúdo lido diretamente do arquivo de texto:</p>" +

                // Aqui criamos uma caixa cinza para destacar o texto do arquivo
                "<div style='border: 1px solid #ccc; padding: 10px; background-color: #f9f9f9;'>" +
                "<pre>" + conteudoDoArquivo + "</pre>" +
                "</div>" +

                "<p>Atenciosamente,<br>Gustavo Diniz</p>" +
                "</body>" +
                "</html>";

        // 4. Definir o texto no helper
        helper.setText(htmlContent, true); // true = é HTML

        // 5. Enviar
        mailSender.send(message);
        System.out.println("E-mail enviado com o conteúdo do arquivo!");
    }
}