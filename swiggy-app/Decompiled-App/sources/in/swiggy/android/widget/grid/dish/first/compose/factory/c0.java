package in.swiggy.android.widget.grid.dish.first.compose.factory;

import in.swiggy.android.tejas.commons.oldapi.models.menu.CombinationalPricingModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CombinationalPricingModel f71927a;

    public c0(CombinationalPricingModel combinationalPricingModel) {
        this.f71927a = combinationalPricingModel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c0) && Intrinsics.e(this.f71927a, ((c0) obj).f71927a);
    }

    public final int hashCode() {
        CombinationalPricingModel combinationalPricingModel = this.f71927a;
        if (combinationalPricingModel == null) {
            return 0;
        }
        return combinationalPricingModel.hashCode();
    }

    public final String toString() {
        return "SelectedPricing(model=" + this.f71927a + ")";
    }
}
