package j$.time.temporal;

import j$.time.Duration;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public enum h implements o {
    WEEK_BASED_YEARS("WeekBasedYears"),
    QUARTER_YEARS("QuarterYears");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f87149a;

    static {
        Duration.ofSeconds(31556952L);
        Duration.ofSeconds(7889238L);
    }

    h(String str) {
        this.f87149a = str;
    }

    @Override // j$.time.temporal.o
    public final long p(Temporal temporal, Temporal temporal2) {
        if (temporal.getClass() != temporal2.getClass()) {
            return temporal.l(temporal2, this);
        }
        int i2 = b.f87147a[ordinal()];
        if (i2 == 1) {
            g gVar = i.f87151c;
            return Math.subtractExact(temporal2.j(gVar), temporal.j(gVar));
        }
        if (i2 == 2) {
            return temporal.l(temporal2, a.MONTHS) / 3;
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f87149a;
    }

    @Override // j$.time.temporal.o
    public final Temporal y(Temporal temporal, long j2) {
        int i2 = b.f87147a[ordinal()];
        if (i2 == 1) {
            g gVar = i.f87151c;
            return temporal.a(Math.addExact(temporal.g(gVar), j2), gVar);
        }
        if (i2 == 2) {
            return temporal.b(j2 / 4, a.YEARS).b((j2 % 4) * 3, a.MONTHS);
        }
        throw new IllegalStateException("Unreachable");
    }
}
