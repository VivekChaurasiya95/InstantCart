package j$.time;

import j$.time.chrono.ChronoLocalDate;
import j$.time.chrono.ChronoLocalDateTime;
import j$.time.chrono.ChronoZonedDateTime;
import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalQuery;
import j$.time.zone.ZoneRules;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class ZonedDateTime implements Temporal, ChronoZonedDateTime<LocalDate>, Serializable {
    private static final long serialVersionUID = -6260982410461394882L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocalDateTime f86984a;
    public final ZoneOffset b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ZoneId f86985c;

    public ZonedDateTime(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        this.f86984a = localDateTime;
        this.b = zoneOffset;
        this.f86985c = zoneId;
    }

    public static ZonedDateTime C(LocalDateTime localDateTime, ZoneId zoneId, ZoneOffset zoneOffset) {
        Objects.requireNonNull(localDateTime, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new ZonedDateTime(localDateTime, zoneId, (ZoneOffset) zoneId);
        }
        ZoneRules rules = zoneId.getRules();
        List listF = rules.f(localDateTime);
        if (listF.size() == 1) {
            zoneOffset = (ZoneOffset) listF.get(0);
        } else if (listF.size() == 0) {
            Object objE = rules.e(localDateTime);
            j$.time.zone.b bVar = objE instanceof j$.time.zone.b ? (j$.time.zone.b) objE : null;
            localDateTime = localDateTime.Q(Duration.ofSeconds(bVar.f87198d.getTotalSeconds() - bVar.f87197c.getTotalSeconds()).getSeconds());
            zoneOffset = bVar.f87198d;
        } else if (zoneOffset == null || !listF.contains(zoneOffset)) {
            zoneOffset = (ZoneOffset) listF.get(0);
            Objects.requireNonNull(zoneOffset, "offset");
        }
        return new ZonedDateTime(localDateTime, zoneId, zoneOffset);
    }

    public static ZonedDateTime p(long j2, int i2, ZoneId zoneId) {
        ZoneOffset zoneOffsetD = zoneId.getRules().d(Instant.ofEpochSecond(j2, i2));
        return new ZonedDateTime(LocalDateTime.H(j2, i2, zoneOffsetD), zoneId, zoneOffsetD);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new p((byte) 6, this);
    }

    public static ZonedDateTime y(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof ZonedDateTime) {
            return (ZonedDateTime) temporalAccessor;
        }
        try {
            ZoneId zoneIdP = ZoneId.p(temporalAccessor);
            ChronoField chronoField = ChronoField.INSTANT_SECONDS;
            return temporalAccessor.h(chronoField) ? p(temporalAccessor.j(chronoField), temporalAccessor.g(ChronoField.NANO_OF_SECOND), zoneIdP) : C(LocalDateTime.of(LocalDate.C(temporalAccessor), LocalTime.y(temporalAccessor)), zoneIdP, null);
        } catch (DateTimeException e2) {
            g.g("Unable to obtain ZonedDateTime from TemporalAccessor: ", temporalAccessor, temporalAccessor.getClass().getName(), e2);
            return null;
        }
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoZonedDateTime B(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        return this.f86985c.equals(zoneId) ? this : C(this.f86984a, zoneId, this.b);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime b(long j2, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (ZonedDateTime) oVar.y(this, j2);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        boolean z = aVar.compareTo(j$.time.temporal.a.DAYS) >= 0 && aVar != j$.time.temporal.a.FOREVER;
        LocalDateTime localDateTime = this.f86984a;
        if (z) {
            return C(localDateTime.b(j2, oVar), this.f86985c, this.b);
        }
        LocalDateTime localDateTimeB = localDateTime.b(j2, oVar);
        ZoneOffset zoneOffset = this.b;
        ZoneId zoneId = this.f86985c;
        Objects.requireNonNull(localDateTimeB, "localDateTime");
        Objects.requireNonNull(zoneOffset, "offset");
        Objects.requireNonNull(zoneId, "zone");
        return zoneId.getRules().f(localDateTimeB).contains(zoneOffset) ? new ZonedDateTime(localDateTimeB, zoneId, zoneOffset) : p(localDateTimeB.u(zoneOffset), localDateTimeB.b.f86970d, zoneId);
    }

    public final ZonedDateTime N(ZoneOffset zoneOffset) {
        return (zoneOffset.equals(this.b) || !this.f86985c.getRules().f(this.f86984a).contains(zoneOffset)) ? this : new ZonedDateTime(this.f86984a, this.f86985c, zoneOffset);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime a(long j2, TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return (ZonedDateTime) temporalField.N(this, j2);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        int i2 = u.f87182a[chronoField.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? C(this.f86984a.a(j2, temporalField), this.f86985c, this.b) : N(ZoneOffset.ofTotalSeconds(chronoField.b.a(j2, chronoField)));
        }
        return p(j2, this.f86984a.b.f86970d, this.f86985c);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime i(j$.time.temporal.l lVar) {
        if (lVar instanceof LocalDate) {
            return C(LocalDateTime.of((LocalDate) lVar, this.f86984a.toLocalTime()), this.f86985c, this.b);
        }
        if (lVar instanceof LocalTime) {
            return C(LocalDateTime.of(this.f86984a.toLocalDate(), (LocalTime) lVar), this.f86985c, this.b);
        }
        if (lVar instanceof LocalDateTime) {
            return C((LocalDateTime) lVar, this.f86985c, this.b);
        }
        if (lVar instanceof OffsetDateTime) {
            OffsetDateTime offsetDateTime = (OffsetDateTime) lVar;
            return C(offsetDateTime.toLocalDateTime(), this.f86985c, offsetDateTime.b);
        }
        if (!(lVar instanceof Instant)) {
            return lVar instanceof ZoneOffset ? N((ZoneOffset) lVar) : (ZonedDateTime) lVar.f(this);
        }
        Instant instant = (Instant) lVar;
        return p(instant.getEpochSecond(), instant.getNano(), this.f86985c);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final ZonedDateTime m(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        return this.f86985c.equals(zoneId) ? this : p(this.f86984a.u(this.b), this.f86984a.b.f86970d, zoneId);
    }

    @Override // j$.time.temporal.Temporal
    public final ChronoZonedDateTime c(long j2, j$.time.temporal.o oVar) {
        long j3;
        if (j2 == Long.MIN_VALUE) {
            this = b(Long.MAX_VALUE, oVar);
            j3 = 1;
        } else {
            j3 = -j2;
        }
        return this.b(j3, oVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(TemporalQuery temporalQuery) {
        return temporalQuery == j$.time.temporal.n.f87162f ? this.f86984a.toLocalDate() : super.d(temporalQuery);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ZonedDateTime) {
            ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
            if (this.f86984a.equals(zonedDateTime.f86984a) && this.b.equals(zonedDateTime.b) && this.f86985c.equals(zonedDateTime.f86985c)) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return super.g(temporalField);
        }
        int i2 = u.f87182a[((ChronoField) temporalField).ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? this.f86984a.g(temporalField) : this.b.getTotalSeconds();
        }
        throw new j$.time.temporal.p("Invalid field 'InstantSeconds' for get() method, use getLong() instead");
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneOffset getOffset() {
        return this.b;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneId getZone() {
        return this.f86985c;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return true;
        }
        return temporalField != null && temporalField.p(this);
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.f86985c.hashCode(), 3) ^ (this.f86984a.hashCode() ^ this.b.hashCode());
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField.H(this);
        }
        int i2 = u.f87182a[((ChronoField) temporalField).ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? this.f86984a.j(temporalField) : this.b.getTotalSeconds();
        }
        return toEpochSecond();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.q k(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return (temporalField == ChronoField.INSTANT_SECONDS || temporalField == ChronoField.OFFSET_SECONDS) ? ((ChronoField) temporalField).b : this.f86984a.k(temporalField);
        }
        return temporalField.y(this);
    }

    @Override // j$.time.temporal.Temporal
    public final long l(Temporal temporal, j$.time.temporal.o oVar) {
        ZonedDateTime zonedDateTimeY = y(temporal);
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.p(this, zonedDateTimeY);
        }
        ZonedDateTime zonedDateTimeM = zonedDateTimeY.m(this.f86985c);
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        return (aVar.compareTo(j$.time.temporal.a.DAYS) < 0 || aVar == j$.time.temporal.a.FOREVER) ? new OffsetDateTime(this.f86984a, this.b).l(new OffsetDateTime(zonedDateTimeM.f86984a, zonedDateTimeM.b), oVar) : this.f86984a.l(zonedDateTimeM.f86984a, oVar);
    }

    public ZonedDateTime plusDays(long j2) {
        return C(this.f86984a.P(j2), this.f86985c, this.b);
    }

    public ZonedDateTime plusMonths(long j2) {
        LocalDateTime localDateTime = this.f86984a;
        return C(localDateTime.T(localDateTime.f86965a.Y(j2), localDateTime.b), this.f86985c, this.b);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoLocalDate toLocalDate() {
        return this.f86984a.toLocalDate();
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoLocalDateTime toLocalDateTime() {
        return this.f86984a;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final LocalTime toLocalTime() {
        return this.f86984a.toLocalTime();
    }

    public final String toString() {
        String str = this.f86984a.toString() + this.b.toString();
        ZoneOffset zoneOffset = this.b;
        ZoneId zoneId = this.f86985c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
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
}
