package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalField;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class w implements k, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f87031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w[] f87032e;
    private static final long serialVersionUID = 1466499369062886794L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient int f87033a;
    public final transient LocalDate b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient String f87034c;

    static {
        w wVar = new w(-1, LocalDate.of(1868, 1, 1), "Meiji");
        f87031d = wVar;
        f87032e = new w[]{wVar, new w(0, LocalDate.of(1912, 7, 30), "Taisho"), new w(1, LocalDate.of(1926, 12, 25), "Showa"), new w(2, LocalDate.of(1989, 1, 8), "Heisei"), new w(3, LocalDate.of(2019, 5, 1), "Reiwa")};
    }

    public w(int i2, LocalDate localDate, String str) {
        this.f87033a = i2;
        this.b = localDate;
        this.f87034c = str;
    }

    public static w n(LocalDate localDate) {
        if (localDate.Q(v.f87028d)) {
            j$.time.g.a("JapaneseDate before Meiji 6 are not supported");
            return null;
        }
        for (int length = f87032e.length - 1; length >= 0; length--) {
            w wVar = f87032e[length];
            if (localDate.compareTo((ChronoLocalDate) wVar.b) >= 0) {
                return wVar;
            }
        }
        return null;
    }

    public static w p(int i2) {
        int i3 = i2 + 1;
        if (i3 >= 0) {
            w[] wVarArr = f87032e;
            if (i3 < wVarArr.length) {
                return wVarArr[i3];
            }
        }
        j$.time.g.b("Invalid era: ", i2);
        return null;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new c0((byte) 5, this);
    }

    @Override // j$.time.chrono.k
    public final int getValue() {
        return this.f87033a;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.q k(TemporalField temporalField) {
        ChronoField chronoField = ChronoField.ERA;
        return temporalField == chronoField ? t.f87026c.w(chronoField) : super.k(temporalField);
    }

    public final w o() {
        w[] wVarArr = f87032e;
        if (this == wVarArr[wVarArr.length - 1]) {
            return null;
        }
        return p(this.f87033a + 1);
    }

    public final String toString() {
        return this.f87034c;
    }
}
