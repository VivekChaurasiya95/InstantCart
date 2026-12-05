package in.swiggy.android.discovery.splitpage;

import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.usecases.q0;
import in.swiggy.android.feature.landing.viewmodel.a0;
import in.swiggy.android.imPdp.viewmodels.l0;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import java.util.Set;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42585a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f42586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f42587d;

    public /* synthetic */ p(dagger.internal.e eVar, dagger.internal.e eVar2, dagger.internal.e eVar3, int i2) {
        this.f42585a = i2;
        this.b = eVar;
        this.f42586c = eVar2;
        this.f42587d = eVar3;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f42585a;
        dagger.internal.e eVar = this.f42587d;
        dagger.internal.e eVar2 = this.f42586c;
        dagger.internal.e eVar3 = this.b;
        switch (i2) {
            case 0:
                o oVar = (o) obj;
                oVar.f42580i = (in.swiggy.android.commons.utils.contextservice.c) eVar3.get();
                oVar.f42581j = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                oVar.f42582k = (in.swiggy.android.mvvm.services.k) eVar.get();
                break;
            case 1:
                ((q0) obj).f42948e = (dagger.b) eVar3.get();
                break;
            case 2:
                in.swiggy.android.dish.pdp.views.b bVar = (in.swiggy.android.dish.pdp.views.b) obj;
                bVar.r = (in.swiggy.android.cartkit.interfaces.a) eVar3.get();
                bVar.s = (ICartServiceProvider) eVar2.get();
                bVar.t = (in.swiggy.android.differentialapps.b) eVar.get();
                break;
            case 3:
                in.swiggy.android.dochatbot.viewmodels.g gVar = (in.swiggy.android.dochatbot.viewmodels.g) obj;
                gVar.f45642c = (in.swiggy.android.analytics.newrelic.b) eVar3.get();
                gVar.f45645f = (in.swiggy.android.commons.utils.contextservice.c) eVar2.get();
                gVar.f45646g = (in.swiggy.android.mvvm.services.k) eVar.get();
                break;
            case 4:
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.j jVar = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.j) obj;
                jVar.b = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                jVar.f45760c = (in.swiggy.android.analytics.newrelic.b) eVar2.get();
                jVar.f45805h = (in.swiggy.android.discovery.services.b) eVar.get();
                break;
            case 5:
                in.swiggy.android.dodineoutwidgets.viewmodels.events.c cVar = (in.swiggy.android.dodineoutwidgets.viewmodels.events.c) obj;
                cVar.f46741c = dagger.internal.b.a(eVar3);
                cVar.f46742d = dagger.internal.b.a(eVar2);
                cVar.f46743e = dagger.internal.b.a(eVar);
                break;
            case 6:
                a0 a0Var = (a0) obj;
                a0Var.f49354c = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                a0Var.f49355d = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
                break;
            case 7:
                in.swiggy.android.feature.menuv2.viewmodel.k kVar = (in.swiggy.android.feature.menuv2.viewmodel.k) obj;
                kVar.f49601f = (in.swiggy.android.mvvm.services.k) eVar3.get();
                kVar.f49603h = (in.swiggy.android.commons.utils.contextservice.c) eVar2.get();
                kVar.f49602g = (in.swiggy.android.listingkit.handlers.a) eVar.get();
                break;
            case 8:
                in.swiggy.android.feature.print.viewmodels.h hVar = (in.swiggy.android.feature.print.viewmodels.h) obj;
                hVar.f49806i = (in.swiggy.android.feature.print.b) eVar3.get();
                hVar.f49807j = (in.swiggy.android.feature.print.c) eVar.get();
                break;
            case 9:
                in.swiggy.android.feature.scenes.viewmodel.b bVar2 = (in.swiggy.android.feature.scenes.viewmodel.b) obj;
                bVar2.n = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                bVar2.o = (in.swiggy.android.doutils.viewmodels.a) eVar2.get();
                bVar2.p = (d0) eVar.get();
                break;
            case 10:
                in.swiggy.android.feature.search.collections.g gVar2 = (in.swiggy.android.feature.search.collections.g) obj;
                gVar2.b = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                gVar2.f50222c = (in.swiggy.android.mvvm.services.k) eVar2.get();
                gVar2.f50223d = (IFeatureFlags) eVar.get();
                break;
            case 11:
                in.swiggy.android.feature.search.facets.k kVar2 = (in.swiggy.android.feature.search.facets.k) obj;
                kVar2.f50309e = (in.swiggy.android.mvvm.services.k) eVar3.get();
                kVar2.f50310f = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                kVar2.f50311g = (in.swiggy.android.commons.utils.contextservice.c) eVar.get();
                break;
            case 12:
                in.swiggy.android.feature.search.facets.s sVar = (in.swiggy.android.feature.search.facets.s) obj;
                sVar.f50356e = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                sVar.f50357f = (in.swiggy.android.mvvm.services.k) eVar2.get();
                sVar.f50358g = (in.swiggy.android.commons.utils.contextservice.c) eVar.get();
                break;
            case 13:
                in.swiggy.android.feature.search.facets.t tVar = (in.swiggy.android.feature.search.facets.t) obj;
                tVar.f50368e = (in.swiggy.android.mvvm.services.k) eVar3.get();
                tVar.f50369f = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
            case 14:
                in.swiggy.android.feature.search.searchbar.a aVar = (in.swiggy.android.feature.search.searchbar.a) obj;
                aVar.f50490c = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                aVar.f50491d = (in.swiggy.android.listingkit.interfaces.k) eVar2.get();
                aVar.f50492e = (io.reactivex.d) eVar.get();
                break;
            case 15:
                in.swiggy.android.imOverlay.multivariant.viewmodel.c cVar2 = (in.swiggy.android.imOverlay.multivariant.viewmodel.c) obj;
                cVar2.p = dagger.internal.b.a(eVar3);
                cVar2.q = dagger.internal.b.a(eVar2);
                cVar2.r = dagger.internal.b.a(eVar);
                break;
            case 16:
                l0 l0Var = (l0) obj;
                l0Var.f52906g = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                l0Var.f52907h = dagger.internal.b.a(eVar2);
                l0Var.p = (in.swiggy.android.mvvm.services.k) eVar.get();
                break;
            case 17:
                in.swiggy.android.instamart_widgets.pdp.infocard.e eVar4 = (in.swiggy.android.instamart_widgets.pdp.infocard.e) obj;
                eVar4.x = (Set) eVar3.get();
                eVar4.y = (Set) eVar2.get();
                eVar4.z = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
            case 18:
                in.swiggy.android.instamart_widgets.pdp.tabular.a aVar2 = (in.swiggy.android.instamart_widgets.pdp.tabular.a) obj;
                aVar2.f54839f = (Set) eVar3.get();
                aVar2.f54840g = (Set) eVar2.get();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.instamartcommons.fragments.splitPageOverlay.j jVar2 = (in.swiggy.android.instamartcommons.fragments.splitPageOverlay.j) obj;
                jVar2.f55118h = dagger.internal.b.a(eVar3);
                jVar2.f55119i = dagger.internal.b.a(eVar2);
                jVar2.f55120j = dagger.internal.b.a(eVar);
                break;
            case 20:
                in.swiggy.android.instamartcommons.viewmodels.a aVar3 = (in.swiggy.android.instamartcommons.viewmodels.a) obj;
                aVar3.f55252e = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                aVar3.f55253f = (in.swiggy.android.commons.utils.contextservice.c) eVar2.get();
                aVar3.f55254g = (in.swiggy.android.mvvm.services.k) eVar.get();
                break;
            case 21:
                in.swiggy.android.menu.category.b bVar3 = (in.swiggy.android.menu.category.b) obj;
                bVar3.f55668g = (in.swiggy.android.commonsui.utils.dls.j) eVar3.get();
                bVar3.f55669h = (in.swiggy.android.commonsui.utils.dls.i) eVar2.get();
                bVar3.f55670i = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
            case 22:
                in.swiggy.android.menu.category.d dVar = (in.swiggy.android.menu.category.d) obj;
                dVar.f55676e = (in.swiggy.android.listingkit.interfaces.k) eVar3.get();
                dVar.f55677f = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                dVar.f55678g = (in.swiggy.android.commons.utils.contextservice.c) eVar.get();
                break;
            case 23:
                in.swiggy.android.mxn.coloredChips.g gVar3 = (in.swiggy.android.mxn.coloredChips.g) obj;
                gVar3.f58403i = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                gVar3.f58404j = (in.swiggy.android.instamart.repository.k) eVar2.get();
                gVar3.f58405k = (in.swiggy.android.instamart.repository.g) eVar.get();
                break;
            case 24:
                in.swiggy.android.mxn.feature.home.a aVar4 = (in.swiggy.android.mxn.feature.home.a) obj;
                aVar4.B = (in.swiggy.android.apputils.interfaces.c) eVar3.get();
                aVar4.C = (d0) eVar2.get();
                aVar4.D = (com.google.android.exoplayer2.r) eVar.get();
                break;
            case 25:
                in.swiggy.android.mxn.feature.home.b bVar4 = (in.swiggy.android.mxn.feature.home.b) obj;
                bVar4.y = (in.swiggy.android.apputils.interfaces.c) eVar3.get();
                bVar4.z = (d0) eVar2.get();
                bVar4.A = (com.google.android.exoplayer2.r) eVar.get();
                break;
            case 26:
                in.swiggy.android.mxn.feature.reels.d dVar2 = (in.swiggy.android.mxn.feature.reels.d) obj;
                dVar2.f59116a = dagger.internal.b.a(eVar3);
                dVar2.b = dagger.internal.b.a(eVar2);
                dVar2.v = dagger.internal.b.a(eVar);
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.mxn.grid.viewmodels.oos.d dVar3 = (in.swiggy.android.mxn.grid.viewmodels.oos.d) obj;
                dVar3.f59672h = (in.swiggy.android.mvvm.services.k) eVar3.get();
                dVar3.f59673i = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                dVar3.f59670f = (in.swiggy.android.listingkit.handlers.c) eVar.get();
                break;
            case 28:
                in.swiggy.android.widget.stackedDiscovery.viewmodels.f fVar = (in.swiggy.android.widget.stackedDiscovery.viewmodels.f) obj;
                fVar.f78633g = (in.swiggy.android.analytics.interfaces.a) eVar3.get();
                fVar.f78634h = (in.swiggy.android.commonsui.utils.dls.j) eVar2.get();
                break;
            default:
                in.swiggy.android.widget_item_ticket_info.e eVar5 = (in.swiggy.android.widget_item_ticket_info.e) obj;
                eVar5.f79420d = (in.swiggy.android.listingkit.interfaces.k) eVar3.get();
                eVar5.f79421e = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                eVar5.f79422f = (in.swiggy.android.mvvm.services.k) eVar.get();
                break;
        }
    }
}
