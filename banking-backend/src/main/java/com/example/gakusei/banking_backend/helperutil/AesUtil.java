package com.example.gakusei.banking_backend.helperutil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

@Component
public class AesUtil {
    private final String algorithm;
    private final SecretKeySpec secretKeySpec;

    @Autowired
    public AesUtil(
            @Value("${encryption.secret}") String secret,
            @Value("${encryption.algorithm}") String algorithm) {
        this.algorithm = algorithm;
        this.secretKeySpec = new SecretKeySpec(secret.getBytes(), algorithm);
    }
    public String encrypt(String value){
        try{
            Cipher cipher =Cipher.getInstance(algorithm);
            cipher.init(Cipher.ENCRYPT_MODE,secretKeySpec);
            return Base64.getEncoder().encodeToString(cipher.doFinal(value.getBytes()));

        }catch (Exception e){
            throw new RuntimeException("Error while Encrypting",e);
        }
    }

    public String decrypt(String encryptedValue){
        try{
            Cipher cipher = Cipher.getInstance(algorithm);
            cipher.init(Cipher.DECRYPT_MODE,secretKeySpec);
            return  new String(cipher.doFinal(Base64.getDecoder().decode(encryptedValue)));
        }catch (Exception e){
            throw  new RuntimeException("Error while Decrypting",e);
        }
    }
}
