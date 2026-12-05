package j$.time.chrono;

import com.newrelic.agent.android.util.Constants;
import com.squareup.wire.internal.MathMethodsKt;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalField;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements ChronoLocalDateTime, Temporal, j$.time.temporal.l, Serializable {
    private static final long serialVersionUID = 4556003607393004514L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient ChronoLocalDate f86994a;
    public final transient LocalTime b;

    public e(ChronoLocalDate chronoLocalDate, LocalTime localTime) {
        Objects.requireNonNull(localTime, "time");
        this.f86994a = chronoLocalDate;
        this.b = localTime;
    }

    public static e p(j jVar, Temporal temporal) {
        e eVar = (e) temporal;
        if (jVar.equals(eVar.getChronology())) {
            return eVar;
        }
        j$.time.g.e("Chronology mismatch, required: ", jVar.getId(), eVar.getChronology().getId());
        return null;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new c0((byte) 2, this);
    }

    public final e C(ChronoLocalDate chronoLocalDate, long j2, long j3, long j4, long j5) {
        long j6 = j2 | j3 | j4 | j5;
        LocalTime localTime = this.b;
        if (j6 == 0) {
            return N(chronoLocalDate, localTime);
        }
        long j7 = j2 / 24;
        long j8 = ((j3 % 1440) * 60000000000L) + ((j4 % 86400) * MathMethodsKt.NANOS_PER_SECOND) + (j5 % 86400000000000L);
        long nanoOfDay = localTime.toNanoOfDay();
        long j9 = ((j2 % 24) * 3600000000000L) + j8 + nanoOfDay;
        long jFloorDiv = Math.floorDiv(j9, 86400000000000L) + j7 + (j3 / 1440) + (j4 / 86400) + (j5 / 86400000000000L);
        long jFloorMod = Math.floorMod(j9, 86400000000000L);
        return N(chronoLocalDate.b(jFloorDiv, (j$.time.temporal.o) j$.time.temporal.a.DAYS), jFloorMod == nanoOfDay ? this.b : LocalTime.ofNanoOfDay(jFloorMod));
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public final e a(long j2, TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return p(this.f86994a.getChronology(), temporalField.N(this, j2));
        }
        boolean zQ = ((ChronoField) temporalField).Q();
        ChronoLocalDate chronoLocalDate = this.f86994a;
        return zQ ? N(chronoLocalDate, this.b.a(j2, temporalField)) : N(chronoLocalDate.a(j2, temporalField), this.b);
    }

    public final e N(Temporal temporal, LocalTime localTime) {
        ChronoLocalDate chronoLocalDate = this.f86994a;
        return (chronoLocalDate == temporal && this.b == localTime) ? this : new e(c.p(chronoLocalDate.getChronology(), temporal), localTime);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public final e i(j$.time.temporal.l lVar) {
        if (lVar instanceof ChronoLocalDate) {
            return N((ChronoLocalDate) lVar, this.b);
        }
        boolean z = lVar instanceof LocalTime;
        ChronoLocalDate chronoLocalDate = this.f86994a;
        if (z) {
            return N(chronoLocalDate, (LocalTime) lVar);
        }
        return lVar instanceof e ? p(chronoLocalDate.getChronology(), (e) lVar) : p(chronoLocalDate.getChronology(), (e) lVar.f(this));
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final ChronoZonedDateTime atZone(ZoneId zoneId) {
        return i.y(zoneId, null, this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoLocalDateTime) && compareTo((ChronoLocalDateTime) obj) == 0;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return ((ChronoField) temporalField).Q() ? this.b.g(temporalField) : this.f86994a.g(temporalField);
        }
        return k(temporalField).a(j(temporalField), temporalField);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField != null && temporalField.p(this);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        return chronoField.isDateBased() || chronoField.Q();
    }

    public final int hashCode() {
        return this.b.hashCode() ^ this.f86994a.hashCode();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return ((ChronoField) temporalField).Q() ? this.b.j(temporalField) : this.f86994a.j(temporalField);
        }
        return temporalField.H(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.q k(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return (((ChronoField) temporalField).Q() ? this.b : this.f86994a).k(temporalField);
        }
        return temporalField.y(this);
    }

    @Override // j$.time.temporal.Temporal
    public final long l(Temporal temporal, j$.time.temporal.o oVar) {
        Objects.requireNonNull(temporal, "endExclusive");
        ChronoLocalDateTime chronoLocalDateTimeF = getChronology().F(temporal);
        if (!(oVar instanceof j$.time.temporal.a)) {
            Objects.requireNonNull(oVar, "unit");
            return oVar.p(this, chronoLocalDateTimeF);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        j$.time.temporal.a aVar2 = j$.time.temporal.a.DAYS;
        if (aVar.compareTo(aVar2) >= 0) {
            ChronoLocalDate localDate = chronoLocalDateTimeF.toLocalDate();
            if (chronoLocalDateTimeF.toLocalTime().compareTo(this.b) < 0) {
                localDate = localDate.c(1L, (j$.time.temporal.o) aVar2);
            }
            return this.f86994a.l(localDate, oVar);
        }
        ChronoField chronoField = ChronoField.EPOCH_DAY;
        long j2 = chronoLocalDateTimeF.j(chronoField) - this.f86994a.j(chronoField);
        switch (d.f86992a[aVar.ordinal()]) {
            case 1:
                j2 = Math.multiplyExact(j2, 86400000000000L);
                break;
            case 2:
                j2 = Math.multiplyExact(j2, 86400000000L);
                break;
            case 3:
                j2 = Math.multiplyExact(j2, 86400000L);
                break;
            case 4:
                j2 = Math.multiplyExact(j2, 86400L);
                break;
            case 5:
                j2 = Math.multiplyExact(j2, 1440L);
                break;
            case 6:
                j2 = Math.multiplyExact(j2, 24L);
                break;
            case 7:
                j2 = Math.multiplyExact(j2, 2L);
                break;
        }
        return Math.addExact(j2, this.b.l(chronoLocalDateTimeF.toLocalTime(), oVar));
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final ChronoLocalDate toLocalDate() {
        return this.f86994a;
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final LocalTime toLocalTime() {
        return this.b;
    }

    public final String toString() {
        return this.f86994a.toString() + "T" + this.b.toString();
    }

    @Override // j$.time.chrono.ChronoLocalDateTime, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public final e b(long j2, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return p(this.f86994a.getChronology(), oVar.y(this, j2));
        }
        switch (d.f86992a[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                return C(this.f86994a, 0L, 0L, 0L, j2);
            case 2:
                e eVarN = N(this.f86994a.b(j2 / 86400000000L, (j$.time.temporal.o) j$.time.temporal.a.DAYS), this.b);
                return eVarN.C(eVarN.f86994a, 0L, 0L, 0L, (j2 % 86400000000L) * 1000);
            case 3:
                e eVarN2 = N(this.f86994a.b(j2 / 86400000, (j$.time.temporal.o) j$.time.temporal.a.DAYS), this.b);
                return eVarN2.C(eVarN2.f86994a, 0L, 0L, 0L, (j2 % 86400000) * Constants.Network.MAX_PAYLOAD_SIZE);
            case 4:
                return C(this.f86994a, 0L, 0L, j2, 0L);
            case 5:
                return C(this.f86994a, 0L, j2, 0L, 0L);
            case 6:
                return C(this.f86994a, j2, 0L, 0L, 0L);
            case 7:
                e eVarN3 = N(this.f86994a.b(j2 / 256, (j$.time.temporal.o) j$.time.temporal.a.DAYS), this.b);
                return eVarN3.C(eVarN3.f86994a, (j2 % 256) * 12, 0L, 0L, 0L);
            default:
                return N(this.f86994a.b(j2, oVar), this.b);
        }
    }
}
