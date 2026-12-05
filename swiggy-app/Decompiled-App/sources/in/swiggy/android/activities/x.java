package in.swiggy.android.activities;

import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesFragment;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29879a = 1;
    public final /* synthetic */ HomeActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29880c;

    public /* synthetic */ x(HomeActivity homeActivity, g gVar) {
        this.b = homeActivity;
        this.f29880c = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CTA ctaA;
        CTA ctaA2;
        CTA ctaA3;
        int i2 = this.f29879a;
        String link = null;
        Object obj = this.f29880c;
        HomeActivity homeActivity = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.mvvm.home.viewmodel.c0 c0Var = (in.swiggy.android.mvvm.home.viewmodel.c0) obj;
                int i3 = HomeActivity.r2;
                if (c0Var.T3() == BusinessLine.Events) {
                    LifecycleOwner lifecycleOwnerV = ((in.swiggy.android.mvvm.home.services.o) ((in.swiggy.android.mndutils.interfaces.t) homeActivity.u1().get())).v();
                    in.swiggy.android.discovery.interfaces.b bVar = lifecycleOwnerV instanceof in.swiggy.android.discovery.interfaces.b ? (in.swiggy.android.discovery.interfaces.b) lifecycleOwnerV : null;
                    if (bVar != null) {
                        return ((in.swiggy.android.dinersone.viewmodel.scenes.i) ((DineoutScenesFragment) bVar).u1()).T3();
                    }
                    return null;
                }
                BusinessLine businessLineT3 = c0Var.T3();
                int i4 = businessLineT3 == null ? -1 : in.swiggy.android.mvvm.home.viewmodel.b0.f57818a[businessLineT3.ordinal()];
                if (i4 == 1) {
                    return c0Var.U3();
                }
                if (i4 == 2) {
                    return c0Var.V3();
                }
                if (i4 == 3) {
                    return (in.swiggy.android.discovery.viewmodels.i) c0Var.a2.getF87262a();
                }
                if (i4 != 4) {
                    return i4 != 5 ? c0Var.U3() : (in.swiggy.android.discovery.viewmodels.i) c0Var.c2.getF87262a();
                }
                return (in.swiggy.android.discovery.viewmodels.i) c0Var.b2.getF87262a();
            default:
                g gVar = (g) obj;
                int i5 = HomeActivity.r2;
                homeActivity.v1().Q4().g();
                in.swiggy.android.commonapp_kit.feature.header.g gVar2 = (in.swiggy.android.commonapp_kit.feature.header.g) homeActivity.v1().Q4().f48923g.f87960a.getValue();
                if (gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.d) {
                    in.swiggy.android.tejas.feature.header.model.d dVar = ((in.swiggy.android.commonapp_kit.feature.header.d) gVar2).b;
                    if (dVar != null && (ctaA3 = dVar.a()) != null) {
                        link = ctaA3.getLink();
                    }
                } else if (gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.c) {
                    in.swiggy.android.tejas.feature.header.model.d dVar2 = ((in.swiggy.android.commonapp_kit.feature.header.c) gVar2).b;
                    if (dVar2 != null && (ctaA2 = dVar2.a()) != null) {
                        link = ctaA2.getLink();
                    }
                } else if ((gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.e) && (ctaA = ((in.swiggy.android.commonapp_kit.feature.header.e) gVar2).f31841a.a()) != null) {
                    link = ctaA.getLink();
                }
                if (link != null && link.length() != 0) {
                    ((in.swiggy.android.mvvm.home.services.o) ((in.swiggy.android.mndutils.interfaces.t) homeActivity.u1().get())).P(link);
                }
                gVar.invoke();
                return Unit.f87273a;
        }
    }

    public /* synthetic */ x(in.swiggy.android.mvvm.home.viewmodel.c0 c0Var, HomeActivity homeActivity) {
        this.f29880c = c0Var;
        this.b = homeActivity;
    }
}
