package j$.time.chrono;

import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.ChronoLocalDate;
import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalQuery;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public interface ChronoLocalDateTime<D extends ChronoLocalDate> extends Temporal, j$.time.temporal.l, Comparable<ChronoLocalDateTime<?>> {
    @Override // j$.time.temporal.Temporal
    ChronoLocalDateTime a(long j2, TemporalField temporalField);

    ChronoZonedDateTime<D> atZone(ZoneId zoneId);

    @Override // j$.time.temporal.Temporal
    ChronoLocalDateTime b(long j2, j$.time.temporal.o oVar);

    @Override // j$.time.temporal.Temporal
    default ChronoLocalDateTime c(long j2, j$.time.temporal.o oVar) {
        return e.p(getChronology(), super.c(j2, oVar));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    default int compareTo(ChronoLocalDateTime chronoLocalDateTime) {
        int iCompareTo = toLocalDate().compareTo(chronoLocalDateTime.toLocalDate());
        return (iCompareTo == 0 && (iCompareTo = toLocalTime().compareTo(chronoLocalDateTime.toLocalTime())) == 0) ? ((a) getChronology()).getId().compareTo(chronoLocalDateTime.getChronology().getId()) : iCompareTo;
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object d(TemporalQuery temporalQuery) {
        if (temporalQuery == j$.time.temporal.n.f87158a || temporalQuery == j$.time.temporal.n.f87161e || temporalQuery == j$.time.temporal.n.f87160d) {
            return null;
        }
        if (temporalQuery == j$.time.temporal.n.f87163g) {
            return toLocalTime();
        }
        if (temporalQuery == j$.time.temporal.n.b) {
            return getChronology();
        }
        return temporalQuery == j$.time.temporal.n.f87159c ? j$.time.temporal.a.NANOS : temporalQuery.queryFrom(this);
    }

    @Override // j$.time.temporal.l
    default Temporal f(Temporal temporal) {
        return temporal.a(toLocalDate().toEpochDay(), ChronoField.EPOCH_DAY).a(toLocalTime().toNanoOfDay(), ChronoField.NANO_OF_DAY);
    }

    default j getChronology() {
        return toLocalDate().getChronology();
    }

    @Override // j$.time.temporal.Temporal
    default ChronoLocalDateTime i(j$.time.temporal.l lVar) {
        return e.p(getChronology(), lVar.f(this));
    }

    ChronoLocalDate toLocalDate();

    LocalTime toLocalTime();

    default long u(ZoneOffset zoneOffset) {
        Objects.requireNonNull(zoneOffset, "offset");
        return ((toLocalDate().toEpochDay() * 86400) + ((long) toLocalTime().T())) - ((long) zoneOffset.getTotalSeconds());
    }

    @Override // java.lang.Comparable
    /* bridge */ /* synthetic */ default int compareTo(ChronoLocalDateTime<?> chronoLocalDateTime) {
        return compareTo((ChronoLocalDateTime) chronoLocalDateTime);
    }
}
