package j$.time.temporal;

import j$.time.DateTimeException;
import j$.time.format.b0;
import j$.time.format.c0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public enum j implements TemporalField {
    JULIAN_DAY("JulianDay", 2440588),
    MODIFIED_JULIAN_DAY("ModifiedJulianDay", 40587),
    RATA_DIE("RataDie", 719163);

    private static final long serialVersionUID = -7501623920830201812L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient String f87154a;
    public final transient q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient long f87155c;

    static {
        a aVar = a.NANOS;
    }

    j(String str, long j2) {
        this.f87154a = str;
        this.b = q.f((-365243219162L) + j2, 365241780471L + j2);
        this.f87155c = j2;
    }

    @Override // j$.time.temporal.TemporalField
    public final TemporalAccessor C(Map map, b0 b0Var, c0 c0Var) {
        long jLongValue = ((Long) map.remove(this)).longValue();
        j$.time.chrono.j jVarO = j$.time.chrono.j.o(b0Var);
        c0 c0Var2 = c0.LENIENT;
        long j2 = this.f87155c;
        if (c0Var == c0Var2) {
            return jVarO.n(Math.subtractExact(jLongValue, j2));
        }
        this.b.b(jLongValue, this);
        return jVarO.n(jLongValue - j2);
    }

    @Override // j$.time.temporal.TemporalField
    public final long H(TemporalAccessor temporalAccessor) {
        return temporalAccessor.j(ChronoField.EPOCH_DAY) + this.f87155c;
    }

    @Override // j$.time.temporal.TemporalField
    public final Temporal N(Temporal temporal, long j2) {
        if (this.b.e(j2)) {
            return temporal.a(Math.subtractExact(j2, this.f87155c), ChronoField.EPOCH_DAY);
        }
        throw new DateTimeException("Invalid value: " + this.f87154a + " " + j2);
    }

    @Override // j$.time.temporal.TemporalField
    public final boolean isDateBased() {
        return true;
    }

    @Override // j$.time.temporal.TemporalField
    public final boolean p(TemporalAccessor temporalAccessor) {
        return temporalAccessor.h(ChronoField.EPOCH_DAY);
    }

    @Override // j$.time.temporal.TemporalField
    public final q range() {
        return this.b;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f87154a;
    }

    @Override // j$.time.temporal.TemporalField
    public final q y(TemporalAccessor temporalAccessor) {
        if (temporalAccessor.h(ChronoField.EPOCH_DAY)) {
            return this.b;
        }
        j$.time.g.i("Unsupported field: ", this);
        return null;
    }
}
