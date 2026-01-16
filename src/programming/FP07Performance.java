package programming;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class FP07Performance {

    public static void main(String[] args) {

        List<String> courses = List.of("Spring", "Spring Boot", "API" , "Microservices", "AWS", "PCF", "Azure", "Docker", "Kubernetes");

        // Não se executa todas as operações toda a vez.
        // O Java primeiro analisa a operação final e,
        // assim que souber o resultado esperado, executa as outras operações.

        // Nesse exemplo, como o resultado esperado é de apenas um elemento (o primeiro que for encontrado),
        // assim que ele é encontrado, para-se de percorrer a stream
        Optional<String> result = courses.stream()
                .peek(System.out::println)
                .filter(course -> course.length() > 11)
                .map(String::toUpperCase)
                .peek(System.out::println)
                .findFirst();

        // Enquanto uma operação final não for executada, as outras também não serão.
        Stream<String> stream = courses.stream()
                .peek(System.out::println)
                .filter(course -> course.length() > 11)
                .map(String::toUpperCase)
                .peek(System.out::println);

        System.out.println();

        System.out.println("Antes de aplicar a operação final\n");
        Optional<String> result2 = stream.findFirst();
        System.out.println("\nApós aplicar a operação final");
    }

}
