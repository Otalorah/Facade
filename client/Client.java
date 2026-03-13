package client;

import facade.Facade;

public class Client {
   public static void main(String[] args) {
      String filePath = "test.txt";
      String originalContent = "¡Hola, patron Facade en Java!";

      Facade fileFacade = Facade.getInstance();

      boolean wroteOk = fileFacade.writeEncrypted(filePath, originalContent);
      String decryptedContent = fileFacade.readDecrypted(filePath);

      if (wroteOk && decryptedContent != null) {
         System.out.println("Contenido original: " + originalContent);
         System.out.println("Contenido descifrado: " + decryptedContent);
         System.out.println("Operacion completada con exito.");
      } else {
         System.out.println("La operacion no pudo completarse.");
      }
   }
}
