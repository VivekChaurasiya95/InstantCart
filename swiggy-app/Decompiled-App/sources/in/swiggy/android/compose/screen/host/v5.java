package in.swiggy.android.compose.screen.host;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class v5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f35778a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f35779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f35780d;

    public v5(MenuRoute menuRoute, ICartServiceProvider iCartServiceProvider) {
        menuRoute.getClass();
        iCartServiceProvider.getClass();
        this.f35778a = iCartServiceProvider;
        String strD = s0.D(menuRoute);
        this.b = strD == null ? "" : strD;
        this.f35779c = CollectionsKt.E0(menuRoute.x);
    }

    public v5(i3 i3Var, in.swiggy.android.commons.utils.contextservice.c cVar, dagger.a aVar, IFeatureFlags iFeatureFlags) {
        i3Var.getClass();
        cVar.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        this.f35778a = i3Var;
        this.b = cVar;
        this.f35779c = aVar;
        this.f35780d = iFeatureFlags;
    }
}
