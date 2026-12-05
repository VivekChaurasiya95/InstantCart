package in.swiggy.android.dagger.generated;

import androidx.compose.foundation.contextmenu.i;
import androidx.compose.foundation.gestures.v;
import in.swiggy.android.compose.screen.host.GiftCardOrdersRoute;
import in.swiggy.android.compose.screen.host.InstamartDiscoveryLandingRoute;
import in.swiggy.android.compose.screen.host.InstamartPrintPreviewRoute;
import in.swiggy.android.compose.screen.host.InstamartPrintUploadRoute;
import in.swiggy.android.compose.screen.host.LandingCollectionRoute;
import in.swiggy.android.compose.screen.host.MenuRoute;
import in.swiggy.android.compose.screen.host.RatingRoute;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.screen.host.a8;
import in.swiggy.android.compose.screen.host.c2;
import in.swiggy.android.compose.screen.host.e2;
import in.swiggy.android.compose.screen.host.le;
import in.swiggy.android.compose.screen.host.m0;
import in.swiggy.android.mndutils.n;
import in.swiggy.android.widget.compact.item.compose.factory.j;
import kotlin.Unit;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39681a;
    public final /* synthetic */ c2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39682c;

    public /* synthetic */ b(c2 c2Var, Object obj, int i2) {
        this.f39681a = i2;
        this.b = c2Var;
        this.f39682c = obj;
    }

    @Override // in.swiggy.android.compose.screen.host.e2
    public final void a(org.jose4j.jwa.e eVar) {
        int i2 = this.f39681a;
        int i3 = 6;
        Object obj = this.f39682c;
        c2 c2Var = this.b;
        int i4 = 1;
        switch (i2) {
            case 0:
                n nVar = (n) obj;
                d dVar = new d(c2Var, nVar, 5);
                androidx.compose.runtime.internal.f fVar = new androidx.compose.runtime.internal.f(new i(17, c2Var, nVar), true, 1470062768);
                eVar.g(q.a(SearchRoute.class), new le(10), new le(11), new androidx.compose.runtime.internal.f(new i(13, dVar, fVar), true, -1381214695));
                break;
            case 1:
                d dVar2 = new d(c2Var, (com.google.net.cronet.okhttptransport.b) obj, 4);
                eVar.g(q.a(RatingRoute.class), new in.swiggy.android.perfkit.jankstats.i(25), new in.swiggy.android.perfkit.jankstats.i(26), new androidx.compose.runtime.internal.f(new in.swiggy.android.dogallery.ui.gallery.tab.a(dVar2, 6), true, -1762499877));
                break;
            case 2:
                final d dVar3 = new d(c2Var, (j) obj, i4);
                eVar.g(q.a(InstamartDiscoveryLandingRoute.class), new in.swiggy.android.fragments.j(28), new in.swiggy.android.fragments.j(29), new androidx.compose.runtime.internal.f(new kotlin.jvm.functions.c() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.b1
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        InstamartDiscoveryLandingRoute instamartDiscoveryLandingRoute = (InstamartDiscoveryLandingRoute) obj2;
                        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        instamartDiscoveryLandingRoute.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= (iIntValue & 8) == 0 ? ((androidx.compose.runtime.i0) mVar).g(instamartDiscoveryLandingRoute) : ((androidx.compose.runtime.i0) mVar).i(instamartDiscoveryLandingRoute) ? 4 : 2;
                        }
                        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                        if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                            boolean zG = i0Var.g(instamartDiscoveryLandingRoute.f33952c);
                            Object objU = i0Var.U();
                            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                                objU = dVar3.a(instamartDiscoveryLandingRoute);
                                i0Var.t0(objU);
                            }
                            in.swiggy.android.compose.screen.host.g2 g2Var = (in.swiggy.android.compose.screen.host.g2) objU;
                            androidx.compose.runtime.j.a(in.swiggy.android.compose.screen.host.h2.f34992a.a(g2Var.b), androidx.compose.runtime.internal.g.d(-1709436983, new o0(g2Var, 3), i0Var), i0Var, 56);
                        } else {
                            i0Var.c0();
                        }
                        return Unit.f87273a;
                    }
                }, true, -1421910903));
                break;
            case 3:
                d dVar4 = new d(c2Var, (in.swiggy.android.web.intentChooser.b) obj, 0);
                eVar.g(q.a(GiftCardOrdersRoute.class), new in.swiggy.android.commonsui.ui.arch.b(10), new in.swiggy.android.commonsui.ui.arch.b(11), new androidx.compose.runtime.internal.f(new v(dVar4, 11), true, 964707826));
                break;
            case 4:
                d dVar5 = new d(c2Var, (in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a) obj, 2);
                eVar.g(q.a(LandingCollectionRoute.class), new in.swiggy.android.commonsui.ui.arch.b(28), new in.swiggy.android.commonsui.ui.arch.b(29), new androidx.compose.runtime.internal.f(new m0(dVar5, 2), true, -97568640));
                break;
            case 5:
                d dVar6 = new d(c2Var, (com.airbnb.lottie.network.f) obj, 3);
                eVar.g(q.a(MenuRoute.class), new a8(28), new a8(29), new androidx.compose.runtime.internal.f(new m0(dVar6, 6), true, 287180196));
                break;
            case 6:
                d dVar7 = new d(c2Var, (in.swiggy.android.widget.horizontal.menu.item.compose.factory.a) obj, 7);
                eVar.g(q.a(InstamartPrintPreviewRoute.class), new in.swiggy.android.commonsui.ui.arch.b(14), new in.swiggy.android.commonsui.ui.arch.b(15), new androidx.compose.runtime.internal.f(new v(dVar7, 13), true, -1956676995));
                break;
            default:
                d dVar8 = new d(c2Var, (in.swiggy.android.widget.compact.item.v2.compose.factory.j) obj, i3);
                eVar.g(q.a(InstamartPrintUploadRoute.class), new in.swiggy.android.commonsui.ui.arch.b(12), new in.swiggy.android.commonsui.ui.arch.b(13), new androidx.compose.runtime.internal.f(new v(dVar8, 12), true, 1243272866));
                break;
        }
    }
}
