package j$.time.chrono;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.temporal.ChronoField;
import j$.time.temporal.TemporalAccessor;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class y extends a implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y f87036c = new y();
    private static final long serialVersionUID = 1039765215346859963L;

    private y() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override // j$.time.chrono.j
    public final int A(k kVar, int i2) {
        if (kVar instanceof b0) {
            return kVar == b0.ROC ? i2 : 1 - i2;
        }
        throw new ClassCastException("Era must be MinguoEra");
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate D(TemporalAccessor temporalAccessor) {
        return temporalAccessor instanceof a0 ? (a0) temporalAccessor : new a0(LocalDate.C(temporalAccessor));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate E() {
        return new a0(LocalDate.C(LocalDate.U(new j$.time.a(ZoneId.systemDefault()))));
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate I(int i2, int i3, int i4) {
        return new a0(LocalDate.of(i2 + 1911, i3, i4));
    }

    @Override // j$.time.chrono.a, j$.time.chrono.j
    public final ChronoLocalDate K(Map map, j$.time.format.c0 c0Var) {
        return (a0) super.K(map, c0Var);
    }

    @Override // j$.time.chrono.j
    public final ChronoZonedDateTime L(Instant instant, ZoneId zoneId) {
        return i.C(this, instant, zoneId);
    }

    @Override // j$.time.chrono.j
    public final boolean O(long j2) {
        return q.f87023c.O(j2 + 1911);
    }

    @Override // j$.time.chrono.j
    public final String getId() {
        return "Minguo";
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate n(long j2) {
        return new a0(LocalDate.ofEpochDay(j2));
    }

    @Override // j$.time.chrono.j
    public final String r() {
        return "roc";
    }

    @Override // j$.time.chrono.j
    public final ChronoLocalDate t(int i2, int i3) {
        return new a0(LocalDate.V(i2 + 1911, i3));
    }

    @Override // j$.time.chrono.j
    public final j$.time.temporal.q w(ChronoField chronoField) {
        int i2 = x.f87035a[chronoField.ordinal()];
        if (i2 == 1) {
            j$.time.temporal.q qVar = ChronoField.PROLEPTIC_MONTH.b;
            return j$.time.temporal.q.f(qVar.f87164a - 22932, qVar.f87166d - 22932);
        }
        if (i2 == 2) {
            j$.time.temporal.q qVar2 = ChronoField.YEAR.b;
            return j$.time.temporal.q.g(1L, qVar2.f87166d - 1911, (-qVar2.f87164a) + 1912);
        }
        if (i2 != 3) {
            return chronoField.b;
        }
        j$.time.temporal.q qVar3 = ChronoField.YEAR.b;
        return j$.time.temporal.q.f(qVar3.f87164a - 1911, qVar3.f87166d - 1911);
    }

    public Object writeReplace() {
        return new c0((byte) 1, this);
    }

    @Override // j$.time.chrono.j
    public final List x() {
        return j$.time.c.c(b0.values());
    }

    @Override // j$.time.chrono.j
    public final k z(int i2) {
        if (i2 == 0) {
            return b0.BEFORE_ROC;
        }
        if (i2 == 1) {
            return b0.ROC;
        }
        j$.time.g.b("Invalid era: ", i2);
        return null;
    }
}
