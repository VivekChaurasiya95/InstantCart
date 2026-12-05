package j$.time;

import com.newrelic.agent.android.util.Constants;
import com.squareup.wire.internal.MathMethodsKt;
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
public final class OffsetTime implements Temporal, j$.time.temporal.l, Comparable<OffsetTime>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f86974c = 0;
    private static final long serialVersionUID = 7264499704384272492L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocalTime f86975a;
    public final ZoneOffset b;

    static {
        LocalTime localTime = LocalTime.MIN;
        ZoneOffset zoneOffset = ZoneOffset.f86982g;
        localTime.getClass();
        new OffsetTime(localTime, zoneOffset);
        LocalTime localTime2 = LocalTime.MAX;
        ZoneOffset zoneOffset2 = ZoneOffset.f86981f;
        localTime2.getClass();
        new OffsetTime(localTime2, zoneOffset2);
    }

    public OffsetTime(LocalTime localTime, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localTime, "time");
        this.f86975a = localTime;
        Objects.requireNonNull(zoneOffset, "offset");
        this.b = zoneOffset;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new p((byte) 9, this);
    }

    public final OffsetTime C(LocalTime localTime, ZoneOffset zoneOffset) {
        return (this.f86975a == localTime && this.b.equals(zoneOffset)) ? this : new OffsetTime(localTime, zoneOffset);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal a(long j2, TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return (OffsetTime) temporalField.N(this, j2);
        }
        ChronoField chronoField = ChronoField.OFFSET_SECONDS;
        LocalTime localTime = this.f86975a;
        if (temporalField != chronoField) {
            return C(localTime.a(j2, temporalField), this.b);
        }
        ChronoField chronoField2 = (ChronoField) temporalField;
        return C(localTime, ZoneOffset.ofTotalSeconds(chronoField2.b.a(j2, chronoField2)));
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
    public final int compareTo(OffsetTime offsetTime) {
        OffsetTime offsetTime2 = offsetTime;
        if (this.b.equals(offsetTime2.b)) {
            return this.f86975a.compareTo(offsetTime2.f86975a);
        }
        int iCompare = Long.compare(y(), offsetTime2.y());
        return iCompare == 0 ? this.f86975a.compareTo(offsetTime2.f86975a) : iCompare;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(TemporalQuery temporalQuery) {
        if (temporalQuery == j$.time.temporal.n.f87160d || temporalQuery == j$.time.temporal.n.f87161e) {
            return this.b;
        }
        if (((temporalQuery == j$.time.temporal.n.f87158a) || (temporalQuery == j$.time.temporal.n.b)) || temporalQuery == j$.time.temporal.n.f87162f) {
            return null;
        }
        if (temporalQuery == j$.time.temporal.n.f87163g) {
            return this.f86975a;
        }
        return temporalQuery == j$.time.temporal.n.f87159c ? j$.time.temporal.a.NANOS : temporalQuery.queryFrom(this);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal i(LocalDate localDate) {
        return (OffsetTime) localDate.f(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OffsetTime) {
            OffsetTime offsetTime = (OffsetTime) obj;
            if (this.f86975a.equals(offsetTime.f86975a) && this.b.equals(offsetTime.b)) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        return temporal.a(this.f86975a.toNanoOfDay(), ChronoField.NANO_OF_DAY).a(this.b.getTotalSeconds(), ChronoField.OFFSET_SECONDS);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return ((ChronoField) temporalField).Q() || temporalField == ChronoField.OFFSET_SECONDS;
        }
        return temporalField != null && temporalField.p(this);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ this.f86975a.hashCode();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return temporalField == ChronoField.OFFSET_SECONDS ? this.b.getTotalSeconds() : this.f86975a.j(temporalField);
        }
        return temporalField.H(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.q k(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return temporalField == ChronoField.OFFSET_SECONDS ? ((ChronoField) temporalField).b : this.f86975a.k(temporalField);
        }
        return temporalField.y(this);
    }

    @Override // j$.time.temporal.Temporal
    public final long l(Temporal temporal, j$.time.temporal.o oVar) {
        OffsetTime offsetTime;
        if (temporal instanceof OffsetTime) {
            offsetTime = (OffsetTime) temporal;
        } else {
            try {
                offsetTime = new OffsetTime(LocalTime.y(temporal), ZoneOffset.from(temporal));
            } catch (DateTimeException e2) {
                g.g("Unable to obtain OffsetTime from TemporalAccessor: ", temporal, temporal.getClass().getName(), e2);
                return 0L;
            }
        }
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.p(this, offsetTime);
        }
        long jY = offsetTime.y() - y();
        switch (n.f87134a[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                return jY;
            case 2:
                return jY / 1000;
            case 3:
                return jY / Constants.Network.MAX_PAYLOAD_SIZE;
            case 4:
                return jY / MathMethodsKt.NANOS_PER_SECOND;
            case 5:
                return jY / 60000000000L;
            case 6:
                return jY / 3600000000000L;
            case 7:
                return jY / 43200000000000L;
            default:
                g.d("Unsupported unit: ", oVar);
                return 0L;
        }
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final OffsetTime b(long j2, j$.time.temporal.o oVar) {
        return oVar instanceof j$.time.temporal.a ? C(this.f86975a.b(j2, oVar), this.b) : (OffsetTime) oVar.y(this, j2);
    }

    public LocalTime toLocalTime() {
        return this.f86975a;
    }

    public final String toString() {
        return this.f86975a.toString() + this.b.toString();
    }

    public final long y() {
        return this.f86975a.toNanoOfDay() - (((long) this.b.getTotalSeconds()) * MathMethodsKt.NANOS_PER_SECOND);
    }
}
