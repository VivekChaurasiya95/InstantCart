package j$.time;

import com.newrelic.agent.android.harvest.type.HarvestErrorCodes;
import com.newrelic.agent.android.util.Constants;
import com.squareup.wire.internal.MathMethodsKt;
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
public final class Instant implements Temporal, j$.time.temporal.l, Comparable<Instant>, Serializable {
    public static final Instant EPOCH = new Instant(0, 0);
    private static final long serialVersionUID = -665713676816604388L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f86962a;
    public final int b;

    static {
        ofEpochSecond(-31557014167219200L, 0L);
        ofEpochSecond(31556889864403199L, 999999999L);
    }

    public Instant(long j2, int i2) {
        this.f86962a = j2;
        this.b = i2;
    }

    public static Instant from(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof Instant) {
            return (Instant) temporalAccessor;
        }
        Objects.requireNonNull(temporalAccessor, "temporal");
        try {
            return ofEpochSecond(temporalAccessor.j(ChronoField.INSTANT_SECONDS), temporalAccessor.g(ChronoField.NANO_OF_SECOND));
        } catch (DateTimeException e2) {
            g.g("Unable to obtain Instant from TemporalAccessor: ", temporalAccessor, temporalAccessor.getClass().getName(), e2);
            return null;
        }
    }

    public static Instant now() {
        return a.b.a();
    }

    public static Instant ofEpochMilli(long j2) {
        return p(Math.floorDiv(j2, 1000L), ((int) Math.floorMod(j2, 1000L)) * 1000000);
    }

    public static Instant ofEpochSecond(long j2, long j3) {
        return p(Math.addExact(j2, Math.floorDiv(j3, MathMethodsKt.NANOS_PER_SECOND)), (int) Math.floorMod(j3, MathMethodsKt.NANOS_PER_SECOND));
    }

    public static Instant p(long j2, int i2) {
        if ((((long) i2) | j2) == 0) {
            return EPOCH;
        }
        if (j2 >= -31557014167219200L && j2 <= 31556889864403199L) {
            return new Instant(j2, i2);
        }
        g.a("Instant exceeds minimum or maximum instant");
        return null;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new p((byte) 2, this);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final Instant b(long j2, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (Instant) oVar.y(this, j2);
        }
        switch (d.b[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                return plusNanos(j2);
            case 2:
                return y(j2 / Constants.Network.MAX_PAYLOAD_SIZE, (j2 % Constants.Network.MAX_PAYLOAD_SIZE) * 1000);
            case 3:
                return plusMillis(j2);
            case 4:
                return plusSeconds(j2);
            case 5:
                return plusSeconds(Math.multiplyExact(j2, 60L));
            case 6:
                return plusSeconds(Math.multiplyExact(j2, 3600L));
            case 7:
                return plusSeconds(Math.multiplyExact(j2, 43200L));
            case 8:
                return plusSeconds(Math.multiplyExact(j2, 86400L));
            default:
                g.d("Unsupported unit: ", oVar);
                return null;
        }
    }

    public final long H(Instant instant) {
        long jSubtractExact = Math.subtractExact(instant.f86962a, this.f86962a);
        long j2 = instant.b - this.b;
        if (jSubtractExact <= 0 || j2 >= 0) {
            return (jSubtractExact >= 0 || j2 <= 0) ? jSubtractExact : jSubtractExact + 1;
        }
        return jSubtractExact - 1;
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal a(long j2, TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return (Instant) temporalField.N(this, j2);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        chronoField.P(j2);
        int i2 = d.f87038a[chronoField.ordinal()];
        if (i2 == 1) {
            return j2 != ((long) this.b) ? p(this.f86962a, (int) j2) : this;
        }
        if (i2 == 2) {
            int i3 = ((int) j2) * 1000;
            return i3 != this.b ? p(this.f86962a, i3) : this;
        }
        if (i2 == 3) {
            int i4 = ((int) j2) * 1000000;
            return i4 != this.b ? p(this.f86962a, i4) : this;
        }
        if (i2 == 4) {
            return j2 != this.f86962a ? p(j2, this.b) : this;
        }
        throw new j$.time.temporal.p(b.a("Unsupported field: ", temporalField));
    }

    public OffsetDateTime atOffset(ZoneOffset zoneOffset) {
        return OffsetDateTime.p(this, zoneOffset);
    }

    public ZonedDateTime atZone(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        return ZonedDateTime.p(getEpochSecond(), getNano(), zoneId);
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
    public final int compareTo(Instant instant) {
        Instant instant2 = instant;
        int iCompare = Long.compare(this.f86962a, instant2.f86962a);
        return iCompare != 0 ? iCompare : this.b - instant2.b;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(TemporalQuery temporalQuery) {
        if (temporalQuery == j$.time.temporal.n.f87159c) {
            return j$.time.temporal.a.NANOS;
        }
        if (temporalQuery == j$.time.temporal.n.b || temporalQuery == j$.time.temporal.n.f87158a || temporalQuery == j$.time.temporal.n.f87161e || temporalQuery == j$.time.temporal.n.f87160d || temporalQuery == j$.time.temporal.n.f87162f || temporalQuery == j$.time.temporal.n.f87163g) {
            return null;
        }
        return temporalQuery.queryFrom(this);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal i(LocalDate localDate) {
        return (Instant) localDate.f(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Instant) {
            Instant instant = (Instant) obj;
            if (this.f86962a == instant.f86962a && this.b == instant.b) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        return temporal.a(this.f86962a, ChronoField.INSTANT_SECONDS).a(this.b, ChronoField.NANO_OF_SECOND);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return super.k(temporalField).a(temporalField.H(this), temporalField);
        }
        int i2 = d.f87038a[((ChronoField) temporalField).ordinal()];
        if (i2 == 1) {
            return this.b;
        }
        if (i2 == 2) {
            return this.b / 1000;
        }
        if (i2 == 3) {
            return this.b / 1000000;
        }
        if (i2 == 4) {
            ChronoField chronoField = ChronoField.INSTANT_SECONDS;
            chronoField.b.a(this.f86962a, chronoField);
        }
        throw new j$.time.temporal.p(b.a("Unsupported field: ", temporalField));
    }

    public long getEpochSecond() {
        return this.f86962a;
    }

    public int getNano() {
        return this.b;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return temporalField == ChronoField.INSTANT_SECONDS || temporalField == ChronoField.NANO_OF_SECOND || temporalField == ChronoField.MICRO_OF_SECOND || temporalField == ChronoField.MILLI_OF_SECOND;
        }
        return temporalField != null && temporalField.p(this);
    }

    public int hashCode() {
        long j2 = this.f86962a;
        return (this.b * 51) + ((int) (j2 ^ (j2 >>> 32)));
    }

    public boolean isAfter(Instant instant) {
        int iCompare = Long.compare(this.f86962a, instant.f86962a);
        if (iCompare == 0) {
            iCompare = this.b - instant.b;
        }
        return iCompare > 0;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        int i2;
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.H(this);
        }
        int i3 = d.f87038a[((ChronoField) temporalField).ordinal()];
        if (i3 == 1) {
            i2 = this.b;
        } else if (i3 == 2) {
            i2 = this.b / 1000;
        } else {
            if (i3 != 3) {
                if (i3 == 4) {
                    return this.f86962a;
                }
                throw new j$.time.temporal.p(b.a("Unsupported field: ", temporalField));
            }
            i2 = this.b / 1000000;
        }
        return i2;
    }

    @Override // j$.time.temporal.Temporal
    public final long l(Temporal temporal, j$.time.temporal.o oVar) {
        Instant instantFrom = from(temporal);
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.p(this, instantFrom);
        }
        switch (d.b[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                return Math.addExact(Math.multiplyExact(Math.subtractExact(instantFrom.f86962a, this.f86962a), MathMethodsKt.NANOS_PER_SECOND), instantFrom.b - this.b);
            case 2:
                return Math.addExact(Math.multiplyExact(Math.subtractExact(instantFrom.f86962a, this.f86962a), MathMethodsKt.NANOS_PER_SECOND), instantFrom.b - this.b) / 1000;
            case 3:
                return Math.subtractExact(instantFrom.toEpochMilli(), toEpochMilli());
            case 4:
                return H(instantFrom);
            case 5:
                return H(instantFrom) / 60;
            case 6:
                return H(instantFrom) / 3600;
            case 7:
                return H(instantFrom) / 43200;
            case 8:
                return H(instantFrom) / 86400;
            default:
                g.d("Unsupported unit: ", oVar);
                return 0L;
        }
    }

    public Instant minusMillis(long j2) {
        return j2 == Long.MIN_VALUE ? plusMillis(Long.MAX_VALUE).plusMillis(1L) : plusMillis(-j2);
    }

    public Instant minusNanos(long j2) {
        return j2 == Long.MIN_VALUE ? plusNanos(Long.MAX_VALUE).plusNanos(1L) : plusNanos(-j2);
    }

    public Instant minusSeconds(long j2) {
        return j2 == Long.MIN_VALUE ? plusSeconds(Long.MAX_VALUE).plusSeconds(1L) : plusSeconds(-j2);
    }

    public Instant plus(TemporalAmount temporalAmount) {
        return (Instant) temporalAmount.p(this);
    }

    public Instant plusMillis(long j2) {
        return y(j2 / 1000, (j2 % 1000) * Constants.Network.MAX_PAYLOAD_SIZE);
    }

    public Instant plusNanos(long j2) {
        return y(0L, j2);
    }

    public Instant plusSeconds(long j2) {
        return y(j2, 0L);
    }

    public long toEpochMilli() {
        long j2 = this.f86962a;
        return (j2 >= 0 || this.b <= 0) ? Math.addExact(Math.multiplyExact(j2, 1000L), this.b / 1000000) : Math.addExact(Math.multiplyExact(j2 + 1, 1000L), (this.b / 1000000) + HarvestErrorCodes.NSURLErrorBadURL);
    }

    public String toString() {
        return DateTimeFormatter.ISO_INSTANT.format(this);
    }

    public final Instant y(long j2, long j3) {
        if ((j2 | j3) == 0) {
            return this;
        }
        return ofEpochSecond(Math.addExact(Math.addExact(this.f86962a, j2), j3 / MathMethodsKt.NANOS_PER_SECOND), ((long) this.b) + (j3 % MathMethodsKt.NANOS_PER_SECOND));
    }
}
