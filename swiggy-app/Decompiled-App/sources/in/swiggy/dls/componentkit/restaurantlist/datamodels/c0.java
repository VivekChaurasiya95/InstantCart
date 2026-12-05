package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81855a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.rxcards.viewmodels.m f81856c;

    public c0(String str, Function0 function0, in.swiggy.android.widget.rxcards.viewmodels.m mVar) {
        this.f81855a = str;
        this.b = function0;
        this.f81856c = mVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            return Intrinsics.e(this.f81855a, c0Var.f81855a) && this.b.equals(c0Var.b) && this.f81856c == c0Var.f81856c;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f81855a;
        return this.f81856c.hashCode() + androidx.activity.a.e(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
    }

    public final String toString() {
        return "RestaurantListMoreOutletsInfo(title=" + this.f81855a + ", moreOutletsClickListener=" + this.b + ", componentAccessibilityInfo=" + this.f81856c + ")";
    }
}
