package in.swiggy.android.widget.grid.dish.first.compose.factory;

import in.swiggy.android.tejas.commons.oldapi.models.menu.CombinationalPricingModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CombinationalPricingModel f71950a;

    public g0(CombinationalPricingModel combinationalPricingModel) {
        this.f71950a = combinationalPricingModel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g0) && Intrinsics.e(this.f71950a, ((g0) obj).f71950a);
    }

    public final int hashCode() {
        CombinationalPricingModel combinationalPricingModel = this.f71950a;
        if (combinationalPricingModel == null) {
            return 0;
        }
        return combinationalPricingModel.hashCode();
    }

    public final String toString() {
        return "CustomizedPricing(pricing=" + this.f71950a + ")";
    }
}
