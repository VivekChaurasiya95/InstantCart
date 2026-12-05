package in.swiggy.dls.do_component_kit.view.recyclerview;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f83280a;
    public final long b;

    public a(long j2, long j3) {
        this.f83280a = j2;
        this.b = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f83280a == aVar.f83280a && this.b == aVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.f83280a) * 31);
    }

    public final String toString() {
        return w.i(this.b, ")", w.s(this.f83280a, "AutoScrollConfig(intervalMillis=", ", resetDurationMillis="));
    }
}
