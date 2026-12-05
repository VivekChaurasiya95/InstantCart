package j$.time.chrono;

import j$.time.LocalTime;
import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAmount;
import j$.time.temporal.TemporalField;
import j$.time.temporal.TemporalQuery;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public interface ChronoLocalDate extends Temporal, j$.time.temporal.l, Comparable<ChronoLocalDate> {
    default k G() {
        return getChronology().z(g(ChronoField.ERA));
    }

    default ChronoLocalDate J(TemporalAmount temporalAmount) {
        return c.p(getChronology(), temporalAmount.p(this));
    }

    default int M() {
        return v() ? 366 : 365;
    }

    @Override // j$.time.temporal.Temporal
    default ChronoLocalDate a(long j2, TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            throw new j$.time.temporal.p(j$.time.b.a("Unsupported field: ", temporalField));
        }
        return c.p(getChronology(), temporalField.N(this, j2));
    }

    default ChronoLocalDateTime<?> atTime(LocalTime localTime) {
        return new e(this, localTime);
    }

    @Override // j$.time.temporal.Temporal
    default ChronoLocalDate b(long j2, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return c.p(getChronology(), oVar.y(this, j2));
        }
        j$.time.g.d("Unsupported unit: ", oVar);
        return null;
    }

    @Override // j$.time.temporal.Temporal
    default ChronoLocalDate c(long j2, j$.time.temporal.o oVar) {
        return c.p(getChronology(), super.c(j2, oVar));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.lang.Comparable
    default int compareTo(ChronoLocalDate chronoLocalDate) {
        int iCompare = Long.compare(toEpochDay(), chronoLocalDate.toEpochDay());
        if (iCompare != 0) {
            return iCompare;
        }
        return ((a) getChronology()).getId().compareTo(chronoLocalDate.getChronology().getId());
    }

    @Override // j$.time.temporal.TemporalAccessor
    default Object d(TemporalQuery temporalQuery) {
        if (temporalQuery == j$.time.temporal.n.f87158a || temporalQuery == j$.time.temporal.n.f87161e || temporalQuery == j$.time.temporal.n.f87160d || temporalQuery == j$.time.temporal.n.f87163g) {
            return null;
        }
        if (temporalQuery == j$.time.temporal.n.b) {
            return getChronology();
        }
        return temporalQuery == j$.time.temporal.n.f87159c ? j$.time.temporal.a.DAYS : temporalQuery.queryFrom(this);
    }

    boolean equals(Object obj);

    @Override // j$.time.temporal.l
    default Temporal f(Temporal temporal) {
        return temporal.a(toEpochDay(), ChronoField.EPOCH_DAY);
    }

    j getChronology();

    @Override // j$.time.temporal.TemporalAccessor
    default boolean h(TemporalField temporalField) {
        if (temporalField instanceof ChronoField) {
            return ((ChronoField) temporalField).isDateBased();
        }
        return temporalField != null && temporalField.p(this);
    }

    int hashCode();

    @Override // j$.time.temporal.Temporal
    default ChronoLocalDate i(j$.time.temporal.l lVar) {
        return c.p(getChronology(), lVar.f(this));
    }

    @Override // j$.time.temporal.Temporal
    long l(Temporal temporal, j$.time.temporal.o oVar);

    default long toEpochDay() {
        return j(ChronoField.EPOCH_DAY);
    }

    String toString();

    default boolean v() {
        return getChronology().O(j(ChronoField.YEAR));
    }
}
