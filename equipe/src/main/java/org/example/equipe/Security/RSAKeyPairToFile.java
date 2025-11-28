package org.example.equipe.Security;

import java.io.FileWriter;
import java.io.IOException;
import java.security.*;
import java.util.Base64;

public class RSAKeyPairToFile {
    public static void main(String[] args) {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(2048);
            KeyPair keyPair = keyPairGenerator.generateKeyPair();

            PublicKey publicKey = keyPair.getPublic();
            PrivateKey privateKey = keyPair.getPrivate();

            String publicKeyPEM= "----BEGIN PUBLIC KEY -----\n" + Base64.getMimeEncoder(64, new byte[] {'\n'}).encodeToString(publicKey.getEncoded())
                    + "\n-----END PUBLIC-----\n";

            String privateKeyPEM = "----BEGIN PRIVATE KEY -----\n" + Base64.getMimeEncoder(64, new byte[] {'\n'}).encodeToString(privateKey.getEncoded()) +
                    "\n-----END PRIVATE KEY-----\n";

            writeToFile("publicKey.pem", publicKeyPEM);
            writeToFile("privateKey.pem", privateKeyPEM);

            System.out.println("Public Key " );
        }
        catch (NoSuchAlgorithmException e){
            e.printStackTrace();
        }
    }

    public static void writeToFile(String filePath, String content) {
        try (FileWriter writer = new FileWriter(filePath)){
            writer.write(content);
        }
        catch (IOException e){
            e.printStackTrace();
        }
        }
}

