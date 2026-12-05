package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class z3 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IMProductWithAnalytics f57438a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f57439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f57440d;

    public z3(IMProductWithAnalytics iMProductWithAnalytics, ArrayList arrayList, HashMap map, List list) {
        list.getClass();
        this.f57438a = iMProductWithAnalytics;
        this.b = arrayList;
        this.f57439c = map;
        this.f57440d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3)) {
            return false;
        }
        z3 z3Var = (z3) obj;
        return this.f57438a.equals(z3Var.f57438a) && Intrinsics.e(this.b, z3Var.b) && Intrinsics.e(this.f57439c, z3Var.f57439c) && Intrinsics.e(this.f57440d, z3Var.f57440d);
    }

    public final int hashCode() {
        int iHashCode = this.f57438a.hashCode() * 31;
        ArrayList arrayList = this.b;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        HashMap map = this.f57439c;
        return this.f57440d.hashCode() + ((iHashCode2 + (map != null ? map.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ShowQuickOverlayActivity(product=" + this.f57438a + ", parentData=" + this.b + ", parentWidgetData=" + this.f57439c + ", sharedViews=" + this.f57440d + ")";
    }
}
