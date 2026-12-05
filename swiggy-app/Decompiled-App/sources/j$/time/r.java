package j$.time;

import com.squareup.wire.internal.MathMethodsKt;
import j$.time.format.DateTimeFormatterBuilder;
import j$.time.format.SignStyle;
import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalQuery;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements Temporal, j$.time.temporal.l, Comparable, Serializable {
    public static final /* synthetic */ int b = 0;
    private static final long serialVersionUID = -23038383694477807L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f87140a;

    static {
        new DateTimeFormatterBuilder().appendValue(ChronoField.YEAR, 4, 10, SignStyle.EXCEEDS_PAD).toFormatter();
    }

    public r(int i2) {
        this.f87140a = i2;
    }

    public static r p(int i2) {
        ChronoField.YEAR.P(i2);
        return new r(i2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new p((byte) 11, this);
    }

    public final r C(long j2) {
        if (j2 == 0) {
            return this;
        }
        ChronoField chronoField = ChronoField.YEAR;
        return p(chronoField.b.a(((long) this.f87140a) + j2, chronoField));
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public final r a(long j2, TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return (r) temporalField.N(this, j2);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        chronoField.P(j2);
        int i2 = q.f87139a[chronoField.ordinal()];
        if (i2 == 1) {
            if (this.f87140a < 1) {
                j2 = 1 - j2;
            }
            return p((int) j2);
        }
        if (i2 == 2) {
            return p((int) j2);
        }
        if (i2 == 3) {
            return j(ChronoField.ERA) == j2 ? this : p(1 - this.f87140a);
        }
        throw new j$.time.temporal.p(b.a("Unsupported field: ", temporalField));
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
    public final int compareTo(Object obj) {
        return this.f87140a - ((r) obj).f87140a;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(TemporalQuery temporalQuery) {
        if (temporalQuery == j$.time.temporal.n.b) {
            return j$.time.chrono.q.f87023c;
        }
        return temporalQuery == j$.time.temporal.n.f87159c ? j$.time.temporal.a.YEARS : super.d(temporalQuery);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal i(LocalDate localDate) {
        return (r) localDate.f(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && this.f87140a == ((r) obj).f87140a;
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        if (j$.time.chrono.j.o(temporal).equals(j$.time.chrono.q.f87023c)) {
            return temporal.a(this.f87140a, ChronoField.YEAR);
        }
        g.a("Adjustment only supported on ISO date-time");
        return null;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(TemporalField temporalField) {
        return k(temporalField).a(j(temporalField), temporalField);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return temporalField == ChronoField.YEAR || temporalField == ChronoField.YEAR_OF_ERA || temporalField == ChronoField.ERA;
        }
        return temporalField != null && temporalField.p(this);
    }

    public final int hashCode() {
        return this.f87140a;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.H(this);
        }
        int i2 = q.f87139a[((ChronoField) temporalField).ordinal()];
        if (i2 == 1) {
            int i3 = this.f87140a;
            if (i3 < 1) {
                i3 = 1 - i3;
            }
            return i3;
        }
        if (i2 == 2) {
            return this.f87140a;
        }
        if (i2 == 3) {
            return this.f87140a < 1 ? 0 : 1;
        }
        throw new j$.time.temporal.p(b.a("Unsupported field: ", temporalField));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.q k(TemporalField temporalField) {
        if (temporalField == ChronoField.YEAR_OF_ERA) {
            return j$.time.temporal.q.f(1L, this.f87140a <= 0 ? MathMethodsKt.NANOS_PER_SECOND : 999999999L);
        }
        return super.k(temporalField);
    }

    @Override // j$.time.temporal.Temporal
    public final long l(Temporal temporal, j$.time.temporal.o oVar) {
        r rVarP;
        if (temporal instanceof r) {
            rVarP = (r) temporal;
        } else {
            Objects.requireNonNull(temporal, "temporal");
            try {
                if (!j$.time.chrono.q.f87023c.equals(j$.time.chrono.j.o(temporal))) {
                    temporal = LocalDate.C(temporal);
                }
                rVarP = p(temporal.g(ChronoField.YEAR));
            } catch (DateTimeException e2) {
                g.g("Unable to obtain Year from TemporalAccessor: ", temporal, temporal.getClass().getName(), e2);
                return 0L;
            }
        }
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.p(this, rVarP);
        }
        long j2 = ((long) rVarP.f87140a) - ((long) this.f87140a);
        int i2 = q.b[((j$.time.temporal.a) oVar).ordinal()];
        if (i2 == 1) {
            return j2;
        }
        if (i2 == 2) {
            return j2 / 10;
        }
        if (i2 == 3) {
            return j2 / 100;
        }
        if (i2 == 4) {
            return j2 / 1000;
        }
        if (i2 == 5) {
            ChronoField chronoField = ChronoField.ERA;
            return rVarP.j(chronoField) - j(chronoField);
        }
        g.d("Unsupported unit: ", oVar);
        return 0L;
    }

    public final String toString() {
        return Integer.toString(this.f87140a);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final r b(long j2, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (r) oVar.y(this, j2);
        }
        int i2 = q.b[((j$.time.temporal.a) oVar).ordinal()];
        if (i2 == 1) {
            return C(j2);
        }
        if (i2 == 2) {
            return C(Math.multiplyExact(j2, 10L));
        }
        if (i2 == 3) {
            return C(Math.multiplyExact(j2, 100L));
        }
        if (i2 == 4) {
            return C(Math.multiplyExact(j2, 1000L));
        }
        if (i2 == 5) {
            ChronoField chronoField = ChronoField.ERA;
            return a(Math.addExact(j(chronoField), j2), chronoField);
        }
        g.d("Unsupported unit: ", oVar);
        return null;
    }
}
