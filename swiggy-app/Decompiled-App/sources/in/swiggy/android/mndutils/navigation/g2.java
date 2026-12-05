package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IMProductWithAnalytics f57282a;
    public final Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f57283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f57284d;

    public g2(IMProductWithAnalytics iMProductWithAnalytics, Boolean bool, ArrayList arrayList, HashMap map) {
        this.f57282a = iMProductWithAnalytics;
        this.b = bool;
        this.f57283c = arrayList;
        this.f57284d = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g2)) {
            return false;
        }
        g2 g2Var = (g2) obj;
        return this.f57282a.equals(g2Var.f57282a) && this.b.equals(g2Var.b) && Intrinsics.e(this.f57283c, g2Var.f57283c) && this.f57284d.equals(g2Var.f57284d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f57282a.hashCode() * 31)) * 31;
        ArrayList arrayList = this.f57283c;
        return this.f57284d.hashCode() + ((iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31);
    }

    public final String toString() {
        return "OpenImVariantSelection(product=" + this.f57282a + ", showCrossSell=" + this.b + ", parentData=" + this.f57283c + ", parentWidgetData=" + this.f57284d + ")";
    }
}
