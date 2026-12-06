package org.example.service;

import org.example.model.Movie;
import org.example.model.Screening;
import org.example.model.Viewer;
import org.fusesource.jansi.Ansi;

import java.util.ArrayList;
import java.util.List;

public class CinemaService {
    private List<Screening> screenings = new ArrayList<>();

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public int getScreeningsCount() {
        return screenings.size();
    }

    public void showSchedule() {
        System.out.println(Ansi.ansi().bold().fgCyan().a("=== Расписание сеансов ===").reset());
        for (int i = 0; i < screenings.size(); i++) {
            System.out.println((i + 1) + ". " + screenings.get(i));
        }
    }

    public boolean buyTicket(Viewer viewer, Screening screening) {
        int ageLimit = screening.getMovie().getAgeLimit();
        if (viewer.getAge() < ageLimit) {
            System.out.println(Ansi.ansi().fgRed().a(
                    "Отказ: зрителю " + viewer.getName() + " (" + viewer.getAge()
                            + " лет) нельзя на фильм \"" + screening.getMovie().getTitle() + "\" (" + ageLimit + "+)."
            ).reset());
            return false;
        }
        System.out.println(Ansi.ansi().fgGreen().a(
                "Билет продан: " + viewer.getName() + " -> " + screening
        ).reset());
        return true;
    }
}