package in.swiggy.android.dagger;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import com.appsflyer.attribution.RequestError;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileListingCardEntity;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BookingDataEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantBigTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GridSkuCollectionsSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextBannerEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCategoryCollectionSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.search.api.results.IAipSearchAPI;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchSuggestionsApi;
import in.swiggy.android.widget.grid.rxcards.RxWidgetType;
import java.util.Map;
import java.util.Optional;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class y2 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40608a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.android.b f40610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f40611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f40612f;

    public /* synthetic */ y2(w1 w1Var, dagger.android.b bVar, Object obj, Object obj2, int i2, int i3) {
        this.f40608a = i3;
        this.b = w1Var;
        this.f40610d = bVar;
        this.f40611e = obj;
        this.f40612f = obj2;
        this.f40609c = i2;
    }

    private final Object a() {
        z2 z2Var = (z2) this.f40612f;
        x2 x2Var = (x2) this.f40611e;
        w1 w1Var = this.b;
        int i2 = this.f40609c;
        switch (i2) {
            case 0:
                return new in.swiggy.android.compose.search.result.n0((in.swiggy.android.commonapp.search.compose.result.n0) ((dagger.internal.e) z2Var.f40674a).get(), (in.swiggy.android.compose.search.result.d0) ((dagger.internal.e) z2Var.b).get(), (in.swiggy.android.commonapp.search.compose.result.i0) ((dagger.internal.e) z2Var.f40676d).get(), (in.swiggy.android.commonapp.search.compose.result.d0) x2Var.s0.get(), (in.swiggy.android.commonapp.search.compose.result.q) x2Var.t0.get(), (in.swiggy.android.commonapp.search.compose.result.q) x2Var.t0.get(), (in.swiggy.android.commonapp.search.compose.result.h0) x2Var.w0.get(), (x9) ((dagger.internal.e) z2Var.f40677e).get(), (in.swiggy.android.commonapp.search.compose.result.filters.l) ((dagger.internal.e) z2Var.f40678f).get(), (in.swiggy.android.commonapp.search.compose.result.filters.k) ((dagger.internal.e) z2Var.f40679g).get(), (in.swiggy.android.commonapp.search.compose.result.overlays.a) ((dagger.internal.e) z2Var.f40680h).get(), (in.swiggy.android.commonapp.search.compose.result.overlays.o) ((dagger.internal.e) z2Var.f40682j).get(), (in.swiggy.android.commonapp.search.compose.result.overlays.f) ((dagger.internal.e) z2Var.f40683k).get(), (in.swiggy.android.commonapp.search.compose.result.veg.b) x2Var.G.get(), (in.swiggy.android.commonapp.search.compose.result.g) x2Var.M.get(), (in.swiggy.android.commonapp.search.compose.location.a) ((dagger.internal.e) z2Var.f40684l).get(), (w9) ((dagger.internal.e) z2Var.f40675c).get(), (in.swiggy.android.commonapp.search.compose.analytics.c) ((dagger.internal.e) z2Var.f40685m).get(), (in.swiggy.android.widget.compose.kit.b2) x2Var.w.get(), (ea) ((dagger.internal.e) z2Var.o).get(), (in.swiggy.android.compose.search.cart.a) x2Var.Q.get());
            case 1:
                return new in.swiggy.android.commonapp.search.compose.result.n0(x2Var.S(), ((j1) this.f40610d).a());
            case 2:
                in.swiggy.android.commonapp.search.compose.result.filters.b bVar = (in.swiggy.android.commonapp.search.compose.result.filters.b) x2Var.K.get();
                FilterUiType filterUiTypeU = w1Var.u();
                boolean zBooleanValue = ((Boolean) x2Var.F.get()).booleanValue();
                in.swiggy.android.commonapp.search.compose.result.veg.b bVar2 = (in.swiggy.android.commonapp.search.compose.result.veg.b) x2Var.G.get();
                bVar.getClass();
                bVar2.getClass();
                return new in.swiggy.android.commonapp.search.compose.result.q0(bVar, filterUiTypeU, zBooleanValue, bVar2, new in.swiggy.android.analytics.thirdparty.moengage.a(23));
            case 3:
                w9 w9Var = (w9) ((dagger.internal.e) z2Var.f40675c).get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.apputils.bottombar.d dVar = (in.swiggy.android.apputils.bottombar.d) w1Var.Q2.get();
                in.swiggy.android.commonapp.search.compose.result.veg.b bVar3 = (in.swiggy.android.commonapp.search.compose.result.veg.b) x2Var.G.get();
                in.swiggy.android.searchcommons.emoji.a aVar = (in.swiggy.android.searchcommons.emoji.a) x2Var.s.get();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                w9Var.getClass();
                sharedPreferences.getClass();
                dVar.getClass();
                bVar3.getClass();
                aVar.getClass();
                iFeatureFlags.getClass();
                return new in.swiggy.android.commonapp.search.compose.result.i0(w9Var, sharedPreferences, dVar, bVar3, aVar, iFeatureFlags);
            case 4:
                in.swiggy.koordinates.compass.core.b bVar4 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                bVar4.getClass();
                return new w9(bVar4, 2);
            case 5:
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                sharedPreferences2.getClass();
                return new x9(sharedPreferences2, 1);
            case 6:
                in.swiggy.android.smart_filters.repository.a aVarE0 = x2Var.e0();
                dagger.a aVarA = dagger.internal.b.a(w1Var.U7);
                in.swiggy.android.smart_filters.f fVar = (in.swiggy.android.smart_filters.f) w1Var.g3.get();
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                Application application = (Application) w1Var.f40460e.f27364a;
                SharedPreferences sharedPreferences3 = (SharedPreferences) w1Var.f40459d.get();
                IFeatureFlags iFeatureFlags2 = (IFeatureFlags) w1Var.f40463h.get();
                aVarA.getClass();
                fVar.getClass();
                aVar2.getClass();
                jVar.getClass();
                cVar.getClass();
                application.getClass();
                sharedPreferences3.getClass();
                iFeatureFlags2.getClass();
                return new in.swiggy.android.commonapp.search.compose.result.filters.l(aVarE0, aVarA, fVar, aVar2, jVar, cVar, application, sharedPreferences3, iFeatureFlags2);
            case 7:
                in.swiggy.android.smart_filters.f fVar2 = (in.swiggy.android.smart_filters.f) w1Var.g3.get();
                fVar2.getClass();
                return new in.swiggy.android.commonapp.search.compose.result.filters.k(fVar2);
            case 8:
                in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                SharedPreferences sharedPreferences4 = (SharedPreferences) w1Var.f40459d.get();
                Application application2 = (Application) w1Var.f40460e.f27364a;
                cVar2.getClass();
                kVar.getClass();
                aVar3.getClass();
                sharedPreferences4.getClass();
                application2.getClass();
                return new in.swiggy.android.commonapp.search.compose.result.overlays.a(new in.swiggy.android.searchresults.n(cVar2, kVar, aVar3), sharedPreferences4, application2, cVar2);
            case 9:
                in.swiggy.android.mvvm.e eVar = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.commonapp.search.compose.result.t tVar = (in.swiggy.android.commonapp.search.compose.result.t) ((dagger.internal.e) z2Var.f40681i).get();
                SharedPreferences sharedPreferences5 = (SharedPreferences) w1Var.f40459d.get();
                eVar.getClass();
                cVar3.getClass();
                aVar4.getClass();
                tVar.getClass();
                sharedPreferences5.getClass();
                return new in.swiggy.android.commonapp.search.compose.result.overlays.o(eVar, cVar3, aVar4, tVar, sharedPreferences5);
            case 10:
                return new in.swiggy.android.commonapp.search.compose.result.t();
            case 11:
                Application application3 = (Application) w1Var.f40460e.f27364a;
                SharedPreferences sharedPreferences6 = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commonsui.view.fonts.d dVar2 = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
                in.swiggy.android.commons.utils.contextservice.c cVar4 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonapp.search.compose.result.veg.b bVar5 = (in.swiggy.android.commonapp.search.compose.result.veg.b) x2Var.G.get();
                SearchRoute searchRoute = x2Var.f40540a;
                application3.getClass();
                sharedPreferences6.getClass();
                aVar5.getClass();
                kVar2.getClass();
                dVar2.getClass();
                cVar4.getClass();
                bVar5.getClass();
                searchRoute.getClass();
                return new in.swiggy.android.commonapp.search.compose.result.overlays.f(application3, sharedPreferences6, aVar5, kVar2, dVar2, cVar4, new in.swiggy.android.feature.search.modular.provider.a(), bVar5, searchRoute);
            case 12:
                in.swiggy.koordinates.compass.core.b bVar6 = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                bVar6.getClass();
                return new in.swiggy.android.commonapp.search.compose.location.a(bVar6);
            case 13:
                in.swiggy.android.analytics.interfaces.a aVar6 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                SharedPreferences sharedPreferences7 = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.apputils.c0 c0Var = (in.swiggy.android.apputils.c0) w1Var.s3.get();
                in.swiggy.android.analytics.impl.a aVar7 = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
                aVar6.getClass();
                sharedPreferences7.getClass();
                c0Var.getClass();
                aVar7.getClass();
                return new in.swiggy.android.commonapp.search.compose.analytics.c(aVar6, sharedPreferences7, c0Var, aVar7);
            case 14:
                in.swiggy.android.commonapp.search.compose.result.i iVar = (in.swiggy.android.commonapp.search.compose.result.i) ((dagger.internal.e) z2Var.n).get();
                iVar.getClass();
                return new ea(iVar);
            case 15:
                return new in.swiggy.android.commonapp.search.compose.result.i();
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object b() {
        l4 l4Var = (l4) this.f40611e;
        n4 n4Var = (n4) this.f40610d;
        m4 m4Var = (m4) this.f40612f;
        int i2 = 3;
        int i3 = 1;
        int i4 = 0;
        w1 w1Var = this.b;
        int i5 = this.f40609c;
        switch (i5) {
            case 0:
                return new in.swiggy.android.viewmodelfactoryutils.l(ImmutableSet.t((in.swiggy.android.viewmodelfactoryutils.e) m4Var.K2.get(), (in.swiggy.android.viewmodelfactoryutils.e) m4Var.L2.get(), (in.swiggy.android.viewmodelfactoryutils.e) m4Var.R2.get(), (in.swiggy.android.viewmodelfactoryutils.e) m4Var.S2.get(), (in.swiggy.android.viewmodelfactoryutils.e) m4Var.T2.get()), ImmutableMap.k(), w1Var.t(), (String) m4Var.f39989e.get());
            case 1:
                in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) m4Var.f39991g.get();
                in.swiggy.android.menupage.factories.providers.a aVar = (in.swiggy.android.menupage.factories.providers.a) m4Var.f39990f.get();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.menucommons.datamodel.h1 h1Var = (in.swiggy.android.menucommons.datamodel.h1) n4Var.A.get();
                in.swiggy.android.listingkit.interfaces.e eVar2 = (in.swiggy.android.listingkit.interfaces.e) m4Var.f39992h.get();
                in.swiggy.android.listingkit.interfaces.e eVar3 = (in.swiggy.android.listingkit.interfaces.e) m4Var.f39993i.get();
                dagger.b bVar = (dagger.b) m4Var.f39994j.f27364a;
                dagger.b bVar2 = (dagger.b) m4Var.f39995k.f27364a;
                dagger.b bVar3 = (dagger.b) m4Var.f39996l.f27364a;
                dagger.b bVar4 = (dagger.b) m4Var.n.f27364a;
                dagger.b bVar5 = (dagger.b) m4Var.q.f27364a;
                io.reactivex.internal.disposables.a aVar2 = (io.reactivex.internal.disposables.a) m4Var.f39987c.z.get();
                dagger.b bVar6 = (dagger.b) m4Var.r.f27364a;
                dagger.b bVar7 = (dagger.b) m4Var.s.f27364a;
                dagger.b bVar8 = (dagger.b) m4Var.z.f27364a;
                dagger.b bVar9 = (dagger.b) m4Var.B.f27364a;
                ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) m4Var.b.z.get();
                w1 w1Var2 = m4Var.f39986a;
                in.swiggy.android.viewmodelfactories.c cVar2 = new in.swiggy.android.viewmodelfactories.c(eVar2, eVar3, bVar, bVar2, bVar3, bVar4, bVar5, aVar2, bVar6, bVar7, bVar8, bVar9, iCartServiceProvider, (IFeatureFlags) w1Var2.f40463h.get());
                dagger.internal.b.a(w1Var2.l3);
                in.swiggy.android.listingkit.interfaces.e eVar4 = (in.swiggy.android.listingkit.interfaces.e) m4Var.C.get();
                dagger.b bVar10 = (dagger.b) m4Var.F.f27364a;
                dagger.b bVar11 = (dagger.b) m4Var.H.f27364a;
                dagger.b bVar12 = (dagger.b) m4Var.I.f27364a;
                dagger.b bVar13 = (dagger.b) m4Var.J.f27364a;
                String str = (String) m4Var.f39989e.get();
                w1 w1Var3 = m4Var.f39986a;
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                in.swiggy.android.commonsui.view.fonts.d dVar = (in.swiggy.android.commonsui.view.fonts.d) w1Var3.u5.get();
                in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get();
                in.swiggy.android.mvvm.e eVar5 = (in.swiggy.android.mvvm.e) w1Var3.G5.get();
                in.swiggy.android.mvvm.e eVar6 = (in.swiggy.android.mvvm.e) w1Var3.G5.get();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                in.swiggy.android.repositories.interfaces.a aVar4 = (in.swiggy.android.repositories.interfaces.a) w1Var3.o.get();
                n4 n4Var2 = m4Var.b;
                in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) n4Var2.w.get();
                in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) n4Var2.v.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var3.f40459d.get();
                l4 l4Var2 = m4Var.f39987c;
                in.swiggy.android.feature.listing.factories.c cVar4 = new in.swiggy.android.feature.listing.factories.c(eVar4, bVar10, bVar11, bVar12, bVar13, str, kVar, dVar, aVar3, eVar5, eVar6, cVar3, aVar4, kVar2, pVar, sharedPreferences, (io.reactivex.internal.disposables.a) l4Var2.z.get(), (String) m4Var.K.get(), (String) m4Var.L.get(), (dagger.b) m4Var.j2.f27364a, (dagger.b) m4Var.k2.f27364a, (dagger.b) m4Var.l2.f27364a, (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var3.Z.get(), (MutableLiveData) l4Var2.R.get(), w1Var3.j0(), w1Var3.i0(), (IFeatureFlags) w1Var3.f40463h.get(), (dagger.b) m4Var.h2.f27364a, (dagger.b) m4Var.i2.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) m4Var.m2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) m4Var.n2.f27364a)), m4Var.c(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) m4Var.p2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) m4Var.q2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) m4Var.r2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) m4Var.u2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) m4Var.v2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) m4Var.w2.f27364a)), m4Var.d(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) m4Var.z2.f27364a, (dagger.b) m4Var.A2.f27364a)), dagger.internal.b.a(m4Var.B2), (dagger.b) m4Var.C2.f27364a, (dagger.b) m4Var.D2.f27364a, (in.swiggy.android.instamart.repository.k) w1Var3.Y.get(), (in.swiggy.android.differentialapps.b) w1Var3.s.get(), w1Var3.t(), (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) m4Var.E2.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get()), new in.swiggy.android.listingkit.utils.f(m4Var.b()));
                cVar4.W = (in.swiggy.android.apputils.d0) w1Var3.l3.get();
                return new in.swiggy.android.menupage.factories.h(eVar, aVar, cVar, h1Var, cVar2, cVar4, (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) m4Var.F2.f27364a, (dagger.b) m4Var.G2.f27364a, (dagger.b) m4Var.H2.f27364a, (dagger.b) m4Var.I2.f27364a, (dagger.b) m4Var.J2.f27364a);
            case 2:
                return new l7((String) m4Var.f39989e.get(), (in.swiggy.android.menupage.factories.providers.a) m4Var.f39990f.get(), (in.swiggy.android.menucommons.datamodel.h1) m4Var.b.A.get());
            case 3:
                return "menu-search";
            case 4:
                String str2 = (String) m4Var.f39989e.get();
                str2.getClass();
                return new in.swiggy.android.menupage.factories.providers.a(str2);
            case 5:
                return new in.swiggy.android.feature.landing.analytics.c((String) m4Var.f39989e.get(), 3);
            case 6:
                String str3 = (String) m4Var.f39989e.get();
                str3.getClass();
                return new in.swiggy.android.feature.landing.analytics.a(str3, "", "dish_view", 1);
            case 7:
            case 8:
            case 21:
            case 22:
            case 23:
            case 31:
                return null;
            case 9:
                return new in.swiggy.dls.componentkit.menuitem.usecase.a();
            case 10:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 11:
                return new in.swiggy.android.dish.badge.d(dagger.internal.b.a(m4Var.u), dagger.internal.b.a(m4Var.v), dagger.internal.b.a(m4Var.w), dagger.internal.b.a(m4Var.x), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(m4Var.y), dagger.internal.b.a(w1Var.o9), dagger.internal.b.a(w1Var.p9));
            case 12:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 13:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 14:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 15:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 16:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 17:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 18:
                return new in.swiggy.android.mxn.analytics.c((String) m4Var.f39989e.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) m4Var.D.get());
            case 20:
                m4Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(15);
                n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA.a());
            case 24:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 25:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 26:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 28:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 29:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 30:
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) m4Var.f39989e.get(), dagger.internal.b.a(m4Var.f39986a.N), (String) m4Var.f39989e.get());
            case 32:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 33:
                m4Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(17);
                in.swiggy.android.dovoucher.factory.a aVar5 = new in.swiggy.android.dovoucher.factory.a(0);
                aVar5.b = (dagger.b) m4Var.U1.f27364a;
                in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA2, GridSkuCollectionsSection.class, aVar5);
                bVarN.f73057c = (dagger.b) m4Var.W1.f27364a;
                w1 w1Var4 = m4Var.f39986a;
                bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                n0VarA2.b(GridDishFirstSection.class, bVarN);
                in.swiggy.android.widget.grid.meals.b bVar14 = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get());
                bVar14.f72382c = (dagger.b) m4Var.X1.f27364a;
                in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA2, GridMealsSection.class, bVar14);
                aVarV.b = (dagger.b) m4Var.Z1.f27364a;
                in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA2, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
                aVarW.b = (dagger.b) m4Var.a2.f27364a;
                aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA2, GridSimilarRestaurantSection.class, aVarW);
                aVarA.f72949a = (dagger.b) m4Var.c2.f27364a;
                aVarA.b = (dagger.b) m4Var.d2.f27364a;
                aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var4.Z.get();
                aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var4.K7.get();
                aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var4.L7.get();
                aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var4.f40466k.get();
                aVarA.f72957j = (SharedPreferences) w1Var4.f40459d.get();
                in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA2, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
                aVarJ.b = (dagger.b) m4Var.e2.f27364a;
                n0VarA2.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
                n0VarA2.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(da.c(w1Var4), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) m4Var.g2.get()));
                n0VarA2.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) m4Var.g2.get()));
                n0VarA2.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) m4Var.g2.get(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), da.c(w1Var4)));
                n0VarA2.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) m4Var.g2.get(), 0));
                n4 n4Var3 = m4Var.b;
                n0VarA2.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) n4Var3.w.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) m4Var.g2.get(), m4Var.b()));
                n0VarA2.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var4.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var4.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), w1Var4.n0(), dagger.internal.b.a(w1Var4.Y), (in.swiggy.android.listingkit.interfaces.k) n4Var3.w.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) m4Var.g2.get(), m4Var.b()));
                n0VarA2.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) m4Var.g2.get(), 1));
                n0VarA2.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var4.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) m4Var.g2.get(), (in.swiggy.android.instamart.repository.d) w1Var4.cb.get()));
                n0VarA2.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(m4Var.a(), da.c(w1Var4), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) m4Var.g2.get(), (dagger.b) m4Var.P.f27364a));
                n0VarA2.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
                return in.swiggy.android.food.pageviewmodels.a0.i(n0VarA2.a());
            case 34:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                m4Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(10);
                k0.r(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST);
                k0.r(n0VarA3, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
                k0.B(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
                in.swiggy.android.compose.screen.host.o6.u(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
                in.swiggy.android.compose.screen.host.o6.C(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
                in.swiggy.android.compose.screen.host.o6.B(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
                k0.D(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
                in.swiggy.android.compose.screen.host.o6.D(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
                k0.D(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
                return in.swiggy.android.compose.screen.host.o6.c(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
            case 36:
                in.swiggy.android.widget.item.meals.d dVar2 = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) m4Var.P.f27364a, (io.reactivex.internal.disposables.a) l4Var.z.get());
                dVar2.f74521e = m4Var.a();
                dVar2.f74522f = (in.swiggy.android.dish.impl.a) m4Var.b.G.get();
                w1 w1Var5 = m4Var.f39986a;
                dVar2.f74523g = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                dVar2.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get();
                dVar2.f74525i = (IFeatureFlags) w1Var5.f40463h.get();
                dVar2.f74526j = (SharedPreferences) w1Var5.f40459d.get();
                dVar2.f74527k = (in.swiggy.android.apputils.c0) w1Var5.s3.get();
                dVar2.f74520d = (in.swiggy.android.dishkit.interfaces.a) m4Var.p.get();
                dVar2.f74528l = (in.swiggy.android.listingkit.handlers.c) m4Var.f39987c.O.get();
                return dVar2;
            case 37:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar15 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) m4Var.Y1.get();
                aVar6.getClass();
                bVar15.b = aVar6;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar16 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) m4Var.Y1.get();
                aVar7.getClass();
                bVar16.b = aVar7;
                return ImmutableMap.l(rxWidgetType, bVar15, rxWidgetType2, bVar16);
            case 38:
                in.swiggy.android.mvvm.services.k kVar3 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar5 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar8 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.cartkit.interfaces.a aVar9 = (in.swiggy.android.cartkit.interfaces.a) l4Var.p.get();
                in.swiggy.android.listingkit.interfaces.k kVar4 = (in.swiggy.android.listingkit.interfaces.k) n4Var.w.get();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar17 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                in.swiggy.android.repositories.interfaces.b bVar18 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                w1 w1Var6 = m4Var.f39986a;
                w1 w1Var7 = m4Var.f39986a;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar3, cVar5, jVar, iVar, aVar8, aVar9, kVar4, bVar17, bVar18, sharedPreferences2, new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var6.f40463h.get()), (ICartServiceProvider) n4Var.z.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) m4Var.f39997m.get(), (in.swiggy.android.dishkit.interfaces.a) m4Var.p.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) l4Var.z.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var7.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var7.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) l4Var.O.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 39:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar10 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) m4Var.Y1.get();
                aVar11.getClass();
                aVar10.b = aVar11;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar12 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) m4Var.Y1.get();
                aVar13.getClass();
                aVar12.b = aVar13;
                return ImmutableMap.l(rxWidgetType3, aVar10, rxWidgetType4, aVar12);
            case 40:
                m4Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(8);
                RxWidgetType rxWidgetType5 = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                m4 m4Var2 = m4Var.f39988d;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) m4Var2.Y1.get();
                aVar14.getClass();
                cVar6.b = aVar14;
                n0VarA4.b(rxWidgetType5, cVar6);
                RxWidgetType rxWidgetType6 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar15 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) m4Var2.Y1.get();
                aVar15.getClass();
                cVar7.b = aVar15;
                n0VarA4.b(rxWidgetType6, cVar7);
                k0.s(n0VarA4, RxWidgetType.FAVOURITE_DLS_CHICLET);
                RxWidgetType rxWidgetType7 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar16 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) m4Var2.Y1.get();
                aVar16.getClass();
                cVar8.b = aVar16;
                n0VarA4.b(rxWidgetType7, cVar8);
                RxWidgetType rxWidgetType8 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar9 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar17 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) m4Var2.Y1.get();
                aVar17.getClass();
                cVar9.b = aVar17;
                n0VarA4.b(rxWidgetType8, cVar9);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA4, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                RxWidgetType rxWidgetType9 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar10 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar18 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) m4Var2.Y1.get();
                aVar18.getClass();
                cVar10.b = aVar18;
                n0VarA4.b(rxWidgetType9, cVar10);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) m4Var2.Y1.get(), n0VarA4, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(2));
            case RequestError.NO_DEV_KEY /* 41 */:
                m4Var.getClass();
                com.google.common.collect.n0 n0VarA5 = ImmutableMap.a(8);
                m0.B(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA5, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA5, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA5, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA5, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA5, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 42:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar19 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 24);
                w1 w1Var8 = m4Var.f39986a;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar19, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var8.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var8.t.get(), m4Var.f2, (IFeatureFlags) w1Var8.f40463h.get(), dagger.internal.b.a(w1Var8.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var8.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var8.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var8.r.get(), (SharedPreferences) w1Var8.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var8.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var8.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var8.Y.get(), m4Var.f39987c.O, w1Var8.P0(), (in.swiggy.android.analytics.impl.a) w1Var8.Q.get(), w1Var8.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var8.N.get(), dagger.internal.b.a(w1Var8.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) m4Var.A1.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var8.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var8.Z.get(), w1Var8.n0(), w1Var8.H(), w1Var8.J0(), (in.swiggy.android.imCart.u) w1Var8.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) m4Var.b.w.get(), (in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var8.y9.get(), w1Var8.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var8.o.get(), (in.swiggy.android.apputils.c0) w1Var8.s3.get()));
            case 43:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) n4Var.w.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) l4Var.z.get());
            case 44:
                return new in.swiggy.android.listingkit.utils.f(m4Var.b());
            case 45:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 46:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 47:
                return l0.a();
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                w1 w1Var9 = m4Var.f39986a;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var9.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var9.r.get()));
            case 49:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) n4Var.w.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 50:
                in.swiggy.android.viewmodelfactories.c cVar11 = new in.swiggy.android.viewmodelfactories.c((in.swiggy.android.listingkit.interfaces.e) m4Var.f39992h.get(), (in.swiggy.android.listingkit.interfaces.e) m4Var.f39993i.get(), (dagger.b) m4Var.f39994j.f27364a, (dagger.b) m4Var.f39995k.f27364a, (dagger.b) m4Var.f39996l.f27364a, (dagger.b) m4Var.n.f27364a, (dagger.b) m4Var.q.f27364a, (io.reactivex.internal.disposables.a) l4Var.z.get(), (dagger.b) m4Var.r.f27364a, (dagger.b) m4Var.s.f27364a, (dagger.b) m4Var.z.f27364a, (dagger.b) m4Var.B.f27364a, (ICartServiceProvider) n4Var.z.get(), (IFeatureFlags) w1Var.f40463h.get());
                dagger.internal.b.a(m4Var.f39986a.l3);
                return cVar11;
            case 51:
                return new in.swiggy.android.menupage.factories.b((in.swiggy.android.listingkit.interfaces.e) m4Var.f39992h.get(), (in.swiggy.android.menucommons.datamodel.h1) n4Var.A.get(), (String) m4Var.f39989e.get(), (in.swiggy.android.menupage.factories.providers.a) m4Var.f39990f.get(), (io.reactivex.internal.disposables.a) l4Var.z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) m4Var.G2.f27364a, (dagger.b) m4Var.M2.f27364a, (dagger.b) m4Var.N2.f27364a, (dagger.b) m4Var.O2.f27364a, (dagger.b) m4Var.P2.f27364a, (dagger.b) m4Var.Q2.f27364a, (dagger.b) m4Var.z.f27364a, (dagger.b) m4Var.B.f27364a, (ICartServiceProvider) n4Var.z.get());
            case 52:
                return new in.swiggy.android.menupage.factories.g((dagger.b) m4Var.G2.f27364a, 0);
            case 53:
                dagger.internal.e eVar7 = m4Var.C;
                w1 w1Var10 = m4Var.f39986a;
                in.swiggy.android.feature.listing.factories.c cVar12 = new in.swiggy.android.feature.listing.factories.c((in.swiggy.android.listingkit.interfaces.e) eVar7.get(), (dagger.b) m4Var.F.f27364a, (dagger.b) m4Var.H.f27364a, (dagger.b) m4Var.I.f27364a, (dagger.b) m4Var.J.f27364a, (String) m4Var.f39989e.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) n4Var.w.get(), (in.swiggy.android.mndutils.interfaces.p) n4Var.v.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) l4Var.z.get(), (String) m4Var.K.get(), (String) m4Var.L.get(), (dagger.b) m4Var.j2.f27364a, (dagger.b) m4Var.k2.f27364a, (dagger.b) m4Var.l2.f27364a, (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) l4Var.R.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) m4Var.h2.f27364a, (dagger.b) m4Var.i2.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) m4Var.m2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) m4Var.n2.f27364a)), m4Var.c(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) m4Var.p2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) m4Var.q2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) m4Var.r2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) m4Var.u2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) m4Var.v2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) m4Var.w2.f27364a)), m4Var.d(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) m4Var.z2.f27364a, (dagger.b) m4Var.A2.f27364a)), dagger.internal.b.a(m4Var.B2), (dagger.b) m4Var.C2.f27364a, (dagger.b) m4Var.D2.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) m4Var.E2.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var10.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var10.f40465j.get()), new in.swiggy.android.listingkit.utils.f(m4Var.b()));
                cVar12.W = (in.swiggy.android.apputils.d0) w1Var10.l3.get();
                return cVar12;
            default:
                defpackage.e.d(i5);
                return null;
        }
    }

    private final Object c() {
        n4 n4Var = (n4) this.f40610d;
        l4 l4Var = (l4) this.f40611e;
        o4 o4Var = (o4) this.f40612f;
        int i2 = 3;
        int i3 = 1;
        int i4 = 0;
        w1 w1Var = this.b;
        int i5 = this.f40609c;
        switch (i5) {
            case 0:
                return new in.swiggy.android.menupage.profilingsignal.a(in.swiggy.android.tejas.dinersone.feature.dineout.a.A((Retrofit) l4Var.b.i6.get()));
            case 1:
                String str = (String) o4Var.f40061g.get();
                in.swiggy.android.feature.listing.factories.c cVarA = o4Var.a();
                w1 w1Var2 = o4Var.b;
                return new in.swiggy.android.feature.menuv2.usecase.impl.dishgrid.a(str, cVarA, (in.swiggy.android.differentialapps.b) w1Var2.s.get(), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get(), (IFeatureFlags) w1Var2.f40463h.get());
            case 2:
                return "menu";
            case 3:
                return new in.swiggy.android.mxn.analytics.c((String) o4Var.f40061g.get());
            case 4:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) o4Var.f40063i.get());
            case 5:
                o4Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(15);
                n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA.a());
            case 6:
                in.swiggy.android.menupage.provider.e eVar = o4Var.f40056a;
                eVar.getClass();
                return eVar;
            case 7:
            case 8:
            case 9:
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
            case 78:
                return null;
            case 10:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 11:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 12:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 13:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 14:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 15:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 16:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 17:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case 18:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 20:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 21:
                in.swiggy.android.menupage.provider.e eVar2 = o4Var.f40056a;
                eVar2.getClass();
                return eVar2;
            case 22:
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) o4Var.f40061g.get(), dagger.internal.b.a(o4Var.b.N), (String) o4Var.f40061g.get());
            case 23:
                in.swiggy.android.menupage.provider.e eVar3 = o4Var.f40056a;
                eVar3.getClass();
                return eVar3;
            case 24:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 25:
                o4Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(17);
                in.swiggy.android.dovoucher.factory.a aVar = new in.swiggy.android.dovoucher.factory.a(0);
                aVar.b = (dagger.b) o4Var.p0.f27364a;
                in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA2, GridSkuCollectionsSection.class, aVar);
                bVarN.f73057c = (dagger.b) o4Var.e1.f27364a;
                w1 w1Var3 = o4Var.b;
                bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get();
                n0VarA2.b(GridDishFirstSection.class, bVarN);
                in.swiggy.android.widget.grid.meals.b bVar = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get());
                bVar.f72382c = (dagger.b) o4Var.g1.f27364a;
                in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA2, GridMealsSection.class, bVar);
                aVarV.b = (dagger.b) o4Var.x1.f27364a;
                in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA2, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
                aVarW.b = (dagger.b) o4Var.y1.f27364a;
                aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get();
                in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA2, GridSimilarRestaurantSection.class, aVarW);
                aVarA.f72949a = (dagger.b) o4Var.C1.f27364a;
                aVarA.b = (dagger.b) o4Var.T1.f27364a;
                aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
                aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get();
                aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var3.Z.get();
                aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get();
                aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var3.L7.get();
                aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var3.f40466k.get();
                aVarA.f72957j = (SharedPreferences) w1Var3.f40459d.get();
                in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA2, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
                aVarJ.b = (dagger.b) o4Var.U1.f27364a;
                n0VarA2.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
                n0VarA2.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(da.c(w1Var3), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o4Var.W1.get()));
                n0VarA2.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o4Var.W1.get()));
                n0VarA2.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) o4Var.W1.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), da.c(w1Var3)));
                n0VarA2.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) o4Var.W1.get(), 0));
                n4 n4Var2 = o4Var.f40057c;
                n0VarA2.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) n4Var2.w.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o4Var.W1.get(), o4Var.f()));
                n0VarA2.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var3.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), w1Var3.n0(), dagger.internal.b.a(w1Var3.Y), (in.swiggy.android.listingkit.interfaces.k) n4Var2.w.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o4Var.W1.get(), o4Var.f()));
                n0VarA2.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) o4Var.W1.get(), 1));
                n0VarA2.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var3.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o4Var.W1.get(), (in.swiggy.android.instamart.repository.d) w1Var3.cb.get()));
                n0VarA2.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(o4Var.c(), da.c(w1Var3), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) o4Var.W1.get(), (dagger.b) o4Var.A.f27364a));
                n0VarA2.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
                return in.swiggy.android.food.pageviewmodels.a0.i(n0VarA2.a());
            case 26:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 28:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 29:
                o4Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(10);
                k0.r(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST);
                k0.r(n0VarA3, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
                k0.B(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
                in.swiggy.android.compose.screen.host.o6.u(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
                in.swiggy.android.compose.screen.host.o6.C(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
                in.swiggy.android.compose.screen.host.o6.B(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
                k0.D(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
                in.swiggy.android.compose.screen.host.o6.D(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
                k0.D(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
                return in.swiggy.android.compose.screen.host.o6.c(n0VarA3, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
            case 30:
                in.swiggy.android.widget.item.meals.d dVar = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) o4Var.A.f27364a, (io.reactivex.internal.disposables.a) l4Var.z.get());
                dVar.f74521e = o4Var.c();
                dVar.f74522f = (in.swiggy.android.dish.impl.a) o4Var.f40057c.G.get();
                w1 w1Var4 = o4Var.b;
                dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var4.K7.get();
                dVar.f74525i = (IFeatureFlags) w1Var4.f40463h.get();
                dVar.f74526j = (SharedPreferences) w1Var4.f40459d.get();
                dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var4.s3.get();
                dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) o4Var.S.get();
                dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) o4Var.f40058d.O.get();
                return dVar;
            case 31:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) o4Var.p1.get();
                aVar2.getClass();
                bVar2.b = aVar2;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) o4Var.p1.get();
                aVar3.getClass();
                bVar3.b = aVar3;
                return ImmutableMap.l(rxWidgetType, bVar2, rxWidgetType2, bVar3);
            case 32:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.cartkit.interfaces.a aVar5 = (in.swiggy.android.cartkit.interfaces.a) l4Var.p.get();
                in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) n4Var.w.get();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar4 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                in.swiggy.android.repositories.interfaces.b bVar5 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                w1 w1Var5 = o4Var.b;
                w1 w1Var6 = o4Var.b;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar, jVar, iVar, aVar4, aVar5, kVar2, bVar4, bVar5, sharedPreferences, new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var5.f40463h.get()), (ICartServiceProvider) n4Var.z.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) o4Var.f40066l.get(), (in.swiggy.android.dishkit.interfaces.a) o4Var.S.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) l4Var.z.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var6.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var6.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) l4Var.O.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 33:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) o4Var.p1.get();
                aVar7.getClass();
                aVar6.b = aVar7;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) o4Var.p1.get();
                aVar9.getClass();
                aVar8.b = aVar9;
                return ImmutableMap.l(rxWidgetType3, aVar6, rxWidgetType4, aVar8);
            case 34:
                o4Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(8);
                RxWidgetType rxWidgetType5 = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                o4 o4Var2 = o4Var.f40059e;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar2 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) o4Var2.p1.get();
                aVar10.getClass();
                cVar2.b = aVar10;
                n0VarA4.b(rxWidgetType5, cVar2);
                RxWidgetType rxWidgetType6 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) o4Var2.p1.get();
                aVar11.getClass();
                cVar3.b = aVar11;
                n0VarA4.b(rxWidgetType6, cVar3);
                k0.s(n0VarA4, RxWidgetType.FAVOURITE_DLS_CHICLET);
                RxWidgetType rxWidgetType7 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) o4Var2.p1.get();
                aVar12.getClass();
                cVar4.b = aVar12;
                n0VarA4.b(rxWidgetType7, cVar4);
                RxWidgetType rxWidgetType8 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) o4Var2.p1.get();
                aVar13.getClass();
                cVar5.b = aVar13;
                n0VarA4.b(rxWidgetType8, cVar5);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA4, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                RxWidgetType rxWidgetType9 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) o4Var2.p1.get();
                aVar14.getClass();
                cVar6.b = aVar14;
                n0VarA4.b(rxWidgetType9, cVar6);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) o4Var2.p1.get(), n0VarA4, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(2));
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                o4Var.getClass();
                com.google.common.collect.n0 n0VarA5 = ImmutableMap.a(8);
                m0.B(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA5, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA5, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA5, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA5, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA5, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA5, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 36:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar15 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 24);
                w1 w1Var7 = o4Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar15, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var7.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get(), o4Var.V1, (IFeatureFlags) w1Var7.f40463h.get(), dagger.internal.b.a(w1Var7.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var7.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var7.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var7.r.get(), (SharedPreferences) w1Var7.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var7.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var7.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var7.Y.get(), o4Var.f40058d.O, w1Var7.P0(), (in.swiggy.android.analytics.impl.a) w1Var7.Q.get(), w1Var7.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), dagger.internal.b.a(w1Var7.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) o4Var.Y.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var7.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var7.Z.get(), w1Var7.n0(), w1Var7.H(), w1Var7.J0(), (in.swiggy.android.imCart.u) w1Var7.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) o4Var.f40057c.w.get(), (in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var7.y9.get(), w1Var7.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var7.o.get(), (in.swiggy.android.apputils.c0) w1Var7.s3.get()));
            case 37:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) n4Var.w.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) l4Var.z.get());
            case 38:
                return new in.swiggy.android.listingkit.utils.f(o4Var.f());
            case 39:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 40:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case RequestError.NO_DEV_KEY /* 41 */:
                return l0.a();
            case 42:
                w1 w1Var8 = o4Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var8.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var8.r.get()));
            case 43:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) n4Var.w.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 44:
                Map mapG = o4Var.g();
                in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                mapG.getClass();
                return new in.swiggy.android.listingkit.widgets.c("menu", mapG, bVarT);
            case 45:
                return new in.swiggy.android.viewmodelfactoryutils.l(ImmutableSet.u((in.swiggy.android.viewmodelfactoryutils.e) o4Var.Q2.get(), (in.swiggy.android.viewmodelfactoryutils.e) o4Var.W2.get(), (in.swiggy.android.viewmodelfactoryutils.e) o4Var.X2.get(), (in.swiggy.android.viewmodelfactoryutils.e) o4Var.Z2.get(), (in.swiggy.android.viewmodelfactoryutils.e) o4Var.i3.get(), (in.swiggy.android.viewmodelfactoryutils.e) o4Var.j3.get(), (in.swiggy.android.viewmodelfactoryutils.e) o4Var.l3.get()), ImmutableMap.k(), w1Var.t(), (String) o4Var.f40061g.get());
            case 46:
                return new in.swiggy.android.menupage.factories.h((in.swiggy.android.listingkit.interfaces.e) o4Var.z2.get(), (in.swiggy.android.menupage.factories.providers.a) o4Var.y2.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.menucommons.datamodel.h1) n4Var.A.get(), o4Var.b(), o4Var.a(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) o4Var.L2.f27364a, (dagger.b) o4Var.M2.f27364a, (dagger.b) o4Var.N2.f27364a, (dagger.b) o4Var.O2.f27364a, (dagger.b) o4Var.P2.f27364a);
            case 47:
                return new l7((String) o4Var.f40061g.get(), (in.swiggy.android.menupage.factories.providers.a) o4Var.y2.get(), (in.swiggy.android.menucommons.datamodel.h1) o4Var.f40057c.A.get());
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                String str2 = (String) o4Var.f40061g.get();
                str2.getClass();
                return new in.swiggy.android.menupage.factories.providers.a(str2);
            case 49:
                return new in.swiggy.android.feature.landing.analytics.c((String) o4Var.f40061g.get(), 3);
            case 50:
                String str3 = (String) o4Var.f40061g.get();
                str3.getClass();
                return new in.swiggy.android.feature.landing.analytics.a(str3, "", "dish_view", 1);
            case 51:
                return new in.swiggy.dls.componentkit.menuitem.usecase.a();
            case 52:
                return new in.swiggy.android.dish.badge.d(dagger.internal.b.a(o4Var.c1), dagger.internal.b.a(o4Var.w), dagger.internal.b.a(o4Var.z), dagger.internal.b.a(o4Var.x), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(o4Var.y), dagger.internal.b.a(w1Var.o9), dagger.internal.b.a(w1Var.p9));
            case 53:
                return new in.swiggy.android.menupage.factories.b((in.swiggy.android.listingkit.interfaces.e) o4Var.A2.get(), (in.swiggy.android.menucommons.datamodel.h1) n4Var.A.get(), (String) o4Var.f40061g.get(), (in.swiggy.android.menupage.factories.providers.a) o4Var.y2.get(), (io.reactivex.internal.disposables.a) l4Var.z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) o4Var.M2.f27364a, (dagger.b) o4Var.R2.f27364a, (dagger.b) o4Var.S2.f27364a, (dagger.b) o4Var.T2.f27364a, (dagger.b) o4Var.U2.f27364a, (dagger.b) o4Var.V2.f27364a, (dagger.b) o4Var.J2.f27364a, (dagger.b) o4Var.K2.f27364a, (ICartServiceProvider) n4Var.z.get());
            case 54:
                in.swiggy.android.viewmodelfactories.c cVar7 = new in.swiggy.android.viewmodelfactories.c((in.swiggy.android.listingkit.interfaces.e) o4Var.A2.get(), (in.swiggy.android.listingkit.interfaces.e) o4Var.B2.get(), (dagger.b) o4Var.C2.f27364a, (dagger.b) o4Var.D2.f27364a, (dagger.b) o4Var.E2.f27364a, (dagger.b) o4Var.F2.f27364a, (dagger.b) o4Var.G2.f27364a, (io.reactivex.internal.disposables.a) l4Var.z.get(), (dagger.b) o4Var.H2.f27364a, (dagger.b) o4Var.I2.f27364a, (dagger.b) o4Var.J2.f27364a, (dagger.b) o4Var.K2.f27364a, (ICartServiceProvider) n4Var.z.get(), (IFeatureFlags) w1Var.f40463h.get());
                dagger.internal.b.a(o4Var.b.l3);
                return cVar7;
            case 55:
                return new in.swiggy.android.menupage.factories.f((in.swiggy.android.listingkit.interfaces.e) o4Var.z2.get(), (in.swiggy.android.menupage.factories.providers.a) o4Var.y2.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.menucommons.datamodel.h1) n4Var.A.get(), o4Var.b(), (dagger.b) o4Var.Y2.f27364a, (dagger.b) o4Var.M2.f27364a);
            case 56:
                return new in.swiggy.android.menupage.factories.e((in.swiggy.android.listingkit.interfaces.e) o4Var.z2.get(), (dagger.b) o4Var.M2.f27364a, (in.swiggy.android.menucommons.datamodel.h1) n4Var.A.get(), (dagger.b) o4Var.c3.f27364a, (dagger.b) o4Var.f3.f27364a, (dagger.b) o4Var.g3.f27364a, (dagger.b) o4Var.h3.f27364a, (in.swiggy.grouporder.m) w1Var.w3.get(), (in.swiggy.grouporder.a) w1Var.V1.get(), (in.swiggy.grouporder.analytics.a) l4Var.K.get(), (io.reactivex.internal.disposables.a) l4Var.z.get(), (FlowContext) n4Var.u.get());
            case 57:
                return new in.swiggy.android.discovery.scheduler.a();
            case 58:
                dagger.internal.e eVar4 = o4Var.f40062h;
                w1 w1Var9 = o4Var.b;
                in.swiggy.android.feature.listing.factories.c cVar8 = new in.swiggy.android.feature.listing.factories.c((in.swiggy.android.listingkit.interfaces.e) eVar4.get(), (dagger.b) o4Var.f40065k.f27364a, (dagger.b) o4Var.n.f27364a, (dagger.b) o4Var.o.f27364a, (dagger.b) o4Var.p.f27364a, (String) o4Var.f40061g.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) n4Var.w.get(), (in.swiggy.android.mndutils.interfaces.p) n4Var.v.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) l4Var.z.get(), (String) o4Var.q.get(), (String) o4Var.r.get(), (dagger.b) o4Var.Z1.f27364a, (dagger.b) o4Var.a2.f27364a, (dagger.b) o4Var.d2.f27364a, (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) l4Var.R.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) o4Var.X1.f27364a, (dagger.b) o4Var.Y1.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) o4Var.e2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) o4Var.f2.f27364a)), o4Var.h(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) o4Var.h2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) o4Var.i2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) o4Var.j2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) o4Var.m2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) o4Var.n2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) o4Var.o2.f27364a)), o4Var.i(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) o4Var.r2.f27364a, (dagger.b) o4Var.s2.f27364a)), dagger.internal.b.a(o4Var.t2), (dagger.b) o4Var.u2.f27364a, (dagger.b) o4Var.v2.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) o4Var.w2.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var9.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var9.f40465j.get()), new in.swiggy.android.listingkit.utils.f(o4Var.f()));
                cVar8.W = (in.swiggy.android.apputils.d0) w1Var9.l3.get();
                return cVar8;
            case 59:
                return new in.swiggy.android.menupage.factories.g((dagger.b) o4Var.k3.f27364a, 1);
            case 61:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(o4Var.f40063i), dagger.internal.b.a(o4Var.o3));
            case 62:
                o4Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return new MutableLiveData();
            case 64:
                BusinessLine businessLine = BusinessLine.Food;
                com.facebook.appevents.internal.e.i(businessLine);
                return businessLine;
            case 65:
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar6 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) o4Var.y3.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                o4Var.e(bVar6);
                return bVar6;
            case 66:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) o4Var.w2.f27364a));
            case 67:
                return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) o4Var.w3.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 68:
                in.swiggy.android.instamart.api.b bVarG = w1Var.G();
                dagger.internal.e eVar5 = o4Var.u3;
                w1 w1Var10 = o4Var.b;
                return new in.swiggy.android.instamart.repository.e(bVarG, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar5.get(), (in.swiggy.android.analytics.newrelic.b) w1Var10.f40465j.get()), (in.swiggy.android.tejas.api.c) o4Var.v3.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var10.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(false, 3), (IFeatureFlags) w1Var.f40463h.get());
            case 69:
                return da.b((fa) w1Var.r8.get());
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return i9.h((fa) w1Var.r8.get());
            case 71:
                return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) o4Var.w3.get());
            case 72:
                return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 73:
                return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 74:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 75:
                return new in.swiggy.android.clusterwidget.masthead.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (BusinessLine) o4Var.r3.get(), (SharedPreferences) w1Var.f40459d.get(), (DiscoveryType) o4Var.B3.get(), ((Boolean) o4Var.C3.get()).booleanValue(), (Boolean) o4Var.D3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.clusterwidget.masthead.d) l4Var.U.get());
            case 76:
                DiscoveryType discoveryType = DiscoveryType.INVALID;
                com.facebook.appevents.internal.e.i(discoveryType);
                return discoveryType;
            case 77:
                return Boolean.FALSE;
            case 79:
                return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) o4Var.w3.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) o4Var.f40064j.get());
            case 81:
                return new in.swiggy.android.widget.inlineFilters.utils.a();
            default:
                defpackage.e.d(i5);
                return null;
        }
    }

    private final Object d() {
        u5 u5Var = (u5) this.f40611e;
        y0 y0Var = (y0) this.f40610d;
        w5 w5Var = (w5) this.f40612f;
        int i2 = 3;
        int i3 = 4;
        int i4 = 2;
        int i5 = 1;
        int i6 = 0;
        w1 w1Var = this.b;
        int i7 = this.f40609c;
        switch (i7) {
            case 0:
                return new in.swiggy.android.searchlandingkit.repository.a((in.swiggy.android.searchlandingkit.db.a) w1Var.Nb.get(), w5Var.e());
            case 1:
                w5Var.getClass();
                y0 y0Var2 = w5Var.f40506c;
                Retrofit retrofit = (Retrofit) y0Var2.b.k2.get();
                in.swiggy.android.tejas.feature.search.api.c cVar = in.swiggy.android.tejas.feature.search.api.c.INSTANCE;
                ISearchSuggestionsApi iSearchSuggestionsApi = (ISearchSuggestionsApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, ISearchSuggestionsApi.class);
                in.swiggy.android.tejas.feature.search.api.e eVarA = y0Var2.a();
                in.swiggy.android.tejas.feature.search.api.e eVarA2 = y0Var2.a();
                in.swiggy.android.tejas.feature.search.api.e eVarA3 = y0Var2.a();
                in.swiggy.android.tejas.feature.search.api.e eVarA4 = y0Var2.a();
                in.swiggy.android.tejas.feature.search.api.b bVar = new in.swiggy.android.tejas.feature.search.api.b((in.swiggy.android.commons.utils.a) w5Var.b.f40467l.get(), (IAipSearchAPI) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) y0Var2.b.Z2.get(), IAipSearchAPI.class));
                u5 u5Var2 = w5Var.f40507d;
                return new in.swiggy.android.searchlanding.repository.a(new in.swiggy.android.tejas.feature.search.c(iSearchSuggestionsApi, eVarA, eVarA2, eVarA3, eVarA4, bVar, (in.swiggy.android.tejas.commons.transformers.c) u5Var2.a2.get(), (in.swiggy.android.tejas.api.c) u5Var2.b2.get(), (in.swiggy.android.tejas.commons.transformers.c) u5Var2.j2.get(), new in.swiggy.android.tejas.e()));
            case 2:
                ImmutableSet immutableSetQ = ImmutableSet.q((in.swiggy.android.viewmodelfactoryutils.e) w5Var.r2.get(), (in.swiggy.android.viewmodelfactoryutils.e) w5Var.s2.get());
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(9);
                n0VarA.b(TextBannerEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) w5Var.t2.f27364a, (String) w5Var.f40511h.get(), 2));
                n0VarA.b(DinersoneRestaurantEntity.class, new in.swiggy.android.widget_item_ticket_info.factories.b((dagger.b) w5Var.u2.f27364a, (String) w5Var.f40511h.get(), (in.swiggy.android.listingkit.interfaces.e) w5Var.v2.get()));
                dagger.b bVar2 = (dagger.b) w5Var.w2.f27364a;
                w1 w1Var2 = w5Var.b;
                n0VarA.b(in.swiggy.android.tejas.feature.floatingprogressbutton.model.c.class, new in.swiggy.android.widget_item_floating_progress_button.factories.a(bVar2, (in.swiggy.android.mvvm.services.k) w1Var2.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), (String) w5Var.f40511h.get()));
                n0VarA.b(BookingDataEntity.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) w5Var.x2.f27364a, (String) w5Var.f40511h.get(), 0));
                n0VarA.b(in.swiggy.android.tejas.feature.container.model.a.class, new in.swiggy.android.widget_item_booking_card.factories.a((dagger.b) w5Var.z2.f27364a, (String) w5Var.f40511h.get(), 1));
                n0VarA.b(EntityTileListingCardEntity.class, new in.swiggy.android.widget_item_entity_tile.factories.b((in.swiggy.android.apputils.d0) w1Var2.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), (dagger.b) w5Var.B.f27364a, (dagger.b) w5Var.D.f27364a, (dagger.b) w5Var.C.f27364a, (String) w5Var.f40511h.get()));
                n0VarA.b(DineoutRestaurantBigTileEntity.class, w5Var.a());
                n0VarA.b(DineoutRestaurantCollectionEntity.class, new in.swiggy.android.dodineoutwidgets.factories.d((in.swiggy.android.commons.utils.contextservice.c) w1Var2.t.get(), (in.swiggy.android.listingkit.interfaces.k) w5Var.f40506c.f40589g.get(), (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get(), w5Var.a(), w5Var.b()));
                n0VarA.b(DineoutRestaurantSmallTileEntity.class, w5Var.b());
                return new in.swiggy.android.viewmodelfactoryutils.l(immutableSetQ, n0VarA.a(), w1Var.t(), (String) w5Var.f40511h.get());
            case 3:
                dagger.internal.e eVar = w5Var.f40512i;
                w1 w1Var3 = w5Var.b;
                in.swiggy.android.feature.listing.factories.c cVar2 = new in.swiggy.android.feature.listing.factories.c((in.swiggy.android.listingkit.interfaces.e) eVar.get(), (dagger.b) w5Var.f40515l.f27364a, (dagger.b) w5Var.n.f27364a, (dagger.b) w5Var.o.f27364a, (dagger.b) w5Var.p.f27364a, (String) w5Var.f40511h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.mndutils.interfaces.p) y0Var.f40588f.get(), (SharedPreferences) w1Var.f40459d.get(), (io.reactivex.internal.disposables.a) w5Var.q.get(), (String) w5Var.r.get(), (String) u5Var.x2.get(), (dagger.b) w5Var.V1.f27364a, (dagger.b) w5Var.W1.f27364a, (dagger.b) w5Var.X1.f27364a, (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (MutableLiveData) y0Var.u.get(), w1Var.j0(), w1Var.i0(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) w5Var.T1.f27364a, (dagger.b) w5Var.U1.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) w5Var.Y1.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) w5Var.Z1.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(w5Var.c(), (dagger.b) w5Var.a2.f27364a, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) w5Var.C1.get(), (in.swiggy.android.listingkit.interfaces.k) w5Var.f40506c.f40589g.get(), (in.swiggy.android.gridsectionfactory.view.a) w5Var.f40513j.get(), dagger.internal.b.a(w1Var3.E3), dagger.internal.b.a(w1Var3.La), (SharedPreferences) w1Var3.I.get())), ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) w5Var.b2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) w5Var.c2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) w5Var.d2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) w5Var.g2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) w5Var.h2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) w5Var.i2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var3.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get(), (in.swiggy.android.mvvm.services.k) w1Var3.r.get(), (dagger.b) w5Var.j2.f27364a, (dagger.b) w5Var.k2.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) w5Var.l2.f27364a, (dagger.b) w5Var.m2.f27364a)), dagger.internal.b.a(w5Var.n2), (dagger.b) w5Var.o2.f27364a, (dagger.b) w5Var.p2.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) w5Var.q2.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var3.f40465j.get()), new in.swiggy.android.listingkit.utils.f(w5Var.d()));
                cVar2.W = (in.swiggy.android.apputils.d0) w1Var3.l3.get();
                return cVar2;
            case 4:
                return new in.swiggy.android.mxn.analytics.c((String) w5Var.f40511h.get());
            case 5:
                in.swiggy.android.searchlanding.y yVar = w5Var.f40505a;
                yVar.getClass();
                SearchEntryPoint searchEntryPoint = yVar.v;
                searchEntryPoint.getClass();
                int i8 = in.swiggy.android.searchutils.b.b[searchEntryPoint.ordinal()];
                if (i8 == 1) {
                    return "DO-presearch";
                }
                if (i8 == 2) {
                    return "DO-Event-presearch";
                }
                if (i8 == 3) {
                    return "store-menu-pre-search-instamart";
                }
                if (i8 != 4) {
                    return i8 != 5 ? "presearch" : "presearch-gifting";
                }
                return "irctc_food_screen";
            case 6:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) w5Var.f40513j.get());
            case 7:
                w5Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(16);
                n0VarA2.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA2, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA2, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA2, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA2, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA2.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                n0VarA2.b(in.swiggy.android.dodineoutwidgets.di.a.class, in.swiggy.android.dagger.gifting.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA2.a());
            case 8:
            case 10:
                return null;
            case 9:
                in.swiggy.android.searchlanding.y yVar2 = w5Var.f40505a;
                yVar2.getClass();
                in.swiggy.android.searchcommons.n nVar = yVar2.f63530k;
                com.facebook.appevents.internal.e.i(nVar);
                return nVar;
            case 11:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 12:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 13:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 14:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 15:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 16:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 17:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 18:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 20:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 21:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 22:
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) w5Var.f40511h.get(), dagger.internal.b.a(w5Var.b.N), (String) w5Var.f40511h.get());
            case 23:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 24:
                w5Var.getClass();
                w1 w1Var4 = w5Var.b;
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(18);
                in.swiggy.android.dovoucher.factory.a aVar = new in.swiggy.android.dovoucher.factory.a(0);
                aVar.b = (dagger.b) w5Var.Z.f27364a;
                in.swiggy.android.widget.griddishfirst.b bVarN = in.swiggy.android.compose.screen.host.o6.n(n0VarA3, GridSkuCollectionsSection.class, aVar);
                bVarN.f73057c = (dagger.b) w5Var.p0.f27364a;
                bVarN.f73058d = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                bVarN.b = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                n0VarA3.b(GridDishFirstSection.class, bVarN);
                in.swiggy.android.widget.grid.meals.b bVar3 = new in.swiggy.android.widget.grid.meals.b((in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get());
                bVar3.f72382c = (dagger.b) w5Var.A0.f27364a;
                in.swiggy.android.dovoucher.factory.a aVarV = l0.v(n0VarA3, GridMealsSection.class, bVar3);
                aVarV.b = (dagger.b) w5Var.c1.f27364a;
                in.swiggy.android.widget.grid.rxcards.similar.a aVarW = l0.w(n0VarA3, in.swiggy.android.tejas.feature.home.grid.model.restaurants.a.class, aVarV);
                aVarW.b = (dagger.b) w5Var.e1.f27364a;
                aVarW.f73018c = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                aVarW.f73019d = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                aVarW.f73020e = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                in.swiggy.android.widget.grid.rxcards.favourite.a aVarA = m0.A(n0VarA3, GridSimilarRestaurantSection.class, aVarW);
                aVarA.f72949a = (dagger.b) w5Var.p1.f27364a;
                aVarA.b = (dagger.b) w5Var.x1.f27364a;
                aVarA.f72950c = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
                aVarA.f72951d = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
                aVarA.f72952e = (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get();
                aVarA.f72953f = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var4.Z.get();
                aVarA.f72954g = (in.swiggy.android.commonsui.utils.dls.j) w1Var4.K7.get();
                aVarA.f72955h = (in.swiggy.android.commonsui.utils.dls.i) w1Var4.L7.get();
                aVarA.f72956i = (in.swiggy.android.repositories.interfaces.b) w1Var4.f40466k.get();
                aVarA.f72957j = (SharedPreferences) w1Var4.f40459d.get();
                in.swiggy.android.dovoucher.factory.a aVarJ = com.swiggy.assure.v1.x0.j(n0VarA3, in.swiggy.android.tejas.feature.home.grid.model.favourite.b.class, aVarA);
                aVarJ.b = (dagger.b) w5Var.y1.f27364a;
                n0VarA3.b(GridGenericDinersoneRestaurantSection.class, aVarJ);
                n0VarA3.b(in.swiggy.android.tejas.commons.instamart.grid.models.a.class, new in.swiggy.android.widget.grid.meals.b(da.c(w1Var4), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) w5Var.C1.get()));
                n0VarA3.b(GridCategoryCollectionSection.class, new in.swiggy.android.widget.instamart.grid.factory.a((in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) w5Var.C1.get()));
                n0VarA3.b(CompositeCardSection.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) w5Var.C1.get(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), da.c(w1Var4)));
                n0VarA3.b(in.swiggy.android.tejas.im.multicategory.models.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) w5Var.C1.get(), 0));
                y0 y0Var3 = w5Var.f40506c;
                n0VarA3.b(in.swiggy.android.tejas.im.topPicks.c.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.listingkit.interfaces.k) y0Var3.f40589g.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) w5Var.C1.get(), w5Var.d()));
                n0VarA3.b(in.swiggy.android.tejas.im.valuePerception.a.class, new in.swiggy.android.widget.instamart.grid.factory.d((in.swiggy.android.commonsui.utils.dls.j) w1Var4.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var4.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), w1Var4.n0(), dagger.internal.b.a(w1Var4.Y), (in.swiggy.android.listingkit.interfaces.k) y0Var3.f40589g.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) w5Var.C1.get(), w5Var.d()));
                n0VarA3.b(in.swiggy.android.tejas.im.prebook.b.class, new in.swiggy.android.widget.instamart.grid.factory.b((in.swiggy.android.widget.instamart.item.kit.dependencies.a) w5Var.C1.get(), 1));
                n0VarA3.b(in.swiggy.android.tejas.im.reels.models.b.class, new in.swiggy.android.widget.griddishfirst.b((in.swiggy.android.widget.instamart.item.component.reels.c) w1Var4.bb.get(), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) w5Var.C1.get(), (in.swiggy.android.instamart.repository.d) w1Var4.cb.get()));
                n0VarA3.b(in.swiggy.android.tejas.im.dynamicItemCard.a.class, new in.swiggy.android.widget.grid.rxcards.similar.a(w5Var.c(), da.c(w1Var4), (in.swiggy.android.widget.instamart.item.kit.dependencies.a) w5Var.C1.get(), (dagger.b) w5Var.A.f27364a));
                n0VarA3.b(in.swiggy.android.feature.home.bookinghud.b.class, new in.swiggy.android.feature.home.bookinghud.e());
                n0VarA3.b(DineoutRestaurantSection.class, new in.swiggy.android.dodineoutwidgets.factories.l((in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var3.f40589g.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var4.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var4.L7.get(), (in.swiggy.android.repositories.interfaces.a) w1Var4.o.get(), (in.swiggy.android.mvvm.services.k) w1Var4.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var4.x9.get(), new in.swiggy.android.web.intentChooser.b((in.swiggy.android.analytics.interfaces.a) w1Var4.N.get(), new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b((in.swiggy.android.analytics.interfaces.a) w1Var4.N.get())), (in.swiggy.android.apputils.d0) w1Var4.l3.get()));
                return in.swiggy.android.food.pageviewmodels.a0.i(n0VarA3.a());
            case 25:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 26:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 28:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 29:
                w5Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(10);
                k0.r(n0VarA4, WidgetType.WIDGET_TYPE_DISH_FIRST);
                k0.r(n0VarA4, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
                k0.B(n0VarA4, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
                in.swiggy.android.compose.screen.host.o6.u(n0VarA4, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
                in.swiggy.android.compose.screen.host.o6.C(n0VarA4, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
                in.swiggy.android.compose.screen.host.o6.B(n0VarA4, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
                k0.D(n0VarA4, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
                in.swiggy.android.compose.screen.host.o6.D(n0VarA4, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
                k0.D(n0VarA4, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
                return in.swiggy.android.compose.screen.host.o6.c(n0VarA4, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
            case 30:
                in.swiggy.android.widget.item.meals.d dVar = new in.swiggy.android.widget.item.meals.d((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) w5Var.A.f27364a, (io.reactivex.internal.disposables.a) w5Var.q.get());
                dVar.f74521e = w5Var.c();
                u5 u5Var3 = w5Var.f40507d;
                dVar.f74522f = (in.swiggy.android.dish.impl.a) u5Var3.e1.get();
                w1 w1Var5 = w5Var.b;
                dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get();
                dVar.f74525i = (IFeatureFlags) w1Var5.f40463h.get();
                dVar.f74526j = (SharedPreferences) w1Var5.f40459d.get();
                dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var5.s3.get();
                dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) u5Var3.y2.get();
                dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) u5Var3.z.get();
                return dVar;
            case 31:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) w5Var.C0.get();
                aVar2.getClass();
                bVar4.b = aVar2;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) w5Var.C0.get();
                aVar3.getClass();
                bVar5.b = aVar3;
                return ImmutableMap.l(rxWidgetType, bVar4, rxWidgetType2, bVar5);
            case 32:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.cartkit.interfaces.a aVar5 = (in.swiggy.android.cartkit.interfaces.a) u5Var.H.get();
                in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar6 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                in.swiggy.android.repositories.interfaces.b bVar7 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                w1 w1Var6 = w5Var.b;
                w1 w1Var7 = w5Var.b;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar3, jVar, iVar, aVar4, aVar5, kVar2, bVar6, bVar7, sharedPreferences, new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var6.f40463h.get()), (ICartServiceProvider) y0Var.f40593k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) w5Var.f40516m.get(), (in.swiggy.android.dishkit.interfaces.a) u5Var.y2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) w5Var.q.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var7.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var7.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) u5Var.z.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 33:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) w5Var.C0.get();
                aVar7.getClass();
                aVar6.b = aVar7;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i6);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) w5Var.C0.get();
                aVar9.getClass();
                aVar8.b = aVar9;
                return ImmutableMap.l(rxWidgetType3, aVar6, rxWidgetType4, aVar8);
            case 34:
                w5Var.getClass();
                com.google.common.collect.n0 n0VarA5 = ImmutableMap.a(8);
                RxWidgetType rxWidgetType5 = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                w5 w5Var2 = w5Var.f40508e;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i6);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) w5Var2.C0.get();
                aVar10.getClass();
                cVar4.b = aVar10;
                n0VarA5.b(rxWidgetType5, cVar4);
                RxWidgetType rxWidgetType6 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) w5Var2.C0.get();
                aVar11.getClass();
                cVar5.b = aVar11;
                n0VarA5.b(rxWidgetType6, cVar5);
                k0.s(n0VarA5, RxWidgetType.FAVOURITE_DLS_CHICLET);
                RxWidgetType rxWidgetType7 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) w5Var2.C0.get();
                aVar12.getClass();
                cVar6.b = aVar12;
                n0VarA5.b(rxWidgetType7, cVar6);
                RxWidgetType rxWidgetType8 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) w5Var2.C0.get();
                aVar13.getClass();
                cVar7.b = aVar13;
                n0VarA5.b(rxWidgetType8, cVar7);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA5, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                RxWidgetType rxWidgetType9 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) w5Var2.C0.get();
                aVar14.getClass();
                cVar8.b = aVar14;
                n0VarA5.b(rxWidgetType9, cVar8);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) w5Var2.C0.get(), n0VarA5, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(2));
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                w5Var.getClass();
                com.google.common.collect.n0 n0VarA6 = ImmutableMap.a(8);
                m0.B(n0VarA6, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA6, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA6, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA6, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA6, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA6, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA6, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA6, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 36:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar15 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 24);
                w1 w1Var8 = w5Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar15, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var8.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var8.t.get(), w5Var.A1, (IFeatureFlags) w1Var8.f40463h.get(), dagger.internal.b.a(w1Var8.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var8.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var8.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var8.r.get(), (SharedPreferences) w1Var8.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var8.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var8.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var8.Y.get(), w5Var.f40507d.z, w1Var8.P0(), (in.swiggy.android.analytics.impl.a) w1Var8.Q.get(), w1Var8.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var8.N.get(), dagger.internal.b.a(w1Var8.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) w5Var.W.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var8.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var8.Z.get(), w1Var8.n0(), w1Var8.H(), w1Var8.J0(), (in.swiggy.android.imCart.u) w1Var8.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) w5Var.f40506c.f40589g.get(), (in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var8.y9.get(), w1Var8.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var8.o.get(), (in.swiggy.android.apputils.c0) w1Var8.s3.get()));
            case 37:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) w5Var.q.get());
            case 38:
                return new in.swiggy.android.listingkit.utils.f(w5Var.d());
            case 39:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 40:
                return l0.a();
            case RequestError.NO_DEV_KEY /* 41 */:
                w1 w1Var9 = w5Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var9.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var9.r.get()));
            case 42:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 43:
                return new in.swiggy.android.feature.search.aisuggestions.c((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (String) w5Var.f40511h.get());
            case 44:
                return new in.swiggy.android.mxn.analytics.c((String) w5Var.f40511h.get());
            case 45:
                in.swiggy.android.searchlanding.q qVar = new in.swiggy.android.searchlanding.q();
                qVar.f55574a = "landing_search_error";
                w1 w1Var10 = w5Var.b;
                qVar.b = dagger.internal.b.a(w1Var10.f40465j);
                qVar.f55575c = (in.swiggy.android.commons.utils.contextservice.c) w1Var10.t.get();
                qVar.f63713d = (in.swiggy.android.analytics.interfaces.a) w1Var10.N.get();
                return qVar;
            case 46:
                return new in.swiggy.android.imCart.utils.b((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.instamart.provider.a) w1Var.Ca.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.imCart.utils.c) w1Var.D3.get(), (IFeatureFlags) w1Var.f40463h.get());
            default:
                defpackage.e.d(i7);
                return null;
        }
    }

    private final Object e() {
        String str;
        y0 y0Var = (y0) this.f40610d;
        u5 u5Var = (u5) this.f40611e;
        y5 y5Var = (y5) this.f40612f;
        int i2 = 2;
        int i3 = 1;
        int i4 = 3;
        int i5 = 0;
        w1 w1Var = this.b;
        int i6 = this.f40609c;
        switch (i6) {
            case 0:
                return in.swiggy.android.feature.collection.module.a.q(y5Var.f40637a);
            case 1:
                return new in.swiggy.android.viewmodelfactoryutils.l(y5Var.o(), y5Var.m(), w1Var.t(), (String) y5Var.f40641f.get());
            case 2:
                in.swiggy.android.viewmodelfactories.c cVar = new in.swiggy.android.viewmodelfactories.c((in.swiggy.android.listingkit.interfaces.e) y5Var.f40642g.get(), (in.swiggy.android.listingkit.interfaces.e) y5Var.f40643h.get(), (dagger.b) y5Var.f40644i.get(), (dagger.b) y5Var.f40645j.get(), (dagger.b) y5Var.f40646k.get(), (dagger.b) y5Var.f40648m.get(), (dagger.b) y5Var.n.get(), (io.reactivex.internal.disposables.a) y5Var.o.get(), (dagger.b) y5Var.p.get(), (dagger.b) y5Var.q.get(), (dagger.b) y5Var.x.get(), (dagger.b) y5Var.z.get(), (ICartServiceProvider) y0Var.f40593k.get(), (IFeatureFlags) w1Var.f40463h.get());
                dagger.internal.b.a(y5Var.b.l3);
                return cVar;
            case 3:
                return new in.swiggy.android.commonapp.search.compose.result.l0(3);
            case 4:
                return in.swiggy.android.feature.collection.module.a.i(y5Var.f40637a);
            case 5:
                in.swiggy.android.searchresults.o0 o0Var = y5Var.f40637a;
                o0Var.getClass();
                return o0Var;
            case 6:
                in.swiggy.android.searchresults.o0 o0Var2 = y5Var.f40637a;
                o0Var2.getClass();
                in.swiggy.android.searchcommons.n nVar = o0Var2.f63530k;
                com.facebook.appevents.internal.e.i(nVar);
                return nVar;
            case 7:
                return new in.swiggy.dls.componentkit.menuitem.usecase.a();
            case 8:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 9:
                return new in.swiggy.android.dish.badge.d(dagger.internal.b.a(y5Var.s), dagger.internal.b.a(y5Var.t), dagger.internal.b.a(y5Var.u), dagger.internal.b.a(y5Var.v), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(y5Var.w), dagger.internal.b.a(w1Var.o9), dagger.internal.b.a(w1Var.p9));
            case 10:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 11:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 12:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.get());
            case 13:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 14:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
            case 15:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 16:
                in.swiggy.android.feature.listing.factories.f fVarH = in.swiggy.android.discovery.utils.cache.k.h((in.swiggy.android.listingkit.interfaces.e) y5Var.B.get(), (in.swiggy.android.listingkit.interfaces.e) y5Var.C.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) y5Var.f40641f.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) y5Var.D.get(), (dagger.b) y5Var.K.get(), (dagger.b) y5Var.J.get(), (dagger.b) y5Var.L.get(), (dagger.b) y5Var.M.get(), (dagger.b) y5Var.O.get(), (dagger.b) y5Var.P.get(), (dagger.b) y5Var.Q.get(), (dagger.b) u5Var.C.get(), (dagger.b) y5Var.R.get(), (dagger.b) y5Var.S.get(), (dagger.b) y5Var.T.get(), (dagger.b) y5Var.U.get(), (dagger.b) y5Var.V.get(), (dagger.b) y5Var.W.get(), (dagger.b) y5Var.X.get(), (dagger.b) y5Var.Y.get(), (dagger.b) y5Var.Z.get(), (dagger.b) y5Var.c0.get(), (dagger.b) y5Var.p0.get(), (dagger.b) y5Var.A0.get(), (dagger.b) y5Var.C0.get(), (dagger.b) y5Var.c1.get(), (dagger.b) y5Var.e1.get(), (dagger.b) y5Var.g1.get(), (dagger.b) y5Var.p1.get(), (dagger.b) y5Var.T1.get(), (dagger.b) y5Var.U1.get(), (dagger.b) y5Var.V1.get(), (dagger.b) y5Var.W1.get(), (dagger.b) y5Var.X1.get(), (dagger.b) y5Var.Z1.get(), (dagger.b) y5Var.a2.get(), (dagger.b) y5Var.b2.get(), (dagger.b) y5Var.c2.get(), (dagger.b) y5Var.f2.get(), (dagger.b) y5Var.i2.get(), (dagger.b) y5Var.j2.get(), (dagger.b) y5Var.k2.get(), dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) y5Var.m2.get(), (dagger.b) y5Var.n2.get(), (dagger.b) y5Var.o2.get(), (dagger.b) y5Var.p2.get());
                y5.b(y5Var, fVarH);
                return fVarH;
            case 17:
                in.swiggy.android.searchresults.o0 o0Var3 = y5Var.f40637a;
                o0Var3.getClass();
                return com.google.common.util.concurrent.c.u(o0Var3);
            case 18:
                return in.swiggy.android.discovery.utils.cache.k.t(y5Var.f40637a);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 20:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 21:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 22:
                String str2 = (String) y5Var.f40641f.get();
                return n0.u(str2, str2);
            case 23:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(y5Var.y1), dagger.internal.b.a(y5Var.A1));
            case 24:
                y5Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(17);
                n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                n0VarA.b(in.swiggy.android.dodineoutwidgets.di.a.class, in.swiggy.android.dagger.gifting.a.e());
                n0VarA.b(x6.class, i9.g());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA.a());
            case 25:
                y5Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 26:
                return new in.swiggy.android.dovoucher.utils.b();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) y5Var.b.G3.get())));
            case 28:
                in.swiggy.android.mndutils.h hVar = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                w1 w1Var2 = y5Var.b;
                return new in.swiggy.android.discovery.usecases.e(hVar, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (SharedPreferences) w1Var2.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) y5Var.f40641f.get(), (Handler) u5Var.E2.get());
            case 29:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 30:
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) y5Var.f40641f.get(), dagger.internal.b.a(y5Var.b.N), (String) y5Var.f40641f.get());
            case 31:
                in.swiggy.android.widget.item.meals.d dVarA = in.swiggy.android.tejas.feature.trackv3.b.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) y5Var.G.get(), (io.reactivex.internal.disposables.a) y5Var.o.get());
                dVarA.f74521e = y5Var.e();
                u5 u5Var2 = y5Var.f40639d;
                dVarA.f74522f = (in.swiggy.android.dish.impl.a) u5Var2.e1.get();
                w1 w1Var3 = y5Var.b;
                dVarA.f74523g = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                dVarA.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get();
                dVarA.f74525i = (IFeatureFlags) w1Var3.f40463h.get();
                dVarA.f74526j = (SharedPreferences) w1Var3.f40459d.get();
                dVarA.f74527k = (in.swiggy.android.apputils.c0) w1Var3.s3.get();
                dVarA.f74520d = (in.swiggy.android.dishkit.interfaces.a) u5Var2.y2.get();
                dVarA.f74528l = (in.swiggy.android.listingkit.handlers.c) u5Var2.z.get();
                return dVarA;
            case 32:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) y5Var.y1.get());
            case 33:
                dagger.internal.e eVar = y5Var.s2;
                w1 w1Var4 = y5Var.b;
                in.swiggy.android.listingkit.interfaces.e eVar2 = (in.swiggy.android.listingkit.interfaces.e) eVar.get();
                dagger.b bVar = (dagger.b) y5Var.t2.f27364a;
                dagger.b bVar2 = (dagger.b) y5Var.u2.f27364a;
                dagger.b bVar3 = (dagger.b) y5Var.v2.f27364a;
                dagger.b bVar4 = (dagger.b) y5Var.w2.f27364a;
                String str3 = (String) y5Var.f40641f.get();
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commonsui.view.fonts.d dVar = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.mvvm.e eVar3 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                in.swiggy.android.mvvm.e eVar4 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get();
                in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) y0Var.f40588f.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                io.reactivex.internal.disposables.a aVar3 = (io.reactivex.internal.disposables.a) y5Var.o.get();
                String str4 = (String) y5Var.x2.get();
                String str5 = (String) u5Var.x2.get();
                dagger.b bVar5 = (dagger.b) y5Var.m3.f27364a;
                dagger.b bVar6 = (dagger.b) y5Var.n3.f27364a;
                dagger.b bVar7 = (dagger.b) y5Var.p3.f27364a;
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar8 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                MutableLiveData mutableLiveData = (MutableLiveData) y0Var.u.get();
                in.swiggy.android.commonsui.utils.w wVarJ0 = w1Var.j0();
                in.swiggy.android.commonsui.utils.p pVarI0 = w1Var.i0();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                dagger.b bVar9 = (dagger.b) y5Var.k3.f27364a;
                dagger.b bVar10 = (dagger.b) y5Var.l3.f27364a;
                ImmutableSet immutableSetP = ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) y5Var.q3.f27364a));
                ImmutableSet immutableSetP2 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) y5Var.r3.f27364a));
                ImmutableSet immutableSetP3 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(y5Var.e(), (dagger.b) y5Var.s3.f27364a, (in.swiggy.android.widget.instamart.item.kit.dependencies.a) y5Var.j3.get(), (in.swiggy.android.listingkit.interfaces.k) y5Var.f40638c.f40589g.get(), (in.swiggy.android.gridsectionfactory.view.a) y5Var.y1.get(), dagger.internal.b.a(w1Var4.E3), dagger.internal.b.a(w1Var4.La), (SharedPreferences) w1Var4.I.get()));
                ImmutableSet immutableSetP4 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) y5Var.t3.f27364a));
                ImmutableSet immutableSetP5 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) y5Var.u3.f27364a));
                ImmutableSet immutableSetP6 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) y5Var.v3.f27364a));
                ImmutableSet immutableSetP7 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) y5Var.z3.f27364a));
                ImmutableSet immutableSetP8 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) y5Var.A3.f27364a));
                ImmutableSet immutableSetP9 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) y5Var.B3.f27364a));
                w1 w1Var5 = y5Var.b;
                in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c(eVar2, bVar, bVar2, bVar3, bVar4, str3, kVar, dVar, aVar, eVar3, eVar4, cVar2, aVar2, kVar2, pVar, sharedPreferences, aVar3, str4, str5, bVar5, bVar6, bVar7, bVar8, mutableLiveData, wVarJ0, pVarI0, iFeatureFlags, bVar9, bVar10, immutableSetP, immutableSetP2, immutableSetP3, immutableSetP4, immutableSetP5, immutableSetP6, immutableSetP7, immutableSetP8, immutableSetP9, ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (dagger.b) y5Var.C3.f27364a, (dagger.b) y5Var.D3.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) y5Var.E3.f27364a, (dagger.b) y5Var.F3.f27364a)), dagger.internal.b.a(y5Var.G3), (dagger.b) y5Var.H3.f27364a, (dagger.b) y5Var.I3.f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) y5Var.J3.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) y5Var.b.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var4.f40465j.get()), new in.swiggy.android.listingkit.utils.f(y5Var.k()));
                cVarC.W = (in.swiggy.android.apputils.d0) y5Var.b.l3.get();
                return cVarC;
            case 34:
                in.swiggy.android.searchresults.o0 o0Var4 = y5Var.f40637a;
                String str6 = (String) y5Var.f40641f.get();
                o0Var4.getClass();
                str6.getClass();
                return new in.swiggy.android.mxn.analytics.e(str6, o0Var4.F2, o0Var4.s1(), com.facebook.appevents.j.C(Boolean.valueOf(o0Var4.R2)) || com.facebook.appevents.j.C(Boolean.valueOf(o0Var4.W2)), o0Var4.y3);
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return null;
            case 36:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 37:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 38:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 39:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) y5Var.l());
            case 40:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case RequestError.NO_DEV_KEY /* 41 */:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 42:
                y5Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(10);
                k0.r(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST);
                k0.r(n0VarA2, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
                k0.B(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
                in.swiggy.android.compose.screen.host.o6.u(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
                in.swiggy.android.compose.screen.host.o6.C(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
                in.swiggy.android.compose.screen.host.o6.B(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
                k0.D(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
                in.swiggy.android.compose.screen.host.o6.D(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
                k0.D(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
                return in.swiggy.android.compose.screen.host.o6.c(n0VarA2, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
            case 43:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar11 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar4 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) y5Var.X2.get();
                aVar4.getClass();
                bVar11.b = aVar4;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar12 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) y5Var.X2.get();
                aVar5.getClass();
                bVar12.b = aVar5;
                return ImmutableMap.l(rxWidgetType, bVar11, rxWidgetType2, bVar12);
            case 44:
                in.swiggy.android.mvvm.services.k kVar3 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar6 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.cartkit.interfaces.a aVar7 = (in.swiggy.android.cartkit.interfaces.a) u5Var.H.get();
                in.swiggy.android.listingkit.interfaces.k kVar4 = (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar13 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                in.swiggy.android.repositories.interfaces.b bVar14 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                w1 w1Var6 = y5Var.b;
                w1 w1Var7 = y5Var.b;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar3, cVar3, jVar, iVar, aVar6, aVar7, kVar4, bVar13, bVar14, sharedPreferences2, new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var6.f40463h.get()), (ICartServiceProvider) y0Var.f40593k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) y5Var.f40647l.get(), (in.swiggy.android.dishkit.interfaces.a) u5Var.y2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) y5Var.o.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var7.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var7.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) u5Var.z.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 45:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar9 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) y5Var.X2.get();
                aVar9.getClass();
                aVar8.b = aVar9;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar10 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) y5Var.X2.get();
                aVar11.getClass();
                aVar10.b = aVar11;
                return ImmutableMap.l(rxWidgetType3, aVar8, rxWidgetType4, aVar10);
            case 46:
                return Optional.of(dagger.internal.b.a(y5Var.c3));
            case 47:
                in.swiggy.android.widget.grid.rxcards.factory.b bVar15 = new in.swiggy.android.widget.grid.rxcards.factory.b((in.swiggy.android.listingkit.interfaces.e) y5Var.a3.get(), (in.swiggy.android.listingkit.interfaces.e) y5Var.b3.get(), (in.swiggy.android.listingkit.handlers.c) u5Var.z.get(), (String) y5Var.f40641f.get(), (io.reactivex.internal.disposables.a) y5Var.o.get(), ((Boolean) y0Var.f40595m.get()).booleanValue(), (IFeatureFlags) w1Var.f40463h.get());
                y5Var.j(bVar15);
                return bVar15;
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                in.swiggy.android.searchresults.o0 o0Var5 = y5Var.f40637a;
                o0Var5.getClass();
                return com.google.common.util.concurrent.c.u(o0Var5);
            case 49:
                in.swiggy.android.searchresults.o0 o0Var6 = y5Var.f40637a;
                o0Var6.getClass();
                if (o0Var6.R2) {
                    str = "DO-srp";
                } else if (o0Var6.S2) {
                    str = "DO-Event-srp";
                } else if (o0Var6.W2) {
                    str = "store-menu-search-instamart";
                } else {
                    str = o0Var6.X2 ? "gifting-explore" : "explore";
                }
                return new in.swiggy.android.feature.landing.analytics.a(str, o0Var6.F2, "dish_view", 2);
            case 50:
                y5Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                RxWidgetType rxWidgetType5 = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                y5 y5Var2 = y5Var.f40640e;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) y5Var2.X2.get();
                aVar12.getClass();
                cVar4.b = aVar12;
                n0VarA3.b(rxWidgetType5, cVar4);
                RxWidgetType rxWidgetType6 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) y5Var2.X2.get();
                aVar13.getClass();
                cVar5.b = aVar13;
                n0VarA3.b(rxWidgetType6, cVar5);
                k0.s(n0VarA3, RxWidgetType.FAVOURITE_DLS_CHICLET);
                RxWidgetType rxWidgetType7 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) y5Var2.X2.get();
                aVar14.getClass();
                cVar6.b = aVar14;
                n0VarA3.b(rxWidgetType7, cVar6);
                RxWidgetType rxWidgetType8 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar15 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) y5Var2.X2.get();
                aVar15.getClass();
                cVar7.b = aVar15;
                n0VarA3.b(rxWidgetType8, cVar7);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA3, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                RxWidgetType rxWidgetType9 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar16 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) y5Var2.X2.get();
                aVar16.getClass();
                cVar8.b = aVar16;
                n0VarA3.b(rxWidgetType9, cVar8);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) y5Var2.X2.get(), n0VarA3, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(2));
            case 51:
                y5Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(8);
                m0.B(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA4, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA4, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA4, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA4, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA4, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 52:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar17 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 24);
                w1 w1Var8 = y5Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar17, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var8.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var8.t.get(), y5Var.i3, (IFeatureFlags) w1Var8.f40463h.get(), dagger.internal.b.a(w1Var8.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var8.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var8.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var8.r.get(), (SharedPreferences) w1Var8.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var8.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var8.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var8.Y.get(), y5Var.f40639d.z, w1Var8.P0(), (in.swiggy.android.analytics.impl.a) w1Var8.Q.get(), w1Var8.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var8.N.get(), dagger.internal.b.a(w1Var8.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) y5Var.Q2.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var8.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var8.Z.get(), w1Var8.n0(), w1Var8.H(), w1Var8.J0(), (in.swiggy.android.imCart.u) w1Var8.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) y5Var.f40638c.f40589g.get(), (in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var8.y9.get(), w1Var8.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var8.o.get(), (in.swiggy.android.apputils.c0) w1Var8.s3.get()));
            case 53:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) y5Var.o.get());
            case 54:
                return new in.swiggy.android.listingkit.utils.f(y5Var.k());
            case 55:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 56:
                return l0.a();
            case 57:
                w1 w1Var9 = y5Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var9.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var9.r.get()));
            case 58:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 59:
                return new in.swiggy.android.feature.search.aisuggestions.c((dagger.b) y5Var.L3.f27364a, (dagger.b) y5Var.M3.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.instamartfeedback.c((dagger.b) y5Var.N3.f27364a)), (dagger.b) y5Var.O3.f27364a, (dagger.b) y5Var.f40648m.f27364a, (String) y5Var.f40641f.get());
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                String str7 = (String) y5Var.f40641f.get();
                Map mapN = y5Var.n();
                in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                str7.getClass();
                mapN.getClass();
                return new in.swiggy.android.listingkit.widgets.c(str7, mapN, bVarT);
            case 61:
                return new MutableLiveData();
            case 62:
                in.swiggy.android.searchresults.o0 o0Var7 = y5Var.f40637a;
                o0Var7.getClass();
                BusinessLine businessLine = o0Var7.W3;
                com.facebook.appevents.internal.e.i(businessLine);
                return businessLine;
            case 64:
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar16 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) y5Var.c4.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                y5Var.i(bVar16);
                return bVar16;
            case 65:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) y5Var.J3.f27364a));
            case 66:
                return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) u5Var.X1.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 67:
                return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) u5Var.X1.get());
            case 68:
                return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 69:
                return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 71:
                in.swiggy.android.commons.utils.contextservice.c cVar9 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.mvvm.services.k kVar5 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar17 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                BusinessLine businessLine2 = (BusinessLine) y5Var.Y3.get();
                SharedPreferences sharedPreferences3 = (SharedPreferences) w1Var.f40459d.get();
                DiscoveryType discoveryType = (DiscoveryType) y5Var.f4.get();
                in.swiggy.android.commons.utils.a aVar18 = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                in.swiggy.android.apputils.c0 c0Var = (in.swiggy.android.apputils.c0) w1Var.s3.get();
                cVar9.getClass();
                kVar5.getClass();
                bVar17.getClass();
                businessLine2.getClass();
                sharedPreferences3.getClass();
                discoveryType.getClass();
                aVar18.getClass();
                c0Var.getClass();
                return new in.swiggy.android.clusterwidget.masthead.b(cVar9, kVar5, bVar17, c0Var, businessLine2, sharedPreferences3, discoveryType, false, null, aVar18, null);
            case 72:
                DiscoveryType discoveryType2 = DiscoveryType.LANDING;
                com.facebook.appevents.internal.e.i(discoveryType2);
                return discoveryType2;
            case 73:
                return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) u5Var.X1.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 74:
                return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) y5Var.q2.get());
            case 75:
                return new in.swiggy.android.widget.inlineFilters.utils.a();
            case 76:
                return new in.swiggy.android.imCart.utils.b((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.instamart.provider.a) w1Var.Ca.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.imCart.utils.c) w1Var.D3.get(), (IFeatureFlags) w1Var.f40463h.get());
            case 77:
                return new in.swiggy.android.instamart.repository.h(w1Var.G(), in.swiggy.android.food.pageviewmodels.a0.j((Retrofit) w1Var.k2.get()), u5Var.b(), (in.swiggy.android.tejas.api.c) u5Var.W1.get(), u5Var.a(), new in.swiggy.android.dodigitalmenu.transformers.c(false, 3));
            case 78:
                return new in.swiggy.android.searchresults.f((Context) w1Var.f40460e.f27364a, (in.swiggy.android.apputils.h) w1Var.f40464i.get());
            case 79:
                in.swiggy.android.mxn.instamart.crossitems.b bVar18 = new in.swiggy.android.mxn.instamart.crossitems.b();
                w1 w1Var10 = y5Var.b;
                in.swiggy.android.instamart.api.b bVarG = w1Var10.G();
                u5 u5Var3 = y5Var.f40639d;
                bVar18.f59789a = new androidx.camera.core.imagecapture.k(bVarG, u5Var3.b(), (in.swiggy.android.tejas.api.c) u5Var3.W1.get(), u5Var3.a(), new in.swiggy.android.dodigitalmenu.transformers.c(false, 3));
                bVar18.b = (in.swiggy.android.imCart.y) w1Var10.E3.get();
                bVar18.f59790c = (in.swiggy.android.instamart.repository.k) w1Var10.Y.get();
                bVar18.f59791d = (in.swiggy.android.viewmodelfactoryutils.l) y5Var.x1.get();
                bVar18.f59792e = (in.swiggy.koordinates.compass.core.b) w1Var10.v.get();
                bVar18.f59793f = (IFeatureFlags) w1Var10.f40463h.get();
                bVar18.f59794g = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) y5Var.j3.get();
                bVar18.f59795h = (String) y5Var.f40641f.get();
                return bVar18;
            default:
                defpackage.e.d(i6);
                return null;
        }
    }

    @Override // javax.inject.a
    public final Object get() {
        Object hVar;
        RxWidgetType rxWidgetType;
        RxWidgetType rxWidgetType2;
        Object obj;
        Object obj2;
        Object obj3;
        switch (this.f40608a) {
            case 0:
                return a();
            case 1:
                return b();
            case 2:
                return c();
            case 3:
                return d();
            case 4:
                return e();
            default:
                u5 u5Var = (u5) this.f40611e;
                y0 y0Var = (y0) this.f40610d;
                b2 b2Var = (b2) this.f40612f;
                int i2 = 2;
                int i3 = 3;
                int i4 = 1;
                int i5 = 0;
                w1 w1Var = this.b;
                int i6 = this.f40609c;
                switch (i6) {
                    case 0:
                        hVar = new in.swiggy.android.instamart.repository.h(w1Var.G(), in.swiggy.android.food.pageviewmodels.a0.j((Retrofit) w1Var.k2.get()), u5Var.b(), (in.swiggy.android.tejas.api.c) u5Var.W1.get(), u5Var.a(), new in.swiggy.android.dodigitalmenu.transformers.c(3));
                        return hVar;
                    case 1:
                        return new in.swiggy.android.viewmodelfactoryutils.l(b2Var.r(), b2Var.p(), w1Var.t(), (String) b2Var.p.get());
                    case 2:
                        in.swiggy.android.viewmodelfactories.c cVar = new in.swiggy.android.viewmodelfactories.c((in.swiggy.android.listingkit.interfaces.e) b2Var.f39349c.get(), (in.swiggy.android.listingkit.interfaces.e) b2Var.f39350d.get(), (dagger.b) b2Var.f39351e.get(), (dagger.b) b2Var.f39352f.get(), (dagger.b) b2Var.f39353g.get(), (dagger.b) b2Var.f39355i.get(), (dagger.b) b2Var.f39356j.get(), (io.reactivex.internal.disposables.a) b2Var.f39357k.get(), (dagger.b) b2Var.f39358l.get(), (dagger.b) b2Var.f39359m.get(), (dagger.b) b2Var.n.get(), (dagger.b) b2Var.o.get(), (ICartServiceProvider) y0Var.f40593k.get(), (IFeatureFlags) w1Var.f40463h.get());
                        b2.b(b2Var, cVar);
                        obj3 = cVar;
                        return obj3;
                    case 3:
                        return new in.swiggy.android.commonapp.search.compose.result.l0(3);
                    case 4:
                        return in.swiggy.android.feature.collection.module.a.h();
                    case 5:
                        in.swiggy.android.searchsuggestion.g0 g0Var = (in.swiggy.android.searchsuggestion.g0) b2Var.O2;
                        com.payu.crashlogger.e.Q(g0Var);
                        return g0Var;
                    case 6:
                        in.swiggy.android.searchsuggestion.g0 g0Var2 = (in.swiggy.android.searchsuggestion.g0) b2Var.O2;
                        g0Var2.getClass();
                        in.swiggy.android.searchcommons.n nVar = g0Var2.f63530k;
                        com.facebook.appevents.internal.e.i(nVar);
                        return nVar;
                    case 7:
                        return new in.swiggy.dls.componentkit.menuitem.usecase.a();
                    case 8:
                        return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                    case 9:
                        hVar = new in.swiggy.android.dish.badge.d(dagger.internal.b.a((y2) b2Var.U2), dagger.internal.b.a((y2) b2Var.V2), dagger.internal.b.a((y2) b2Var.W2), dagger.internal.b.a((y2) b2Var.X2), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a((y2) b2Var.Y2), dagger.internal.b.a(w1Var.o9), dagger.internal.b.a(w1Var.p9));
                        return hVar;
                    case 10:
                        return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                    case 11:
                        return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                    case 12:
                        return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.get());
                    case 13:
                        return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
                    case 14:
                        return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
                    case 15:
                        return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
                    case 16:
                        return "presearch";
                    case 17:
                        in.swiggy.android.feature.listing.factories.f fVarH = in.swiggy.android.discovery.utils.cache.k.h((in.swiggy.android.listingkit.interfaces.e) b2Var.r.get(), (in.swiggy.android.listingkit.interfaces.e) b2Var.s.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), dagger.internal.b.a(w1Var.H7), dagger.internal.b.a(w1Var.Y), (String) b2Var.p.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (IFeatureFlags) w1Var.f40463h.get(), (dagger.b) b2Var.t.get(), (dagger.b) b2Var.y.get(), (dagger.b) b2Var.x.get(), (dagger.b) b2Var.z.get(), (dagger.b) b2Var.A.get(), (dagger.b) b2Var.C.get(), (dagger.b) b2Var.D.get(), (dagger.b) b2Var.E.get(), (dagger.b) u5Var.C.get(), (dagger.b) b2Var.F.get(), (dagger.b) b2Var.G.get(), (dagger.b) b2Var.H.get(), (dagger.b) b2Var.I.get(), (dagger.b) b2Var.J.get(), (dagger.b) b2Var.K.get(), (dagger.b) b2Var.L.get(), (dagger.b) b2Var.M.get(), (dagger.b) b2Var.N.get(), (dagger.b) b2Var.O.get(), (dagger.b) b2Var.P.get(), (dagger.b) b2Var.Q.get(), (dagger.b) b2Var.R.get(), (dagger.b) b2Var.S.get(), (dagger.b) b2Var.T.get(), (dagger.b) b2Var.U.get(), (dagger.b) b2Var.V.get(), (dagger.b) b2Var.X.get(), (dagger.b) b2Var.Y.get(), (dagger.b) b2Var.Z.get(), (dagger.b) b2Var.c0.get(), (dagger.b) b2Var.p0.get(), (dagger.b) b2Var.A0.get(), (dagger.b) b2Var.C0.get(), (dagger.b) b2Var.c1.get(), (dagger.b) b2Var.e1.get(), (dagger.b) b2Var.p1.get(), (dagger.b) b2Var.y1.get(), (dagger.b) b2Var.A1.get(), (dagger.b) b2Var.C1.get(), dagger.internal.b.a(w1Var.U7), (in.swiggy.android.apputils.d0) w1Var.l3.get(), (dagger.b) b2Var.T1.get(), (dagger.b) b2Var.U1.get(), (dagger.b) b2Var.V1.get(), (dagger.b) b2Var.W1.get());
                        b2.c(b2Var, fVarH);
                        return fVarH;
                    case 18:
                        return in.swiggy.android.widget.rxcards.viewmodels.rdg.h.C((in.swiggy.android.searchsuggestion.g0) b2Var.O2);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        return new in.swiggy.android.feature.landing.analytics.c("explore-dish-widget", 1);
                    case 20:
                        return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                    case 21:
                        return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                    case 22:
                        return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                    case 23:
                        String str = (String) b2Var.p.get();
                        return n0.u(str, str);
                    case 24:
                        return new in.swiggy.android.feature.search.j0(dagger.internal.b.a((y2) b2Var.c3), dagger.internal.b.a((y2) b2Var.d3));
                    case 25:
                        return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) b2Var.o());
                    case 26:
                        b2Var.getClass();
                        return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        return new in.swiggy.android.dovoucher.utils.b();
                    case 28:
                        return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) b2Var.b.G3.get())));
                    case 29:
                        in.swiggy.android.mndutils.h hVar2 = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                        w1 w1Var2 = b2Var.b;
                        hVar = new in.swiggy.android.discovery.usecases.e(hVar2, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (SharedPreferences) w1Var2.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) b2Var.p.get(), (Handler) u5Var.E2.get());
                        return hVar;
                    case 30:
                        return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                    case 31:
                        return new in.swiggy.android.itemcollection.quicks.analytics.a((String) b2Var.p.get(), dagger.internal.b.a(b2Var.b.N), (String) b2Var.p.get());
                    case 32:
                        in.swiggy.android.widget.item.meals.d dVarA = in.swiggy.android.tejas.feature.trackv3.b.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) b2Var.u.get(), (io.reactivex.internal.disposables.a) b2Var.f39357k.get());
                        dVarA.f74521e = b2Var.g();
                        u5 u5Var2 = (u5) b2Var.Q2;
                        dVarA.f74522f = (in.swiggy.android.dish.impl.a) u5Var2.e1.get();
                        w1 w1Var3 = b2Var.b;
                        dVarA.f74523g = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                        dVarA.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get();
                        dVarA.f74525i = (IFeatureFlags) w1Var3.f40463h.get();
                        dVarA.f74526j = (SharedPreferences) w1Var3.f40459d.get();
                        dVarA.f74527k = (in.swiggy.android.apputils.c0) w1Var3.s3.get();
                        dVarA.f74520d = (in.swiggy.android.dishkit.interfaces.a) u5Var2.y2.get();
                        dVarA.f74528l = (in.swiggy.android.listingkit.handlers.c) u5Var2.z.get();
                        return dVarA;
                    case 33:
                        return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) ((y2) b2Var.c3).get());
                    case 34:
                        in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) b2Var.Y1.get();
                        dagger.b bVar = (dagger.b) b2Var.Z1.f27364a;
                        dagger.b bVar2 = (dagger.b) b2Var.a2.f27364a;
                        dagger.b bVar3 = (dagger.b) b2Var.b2.f27364a;
                        dagger.b bVar4 = (dagger.b) b2Var.c2.f27364a;
                        String str2 = (String) b2Var.p.get();
                        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                        in.swiggy.android.commonsui.view.fonts.d dVar = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
                        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                        in.swiggy.android.mvvm.e eVar2 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                        in.swiggy.android.mvvm.e eVar3 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                        in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get();
                        in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) y0Var.f40588f.get();
                        SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                        io.reactivex.internal.disposables.a aVar3 = (io.reactivex.internal.disposables.a) b2Var.f39357k.get();
                        String str3 = (String) b2Var.d2.get();
                        String str4 = (String) u5Var.x2.get();
                        dagger.b bVar5 = (dagger.b) b2Var.K2.f27364a;
                        dagger.b bVar6 = (dagger.b) ((dagger.internal.c) b2Var.q3).f27364a;
                        dagger.b bVar7 = (dagger.b) ((dagger.internal.c) b2Var.r3).f27364a;
                        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar8 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                        MutableLiveData mutableLiveData = (MutableLiveData) y0Var.u.get();
                        in.swiggy.android.commonsui.utils.w wVarJ0 = w1Var.j0();
                        in.swiggy.android.commonsui.utils.p pVarI0 = w1Var.i0();
                        IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                        dagger.b bVar9 = (dagger.b) b2Var.I2.f27364a;
                        dagger.b bVar10 = (dagger.b) b2Var.J2.f27364a;
                        ImmutableSet immutableSetP = ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) ((dagger.internal.c) b2Var.s3).f27364a));
                        ImmutableSet immutableSetP2 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) ((dagger.internal.c) b2Var.t3).f27364a));
                        in.swiggy.android.dynamicwidget.common.theme.d dVarG = b2Var.g();
                        dagger.b bVar11 = (dagger.b) ((dagger.internal.c) b2Var.u3).f27364a;
                        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar4 = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) ((y2) b2Var.p3).get();
                        in.swiggy.android.listingkit.interfaces.k kVar3 = (in.swiggy.android.listingkit.interfaces.k) ((y0) b2Var.P2).f40589g.get();
                        in.swiggy.android.gridsectionfactory.view.a aVar5 = (in.swiggy.android.gridsectionfactory.view.a) ((y2) b2Var.c3).get();
                        w1 w1Var4 = b2Var.b;
                        ImmutableSet immutableSetP3 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(dVarG, bVar11, aVar4, kVar3, aVar5, dagger.internal.b.a(w1Var4.E3), dagger.internal.b.a(w1Var4.La), (SharedPreferences) w1Var4.I.get()));
                        ImmutableSet immutableSetP4 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) ((dagger.internal.c) b2Var.v3).f27364a));
                        ImmutableSet immutableSetP5 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) ((dagger.internal.c) b2Var.w3).f27364a));
                        ImmutableSet immutableSetP6 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) ((dagger.internal.c) b2Var.x3).f27364a));
                        ImmutableSet immutableSetP7 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) ((dagger.internal.c) b2Var.A3).f27364a));
                        ImmutableSet immutableSetP8 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) ((dagger.internal.c) b2Var.B3).f27364a));
                        ImmutableSet immutableSetP9 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) ((dagger.internal.c) b2Var.C3).f27364a));
                        w1 w1Var5 = b2Var.b;
                        in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c(eVar, bVar, bVar2, bVar3, bVar4, str2, kVar, dVar, aVar, eVar2, eVar3, cVar2, aVar2, kVar2, pVar, sharedPreferences, aVar3, str3, str4, bVar5, bVar6, bVar7, bVar8, mutableLiveData, wVarJ0, pVarI0, iFeatureFlags, bVar9, bVar10, immutableSetP, immutableSetP2, immutableSetP3, immutableSetP4, immutableSetP5, immutableSetP6, immutableSetP7, immutableSetP8, immutableSetP9, ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (dagger.b) ((dagger.internal.c) b2Var.D3).f27364a, (dagger.b) ((dagger.internal.c) b2Var.E3).f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) ((dagger.internal.c) b2Var.F3).f27364a, (dagger.b) ((dagger.internal.c) b2Var.G3).f27364a)), dagger.internal.b.a((y2) b2Var.H3), (dagger.b) ((dagger.internal.c) b2Var.I3).f27364a, (dagger.b) ((dagger.internal.c) b2Var.J3).f27364a, (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) ((dagger.internal.c) b2Var.K3).f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) b2Var.b.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) b2Var.b.f40465j.get()), new in.swiggy.android.listingkit.utils.f(b2Var.m()));
                        cVarC.W = (in.swiggy.android.apputils.d0) b2Var.b.l3.get();
                        return cVarC;
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        return new in.swiggy.android.mxn.analytics.c((String) b2Var.p.get());
                    case 36:
                        return null;
                    case 37:
                        return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
                    case 38:
                        return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                    case 39:
                        return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
                    case 40:
                        return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) b2Var.n());
                    case RequestError.NO_DEV_KEY /* 41 */:
                        return new in.swiggy.android.widgetitem.dishfirst.kit.c();
                    case 42:
                        return new in.swiggy.dls.componentkit.menuitem.usecase.b();
                    case 43:
                        b2Var.getClass();
                        com.google.common.collect.n0 n0VarA = ImmutableMap.a(10);
                        k0.r(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST);
                        k0.r(n0VarA, WidgetType.WIDGET_TYPE_DIGITAL_MENU);
                        k0.B(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT);
                        in.swiggy.android.compose.screen.host.o6.u(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_COMPACT_ENLARGED);
                        in.swiggy.android.compose.screen.host.o6.C(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE);
                        in.swiggy.android.compose.screen.host.o6.B(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_IMMERSIVE_COMPACT);
                        k0.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING);
                        in.swiggy.android.compose.screen.host.o6.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2);
                        k0.D(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD);
                        return in.swiggy.android.compose.screen.host.o6.c(n0VarA, WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2);
                    case 44:
                        rxWidgetType = RxWidgetType.CHICLET;
                        in.swiggy.android.widget.grid.rxcards.items.factories.b bVar12 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((y2) b2Var.l3).get();
                        aVar6.getClass();
                        bVar12.b = aVar6;
                        rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                        in.swiggy.android.widget.grid.rxcards.items.factories.b bVar13 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i4);
                        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((y2) b2Var.l3).get();
                        aVar7.getClass();
                        bVar13.b = aVar7;
                        obj2 = bVar12;
                        obj = bVar13;
                        return ImmutableMap.l(rxWidgetType, obj2, rxWidgetType2, obj);
                    case 45:
                        in.swiggy.android.mvvm.services.k kVar4 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                        in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                        in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                        in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                        in.swiggy.android.analytics.interfaces.a aVar8 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                        in.swiggy.android.cartkit.interfaces.a aVar9 = (in.swiggy.android.cartkit.interfaces.a) u5Var.H.get();
                        in.swiggy.android.listingkit.interfaces.k kVar5 = (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get();
                        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar14 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                        in.swiggy.android.repositories.interfaces.b bVar15 = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                        SharedPreferences sharedPreferences2 = (SharedPreferences) w1Var.f40459d.get();
                        w1 w1Var6 = b2Var.b;
                        w1 w1Var7 = b2Var.b;
                        hVar = new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar4, cVar3, jVar, iVar, aVar8, aVar9, kVar5, bVar14, bVar15, sharedPreferences2, new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var6.f40463h.get()), (ICartServiceProvider) y0Var.f40593k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) b2Var.f39354h.get(), (in.swiggy.android.dishkit.interfaces.a) u5Var.y2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) b2Var.f39357k.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var7.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var7.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) u5Var.z.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
                        return hVar;
                    case 46:
                        rxWidgetType = RxWidgetType.RESTAURANT_COLLECTION;
                        in.swiggy.android.widget.grid.rxcards.items.factories.a aVar10 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i4);
                        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((y2) b2Var.l3).get();
                        aVar11.getClass();
                        aVar10.b = aVar11;
                        rxWidgetType2 = RxWidgetType.SIMILAR_CHICLET;
                        in.swiggy.android.widget.grid.rxcards.items.factories.a aVar12 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i5);
                        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((y2) b2Var.l3).get();
                        aVar13.getClass();
                        aVar12.b = aVar13;
                        obj2 = aVar10;
                        obj = aVar12;
                        return ImmutableMap.l(rxWidgetType, obj2, rxWidgetType2, obj);
                    case 47:
                        return Optional.of(dagger.internal.b.a((y2) b2Var.m3));
                    case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                        in.swiggy.android.widget.grid.rxcards.factory.b bVar16 = new in.swiggy.android.widget.grid.rxcards.factory.b((in.swiggy.android.listingkit.interfaces.e) b2Var.D2.get(), (in.swiggy.android.listingkit.interfaces.e) b2Var.E2.get(), (in.swiggy.android.listingkit.handlers.c) u5Var.z.get(), (String) b2Var.p.get(), (io.reactivex.internal.disposables.a) b2Var.f39357k.get(), ((Boolean) y0Var.f40595m.get()).booleanValue(), (IFeatureFlags) w1Var.f40463h.get());
                        b2Var.l(bVar16);
                        obj3 = bVar16;
                        return obj3;
                    case 49:
                        in.swiggy.android.searchsuggestion.g0 g0Var3 = (in.swiggy.android.searchsuggestion.g0) b2Var.O2;
                        g0Var3.getClass();
                        return new in.swiggy.android.searchresults.analytics.b("explore", g0Var3.A1, g0Var3.s1(), com.facebook.appevents.j.C(Boolean.valueOf(g0Var3.Z1)), "");
                    case 50:
                        in.swiggy.android.searchsuggestion.g0 g0Var4 = (in.swiggy.android.searchsuggestion.g0) b2Var.O2;
                        g0Var4.getClass();
                        return new in.swiggy.android.feature.landing.analytics.a("explore", g0Var4.A1, "more_dishes", 2);
                    case 51:
                        b2Var.getClass();
                        com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(8);
                        RxWidgetType rxWidgetType3 = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                        b2 b2Var2 = (b2) b2Var.R2;
                        in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((y2) b2Var2.l3).get();
                        aVar14.getClass();
                        cVar4.b = aVar14;
                        n0VarA2.b(rxWidgetType3, cVar4);
                        RxWidgetType rxWidgetType4 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                        in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar15 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((y2) b2Var2.l3).get();
                        aVar15.getClass();
                        cVar5.b = aVar15;
                        n0VarA2.b(rxWidgetType4, cVar5);
                        k0.s(n0VarA2, RxWidgetType.FAVOURITE_DLS_CHICLET);
                        RxWidgetType rxWidgetType5 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                        in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar16 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((y2) b2Var2.l3).get();
                        aVar16.getClass();
                        cVar6.b = aVar16;
                        n0VarA2.b(rxWidgetType5, cVar6);
                        RxWidgetType rxWidgetType6 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                        in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i2);
                        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar17 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((y2) b2Var2.l3).get();
                        aVar17.getClass();
                        cVar7.b = aVar17;
                        n0VarA2.b(rxWidgetType6, cVar7);
                        in.swiggy.android.compose.screen.host.o6.v(n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                        RxWidgetType rxWidgetType7 = RxWidgetType.FAVOURITE_ITEM;
                        in.swiggy.android.widget.grid.rxcards.items.factories.c cVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                        in.swiggy.android.widget.grid.rxcards.dependencies.a aVar18 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) ((y2) b2Var2.l3).get();
                        aVar18.getClass();
                        cVar8.b = aVar18;
                        n0VarA2.b(rxWidgetType7, cVar8);
                        return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) ((y2) b2Var2.l3).get(), n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(2));
                    case 52:
                        b2Var.getClass();
                        com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                        m0.B(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                        l0.C(n0VarA3, DinersoneRestaurantType.MINIATURE);
                        l0.y(n0VarA3, DinersoneRestaurantType.FEATURED);
                        m0.C(n0VarA3, DinersoneRestaurantType.NEARBY);
                        l0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX);
                        l0.D(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                        m0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                        return m0.a(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
                    case 53:
                        in.swiggy.android.mxn.feature.floatingwidget.view.a aVar19 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(false, 24);
                        w1 w1Var8 = b2Var.b;
                        return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar19, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var8.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var8.t.get(), (y2) b2Var.o3, (IFeatureFlags) w1Var8.f40463h.get(), dagger.internal.b.a(w1Var8.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var8.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var8.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var8.r.get(), (SharedPreferences) w1Var8.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var8.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var8.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var8.Y.get(), ((u5) b2Var.Q2).z, w1Var8.P0(), (in.swiggy.android.analytics.impl.a) w1Var8.Q.get(), w1Var8.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var8.N.get(), dagger.internal.b.a(w1Var8.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) ((y2) b2Var.k3).get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var8.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var8.Z.get(), w1Var8.n0(), w1Var8.H(), w1Var8.J0(), (in.swiggy.android.imCart.u) w1Var8.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) ((y0) b2Var.P2).f40589g.get(), (in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var8.y9.get(), w1Var8.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var8.o.get(), (in.swiggy.android.apputils.c0) w1Var8.s3.get()));
                    case 54:
                        hVar = new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) b2Var.f39357k.get());
                        return hVar;
                    case 55:
                        return new in.swiggy.android.listingkit.utils.f(b2Var.m());
                    case 56:
                        return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                    case 57:
                        return l0.a();
                    case 58:
                        w1 w1Var9 = b2Var.b;
                        return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var9.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var9.r.get()));
                    case 59:
                        return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
                    case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                        return new in.swiggy.android.feature.search.aisuggestions.c((dagger.b) ((dagger.internal.c) b2Var.L3).f27364a, (dagger.b) ((dagger.internal.c) b2Var.M3).f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.instamartfeedback.c((dagger.b) ((dagger.internal.c) b2Var.N3).f27364a)), (dagger.b) ((dagger.internal.c) b2Var.O3).f27364a, (dagger.b) b2Var.f39355i.f27364a, (String) b2Var.p.get());
                    case 61:
                        hVar = new in.swiggy.android.feature.search.aisuggestions.c((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var.f40589g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (String) b2Var.p.get());
                        return hVar;
                    case 62:
                        dagger.internal.e eVar4 = b2Var.p;
                        w1 w1Var10 = b2Var.b;
                        String str5 = (String) eVar4.get();
                        com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(6);
                        in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a aVar20 = new in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a();
                        aVar20.f79388a = (in.swiggy.android.analytics.interfaces.a) w1Var10.N.get();
                        aVar20.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var10.t.get();
                        aVar20.f79389c = (IFeatureFlags) w1Var10.f40463h.get();
                        aVar20.f79390d = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var10.f40463h.get());
                        aVar20.f79391e = (in.swiggy.android.repositories.interfaces.a) w1Var10.o.get();
                        y0 y0Var2 = (y0) b2Var.P2;
                        aVar20.f79392f = (in.swiggy.android.listingkit.interfaces.k) y0Var2.f40589g.get();
                        aVar20.f79394h = (io.reactivex.internal.disposables.a) b2Var.f39357k.get();
                        aVar20.f79395i = (in.swiggy.android.commonsui.utils.dls.j) w1Var10.K7.get();
                        aVar20.f79396j = (in.swiggy.android.commonsui.utils.dls.i) w1Var10.L7.get();
                        aVar20.f79397k = (in.swiggy.android.mvvm.services.k) w1Var10.r.get();
                        aVar20.f79398l = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var10.x9.get();
                        u5 u5Var3 = (u5) b2Var.Q2;
                        aVar20.f79399m = (io.reactivex.processors.b) u5Var3.p.get();
                        aVar20.n = dagger.internal.b.a(w1Var10.y9);
                        aVar20.o = (in.swiggy.android.mndutils.interfaces.p) y0Var2.f40588f.get();
                        aVar20.p = (SharedPreferences) w1Var10.f40459d.get();
                        aVar20.f79393g = (in.swiggy.android.listingkit.handlers.a) b2Var.f39354h.get();
                        n0VarA4.b(DinersoneRestaurantEntity.class, aVar20);
                        n0VarA4.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var10.l3.get(), in.swiggy.android.tejas.feature.trackv3.b.x((String) b2Var.p.get()), (in.swiggy.android.analytics.interfaces.a) w1Var10.N.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var2.f40589g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var10.t.get(), (in.swiggy.android.mvvm.services.k) w1Var10.r.get()));
                        n0VarA4.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var10.l3.get(), dagger.internal.b.a(b2Var.W), (in.swiggy.android.analytics.interfaces.a) w1Var10.N.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var2.f40589g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var10.t.get(), (in.swiggy.android.mvvm.services.k) w1Var10.r.get()));
                        n0VarA4.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var10.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var10.N.get(), (in.swiggy.android.listingkit.interfaces.k) y0Var2.f40589g.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var10.t.get(), (in.swiggy.android.mvvm.services.k) w1Var10.r.get(), (in.swiggy.android.listingkit.handlers.b) u5Var3.F2.get()));
                        n0VarA4.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.mvvm.services.k) w1Var10.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var10.t.get(), (in.swiggy.android.menucommons.datamodel.h1) y0Var2.f40594l.get(), (in.swiggy.android.menu.impl.a) u5Var3.A2.get(), (in.swiggy.android.differentialapps.b) w1Var10.s.get(), dagger.internal.b.a((y2) b2Var.e3)));
                        n0VarA4.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var10.r.get(), (in.swiggy.android.menu.impl.a) u5Var3.A2.get(), (in.swiggy.android.differentialapps.b) w1Var10.s.get()));
                        return new in.swiggy.android.listingkit.widgets.c(str5, n0VarA4.a(), w1Var.t());
                    case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                        return new io.reactivex.disposables.a();
                    case 64:
                        return new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
                    default:
                        defpackage.e.d(i6);
                        return null;
                }
        }
    }
}
