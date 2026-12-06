package by.gstu.project.service;

import by.gstu.project.model.Movie;
import by.gstu.project.model.Screening;
import by.gstu.project.model.Viewer;
import org.junit.Test;

import static org.junit.Assert.*;

public class CinemaServiceTest {

    @Test
    public void testAddScreeningAndCount() {
        // создаем сервис, фильм и сеанс
        CinemaService service = new CinemaService();
        Movie movie = new Movie("Дюна", "Фантастика", 16);
        Screening screening = new Screening(movie, 1, "19:30", 12.5);

        // добавляем сеанс и проверяем счетчик
        service.addScreening(screening);
        assertEquals(1, service.getScreeningsCount());
    }

    @Test
    public void testBuyTicketSuccess() {
        // зритель старше возрастного ограничения
        CinemaService service = new CinemaService();
        Movie movie = new Movie("Интерстеллар", "Драма", 12);
        Screening screening = new Screening(movie, 2, "18:00", 10.0);
        Viewer viewer = new Viewer("Леша", 20);

        // покупка билета должна пройти
        boolean result = service.buyTicket(viewer, screening);
        assertTrue(result);
    }

    @Test
    public void testBuyTicketRejectedByAge() {
        // зритель младше возрастного ограничения
        CinemaService service = new CinemaService();
        Movie movie = new Movie("Пила", "Ужасы", 18);
        Screening screening = new Screening(movie, 3, "22:00", 14.0);
        Viewer viewer = new Viewer("Макс", 15);

        // покупка билета должна быть отклонена
        boolean result = service.buyTicket(viewer, screening);
        assertFalse(result);
    }

    @Test
    public void testShowScheduleAndModelMethods() {
        // проверяем вывод расписания и методы моделей
        CinemaService service = new CinemaService();
        Movie movie = new Movie("Начало", "Боевик", 16);
        Screening screening = new Screening(movie, 1, "20:15", 11.0);
        Viewer viewer = new Viewer("Аня", 19);

        service.addScreening(screening);
        service.showSchedule();

        assertEquals("Начало", movie.getTitle());
        assertEquals("Боевик", movie.getGenre());
        assertEquals(16, movie.getAgeLimit());
        assertEquals(1, screening.getHall());
        assertEquals("20:15", screening.getTime());
        assertEquals(11.0, screening.getPrice(), 0.001);
        assertEquals("Аня", viewer.getName());
        assertEquals(19, viewer.getAge());
        assertTrue(viewer.toString().contains("Аня"));
    }
}