package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ProductCardWidgetDataModel f57240a;
    public final List b;

    public c2(ProductCardWidgetDataModel productCardWidgetDataModel, List list) {
        list.getClass();
        this.f57240a = productCardWidgetDataModel;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c2)) {
            return false;
        }
        c2 c2Var = (c2) obj;
        return this.f57240a.equals(c2Var.f57240a) && Intrinsics.e(this.b, c2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f57240a.hashCode() * 31);
    }

    public final String toString() {
        return "OpenGiftingPdp(product=" + this.f57240a + ", sharedViews=" + this.b + ")";
    }
}
