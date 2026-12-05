package in.swiggy.android.discovery.usecases;

import in.swiggy.android.tejas.feature.home.model.dynamicinfov2.StaggeredRefreshInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42954a;
    public final StaggeredRefreshInfo b;

    public q1(StaggeredRefreshInfo staggeredRefreshInfo, String str) {
        str.getClass();
        staggeredRefreshInfo.getClass();
        this.f42954a = str;
        this.b = staggeredRefreshInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return Intrinsics.e(this.f42954a, q1Var.f42954a) && Intrinsics.e(this.b, q1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f42954a.hashCode() * 31);
    }

    public final String toString() {
        return "StaggeredRefreshRequest(widgetId=" + this.f42954a + ", refreshInfo=" + this.b + ")";
    }
}
