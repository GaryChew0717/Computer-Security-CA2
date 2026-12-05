package CA;

import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class AESUtil {
    
    // generate key for an AES encryption
    public static SecretKey generateKey() throws Exception {
        //generate key for an AES encryption
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(256);//key size

        //Secret key
        SecretKey secretKey = keyGenerator.generateKey();
        return secretKey;
    }

    //encryption
    public static String encrypt(String plainText, SecretKey secretKey) throws Exception {
        //AES cipher instance
        Cipher cipher = Cipher.getInstance("AES");
        
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);

        //start encryption
        byte [] encryptedBytes = cipher.doFinal(plainText.getBytes());

        // Encode the encrypted bytes to a Base64 string
        String encryptedString = Base64.getEncoder().encodeToString(encryptedBytes);

        return encryptedString;
    }

    //decryption
    public static String decrypt(String encryptedString, SecretKey secretKey) throws Exception {
        //AES cipher instance
        Cipher cipher = Cipher.getInstance("AES");

        //initialize the cipher for decryption
        cipher.init(Cipher.DECRYPT_MODE, secretKey);

        //start decryption
        byte [] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedString));

        // Convert the decrypted bytes back to a string
        String decryptedString = new String(decryptedBytes);
        return decryptedString;
    }
}
