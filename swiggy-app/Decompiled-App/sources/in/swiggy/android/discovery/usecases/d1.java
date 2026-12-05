package in.swiggy.android.discovery.usecases;

import in.swiggy.android.instamart_base.store.StoreType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d1 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42802a;
    public final /* synthetic */ h1 b;

    public /* synthetic */ d1(h1 h1Var, int i2) {
        this.f42802a = i2;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f42802a;
        h1 h1Var = this.b;
        switch (i2) {
            case 0:
                h1 h1Var2 = this.b;
                j0 j0Var = new j0(h1Var2, 1);
                com.google.android.exoplayer2.text.cea.i iVar = new com.google.android.exoplayer2.text.cea.i(h1Var2, 28);
                in.swiggy.android.analytics.interfaces.a aVar = h1Var2.f42835g;
                aVar.getClass();
                in.swiggy.android.overlays.trackCrouton.analytics.a aVar2 = new in.swiggy.android.overlays.trackCrouton.analytics.a(aVar, "Instamart");
                InstamartWrapperUseCase$trackCroutonViewModel$2$3 instamartWrapperUseCase$trackCroutonViewModel$2$3 = new InstamartWrapperUseCase$trackCroutonViewModel$2$3(1, h1Var2, h1.class, "onTrackCroutonClick", "onTrackCroutonClick(Lin/swiggy/android/overlays/trackCrouton/dataSource/TrackCrouton;)V", 0);
                dagger.a aVar3 = h1Var2.K;
                if (aVar3 == null) {
                    Intrinsics.l("croutonProvider");
                    throw null;
                }
                in.swiggy.android.overlays.trackCrouton.e eVar = new in.swiggy.android.overlays.trackCrouton.e(j0Var, iVar, aVar2, instamartWrapperUseCase$trackCroutonViewModel$2$3, false, (in.swiggy.android.croutonFramework.a) aVar3.get(), 112);
                dagger.a aVar4 = h1Var2.u;
                if (aVar4 != null) {
                    ((dagger.b) aVar4.get()).injectMembers(eVar);
                    return eVar;
                }
                Intrinsics.l("trackCroutonViewModelInjector");
                throw null;
            case 1:
                int i3 = 1;
                return new in.swiggy.android.imCart.crouton.f(h1Var.f42830a, in.swiggy.android.commonsui.utils.dls.i.c(h1Var.f42831c, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, null, false, 30), in.swiggy.android.commonsui.utils.dls.j.b(h1Var.b, false, null, null, false, false, 511), h1Var.o, h1Var.f42836h.f(StoreType.PRIMARY), h1Var.f42836h, h1Var.f42839k, h1Var.f42835g, h1Var.f42837i, h1Var.f42833e, h1Var.f42840l, h1Var.A, h1Var.E, new d1(h1Var, 2), new d1(h1Var, 3), new b0(h1Var, i3), new e1(h1Var, i3));
            case 2:
                in.swiggy.android.listingkit.interfaces.k kVar = h1Var.f42833e;
                in.swiggy.android.feature.search.n nVar = h1Var.E;
                in.swiggy.android.listingkit.interfaces.k.q(kVar, "deeplink", "swiggy://stores/instamart", null, nVar != null ? nVar.b.w3 : null, 4);
                return Unit.f87273a;
            default:
                in.swiggy.android.analytics.interfaces.a aVar5 = h1Var.f42835g;
                in.swiggy.android.analytics.gtm.c cVarT = aVar5.t("Instamart", "click-checkout-im-cart", "-", 9999);
                ((in.swiggy.android.swiggylynx.usecase.c) h1Var.p.get()).b();
                aVar5.d(cVarT);
                in.swiggy.android.listingkit.interfaces.k kVar2 = h1Var.f42833e;
                String strA = in.swiggy.android.instamart.deeplink.b.a(h1Var.o);
                in.swiggy.android.feature.search.n nVar2 = h1Var.E;
                in.swiggy.android.listingkit.interfaces.k.q(kVar2, "deeplink", strA, null, nVar2 != null ? nVar2.b.w3 : null, 4);
                return Unit.f87273a;
        }
    }
}
