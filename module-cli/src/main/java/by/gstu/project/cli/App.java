package by.gstu.project.cli;

import by.gstu.project.model.Movie;
import by.gstu.project.model.Screening;
import by.gstu.project.model.Viewer;
import by.gstu.project.service.CinemaService;
import org.fusesource.jansi.AnsiConsole;

public class App {
    public static void main(String[] args) {
        // подключаем jansi для цветного вывода в консоль
        AnsiConsole.systemInstall();

        try {
            CinemaService service = new CinemaService();

            Movie dune = new Movie("Дюна: Часть вторая", "Фантастика", 12);
            Movie deadpool = new Movie("Дэдпул и Росомаха", "Боевик", 18);

            Screening s1 = new Screening(dune, 1, "18:30", 12.5);
            Screening s2 = new Screening(deadpool, 2, "21:00", 15.0);

            service.addScreening(s1);
            service.addScreening(s2);

            service.showSchedule();
            System.out.println();

            Viewer alexey = new Viewer("Алексей", 20);
            Viewer denis = new Viewer("Денис", 15);

            service.buyTicket(alexey, s2);
            service.buyTicket(denis, s2);
            service.buyTicket(denis, s1);
        } finally {
            AnsiConsole.systemUninstall();
        }
    }
}