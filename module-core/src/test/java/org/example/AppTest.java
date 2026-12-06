package org.example;

import org.example.model.Movie;
import org.example.model.Screening;
import org.example.model.Viewer;
import org.example.service.CinemaService;
import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {
    @Test
    public void testCinemaLogic() {
        CinemaService service = new CinemaService();
        Movie movie = new Movie("Интерстеллар", "Фантастика", 12);
        Screening screening = new Screening(movie, 1, "19:30", 15.0);
        Viewer youngViewer = new Viewer("Артём", 10);
        Viewer adultViewer = new Viewer("Леша", 20);
        service.addScreening(screening);
        service.showSchedule();
        service.buyTicket(youngViewer, screening);
        service.buyTicket(adultViewer, screening);
        assertEquals("Интерстеллар", movie.getTitle());
        assertEquals(20, adultViewer.getAge());
    }
}
