package j$.time;

import j$.time.format.DateTimeFormatterBuilder;
import j$.time.temporal.ChronoField;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalQuery;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements TemporalQuery, j$.time.temporal.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87039a;

    public /* synthetic */ e(int i2) {
        this.f87039a = i2;
    }

    @Override // j$.time.temporal.l
    public Temporal f(Temporal temporal) {
        ChronoField chronoField = ChronoField.DAY_OF_MONTH;
        return temporal.a(temporal.k(chronoField).f87166d, chronoField);
    }

    @Override // j$.time.temporal.TemporalQuery
    public Object queryFrom(TemporalAccessor temporalAccessor) {
        int i2 = this.f87039a;
        e eVar = j$.time.temporal.n.f87158a;
        switch (i2) {
            case 0:
                return LocalDate.C(temporalAccessor);
            case 1:
                return LocalDateTime.y(temporalAccessor);
            case 2:
                return LocalTime.y(temporalAccessor);
            case 3:
                return YearMonth.p(temporalAccessor);
            case 4:
                e eVar2 = DateTimeFormatterBuilder.f87048h;
                ZoneId zoneId = (ZoneId) temporalAccessor.d(eVar);
                if (zoneId == null || (zoneId instanceof ZoneOffset)) {
                    return null;
                }
                return zoneId;
            case 5:
            default:
                ChronoField chronoField = ChronoField.NANO_OF_DAY;
                if (temporalAccessor.h(chronoField)) {
                    return LocalTime.ofNanoOfDay(temporalAccessor.j(chronoField));
                }
                return null;
            case 6:
                return (ZoneId) temporalAccessor.d(eVar);
            case 7:
                return (j$.time.chrono.j) temporalAccessor.d(j$.time.temporal.n.b);
            case 8:
                return (j$.time.temporal.o) temporalAccessor.d(j$.time.temporal.n.f87159c);
            case 9:
                ChronoField chronoField2 = ChronoField.OFFSET_SECONDS;
                if (temporalAccessor.h(chronoField2)) {
                    return ZoneOffset.ofTotalSeconds(temporalAccessor.g(chronoField2));
                }
                return null;
            case 10:
                ZoneId zoneId2 = (ZoneId) temporalAccessor.d(eVar);
                return zoneId2 != null ? zoneId2 : (ZoneId) temporalAccessor.d(j$.time.temporal.n.f87160d);
            case 11:
                ChronoField chronoField3 = ChronoField.EPOCH_DAY;
                if (temporalAccessor.h(chronoField3)) {
                    return LocalDate.ofEpochDay(temporalAccessor.j(chronoField3));
                }
                return null;
        }
    }

    public String toString() {
        switch (this.f87039a) {
            case 6:
                return "ZoneId";
            case 7:
                return "Chronology";
            case 8:
                return "Precision";
            case 9:
                return "ZoneOffset";
            case 10:
                return "Zone";
            case 11:
                return "LocalDate";
            case 12:
                return "LocalTime";
            default:
                return super.toString();
        }
    }
}
