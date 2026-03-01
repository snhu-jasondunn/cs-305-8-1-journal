package com.snhu.sslserver;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class SslServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SslServerApplication.class, args);
	}

}

@Service
class HashService {
    private static final String ALGORITHM = "SHA-256";

    public String generateSha256Hex(String data) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance(ALGORITHM);
        byte[] hashBytes = md.digest(data.getBytes(StandardCharsets.UTF_8));
        
        // Convert byte array to Hexadecimal String
        StringBuilder sb = new StringBuilder();
        for (byte b : hashBytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}


@RestController
class SslServerController {

    private final HashService hashService;

    // Constructor injection for the service
    public SslServerController(HashService hashService) {
        this.hashService = hashService;
    }

    @RequestMapping("/hash")
    public String getStaticHash() throws NoSuchAlgorithmException {
        String data = "Hello Jason Dunn!";
        String hash = hashService.generateSha256Hex(data);

        return String.format(
            "<html><body>" +
            "<h3>Checksum Report</h3>" +
            "<p><b>Data:</b> %s</p>" +
            "<p><b>Algorithm:</b> SHA-256</p>" +
            "<p><b>Checksum Value:</b> <code>%s</code></p>" +
            "</body></html>", 
            data, hash
        );
    }
}