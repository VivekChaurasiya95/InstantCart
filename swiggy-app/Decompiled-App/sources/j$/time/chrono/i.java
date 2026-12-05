package j$.time.chrono;

import j$.time.Duration;
import j$.time.Instant;
import j$.time.LocalDateTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalField;
import j$.time.zone.ZoneRules;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements ChronoZonedDateTime, Serializable {
    private static final long serialVersionUID = -5261813987200935591L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient e f87005a;
    public final transient ZoneOffset b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient ZoneId f87006c;

    public i(ZoneId zoneId, ZoneOffset zoneOffset, e eVar) {
        Objects.requireNonNull(eVar, "dateTime");
        this.f87005a = eVar;
        Objects.requireNonNull(zoneOffset, "offset");
        this.b = zoneOffset;
        Objects.requireNonNull(zoneId, "zone");
        this.f87006c = zoneId;
    }

    public static i C(j jVar, Instant instant, ZoneId zoneId) {
        ZoneOffset zoneOffsetD = zoneId.getRules().d(instant);
        Objects.requireNonNull(zoneOffsetD, "offset");
        return new i(zoneId, zoneOffsetD, (e) jVar.F(LocalDateTime.H(instant.getEpochSecond(), instant.getNano(), zoneOffsetD)));
    }

    public static i p(j jVar, Temporal temporal) {
        i iVar = (i) temporal;
        if (jVar.equals(iVar.getChronology())) {
            return iVar;
        }
        j$.time.g.e("Chronology mismatch, required: ", jVar.getId(), iVar.getChronology().getId());
        return null;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new c0((byte) 3, this);
    }

    public static i y(ZoneId zoneId, ZoneOffset zoneOffset, e eVar) {
        Objects.requireNonNull(eVar, "localDateTime");
        Objects.requireNonNull(zoneId, "zone");
        if (zoneId instanceof ZoneOffset) {
            return new i(zoneId, (ZoneOffset) zoneId, eVar);
        }
        ZoneRules rules = zoneId.getRules();
        LocalDateTime localDateTimeY = LocalDateTime.y(eVar);
        List listF = rules.f(localDateTimeY);
        if (listF.size() == 1) {
            zoneOffset = (ZoneOffset) listF.get(0);
        } else if (listF.size() == 0) {
            Object objE = rules.e(localDateTimeY);
            j$.time.zone.b bVar = objE instanceof j$.time.zone.b ? (j$.time.zone.b) objE : null;
            eVar = eVar.C(eVar.f86994a, 0L, 0L, Duration.ofSeconds(bVar.f87198d.getTotalSeconds() - bVar.f87197c.getTotalSeconds()).getSeconds(), 0L);
            zoneOffset = bVar.f87198d;
        } else {
            if (zoneOffset == null || !listF.contains(zoneOffset)) {
                zoneOffset = (ZoneOffset) listF.get(0);
            }
            eVar = eVar;
        }
        Objects.requireNonNull(zoneOffset, "offset");
        return new i(zoneId, zoneOffset, eVar);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoZonedDateTime B(ZoneId zoneId) {
        return y(zoneId, this.b, this.f87005a);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime, j$.time.temporal.Temporal
    public final ChronoZonedDateTime a(long j2, TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return p(getChronology(), temporalField.N(this, j2));
        }
        ChronoField chronoField = (ChronoField) temporalField;
        int i2 = h.f87003a[chronoField.ordinal()];
        if (i2 == 1) {
            return b(j2 - toEpochSecond(), (j$.time.temporal.o) j$.time.temporal.a.SECONDS);
        }
        if (i2 != 2) {
            return y(this.f87006c, this.b, this.f87005a.a(j2, temporalField));
        }
        ZoneOffset zoneOffsetOfTotalSeconds = ZoneOffset.ofTotalSeconds(chronoField.b.a(j2, chronoField));
        e eVar = this.f87005a;
        return C(getChronology(), Instant.ofEpochSecond(eVar.u(zoneOffsetOfTotalSeconds), eVar.toLocalTime().f86970d), this.f87006c);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime, j$.time.temporal.Temporal
    public final ChronoZonedDateTime b(long j2, j$.time.temporal.o oVar) {
        return oVar instanceof j$.time.temporal.a ? i(this.f87005a.b(j2, oVar)) : p(getChronology(), oVar.y(this, j2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoZonedDateTime) && compareTo((ChronoZonedDateTime) obj) == 0;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneOffset getOffset() {
        return this.b;
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ZoneId getZone() {
        return this.f87006c;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return true;
        }
        return temporalField != null && temporalField.p(this);
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.f87006c.hashCode(), 3) ^ (this.f87005a.hashCode() ^ this.b.hashCode());
    }

    @Override // j$.time.temporal.Temporal
    public final long l(Temporal temporal, j$.time.temporal.o oVar) {
        Objects.requireNonNull(temporal, "endExclusive");
        ChronoZonedDateTime chronoZonedDateTimeS = getChronology().s(temporal);
        if (oVar instanceof j$.time.temporal.a) {
            return this.f87005a.l(chronoZonedDateTimeS.m(this.b).toLocalDateTime(), oVar);
        }
        Objects.requireNonNull(oVar, "unit");
        return oVar.p(this, chronoZonedDateTimeS);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoZonedDateTime m(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        if (this.f87006c.equals(zoneId)) {
            return this;
        }
        e eVar = this.f87005a;
        return C(getChronology(), Instant.ofEpochSecond(eVar.u(this.b), eVar.toLocalTime().f86970d), zoneId);
    }

    @Override // j$.time.chrono.ChronoZonedDateTime
    public final ChronoLocalDateTime toLocalDateTime() {
        return this.f87005a;
    }

    public final String toString() {
        String str = this.f87005a.toString() + this.b.toString();
        ZoneOffset zoneOffset = this.b;
        ZoneId zoneId = this.f87006c;
        if (zoneOffset == zoneId) {
            return str;
        }
        return str + "[" + zoneId.toString() + "]";
    }
}
