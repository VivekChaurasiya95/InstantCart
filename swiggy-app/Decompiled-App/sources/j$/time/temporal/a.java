package j$.time.temporal;

import com.newrelic.agent.android.util.Constants;
import j$.time.Duration;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public enum a implements o {
    NANOS("Nanos"),
    MICROS("Micros"),
    MILLIS("Millis"),
    SECONDS("Seconds"),
    MINUTES("Minutes"),
    HOURS("Hours"),
    HALF_DAYS("HalfDays"),
    DAYS("Days"),
    WEEKS("Weeks"),
    MONTHS("Months"),
    YEARS("Years"),
    DECADES("Decades"),
    CENTURIES("Centuries"),
    MILLENNIA("Millennia"),
    ERAS("Eras"),
    FOREVER("Forever");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f87146a;

    static {
        Duration.ofNanos(1L);
        Duration.ofNanos(1000L);
        Duration.ofNanos(Constants.Network.MAX_PAYLOAD_SIZE);
        Duration.ofSeconds(1L);
        Duration.ofSeconds(60L);
        Duration.ofSeconds(3600L);
        Duration.ofSeconds(43200L);
        Duration.ofSeconds(86400L);
        Duration.ofSeconds(604800L);
        Duration.ofSeconds(2629746L);
        Duration.ofSeconds(31556952L);
        Duration.ofSeconds(315569520L);
        Duration.ofSeconds(3155695200L);
        Duration.ofSeconds(31556952000L);
        Duration.ofSeconds(31556952000000000L);
        Duration.ofSeconds(Long.MAX_VALUE, 999999999L);
    }

    a(String str) {
        this.f87146a = str;
    }

    @Override // j$.time.temporal.o
    public final long p(Temporal temporal, Temporal temporal2) {
        return temporal.l(temporal2, this);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f87146a;
    }

    @Override // j$.time.temporal.o
    public final Temporal y(Temporal temporal, long j2) {
        return temporal.b(j2, this);
    }
}
