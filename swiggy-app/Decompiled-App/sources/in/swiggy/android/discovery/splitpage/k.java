package in.swiggy.android.discovery.splitpage;

import android.content.SharedPreferences;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.feature.landing.viewmodel.x;
import in.swiggy.android.track.v4.viewmodels.widgetvm.v;
import kotlinx.coroutines.flow.c0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements dagger.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42552a;
    public final dagger.internal.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f42553c;

    public /* synthetic */ k(dagger.internal.e eVar, dagger.internal.e eVar2, int i2) {
        this.f42552a = i2;
        this.b = eVar;
        this.f42553c = eVar2;
    }

    @Override // dagger.b
    public final void injectMembers(Object obj) {
        int i2 = this.f42552a;
        dagger.internal.e eVar = this.f42553c;
        dagger.internal.e eVar2 = this.b;
        switch (i2) {
            case 0:
                j jVar = (j) obj;
                jVar.f42547i = (in.swiggy.android.commons.utils.contextservice.c) eVar2.get();
                jVar.f42548j = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
            case 1:
                m mVar = (m) obj;
                mVar.f42567i = (in.swiggy.android.commons.utils.contextservice.c) eVar2.get();
                mVar.f42568j = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
            case 2:
                in.swiggy.android.docamerapaybill.viewmodels.j jVar2 = (in.swiggy.android.docamerapaybill.viewmodels.j) obj;
                jVar2.f45480c = (in.swiggy.android.listingkit.interfaces.k) eVar2.get();
                jVar2.f45481d = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
            case 3:
                in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.a aVar = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.a) obj;
                aVar.b = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                aVar.f45760c = (in.swiggy.android.analytics.newrelic.b) eVar.get();
                break;
            case 4:
                in.swiggy.android.dodineoutwidgets.viewmodels.listing.a aVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) obj;
                aVar2.f46804c = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                aVar2.f46805d = (in.swiggy.android.commons.utils.contextservice.c) eVar.get();
                break;
            case 5:
                x xVar = (x) obj;
                xVar.f49449a = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                xVar.b = (in.swiggy.android.mvvm.services.k) eVar.get();
                break;
            case 6:
                in.swiggy.android.feature.search.x xVar2 = (in.swiggy.android.feature.search.x) obj;
                xVar2.f50513g = (in.swiggy.android.feature.search.screenname.a) eVar2.get();
                xVar2.f50514h = (io.reactivex.processors.c) eVar.get();
                break;
            case 7:
                in.swiggy.android.feature.search.facets.m mVar2 = (in.swiggy.android.feature.search.facets.m) obj;
                mVar2.b = (in.swiggy.android.mvvm.services.k) eVar2.get();
                mVar2.f50328k = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
            case 8:
                in.swiggy.android.feature.search.facets.o oVar = (in.swiggy.android.feature.search.facets.o) obj;
                oVar.b = (in.swiggy.android.mvvm.services.k) eVar2.get();
                oVar.f50340l = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
            case 9:
                ((in.swiggy.android.feature.share.a) obj).b = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                break;
            case 10:
                ((in.swiggy.android.feature.toolBarItem.a) obj).b = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                break;
            case 11:
                ((in.swiggy.android.feature.toolBarItem.b) obj).b = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                break;
            case 12:
                in.swiggy.android.instamart_widgets.pdp.tabular.b bVar = (in.swiggy.android.instamart_widgets.pdp.tabular.b) obj;
                bVar.f54847f = (dagger.b) eVar2.get();
                bVar.f54848g = (in.swiggy.android.mvvm.services.k) eVar.get();
                break;
            case 13:
                in.swiggy.android.irctc.header.d dVar = (in.swiggy.android.irctc.header.d) obj;
                dVar.f55317d = (in.swiggy.android.mvvm.services.k) eVar2.get();
                dVar.f55318e = (in.swiggy.android.commons.utils.contextservice.c) eVar.get();
                break;
            case 14:
                in.swiggy.android.locationhalfcard.viewmodels.b bVar2 = (in.swiggy.android.locationhalfcard.viewmodels.b) obj;
                bVar2.n = (in.swiggy.android.mvvm.services.k) eVar2.get();
                bVar2.o = (in.swiggy.android.swiggylocation.base.a) eVar.get();
                break;
            case 15:
                in.swiggy.android.menupage.widgetviewmodel.f fVar = (in.swiggy.android.menupage.widgetviewmodel.f) obj;
                fVar.f57016h = (in.swiggy.android.mvvm.services.k) eVar2.get();
                fVar.f57017i = (in.swiggy.android.menu.impl.a) eVar.get();
                break;
            case 16:
                in.swiggy.android.searchcommons.tabs.j jVar3 = (in.swiggy.android.searchcommons.tabs.j) obj;
                jVar3.f63544c = (SharedPreferences) eVar2.get();
                jVar3.f63545d = (in.swiggy.android.repositories.interfaces.b) eVar.get();
                break;
            case 17:
                in.swiggy.android.searchlanding.recents.a aVar3 = (in.swiggy.android.searchlanding.recents.a) obj;
                aVar3.f63729c = (in.swiggy.android.analytics.interfaces.a) eVar2.get();
                aVar3.f63730d = (in.swiggy.android.listingkit.interfaces.k) eVar.get();
                break;
            case 18:
                in.swiggy.android.searchresults.c cVar = (in.swiggy.android.searchresults.c) obj;
                cVar.getClass();
                cVar.f63957c = (IFeatureFlags) eVar.get();
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((in.swiggy.android.splashcommon.navigator.a) obj).getClass();
                break;
            case 20:
                in.swiggy.android.track.v4.viewmodels.widgetvm.k kVar = (in.swiggy.android.track.v4.viewmodels.widgetvm.k) obj;
                kVar.f67736l = (c0) eVar2.get();
                kVar.q = (String) eVar.get();
                break;
            case 21:
                in.swiggy.android.track.v4.viewmodels.widgetvm.p pVar = (in.swiggy.android.track.v4.viewmodels.widgetvm.p) obj;
                pVar.v = (String) eVar2.get();
                pVar.w = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
            case 22:
                in.swiggy.android.track.v4.viewmodels.widgetvm.q qVar = (in.swiggy.android.track.v4.viewmodels.widgetvm.q) obj;
                qVar.getClass();
                qVar.n = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
            case 23:
                v vVar = (v) obj;
                vVar.n = (String) eVar2.get();
                vVar.o = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
            case 24:
                ((in.swiggy.android.viewmodelfactoryutils.d) obj).f68382m = dagger.internal.b.a(eVar2);
                dagger.internal.b.a(eVar);
                break;
            case 25:
                in.swiggy.android.viewmodels.c cVar2 = (in.swiggy.android.viewmodels.c) obj;
                cVar2.f68463i = (in.swiggy.android.mvvm.services.k) eVar2.get();
                cVar2.f68464j = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
            case 26:
                in.swiggy.android.viewmodels.l lVar = (in.swiggy.android.viewmodels.l) obj;
                lVar.f68514j = (in.swiggy.android.mvvm.services.k) eVar2.get();
                lVar.f68515k = (in.swiggy.android.analytics.interfaces.a) eVar.get();
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.widget.inlineFilters.viewmodels.c cVar3 = (in.swiggy.android.widget.inlineFilters.viewmodels.c) obj;
                cVar3.f73588d = (in.swiggy.android.widget.inlineFilters.utils.a) eVar2.get();
                cVar3.f73589e = (IFeatureFlags) eVar.get();
                break;
            default:
                in.swiggy.android.widget.stackedDiscovery.viewmodels.h hVar = (in.swiggy.android.widget.stackedDiscovery.viewmodels.h) obj;
                hVar.f78644g = (in.swiggy.android.mvvm.services.k) eVar2.get();
                hVar.f78645h = (IFeatureFlags) eVar.get();
                break;
        }
    }
}
