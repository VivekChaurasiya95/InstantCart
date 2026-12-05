package in.swiggy.android.dagger;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.appsflyer.attribution.RequestError;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dash.timeline.TimeLineFragment;
import in.swiggy.android.dash.tracking.TrackingFragment;
import in.swiggy.android.dash.tracking.TrackingService;
import in.swiggy.android.dash.tracking.map.MapViewModel;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2FragmentViewModel;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.suggesterpage.fragment.SuggesterFragment;
import in.swiggy.android.tejas.api.ISwiggyApi;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantType;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridPaddingTransformer;
import in.swiggy.android.tejas.feature.google.directions.IDirectionsAPI;
import in.swiggy.android.tejas.feature.google.directions.IDirectionsSwiggyApi;
import in.swiggy.android.tejas.feature.search.api.results.IAipSearchAPI;
import in.swiggy.android.tejas.feature.search.api.suggestion.ISearchSuggestionsApi;
import in.swiggy.android.tejas.feature.timeline.model.TimelineResponseData;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.v4.data.immersiveads.model.TrackImmersiveMapTransition;
import in.swiggy.android.track.v4.fragment.TrackActionsFragment;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;
import in.swiggy.android.track.v4.fragment.TrackQuickActionHalfCardFragment;
import in.swiggy.android.track.v4.network.TrackApis;
import in.swiggy.android.widget.grid.rxcards.RxWidgetType;
import java.util.Map;
import java.util.Optional;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.time.DurationUnit;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class a6 implements dagger.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39322a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f39323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.android.b f39324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.android.b f39325e;

    public /* synthetic */ a6(w1 w1Var, dagger.android.b bVar, dagger.android.b bVar2, int i2, int i3) {
        this.f39322a = i3;
        this.b = w1Var;
        this.f39324d = bVar;
        this.f39325e = bVar2;
        this.f39323c = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object a() {
        d6 d6Var = (d6) this.f39325e;
        int i2 = this.f39323c;
        int i3 = i2 / 100;
        int i4 = 1;
        w1 w1Var = this.b;
        if (i3 != 0) {
            if (i3 != 1) {
                defpackage.e.d(i2);
                return null;
            }
            switch (i2) {
                case 100:
                    return new io.reactivex.processors.c();
                case 101:
                    return new in.swiggy.android.searchresults.aisearchloader.g(new in.swiggy.android.searchresults.aisearchloader.f((IFeatureFlags) d6Var.b.f40463h.get()), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.apputils.relevance.a) d6Var.P4.get());
                case 102:
                    return new in.swiggy.android.apputils.relevance.a((Context) w1Var.f40460e.f27364a);
                default:
                    defpackage.e.d(i2);
                    return null;
            }
        }
        c6 c6Var = (c6) this.f39324d;
        int i5 = 2;
        int i6 = 3;
        boolean z = false;
        switch (i2) {
            case 0:
                return new dagger.android.c((ImmutableMap) d6Var.j(), ImmutableMap.k());
            case 1:
                return new g5(w1Var, c6Var, d6Var, 0);
            case 2:
                return new g5(w1Var, c6Var, d6Var, i4);
            case 3:
                in.swiggy.android.suggesterpage.viewmodel.d dVarD = in.swiggy.android.launchApi.aggregated.b.d((in.swiggy.android.suggesterpage.services.a) d6Var.f39485h.get(), (in.swiggy.android.searchsuggestion.usecases.a) d6Var.f39486i.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get());
                d6.a(d6Var, dVarD);
                return dVarD;
            case 4:
                return d6Var.m();
            case 5:
                return new in.swiggy.android.searchsuggestion.usecases.a();
            case 6:
                return new in.swiggy.android.viewmodelfactoryutils.l(d6Var.l(), ImmutableMap.k(), w1Var.t(), (String) d6Var.n.get());
            case 7:
                in.swiggy.android.feature.listing.factories.f fVarN = d6Var.n();
                in.swiggy.android.feature.collection.module.a.a(fVarN, (in.swiggy.android.cartkit.interfaces.a) c6Var.w.get());
                return fVarN;
            case 8:
            case 22:
            case 24:
            case 25:
            case 51:
            case 54:
            case 55:
            case 56:
            case 59:
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
            case 94:
                return null;
            case 9:
                return in.swiggy.android.feature.suggester.fragment.a.y();
            case 10:
                in.swiggy.android.mndutils.interfaces.p pVar = (in.swiggy.android.mndutils.interfaces.p) d6Var.f39489l.get();
                pVar.getClass();
                return new in.swiggy.android.feature.home.viewmodel.delegates.a(pVar);
            case 11:
                return in.swiggy.android.feature.suggester.fragment.a.l((in.swiggy.android.feature.web.a) w1Var.e1.get(), d6Var.f39479a, (in.swiggy.android.deeplink.c) w1Var.j3.get(), (SharedPreferences) w1Var.f40459d.get());
            case 12:
                return "contextual-search";
            case 13:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                kVar.getClass();
                return new in.swiggy.android.feature.search.collections.e(in.swiggy.android.commonsui.ui.f.pale_grey_two, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_27dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp), in.swiggy.android.commonsui.ui.g.dimen_17dp, Font.Bold, in.swiggy.android.commonsui.ui.g.dimen_0dp, false);
            case 14:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 15:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 16:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 17:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 18:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.get(), (SharedPreferences) w1Var.f40459d.get());
            case 20:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.get());
            case 21:
                return new io.reactivex.processors.c();
            case 23:
                String str = (String) d6Var.n.get();
                return n0.u(str, str);
            case 26:
                return new MutableLiveData();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                io.reactivex.processors.b bVar = (io.reactivex.processors.b) d6Var.w.get();
                bVar.getClass();
                return bVar;
            case 28:
                return new io.reactivex.disposables.a();
            case 29:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case 30:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(d6Var.Y1), dagger.internal.b.a(d6Var.Z1));
            case 31:
                return in.swiggy.android.feature.suggester.fragment.a.b((ImmutableMap) d6Var.i());
            case 32:
                d6Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 33:
                return new in.swiggy.android.dovoucher.utils.b();
            case 34:
                return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) d6Var.b.G3.get())));
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                in.swiggy.android.mndutils.h hVar = (in.swiggy.android.mndutils.h) w1Var.q9.get();
                w1 w1Var2 = d6Var.b;
                return new in.swiggy.android.discovery.usecases.e(hVar, new in.swiggy.android.mndutils.n((in.swiggy.android.repositories.interfaces.a) w1Var2.o.get(), (SharedPreferences) w1Var2.f40459d.get()), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (String) d6Var.n.get(), (Handler) d6Var.m2.get());
            case 36:
                return new Handler(Looper.getMainLooper());
            case 37:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 38:
                return new in.swiggy.android.dish.impl.a();
            case 39:
                SuggesterFragment suggesterFragment = d6Var.f39479a;
                suggesterFragment.getClass();
                return suggesterFragment;
            case 40:
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) d6Var.n.get(), dagger.internal.b.a(d6Var.b.N), (String) d6Var.n.get());
            case RequestError.NO_DEV_KEY /* 41 */:
                in.swiggy.android.widget.item.meals.d dVarA = in.swiggy.android.tejas.feature.trackv3.b.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (dagger.b) d6Var.x.get(), (io.reactivex.internal.disposables.a) d6Var.x1.get());
                dVarA.f74521e = d6Var.b();
                dVarA.f74522f = (in.swiggy.android.dish.impl.a) d6Var.q2.get();
                w1 w1Var3 = d6Var.b;
                dVarA.f74523g = (in.swiggy.android.mvvm.services.k) w1Var3.r.get();
                dVarA.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var3.K7.get();
                dVarA.f74525i = (IFeatureFlags) w1Var3.f40463h.get();
                dVarA.f74526j = (SharedPreferences) w1Var3.f40459d.get();
                dVarA.f74527k = (in.swiggy.android.apputils.c0) w1Var3.s3.get();
                dVarA.f74520d = (in.swiggy.android.dishkit.interfaces.a) d6Var.r2.get();
                dVarA.f74528l = (in.swiggy.android.listingkit.handlers.c) d6Var.R.get();
                return dVarA;
            case 42:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) d6Var.Y1.get());
            case 43:
                in.swiggy.android.viewmodelfactories.c cVar = new in.swiggy.android.viewmodelfactories.c((in.swiggy.android.listingkit.interfaces.e) d6Var.D2.get(), (in.swiggy.android.listingkit.interfaces.e) d6Var.E2.get(), (dagger.b) d6Var.F2.get(), (dagger.b) d6Var.G2.get(), (dagger.b) d6Var.H2.get(), (dagger.b) d6Var.I2.get(), (dagger.b) d6Var.J2.get(), (io.reactivex.internal.disposables.a) d6Var.x1.get(), (dagger.b) d6Var.K2.get(), (dagger.b) d6Var.L2.get(), (dagger.b) d6Var.O2.get(), (dagger.b) d6Var.Q2.get(), (ICartServiceProvider) c6Var.s.get(), (IFeatureFlags) w1Var.f40463h.get());
                dagger.internal.b.a(d6Var.b.l3);
                return cVar;
            case 44:
                return new in.swiggy.android.commonapp.search.compose.result.l0(i6);
            case 45:
                return new in.swiggy.android.feature.landing.analytics.a("explore-dish-widget", "", "more_dishes", 1);
            case 46:
                return new in.swiggy.dls.componentkit.menuitem.usecase.a();
            case 47:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return new in.swiggy.android.dish.badge.d(dagger.internal.b.a(d6Var.N2), dagger.internal.b.a(d6Var.r), dagger.internal.b.a(d6Var.v), dagger.internal.b.a(d6Var.s), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(d6Var.u), dagger.internal.b.a(w1Var.o9), dagger.internal.b.a(w1Var.p9));
            case 49:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 50:
                return 0L;
            case 52:
                in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) d6Var.S2.get();
                dagger.b bVar2 = (dagger.b) d6Var.T2.f27364a;
                dagger.b bVar3 = (dagger.b) d6Var.V2.f27364a;
                dagger.b bVar4 = (dagger.b) d6Var.W2.f27364a;
                dagger.b bVar5 = (dagger.b) d6Var.X2.f27364a;
                String str2 = (String) d6Var.n.get();
                in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commonsui.view.fonts.d dVar = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.mvvm.e eVar2 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                in.swiggy.android.mvvm.e eVar3 = (in.swiggy.android.mvvm.e) w1Var.G5.get();
                in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                in.swiggy.android.listingkit.interfaces.k kVar3 = (in.swiggy.android.listingkit.interfaces.k) d6Var.f39490m.get();
                in.swiggy.android.mndutils.interfaces.p pVar2 = (in.swiggy.android.mndutils.interfaces.p) d6Var.f39489l.get();
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                io.reactivex.internal.disposables.a aVar3 = (io.reactivex.internal.disposables.a) d6Var.x1.get();
                String str3 = (String) d6Var.Y2.get();
                String str4 = (String) d6Var.Z2.get();
                dagger.b bVar6 = (dagger.b) d6Var.O3.f27364a;
                dagger.b bVar7 = (dagger.b) d6Var.P3.f27364a;
                dagger.b bVar8 = (dagger.b) d6Var.Q3.f27364a;
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar9 = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get();
                MutableLiveData mutableLiveData = (MutableLiveData) d6Var.T.get();
                in.swiggy.android.commonsui.utils.w wVarJ0 = w1Var.j0();
                in.swiggy.android.commonsui.utils.p pVarI0 = w1Var.i0();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                dagger.b bVar10 = (dagger.b) d6Var.M3.f27364a;
                dagger.b bVar11 = (dagger.b) d6Var.N3.f27364a;
                ImmutableSet immutableSetP = ImmutableSet.p(new in.swiggy.android.instamart_widgets.crossitems.c((dagger.b) d6Var.R3.f27364a));
                ImmutableSet immutableSetP2 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.inlinebanner.e((dagger.b) d6Var.S3.f27364a));
                in.swiggy.android.dynamicwidget.common.theme.d dVarB = d6Var.b();
                dagger.b bVar12 = (dagger.b) d6Var.T3.f27364a;
                in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar4 = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) d6Var.L3.get();
                in.swiggy.android.listingkit.interfaces.k kVar4 = (in.swiggy.android.listingkit.interfaces.k) d6Var.f39490m.get();
                in.swiggy.android.gridsectionfactory.view.a aVar5 = (in.swiggy.android.gridsectionfactory.view.a) d6Var.Y1.get();
                w1 w1Var4 = d6Var.b;
                ImmutableSet immutableSetP3 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.featuredproducts.m(dVarB, bVar12, aVar4, kVar4, aVar5, dagger.internal.b.a(w1Var4.E3), dagger.internal.b.a(w1Var4.La), (SharedPreferences) w1Var4.I.get()));
                ImmutableSet immutableSetP4 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.oos.d((dagger.b) d6Var.U3.f27364a));
                ImmutableSet immutableSetP5 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.infowidget.b((dagger.b) d6Var.V3.f27364a));
                ImmutableSet immutableSetP6 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.actioncard.c((dagger.b) d6Var.W3.f27364a));
                ImmutableSet immutableSetP7 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.tabular.c((dagger.b) d6Var.Z3.f27364a));
                ImmutableSet immutableSetP8 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.f((dagger.b) d6Var.a4.f27364a));
                ImmutableSet immutableSetP9 = ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.infocard.c((dagger.b) d6Var.b4.f27364a));
                w1 w1Var5 = d6Var.b;
                in.swiggy.android.feature.listing.factories.c cVarC = in.swiggy.android.feature.collection.module.a.c(eVar, bVar2, bVar3, bVar4, bVar5, str2, kVar2, dVar, aVar, eVar2, eVar3, cVar2, aVar2, kVar3, pVar2, sharedPreferences, aVar3, str3, str4, bVar6, bVar7, bVar8, bVar9, mutableLiveData, wVarJ0, pVarI0, iFeatureFlags, bVar10, bVar11, immutableSetP, immutableSetP2, immutableSetP3, immutableSetP4, immutableSetP5, immutableSetP6, immutableSetP7, immutableSetP8, immutableSetP9, ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.f((in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var5.L7.get(), (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get(), (in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (dagger.b) d6Var.c4.f27364a, (dagger.b) d6Var.d4.f27364a)), ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.offerpanel.k((dagger.b) d6Var.e4.f27364a, (dagger.b) d6Var.f4.f27364a)), dagger.internal.b.a(d6Var.g4), (dagger.b) d6Var.h4.f27364a, (dagger.b) d6Var.i4.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), w1Var.t(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) d6Var.j4.f27364a)), new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) d6Var.b.f40465j.get()), new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) d6Var.b.f40465j.get()), new in.swiggy.android.listingkit.utils.f(d6Var.g()));
                cVarC.W = (in.swiggy.android.apputils.d0) d6Var.b.l3.get();
                return cVarC;
            case 53:
                return new in.swiggy.android.mxn.analytics.c((String) d6Var.n.get());
            case 57:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 58:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 61:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 62:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) d6Var.h());
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 64:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case 65:
                d6Var.getClass();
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
            case 66:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar13 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d6Var.A3.get();
                aVar6.getClass();
                bVar13.b = aVar6;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar14 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d6Var.A3.get();
                aVar7.getClass();
                bVar14.b = aVar7;
                return ImmutableMap.l(rxWidgetType, bVar13, rxWidgetType2, bVar14);
            case 67:
                in.swiggy.android.mvvm.services.k kVar5 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar8 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.cartkit.interfaces.a aVar9 = (in.swiggy.android.cartkit.interfaces.a) c6Var.w.get();
                dagger.internal.e eVar4 = d6Var.f39490m;
                w1 w1Var6 = d6Var.b;
                boolean z2 = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar5, cVar3, jVar, iVar, aVar8, aVar9, (in.swiggy.android.listingkit.interfaces.k) eVar4.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var6.f40463h.get()), (ICartServiceProvider) c6Var.s.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) d6Var.y.get(), (in.swiggy.android.dishkit.interfaces.a) d6Var.r2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) d6Var.x1.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var6.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(z2), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var6.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) d6Var.R.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 68:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar10 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar11 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d6Var.A3.get();
                aVar11.getClass();
                aVar10.b = aVar11;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar12 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(null == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d6Var.A3.get();
                aVar13.getClass();
                aVar12.b = aVar13;
                return ImmutableMap.l(rxWidgetType3, aVar10, rxWidgetType4, aVar12);
            case 69:
                return Optional.of(dagger.internal.b.a(d6Var.F3));
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                in.swiggy.android.widget.grid.rxcards.factory.b bVar15 = new in.swiggy.android.widget.grid.rxcards.factory.b((in.swiggy.android.listingkit.interfaces.e) d6Var.D3.get(), (in.swiggy.android.listingkit.interfaces.e) d6Var.E3.get(), (in.swiggy.android.listingkit.handlers.c) d6Var.R.get(), (String) d6Var.n.get(), (io.reactivex.internal.disposables.a) d6Var.x1.get(), ((Boolean) c6Var.y.get()).booleanValue(), (IFeatureFlags) w1Var.f40463h.get());
                d6Var.f(bVar15);
                return bVar15;
            case 71:
                return new in.swiggy.android.searchresults.analytics.b("explore", "", "", false, "");
            case 72:
                return new in.swiggy.android.feature.landing.analytics.a("explore", "", "more_dishes", 2);
            case 73:
                d6Var.getClass();
                com.google.common.collect.n0 n0VarA2 = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                d6 d6Var2 = d6Var.f39481d;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(null == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d6Var2.A3.get();
                aVar14.getClass();
                cVar4.b = aVar14;
                n0VarA2.b(obj, cVar4);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar5 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar15 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d6Var2.A3.get();
                aVar15.getClass();
                cVar5.b = aVar15;
                n0VarA2.b(obj2, cVar5);
                k0.s(n0VarA2, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar6 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i6);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar16 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d6Var2.A3.get();
                aVar16.getClass();
                cVar6.b = aVar16;
                n0VarA2.b(obj3, cVar6);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar7 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar17 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d6Var2.A3.get();
                aVar17.getClass();
                cVar7.b = aVar17;
                n0VarA2.b(obj4, cVar7);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar8 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar18 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) d6Var2.A3.get();
                aVar18.getClass();
                cVar8.b = aVar18;
                n0VarA2.b(obj5, cVar8);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) d6Var2.A3.get(), n0VarA2, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i5));
            case 74:
                d6Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                m0.B(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA3, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA3, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA3, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA3, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA3, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case 75:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar19 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(null == true ? 1 : 0, 24);
                w1 w1Var7 = d6Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar19, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var7.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get(), d6Var.K3, (IFeatureFlags) w1Var7.f40463h.get(), dagger.internal.b.a(w1Var7.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var7.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var7.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var7.r.get(), (SharedPreferences) w1Var7.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var7.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var7.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var7.Y.get(), d6Var.R, w1Var7.P0(), (in.swiggy.android.analytics.impl.a) w1Var7.Q.get(), w1Var7.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), dagger.internal.b.a(w1Var7.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) d6Var.t3.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var7.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var7.Z.get(), w1Var7.n0(), w1Var7.H(), w1Var7.J0(), (in.swiggy.android.imCart.u) w1Var7.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) d6Var.f39490m.get(), (in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var7.y9.get(), w1Var7.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var7.o.get(), (in.swiggy.android.apputils.c0) w1Var7.s3.get()));
            case 76:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) d6Var.f39490m.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) d6Var.x1.get());
            case 77:
                return new in.swiggy.android.listingkit.utils.f(d6Var.g());
            case 78:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 79:
                return new in.swiggy.android.instamart_widgets.inlinebanner.usecase.h((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                return l0.a();
            case 81:
                w1 w1Var8 = d6Var.b;
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.pdp.content.b((in.swiggy.android.commonsui.utils.dls.j) w1Var8.K7.get(), (in.swiggy.android.mvvm.services.k) w1Var8.r.get()));
            case 82:
                return new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) d6Var.f39490m.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 83:
                return new in.swiggy.android.feature.search.aisuggestions.c((dagger.b) d6Var.l4.f27364a, (dagger.b) d6Var.m4.f27364a, ImmutableSet.p(new in.swiggy.android.instamart_widgets.instamartfeedback.c((dagger.b) d6Var.n4.f27364a)), (dagger.b) d6Var.o4.f27364a, (dagger.b) d6Var.I2.f27364a, (String) d6Var.n.get());
            case 84:
                return new in.swiggy.android.feature.search.aisuggestions.c((in.swiggy.android.apputils.d0) w1Var.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.listingkit.interfaces.k) d6Var.f39490m.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (String) d6Var.n.get());
            case 85:
                return new io.reactivex.processors.c();
            case 86:
                Retrofit retrofit = (Retrofit) d6Var.b.k2.get();
                in.swiggy.android.tejas.feature.search.api.c cVar9 = in.swiggy.android.tejas.feature.search.api.c.INSTANCE;
                ISearchSuggestionsApi iSearchSuggestionsApi = (ISearchSuggestionsApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit, ISearchSuggestionsApi.class);
                in.swiggy.android.tejas.feature.search.api.e eVarK = d6Var.k();
                in.swiggy.android.tejas.feature.search.api.e eVarK2 = d6Var.k();
                in.swiggy.android.tejas.feature.search.api.e eVarK3 = d6Var.k();
                in.swiggy.android.tejas.feature.search.api.e eVarK4 = d6Var.k();
                w1 w1Var9 = d6Var.b;
                return new in.swiggy.android.tejas.feature.search.c(iSearchSuggestionsApi, eVarK, eVarK2, eVarK3, eVarK4, new in.swiggy.android.tejas.feature.search.api.b((in.swiggy.android.commons.utils.a) w1Var9.f40467l.get(), (IAipSearchAPI) com.google.android.gms.internal.mlkit_genai_prompt.a.f((Retrofit) w1Var9.Z2.get(), IAipSearchAPI.class)), (in.swiggy.android.tejas.commons.transformers.c) d6Var.t4.get(), (in.swiggy.android.tejas.api.c) d6Var.u4.get(), (in.swiggy.android.tejas.commons.transformers.c) d6Var.v4.get(), new in.swiggy.android.tejas.e());
            case 87:
                return i9.j((fa) w1Var.r8.get());
            case 88:
                return in.swiggy.android.config.e.d((fa) w1Var.r8.get());
            case 89:
                return g.f((fa) w1Var.r8.get());
            case 90:
                in.swiggy.android.instamart.api.b bVarG = w1Var.G();
                in.swiggy.android.instamart.api.a aVarJ = in.swiggy.android.food.pageviewmodels.a0.j((Retrofit) w1Var.k2.get());
                dagger.internal.e eVar5 = d6Var.x4;
                w1 w1Var10 = d6Var.b;
                return new in.swiggy.android.instamart.repository.h(bVarG, aVarJ, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar5.get(), (in.swiggy.android.analytics.newrelic.b) w1Var10.f40465j.get()), (in.swiggy.android.tejas.api.c) d6Var.y4.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var10.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(z, i6));
            case 91:
                return da.b((fa) w1Var.r8.get());
            case 92:
                return i9.h((fa) w1Var.r8.get());
            case 93:
                dagger.internal.e eVar6 = d6Var.n;
                w1 w1Var11 = d6Var.b;
                String str5 = (String) eVar6.get();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(6);
                in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a aVar20 = new in.swiggy.android.widget_item_large_dinersone_restaurant.factory.a();
                aVar20.f79388a = (in.swiggy.android.analytics.interfaces.a) w1Var11.N.get();
                aVar20.b = (in.swiggy.android.commons.utils.contextservice.c) w1Var11.t.get();
                aVar20.f79389c = (IFeatureFlags) w1Var11.f40463h.get();
                aVar20.f79390d = new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var11.f40463h.get());
                aVar20.f79391e = (in.swiggy.android.repositories.interfaces.a) w1Var11.o.get();
                aVar20.f79392f = (in.swiggy.android.listingkit.interfaces.k) d6Var.f39490m.get();
                aVar20.f79394h = (io.reactivex.internal.disposables.a) d6Var.x1.get();
                aVar20.f79395i = (in.swiggy.android.commonsui.utils.dls.j) w1Var11.K7.get();
                aVar20.f79396j = (in.swiggy.android.commonsui.utils.dls.i) w1Var11.L7.get();
                aVar20.f79397k = (in.swiggy.android.mvvm.services.k) w1Var11.r.get();
                aVar20.f79398l = (in.swiggy.android.mxn.feature.dineout.viewModels.services.c) w1Var11.x9.get();
                aVar20.f79399m = (io.reactivex.processors.b) d6Var.w.get();
                aVar20.n = dagger.internal.b.a(w1Var11.y9);
                aVar20.o = (in.swiggy.android.mndutils.interfaces.p) d6Var.f39489l.get();
                aVar20.p = (SharedPreferences) w1Var11.f40459d.get();
                aVar20.f79393g = (in.swiggy.android.listingkit.handlers.a) d6Var.y.get();
                n0VarA4.b(DinersoneRestaurantEntity.class, aVar20);
                n0VarA4.b(LabelEntity.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var11.l3.get(), in.swiggy.android.tejas.feature.trackv3.b.x((String) d6Var.n.get()), (in.swiggy.android.analytics.interfaces.a) w1Var11.N.get(), (in.swiggy.android.listingkit.interfaces.k) d6Var.f39490m.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var11.t.get(), (in.swiggy.android.mvvm.services.k) w1Var11.r.get()));
                n0VarA4.b(in.swiggy.android.tejas.feature.listing.collection.model.d.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var11.l3.get(), dagger.internal.b.a(d6Var.X1), (in.swiggy.android.analytics.interfaces.a) w1Var11.N.get(), (in.swiggy.android.listingkit.interfaces.k) d6Var.f39490m.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var11.t.get(), (in.swiggy.android.mvvm.services.k) w1Var11.r.get()));
                n0VarA4.b(in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.apputils.d0) w1Var11.l3.get(), (in.swiggy.android.analytics.interfaces.a) w1Var11.N.get(), (in.swiggy.android.listingkit.interfaces.k) d6Var.f39490m.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var11.t.get(), (in.swiggy.android.mvvm.services.k) w1Var11.r.get(), (in.swiggy.android.listingkit.handlers.b) d6Var.A4.get()));
                n0VarA4.b(in.swiggy.android.tejas.feature.menu.restlicense.model.b.class, new in.swiggy.android.widget.list.expandable.cta.factory.a((in.swiggy.android.mvvm.services.k) w1Var11.r.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var11.t.get(), (in.swiggy.android.menucommons.datamodel.h1) d6Var.f39480c.x.get(), (in.swiggy.android.menu.impl.a) d6Var.q3.get(), (in.swiggy.android.differentialapps.b) w1Var11.s.get(), dagger.internal.b.a(d6Var.a2)));
                n0VarA4.b(in.swiggy.android.tejas.feature.menu.restaddress.model.b.class, new in.swiggy.android.widgetlist.menufooter.factory.a((in.swiggy.android.mvvm.services.k) w1Var11.r.get(), (in.swiggy.android.menu.impl.a) d6Var.q3.get(), (in.swiggy.android.differentialapps.b) w1Var11.s.get()));
                ImmutableMap immutableMapA = n0VarA4.a();
                in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                str5.getClass();
                immutableMapA.getClass();
                return new in.swiggy.android.listingkit.widgets.c(str5, immutableMapA, bVarT);
            case 95:
                w1 w1Var12 = d6Var.b;
                return new in.swiggy.android.tejas.feature.relevance.b(new in.swiggy.android.tejas.feature.relevance.c(in.swiggy.android.launchApi.aggregated.b.A((Retrofit) w1Var12.Z2.get()), (in.swiggy.android.commons.utils.a) w1Var12.f40467l.get()), (in.swiggy.android.tejas.commons.transformers.c) d6Var.t4.get(), new in.swiggy.android.tejas.e(), (in.swiggy.android.tejas.api.c) d6Var.u4.get(), (in.swiggy.android.tejas.commons.transformers.c) d6Var.v4.get());
            case 96:
                return new io.reactivex.disposables.a();
            case 97:
                return new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 98:
                return new in.swiggy.android.tejas.feature.search.d();
            case 99:
                return new in.swiggy.android.searchpagecommons.equitablesearch.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.searchcommons.f) w1Var.Jb.get());
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    private final Object b() {
        y1 y1Var = (y1) this.f39324d;
        j6 j6Var = (j6) this.f39325e;
        w1 w1Var = this.b;
        int i2 = this.f39323c;
        switch (i2) {
            case 0:
                TrackingFragment trackingFragment = j6Var.f39801a;
                w1 w1Var2 = j6Var.b;
                TrackingService trackingService = (TrackingService) j6Var.f39803d.get();
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commonsui.view.fonts.d dVar = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
                Retrofit retrofit = (Retrofit) w1Var2.R5.get();
                in.swiggy.android.tejas.s.INSTANCE.getClass();
                retrofit.getClass();
                Object objCreate = retrofit.create(ISwiggyApi.class);
                objCreate.getClass();
                in.swiggy.android.tejas.feature.tracking.cards.a aVar = new in.swiggy.android.tejas.feature.tracking.cards.a((ISwiggyApi) objCreate, (in.swiggy.android.tejas.commons.transformers.c) j6Var.f39804e.get());
                in.swiggy.android.dash.tracking.cards.a aVar2 = (in.swiggy.android.dash.tracking.cards.a) j6Var.f39805f.get();
                in.swiggy.android.dash.tracking.status.a aVar3 = (in.swiggy.android.dash.tracking.status.a) j6Var.f39807h.get();
                MapViewModel mapViewModel = new MapViewModel(new in.swiggy.android.tejas.feature.google.directions.c((String) j6Var.f39808i.get(), (IDirectionsAPI) j6Var.f39809j.get(), (IDirectionsSwiggyApi) j6Var.f39810k.get(), new in.swiggy.android.tejas.feature.google.signers.a(), (in.swiggy.android.tejas.commons.transformers.c) j6Var.f39812m.get(), (in.swiggy.android.tejas.commons.transformers.c) j6Var.o.get()), (in.swiggy.android.mvvm.services.k) w1Var2.r.get(), (in.swiggy.android.dash.tracking.map.a) j6Var.p.get(), (io.reactivex.disposables.a) j6Var.q.get(), (SharedPreferences) w1Var2.f40459d.get(), (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get());
                in.swiggy.android.tejas.feature.tracking.b bVar = new in.swiggy.android.tejas.feature.tracking.b(w1Var2.C(), (in.swiggy.android.tejas.commons.transformers.c) j6Var.r.get());
                in.swiggy.android.tejas.feature.timeline.b bVar2 = new in.swiggy.android.tejas.feature.timeline.b(w1Var2.C(), new in.swiggy.android.tejas.feature.timeline.c());
                SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                in.swiggy.android.repositories.nps.service.a aVar4 = (in.swiggy.android.repositories.nps.service.a) w1Var.c1.get();
                in.swiggy.android.tejas.feature.orderdetails.a aVar5 = new in.swiggy.android.tejas.feature.orderdetails.a(new in.swiggy.android.tejas.feature.order.b(w1Var2.C(), (in.swiggy.android.tejas.commons.transformers.c) j6Var.t.get()), (in.swiggy.android.tejas.commons.transformers.c) j6Var.u.get());
                in.swiggy.android.commons.utils.gson.c cVarK = in.swiggy.android.config.e.k();
                in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                io.reactivex.disposables.a aVar6 = (io.reactivex.disposables.a) j6Var.q.get();
                in.swiggy.android.analytics.interfaces.a aVar7 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                in.swiggy.android.repositories.interfaces.a aVar8 = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                in.swiggy.android.tejas.network.providers.d dVar2 = (in.swiggy.android.tejas.network.providers.d) y1Var.F.get();
                String str = (String) y1Var.C.get();
                String str2 = (String) y1Var.y.get();
                dagger.b bVar3 = (dagger.b) j6Var.D.f27364a;
                trackingFragment.getClass();
                trackingService.getClass();
                kVar.getClass();
                dVar.getClass();
                aVar2.getClass();
                aVar3.getClass();
                sharedPreferences.getClass();
                aVar4.getClass();
                cVar.getClass();
                aVar6.getClass();
                aVar7.getClass();
                aVar8.getClass();
                dVar2.getClass();
                str.getClass();
                bVar3.getClass();
                Bundle arguments = trackingFragment.getArguments();
                TimelineResponseData timelineResponseData = arguments != null ? (TimelineResponseData) arguments.getParcelable("TIMELINE_STATE") : null;
                in.swiggy.android.dash.tracking.n nVar = new in.swiggy.android.dash.tracking.n(timelineResponseData, str, str2, timelineResponseData != null ? timelineResponseData.getOrderJobId() : null, aVar5, trackingService, kVar, dVar, aVar, aVar2, aVar3, mapViewModel, bVar, bVar2, aVar4, cVarK, cVar, aVar6, aVar7, sharedPreferences, aVar8, dVar2);
                bVar3.injectMembers(nVar);
                return nVar;
            case 1:
                TrackingService trackingService2 = new TrackingService(j6Var.f39801a);
                trackingService2.b = (in.swiggy.android.navigation.a) j6Var.f39802c.q.get();
                return trackingService2;
            case 2:
                in.swiggy.android.tejas.feature.tracking.cards.transfomer.a aVar9 = new in.swiggy.android.tejas.feature.tracking.cards.transfomer.a();
                in.swiggy.android.tejas.feature.tracking.cards.b bVar4 = in.swiggy.android.tejas.feature.tracking.cards.b.INSTANCE;
                return aVar9;
            case 3:
                TrackingFragment trackingFragment2 = j6Var.f39801a;
                w1 w1Var3 = j6Var.b;
                return new in.swiggy.android.dash.tracking.cards.a(trackingFragment2, (SharedPreferences) w1Var3.f40459d.get(), (in.swiggy.android.differentialapps.b) w1Var3.s.get());
            case 4:
                return new in.swiggy.android.dash.tracking.status.a((Fragment) j6Var.f39806g.get(), (IFeatureFlags) j6Var.b.f40463h.get());
            case 5:
                TrackingFragment trackingFragment3 = j6Var.f39801a;
                trackingFragment3.getClass();
                return trackingFragment3;
            case 6:
                in.swiggy.android.tejas.feature.google.directions.d dVar3 = in.swiggy.android.tejas.feature.google.directions.d.INSTANCE;
                return "https://maps.googleapis.com";
            case 7:
                Retrofit retrofit3 = (Retrofit) w1Var.X5.get();
                in.swiggy.android.tejas.feature.google.directions.d dVar4 = in.swiggy.android.tejas.feature.google.directions.d.INSTANCE;
                return (IDirectionsAPI) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit3, IDirectionsAPI.class);
            case 8:
                Retrofit retrofit4 = (Retrofit) w1Var.Eb.get();
                in.swiggy.android.tejas.feature.google.directions.d dVar5 = in.swiggy.android.tejas.feature.google.directions.d.INSTANCE;
                return (IDirectionsSwiggyApi) com.google.android.gms.internal.mlkit_genai_prompt.a.f(retrofit4, IDirectionsSwiggyApi.class);
            case 9:
                in.swiggy.android.tejas.feature.google.directions.transformer.b bVar5 = (in.swiggy.android.tejas.feature.google.directions.transformer.b) j6Var.f39811l.get();
                in.swiggy.android.tejas.feature.google.directions.d dVar6 = in.swiggy.android.tejas.feature.google.directions.d.INSTANCE;
                bVar5.getClass();
                return bVar5;
            case 10:
                return new in.swiggy.android.tejas.feature.google.directions.transformer.b(new in.swiggy.android.tejas.feature.google.directions.transformer.a());
            case 11:
                in.swiggy.android.tejas.feature.google.directions.transformer.c cVar2 = (in.swiggy.android.tejas.feature.google.directions.transformer.c) j6Var.n.get();
                in.swiggy.android.tejas.feature.google.directions.d dVar7 = in.swiggy.android.tejas.feature.google.directions.d.INSTANCE;
                cVar2.getClass();
                return cVar2;
            case 12:
                return new in.swiggy.android.tejas.feature.google.directions.transformer.c(new in.swiggy.android.tejas.feature.google.directions.transformer.a());
            case 13:
                return new in.swiggy.android.dash.tracking.map.a((Fragment) j6Var.f39806g.get());
            case 14:
                return new io.reactivex.disposables.a();
            case 15:
                j6Var.getClass();
                in.swiggy.android.tejas.feature.tracking.e eVar = new in.swiggy.android.tejas.feature.tracking.e(new in.swiggy.android.tejas.feature.tracking.transformers.a());
                in.swiggy.android.tejas.feature.tracking.c cVar3 = in.swiggy.android.tejas.feature.tracking.c.INSTANCE;
                return eVar;
            case 16:
                in.swiggy.android.tejas.feature.order.f fVar = new in.swiggy.android.tejas.feature.order.f(new in.swiggy.android.tejas.feature.order.e((in.swiggy.android.tejas.commons.transformers.c) j6Var.s.get()));
                in.swiggy.android.tejas.feature.order.c cVar4 = in.swiggy.android.tejas.feature.order.c.INSTANCE;
                return fVar;
            case 17:
                j6Var.getClass();
                in.swiggy.android.tejas.feature.order.d dVar8 = new in.swiggy.android.tejas.feature.order.d(in.swiggy.android.config.e.k());
                in.swiggy.android.tejas.feature.order.c cVar5 = in.swiggy.android.tejas.feature.order.c.INSTANCE;
                return dVar8;
            case 18:
                in.swiggy.android.tejas.feature.orderdetails.c cVar6 = new in.swiggy.android.tejas.feature.orderdetails.c();
                in.swiggy.android.tejas.feature.orderdetails.b bVar6 = in.swiggy.android.tejas.feature.orderdetails.b.INSTANCE;
                return cVar6;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.commonsFeature.utils.a((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 20:
                Fragment fragment = (Fragment) j6Var.f39806g.get();
                w1 w1Var4 = j6Var.b;
                in.swiggy.android.repositories.interfaces.a aVar10 = (in.swiggy.android.repositories.interfaces.a) w1Var4.o.get();
                fragment.getClass();
                aVar10.getClass();
                in.swiggy.android.dash.timeline.k kVar2 = new in.swiggy.android.dash.timeline.k();
                kVar2.f40971a = fragment;
                kVar2.b = aVar10;
                kVar2.f40972c = (in.swiggy.android.navigation.a) j6Var.f39802c.q.get();
                return kVar2;
            case 21:
                return new in.swiggy.android.tejas.feature.statusupdate.a(w1Var.C(), (in.swiggy.android.tejas.commons.transformers.c) j6Var.x.get());
            case 22:
                in.swiggy.android.tejas.feature.statusupdate.b bVar7 = in.swiggy.android.tejas.feature.statusupdate.b.INSTANCE;
                return new in.swiggy.android.tejas.transformer.b();
            default:
                defpackage.e.d(i2);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object c() {
        g6 g6Var = (g6) this.f39324d;
        h6 h6Var = (h6) this.f39325e;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        int i5 = 1;
        boolean z = false;
        w1 w1Var = this.b;
        int i6 = this.f39323c;
        switch (i6) {
            case 0:
                g6 g6Var2 = h6Var.f39714c;
                TrackApis trackApis = (TrackApis) g6Var2.v.get();
                in.swiggy.android.track.v4.repository.local.c cVar = new in.swiggy.android.track.v4.repository.local.c(h6Var.f39713a, new in.swiggy.android.mxn.feature.floatingwidget.view.a(7));
                TrackOrderFragmentV4 trackOrderFragmentV4 = h6Var.f39713a;
                w1 w1Var2 = h6Var.b;
                ImmutableSet immutableSetQ = ImmutableSet.q(cVar, new in.swiggy.android.track.v4.repository.local.crosssell.e(trackOrderFragmentV4, w1Var2.G(), (in.swiggy.android.tejas.api.c) h6Var.f39716e.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get()), new in.swiggy.android.track.v4.repository.local.crosssell.d((in.swiggy.android.tejas.commons.transformers.c) h6Var.f39717f.get()), (in.swiggy.android.imCart.y) w1Var2.E3.get(), (in.swiggy.android.instamart.repository.k) w1Var2.Y.get()));
                kotlinx.coroutines.flow.c0 c0Var = (kotlinx.coroutines.flow.c0) h6Var.f39718g.get();
                in.swiggy.android.dls.titleBar.delegate.f fVar = new in.swiggy.android.dls.titleBar.delegate.f(new in.swiggy.android.services.track.a((in.swiggy.android.analytics.interfaces.a) g6Var2.f39659c.N.get(), in.swiggy.android.analytics_sdk.b.u()), 20);
                immutableSetQ.getClass();
                c0Var.getClass();
                in.swiggy.android.track.v4.repository.a aVar = new in.swiggy.android.track.v4.repository.a(CollectionsKt.E0(immutableSetQ));
                kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
                in.swiggy.android.track.v4.repository.j jVar = new in.swiggy.android.track.v4.repository.j(trackApis, aVar, kotlinx.coroutines.scheduling.d.f88225a, c0Var, fVar);
                in.swiggy.android.track.v4.repository.e eVar2 = (in.swiggy.android.track.v4.repository.e) g6Var.B.get();
                in.swiggy.android.repositories.interfaces.b bVar = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) w1Var.f40463h.get();
                in.swiggy.android.tejas.commons.transformers.c cVar2 = (in.swiggy.android.tejas.commons.transformers.c) h6Var.f39719h.get();
                in.swiggy.android.tejas.commons.transformers.c cVar3 = (in.swiggy.android.tejas.commons.transformers.c) h6Var.f39720i.get();
                in.swiggy.android.tejas.commons.transformers.c cVar4 = (in.swiggy.android.tejas.commons.transformers.c) h6Var.f39721j.get();
                in.swiggy.android.tejas.commons.transformers.c cVar5 = (in.swiggy.android.tejas.commons.transformers.c) h6Var.f39722k.get();
                in.swiggy.android.tejas.commons.transformers.c cVar6 = (in.swiggy.android.tejas.commons.transformers.c) h6Var.f39723l.get();
                in.swiggy.android.tejas.commons.transformers.c cVar7 = (in.swiggy.android.tejas.commons.transformers.c) h6Var.f39724m.get();
                in.swiggy.android.tejas.commons.transformers.c cVar8 = (in.swiggy.android.tejas.commons.transformers.c) h6Var.n.get();
                in.swiggy.android.tejas.commons.transformers.c cVar9 = (in.swiggy.android.tejas.commons.transformers.c) h6Var.o.get();
                in.swiggy.android.tejas.commons.transformers.c cVar10 = (in.swiggy.android.tejas.commons.transformers.c) h6Var.p.get();
                in.swiggy.android.tejas.commons.transformers.c cVar11 = (in.swiggy.android.tejas.commons.transformers.c) h6Var.q.get();
                in.swiggy.android.tejas.commons.transformers.c cVar12 = (in.swiggy.android.tejas.commons.transformers.c) h6Var.r.get();
                in.swiggy.android.tejas.commons.transformers.c cVar13 = (in.swiggy.android.tejas.commons.transformers.c) h6Var.s.get();
                in.swiggy.android.tejas.commons.transformers.c cVar14 = (in.swiggy.android.tejas.commons.transformers.c) h6Var.t.get();
                in.swiggy.android.tejas.commons.transformers.c cVar15 = (in.swiggy.android.tejas.commons.transformers.c) h6Var.u.get();
                in.swiggy.android.tejas.commons.transformers.c cVar16 = (in.swiggy.android.tejas.commons.transformers.c) h6Var.v.get();
                cVar2.getClass();
                cVar3.getClass();
                cVar4.getClass();
                cVar5.getClass();
                cVar6.getClass();
                cVar7.getClass();
                cVar8.getClass();
                cVar9.getClass();
                cVar10.getClass();
                cVar11.getClass();
                cVar12.getClass();
                cVar13.getClass();
                cVar14.getClass();
                cVar15.getClass();
                cVar16.getClass();
                z2 z2Var = new z2();
                z2Var.f40674a = cVar2;
                z2Var.b = cVar3;
                z2Var.f40675c = cVar4;
                z2Var.f40676d = cVar5;
                z2Var.f40677e = cVar6;
                z2Var.f40678f = cVar7;
                z2Var.f40679g = cVar8;
                z2Var.f40680h = cVar9;
                z2Var.f40681i = cVar10;
                z2Var.f40682j = cVar11;
                z2Var.f40683k = cVar12;
                z2Var.f40684l = cVar13;
                z2Var.f40685m = cVar14;
                z2Var.n = cVar15;
                z2Var.o = cVar16;
                in.swiggy.android.track.v4.viewmodels.p pVar = new in.swiggy.android.track.v4.viewmodels.p(jVar, eVar2, bVar, iFeatureFlags, z2Var, (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (String) g6Var.E.get(), (in.swiggy.android.track.v4.navigation.a) h6Var.x.get(), (in.swiggy.android.track.v4.navigation.b) h6Var.w.get(), (in.swiggy.android.mndutils.interfaces.p) h6Var.y.get(), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(h6Var.A), dagger.internal.b.a(g6Var.H), dagger.internal.b.a(g6Var.D));
                pVar.v = dagger.internal.b.a(h6Var.e3);
                pVar.w = dagger.internal.b.a(h6Var.M2);
                w1 w1Var3 = h6Var.b;
                pVar.x = (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get();
                pVar.y = dagger.internal.b.a(h6Var.A3);
                pVar.z = w1Var3.t();
                pVar.A = h6Var.f();
                pVar.B = dagger.internal.b.a(w1Var3.f40459d);
                pVar.C = dagger.internal.b.a(w1Var3.K7);
                pVar.D = dagger.internal.b.a(w1Var3.L7);
                pVar.E = dagger.internal.b.a(h6Var.B3);
                pVar.F = (io.reactivex.processors.b) h6Var.C.get();
                pVar.G = (in.swiggy.android.commonsFeature.notification.c) w1Var3.A7.get();
                pVar.H = dagger.internal.b.a(w1Var3.C7);
                dagger.internal.b.a(w1Var3.Z1);
                pVar.I = dagger.internal.b.a(w1Var3.D9);
                pVar.J = dagger.internal.b.a(w1Var3.U7);
                pVar.K = dagger.internal.b.a(w1Var3.c8);
                pVar.L = (in.swiggy.android.differentialapps.b) w1Var3.s.get();
                pVar.M = (kotlinx.coroutines.flow.c0) h6Var.Q.get();
                pVar.N = (kotlinx.coroutines.flow.c0) h6Var.R.get();
                pVar.O = dagger.internal.b.a(w1Var3.v8);
                pVar.P = dagger.internal.b.a(h6Var.C3);
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) w1Var3.N.get();
                g6 g6Var3 = h6Var.f39714c;
                pVar.Q = new in.swiggy.android.track.v4.viewmodels.immersiveads.j(aVar2, (in.swiggy.android.track.v4.repository.e) g6Var3.B.get(), (String) g6Var3.E.get());
                pVar.R = (in.swiggy.android.commons.utils.a) w1Var3.f40467l.get();
                pVar.S = (in.swiggy.android.tejas.feature.overlay.a) w1Var3.c9.get();
                pVar.T = dagger.internal.b.a(w1Var3.o);
                w1 w1Var4 = g6Var3.f39659c;
                Retrofit.Builder builderF0 = w1Var4.F0();
                in.swiggy.android.tejas.api.a aVar3 = (in.swiggy.android.tejas.api.a) w1Var4.F.get();
                aVar3.getClass();
                ((in.swiggy.android.dependencyconfig.b) aVar3).b.getClass();
                Retrofit retrofitBuild = builderF0.baseUrl("https://pos.swiggy.com").build();
                retrofitBuild.getClass();
                in.swiggy.android.track.v4.api.a aVar4 = (in.swiggy.android.track.v4.api.a) retrofitBuild.create(in.swiggy.android.track.v4.api.a.class);
                com.facebook.appevents.internal.e.i(aVar4);
                pVar.r2 = new in.swiggy.android.track.v4.repository.a(aVar4);
                pVar.s2 = new in.swiggy.android.dls.titleBar.delegate.f(new in.swiggy.android.services.track.a((in.swiggy.android.analytics.interfaces.a) g6Var3.f39659c.N.get(), in.swiggy.android.analytics_sdk.b.u()), 20);
                return pVar;
            case 1:
                return i9.h((fa) w1Var.r8.get());
            case 2:
                fa faVar = (fa) w1Var.r8.get();
                faVar.getClass();
                o6 o6Var = (o6) faVar;
                return new in.swiggy.android.tejas.im.configs.e(o6Var.h(), dagger.internal.b.a(o6Var.I), new in.swiggy.android.tejas.im.configs.b(dagger.internal.b.a(o6Var.I)));
            case 3:
                return kotlinx.coroutines.flow.i.a(Boolean.FALSE);
            case 4:
                fa faVar2 = (fa) w1Var.r8.get();
                faVar2.getClass();
                return new in.swiggy.android.track.v4.data.toolbarwidget.transformer.a(new in.swiggy.android.tejas.commons.gradient.d(), ((o6) faVar2).a());
            case 5:
                fa faVar3 = (fa) w1Var.r8.get();
                faVar3.getClass();
                o6 o6Var2 = (o6) faVar3;
                return new in.swiggy.android.track.v4.data.mapwidget.transformer.b(new in.swiggy.android.track.v4.data.mapwidget.transformer.a((in.swiggy.android.tejas.commons.transformers.c) o6Var2.f40074f.get()), new in.swiggy.android.accounts.order.b(new in.swiggy.android.track.v4.data.mapwidget.transformer.a((in.swiggy.android.tejas.commons.transformers.c) o6Var2.f40074f.get()), i2));
            case 6:
                fa faVar4 = (fa) w1Var.r8.get();
                faVar4.getClass();
                o6 o6Var3 = (o6) faVar4;
                return new in.swiggy.android.track.v4.data.nba.transformer.a(o6Var3.n0(), o6Var3.g0(), new GridPaddingTransformer(), (in.swiggy.android.tejas.commons.transformers.c) o6Var3.f40075g.get());
            case 7:
                fa faVar5 = (fa) w1Var.r8.get();
                faVar5.getClass();
                o6 o6Var4 = (o6) faVar5;
                return new in.swiggy.android.track.v4.data.criticalcomms.transformer.a(o6Var4.n0(), new GridPaddingTransformer(), (in.swiggy.android.tejas.commons.transformers.c) o6Var4.f40075g.get());
            case 8:
                fa faVar6 = (fa) w1Var.r8.get();
                faVar6.getClass();
                o6 o6Var5 = (o6) faVar6;
                return new in.swiggy.android.track.v4.data.actionableinfo.transformer.b(new GridPaddingTransformer(), o6Var5.a(), (in.swiggy.android.tejas.commons.transformers.c) o6Var5.f40075g.get());
            case 9:
                fa faVar7 = (fa) w1Var.r8.get();
                faVar7.getClass();
                o6 o6Var6 = (o6) faVar7;
                return new in.swiggy.android.track.v4.data.statuswidget.transformer.a(o6Var6.g0(), (in.swiggy.android.tejas.commons.transformers.c) o6Var6.f40078j.get(), new in.swiggy.android.tejas.commons.gradient.d(), new GridPaddingTransformer(), (in.swiggy.android.tejas.commons.transformers.c) o6Var6.f40074f.get(), (in.swiggy.android.tejas.commons.transformers.c) o6Var6.f40075g.get());
            case 10:
                fa faVar8 = (fa) w1Var.r8.get();
                faVar8.getClass();
                return ((o6) faVar8).w();
            case 11:
                fa faVar9 = (fa) w1Var.r8.get();
                faVar9.getClass();
                return new in.swiggy.android.accounts.order.b(((o6) faVar9).w(), i3);
            case 12:
                ((fa) w1Var.r8.get()).getClass();
                return new in.swiggy.android.track.v4.data.orderdetailssummarywidget.transformer.a();
            case 13:
                fa faVar10 = (fa) w1Var.r8.get();
                faVar10.getClass();
                o6 o6Var7 = (o6) faVar10;
                return new in.swiggy.android.track.v4.data.savingswidget.transformer.a((in.swiggy.android.tejas.commons.transformers.c) o6Var7.f40074f.get(), (in.swiggy.android.tejas.commons.transformers.c) o6Var7.f40075g.get());
            case 14:
                fa faVar11 = (fa) w1Var.r8.get();
                faVar11.getClass();
                return ((o6) faVar11).N();
            case 15:
                fa faVar12 = (fa) w1Var.r8.get();
                faVar12.getClass();
                return new in.swiggy.android.track.v4.data.actionableinfo.transformer.b(((o6) faVar12).n0(), new GridPaddingTransformer(), new AnalyticsTransformer());
            case 16:
                fa faVar13 = (fa) w1Var.r8.get();
                faVar13.getClass();
                return new in.swiggy.android.track.v4.data.orderitemscallout.transformer.a(((o6) faVar13).n0(), new GridPaddingTransformer(), new AnalyticsTransformer());
            case 17:
                fa faVar14 = (fa) w1Var.r8.get();
                faVar14.getClass();
                o6 o6Var8 = (o6) faVar14;
                return new in.swiggy.android.track.v4.data.openboxdelivery.transformer.a(new in.swiggy.android.tejas.feature.openboxdelivery.transformers.b(o6Var8.h(), new AnalyticsTransformer(), new in.swiggy.android.tejas.feature.openboxdelivery.transformers.a()), o6Var8.n0(), new AnalyticsTransformer(), new in.swiggy.android.tejas.feature.openboxdelivery.transformers.a(), new GridPaddingTransformer());
            case 18:
                fa faVar15 = (fa) w1Var.r8.get();
                faVar15.getClass();
                return new in.swiggy.android.tejas.feature.listing.faq.transformer.b(new in.swiggy.android.tejas.feature.listing.faq.transformer.a((in.swiggy.android.tejas.commons.transformers.c) ((o6) faVar15).f40074f.get()));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.track.v4.navigation.a((in.swiggy.android.track.v4.navigation.b) h6Var.w.get());
            case 20:
                return new in.swiggy.android.track.v4.navigation.b();
            case 21:
                return new in.swiggy.android.discovery.navigation.b();
            case 22:
                return new in.swiggy.android.track.v4.viewmodels.crosssell.c((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.instamart.repository.i) w1Var.y2.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.interfaces.k) h6Var.z.get(), (SharedPreferences) w1Var.I.get());
            case 23:
                return new in.swiggy.android.discovery.navigation.a((in.swiggy.android.mndutils.interfaces.p) h6Var.y.get());
            case 24:
                String str = (String) g6Var.E.get();
                Map mapG = h6Var.g();
                in.swiggy.android.viewmodelfactoryutils.b bVarT = w1Var.t();
                str.getClass();
                mapG.getClass();
                return new in.swiggy.android.listingkit.widgets.c(str, mapG, bVarT);
            case 25:
                return new io.reactivex.disposables.a();
            case 26:
                return new io.reactivex.processors.c();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
            case 34:
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
            case 52:
            case 54:
            case 55:
            case 62:
            case 74:
            case 75:
            case 76:
            case 81:
            case 95:
                return null;
            case 28:
                return new in.swiggy.android.viewmodelfactoryutils.l(ImmutableSet.p((in.swiggy.android.viewmodelfactoryutils.e) h6Var.N2.get()), h6Var.f(), w1Var.t(), (String) g6Var.E.get());
            case 29:
                return new in.swiggy.android.track.mxncards.factories.a((in.swiggy.android.listingkit.interfaces.e) h6Var.E.get(), (dagger.b) h6Var.K.f27364a, (dagger.b) h6Var.L.f27364a, (dagger.b) h6Var.M.f27364a, (dagger.b) h6Var.N.f27364a, (dagger.b) h6Var.O.f27364a, (dagger.b) h6Var.S.f27364a, (dagger.b) h6Var.T.f27364a, (dagger.b) h6Var.U.f27364a, (dagger.b) h6Var.V.f27364a, (String) g6Var.E.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.e) w1Var.G5.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.listingkit.interfaces.k) h6Var.z.get(), (in.swiggy.android.mndutils.interfaces.p) h6Var.y.get(), (io.reactivex.internal.disposables.a) h6Var.B.get(), dagger.internal.b.a(w1Var.Y), (MutableLiveData) h6Var.W.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (dagger.b) h6Var.J2.f27364a, (dagger.b) h6Var.K2.f27364a, (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get(), (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get(), (in.swiggy.android.track.v4.navigation.a) h6Var.x.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), w1Var.t(), (in.swiggy.android.apputils.d0) w1Var.l3.get(), dagger.internal.b.a(h6Var.L2), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
            case 30:
                return new in.swiggy.android.feature.landing.analytics.c((String) h6Var.f39714c.E.get(), 5);
            case 31:
                io.reactivex.processors.b bVar2 = (io.reactivex.processors.b) h6Var.C.get();
                bVar2.getClass();
                return bVar2;
            case 32:
                return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) h6Var.G.get());
            case 33:
                h6Var.getClass();
                com.google.common.collect.n0 n0VarA = ImmutableMap.a(16);
                n0VarA.b(in.swiggy.android.widgetlist.menufooter.di.a.class, l0.x(n0VarA, in.swiggy.android.widget.list.label.di.a.class, k0.q(n0VarA, in.swiggy.android.widget.instamart.grid.di.a.class, k0.A(n0VarA, in.swiggy.android.widget.grid.rxcards.view.di.b.class, in.swiggy.android.compose.screen.host.o6.r(n0VarA, in.swiggy.android.dovoucher.di.a.class, in.swiggy.android.widget.clustercard.di.a.class, in.swiggy.android.widget.griddishfirst.view.di.a.class, in.swiggy.android.widget.grid.meals.view.di.a.class), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.class, in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.class), in.swiggy.android.instamart_widgets.di.a.class, in.swiggy.android.instamart_widgets.di.b.class), in.swiggy.android.widget.list.expandable.cta.di.a.class, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.class));
                n0VarA.b(in.swiggy.android.feature.home.bookinghud.f.class, in.swiggy.android.feature.collection.module.a.e());
                n0VarA.b(in.swiggy.android.dodineoutwidgets.di.a.class, in.swiggy.android.dagger.gifting.a.e());
                return in.swiggy.android.feature.suggester.fragment.a.b(n0VarA.a());
            case 36:
                return kotlinx.coroutines.flow.i.a(0);
            case 37:
                return kotlinx.coroutines.flow.i.a(EmptyList.f87280a);
            case 38:
                return kotlinx.coroutines.flow.i.a(TrackImmersiveMapTransition.IDLE);
            case 39:
                return new MutableLiveData();
            case 40:
                return new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var.f40463h.get());
            case RequestError.NO_DEV_KEY /* 41 */:
                return new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 42:
                return new in.swiggy.android.dynamicwidget.common.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 43:
                return new in.swiggy.android.dynamicwidget.common.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 44:
                return new in.swiggy.android.tejas.feature.dynamicwidget.network.a(w1Var.s());
            case 45:
                return new in.swiggy.android.listingkit.utils.h((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 46:
                return new in.swiggy.android.mxn.feature.dynamicwidget.h((com.google.android.exoplayer2.r) w1Var.n9.get(), (Context) w1Var.f40460e.f27364a, (SharedPreferences) w1Var.f40459d.get());
            case 47:
                return new in.swiggy.android.mxn.feature.dynamicwidget.utils.b((Context) w1Var.f40460e.f27364a);
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return new in.swiggy.android.tejas.feature.home.grid.service.a(w1Var.G0());
            case 49:
                return new in.swiggy.android.mxn.utils.h((IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 50:
                return new in.swiggy.android.mxn.utils.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
            case 51:
                return new in.swiggy.android.dish.impl.a();
            case 53:
                g6 g6Var4 = h6Var.f39714c;
                return new in.swiggy.android.itemcollection.quicks.analytics.a((String) g6Var4.E.get(), dagger.internal.b.a(h6Var.b.N), (String) g6Var4.E.get());
            case 56:
                return new in.swiggy.android.widget.instamart.item.kit.analytics.a((in.swiggy.android.instamart.repository.k) w1Var.Y.get());
            case 57:
                return in.swiggy.android.food.pageviewmodels.a0.i((ImmutableMap) h6Var.e());
            case 58:
                return new in.swiggy.android.widgetitem.dishfirst.kit.c();
            case 59:
                return new in.swiggy.dls.componentkit.menuitem.usecase.b();
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                return new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 61:
                return new in.swiggy.android.dynamicwidget.common.c((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                h6Var.getClass();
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
            case 64:
                in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                dagger.internal.c cVar17 = h6Var.g1;
                w1 w1Var5 = h6Var.b;
                in.swiggy.android.widget.item.meals.d dVar = new in.swiggy.android.widget.item.meals.d(aVar5, (dagger.b) cVar17.f27364a, (io.reactivex.internal.disposables.a) h6Var.B.get());
                dVar.f74521e = new in.swiggy.android.dynamicwidget.common.theme.d((in.swiggy.android.mvvm.services.k) w1Var5.r.get(), (in.swiggy.android.analytics.newrelic.b) w1Var5.f40465j.get());
                dVar.f74522f = (in.swiggy.android.dish.impl.a) h6Var.g2.get();
                dVar.f74523g = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
                dVar.f74524h = (in.swiggy.android.commonsui.utils.dls.j) w1Var5.K7.get();
                dVar.f74525i = (IFeatureFlags) w1Var5.f40463h.get();
                dVar.f74526j = (SharedPreferences) w1Var5.f40459d.get();
                dVar.f74527k = (in.swiggy.android.apputils.c0) w1Var5.s3.get();
                dVar.f74520d = (in.swiggy.android.dishkit.interfaces.a) h6Var.h2.get();
                dVar.f74528l = (in.swiggy.android.listingkit.handlers.c) h6Var.I.get();
                return dVar;
            case 65:
                RxWidgetType rxWidgetType = RxWidgetType.CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar3 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) h6Var.A2.get();
                aVar6.getClass();
                bVar3.b = aVar6;
                RxWidgetType rxWidgetType2 = RxWidgetType.GRID_RESTAURANT;
                in.swiggy.android.widget.grid.rxcards.items.factories.b bVar4 = new in.swiggy.android.widget.grid.rxcards.items.factories.b(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar7 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) h6Var.A2.get();
                aVar7.getClass();
                bVar4.b = aVar7;
                return ImmutableMap.l(rxWidgetType, bVar3, rxWidgetType2, bVar4);
            case 66:
                in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                in.swiggy.android.commons.utils.contextservice.c cVar18 = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                in.swiggy.android.commonsui.utils.dls.j jVar2 = (in.swiggy.android.commonsui.utils.dls.j) w1Var.K7.get();
                in.swiggy.android.commonsui.utils.dls.i iVar = (in.swiggy.android.commonsui.utils.dls.i) w1Var.L7.get();
                in.swiggy.android.analytics.interfaces.a aVar8 = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                dagger.internal.e eVar3 = h6Var.x2;
                w1 w1Var6 = h6Var.b;
                boolean z2 = false;
                return new in.swiggy.android.widget.grid.rxcards.dependencies.a(kVar, cVar18, jVar2, iVar, aVar8, (in.swiggy.android.cartkit.interfaces.a) eVar3.get(), (in.swiggy.android.listingkit.interfaces.k) h6Var.z.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get(), (SharedPreferences) w1Var.f40459d.get(), new in.swiggy.android.apputils.configurablerating.b((IFeatureFlags) w1Var6.f40463h.get()), (ICartServiceProvider) g6Var.J.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.listingkit.handlers.a) h6Var.D.get(), (in.swiggy.android.dishkit.interfaces.a) h6Var.h2.get(), new in.swiggy.android.apputils.usecase.d((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.widget.restaurant.commons.services.i) w1Var.r9.get(), (io.reactivex.internal.disposables.a) h6Var.B.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.widget.compact.item.v2.compose.factory.j((IFeatureFlags) w1Var6.f40463h.get()), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(z2), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 28), new in.swiggy.android.mxn_common.helpers.b(false), new in.swiggy.android.mxn.feature.floatingwidget.view.a(z2, 29), w1Var.j0(), w1Var.i0(), new in.swiggy.android.widget.compact.item.compose.factory.j((IFeatureFlags) w1Var6.f40463h.get()), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.listingkit.handlers.c) h6Var.I.get(), (in.swiggy.android.widget.commons.relevance.b) w1Var.L9.get(), new in.swiggy.android.perfmetrics.l((in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get()), new in.swiggy.dls.componentkit.menuitem.usecase.a(), new in.swiggy.dls.componentkit.menuitem.usecase.b(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.smart_filters.f) w1Var.g3.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
            case 67:
                RxWidgetType rxWidgetType3 = RxWidgetType.RESTAURANT_COLLECTION;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar9 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar10 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) h6Var.A2.get();
                aVar10.getClass();
                aVar9.b = aVar10;
                RxWidgetType rxWidgetType4 = RxWidgetType.SIMILAR_CHICLET;
                in.swiggy.android.widget.grid.rxcards.items.factories.a aVar11 = new in.swiggy.android.widget.grid.rxcards.items.factories.a(null == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar12 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) h6Var.A2.get();
                aVar12.getClass();
                aVar11.b = aVar12;
                return ImmutableMap.l(rxWidgetType3, aVar9, rxWidgetType4, aVar11);
            case 68:
                h6Var.getClass();
                com.google.common.collect.n0 n0VarA3 = ImmutableMap.a(8);
                Object obj = RxWidgetType.FAVOURITE_ADAPTIVE_CHICLET;
                h6 h6Var2 = h6Var.f39715d;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar19 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(null == true ? 1 : 0);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar13 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) h6Var2.A2.get();
                aVar13.getClass();
                cVar19.b = aVar13;
                n0VarA3.b(obj, cVar19);
                Object obj2 = RxWidgetType.FAVOURITE_SWIGGY_ONE_BRANDS;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar20 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i3);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar14 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) h6Var2.A2.get();
                aVar14.getClass();
                cVar20.b = aVar14;
                n0VarA3.b(obj2, cVar20);
                k0.s(n0VarA3, RxWidgetType.FAVOURITE_DLS_CHICLET);
                Object obj3 = RxWidgetType.FAVOURITE_TYPE_TRENDING;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar21 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i4);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar15 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) h6Var2.A2.get();
                aVar15.getClass();
                cVar21.b = aVar15;
                n0VarA3.b(obj3, cVar21);
                Object obj4 = RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS;
                int i7 = 2;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar22 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i7);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar16 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) h6Var2.A2.get();
                aVar16.getClass();
                cVar22.b = aVar16;
                n0VarA3.b(obj4, cVar22);
                in.swiggy.android.compose.screen.host.o6.v(n0VarA3, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRAND_BANNER);
                Object obj5 = RxWidgetType.FAVOURITE_ITEM;
                in.swiggy.android.widget.grid.rxcards.items.factories.c cVar23 = new in.swiggy.android.widget.grid.rxcards.items.factories.c(i5);
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar17 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) h6Var2.A2.get();
                aVar17.getClass();
                cVar23.b = aVar17;
                n0VarA3.b(obj5, cVar23);
                return com.swiggy.assure.v1.x0.e((in.swiggy.android.widget.grid.rxcards.dependencies.a) h6Var2.A2.get(), n0VarA3, RxWidgetType.FAVOURITE_TYPE_POPULAR_BRANDS_TOING, new in.swiggy.android.widget.grid.rxcards.items.factories.d(i7));
            case 69:
                h6Var.getClass();
                com.google.common.collect.n0 n0VarA4 = ImmutableMap.a(8);
                m0.B(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2);
                l0.C(n0VarA4, DinersoneRestaurantType.MINIATURE);
                l0.y(n0VarA4, DinersoneRestaurantType.FEATURED);
                m0.C(n0VarA4, DinersoneRestaurantType.NEARBY);
                l0.D(n0VarA4, DinersoneRestaurantType.NEARBY_PAY_CX);
                l0.D(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_GENERIC_SMALL);
                m0.D(n0VarA4, DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE);
                return m0.a(n0VarA4, DinersoneRestaurantType.WIDGET_TYPE_PAGER);
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar18 = new in.swiggy.android.mxn.feature.floatingwidget.view.a(null == true ? 1 : 0, 24);
                w1 w1Var7 = h6Var.b;
                return new in.swiggy.android.widget.instamart.item.kit.dependencies.a(aVar18, new in.swiggy.android.widget.instamart.item.dependencies.a((in.swiggy.android.widget.instamart.item.kit.pdp.a) w1Var7.Aa.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var7.t.get(), h6Var.H2, (IFeatureFlags) w1Var7.f40463h.get(), dagger.internal.b.a(w1Var7.u5), (in.swiggy.android.commonsui.utils.dls.j) w1Var7.K7.get(), (in.swiggy.android.commonsui.utils.dls.i) w1Var7.L7.get(), (in.swiggy.android.mvvm.services.k) w1Var7.r.get(), (SharedPreferences) w1Var7.f40459d.get(), (in.swiggy.android.instamart.provider.a) w1Var7.Ca.get(), (in.swiggy.android.widget.instamart.item.kit.analytics.b) w1Var7.Da.get(), (in.swiggy.android.instamart.repository.k) w1Var7.Y.get(), h6Var.I, w1Var7.P0(), (in.swiggy.android.analytics.impl.a) w1Var7.Q.get(), w1Var7.j0(), (in.swiggy.android.analytics.interfaces.a) w1Var7.N.get(), dagger.internal.b.a(w1Var7.H7), (in.swiggy.android.widget.instamart.item.kit.analytics.a) h6Var.o2.get(), (in.swiggy.android.commonsui.exoplayerpool.c) w1Var7.Fa.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var7.Z.get(), w1Var7.n0(), w1Var7.H(), w1Var7.J0(), (in.swiggy.android.imCart.u) w1Var7.Ia.get(), (in.swiggy.android.listingkit.interfaces.k) h6Var.z.get(), (in.swiggy.android.analytics.newrelic.b) w1Var7.f40465j.get(), (in.swiggy.android.exoplayer.b) w1Var7.y9.get(), w1Var7.Ja, (in.swiggy.android.repositories.interfaces.a) w1Var7.o.get(), (in.swiggy.android.apputils.c0) w1Var7.s3.get()));
            case 71:
                return new in.swiggy.android.widget.instamart.item.kit.helpers.d((in.swiggy.android.widget.instamart.item.kit.helpers.k) w1Var.Ba.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.listingkit.interfaces.k) h6Var.z.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (IFeatureFlags) w1Var.f40463h.get(), (io.reactivex.internal.disposables.a) h6Var.B.get());
            case 72:
                return new in.swiggy.android.track.v4.viewmodels.immersiveads.player.b((Application) w1Var.f40460e.f27364a);
            case 73:
                String str2 = (String) g6Var.E.get();
                String str3 = (String) h6Var.Q2.get();
                String str4 = (String) h6Var.R2.get();
                str2.getClass();
                return new in.swiggy.android.dodineoutwidgets.analytics.a(str2, str3, str4, (in.swiggy.android.dataencryption.c) null);
            case 77:
                return new in.swiggy.android.feature.search.j0(dagger.internal.b.a(h6Var.G), dagger.internal.b.a(h6Var.Z2));
            case 78:
                h6Var.getClass();
                return in.swiggy.android.feature.suggester.fragment.a.i(ImmutableSet.u(in.swiggy.android.tejas.feature.trackv3.b.q(), in.swiggy.android.tejas.feature.trackv3.b.l(), in.swiggy.android.food.pageviewmodels.a0.k(), in.swiggy.android.widget.grid.rxcards.view.di.a.s(), in.swiggy.android.tejas.feature.trackv3.b.z(), in.swiggy.android.widget.grid.rxcards.view.di.a.t(), new in.swiggy.android.gridsectionfactory.reverse.c[0]));
            case 79:
                return new MutableLiveData();
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                BusinessLine businessLine = BusinessLine.Food;
                com.facebook.appevents.internal.e.i(businessLine);
                return businessLine;
            case 82:
                in.swiggy.android.widget.clustercard.itemwidget.factory.b bVar5 = new in.swiggy.android.widget.clustercard.itemwidget.factory.b((dagger.b) h6Var.k3.f27364a, (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                h6Var.c(bVar5);
                return bVar5;
            case 83:
                return ImmutableSet.p(new in.swiggy.android.instamart_widgets.userpasswidget.g((dagger.b) h6Var.f3.f27364a));
            case 84:
                return new in.swiggy.android.widget.clustercard.itemwidget.usecase.a((in.swiggy.android.instamart.repository.e) h6Var.i3.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 85:
                in.swiggy.android.instamart.api.b bVarG = w1Var.G();
                dagger.internal.e eVar4 = h6Var.h3;
                w1 w1Var8 = h6Var.b;
                return new in.swiggy.android.instamart.repository.e(bVarG, new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar4.get(), (in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get()), (in.swiggy.android.tejas.api.c) h6Var.f39716e.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var8.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(z, i4), (IFeatureFlags) w1Var.f40463h.get());
            case 86:
                return da.b((fa) w1Var.r8.get());
            case 87:
                return new in.swiggy.android.widget.clustercard.usecase.a((in.swiggy.android.instamart.repository.e) h6Var.i3.get());
            case 88:
                return new in.swiggy.android.widget.clustercard.kit.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 89:
                return new in.swiggy.android.instamart.alerts.b((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 90:
                return new in.swiggy.android.listingkit.utils.k((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 91:
                return new in.swiggy.android.listingkit.utils.f(h6Var.d());
            case 92:
                return new in.swiggy.android.clusterwidget.masthead.b((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var.Z.get(), (in.swiggy.android.apputils.c0) w1Var.s3.get(), (BusinessLine) h6Var.c3.get(), (SharedPreferences) w1Var.f40459d.get(), (DiscoveryType) h6Var.n3.get(), ((Boolean) h6Var.o3.get()).booleanValue(), (Boolean) h6Var.p3.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get(), (in.swiggy.android.clusterwidget.masthead.d) h6Var.q3.get());
            case 93:
                DiscoveryType discoveryType = DiscoveryType.INVALID;
                com.facebook.appevents.internal.e.i(discoveryType);
                return discoveryType;
            case 94:
                return Boolean.FALSE;
            case 96:
                return new in.swiggy.android.clusterwidget.masthead.d((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get());
            case 97:
                return new in.swiggy.android.instamart.usecase.a((in.swiggy.android.instamart.repository.e) h6Var.i3.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get());
            case 98:
                return new in.swiggy.android.listingkit.utils.i((in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get());
            case 99:
                return new in.swiggy.android.widget.stackedDiscovery.utils.c((in.swiggy.android.mxn.grid.nativemxn.j) h6Var.H.get());
            default:
                defpackage.e.d(i6);
                return null;
        }
    }

    @Override // javax.inject.a
    public final Object get() {
        Object mVar;
        int i2 = this.f39322a;
        int i3 = 9;
        dagger.android.b bVar = this.f39324d;
        int i4 = this.f39323c;
        dagger.android.b bVar2 = this.f39325e;
        w1 w1Var = this.b;
        int i5 = 2;
        int i6 = 0;
        int i7 = 3;
        int i8 = 1;
        switch (i2) {
            case 0:
                z zVar = (z) bVar2;
                w1 w1Var2 = zVar.b;
                switch (i4) {
                    case 0:
                        ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel = new ShoppingListV2FragmentViewModel();
                        shoppingListV2FragmentViewModel.f53096d = dagger.internal.b.a(w1Var2.t);
                        shoppingListV2FragmentViewModel.f53097e = dagger.internal.b.a(w1Var2.r);
                        c2 c2Var = (c2) zVar.f40666j;
                        shoppingListV2FragmentViewModel.f53098f = dagger.internal.b.a(c2Var.f39383c);
                        shoppingListV2FragmentViewModel.f53099g = dagger.internal.b.a(w1Var2.La);
                        shoppingListV2FragmentViewModel.f53100h = dagger.internal.b.a(w1Var2.v);
                        shoppingListV2FragmentViewModel.f53101i = (in.swiggy.android.mxn.grid.nativemxn.j) ((a6) zVar.f40667k).get();
                        shoppingListV2FragmentViewModel.f53102j = dagger.internal.b.a((q4) c2Var.f39392l);
                        shoppingListV2FragmentViewModel.f53103k = "store-menu-list-instamart";
                        shoppingListV2FragmentViewModel.f53104l = dagger.internal.b.a(w1Var2.N);
                        shoppingListV2FragmentViewModel.f53105m = dagger.internal.b.a((a6) zVar.f40661e);
                        shoppingListV2FragmentViewModel.n = dagger.internal.b.a((a6) zVar.f40663g);
                        shoppingListV2FragmentViewModel.o = dagger.internal.b.a((a6) zVar.f40664h);
                        shoppingListV2FragmentViewModel.p = (dagger.b) ((dagger.internal.c) zVar.f40665i).f27364a;
                        shoppingListV2FragmentViewModel.q = dagger.internal.b.a(w1Var2.Y);
                        shoppingListV2FragmentViewModel.r = dagger.internal.b.a(w1Var2.E3);
                        shoppingListV2FragmentViewModel.s = dagger.internal.b.a(w1Var2.K7);
                        shoppingListV2FragmentViewModel.t = dagger.internal.b.a(c2Var.f39390j);
                        shoppingListV2FragmentViewModel.u = dagger.internal.b.a(c2Var.f39389i);
                        shoppingListV2FragmentViewModel.v = dagger.internal.b.a(w1Var2.o);
                        shoppingListV2FragmentViewModel.L = (IFeatureFlags) w1Var2.f40463h.get();
                        return shoppingListV2FragmentViewModel;
                    case 1:
                        return new in.swiggy.android.mxn.grid.nativemxn.j((in.swiggy.android.gridsectionfactory.view.a) ((q4) ((c2) bVar).w).get());
                    case 2:
                        return new in.swiggy.android.imCart.utils.b((in.swiggy.android.imCart.y) w1Var.E3.get(), (in.swiggy.android.instamart.repository.k) w1Var.Y.get(), (in.swiggy.android.instamart.repository.a) w1Var.lb.get(), (in.swiggy.android.instamart.provider.a) w1Var.Ca.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (in.swiggy.android.imCart.utils.c) w1Var.D3.get(), (IFeatureFlags) w1Var.f40463h.get());
                    case 3:
                        return new in.swiggy.android.instamart.usecase.b((in.swiggy.android.instamart.repository.e) ((a6) zVar.f40662f).get());
                    case 4:
                        return new in.swiggy.android.instamart.repository.e(w1Var.G(), new in.swiggy.android.instamart.transformers.b((in.swiggy.android.tejas.commons.transformers.c) zVar.f40659c.get(), (in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get()), (in.swiggy.android.tejas.api.c) zVar.f40660d.get(), new in.swiggy.android.instamart.transformers.a((in.swiggy.android.analytics.newrelic.b) w1Var2.f40465j.get()), new in.swiggy.android.dodigitalmenu.transformers.c(false, 3), (IFeatureFlags) w1Var.f40463h.get());
                    case 5:
                        return da.b((fa) w1Var.r8.get());
                    case 6:
                        return i9.h((fa) w1Var.r8.get());
                    case 7:
                        in.swiggy.android.imshoppinglist.shoppingListV2.factories.c cVar = new in.swiggy.android.imshoppinglist.shoppingListV2.factories.c((dagger.b) ((dagger.internal.c) zVar.f40668l).f27364a, (dagger.b) ((dagger.internal.c) zVar.f40669m).f27364a);
                        cVar.f53074c = dagger.internal.b.a(w1Var2.L7);
                        cVar.f53075d = dagger.internal.b.a(w1Var2.K7);
                        cVar.f53076e = dagger.internal.b.a(w1Var2.r);
                        return cVar;
                    default:
                        defpackage.e.d(i4);
                        return null;
                }
            case 1:
                return a();
            case 2:
                y1 y1Var = (y1) bVar;
                f6 f6Var = (f6) bVar2;
                switch (i4) {
                    case 0:
                        dagger.internal.e eVar = f6Var.f39603d;
                        w1 w1Var3 = f6Var.b;
                        in.swiggy.android.dash.timeline.j jVar = new in.swiggy.android.dash.timeline.j((in.swiggy.android.dash.timeline.k) eVar.get(), (String) f6Var.f39604e.get(), (String) y1Var.C.get(), (String) y1Var.y.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get(), new in.swiggy.android.tejas.feature.timeline.b(w1Var3.C(), new in.swiggy.android.tejas.feature.timeline.c()), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.repositories.interfaces.a) w1Var.o.get(), new in.swiggy.android.tejas.feature.orderdetails.a(new in.swiggy.android.tejas.feature.order.b(w1Var3.C(), (in.swiggy.android.tejas.commons.transformers.c) f6Var.f39606g.get()), (in.swiggy.android.tejas.commons.transformers.c) f6Var.f39607h.get()), (io.reactivex.disposables.a) f6Var.f39608i.get(), (in.swiggy.android.tejas.network.providers.d) y1Var.F.get(), ((Boolean) f6Var.f39609j.get()).booleanValue(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                        jVar.C = (dagger.b) ((dagger.internal.c) f6Var.q).f27364a;
                        jVar.D = (dagger.b) ((dagger.internal.c) f6Var.s).f27364a;
                        jVar.E = (dagger.b) ((dagger.internal.c) f6Var.t).f27364a;
                        jVar.F = (dagger.b) ((dagger.internal.c) f6Var.u).f27364a;
                        jVar.G = (dagger.b) ((dagger.internal.c) f6Var.v).f27364a;
                        jVar.H = (dagger.b) ((dagger.internal.c) f6Var.w).f27364a;
                        jVar.I = (dagger.b) ((dagger.internal.c) f6Var.x).f27364a;
                        jVar.J = (in.swiggy.android.analytics.impl.a) w1Var3.Q.get();
                        return jVar;
                    case 1:
                        Fragment fragment = (Fragment) f6Var.f39602c.get();
                        w1 w1Var4 = f6Var.b;
                        in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) w1Var4.o.get();
                        fragment.getClass();
                        aVar.getClass();
                        in.swiggy.android.dash.timeline.k kVar = new in.swiggy.android.dash.timeline.k();
                        kVar.f40971a = fragment;
                        kVar.b = aVar;
                        kVar.f40972c = (in.swiggy.android.navigation.a) ((y1) f6Var.p).q.get();
                        return kVar;
                    case 2:
                        TimeLineFragment timeLineFragment = (TimeLineFragment) f6Var.o;
                        timeLineFragment.getClass();
                        return timeLineFragment;
                    case 3:
                        TimeLineFragment timeLineFragment2 = (TimeLineFragment) f6Var.o;
                        timeLineFragment2.getClass();
                        Bundle arguments = timeLineFragment2.getArguments();
                        if (arguments != null) {
                            return arguments.getString("arg_order_id");
                        }
                        return null;
                    case 4:
                        in.swiggy.android.tejas.feature.order.f fVar = new in.swiggy.android.tejas.feature.order.f(new in.swiggy.android.tejas.feature.order.e((in.swiggy.android.tejas.commons.transformers.c) f6Var.f39605f.get()));
                        in.swiggy.android.tejas.feature.order.c cVar2 = in.swiggy.android.tejas.feature.order.c.INSTANCE;
                        return fVar;
                    case 5:
                        f6Var.getClass();
                        in.swiggy.android.tejas.feature.order.d dVar = new in.swiggy.android.tejas.feature.order.d(in.swiggy.android.config.e.k());
                        in.swiggy.android.tejas.feature.order.c cVar3 = in.swiggy.android.tejas.feature.order.c.INSTANCE;
                        return dVar;
                    case 6:
                        in.swiggy.android.tejas.feature.orderdetails.c cVar4 = new in.swiggy.android.tejas.feature.orderdetails.c();
                        in.swiggy.android.tejas.feature.orderdetails.b bVar3 = in.swiggy.android.tejas.feature.orderdetails.b.INSTANCE;
                        return cVar4;
                    case 7:
                        return new io.reactivex.disposables.a();
                    case 8:
                        TimeLineFragment timeLineFragment3 = (TimeLineFragment) f6Var.o;
                        timeLineFragment3.getClass();
                        Bundle arguments2 = timeLineFragment3.getArguments();
                        return Boolean.valueOf(arguments2 != null ? arguments2.getBoolean("arg_push_appsflyer_event") : false);
                    case 9:
                        return new in.swiggy.android.commonsFeature.utils.a((SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get());
                    case 10:
                        return new in.swiggy.android.dash.tracking.map.a((Fragment) f6Var.f39602c.get());
                    case 11:
                        return new in.swiggy.android.tejas.feature.statusupdate.a(w1Var.C(), (in.swiggy.android.tejas.commons.transformers.c) f6Var.f39612m.get());
                    case 12:
                        in.swiggy.android.tejas.feature.statusupdate.b bVar4 = in.swiggy.android.tejas.feature.statusupdate.b.INSTANCE;
                        return new in.swiggy.android.tejas.transformer.b();
                    case 13:
                        return new in.swiggy.android.dash.tracking.status.a((Fragment) f6Var.f39602c.get(), (IFeatureFlags) f6Var.b.f40463h.get());
                    default:
                        defpackage.e.d(i4);
                        return null;
                }
            case 3:
                g6 g6Var = (g6) bVar;
                f6 f6Var2 = (f6) bVar2;
                switch (i4) {
                    case 0:
                        g6 g6Var2 = (g6) f6Var2.p;
                        w1 w1Var5 = f6Var2.b;
                        return new in.swiggy.android.track.v4.viewmodels.i(new in.swiggy.android.track.v4.repository.a((TrackApis) g6Var2.v.get()), (in.swiggy.android.track.v4.navigation.b) f6Var2.f39602c.get(), (in.swiggy.android.tejas.commons.transformers.c) f6Var2.f39603d.get(), new in.swiggy.android.tejas.feature.address.v2.usecase.c(w1Var5.d()), new in.swiggy.android.tejas.deliveryInstructions.usecase.a(new in.swiggy.android.tejas.deliveryInstructions.repository.a(w1Var5.F(), w1Var5.L(), w1.m0())), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (IFeatureFlags) w1Var.f40463h.get());
                    case 1:
                        return new in.swiggy.android.track.v4.navigation.b();
                    case 2:
                        fa faVar = (fa) w1Var.r8.get();
                        faVar.getClass();
                        return new in.swiggy.android.accounts.order.c(new FontTransformer(), (in.swiggy.android.tejas.commons.transformers.c) ((o6) faVar).f40075g.get());
                    case 3:
                        return new in.swiggy.android.track.v4.deeplink.impl.e((TrackActionsFragment) f6Var2.o, (in.swiggy.android.navigation.a) g6Var.A.get(), (in.swiggy.android.track.v4.deeplink.impl.h) f6Var2.x.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
                    case 4:
                        return new in.swiggy.android.track.v4.deeplink.impl.h(ImmutableSet.u((in.swiggy.android.track.v4.deeplink.a) f6Var2.f39604e.get(), (in.swiggy.android.track.v4.deeplink.a) f6Var2.f39605f.get(), (in.swiggy.android.track.v4.deeplink.a) f6Var2.f39607h.get(), (in.swiggy.android.track.v4.deeplink.a) f6Var2.f39608i.get(), (in.swiggy.android.track.v4.deeplink.a) f6Var2.f39609j.get(), (in.swiggy.android.track.v4.deeplink.a) f6Var2.f39610k.get(), (in.swiggy.android.track.v4.deeplink.a) f6Var2.f39611l.get(), (in.swiggy.android.track.v4.deeplink.a) f6Var2.f39612m.get(), (in.swiggy.android.track.v4.deeplink.a) f6Var2.n.get(), (in.swiggy.android.track.v4.deeplink.a) f6Var2.r.get(), (in.swiggy.android.track.v4.deeplink.a) f6Var2.s.get(), (in.swiggy.android.track.v4.deeplink.a) f6Var2.t.get(), (in.swiggy.android.track.v4.deeplink.a) f6Var2.u.get(), (in.swiggy.android.track.v4.deeplink.a) f6Var2.v.get(), (in.swiggy.android.track.v4.deeplink.a) f6Var2.w.get()), (in.swiggy.android.deeplink.interfaces.b) w1Var.U2.get());
                    case 5:
                        return new in.swiggy.android.track.v4.deeplink.impl.a((in.swiggy.android.track.v4.service.d) g6Var.G.get());
                    case 6:
                        in.swiggy.android.track.v4.deeplink.impl.a aVar2 = new in.swiggy.android.track.v4.deeplink.impl.a(2);
                        aVar2.b = (in.swiggy.android.track.v4.service.d) ((g6) f6Var2.p).G.get();
                        return aVar2;
                    case 7:
                        return new in.swiggy.android.track.v4.deeplink.impl.o((in.swiggy.android.track.v4.repository.e) g6Var.B.get(), (in.swiggy.android.commonsui.ui.arch.navigation.a) g6Var.z.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.tejas.commons.transformers.c) f6Var2.f39606g.get());
                    case 8:
                        return da.a((fa) w1Var.r8.get());
                    case 9:
                        in.swiggy.android.track.v4.deeplink.impl.c cVar5 = new in.swiggy.android.track.v4.deeplink.impl.c(i5);
                        cVar5.b = (in.swiggy.android.commonsui.ui.arch.navigation.a) ((g6) f6Var2.p).z.get();
                        return cVar5;
                    case 10:
                        in.swiggy.android.track.v4.deeplink.impl.c cVar6 = new in.swiggy.android.track.v4.deeplink.impl.c(i6);
                        cVar6.b = (in.swiggy.android.commonsui.ui.arch.navigation.a) ((g6) f6Var2.p).z.get();
                        return cVar6;
                    case 11:
                        in.swiggy.android.track.v4.deeplink.impl.a aVar3 = new in.swiggy.android.track.v4.deeplink.impl.a(3);
                        aVar3.b = (in.swiggy.android.track.v4.service.d) ((g6) f6Var2.p).G.get();
                        return aVar3;
                    case 12:
                        in.swiggy.android.track.v4.deeplink.impl.k kVar2 = new in.swiggy.android.track.v4.deeplink.impl.k(g6Var.f39658a, (in.swiggy.android.track.v4.repository.e) g6Var.B.get());
                        kVar2.f66811c = (in.swiggy.android.commonsui.ui.arch.navigation.a) ((g6) f6Var2.p).z.get();
                        return kVar2;
                    case 13:
                        in.swiggy.android.track.v4.deeplink.impl.j jVar2 = new in.swiggy.android.track.v4.deeplink.impl.j(g6Var.f39658a, (in.swiggy.android.track.v4.repository.e) g6Var.B.get());
                        g6 g6Var3 = (g6) f6Var2.p;
                        jVar2.f66807c = g6Var3.a();
                        jVar2.f66808d = (in.swiggy.android.track.v4.service.d) g6Var3.G.get();
                        jVar2.f66809e = (in.swiggy.android.mvvm.services.k) f6Var2.b.r.get();
                        return jVar2;
                    case 14:
                        return new in.swiggy.android.track.v4.deeplink.impl.g(g6Var.f39658a, (in.swiggy.android.track.v4.repository.e) g6Var.B.get());
                    case 15:
                        return new in.swiggy.android.track.v4.deeplink.impl.a(g6Var.f39658a);
                    case 16:
                        in.swiggy.android.track.v4.deeplink.impl.b bVar5 = new in.swiggy.android.track.v4.deeplink.impl.b();
                        bVar5.f66794a = (in.swiggy.android.track.v4.service.d) ((g6) f6Var2.p).G.get();
                        return bVar5;
                    case 17:
                        in.swiggy.android.track.v4.repository.e eVar2 = (in.swiggy.android.track.v4.repository.e) g6Var.B.get();
                        TrackOrderActivity trackOrderActivity = g6Var.f39658a;
                        in.swiggy.android.tejas.feature.irctc.a aVar4 = (in.swiggy.android.tejas.feature.irctc.a) w1Var.Z1.get();
                        in.swiggy.android.track.v4.service.d dVar2 = (in.swiggy.android.track.v4.service.d) g6Var.G.get();
                        in.swiggy.android.mvvm.services.k kVar3 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                        w1 w1Var6 = f6Var2.b;
                        return new in.swiggy.android.track.v4.deeplink.impl.m(eVar2, trackOrderActivity, aVar4, dVar2, kVar3, new in.swiggy.android.tejas.deliveryInstructions.usecase.a(new in.swiggy.android.tejas.deliveryInstructions.repository.a(w1Var6.F(), w1Var6.L(), w1.m0())), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                    case 18:
                        in.swiggy.android.track.v4.deeplink.impl.c cVar7 = new in.swiggy.android.track.v4.deeplink.impl.c(i7);
                        cVar7.b = (in.swiggy.android.commonsui.ui.arch.navigation.a) ((g6) f6Var2.p).z.get();
                        return cVar7;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        in.swiggy.android.track.v4.deeplink.impl.a aVar5 = new in.swiggy.android.track.v4.deeplink.impl.a(i8);
                        aVar5.b = (in.swiggy.android.track.v4.service.d) ((g6) f6Var2.p).G.get();
                        return aVar5;
                    case 20:
                        in.swiggy.android.track.v4.deeplink.impl.c cVar8 = new in.swiggy.android.track.v4.deeplink.impl.c(i8);
                        cVar8.b = (in.swiggy.android.commonsui.ui.arch.navigation.a) ((g6) f6Var2.p).z.get();
                        return cVar8;
                    default:
                        defpackage.e.d(i4);
                        return null;
                }
            case 4:
                int i9 = 7;
                int i10 = i4 / 100;
                if (i10 == 0) {
                    return c();
                }
                if (i10 != 1) {
                    defpackage.e.d(i4);
                    return null;
                }
                g6 g6Var4 = (g6) bVar;
                h6 h6Var = (h6) bVar2;
                switch (i4) {
                    case 100:
                        return new in.swiggy.android.widget.inlineFilters.utils.a();
                    case 101:
                        h6Var.getClass();
                        in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.track.a aVar6 = new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.track.a(new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.b(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.c());
                        in.swiggy.android.tejas.feature.home.transformers.pageconfig.productexpiryalert.a aVar7 = new in.swiggy.android.tejas.feature.home.transformers.pageconfig.productexpiryalert.a(new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.c());
                        in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.h hVar = new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.h();
                        in.swiggy.android.tejas.feature.home.transformers.pageconfig.productexpiryalert.c.INSTANCE.getClass();
                        return new in.swiggy.android.track.viewmodels.v3.pageconfigs.a(aVar6, new in.swiggy.android.tejas.transformer.c(aVar7, hVar), new in.swiggy.android.tejas.feature.tracking.remindNudge.transformers.e(), (String) h6Var.f39714c.E.get(), dagger.internal.b.a(h6Var.b.f40463h));
                    case 102:
                        return new in.swiggy.android.tejas.feature.crosspollination.usecase.c(new in.swiggy.android.tejas.feature.crosspollination.repository.b(in.swiggy.android.tejas.dinersone.feature.dineout.a.g((Retrofit) h6Var.b.G3.get())));
                    case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                        return new in.swiggy.android.track.v4.usecase.forceRefresh.b((kotlinx.coroutines.flow.c0) h6Var.f39718g.get(), (IFeatureFlags) w1Var.f40463h.get(), (SharedPreferences) w1Var.f40459d.get());
                    case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                        return new in.swiggy.android.track.v4.service.s((in.swiggy.android.track.v4.repository.e) g6Var4.B.get(), (String) g6Var4.P.get(), (in.swiggy.koordinates.compass.core.b) w1Var.v.get(), h6Var.f39713a, (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.koordinates.compass.directions.a) h6Var.E3.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get(), (String) g6Var4.E.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                    case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                        in.swiggy.android.track.viewmodels.v3.directions.api.a aVar8 = (in.swiggy.android.track.viewmodels.v3.directions.api.a) w1Var.Cb.get();
                        aVar8.getClass();
                        in.swiggy.dls.dodigitalmenu.databinding.f fVar2 = new in.swiggy.dls.dodigitalmenu.databinding.f(new in.swiggy.android.track.viewmodels.v3.directions.a(aVar8), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(11));
                        in.swiggy.android.track.viewmodels.v3.directions.a aVarD = in.swiggy.android.tejas.feature.trackv3.b.d((Application) w1Var.f40460e.f27364a);
                        SharedPreferences sharedPreferences = (SharedPreferences) w1Var.f40459d.get();
                        sharedPreferences.getClass();
                        int iS = com.facebook.appevents.j.S(30, sharedPreferences.getString("snapping_limit", "30"));
                        in.swiggy.koordinates.compass.directions.dataSource.a aVar9 = new in.swiggy.koordinates.compass.directions.dataSource.a(fVar2);
                        kotlin.time.e eVar3 = kotlin.time.f.b;
                        return new in.swiggy.koordinates.compass.directions.a(iS, aVar9, new androidx.camera.core.streamsharing.h(aVarD, com.google.android.play.core.appupdate.b.J0(24, DurationUnit.HOURS)), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(i3));
                    case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                        return new in.swiggy.android.track.v4.service.e0(h6Var.f39713a, (in.swiggy.android.navigation.a) g6Var4.A.get(), (in.swiggy.android.commons.utils.a) w1Var.f40467l.get());
                    case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                        in.swiggy.android.track.v4.service.d0 d0Var = new in.swiggy.android.track.v4.service.d0((in.swiggy.android.track.v4.repository.e) g6Var4.B.get(), (String) g6Var4.E.get(), h6Var.f39713a, (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), dagger.internal.b.a(w1Var.L7), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (SharedPreferences) w1Var.f40459d.get(), dagger.internal.b.a(g6Var4.Q), dagger.internal.b.a(w1Var.f40465j), dagger.internal.b.a(w1Var.E3), dagger.internal.b.a(w1Var.Db), dagger.internal.b.a(h6Var.H3));
                        w1 w1Var7 = h6Var.b;
                        d0Var.q = (in.swiggy.android.mvvm.services.k) w1Var7.r.get();
                        d0Var.r = dagger.internal.b.a(w1Var7.J6);
                        d0Var.s = dagger.internal.b.a(h6Var.f39714c.A);
                        d0Var.t = (in.swiggy.android.cappingsdk.b) w1Var7.U7.get();
                        d0Var.u = dagger.internal.b.a(w1Var7.D9);
                        d0Var.v = dagger.internal.b.a(w1Var7.Z);
                        d0Var.w = dagger.internal.b.a(w1Var7.f40463h);
                        return d0Var;
                    case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                        in.swiggy.android.track.v4.service.l lVar = new in.swiggy.android.track.v4.service.l((String) g6Var4.E.get(), (in.swiggy.android.track.v4.repository.e) g6Var4.B.get(), h6Var.f39713a, (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (IFeatureFlags) w1Var.f40463h.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                        lVar.f67272h = (kotlinx.coroutines.flow.c0) h6Var.P.get();
                        return lVar;
                    case 109:
                        return new in.swiggy.android.track.v4.deeplink.impl.i(h6Var.f39713a, (in.swiggy.android.navigation.a) g6Var4.A.get(), (in.swiggy.android.track.v4.deeplink.impl.h) h6Var.d4.get(), (in.swiggy.android.deeplink.c) w1Var.j3.get());
                    case 110:
                        return new in.swiggy.android.track.v4.deeplink.impl.h(ImmutableSet.u((in.swiggy.android.track.v4.deeplink.a) h6Var.J3.get(), (in.swiggy.android.track.v4.deeplink.a) h6Var.K3.get(), (in.swiggy.android.track.v4.deeplink.a) h6Var.L3.get(), (in.swiggy.android.track.v4.deeplink.a) h6Var.M3.get(), (in.swiggy.android.track.v4.deeplink.a) h6Var.N3.get(), (in.swiggy.android.track.v4.deeplink.a) h6Var.O3.get(), (in.swiggy.android.track.v4.deeplink.a) h6Var.Q3.get(), (in.swiggy.android.track.v4.deeplink.a) h6Var.R3.get(), (in.swiggy.android.track.v4.deeplink.a) h6Var.S3.get(), (in.swiggy.android.track.v4.deeplink.a) h6Var.T3.get(), (in.swiggy.android.track.v4.deeplink.a) h6Var.U3.get(), (in.swiggy.android.track.v4.deeplink.a) h6Var.V3.get(), (in.swiggy.android.track.v4.deeplink.a) h6Var.W3.get(), (in.swiggy.android.track.v4.deeplink.a) h6Var.X3.get(), (in.swiggy.android.track.v4.deeplink.a) h6Var.Y3.get(), (in.swiggy.android.track.v4.deeplink.a) h6Var.Z3.get(), (in.swiggy.android.track.v4.deeplink.a) h6Var.a4.get(), (in.swiggy.android.track.v4.deeplink.a) h6Var.b4.get(), (in.swiggy.android.track.v4.deeplink.a) h6Var.c4.get()), (in.swiggy.android.deeplink.interfaces.b) w1Var.U2.get());
                    case 111:
                        return new in.swiggy.android.track.v4.deeplink.impl.d(h6Var.f39713a, new in.swiggy.android.mxn_common.helpers.b(7));
                    case 112:
                        return new in.swiggy.android.track.v4.deeplink.impl.d(h6Var.f39713a, new in.swiggy.android.mxn.feature.floatingwidget.view.a(i9));
                    case 113:
                        return new in.swiggy.android.track.v4.deeplink.impl.d(h6Var.f39713a, 0);
                    case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                        return new in.swiggy.android.track.v4.deeplink.impl.d(h6Var.f39713a, 3);
                    case 115:
                        return new in.swiggy.android.track.v4.deeplink.impl.a((in.swiggy.android.track.v4.service.d) g6Var4.G.get());
                    case 116:
                        in.swiggy.android.track.v4.deeplink.impl.a aVar10 = new in.swiggy.android.track.v4.deeplink.impl.a(i5);
                        aVar10.b = (in.swiggy.android.track.v4.service.d) h6Var.f39714c.G.get();
                        return aVar10;
                    case 117:
                        return new in.swiggy.android.track.v4.deeplink.impl.o((in.swiggy.android.track.v4.repository.e) g6Var4.B.get(), (in.swiggy.android.commonsui.ui.arch.navigation.a) g6Var4.z.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.tejas.commons.transformers.c) h6Var.P3.get());
                    case 118:
                        return da.a((fa) w1Var.r8.get());
                    case 119:
                        in.swiggy.android.track.v4.deeplink.impl.c cVar9 = new in.swiggy.android.track.v4.deeplink.impl.c(i5);
                        cVar9.b = (in.swiggy.android.commonsui.ui.arch.navigation.a) h6Var.f39714c.z.get();
                        return cVar9;
                    case 120:
                        in.swiggy.android.track.v4.deeplink.impl.c cVar10 = new in.swiggy.android.track.v4.deeplink.impl.c(i6);
                        cVar10.b = (in.swiggy.android.commonsui.ui.arch.navigation.a) h6Var.f39714c.z.get();
                        return cVar10;
                    case 121:
                        in.swiggy.android.track.v4.deeplink.impl.a aVar11 = new in.swiggy.android.track.v4.deeplink.impl.a(i7);
                        aVar11.b = (in.swiggy.android.track.v4.service.d) h6Var.f39714c.G.get();
                        return aVar11;
                    case ModuleDescriptor.MODULE_VERSION /* 122 */:
                        in.swiggy.android.track.v4.deeplink.impl.k kVar4 = new in.swiggy.android.track.v4.deeplink.impl.k(g6Var4.f39658a, (in.swiggy.android.track.v4.repository.e) g6Var4.B.get());
                        kVar4.f66811c = (in.swiggy.android.commonsui.ui.arch.navigation.a) h6Var.f39714c.z.get();
                        return kVar4;
                    case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                        in.swiggy.android.track.v4.deeplink.impl.j jVar3 = new in.swiggy.android.track.v4.deeplink.impl.j(g6Var4.f39658a, (in.swiggy.android.track.v4.repository.e) g6Var4.B.get());
                        g6 g6Var5 = h6Var.f39714c;
                        jVar3.f66807c = g6Var5.a();
                        jVar3.f66808d = (in.swiggy.android.track.v4.service.d) g6Var5.G.get();
                        jVar3.f66809e = (in.swiggy.android.mvvm.services.k) h6Var.b.r.get();
                        return jVar3;
                    case 124:
                        return new in.swiggy.android.track.v4.deeplink.impl.g(g6Var4.f39658a, (in.swiggy.android.track.v4.repository.e) g6Var4.B.get());
                    case 125:
                        return new in.swiggy.android.track.v4.deeplink.impl.a(g6Var4.f39658a);
                    case 126:
                        in.swiggy.android.track.v4.deeplink.impl.b bVar6 = new in.swiggy.android.track.v4.deeplink.impl.b();
                        bVar6.f66794a = (in.swiggy.android.track.v4.service.d) h6Var.f39714c.G.get();
                        return bVar6;
                    case 127:
                        in.swiggy.android.track.v4.repository.e eVar4 = (in.swiggy.android.track.v4.repository.e) g6Var4.B.get();
                        TrackOrderActivity trackOrderActivity2 = g6Var4.f39658a;
                        in.swiggy.android.tejas.feature.irctc.a aVar12 = (in.swiggy.android.tejas.feature.irctc.a) w1Var.Z1.get();
                        in.swiggy.android.track.v4.service.d dVar3 = (in.swiggy.android.track.v4.service.d) g6Var4.G.get();
                        in.swiggy.android.mvvm.services.k kVar5 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                        w1 w1Var8 = h6Var.b;
                        return new in.swiggy.android.track.v4.deeplink.impl.m(eVar4, trackOrderActivity2, aVar12, dVar3, kVar5, new in.swiggy.android.tejas.deliveryInstructions.usecase.a(new in.swiggy.android.tejas.deliveryInstructions.repository.a(w1Var8.F(), w1Var8.L(), w1.m0())), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                    case 128:
                        in.swiggy.android.track.v4.deeplink.impl.c cVar11 = new in.swiggy.android.track.v4.deeplink.impl.c(i7);
                        cVar11.b = (in.swiggy.android.commonsui.ui.arch.navigation.a) h6Var.f39714c.z.get();
                        return cVar11;
                    case 129:
                        in.swiggy.android.track.v4.deeplink.impl.a aVar13 = new in.swiggy.android.track.v4.deeplink.impl.a(i8);
                        aVar13.b = (in.swiggy.android.track.v4.service.d) h6Var.f39714c.G.get();
                        return aVar13;
                    case 130:
                        in.swiggy.android.track.v4.deeplink.impl.c cVar12 = new in.swiggy.android.track.v4.deeplink.impl.c(i8);
                        cVar12.b = (in.swiggy.android.commonsui.ui.arch.navigation.a) h6Var.f39714c.z.get();
                        return cVar12;
                    default:
                        defpackage.e.d(i4);
                        return null;
                }
            case 5:
                g6 g6Var6 = (g6) bVar;
                i6 i6Var = (i6) bVar2;
                switch (i4) {
                    case 0:
                        in.swiggy.android.track.v4.viewmodels.r rVar = new in.swiggy.android.track.v4.viewmodels.r((in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.mvvm.services.k) w1Var.r.get(), (in.swiggy.android.track.v4.navigation.a) i6Var.f39770e.get(), (in.swiggy.android.track.v4.repository.e) g6Var6.B.get(), (in.swiggy.android.differentialapps.b) w1Var.s.get());
                        rVar.n = (in.swiggy.android.tejas.commons.transformers.c) i6Var.f39771f.get();
                        rVar.o = (in.swiggy.android.analytics.interfaces.a) i6Var.b.N.get();
                        rVar.p = (String) i6Var.f39768c.E.get();
                        mVar = rVar;
                        break;
                    case 1:
                        return new in.swiggy.android.track.v4.navigation.a((in.swiggy.android.track.v4.navigation.b) i6Var.f39769d.get());
                    case 2:
                        return new in.swiggy.android.track.v4.navigation.b();
                    case 3:
                        fa faVar2 = (fa) w1Var.r8.get();
                        faVar2.getClass();
                        return ((o6) faVar2).a();
                    case 4:
                        TrackQuickActionHalfCardFragment trackQuickActionHalfCardFragment = i6Var.f39767a;
                        in.swiggy.android.navigation.a aVar14 = (in.swiggy.android.navigation.a) g6Var6.A.get();
                        in.swiggy.android.track.v4.deeplink.impl.h hVar2 = (in.swiggy.android.track.v4.deeplink.impl.h) i6Var.x.get();
                        in.swiggy.android.deeplink.c cVar13 = (in.swiggy.android.deeplink.c) w1Var.j3.get();
                        trackQuickActionHalfCardFragment.getClass();
                        aVar14.getClass();
                        hVar2.getClass();
                        cVar13.getClass();
                        return new in.swiggy.android.track.v4.deeplink.impl.n(trackQuickActionHalfCardFragment, aVar14, hVar2, cVar13);
                    case 5:
                        return new in.swiggy.android.track.v4.deeplink.impl.h(ImmutableSet.u((in.swiggy.android.track.v4.deeplink.a) i6Var.f39773h.get(), (in.swiggy.android.track.v4.deeplink.a) i6Var.f39774i.get(), (in.swiggy.android.track.v4.deeplink.a) i6Var.f39776k.get(), (in.swiggy.android.track.v4.deeplink.a) i6Var.f39777l.get(), (in.swiggy.android.track.v4.deeplink.a) i6Var.f39778m.get(), (in.swiggy.android.track.v4.deeplink.a) i6Var.n.get(), (in.swiggy.android.track.v4.deeplink.a) i6Var.o.get(), (in.swiggy.android.track.v4.deeplink.a) i6Var.p.get(), (in.swiggy.android.track.v4.deeplink.a) i6Var.q.get(), (in.swiggy.android.track.v4.deeplink.a) i6Var.r.get(), (in.swiggy.android.track.v4.deeplink.a) i6Var.s.get(), (in.swiggy.android.track.v4.deeplink.a) i6Var.t.get(), (in.swiggy.android.track.v4.deeplink.a) i6Var.u.get(), (in.swiggy.android.track.v4.deeplink.a) i6Var.v.get(), (in.swiggy.android.track.v4.deeplink.a) i6Var.w.get()), (in.swiggy.android.deeplink.interfaces.b) w1Var.U2.get());
                    case 6:
                        return new in.swiggy.android.track.v4.deeplink.impl.a((in.swiggy.android.track.v4.service.d) g6Var6.G.get());
                    case 7:
                        in.swiggy.android.track.v4.deeplink.impl.a aVar15 = new in.swiggy.android.track.v4.deeplink.impl.a(i5);
                        aVar15.b = (in.swiggy.android.track.v4.service.d) i6Var.f39768c.G.get();
                        return aVar15;
                    case 8:
                        return new in.swiggy.android.track.v4.deeplink.impl.o((in.swiggy.android.track.v4.repository.e) g6Var6.B.get(), (in.swiggy.android.commonsui.ui.arch.navigation.a) g6Var6.z.get(), (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get(), (in.swiggy.android.tejas.commons.transformers.c) i6Var.f39775j.get());
                    case 9:
                        return da.a((fa) w1Var.r8.get());
                    case 10:
                        in.swiggy.android.track.v4.deeplink.impl.c cVar14 = new in.swiggy.android.track.v4.deeplink.impl.c(i5);
                        cVar14.b = (in.swiggy.android.commonsui.ui.arch.navigation.a) i6Var.f39768c.z.get();
                        return cVar14;
                    case 11:
                        in.swiggy.android.track.v4.deeplink.impl.c cVar15 = new in.swiggy.android.track.v4.deeplink.impl.c(i6);
                        cVar15.b = (in.swiggy.android.commonsui.ui.arch.navigation.a) i6Var.f39768c.z.get();
                        return cVar15;
                    case 12:
                        in.swiggy.android.track.v4.deeplink.impl.a aVar16 = new in.swiggy.android.track.v4.deeplink.impl.a(i7);
                        aVar16.b = (in.swiggy.android.track.v4.service.d) i6Var.f39768c.G.get();
                        return aVar16;
                    case 13:
                        in.swiggy.android.track.v4.deeplink.impl.k kVar6 = new in.swiggy.android.track.v4.deeplink.impl.k(g6Var6.f39658a, (in.swiggy.android.track.v4.repository.e) g6Var6.B.get());
                        kVar6.f66811c = (in.swiggy.android.commonsui.ui.arch.navigation.a) i6Var.f39768c.z.get();
                        return kVar6;
                    case 14:
                        in.swiggy.android.track.v4.deeplink.impl.j jVar4 = new in.swiggy.android.track.v4.deeplink.impl.j(g6Var6.f39658a, (in.swiggy.android.track.v4.repository.e) g6Var6.B.get());
                        g6 g6Var7 = i6Var.f39768c;
                        jVar4.f66807c = g6Var7.a();
                        jVar4.f66808d = (in.swiggy.android.track.v4.service.d) g6Var7.G.get();
                        jVar4.f66809e = (in.swiggy.android.mvvm.services.k) i6Var.b.r.get();
                        return jVar4;
                    case 15:
                        return new in.swiggy.android.track.v4.deeplink.impl.g(g6Var6.f39658a, (in.swiggy.android.track.v4.repository.e) g6Var6.B.get());
                    case 16:
                        return new in.swiggy.android.track.v4.deeplink.impl.a(g6Var6.f39658a);
                    case 17:
                        in.swiggy.android.track.v4.deeplink.impl.b bVar7 = new in.swiggy.android.track.v4.deeplink.impl.b();
                        bVar7.f66794a = (in.swiggy.android.track.v4.service.d) i6Var.f39768c.G.get();
                        return bVar7;
                    case 18:
                        in.swiggy.android.track.v4.repository.e eVar5 = (in.swiggy.android.track.v4.repository.e) g6Var6.B.get();
                        TrackOrderActivity trackOrderActivity3 = g6Var6.f39658a;
                        in.swiggy.android.tejas.feature.irctc.a aVar17 = (in.swiggy.android.tejas.feature.irctc.a) w1Var.Z1.get();
                        in.swiggy.android.track.v4.service.d dVar4 = (in.swiggy.android.track.v4.service.d) g6Var6.G.get();
                        in.swiggy.android.mvvm.services.k kVar7 = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                        w1 w1Var9 = i6Var.b;
                        mVar = new in.swiggy.android.track.v4.deeplink.impl.m(eVar5, trackOrderActivity3, aVar17, dVar4, kVar7, new in.swiggy.android.tejas.deliveryInstructions.usecase.a(new in.swiggy.android.tejas.deliveryInstructions.repository.a(w1Var9.F(), w1Var9.L(), w1.m0())), (in.swiggy.android.analytics.interfaces.a) w1Var.N.get());
                        break;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        in.swiggy.android.track.v4.deeplink.impl.c cVar16 = new in.swiggy.android.track.v4.deeplink.impl.c(i7);
                        cVar16.b = (in.swiggy.android.commonsui.ui.arch.navigation.a) i6Var.f39768c.z.get();
                        return cVar16;
                    case 20:
                        in.swiggy.android.track.v4.deeplink.impl.a aVar18 = new in.swiggy.android.track.v4.deeplink.impl.a(i8);
                        aVar18.b = (in.swiggy.android.track.v4.service.d) i6Var.f39768c.G.get();
                        return aVar18;
                    case 21:
                        in.swiggy.android.track.v4.deeplink.impl.c cVar17 = new in.swiggy.android.track.v4.deeplink.impl.c(i8);
                        cVar17.b = (in.swiggy.android.commonsui.ui.arch.navigation.a) i6Var.f39768c.z.get();
                        return cVar17;
                    default:
                        defpackage.e.d(i4);
                        return null;
                }
                return mVar;
            case 6:
                return b();
            default:
                m5 m5Var = (m5) bVar2;
                w1 w1Var10 = (w1) m5Var.b;
                if (i4 != 0) {
                    if (i4 == 1) {
                        return new in.swiggy.grouporder.analytics.a((in.swiggy.android.analytics.interfaces.a) w1Var.N.get(), (in.swiggy.grouporder.m) w1Var.w3.get());
                    }
                    defpackage.e.d(i4);
                    return null;
                }
                in.swiggy.grouporder.k kVar8 = new in.swiggy.grouporder.k(new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var10.v3.get(), 0), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var10.v3.get(), 2), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var10.v3.get(), 3), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var10.v3.get(), 1), new in.swiggy.grouporder.data.usecase.a((in.swiggy.grouporder.data.repository.a) w1Var10.v3.get(), 5), (SharedPreferences) w1Var.f40459d.get(), (in.swiggy.grouporder.m) w1Var.w3.get(), (in.swiggy.grouporder.a) w1Var.V1.get(), (in.swiggy.grouporder.analytics.a) ((a6) m5Var.f39999c).get(), (ICartServiceProvider) ((l6) bVar).N.get());
                kVar8.v = (in.swiggy.android.repositories.interfaces.a) w1Var10.o.get();
                kVar8.w = (IMroCartService) w1Var10.p0.get();
                kVar8.x = dagger.internal.b.a(w1Var10.P);
                kVar8.y = (com.google.android.exoplayer2.r) w1Var10.n9.get();
                kVar8.z = (in.swiggy.android.mvvm.services.k) w1Var10.r.get();
                return kVar8;
        }
    }
}
