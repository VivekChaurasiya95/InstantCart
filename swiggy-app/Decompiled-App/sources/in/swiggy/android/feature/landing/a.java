package in.swiggy.android.feature.landing;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f49240a;
    public final IFeatureFlags b;

    public a(in.swiggy.android.repositories.interfaces.a aVar, IFeatureFlags iFeatureFlags) {
        aVar.getClass();
        iFeatureFlags.getClass();
        this.f49240a = aVar;
        this.b = iFeatureFlags;
    }

    public final String a(in.swiggy.android.repositories.cart.interfaces.cart.a aVar, Double d2, MovComputationType movComputationType, boolean z) {
        movComputationType.getClass();
        if (z || !in.swiggy.android.restaurantlistingpage.repeatitems.e.I(aVar, d2, movComputationType)) {
            return null;
        }
        in.swiggy.android.restaurantlistingpage.repeatitems.e.f62872e = true;
        return in.swiggy.android.restaurantlistingpage.repeatitems.e.n(this.f49240a, this.b);
    }
}
