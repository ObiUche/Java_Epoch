import java.time.Instant;
import java.time.*;
import java.time.temporal.ChronoUnit;

public class Main {
    public static void main(String[] args) {

    }
    public static void subtractFromEpoch(int days, String zone){
        Instant epoch = Instant.EPOCH;
        Instant newDate = epoch.minus(Period.ofDays(days));

        System.out.println(newDate.atZone(ZoneId.of(zone)));
    }
}
