package in.swiggy.dls.do_component_kit.offerwidget.model;

import defpackage.w;
import in.swiggy.dls.common_component_kit.model.t;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f83032a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f83033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f83034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f83035e;

    public l(t tVar, long j2, boolean z, boolean z2, c cVar) {
        this.f83032a = tVar;
        this.b = j2;
        this.f83033c = z;
        this.f83034d = z2;
        this.f83035e = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f83032a.equals(lVar.f83032a) && this.b == lVar.b && this.f83033c == lVar.f83033c && this.f83034d == lVar.f83034d && this.f83035e.equals(lVar.f83035e);
    }

    public final int hashCode() {
        return this.f83035e.hashCode() + w.c(w.c(androidx.camera.camera2.internal.l.c(this.f83032a.hashCode() * 31, 31, this.b), 31, this.f83033c), 31, this.f83034d);
    }

    public final String toString() {
        return "TimerState(timer=" + this.f83032a + ", remaining=" + this.b + ", isTimerEnabled=" + this.f83033c + ", isExpired=" + this.f83034d + ", offerCallout=" + this.f83035e + ")";
    }
}
