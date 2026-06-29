package Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {


    @Test
    public void testUser() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        User alex = new User(1L,"alex", "alex@gmail.com", 20);
        System.out.println("JSON: \n"+mapper.writeValueAsString(alex));
        System.out.println("Object: \n"+mapper.readValue(mapper.writeValueAsString(alex),User.class).toString());
        FileWriter fileWriterAlex = new FileWriter("Alex.txt");
        fileWriterAlex.write(mapper.readValue(mapper.writeValueAsString(alex),User.class).toString());
        fileWriterAlex.close();
        FileReader fileReaderAlex = new FileReader("Alex.txt");
        System.out.println("\n"+fileReaderAlex.toString()+"\n");
        Scanner scanner = new Scanner(fileReaderAlex);
        while (scanner.hasNextLine()) {
            String line1 = scanner.nextLine();
            System.out.println("Reader from file: \n" + line1);
        }
        scanner.close();


    }
    @Test
    public void testProduct() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        Product apple = new Product(1L,"apple", 20);
        System.out.println("JSON \n"+mapper.writeValueAsString(apple));
        // я не понял какого класса делать переменную чтобы не делать длинную запись
        System.out.println("Object: \n"+mapper.readValue(mapper.writeValueAsString(apple),Product.class).toString());
        FileWriter fileWriterApple = new FileWriter("Apple.txt");
        fileWriterApple.write(mapper.readValue(mapper.writeValueAsString(apple),Product.class).toString());
        fileWriterApple.close();
        FileReader fileReaderApple = new FileReader("Apple.txt");
        System.out.println("\n"+fileReaderApple.toString()+"\n");

        Scanner scanner = new Scanner(fileReaderApple);
        while (scanner.hasNextLine()) {
            String line2 = scanner.nextLine();
            System.out.println("Reader from file: \n" +line2);
        }
        scanner.close();




    }





}
