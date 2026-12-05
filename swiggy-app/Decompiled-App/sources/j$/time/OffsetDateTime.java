package j$.time;

import j$.time.chrono.ChronoLocalDateTime;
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
public final class OffsetDateTime implements Temporal, j$.time.temporal.l, Comparable<OffsetDateTime>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f86972c = 0;
    private static final long serialVersionUID = 2287754244819255394L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocalDateTime f86973a;
    public final ZoneOffset b;

    static {
        LocalDateTime localDateTime = LocalDateTime.MIN;
        ZoneOffset zoneOffset = ZoneOffset.f86982g;
        localDateTime.getClass();
        new OffsetDateTime(localDateTime, zoneOffset);
        LocalDateTime localDateTime2 = LocalDateTime.MAX;
        ZoneOffset zoneOffset2 = ZoneOffset.f86981f;
        localDateTime2.getClass();
        new OffsetDateTime(localDateTime2, zoneOffset2);
    }

    public OffsetDateTime(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "dateTime");
        this.f86973a = localDateTime;
        Objects.requireNonNull(zoneOffset, "offset");
        this.b = zoneOffset;
    }

    public static OffsetDateTime p(Instant instant, ZoneId zoneId) {
        Objects.requireNonNull(instant, "instant");
        Objects.requireNonNull(zoneId, "zone");
        ZoneOffset zoneOffsetD = zoneId.getRules().d(instant);
        return new OffsetDateTime(LocalDateTime.H(instant.getEpochSecond(), instant.getNano(), zoneOffsetD), zoneOffsetD);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new p((byte) 10, this);
    }

    public final OffsetDateTime C(LocalDateTime localDateTime, ZoneOffset zoneOffset) {
        return (this.f86973a == localDateTime && this.b.equals(zoneOffset)) ? this : new OffsetDateTime(localDateTime, zoneOffset);
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal a(long j2, TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return (OffsetDateTime) temporalField.N(this, j2);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        int i2 = m.f87133a[chronoField.ordinal()];
        LocalDateTime localDateTime = this.f86973a;
        if (i2 != 1) {
            return i2 != 2 ? C(localDateTime.a(j2, temporalField), this.b) : C(localDateTime, ZoneOffset.ofTotalSeconds(chronoField.b.a(j2, chronoField)));
        }
        return p(Instant.ofEpochSecond(j2, localDateTime.b.f86970d), this.b);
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
    public final int compareTo(OffsetDateTime offsetDateTime) {
        int iCompare;
        OffsetDateTime offsetDateTime2 = offsetDateTime;
        if (this.b.equals(offsetDateTime2.b)) {
            iCompare = toLocalDateTime().compareTo((ChronoLocalDateTime<?>) offsetDateTime2.toLocalDateTime());
        } else {
            iCompare = Long.compare(this.f86973a.u(this.b), offsetDateTime2.f86973a.u(offsetDateTime2.b));
            if (iCompare == 0) {
                iCompare = this.f86973a.toLocalTime().f86970d - offsetDateTime2.f86973a.toLocalTime().f86970d;
            }
        }
        return iCompare == 0 ? toLocalDateTime().compareTo((ChronoLocalDateTime<?>) offsetDateTime2.toLocalDateTime()) : iCompare;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(TemporalQuery temporalQuery) {
        if (temporalQuery == j$.time.temporal.n.f87160d || temporalQuery == j$.time.temporal.n.f87161e) {
            return this.b;
        }
        if (temporalQuery == j$.time.temporal.n.f87158a) {
            return null;
        }
        if (temporalQuery == j$.time.temporal.n.f87162f) {
            return this.f86973a.toLocalDate();
        }
        if (temporalQuery == j$.time.temporal.n.f87163g) {
            return this.f86973a.toLocalTime();
        }
        if (temporalQuery == j$.time.temporal.n.b) {
            return j$.time.chrono.q.f87023c;
        }
        return temporalQuery == j$.time.temporal.n.f87159c ? j$.time.temporal.a.NANOS : temporalQuery.queryFrom(this);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal i(LocalDate localDate) {
        return localDate == null ? (OffsetDateTime) localDate.f(this) : C(this.f86973a.i(localDate), this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OffsetDateTime) {
            OffsetDateTime offsetDateTime = (OffsetDateTime) obj;
            if (this.f86973a.equals(offsetDateTime.f86973a) && this.b.equals(offsetDateTime.b)) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        return temporal.a(this.f86973a.toLocalDate().toEpochDay(), ChronoField.EPOCH_DAY).a(this.f86973a.toLocalTime().toNanoOfDay(), ChronoField.NANO_OF_DAY).a(this.b.getTotalSeconds(), ChronoField.OFFSET_SECONDS);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return super.g(temporalField);
        }
        int i2 = m.f87133a[((ChronoField) temporalField).ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? this.f86973a.g(temporalField) : this.b.getTotalSeconds();
        }
        throw new j$.time.temporal.p("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return true;
        }
        return temporalField != null && temporalField.p(this);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ this.f86973a.hashCode();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.H(this);
        }
        int i2 = m.f87133a[((ChronoField) temporalField).ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? this.f86973a.j(temporalField) : this.b.getTotalSeconds();
        }
        return this.f86973a.u(this.b);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.q k(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return (temporalField == ChronoField.INSTANT_SECONDS || temporalField == ChronoField.OFFSET_SECONDS) ? ((ChronoField) temporalField).b : this.f86973a.k(temporalField);
        }
        return temporalField.y(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11, types: [j$.time.OffsetDateTime] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // j$.time.temporal.Temporal
    public final long l(Temporal temporal, j$.time.temporal.o oVar) {
        if (temporal instanceof OffsetDateTime) {
            temporal = (OffsetDateTime) temporal;
        } else {
            try {
                ZoneOffset zoneOffsetFrom = ZoneOffset.from(temporal);
                LocalDate localDate = (LocalDate) temporal.d(j$.time.temporal.n.f87162f);
                LocalTime localTime = (LocalTime) temporal.d(j$.time.temporal.n.f87163g);
                temporal = (localDate == null || localTime == null) ? p(Instant.from(temporal), zoneOffsetFrom) : new OffsetDateTime(LocalDateTime.of(localDate, localTime), zoneOffsetFrom);
            } catch (DateTimeException e2) {
                g.g("Unable to obtain OffsetDateTime from TemporalAccessor: ", temporal, temporal.getClass().getName(), e2);
                return 0L;
            }
        }
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.p(this, temporal);
        }
        ZoneOffset zoneOffset = this.b;
        boolean zEquals = zoneOffset.equals(temporal.b);
        OffsetDateTime offsetDateTime = temporal;
        if (!zEquals) {
            offsetDateTime = new OffsetDateTime(temporal.f86973a.Q(zoneOffset.getTotalSeconds() - temporal.b.getTotalSeconds()), zoneOffset);
        }
        return this.f86973a.l(offsetDateTime.f86973a, oVar);
    }

    public Instant toInstant() {
        LocalDateTime localDateTime = this.f86973a;
        return Instant.ofEpochSecond(localDateTime.u(this.b), localDateTime.toLocalTime().f86970d);
    }

    public LocalDateTime toLocalDateTime() {
        return this.f86973a;
    }

    public final String toString() {
        return this.f86973a.toString() + this.b.toString();
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final OffsetDateTime b(long j2, j$.time.temporal.o oVar) {
        return oVar instanceof j$.time.temporal.a ? C(this.f86973a.b(j2, oVar), this.b) : (OffsetDateTime) oVar.y(this, j2);
    }
}
