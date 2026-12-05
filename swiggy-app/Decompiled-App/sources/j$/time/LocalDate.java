package j$.time;

import com.squareup.wire.internal.MathMethodsKt;
import j$.time.chrono.ChronoLocalDate;
import j$.time.chrono.ChronoLocalDateTime;
import j$.time.format.DateTimeFormatter;
import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalAmount;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalQuery;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class LocalDate implements Temporal, j$.time.temporal.l, ChronoLocalDate, Serializable {
    private static final long serialVersionUID = 2942565459149668126L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86963a;
    public final short b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short f86964c;
    public static final LocalDate MIN = of(-999999999, 1, 1);
    public static final LocalDate MAX = of(999999999, 12, 31);

    static {
        of(1970, 1, 1);
    }

    public LocalDate(int i2, int i3, int i4) {
        this.f86963a = i2;
        this.b = (short) i3;
        this.f86964c = (short) i4;
    }

    public static LocalDate C(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        LocalDate localDate = (LocalDate) temporalAccessor.d(j$.time.temporal.n.f87162f);
        if (localDate != null) {
            return localDate;
        }
        g.f("Unable to obtain LocalDate from TemporalAccessor: ", temporalAccessor, " of type ", temporalAccessor.getClass().getName());
        return null;
    }

    public static LocalDate U(a aVar) {
        Instant instantA = aVar.a();
        ZoneId zoneId = aVar.f86986a;
        Objects.requireNonNull(instantA, "instant");
        Objects.requireNonNull(zoneId, "zone");
        return ofEpochDay(Math.floorDiv(instantA.getEpochSecond() + ((long) zoneId.getRules().d(instantA).getTotalSeconds()), 86400L));
    }

    public static LocalDate V(int i2, int i3) {
        long j2 = i2;
        ChronoField.YEAR.P(j2);
        ChronoField.DAY_OF_YEAR.P(i3);
        boolean zO = j$.time.chrono.q.f87023c.O(j2);
        if (i3 == 366 && !zO) {
            g.c("Invalid date 'DayOfYear 366' as '", i2, "' is not a leap year");
            return null;
        }
        Month monthH = Month.H(((i3 - 1) / 31) + 1);
        if (i3 > (monthH.y(zO) + monthH.p(zO)) - 1) {
            monthH = Month.f86971a[(monthH.ordinal() + 13) % 12];
        }
        return new LocalDate(i2, monthH.getValue(), (i3 - monthH.p(zO)) + 1);
    }

    public static LocalDate b0(int i2, int i3, int i4) {
        if (i3 == 2) {
            i4 = Math.min(i4, j$.time.chrono.q.f87023c.O((long) i2) ? 29 : 28);
        } else if (i3 == 4 || i3 == 6 || i3 == 9 || i3 == 11) {
            i4 = Math.min(i4, 30);
        }
        return new LocalDate(i2, i3, i4);
    }

    public static LocalDate of(int i2, int i3, int i4) {
        ChronoField.YEAR.P(i2);
        ChronoField.MONTH_OF_YEAR.P(i3);
        ChronoField.DAY_OF_MONTH.P(i4);
        return y(i2, i3, i4);
    }

    public static LocalDate ofEpochDay(long j2) {
        long j3;
        ChronoField.EPOCH_DAY.P(j2);
        long j4 = 719468 + j2;
        if (j4 < 0) {
            long j5 = ((j2 + 719469) / 146097) - 1;
            j3 = j5 * 400;
            j4 += (-j5) * 146097;
        } else {
            j3 = 0;
        }
        long j6 = ((j4 * 400) + 591) / 146097;
        long j7 = j4 - ((j6 / 400) + (((j6 / 4) + (j6 * 365)) - (j6 / 100)));
        if (j7 < 0) {
            j6--;
            j7 = j4 - ((j6 / 400) + (((j6 / 4) + (365 * j6)) - (j6 / 100)));
        }
        int i2 = (int) j7;
        int i3 = ((i2 * 5) + 2) / 153;
        int i4 = ((i3 + 2) % 12) + 1;
        int i5 = (i2 - (((i3 * 306) + 5) / 10)) + 1;
        long j8 = j6 + j3 + ((long) (i3 / 10));
        ChronoField chronoField = ChronoField.YEAR;
        return new LocalDate(chronoField.b.a(j8, chronoField), i4, i5);
    }

    public static LocalDate parse(CharSequence charSequence) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE;
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalDate) dateTimeFormatter.parse(charSequence, new e(0));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new p((byte) 3, this);
    }

    public static LocalDate y(int i2, int i3, int i4) {
        int i5 = 28;
        if (i4 > 28) {
            if (i3 != 2) {
                i5 = (i3 == 4 || i3 == 6 || i3 == 9 || i3 == 11) ? 30 : 31;
            } else if (j$.time.chrono.q.f87023c.O(i2)) {
                i5 = 29;
            }
            if (i4 > i5) {
                if (i4 == 29) {
                    g.c("Invalid date 'February 29' as '", i2, "' is not a leap year");
                    return null;
                }
                throw new DateTimeException("Invalid date '" + Month.H(i3).name() + " " + i4 + "'");
            }
        }
        return new LocalDate(i2, i3, i4);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final j$.time.chrono.k G() {
        return getYear() >= 1 ? j$.time.chrono.r.CE : j$.time.chrono.r.BCE;
    }

    public final int H(TemporalField temporalField) {
        switch (f.f87040a[((ChronoField) temporalField).ordinal()]) {
            case 1:
                return this.f86964c;
            case 2:
                return N();
            case 3:
                return ((this.f86964c - 1) / 7) + 1;
            case 4:
                int i2 = this.f86963a;
                return i2 >= 1 ? i2 : 1 - i2;
            case 5:
                return getDayOfWeek().getValue();
            case 6:
                return ((this.f86964c - 1) % 7) + 1;
            case 7:
                return ((N() - 1) % 7) + 1;
            case 8:
                throw new j$.time.temporal.p("Invalid field 'EpochDay' for get() method, use getLong() instead");
            case 9:
                return ((N() - 1) / 7) + 1;
            case 10:
                return this.b;
            case 11:
                throw new j$.time.temporal.p("Invalid field 'ProlepticMonth' for get() method, use getLong() instead");
            case 12:
                return this.f86963a;
            case 13:
                return this.f86963a >= 1 ? 1 : 0;
            default:
                throw new j$.time.temporal.p(b.a("Unsupported field: ", temporalField));
        }
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDate J(TemporalAmount temporalAmount) {
        if (temporalAmount != null) {
            o oVar = (o) temporalAmount;
            return Y((((long) oVar.f87136a) * 12) + ((long) oVar.b)).X(oVar.f87137c);
        }
        Objects.requireNonNull(temporalAmount, "amountToAdd");
        return (LocalDate) ((o) temporalAmount).p(this);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final int M() {
        return v() ? 366 : 365;
    }

    public final int N() {
        return (getMonth().p(v()) + this.f86964c) - 1;
    }

    public final long P() {
        return ((((long) this.f86963a) * 12) + ((long) this.b)) - 1;
    }

    public final boolean Q(ChronoLocalDate chronoLocalDate) {
        if (chronoLocalDate instanceof LocalDate) {
            return p((LocalDate) chronoLocalDate) < 0;
        }
        return toEpochDay() < chronoLocalDate.toEpochDay();
    }

    public final int R() {
        short s = this.b;
        if (s != 2) {
            return (s == 4 || s == 6 || s == 9 || s == 11) ? 30 : 31;
        }
        return v() ? 29 : 28;
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final LocalDate c(long j2, j$.time.temporal.o oVar) {
        long j3;
        if (j2 == Long.MIN_VALUE) {
            this = b(Long.MAX_VALUE, oVar);
            j3 = 1;
        } else {
            j3 = -j2;
        }
        return this.b(j3, oVar);
    }

    public final long T(LocalDate localDate) {
        return (((localDate.P() * 32) + ((long) localDate.getDayOfMonth())) - ((P() * 32) + ((long) getDayOfMonth()))) / 32;
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public final LocalDate b(long j2, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (LocalDate) oVar.y(this, j2);
        }
        switch (f.b[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                return X(j2);
            case 2:
                return Z(j2);
            case 3:
                return Y(j2);
            case 4:
                return a0(j2);
            case 5:
                return a0(Math.multiplyExact(j2, 10L));
            case 6:
                return a0(Math.multiplyExact(j2, 100L));
            case 7:
                return a0(Math.multiplyExact(j2, 1000L));
            case 8:
                ChronoField chronoField = ChronoField.ERA;
                return a(Math.addExact(j(chronoField), j2), chronoField);
            default:
                g.d("Unsupported unit: ", oVar);
                return null;
        }
    }

    public final LocalDate X(long j2) {
        if (j2 == 0) {
            return this;
        }
        long j3 = ((long) this.f86964c) + j2;
        if (j3 > 0) {
            if (j3 <= 28) {
                return new LocalDate(this.f86963a, this.b, (int) j3);
            }
            if (j3 <= 59) {
                long jR = R();
                if (j3 <= jR) {
                    return new LocalDate(this.f86963a, this.b, (int) j3);
                }
                short s = this.b;
                if (s < 12) {
                    return new LocalDate(this.f86963a, s + 1, (int) (j3 - jR));
                }
                ChronoField.YEAR.P(this.f86963a + 1);
                return new LocalDate(this.f86963a + 1, 1, (int) (j3 - jR));
            }
        }
        return ofEpochDay(Math.addExact(toEpochDay(), j2));
    }

    public final LocalDate Y(long j2) {
        if (j2 == 0) {
            return this;
        }
        long j3 = (((long) this.f86963a) * 12) + ((long) (this.b - 1)) + j2;
        ChronoField chronoField = ChronoField.YEAR;
        return b0(chronoField.b.a(Math.floorDiv(j3, 12L), chronoField), ((int) Math.floorMod(j3, 12L)) + 1, this.f86964c);
    }

    public final LocalDate Z(long j2) {
        return X(Math.multiplyExact(j2, 7L));
    }

    public final LocalDate a0(long j2) {
        if (j2 == 0) {
            return this;
        }
        ChronoField chronoField = ChronoField.YEAR;
        return b0(chronoField.b.a(((long) this.f86963a) + j2, chronoField), this.b, this.f86964c);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final ChronoLocalDateTime atTime(LocalTime localTime) {
        return LocalDateTime.of(this, localTime);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final LocalDate a(long j2, TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return (LocalDate) temporalField.N(this, j2);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        chronoField.P(j2);
        switch (f.f87040a[chronoField.ordinal()]) {
            case 1:
                int i2 = (int) j2;
                if (this.f86964c != i2) {
                    return of(this.f86963a, this.b, i2);
                }
                return this;
            case 2:
                int i3 = (int) j2;
                if (N() != i3) {
                    return V(this.f86963a, i3);
                }
                return this;
            case 3:
                return Z(j2 - j(ChronoField.ALIGNED_WEEK_OF_MONTH));
            case 4:
                if (this.f86963a < 1) {
                    j2 = 1 - j2;
                }
                return e0((int) j2);
            case 5:
                return X(j2 - ((long) getDayOfWeek().getValue()));
            case 6:
                return X(j2 - j(ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 7:
                return X(j2 - j(ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 8:
                return ofEpochDay(j2);
            case 9:
                return Z(j2 - j(ChronoField.ALIGNED_WEEK_OF_YEAR));
            case 10:
                int i4 = (int) j2;
                if (this.b != i4) {
                    ChronoField.MONTH_OF_YEAR.P(i4);
                    return b0(this.f86963a, i4, this.f86964c);
                }
                return this;
            case 11:
                return Y(j2 - P());
            case 12:
                return e0((int) j2);
            case 13:
                if (j(ChronoField.ERA) != j2) {
                    return e0(1 - this.f86963a);
                }
                return this;
            default:
                throw new j$.time.temporal.p(b.a("Unsupported field: ", temporalField));
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // j$.time.chrono.ChronoLocalDate, java.lang.Comparable
    public int compareTo(ChronoLocalDate chronoLocalDate) {
        return chronoLocalDate instanceof LocalDate ? p((LocalDate) chronoLocalDate) : super.compareTo(chronoLocalDate);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(TemporalQuery temporalQuery) {
        return temporalQuery == j$.time.temporal.n.f87162f ? this : super.d(temporalQuery);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final LocalDate i(j$.time.temporal.l lVar) {
        return lVar instanceof LocalDate ? (LocalDate) lVar : (LocalDate) lVar.f(this);
    }

    public final LocalDate e0(int i2) {
        if (this.f86963a == i2) {
            return this;
        }
        ChronoField.YEAR.P(i2);
        return b0(i2, this.b, this.f86964c);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LocalDate) && p((LocalDate) obj) == 0;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(TemporalField temporalField) {
        return temporalField instanceof ChronoField ? H(temporalField) : super.g(temporalField);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final j$.time.chrono.j getChronology() {
        return j$.time.chrono.q.f87023c;
    }

    public int getDayOfMonth() {
        return this.f86964c;
    }

    public DayOfWeek getDayOfWeek() {
        return DayOfWeek.p(((int) Math.floorMod(toEpochDay() + 3, 7L)) + 1);
    }

    public Month getMonth() {
        return Month.H(this.b);
    }

    public int getYear() {
        return this.f86963a;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public int hashCode() {
        int i2 = this.f86963a;
        return (i2 & (-2048)) ^ (((i2 << 11) + (this.b << 6)) + this.f86964c);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.H(this);
        }
        if (temporalField == ChronoField.EPOCH_DAY) {
            return toEpochDay();
        }
        return temporalField == ChronoField.PROLEPTIC_MONTH ? P() : H(temporalField);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.q k(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.y(this);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        if (!chronoField.isDateBased()) {
            throw new j$.time.temporal.p(b.a("Unsupported field: ", temporalField));
        }
        int i2 = f.f87040a[chronoField.ordinal()];
        if (i2 == 1) {
            return j$.time.temporal.q.f(1L, R());
        }
        if (i2 == 2) {
            return j$.time.temporal.q.f(1L, M());
        }
        if (i2 == 3) {
            return j$.time.temporal.q.f(1L, (getMonth() != Month.FEBRUARY || v()) ? 5L : 4L);
        }
        if (i2 != 4) {
            return chronoField.b;
        }
        return getYear() <= 0 ? j$.time.temporal.q.f(1L, MathMethodsKt.NANOS_PER_SECOND) : j$.time.temporal.q.f(1L, 999999999L);
    }

    @Override // j$.time.temporal.Temporal
    public final long l(Temporal temporal, j$.time.temporal.o oVar) {
        LocalDate localDateC = C(temporal);
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.p(this, localDateC);
        }
        switch (f.b[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                return localDateC.toEpochDay() - toEpochDay();
            case 2:
                return (localDateC.toEpochDay() - toEpochDay()) / 7;
            case 3:
                return T(localDateC);
            case 4:
                return T(localDateC) / 12;
            case 5:
                return T(localDateC) / 120;
            case 6:
                return T(localDateC) / 1200;
            case 7:
                return T(localDateC) / 12000;
            case 8:
                ChronoField chronoField = ChronoField.ERA;
                return localDateC.j(chronoField) - j(chronoField);
            default:
                g.d("Unsupported unit: ", oVar);
                return 0L;
        }
    }

    public final int p(LocalDate localDate) {
        int i2 = this.f86963a - localDate.f86963a;
        return (i2 == 0 && (i2 = this.b - localDate.b) == 0) ? this.f86964c - localDate.f86964c : i2;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public long toEpochDay() {
        long j2;
        long j3 = this.f86963a;
        long j4 = this.b;
        long j5 = 365 * j3;
        if (j3 >= 0) {
            j2 = ((j3 + 399) / 400) + (((3 + j3) / 4) - ((99 + j3) / 100)) + j5;
        } else {
            j2 = j5 - ((j3 / (-400)) + ((j3 / (-4)) - (j3 / (-100))));
        }
        long j6 = (((367 * j4) - 362) / 12) + j2 + ((long) (this.f86964c - 1));
        if (j4 > 2) {
            j6 = !v() ? j6 - 2 : j6 - 1;
        }
        return j6 - 719528;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public String toString() {
        int i2 = this.f86963a;
        short s = this.b;
        short s2 = this.f86964c;
        int iAbs = Math.abs(i2);
        StringBuilder sb = new StringBuilder(10);
        if (iAbs >= 1000) {
            if (i2 > 9999) {
                sb.append('+');
            }
            sb.append(i2);
        } else if (i2 < 0) {
            sb.append(i2 - 10000);
            sb.deleteCharAt(1);
        } else {
            sb.append(i2 + 10000);
            sb.deleteCharAt(0);
        }
        sb.append(s < 10 ? "-0" : "-");
        sb.append((int) s);
        sb.append(s2 < 10 ? "-0" : "-");
        sb.append((int) s2);
        return sb.toString();
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final boolean v() {
        return j$.time.chrono.q.f87023c.O(this.f86963a);
    }
}
