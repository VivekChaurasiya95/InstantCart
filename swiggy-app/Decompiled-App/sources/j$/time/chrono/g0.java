package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAmount;
import j$.time.temporal.TemporalField;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends c {
    private static final long serialVersionUID = -8722293800195731463L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient LocalDate f87002a;

    public g0(LocalDate localDate) {
        Objects.requireNonNull(localDate, "isoDate");
        this.f87002a = localDate;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new c0((byte) 8, this);
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate C(long j2) {
        return R(this.f87002a.X(j2));
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final k G() {
        return P() >= 1 ? h0.BE : h0.BEFORE_BE;
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate H(long j2) {
        return R(this.f87002a.Y(j2));
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate J(TemporalAmount temporalAmount) {
        return (g0) super.J(temporalAmount);
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate N(long j2) {
        return R(this.f87002a.a0(j2));
    }

    public final int P() {
        return this.f87002a.getYear() + 543;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:18:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final g0 a(long j2, TemporalField temporalField) {
        int iA;
        int i2;
        if (!(temporalField instanceof ChronoField)) {
            return (g0) super.a(j2, temporalField);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        if (j(chronoField) == j2) {
            return this;
        }
        int[] iArr = f0.f87000a;
        int i3 = iArr[chronoField.ordinal()];
        if (i3 == 4) {
            iA = e0.f86995c.w(chronoField).a(j2, chronoField);
            i2 = iArr[chronoField.ordinal()];
            if (i2 != 4) {
                LocalDate localDate = this.f87002a;
                if (P() < 1) {
                    iA = 1 - iA;
                }
                return R(localDate.e0(iA - 543));
            }
            if (i2 != 6) {
                return R(this.f87002a.e0(iA - 543));
            }
            if (i2 == 7) {
                return R(this.f87002a.e0((-542) - P()));
            }
        } else {
            if (i3 == 5) {
                e0.f86995c.w(chronoField).b(j2, chronoField);
                long jP = ((long) P()) * 12;
                LocalDate localDate2 = this.f87002a;
                return R(localDate2.Y(j2 - ((jP + ((long) localDate2.b)) - 1)));
            }
            if (i3 == 6 || i3 == 7) {
                iA = e0.f86995c.w(chronoField).a(j2, chronoField);
                i2 = iArr[chronoField.ordinal()];
                if (i2 != 4) {
                    LocalDate localDate3 = this.f87002a;
                    if (P() < 1) {
                        iA = 1 - iA;
                    }
                    return R(localDate3.e0(iA - 543));
                }
                if (i2 != 6) {
                    return R(this.f87002a.e0(iA - 543));
                }
                if (i2 == 7) {
                    return R(this.f87002a.e0((-542) - P()));
                }
            }
        }
        return R(this.f87002a.a(j2, temporalField));
    }

    public final g0 R(LocalDate localDate) {
        return localDate.equals(this.f87002a) ? this : new g0(localDate);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate b(long j2, j$.time.temporal.o oVar) {
        return (g0) super.b(j2, oVar);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate c(long j2, j$.time.temporal.o oVar) {
        return (g0) super.c(j2, oVar);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal i(LocalDate localDate) {
        return (g0) super.i(localDate);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g0) {
            return this.f87002a.equals(((g0) obj).f87002a);
        }
        return false;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final j getChronology() {
        return e0.f86995c;
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final int hashCode() {
        e0.f86995c.getClass();
        return this.f87002a.hashCode() ^ 146118545;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate i(j$.time.temporal.l lVar) {
        return (g0) super.i(lVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.H(this);
        }
        int i2 = f0.f87000a[((ChronoField) temporalField).ordinal()];
        if (i2 == 4) {
            int iP = P();
            if (iP < 1) {
                iP = 1 - iP;
            }
            return iP;
        }
        if (i2 == 5) {
            return ((((long) P()) * 12) + ((long) this.f87002a.b)) - 1;
        }
        if (i2 == 6) {
            return P();
        }
        if (i2 != 7) {
            return this.f87002a.j(temporalField);
        }
        return P() < 1 ? 0 : 1;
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
        int i2 = f0.f87000a[chronoField.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            return this.f87002a.k(temporalField);
        }
        if (i2 != 4) {
            return e0.f86995c.w(chronoField);
        }
        j$.time.temporal.q qVar = ChronoField.YEAR.b;
        return j$.time.temporal.q.f(1L, P() <= 0 ? (-(qVar.f87164a + 543)) + 1 : qVar.f87166d + 543);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final long toEpochDay() {
        return this.f87002a.toEpochDay();
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final Temporal b(long j2, j$.time.temporal.o oVar) {
        return (g0) super.b(j2, oVar);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final Temporal c(long j2, j$.time.temporal.o oVar) {
        return (g0) super.c(j2, oVar);
    }
}
