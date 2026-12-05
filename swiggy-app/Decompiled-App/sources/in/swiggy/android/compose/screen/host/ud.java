package in.swiggy.android.compose.screen.host;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class ud {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f35722a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f35723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f35724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f35725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f35726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f35727g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f35728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f35729i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f35730j;

    public ud(in.swiggy.android.dagger.w1 w1Var, in.swiggy.android.dagger.j1 j1Var, RatingRoute ratingRoute, ComposeHostRoute composeHostRoute) {
        this.f35723c = w1Var;
        this.f35722a = ratingRoute;
        this.b = composeHostRoute;
        int i2 = 21;
        this.f35724d = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var, j1Var, this, 1, i2));
        this.f35725e = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var, j1Var, this, 2, i2));
        this.f35726f = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var, j1Var, this, 3, i2));
        this.f35727g = dagger.internal.c.a(new in.swiggy.android.imOverlay.multivariant.viewmodel.f(w1Var.t, w1Var.r, w1Var.N, w1Var.f40459d, w1Var.E7, w1Var.L7, w1Var.o, w1Var.K7, in.swiggy.android.dagger.k0.p(w1Var.r, w1Var.f40467l)));
        int i3 = 21;
        this.f35728h = new in.swiggy.android.dagger.o0(w1Var, j1Var, this, 0, i3);
        this.f35729i = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var, j1Var, this, 4, i3));
        this.f35730j = dagger.internal.b.b(new in.swiggy.android.dagger.o0(w1Var, j1Var, this, 5, i3));
    }

    public ud(in.swiggy.android.mvvm.services.k kVar, ICartServiceProvider iCartServiceProvider, in.swiggy.android.cartkit.interfaces.a aVar, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.widget.restaurant.commons.services.i iVar, in.swiggy.android.discovery.reorder.p pVar, io.reactivex.internal.disposables.a aVar3, in.swiggy.android.widget.compose.kit.b2 b2Var, dagger.a aVar4, in.swiggy.android.dagger.p9 p9Var) {
        kVar.getClass();
        iCartServiceProvider.getClass();
        aVar.getClass();
        aVar2.getClass();
        iVar.getClass();
        pVar.getClass();
        aVar3.getClass();
        b2Var.getClass();
        aVar4.getClass();
        p9Var.getClass();
        this.f35727g = kVar;
        this.b = iCartServiceProvider;
        this.f35723c = aVar;
        this.f35724d = aVar2;
        this.f35725e = iVar;
        this.f35726f = pVar;
        this.f35728h = aVar3;
        this.f35729i = b2Var;
        this.f35722a = aVar4;
        this.f35730j = p9Var;
    }

    public ud(dagger.a aVar, dagger.a aVar2, dagger.a aVar3, IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.listingkit.interfaces.k kVar2, dagger.a aVar4, in.swiggy.android.cappingsdk.b bVar, in.swiggy.android.commonsui.utils.dls.j jVar) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        iFeatureFlags.getClass();
        cVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        aVar4.getClass();
        bVar.getClass();
        jVar.getClass();
        this.f35722a = aVar;
        this.b = aVar2;
        this.f35723c = aVar3;
        this.f35725e = iFeatureFlags;
        this.f35726f = cVar;
        this.f35727g = kVar;
        this.f35728h = kVar2;
        this.f35724d = aVar4;
        this.f35729i = bVar;
        this.f35730j = jVar;
    }
}
