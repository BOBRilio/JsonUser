import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.annotations.VisibleForTesting;
//import org.junit.jupiter.api.Test;


import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main {



    public void testUser() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        User alex = new User(1L,"alex", "alex@gmail.com", 20);
        System.out.println("JSON: \n"+mapper.writeValueAsString(alex));
        System.out.println("Object: \n"+mapper.readValue(mapper.writeValueAsString(alex),User.class).toString());
        File fileAlex = new File("Alex.json");
        mapper.writeValue(fileAlex,alex);

//
        System.out.println("\n"+fileAlex+"\n");
//

            System.out.println("Reader from file: \n" +mapper.readValue(fileAlex,User.class));



    }

    public void testProduct() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        Product apple = new Product(1L,"apple", 20);
        System.out.println("JSON \n"+mapper.writeValueAsString(apple));
        // я не понял какого класса делать переменную чтобы не делать длинную запись
        System.out.println("Object: \n"+mapper.readValue(mapper.writeValueAsString(apple),Product.class).toString());
        File fileApple = new File("Apple.json");
        mapper.writeValue(fileApple,apple);


        System.out.println("\n"+fileApple+"\n");

            System.out.println("Reader from file: \n" +mapper.readValue(fileApple,Product.class));





    }





}
