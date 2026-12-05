package in.swiggy.android.mxn.instamart.model;

import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IMProductWithAnalytics f59887a;
    public final Map b;

    public b(IMProductWithAnalytics iMProductWithAnalytics, Map map) {
        iMProductWithAnalytics.getClass();
        this.f59887a = iMProductWithAnalytics;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f59887a, bVar.f59887a) && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f59887a.hashCode() * 31);
    }

    public final String toString() {
        return "ShoppingListSelectionItemModel(product=" + this.f59887a + ", spinIdToQuantity=" + this.b + ")";
    }
}
