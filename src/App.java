import java.util.ArrayDeque;
import java.util.Deque;

public class App {
    public static void main(String[] args) throws Exception {
        Deque<String> paginas = new ArrayDeque<>();

        paginas.push("wwww.zara");
        paginas.push("wwww.bershka");
        paginas.push("www.pullandbear");

        paginas.pop();

        System.out.println("Estas en la pagina: " +paginas.peek ());

        paginas.push("www.h&m");


        for (String historial : paginas) {
            System.out.println(historial);
        }


        
    }
}
