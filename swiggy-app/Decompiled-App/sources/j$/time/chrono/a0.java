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
public final class a0 extends c {
    private static final long serialVersionUID = 1300372329181994526L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient LocalDate f86988a;

    public a0(LocalDate localDate) {
        Objects.requireNonNull(localDate, "isoDate");
        this.f86988a = localDate;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new c0((byte) 7, this);
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate C(long j2) {
        return R(this.f86988a.X(j2));
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final k G() {
        return P() >= 1 ? b0.ROC : b0.BEFORE_ROC;
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate H(long j2) {
        return R(this.f86988a.Y(j2));
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate J(TemporalAmount temporalAmount) {
        return (a0) super.J(temporalAmount);
    }

    @Override // j$.time.chrono.c
    public final ChronoLocalDate N(long j2) {
        return R(this.f86988a.a0(j2));
    }

    public final int P() {
        return this.f86988a.getYear() - 1911;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    /* JADX WARN: Code duplicated, block: B:18:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x006a  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final a0 a(long j2, TemporalField temporalField) {
        int iA;
        int i2;
        int i3;
        if (!(temporalField instanceof ChronoField)) {
            return (a0) super.a(j2, temporalField);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        if (j(chronoField) == j2) {
            return this;
        }
        int[] iArr = z.f87037a;
        int i4 = iArr[chronoField.ordinal()];
        if (i4 == 4) {
            iA = y.f87036c.w(chronoField).a(j2, chronoField);
            i2 = iArr[chronoField.ordinal()];
            if (i2 != 4) {
                LocalDate localDate = this.f86988a;
                if (P() >= 1) {
                    i3 = iA + 1911;
                } else {
                    i3 = 1912 - iA;
                }
                return R(localDate.e0(i3));
            }
            if (i2 != 6) {
                return R(this.f86988a.e0(iA + 1911));
            }
            if (i2 == 7) {
                return R(this.f86988a.e0(1912 - P()));
            }
        } else {
            if (i4 == 5) {
                y.f87036c.w(chronoField).b(j2, chronoField);
                long jP = ((long) P()) * 12;
                LocalDate localDate2 = this.f86988a;
                return R(localDate2.Y(j2 - ((jP + ((long) localDate2.b)) - 1)));
            }
            if (i4 == 6 || i4 == 7) {
                iA = y.f87036c.w(chronoField).a(j2, chronoField);
                i2 = iArr[chronoField.ordinal()];
                if (i2 != 4) {
                    LocalDate localDate3 = this.f86988a;
                    if (P() >= 1) {
                        i3 = iA + 1911;
                    } else {
                        i3 = 1912 - iA;
                    }
                    return R(localDate3.e0(i3));
                }
                if (i2 != 6) {
                    return R(this.f86988a.e0(iA + 1911));
                }
                if (i2 == 7) {
                    return R(this.f86988a.e0(1912 - P()));
                }
            }
        }
        return R(this.f86988a.a(j2, temporalField));
    }

    public final a0 R(LocalDate localDate) {
        return localDate.equals(this.f86988a) ? this : new a0(localDate);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate b(long j2, j$.time.temporal.o oVar) {
        return (a0) super.b(j2, oVar);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final ChronoLocalDate c(long j2, j$.time.temporal.o oVar) {
        return (a0) super.c(j2, oVar);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal i(LocalDate localDate) {
        return (a0) super.i(localDate);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a0) {
            return this.f86988a.equals(((a0) obj).f86988a);
        }
        return false;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final j getChronology() {
        return y.f87036c;
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate
    public final int hashCode() {
        y.f87036c.getClass();
        return this.f86988a.hashCode() ^ (-1990173233);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate i(j$.time.temporal.l lVar) {
        return (a0) super.i(lVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.H(this);
        }
        int i2 = z.f87037a[((ChronoField) temporalField).ordinal()];
        if (i2 == 4) {
            int iP = P();
            if (iP < 1) {
                iP = 1 - iP;
            }
            return iP;
        }
        if (i2 == 5) {
            return ((((long) P()) * 12) + ((long) this.f86988a.b)) - 1;
        }
        if (i2 == 6) {
            return P();
        }
        if (i2 != 7) {
            return this.f86988a.j(temporalField);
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
        int i2 = z.f87037a[chronoField.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            return this.f86988a.k(temporalField);
        }
        if (i2 != 4) {
            return y.f87036c.w(chronoField);
        }
        j$.time.temporal.q qVar = ChronoField.YEAR.b;
        return j$.time.temporal.q.f(1L, P() <= 0 ? (-qVar.f87164a) + 1912 : qVar.f87166d - 1911);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final long toEpochDay() {
        return this.f86988a.toEpochDay();
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final Temporal b(long j2, j$.time.temporal.o oVar) {
        return (a0) super.b(j2, oVar);
    }

    @Override // j$.time.chrono.c, j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final Temporal c(long j2, j$.time.temporal.o oVar) {
        return (a0) super.c(j2, oVar);
    }
}
