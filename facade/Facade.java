package facade;

import java.io.IOException;
import subsystem.FileReader;
import subsystem.FileWriter;
import subsystem.FileEncryptor;

public class Facade {
   private static Facade instance;

   private final FileReader fileReader;
   private final FileWriter fileWriter;
   private final FileEncryptor fileEncryptor;

   private Facade() {
      this.fileReader = new FileReader();
      this.fileWriter = new FileWriter();
      this.fileEncryptor = new FileEncryptor();
   }

   public static synchronized Facade getInstance() {
      if (instance == null) {
         instance = new Facade();
      }
      return instance;
   }

   public boolean writeEncrypted(String filePath, String plainContent) {
      try {
         String encrypted = fileEncryptor.encrypt(plainContent);
         fileWriter.write(filePath, encrypted);
         return true;
      } catch (IOException e) {
         System.err.println("Error de E/S al escribir: " + e.getMessage());
         return false;
      }
   }

   public String readDecrypted(String filePath) {
      try {
         String encrypted = fileReader.read(filePath);
         return fileEncryptor.decrypt(encrypted);
      } catch (IOException e) {
         System.err.println("Error de E/S al leer: " + e.getMessage());
      } catch (IllegalArgumentException e) {
         System.err.println("Error de cifrado/descifrado: " + e.getMessage());
      }
      return null;
   }
}
