package kotlin.time;

/* JADX INFO: loaded from: classes8.dex */
public final class s implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f87593a;

    public static long b(long j2) {
        r.f87592a.getClass();
        long jB = r.b();
        DurationUnit durationUnit = DurationUnit.NANOSECONDS;
        durationUnit.getClass();
        return (1 | (j2 - 1)) == Long.MAX_VALUE ? f.l(m.d(j2)) : m.h(jB, j2, durationUnit);
    }

    @Override // kotlin.time.TimeMark
    public final long a() {
        return b(this.f87593a);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ int compareTo(Object obj) {
        return in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.j(this, (d) obj);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s) {
            return this.f87593a == ((s) obj).f87593a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f87593a);
    }

    @Override // kotlin.time.d
    public final long s(d dVar) {
        dVar.getClass();
        boolean z = dVar instanceof s;
        long j2 = this.f87593a;
        if (!z) {
            throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + ((Object) ("ValueTimeMark(reading=" + j2 + ')')) + " and " + dVar);
        }
        long j3 = ((s) dVar).f87593a;
        r.f87592a.getClass();
        DurationUnit durationUnit = DurationUnit.NANOSECONDS;
        durationUnit.getClass();
        if (((j3 - 1) | 1) != Long.MAX_VALUE) {
            return (1 | (j2 - 1)) == Long.MAX_VALUE ? m.d(j2) : m.h(j2, j3, durationUnit);
        }
        if (j2 != j3) {
            return f.l(m.d(j3));
        }
        f.b.getClass();
        return 0L;
    }

    public final String toString() {
        return "ValueTimeMark(reading=" + this.f87593a + ')';
    }
}
