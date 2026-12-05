package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAmount;
import j$.time.temporal.TemporalField;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class v extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final LocalDate f87028d = LocalDate.of(1873, 1, 1);
    private static final long serialVersionUID = -305327627230580483L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient LocalDate f87029a;
    public final transient w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f87030c;

    public v(LocalDate localDate) {
        if (localDate.Q(f87028d)) {
            j$.time.g.a("JapaneseDate before Meiji 6 is not supported");
            throw null;
        }
        w wVarN = w.n(localDate);
        this.b = wVarN;
        this.f87030c = (localDate.getYear() - wVarN.b.getYear()) + 1;
        this.f87029a = localDate;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new c0((byte) 4, this);
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate C(long j2) {
        return S(this.f87029a.X(j2));
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final k G() {
        return this.b;
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate H(long j2) {
        return S(this.f87029a.Y(j2));
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate J(TemporalAmount temporalAmount) {
        return (v) super.J(temporalAmount);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final int M() {
        w wVarO = this.b.o();
        int iM = (wVarO == null || wVarO.b.getYear() != this.f87029a.getYear()) ? this.f87029a.M() : wVarO.b.N() - 1;
        return this.f87030c == 1 ? iM - (this.b.b.N() - 1) : iM;
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate N(long j2) {
        return S(this.f87029a.a0(j2));
    }

    public final v P(long j2, j$.time.temporal.a aVar) {
        return (v) super.b(j2, (j$.time.temporal.o) aVar);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final v a(long j2, TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return (v) super.a(j2, temporalField);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        if (j(chronoField) == j2) {
            return this;
        }
        int[] iArr = u.f87027a;
        int i2 = iArr[chronoField.ordinal()];
        if (i2 == 3 || i2 == 8 || i2 == 9) {
            t tVar = t.f87026c;
            int iA = tVar.w(chronoField).a(j2, chronoField);
            int i3 = iArr[chronoField.ordinal()];
            if (i3 == 3) {
                return S(this.f87029a.e0(tVar.A(this.b, iA)));
            }
            if (i3 == 8) {
                return S(this.f87029a.e0(tVar.A(w.p(iA), this.f87030c)));
            }
            if (i3 == 9) {
                return S(this.f87029a.e0(iA));
            }
        }
        return S(this.f87029a.a(j2, temporalField));
    }

    public final v R(j$.time.e eVar) {
        return (v) super.i(eVar);
    }

    public final v S(LocalDate localDate) {
        return localDate.equals(this.f87029a) ? this : new v(localDate);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate b(long j2, j$.time.temporal.o oVar) {
        return (v) super.b(j2, oVar);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate c(long j2, j$.time.temporal.o oVar) {
        return (v) super.c(j2, oVar);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal i(LocalDate localDate) {
        return (v) super.i(localDate);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v) {
            return this.f87029a.equals(((v) obj).f87029a);
        }
        return false;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final j getChronology() {
        return t.f87026c;
    }

    @Override // j$.time.chrono.ChronoLocalDate, j$.time.temporal.TemporalAccessor
    public final boolean h(TemporalField temporalField) {
        if (temporalField == ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH || temporalField == ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR || temporalField == ChronoField.ALIGNED_WEEK_OF_MONTH || temporalField == ChronoField.ALIGNED_WEEK_OF_YEAR) {
            return false;
        }
        if (temporalField instanceof ChronoField) {
            return ((ChronoField) temporalField).isDateBased();
        }
        return temporalField != null && temporalField.p(this);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final int hashCode() {
        t.f87026c.getClass();
        return this.f87029a.hashCode() ^ (-688086063);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate i(j$.time.temporal.l lVar) {
        return (v) super.i(lVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.H(this);
        }
        switch (u.f87027a[((ChronoField) temporalField).ordinal()]) {
            case 2:
                int i2 = this.f87030c;
                LocalDate localDate = this.f87029a;
                return i2 == 1 ? (localDate.N() - this.b.b.N()) + 1 : localDate.N();
            case 3:
                return this.f87030c;
            case 4:
            case 5:
            case 6:
            case 7:
                throw new j$.time.temporal.p(j$.time.b.a("Unsupported field: ", temporalField));
            case 8:
                return this.b.f87033a;
            default:
                return this.f87029a.j(temporalField);
        }
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.q k(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.y(this);
        }
        if (!h(temporalField)) {
            throw new j$.time.temporal.p(j$.time.b.a("Unsupported field: ", temporalField));
        }
        ChronoField chronoField = (ChronoField) temporalField;
        int i2 = u.f87027a[chronoField.ordinal()];
        if (i2 == 1) {
            return j$.time.temporal.q.f(1L, this.f87029a.R());
        }
        if (i2 == 2) {
            return j$.time.temporal.q.f(1L, M());
        }
        if (i2 != 3) {
            return t.f87026c.w(chronoField);
        }
        int year = this.b.b.getYear();
        w wVarO = this.b.o();
        return wVarO != null ? j$.time.temporal.q.f(1L, (wVarO.b.getYear() - year) + 1) : j$.time.temporal.q.f(1L, 999999999 - year);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final long toEpochDay() {
        return this.f87029a.toEpochDay();
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final Temporal b(long j2, j$.time.temporal.o oVar) {
        return (v) super.b(j2, oVar);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final Temporal c(long j2, j$.time.temporal.o oVar) {
        return (v) super.c(j2, oVar);
    }

    public v(w wVar, int i2, LocalDate localDate) {
        if (!localDate.Q(f87028d)) {
            this.b = wVar;
            this.f87030c = i2;
            this.f87029a = localDate;
            return;
        }
        j$.time.g.a("JapaneseDate before Meiji 6 is not supported");
        throw null;
    }
}
