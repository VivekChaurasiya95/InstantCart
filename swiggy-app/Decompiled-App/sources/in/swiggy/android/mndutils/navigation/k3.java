package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k3 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IMProductWithAnalytics f57314a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f57315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f57316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f57317e;

    public k3(IMProductWithAnalytics iMProductWithAnalytics, ArrayList arrayList, HashMap map, List list, boolean z) {
        list.getClass();
        this.f57314a = iMProductWithAnalytics;
        this.b = arrayList;
        this.f57315c = map;
        this.f57316d = list;
        this.f57317e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k3)) {
            return false;
        }
        k3 k3Var = (k3) obj;
        return this.f57314a.equals(k3Var.f57314a) && Intrinsics.e(this.b, k3Var.b) && Intrinsics.e(this.f57315c, k3Var.f57315c) && Intrinsics.e(this.f57316d, k3Var.f57316d) && this.f57317e == k3Var.f57317e;
    }

    public final int hashCode() {
        int iHashCode = this.f57314a.hashCode() * 31;
        ArrayList arrayList = this.b;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        HashMap map = this.f57315c;
        return Boolean.hashCode(this.f57317e) + androidx.camera.camera2.internal.l.d((iHashCode2 + (map != null ? map.hashCode() : 0)) * 31, 31, this.f57316d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShowIMPdpV2(item=");
        sb.append(this.f57314a);
        sb.append(", parentData=");
        sb.append(this.b);
        sb.append(", parentWidgetData=");
        sb.append(this.f57315c);
        sb.append(", sharedViews=");
        sb.append(this.f57316d);
        sb.append(", openInFullScreen=");
        return defpackage.w.q(sb, this.f57317e, ")");
    }
}
