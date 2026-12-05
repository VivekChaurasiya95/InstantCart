package j$.time;

import com.newrelic.agent.android.util.Constants;
import com.squareup.wire.internal.MathMethodsKt;
import j$.time.chrono.ChronoLocalDateTime;
import j$.time.chrono.ChronoZonedDateTime;
import j$.time.format.DateTimeFormatter;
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
public final class LocalDateTime implements Temporal, j$.time.temporal.l, ChronoLocalDateTime<LocalDate>, Serializable {
    private static final long serialVersionUID = 6207766400415563566L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocalDate f86965a;
    public final LocalTime b;
    public static final LocalDateTime MIN = of(LocalDate.MIN, LocalTime.MIN);
    public static final LocalDateTime MAX = of(LocalDate.MAX, LocalTime.MAX);

    public LocalDateTime(LocalDate localDate, LocalTime localTime) {
        this.f86965a = localDate;
        this.b = localTime;
    }

    public static LocalDateTime H(long j2, int i2, ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        long j3 = i2;
        ChronoField.NANO_OF_SECOND.P(j3);
        long totalSeconds = j2 + ((long) zoneOffset.getTotalSeconds());
        return new LocalDateTime(LocalDate.ofEpochDay(Math.floorDiv(totalSeconds, 86400L)), LocalTime.ofNanoOfDay((((long) ((int) Math.floorMod(totalSeconds, 86400L))) * MathMethodsKt.NANOS_PER_SECOND) + j3));
    }

    public static LocalDateTime of(LocalDate localDate, LocalTime localTime) {
        Objects.requireNonNull(localDate, "date");
        Objects.requireNonNull(localTime, "time");
        return new LocalDateTime(localDate, localTime);
    }

    public static LocalDateTime parse(CharSequence charSequence) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.f87042h;
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return (LocalDateTime) dateTimeFormatter.parse(charSequence, new e(1));
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new p((byte) 5, this);
    }

    public static LocalDateTime y(TemporalAccessor temporalAccessor) {
        if (temporalAccessor instanceof LocalDateTime) {
            return (LocalDateTime) temporalAccessor;
        }
        if (temporalAccessor instanceof ZonedDateTime) {
            return ((ZonedDateTime) temporalAccessor).f86984a;
        }
        if (temporalAccessor instanceof OffsetDateTime) {
            return ((OffsetDateTime) temporalAccessor).toLocalDateTime();
        }
        try {
            return new LocalDateTime(LocalDate.C(temporalAccessor), LocalTime.y(temporalAccessor));
        } catch (DateTimeException e2) {
            g.g("Unable to obtain LocalDateTime from TemporalAccessor: ", temporalAccessor, temporalAccessor.getClass().getName(), e2);
            return null;
        }
    }

    public final boolean C(ChronoLocalDateTime chronoLocalDateTime) {
        if (chronoLocalDateTime instanceof LocalDateTime) {
            return p((LocalDateTime) chronoLocalDateTime) < 0;
        }
        long epochDay = toLocalDate().toEpochDay();
        long epochDay2 = chronoLocalDateTime.toLocalDate().toEpochDay();
        return epochDay < epochDay2 || (epochDay == epochDay2 && toLocalTime().toNanoOfDay() < chronoLocalDateTime.toLocalTime().toNanoOfDay());
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime b(long j2, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (LocalDateTime) oVar.y(this, j2);
        }
        switch (h.f87127a[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                return R(this.f86965a, 0L, 0L, 0L, j2);
            case 2:
                LocalDateTime localDateTimeP = P(j2 / 86400000000L);
                return localDateTimeP.R(localDateTimeP.f86965a, 0L, 0L, 0L, (j2 % 86400000000L) * 1000);
            case 3:
                LocalDateTime localDateTimeP2 = P(j2 / 86400000);
                return localDateTimeP2.R(localDateTimeP2.f86965a, 0L, 0L, 0L, (j2 % 86400000) * Constants.Network.MAX_PAYLOAD_SIZE);
            case 4:
                return Q(j2);
            case 5:
                return R(this.f86965a, 0L, j2, 0L, 0L);
            case 6:
                return R(this.f86965a, j2, 0L, 0L, 0L);
            case 7:
                LocalDateTime localDateTimeP3 = P(j2 / 256);
                return localDateTimeP3.R(localDateTimeP3.f86965a, (j2 % 256) * 12, 0L, 0L, 0L);
            default:
                return T(this.f86965a.b(j2, oVar), this.b);
        }
    }

    public final LocalDateTime P(long j2) {
        return T(this.f86965a.X(j2), this.b);
    }

    public final LocalDateTime Q(long j2) {
        return R(this.f86965a, 0L, 0L, j2, 0L);
    }

    public final LocalDateTime R(LocalDate localDate, long j2, long j3, long j4, long j5) {
        long j6 = j2 | j3 | j4 | j5;
        LocalTime localTime = this.b;
        if (j6 == 0) {
            return T(localDate, localTime);
        }
        long j7 = j2 / 24;
        long j8 = ((j3 % 1440) * 60000000000L) + ((j4 % 86400) * MathMethodsKt.NANOS_PER_SECOND) + (j5 % 86400000000000L);
        long nanoOfDay = localTime.toNanoOfDay();
        long j9 = ((j2 % 24) * 3600000000000L) + j8 + nanoOfDay;
        long jFloorDiv = Math.floorDiv(j9, 86400000000000L) + j7 + (j3 / 1440) + (j4 / 86400) + (j5 / 86400000000000L);
        long jFloorMod = Math.floorMod(j9, 86400000000000L);
        return T(localDate.X(jFloorDiv), jFloorMod == nanoOfDay ? this.b : LocalTime.ofNanoOfDay(jFloorMod));
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime a(long j2, TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return (LocalDateTime) temporalField.N(this, j2);
        }
        boolean zQ = ((ChronoField) temporalField).Q();
        LocalDate localDate = this.f86965a;
        return zQ ? T(localDate, this.b.a(j2, temporalField)) : T(localDate.a(j2, temporalField), this.b);
    }

    public final LocalDateTime T(LocalDate localDate, LocalTime localTime) {
        return (this.f86965a == localDate && this.b == localTime) ? this : new LocalDateTime(localDate, localTime);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final LocalDateTime i(j$.time.temporal.l lVar) {
        if (lVar instanceof LocalDate) {
            return T((LocalDate) lVar, this.b);
        }
        if (lVar instanceof LocalTime) {
            return T(this.f86965a, (LocalTime) lVar);
        }
        return lVar instanceof LocalDateTime ? (LocalDateTime) lVar : (LocalDateTime) lVar.f(this);
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public final ChronoZonedDateTime atZone(ZoneId zoneId) {
        return ZonedDateTime.C(this, zoneId, null);
    }

    @Override // j$.time.temporal.Temporal
    public final ChronoLocalDateTime c(long j2, j$.time.temporal.o oVar) {
        long j3;
        if (j2 == Long.MIN_VALUE) {
            this = b(Long.MAX_VALUE, oVar);
            j3 = 1;
        } else {
            j3 = -j2;
        }
        return this.b(j3, oVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // j$.time.chrono.ChronoLocalDateTime, java.lang.Comparable
    public int compareTo(ChronoLocalDateTime<?> chronoLocalDateTime) {
        return chronoLocalDateTime instanceof LocalDateTime ? p((LocalDateTime) chronoLocalDateTime) : super.compareTo((ChronoLocalDateTime) chronoLocalDateTime);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(TemporalQuery temporalQuery) {
        return temporalQuery == j$.time.temporal.n.f87162f ? this.f86965a : super.d(temporalQuery);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalDateTime) {
            LocalDateTime localDateTime = (LocalDateTime) obj;
            if (this.f86965a.equals(localDateTime.f86965a) && this.b.equals(localDateTime.b)) {
                return true;
            }
        }
        return false;
    }

    public String format(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        return dateTimeFormatter.format(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int g(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return ((ChronoField) temporalField).Q() ? this.b.g(temporalField) : this.f86965a.g(temporalField);
        }
        return super.g(temporalField);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean h(TemporalField temporalField) {
        if (!(temporalField instanceof ChronoField)) {
            return temporalField != null && temporalField.p(this);
        }
        ChronoField chronoField = (ChronoField) temporalField;
        return chronoField.isDateBased() || chronoField.Q();
    }

    public int hashCode() {
        return this.b.hashCode() ^ this.f86965a.hashCode();
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return ((ChronoField) temporalField).Q() ? this.b.j(temporalField) : this.f86965a.j(temporalField);
        }
        return temporalField.H(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.q k(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return ((ChronoField) temporalField).Q() ? this.b.k(temporalField) : this.f86965a.k(temporalField);
        }
        return temporalField.y(this);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00bf  */
    @Override // j$.time.temporal.Temporal
    public final long l(Temporal temporal, j$.time.temporal.o oVar) {
        long jMultiplyExact;
        long j2;
        LocalDateTime localDateTimeY = y(temporal);
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.p(this, localDateTimeY);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        if (aVar.compareTo(j$.time.temporal.a.DAYS) >= 0) {
            LocalDate localDateX = localDateTimeY.f86965a;
            LocalDate localDate = this.f86965a;
            boolean z = false;
            if (localDate != null) {
                localDateX.getClass();
                if (localDateX.p(localDate) > 0) {
                    z = true;
                }
            } else if (localDateX.toEpochDay() > localDate.toEpochDay()) {
                z = true;
            }
            if (z && localDateTimeY.b.compareTo(this.b) < 0) {
                localDateX = localDateX.X(-1L);
            } else if (localDateX.Q(this.f86965a) && localDateTimeY.b.compareTo(this.b) > 0) {
                localDateX = localDateX.X(1L);
            }
            return this.f86965a.l(localDateX, oVar);
        }
        LocalDate localDate2 = this.f86965a;
        LocalDate localDate3 = localDateTimeY.f86965a;
        localDate2.getClass();
        long epochDay = localDate3.toEpochDay() - localDate2.toEpochDay();
        if (epochDay == 0) {
            return this.b.l(localDateTimeY.b, oVar);
        }
        long nanoOfDay = localDateTimeY.b.toNanoOfDay() - this.b.toNanoOfDay();
        if (epochDay > 0) {
            jMultiplyExact = epochDay - 1;
            j2 = nanoOfDay + 86400000000000L;
        } else {
            jMultiplyExact = epochDay + 1;
            j2 = nanoOfDay - 86400000000000L;
        }
        switch (h.f87127a[aVar.ordinal()]) {
            case 1:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 86400000000000L);
                break;
            case 2:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 86400000000L);
                j2 /= 1000;
                break;
            case 3:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 86400000L);
                j2 /= Constants.Network.MAX_PAYLOAD_SIZE;
                break;
            case 4:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 86400L);
                j2 /= MathMethodsKt.NANOS_PER_SECOND;
                break;
            case 5:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 1440L);
                j2 /= 60000000000L;
                break;
            case 6:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 24L);
                j2 /= 3600000000000L;
                break;
            case 7:
                jMultiplyExact = Math.multiplyExact(jMultiplyExact, 2L);
                j2 /= 43200000000000L;
                break;
        }
        return Math.addExact(jMultiplyExact, j2);
    }

    public final int p(LocalDateTime localDateTime) {
        int iP = this.f86965a.p(localDateTime.toLocalDate());
        return iP == 0 ? this.b.compareTo(localDateTime.toLocalTime()) : iP;
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public LocalTime toLocalTime() {
        return this.b;
    }

    public String toString() {
        return this.f86965a.toString() + "T" + this.b.toString();
    }

    @Override // j$.time.chrono.ChronoLocalDateTime
    public LocalDate toLocalDate() {
        return this.f86965a;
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
