package j$.time;

import com.squareup.wire.internal.MathMethodsKt;
import j$.time.format.DateTimeFormatter;
import j$.time.format.DateTimeFormatterBuilder;
import j$.time.format.SignStyle;
import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalQuery;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class YearMonth implements Temporal, j$.time.temporal.l, Comparable<YearMonth>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DateTimeFormatter f86976c = new DateTimeFormatterBuilder().appendValue(ChronoField.YEAR, 4, 10, SignStyle.EXCEEDS_PAD).appendLiteral('-').appendValue(ChronoField.MONTH_OF_YEAR, 2).toFormatter();
    private static final long serialVersionUID = 4183400860270640070L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86977a;
    public final int b;

    public YearMonth(int i2, int i3) {
        this.f86977a = i2;
        this.b = i3;
    }

    public static YearMonth of(int i2, int i3) {
        ChronoField.YEAR.P(i2);
        ChronoField.MONTH_OF_YEAR.P(i3);
        return new YearMonth(i2, i3);
    }

    public static YearMonth p(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof YearMonth) {
            return (YearMonth) temporalAccessor;
        }
        Objects.requireNonNull(temporalAccessor, "temporal");
        try {
            if (!j$.time.chrono.q.f87023c.equals(j$.time.chrono.j.o(temporalAccessor))) {
                temporalAccessor = LocalDate.C(temporalAccessor);
            }
            return of(temporalAccessor.g(ChronoField.YEAR), temporalAccessor.g(ChronoField.MONTH_OF_YEAR));
        } catch (DateTimeException e2) {
            g.g("Unable to obtain YearMonth from TemporalAccessor: ", temporalAccessor, temporalAccessor.getClass().getName(), e2);
            return null;
        }
    }

    public static YearMonth parse(CharSequence charSequence) {
        DateTimeFormatter dateTimeFormatter = f86976c;
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (YearMonth) dateTimeFormatter.parse(charSequence, new e(3));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new p((byte) 12, this);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final YearMonth b(long j2, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (YearMonth) oVar.y(this, j2);
        }
        switch (s.b[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                return H(j2);
            case 2:
                return N(j2);
            case 3:
                return N(Math.multiplyExact(j2, 10L));
            case 4:
                return N(Math.multiplyExact(j2, 100L));
            case 5:
                return N(Math.multiplyExact(j2, 1000L));
            case 6:
                ChronoField chronoField = ChronoField.ERA;
                return a(Math.addExact(j(chronoField), j2), chronoField);
            default:
                g.d("Unsupported unit: ", oVar);
                return null;
        }
    }

    public final YearMonth H(long j2) {
        if (j2 == 0) {
            return this;
        }
        long j3 = (((long) this.f86977a) * 12) + ((long) (this.b - 1)) + j2;
        ChronoField chronoField = ChronoField.YEAR;
        return P(chronoField.b.a(Math.floorDiv(j3, 12L), chronoField), ((int) Math.floorMod(j3, 12L)) + 1);
    }

    public final YearMonth N(long j2) {
        if (j2 == 0) {
            return this;
        }
        ChronoField chronoField = ChronoField.YEAR;
        return P(chronoField.b.a(((long) this.f86977a) + j2, chronoField), this.b);
    }

    public final YearMonth P(int i2, int i3) {
        return (this.f86977a == i2 && this.b == i3) ? this : new YearMonth(i2, i3);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final YearMonth a(long j2, TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return (YearMonth) temporalField.N(this, j2);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        chronoField.P(j2);
        int i2 = s.f87141a[chronoField.ordinal()];
        if (i2 == 1) {
            int i3 = (int) j2;
            ChronoField.MONTH_OF_YEAR.P(i3);
            return P(this.f86977a, i3);
        }
        if (i2 == 2) {
            return H(j2 - y());
        }
        if (i2 == 3) {
            if (this.f86977a < 1) {
                j2 = 1 - j2;
            }
            int i4 = (int) j2;
            ChronoField.YEAR.P(i4);
            return P(i4, this.b);
        }
        if (i2 == 4) {
            int i5 = (int) j2;
            ChronoField.YEAR.P(i5);
            return P(i5, this.b);
        }
        if (i2 != 5) {
            throw new j$.time.temporal.p(b.a("Unsupported field: ", temporalField));
        }
        if (j(ChronoField.ERA) == j2) {
            return this;
        }
        int i6 = 1 - this.f86977a;
        ChronoField.YEAR.P(i6);
        return P(i6, this.b);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal c(long j2, j$.time.temporal.o oVar) {
        long j3;
        if (j2 == Long.MIN_VALUE) {
            this = b(Long.MAX_VALUE, oVar);
            j3 = 1;
        } else {
            j3 = -j2;
        }
        return this.b(j3, oVar);
    }

    @Override // java.lang.Comparable
    public int compareTo(YearMonth yearMonth) {
        int i2 = this.f86977a - yearMonth.f86977a;
        return i2 == 0 ? this.b - yearMonth.b : i2;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(TemporalQuery temporalQuery) {
        if (temporalQuery == j$.time.temporal.n.b) {
            return j$.time.chrono.q.f87023c;
        }
        return temporalQuery == j$.time.temporal.n.f87159c ? j$.time.temporal.a.MONTHS : super.d(temporalQuery);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal i(LocalDate localDate) {
        return (YearMonth) localDate.f(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof YearMonth) {
            YearMonth yearMonth = (YearMonth) obj;
            if (this.f86977a == yearMonth.f86977a && this.b == yearMonth.b) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        if (j$.time.chrono.j.o(temporal).equals(j$.time.chrono.q.f87023c)) {
            return temporal.a(y(), ChronoField.PROLEPTIC_MONTH);
        }
        g.a("Adjustment only supported on ISO date-time");
        return null;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(TemporalField temporalField) {
        return k(temporalField).a(j(temporalField), temporalField);
    }

    public int getMonthValue() {
        return this.b;
    }

    public int getYear() {
        return this.f86977a;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return temporalField == ChronoField.YEAR || temporalField == ChronoField.MONTH_OF_YEAR || temporalField == ChronoField.PROLEPTIC_MONTH || temporalField == ChronoField.YEAR_OF_ERA || temporalField == ChronoField.ERA;
        }
        return temporalField != null && temporalField.p(this);
    }

    public int hashCode() {
        return (this.b << 27) ^ this.f86977a;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        int i2;
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.H(this);
        }
        int i3 = s.f87141a[((ChronoField) temporalField).ordinal()];
        if (i3 == 1) {
            i2 = this.b;
        } else {
            if (i3 == 2) {
                return y();
            }
            if (i3 == 3) {
                int i4 = this.f86977a;
                if (i4 < 1) {
                    i4 = 1 - i4;
                }
                return i4;
            }
            if (i3 != 4) {
                if (i3 == 5) {
                    return this.f86977a < 1 ? 0 : 1;
                }
                throw new j$.time.temporal.p(b.a("Unsupported field: ", temporalField));
            }
            i2 = this.f86977a;
        }
        return i2;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.q k(TemporalField temporalField) {
        if (temporalField == ChronoField.YEAR_OF_ERA) {
            return j$.time.temporal.q.f(1L, getYear() <= 0 ? MathMethodsKt.NANOS_PER_SECOND : 999999999L);
        }
        return super.k(temporalField);
    }

    @Override // j$.time.temporal.Temporal
    public final long l(Temporal temporal, j$.time.temporal.o oVar) {
        YearMonth yearMonthP = p(temporal);
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.p(this, yearMonthP);
        }
        long jY = yearMonthP.y() - y();
        switch (s.b[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                return jY;
            case 2:
                return jY / 12;
            case 3:
                return jY / 120;
            case 4:
                return jY / 1200;
            case 5:
                return jY / 12000;
            case 6:
                ChronoField chronoField = ChronoField.ERA;
                return yearMonthP.j(chronoField) - j(chronoField);
            default:
                g.d("Unsupported unit: ", oVar);
                return 0L;
        }
    }

    public final String toString() {
        int iAbs = Math.abs(this.f86977a);
        StringBuilder sb = new StringBuilder(9);
        int i2 = this.f86977a;
        if (iAbs >= 1000) {
            sb.append(i2);
        } else if (i2 < 0) {
            sb.append(i2 - 10000);
            sb.deleteCharAt(1);
        } else {
            sb.append(i2 + 10000);
            sb.deleteCharAt(0);
        }
        sb.append(this.b < 10 ? "-0" : "-");
        sb.append(this.b);
        return sb.toString();
    }

    public final long y() {
        return ((((long) this.f86977a) * 12) + ((long) this.b)) - 1;
    }
}
