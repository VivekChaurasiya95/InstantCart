package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IMProductWithAnalytics f57267a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f57268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f57269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f57270e;

    public f2(IMProductWithAnalytics iMProductWithAnalytics, Boolean bool, String str, ArrayList arrayList, HashMap map) {
        this.f57267a = iMProductWithAnalytics;
        this.b = str;
        this.f57268c = bool;
        this.f57269d = arrayList;
        this.f57270e = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2)) {
            return false;
        }
        f2 f2Var = (f2) obj;
        return this.f57267a.equals(f2Var.f57267a) && Intrinsics.e(this.b, f2Var.b) && this.f57268c.equals(f2Var.f57268c) && Intrinsics.e(this.f57269d, f2Var.f57269d) && this.f57270e.equals(f2Var.f57270e);
    }

    public final int hashCode() {
        int iHashCode = this.f57267a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (this.f57268c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        ArrayList arrayList = this.f57269d;
        return this.f57270e.hashCode() + ((iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "OpenImMultiVariantSelection(product=" + this.f57267a + ", preferredSpinId=" + this.b + ", showCrossSell=" + this.f57268c + ", parentData=" + this.f57269d + ", parentWidgetData=" + this.f57270e + ")";
    }
}
