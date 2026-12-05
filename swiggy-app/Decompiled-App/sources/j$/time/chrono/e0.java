package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 extends a implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e0 f86995c = new e0();
    private static final long serialVersionUID = 2775954514031616474L;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map.put("en", new String[]{"BB", "BE"});
        map.put("th", new String[]{"BB", "BE"});
        map2.put("en", new String[]{"B.B.", "B.E."});
        map2.put("th", new String[]{"พ.ศ.", "ปีก่อนคริสต์กาลที่"});
        map3.put("en", new String[]{"Before Buddhist", "Budhhist Era"});
        map3.put("th", new String[]{"พุทธศักราช", "ปีก่อนคริสต์กาลที่"});
    }

    private e0() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.j
    public final int A(k kVar, int i2) {
        if (kVar instanceof h0) {
            return kVar == h0.BE ? i2 : 1 - i2;
        }
        throw new ClassCastException("Era must be BuddhistEra");
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate D(TemporalAccessor temporalAccessor) {
        return temporalAccessor instanceof g0 ? (g0) temporalAccessor : new g0(LocalDate.C(temporalAccessor));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate E() {
        return new g0(LocalDate.C(LocalDate.U(new j$.time.a(ZoneId.systemDefault()))));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate I(int i2, int i3, int i4) {
        return new g0(LocalDate.of(i2 - 543, i3, i4));
    }

    @Override // j$.time.chrono.a, j$.time.chrono.j
    public final ChronoLocalDate K(Map map, j$.time.format.c0 c0Var) {
        return (g0) super.K(map, c0Var);
    }

    @Override // j$.time.chrono.j
    public final ChronoZonedDateTime L(Instant instant, ZoneId zoneId) {
        return i.C(this, instant, zoneId);
    }

    @Override // j$.time.chrono.j
    public final boolean O(long j2) {
        return q.f87023c.O(j2 - 543);
    }

    @Override // j$.time.chrono.j
    public final String getId() {
        return "ThaiBuddhist";
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate n(long j2) {
        return new g0(LocalDate.ofEpochDay(j2));
    }

    @Override // j$.time.chrono.j
    public final String r() {
        return "buddhist";
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate t(int i2, int i3) {
        return new g0(LocalDate.V(i2 - 543, i3));
    }

    @Override // j$.time.chrono.j
    public final j$.time.temporal.q w(ChronoField chronoField) {
        int i2 = d0.f86993a[chronoField.ordinal()];
        if (i2 == 1) {
            j$.time.temporal.q qVar = ChronoField.PROLEPTIC_MONTH.b;
            return j$.time.temporal.q.f(qVar.f87164a + 6516, qVar.f87166d + 6516);
        }
        if (i2 == 2) {
            j$.time.temporal.q qVar2 = ChronoField.YEAR.b;
            return j$.time.temporal.q.g(1L, (-(qVar2.f87164a + 543)) + 1, qVar2.f87166d + 543);
        }
        if (i2 != 3) {
            return chronoField.b;
        }
        j$.time.temporal.q qVar3 = ChronoField.YEAR.b;
        return j$.time.temporal.q.f(qVar3.f87164a + 543, qVar3.f87166d + 543);
    }

    public Object writeReplace() {
        return new c0((byte) 1, this);
    }

    @Override // j$.time.chrono.j
    public final List x() {
        return j$.time.c.c(h0.values());
    }

    @Override // j$.time.chrono.j
    public final k z(int i2) {
        if (i2 == 0) {
            return h0.BEFORE_BE;
        }
        if (i2 == 1) {
            return h0.BE;
        }
        j$.time.g.b("Invalid era: ", i2);
        return null;
    }
}
