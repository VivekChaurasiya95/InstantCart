package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalField;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c implements ChronoLocalDate, Temporal, j$.time.temporal.l, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    public static ChronoLocalDate p(j jVar, Temporal temporal) {
        ChronoLocalDate chronoLocalDate = (ChronoLocalDate) temporal;
        if (jVar.equals(chronoLocalDate.getChronology())) {
            return chronoLocalDate;
        }
        j$.time.g.e("Chronology mismatch, expected: ", jVar.getId(), chronoLocalDate.getChronology().getId());
        return null;
    }

    public abstract ChronoLocalDate C(long j2);

    public abstract ChronoLocalDate H(long j2);

    public abstract ChronoLocalDate N(long j2);

    @Override // j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public /* bridge */ /* synthetic */ Temporal a(long j2, TemporalField temporalField) {
        return a(j2, temporalField);
    }

    @Override // j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public ChronoLocalDate b(long j2, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return super.b(j2, oVar);
        }
        switch (b.f86989a[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                return C(j2);
            case 2:
                return C(Math.multiplyExact(j2, 7L));
            case 3:
                return H(j2);
            case 4:
                return N(j2);
            case 5:
                return N(Math.multiplyExact(j2, 10L));
            case 6:
                return N(Math.multiplyExact(j2, 100L));
            case 7:
                return N(Math.multiplyExact(j2, 1000L));
            case 8:
                ChronoField chronoField = ChronoField.ERA;
                return a(Math.addExact(j(chronoField), j2), (TemporalField) chronoField);
            default:
                j$.time.g.d("Unsupported unit: ", oVar);
                return null;
        }
    }

    @Override // j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public /* bridge */ /* synthetic */ Temporal c(long j2, j$.time.temporal.o oVar) {
        return c(j2, oVar);
    }

    @Override // j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ Temporal i(LocalDate localDate) {
        return i(localDate);
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ChronoLocalDate) && compareTo((ChronoLocalDate) obj) == 0;
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public int hashCode() {
        long epochDay = toEpochDay();
        return getChronology().hashCode() ^ ((int) (epochDay ^ (epochDay >>> 32)));
    }

    @Override // j$.time.chrono.ChronoLocalDate, j$.time.temporal.Temporal
    public final long l(Temporal temporal, j$.time.temporal.o oVar) {
        Objects.requireNonNull(temporal, "endExclusive");
        ChronoLocalDate chronoLocalDateD = getChronology().D(temporal);
        if (!(oVar instanceof j$.time.temporal.a)) {
            Objects.requireNonNull(oVar, "unit");
            return oVar.p(this, chronoLocalDateD);
        }
        switch (b.f86989a[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                return chronoLocalDateD.toEpochDay() - toEpochDay();
            case 2:
                return (chronoLocalDateD.toEpochDay() - toEpochDay()) / 7;
            case 3:
                return y(chronoLocalDateD);
            case 4:
                return y(chronoLocalDateD) / 12;
            case 5:
                return y(chronoLocalDateD) / 120;
            case 6:
                return y(chronoLocalDateD) / 1200;
            case 7:
                return y(chronoLocalDateD) / 12000;
            case 8:
                ChronoField chronoField = ChronoField.ERA;
                return chronoLocalDateD.j(chronoField) - j(chronoField);
            default:
                j$.time.g.d("Unsupported unit: ", oVar);
                return 0L;
        }
    }

    @Override // j$.time.chrono.ChronoLocalDate
    public final String toString() {
        long j2 = j(ChronoField.YEAR_OF_ERA);
        long j3 = j(ChronoField.MONTH_OF_YEAR);
        long j4 = j(ChronoField.DAY_OF_MONTH);
        StringBuilder sb = new StringBuilder(30);
        sb.append(getChronology().toString());
        sb.append(" ");
        sb.append(G());
        sb.append(" ");
        sb.append(j2);
        sb.append(j3 < 10 ? "-0" : "-");
        sb.append(j3);
        sb.append(j4 < 10 ? "-0" : "-");
        sb.append(j4);
        return sb.toString();
    }

    public final long y(ChronoLocalDate chronoLocalDate) {
        if (getChronology().w(ChronoField.MONTH_OF_YEAR).f87166d != 12) {
            throw new IllegalStateException("ChronoLocalDateImpl only supports Chronologies with 12 months per year");
        }
        ChronoField chronoField = ChronoField.PROLEPTIC_MONTH;
        long j2 = j(chronoField) * 32;
        ChronoField chronoField2 = ChronoField.DAY_OF_MONTH;
        return (((chronoLocalDate.j(chronoField) * 32) + ((long) chronoLocalDate.g(chronoField2))) - (j2 + ((long) g(chronoField2)))) / 32;
    }
}
