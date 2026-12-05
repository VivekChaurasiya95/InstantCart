package in.swiggy.android.food.utils;

import defpackage.w;
import in.swiggy.android.food.pageviewmodels.t;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f51101a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f51102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f51103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f51104e;

    public l(int i2, int i3, Integer num, t tVar, t tVar2) {
        this.f51101a = i2;
        this.b = i3;
        this.f51102c = num;
        this.f51103d = tVar;
        this.f51104e = tVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            return this.f51101a == lVar.f51101a && this.b == lVar.b && this.f51102c.equals(lVar.f51102c) && this.f51103d == lVar.f51103d && this.f51104e == lVar.f51104e;
        }
        return false;
    }

    public final int hashCode() {
        return this.f51104e.hashCode() + ((this.f51103d.hashCode() + com.swiggy.gandalf.widgets.v2.h.d(this.f51102c, androidx.camera.camera2.internal.l.b(this.b, androidx.camera.camera2.internal.l.b(0, Integer.hashCode(this.f51101a) * 31, 31), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("SmoothScrollToOffsetRequest(targetOffsetPx=", ", durationMs=0, token=", this.f51101a, this.b, ", initialOffsetPx=");
        sbU.append(this.f51102c);
        sbU.append(", onTargetAlreadyReached=");
        sbU.append(this.f51103d);
        sbU.append(", onScrollComplete=");
        sbU.append(this.f51104e);
        sbU.append(")");
        return sbU.toString();
    }
}
