package j$.time.temporal;

import j$.time.DayOfWeek;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements Serializable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ConcurrentMap f87175g = new ConcurrentHashMap(4, 0.75f, 2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h f87176h;
    private static final long serialVersionUID = -1177360819670808121L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DayOfWeek f87177a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient r f87178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient r f87179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient r f87180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient r f87181f;

    static {
        new s(DayOfWeek.MONDAY, 4);
        a(DayOfWeek.SUNDAY, 1);
        f87176h = i.f87152d;
    }

    public s(DayOfWeek dayOfWeek, int i2) {
        a aVar = a.DAYS;
        a aVar2 = a.WEEKS;
        this.f87178c = new r("DayOfWeek", this, aVar, aVar2, r.f87167f);
        this.f87179d = new r("WeekOfMonth", this, aVar2, a.MONTHS, r.f87168g);
        h hVar = i.f87152d;
        this.f87180e = new r("WeekOfWeekBasedYear", this, aVar2, hVar, r.f87170i);
        this.f87181f = new r("WeekBasedYear", this, hVar, a.FOREVER, ChronoField.YEAR.b);
        Objects.requireNonNull(dayOfWeek, "firstDayOfWeek");
        if (i2 < 1 || i2 > 7) {
            throw new IllegalArgumentException("Minimal number of days is invalid");
        }
        this.f87177a = dayOfWeek;
        this.b = i2;
    }

    public static s a(DayOfWeek dayOfWeek, int i2) {
        String str = dayOfWeek.toString() + i2;
        ConcurrentMap concurrentMap = f87175g;
        s sVar = (s) concurrentMap.get(str);
        if (sVar != null) {
            return sVar;
        }
        concurrentMap.putIfAbsent(str, new s(dayOfWeek, i2));
        return (s) concurrentMap.get(str);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        if (this.f87177a == null) {
            throw new InvalidObjectException("firstDayOfWeek is null");
        }
        int i2 = this.b;
        if (i2 < 1 || i2 > 7) {
            throw new InvalidObjectException("Minimal number of days is invalid");
        }
    }

    private Object readResolve() throws InvalidObjectException {
        try {
            return a(this.f87177a, this.b);
        } catch (IllegalArgumentException e2) {
            throw new InvalidObjectException("Invalid serialized WeekFields: " + e2.getMessage());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && hashCode() == obj.hashCode();
    }

    public final int hashCode() {
        return (this.f87177a.ordinal() * 7) + this.b;
    }

    public final String toString() {
        return "WeekFields[" + this.f87177a + "," + this.b + "]";
    }
}
