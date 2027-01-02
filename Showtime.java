package CinemaTicketBookingSystem;
import java.util.ArrayList;
import java.util.List;

public class Showtime {
    private String showtimeID;
    private String date;
    private String time;

    private static List<Showtime> showtimeList = new ArrayList<>();

    public Showtime() {
    }

    public Showtime(String showtimeID, String date, String time) {
        this.showtimeID = showtimeID;
        this.date = date;
        this.time = time;
    }

    public String getShowtimeID() {
        return showtimeID;
    }

    public void setShowtimeID(String showtimeID) {
        this.showtimeID = showtimeID;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public static List<Showtime> getShowtimeList() {
        return showtimeList;
    }

    public String displayShowtime() {
        return "ID: " + showtimeID + " | Date: " + date + " | Time: " + time;
    }

    public static boolean addShowtime(Showtime newShowtime) {
        for (Showtime s : showtimeList) {
            if (s.getShowtimeID().equalsIgnoreCase(newShowtime.getShowtimeID())) {
                return false;
            }
        }
        showtimeList.add(newShowtime);
        return true;
    }

    public static boolean updateShowtime(String id, String newDate, String newTime) {
        for (Showtime s : showtimeList) {
            if (s.getShowtimeID().equalsIgnoreCase(id)) {
                s.setDate(newDate);
                s.setTime(newTime);
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return displayShowtime();
    }
}