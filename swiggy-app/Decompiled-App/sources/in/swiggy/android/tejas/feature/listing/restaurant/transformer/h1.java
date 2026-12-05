package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.rng.growth.offersfoodbusiness.v1.LoyaltyDiscoverPresentationInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h1 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c swiggyOeInfoTransformer;

    public h1(i1 i1Var) {
        this.swiggyOeInfoTransformer = i1Var;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfo = (LoyaltyDiscoverPresentationInfo) obj;
        loyaltyDiscoverPresentationInfo.getClass();
        SwiggyOneInfo swiggyOneInfo = (SwiggyOneInfo) this.swiggyOeInfoTransformer.transform(loyaltyDiscoverPresentationInfo);
        if (swiggyOneInfo != null) {
            return new in.swiggy.android.tejas.feature.menu.swiggyone.a(swiggyOneInfo);
        }
        return null;
    }
}
