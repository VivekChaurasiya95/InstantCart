package kotlin.time;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f87573a;
    public final AbstractDoubleTimeSource b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f87574c;

    public a(double d2, AbstractDoubleTimeSource abstractDoubleTimeSource, long j2, DefaultConstructorMarker defaultConstructorMarker) {
        abstractDoubleTimeSource.getClass();
        this.f87573a = d2;
        this.b = abstractDoubleTimeSource;
        this.f87574c = j2;
    }

    @Override // kotlin.time.TimeMark
    public final long a() {
        com.google.android.play.core.appupdate.b.I0(this.b.b() - this.f87573a, null);
        throw null;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ int compareTo(Object obj) {
        return in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.j(this, (d) obj);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        if (!this.b.equals(((a) obj).b)) {
            return false;
        }
        s((d) obj);
        f.b.getClass();
        return f.d(0L, 0L);
    }

    public final int hashCode() {
        com.google.android.play.core.appupdate.b.I0(this.f87573a, null);
        throw null;
    }

    @Override // kotlin.time.d
    public final long s(d dVar) {
        dVar.getClass();
        if (dVar instanceof a) {
            a aVar = (a) dVar;
            long j2 = aVar.f87574c;
            if (this.b.equals(aVar.b)) {
                long j3 = this.f87574c;
                if (f.d(j3, j2) && f.h(j3)) {
                    f.b.getClass();
                    return 0L;
                }
                f.j(j3, f.l(j2));
                com.google.android.play.core.appupdate.b.I0(this.f87573a - aVar.f87573a, null);
                throw null;
            }
        }
        retrofit2.b.b("Subtracting or comparing time marks from different time sources is not possible: ", this, " and ", dVar);
        return 0L;
    }

    public final String toString() {
        throw null;
    }
}
