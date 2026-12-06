package org.example.cli;

import org.example.model.Movie;
import org.example.model.Screening;
import org.example.model.Viewer;
import org.example.service.CinemaService;
import org.fusesource.jansi.AnsiConsole;

public class App {
    public static void main(String[] args) {
        AnsiConsole.systemInstall();
        try {
            CinemaService cinemaService = new CinemaService();
            Movie movie = new Movie("Интерстеллар", "Фантастика", 12);
            Screening screening = new Screening(movie, 1, "19:30", 15.0);
            cinemaService.addScreening(screening);
            cinemaService.showSchedule();
            Viewer youngViewer = new Viewer("Артём", 10);
            Viewer adultViewer = new Viewer("Леша", 20);
            cinemaService.buyTicket(youngViewer, screening);
            cinemaService.buyTicket(adultViewer, screening);
        } finally {
            AnsiConsole.systemUninstall();
        }
    }
}
