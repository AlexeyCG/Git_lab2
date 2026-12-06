package by.gstu.project;

import by.gstu.project.model.Movie;
import by.gstu.project.model.Screening;
import by.gstu.project.model.Viewer;
import by.gstu.project.service.CinemaService;
import org.fusesource.jansi.AnsiConsole;

public class App {
    public static void main(String[] args) {
        AnsiConsole.systemInstall();
        try {
            CinemaService cinema = new CinemaService();

            Movie m1 = new Movie("Дюна: Часть вторая", "Фантастика", 12);
            Movie m2 = new Movie("Дэдпул и Росомаха", "Боевик", 18);

            Screening s1 = new Screening(m1, 1, "18:30", 12.50);
            Screening s2 = new Screening(m2, 2, "21:00", 15.00);

            cinema.addScreening(s1);
            cinema.addScreening(s2);

            cinema.showSchedule();
            System.out.println();

            Viewer v1 = new Viewer("Алексей", 20);
            Viewer v2 = new Viewer("Денис", 15);

            cinema.buyTicket(v1, s2);
            cinema.buyTicket(v2, s2);
            cinema.buyTicket(v2, s1);
        } finally {
            AnsiConsole.systemUninstall();
        }
    }
}