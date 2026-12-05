package in.swiggy.android.compose.screen.host;

import android.content.SharedPreferences;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.gandalf.widgets.v2.NavBarConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.discovery_kit.CollectionType;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.lottieloader.ScreenName;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.home.model.ContextualTrigger;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.RenderType;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarEntity;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarItem;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.MealEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListType;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionRequest;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.tejas.feature.restaurant.model.CtaBehaviourType;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.widget.list.paging.WidgetListLoadSource;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class j1 extends yh {
    public static final /* synthetic */ int u3 = 0;
    public final ICartServiceProvider A;
    public final androidx.profileinstaller.a A0;
    public final kotlinx.coroutines.flow.j0 A1;
    public boolean A2;
    public final u5 B;
    public final Lazy B2;
    public final h4 C;
    public final kotlinx.coroutines.flow.e0 C0;
    public final kotlinx.coroutines.flow.d0 C1;
    public boolean C2;
    public final in.swiggy.android.widget.quick.item.compose.factory.h D;
    public final LinkedHashSet D2;
    public final m5 E;
    public final io.reactivex.disposables.a E2;
    public final in.swiggy.android.compose.mrocart.x F;
    public boolean F2;
    public final in.swiggy.koordinates.compass.core.b G;
    public final kotlinx.coroutines.flow.q0 G2;
    public final in.swiggy.android.dagger.f7 H;
    public final kotlinx.coroutines.flow.e0 H2;
    public final LandingCollectionRoute I;
    public final kotlinx.coroutines.flow.q0 I2;
    public final in.swiggy.android.repositories.cart.interfaces.f J;
    public final kotlinx.coroutines.flow.e0 J2;
    public final IMroCartService K;
    public final in.swiggy.android.viewmodelfactoryutils.error.e K2;
    public final dagger.a L;
    public final in.swiggy.android.viewmodelfactoryutils.f L2;
    public final in.swiggy.android.partialcart.o M;
    public final i1 M2;
    public final dagger.a N;
    public final boolean N2;
    public final dagger.a O;
    public boolean O2;
    public final androidx.browser.customtabs.d P;
    public boolean P2;
    public final q Q;
    public final Lazy Q2;
    public final e5 R;
    public final kotlinx.coroutines.flow.q0 R2;
    public final kotlinx.coroutines.flow.e0 S;
    public final kotlinx.coroutines.flow.e0 S2;
    public boolean T;
    public in.swiggy.android.tejas.feature.deferredaction.d T1;
    public final kotlinx.coroutines.flow.q0 T2;
    public final String U;
    public boolean U1;
    public final kotlinx.coroutines.flow.e0 U2;
    public boolean V;
    public boolean V1;
    public boolean V2;
    public final z5 W;
    public final kotlinx.coroutines.flow.j0 W1;
    public final kotlinx.coroutines.flow.q0 W2;
    public final kotlinx.coroutines.flow.e0 X;
    public final kotlinx.coroutines.flow.d0 X1;
    public final kotlinx.coroutines.flow.e0 X2;
    public final in.swiggy.matchhours.ui.compose.a Y;
    public final TreeMap Y1;
    public boolean Y2;
    public final kotlinx.coroutines.flow.b Z;
    public final Lazy Z1;
    public final kotlinx.coroutines.flow.q0 Z2;
    public final Lazy a2;
    public final kotlinx.coroutines.flow.e0 a3;
    public final y5 b;
    public final l1 b2;
    public boolean b3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.feature.landing.croutonbanner.b f35086c;
    public final MutableLiveData c0;
    public final kotlinx.coroutines.flow.j0 c1;
    public final Lazy c2;
    public final kotlinx.coroutines.flow.q0 c3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.grid.compose.factory.a f35087d;
    public final androidx.compose.runtime.h1 d2;
    public final kotlinx.coroutines.flow.e0 d3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.b2 f35088e;
    public final kotlinx.coroutines.flow.d0 e1;
    public final androidx.compose.runtime.h1 e2;
    public final kotlinx.coroutines.flow.q0 e3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f35089f;
    public final kotlinx.coroutines.flow.q0 f2;
    public final kotlinx.coroutines.flow.e0 f3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.b f35090g;
    public final kotlinx.coroutines.flow.j0 g1;
    public final kotlinx.coroutines.flow.e0 g2;
    public final kotlinx.coroutines.flow.q0 g3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.lottieloader.k f35091h;
    public final kotlinx.coroutines.flow.q0 h2;
    public final kotlinx.coroutines.flow.e0 h3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f35092i;
    public final kotlinx.coroutines.flow.e0 i2;
    public boolean i3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f35093j;
    public final h4 j2;
    public in.swiggy.android.foodcart.partialcart.e j3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.impl.a f35094k;
    public final boolean k2;
    public int k3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.analytics.gtm.e f35095l;
    public int l2;
    public final Lazy l3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f35096m;
    public int m2;
    public final Lazy m3;
    public final i3 n;
    public int n2;
    public boolean n3;
    public final in.swiggy.android.apputils.usecase.a o;
    public in.swiggy.android.widget.compose.kit.h0 o2;
    public h7 o3;
    public final SharedPreferences p;
    public final MutableLiveData p0;
    public final kotlinx.coroutines.flow.d0 p1;
    public final kotlinx.coroutines.flow.e0 p2;
    public int p3;
    public final in.swiggy.android.mvvm.services.k q;
    public final kotlinx.coroutines.flow.q0 q2;
    public final kotlinx.coroutines.flow.q0 q3;
    public final in.swiggy.android.widget.restaurant.commons.services.i r;
    public final kotlinx.coroutines.flow.e0 r2;
    public final kotlinx.coroutines.flow.e0 r3;
    public final g0 s;
    public final q7 s2;
    public boolean s3;
    public final in.swiggy.android.dagger.a7 t;
    public final String t2;
    public boolean t3;
    public final u5 u;
    public String u2;
    public final k0 v;
    public String v2;
    public final v w;
    public String w2;
    public final r x;
    public final kotlinx.coroutines.flow.j0 x1;
    public boolean x2;
    public final in.swiggy.android.clusterwidget.usecase.a y;
    public final kotlinx.coroutines.flow.d0 y1;
    public boolean y2;
    public final IFeatureFlags z;
    public boolean z2;

    /* JADX WARN: Code duplicated, block: B:4:0x0098  */
    public j1(y5 y5Var, in.swiggy.android.feature.landing.croutonbanner.b bVar, in.swiggy.android.widget.list.paging.q qVar, Set set, Set set2, in.swiggy.android.widget.grid.compose.factory.a aVar, in.swiggy.android.widget.compose.kit.b2 b2Var, in.swiggy.android.differentialapps.b bVar2, dagger.b bVar3, dagger.b bVar4, in.swiggy.android.lottieloader.k kVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.repositories.interfaces.a aVar3, in.swiggy.android.analytics.impl.a aVar4, in.swiggy.android.analytics.gtm.e eVar, in.swiggy.android.analytics.newrelic.b bVar5, i3 i3Var, in.swiggy.android.apputils.usecase.a aVar5, SharedPreferences sharedPreferences, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.widget.restaurant.commons.services.i iVar, g0 g0Var, in.swiggy.android.dagger.a7 a7Var, u5 u5Var, k0 k0Var, v vVar, r rVar, in.swiggy.android.clusterwidget.usecase.a aVar6, IFeatureFlags iFeatureFlags, ICartServiceProvider iCartServiceProvider, in.swiggy.android.repositories.interfaces.b bVar6, v5 v5Var, com.google.android.gms.maps.l lVar, u5 u5Var2, in.swiggy.android.contextualtriggerkit.interfaces.a aVar7, h4 h4Var, in.swiggy.android.widget.quick.item.compose.factory.h hVar, String str, m5 m5Var, in.swiggy.android.compose.mrocart.x xVar, in.swiggy.koordinates.compass.core.b bVar7, in.swiggy.android.swiggylocation.base.a aVar8, in.swiggy.android.swiggylocation.reverseGeocode.a aVar9, in.swiggy.android.dagger.f7 f7Var, LandingCollectionRoute landingCollectionRoute, in.swiggy.android.repositories.cart.interfaces.f fVar, IMroCartService iMroCartService, dagger.a aVar10, in.swiggy.android.partialcart.o oVar, dagger.a aVar11, dagger.a aVar12) {
        Object failure;
        String strL;
        BusinessLine businessLine;
        String strConcat;
        y5Var.getClass();
        bVar.getClass();
        qVar.getClass();
        set.getClass();
        aVar.getClass();
        b2Var.getClass();
        bVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        kVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        bVar5.getClass();
        i3Var.getClass();
        sharedPreferences.getClass();
        kVar2.getClass();
        iVar.getClass();
        a7Var.getClass();
        k0Var.getClass();
        vVar.getClass();
        rVar.getClass();
        aVar6.getClass();
        iFeatureFlags.getClass();
        iCartServiceProvider.getClass();
        bVar6.getClass();
        aVar7.getClass();
        h4Var.getClass();
        str.getClass();
        xVar.getClass();
        bVar7.getClass();
        aVar8.getClass();
        aVar9.getClass();
        f7Var.getClass();
        landingCollectionRoute.getClass();
        fVar.getClass();
        iMroCartService.getClass();
        aVar10.getClass();
        aVar11.getClass();
        aVar12.getClass();
        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) v5Var.b;
        byte b = 0;
        if (((i3) v5Var.f35778a).f35043m != ThemeColorMode.GourmetDark) {
            strL = null;
        } else {
            try {
                kotlin.k kVar3 = Result.b;
                String value = ((IFeatureFlags) v5Var.f35780d).getValue("android_footer_urls");
                value = value == null ? "{\"gourmet_dark\": \"Live%20it%20up/dark%203.png\", \"dineout\": \"dineout/new_home/do_live_it_up3.png\"}" : value;
                try {
                    kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                    rVar2.getClass();
                    failure = ((in.swiggy.android.pagination.models.c) rVar2.b(value, in.swiggy.android.pagination.models.c.Companion.serializer())).f61618a;
                } catch (Exception unused) {
                    failure = "Live%20it%20up/dark%203.png";
                }
            } catch (Throwable th) {
                kotlin.k kVar4 = Result.b;
                failure = new Result.Failure(th);
            }
            kotlin.k kVar5 = Result.b;
            String str2 = (String) (failure instanceof Result.Failure ? null : failure);
            if (str2 == null) {
                strL = null;
            } else {
                AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) ((dagger.a) v5Var.f35779c).get())).a();
                appTypeA.getClass();
                cVar.getClass();
                strL = in.swiggy.android.commons.utils.contextservice.c.l(cVar, in.swiggy.android.pagination.viewmodels.c.f61622a[appTypeA.ordinal()] == 1 ? (int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d()) * 1.05d) : 0, ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d(), str2, null, 56);
            }
        }
        ThemeColorMode themeColorMode = i3Var.f35043m;
        ThemeColorMode themeColorMode2 = ThemeColorMode.GourmetDark;
        in.swiggy.android.widget.list.paging.d0 d0Var = new in.swiggy.android.widget.list.paging.d0(strL, 0, themeColorMode == themeColorMode2, themeColorMode == themeColorMode2 ? ThemeCategories.THEME_GOURMET : ThemeCategories.THEME_DEFAULT, 23);
        Map mapB = kotlin.collections.o0.b(new Pair(kotlin.jvm.internal.q.a(RestaurantEntity.class), "VARIANT_BIG_CARD"));
        String upperCase = CollectionsKt.b0(kotlin.collections.x.v(new String[]{i3Var.C, i3Var.D}), " ", null, null, null, 62).toUpperCase(Locale.ROOT);
        upperCase.getClass();
        if (StringsKt.K(upperCase, "GIFTING", false)) {
            businessLine = BusinessLine.Gifting;
        } else if (StringsKt.K(upperCase, OrderInfo.JOB_TYPE_INSTAMART, false)) {
            businessLine = BusinessLine.Instamart;
        } else if (StringsKt.K(upperCase, VoucherItemKt.DINEOUT, false)) {
            businessLine = BusinessLine.Dineout;
        } else if (StringsKt.K(upperCase, "EVENT", false)) {
            businessLine = BusinessLine.Events;
        } else {
            businessLine = StringsKt.K(upperCase, "DIGITAL", false) ? BusinessLine.DigitalMenu : BusinessLine.Food;
        }
        super(qVar, set, set2, d0Var, mapB, businessLine);
        this.b = y5Var;
        this.f35086c = bVar;
        this.f35087d = aVar;
        this.f35088e = b2Var;
        this.f35089f = bVar2;
        this.f35090g = bVar4;
        this.f35091h = kVar;
        this.f35092i = aVar2;
        this.f35093j = aVar3;
        this.f35094k = aVar4;
        this.f35095l = eVar;
        this.f35096m = bVar5;
        this.n = i3Var;
        this.o = aVar5;
        this.p = sharedPreferences;
        this.q = kVar2;
        this.r = iVar;
        this.s = g0Var;
        this.t = a7Var;
        this.u = u5Var;
        this.v = k0Var;
        this.w = vVar;
        this.x = rVar;
        this.y = aVar6;
        this.z = iFeatureFlags;
        this.A = iCartServiceProvider;
        this.B = u5Var2;
        this.C = h4Var;
        this.D = hVar;
        this.E = m5Var;
        this.F = xVar;
        this.G = bVar7;
        this.H = f7Var;
        this.I = landingCollectionRoute;
        this.J = fVar;
        this.K = iMroCartService;
        this.L = aVar10;
        this.M = oVar;
        this.N = aVar11;
        this.O = aVar12;
        this.P = new androidx.browser.customtabs.d(ViewModelKt.getViewModelScope(this), new ComposeCollectionViewModel$cacheExpiryRefreshController$1(0, this, j1.class, "refreshFromResume", "refreshFromResume()V", 0));
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        io.reactivex.processors.c cVar2 = ((in.swiggy.android.repositories.saveablecontexts.f) this.f35093j).O;
        cVar2.getClass();
        this.Q = new q(viewModelScope, kotlinx.coroutines.reactive.g.a(cVar2), new h1(((in.swiggy.koordinates.compass.impl.c) bVar7).f85010f, b), new ComposeCollectionViewModel$contextRefreshController$2(0, this, j1.class, "refreshFromResume", "refreshFromResume()V", 0));
        e5 e5Var = new e5(ViewModelKt.getViewModelScope(this), i3Var.b, bVar7, this.f35093j, aVar8, aVar9, kVar2);
        this.R = e5Var;
        this.S = e5Var.f34848g;
        this.U = str;
        kotlinx.coroutines.d0 viewModelScope2 = ViewModelKt.getViewModelScope(this);
        v0 v0Var = new v0(this, b, b);
        viewModelScope2.getClass();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        dagger.a aVar13 = (dagger.a) lVar.f21193a;
        Object obj = ((dagger.a) lVar.b).get();
        obj.getClass();
        dagger.a aVar14 = (dagger.a) lVar.f21194c;
        IFeatureFlags iFeatureFlags2 = (IFeatureFlags) lVar.f21195d;
        in.swiggy.android.commons.utils.contextservice.c cVar3 = (in.swiggy.android.commons.utils.contextservice.c) lVar.f21196e;
        in.swiggy.android.mvvm.services.k kVar6 = (in.swiggy.android.mvvm.services.k) lVar.f21197f;
        in.swiggy.android.listingkit.interfaces.k kVar7 = (in.swiggy.android.listingkit.interfaces.k) lVar.f21198g;
        in.swiggy.android.commonsui.ui.arch.b bVar8 = new in.swiggy.android.commonsui.ui.arch.b(27);
        eg egVar = new eg(lVar, 6);
        Object obj2 = ((dagger.a) lVar.f21199h).get();
        obj2.getClass();
        z5 z5Var = new z5(new in.swiggy.matchhours.viewmodel.b(viewModelScope2, str, aVar13, (in.swiggy.matchhours.state.c) obj, aVar14, iFeatureFlags2, cVar3, kVar6, kVar7, bVar8, egVar, (in.swiggy.matchhours.utils.c) obj2, (in.swiggy.android.cappingsdk.b) lVar.f21200i, new eg(ref$ObjectRef, 7), 8192), (in.swiggy.android.commons.utils.contextservice.c) lVar.f21196e, (in.swiggy.android.mvvm.services.k) lVar.f21197f, v0Var);
        ref$ObjectRef.f87429a = z5Var;
        this.W = z5Var;
        this.X = z5Var.f35965e;
        this.Y = z5Var.f35967g;
        this.Z = (kotlinx.coroutines.flow.b) u5Var2.f35692d;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.c0 = mutableLiveData;
        this.p0 = mutableLiveData;
        androidx.profileinstaller.a aVar15 = new androidx.profileinstaller.a(ViewModelKt.getViewModelScope(this), aVar7, this.f35092i, str);
        this.A0 = aVar15;
        this.C0 = (kotlinx.coroutines.flow.e0) aVar15.f11315h;
        int i2 = 4;
        kotlinx.coroutines.flow.j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 4, null, 5);
        this.c1 = j0VarB;
        this.e1 = kotlinx.coroutines.flow.i.c(j0VarB);
        kotlinx.coroutines.flow.j0 j0VarB2 = kotlinx.coroutines.flow.k.b(0, 4, null, 5);
        this.g1 = j0VarB2;
        this.p1 = kotlinx.coroutines.flow.i.c(j0VarB2);
        kotlinx.coroutines.flow.j0 j0VarB3 = kotlinx.coroutines.flow.k.b(0, 4, null, 5);
        this.x1 = j0VarB3;
        this.y1 = kotlinx.coroutines.flow.i.c(j0VarB3);
        kotlinx.coroutines.flow.j0 j0VarB4 = kotlinx.coroutines.flow.k.b(0, 4, null, 5);
        this.A1 = j0VarB4;
        this.C1 = kotlinx.coroutines.flow.i.c(j0VarB4);
        kotlinx.coroutines.flow.j0 j0VarB5 = kotlinx.coroutines.flow.k.b(0, 4, null, 5);
        this.W1 = j0VarB5;
        this.X1 = kotlinx.coroutines.flow.i.c(j0VarB5);
        this.Y1 = new TreeMap();
        this.Z1 = LazyKt.lazy(new y0(this, 11));
        this.a2 = LazyKt.lazy(new y0(this, 12));
        int i3 = 2;
        byte b2 = 0;
        this.b2 = new l1(new w0(this, 8), ViewModelKt.getViewModelScope(this), iFeatureFlags, bVar6, new v0(this, i3, b2), new ComposeCollectionViewModel$composeDishToMenuNavigationUseCase$3(0, this, j1.class, "isMenuNavigationOnAddEnabled", "isMenuNavigationOnAddEnabled()Z", 0));
        this.c2 = LazyKt.lazy(new y0(this, b2));
        this.d2 = androidx.compose.runtime.t.p(n7.f35304a);
        Boolean bool = Boolean.FALSE;
        this.e2 = androidx.compose.runtime.t.p(bool);
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(bool);
        this.f2 = q0VarA;
        this.g2 = kotlinx.coroutines.flow.i.d(q0VarA);
        kotlinx.coroutines.flow.q0 q0VarA2 = kotlinx.coroutines.flow.i.a(bool);
        this.h2 = q0VarA2;
        this.i2 = kotlinx.coroutines.flow.i.d(q0VarA2);
        this.j2 = new h4(in.swiggy.android.compose.landing.collection.a.ic_empty_filter_state_illustration, this.q.getString(in.swiggy.android.compose.landing.collection.c.empty_hidden_resto_title), this.q.getString(in.swiggy.android.compose.landing.collection.c.empty_hidden_resto_subtitle));
        int i4 = 1;
        this.k2 = true;
        this.l2 = -1;
        this.m2 = -1;
        this.p2 = this.D.f76523g;
        kotlinx.coroutines.flow.q0 q0VarA3 = kotlinx.coroutines.flow.i.a(new o(false, null));
        this.q2 = q0VarA3;
        this.r2 = kotlinx.coroutines.flow.i.d(q0VarA3);
        q7 p7Var = o7.f35328a;
        this.s2 = p7Var;
        this.w2 = "";
        this.B2 = LazyKt.lazy(new y0(this, 13));
        this.D2 = new LinkedHashSet();
        io.reactivex.disposables.a aVar16 = new io.reactivex.disposables.a();
        this.E2 = aVar16;
        String str3 = this.n.f35033c;
        kotlinx.coroutines.flow.q0 q0VarA4 = kotlinx.coroutines.flow.i.a(new q0((str3 == null || StringsKt.T(str3)) ? null : str3, null, false, false, false, false, false, false, false));
        this.G2 = q0VarA4;
        this.H2 = kotlinx.coroutines.flow.i.d(q0VarA4);
        ThemeColorMode themeColorMode3 = this.n.f35043m;
        kotlinx.coroutines.flow.q0 q0VarA5 = kotlinx.coroutines.flow.i.a(Boolean.valueOf(this.n.u));
        this.I2 = q0VarA5;
        this.J2 = kotlinx.coroutines.flow.i.d(q0VarA5);
        in.swiggy.android.viewmodelfactoryutils.f fVar2 = new in.swiggy.android.viewmodelfactoryutils.f(in.swiggy.android.commonsui.ui.h.connection_error, null);
        this.L2 = fVar2;
        this.M2 = new i1(0);
        boolean z = MroCartScope.INSTANCE.fromScopeValue(this.I.L) == MroCartScope.AIP;
        this.N2 = z;
        this.Q2 = LazyKt.lazy(new y0(this, i4));
        kotlinx.coroutines.flow.q0 q0VarA6 = kotlinx.coroutines.flow.i.a(null);
        this.R2 = q0VarA6;
        this.S2 = kotlinx.coroutines.flow.i.d(q0VarA6);
        kotlinx.coroutines.flow.q0 q0VarA7 = kotlinx.coroutines.flow.i.a(null);
        this.T2 = q0VarA7;
        this.U2 = kotlinx.coroutines.flow.i.d(q0VarA7);
        kotlinx.coroutines.flow.q0 q0VarA8 = kotlinx.coroutines.flow.i.a(new b1(null, null, false, false));
        this.W2 = q0VarA8;
        this.X2 = kotlinx.coroutines.flow.i.d(q0VarA8);
        kotlinx.coroutines.flow.q0 q0VarA9 = kotlinx.coroutines.flow.i.a(null);
        this.Z2 = q0VarA9;
        this.a3 = kotlinx.coroutines.flow.i.d(q0VarA9);
        kotlinx.coroutines.flow.q0 q0VarA10 = kotlinx.coroutines.flow.i.a(null);
        this.c3 = q0VarA10;
        this.d3 = kotlinx.coroutines.flow.i.d(q0VarA10);
        kotlinx.coroutines.flow.q0 q0VarA11 = kotlinx.coroutines.flow.i.a(null);
        this.e3 = q0VarA11;
        this.f3 = kotlinx.coroutines.flow.i.d(q0VarA11);
        kotlinx.coroutines.flow.q0 q0VarA12 = kotlinx.coroutines.flow.i.a(new z0(0, false, false));
        this.g3 = q0VarA12;
        this.h3 = kotlinx.coroutines.flow.i.d(q0VarA12);
        this.l3 = LazyKt.lazy(new y0(this, i3));
        this.m3 = LazyKt.lazy(new y0(this, 3));
        kotlinx.coroutines.flow.q0 q0VarA13 = kotlinx.coroutines.flow.i.a(null);
        this.q3 = q0VarA13;
        this.r3 = kotlinx.coroutines.flow.i.d(q0VarA13);
        this.s.a(this.n.F, this.n.D, true);
        L3();
        if (this.n.f35043m == themeColorMode2) {
            this.s2 = m7.f35241a;
            b4();
        } else {
            in.swiggy.android.mvvm.base.a aVarA = this.f35091h.a(ScreenName.COLLECTION, -1, new y0(this, i2));
            if (aVarA instanceof in.swiggy.android.lottieloader.l) {
                in.swiggy.android.lottieloader.l lVar2 = (in.swiggy.android.lottieloader.l) aVarA;
                lVar2.init();
                String str4 = (String) lVar2.f55617g.b;
                str4 = str4 == null ? "" : str4;
                Integer num = (Integer) lVar2.f55618h.b;
                int iIntValue = num != null ? num.intValue() : 0;
                Integer num2 = (Integer) lVar2.f55619i.b;
                p7Var = new p7(str4, iIntValue, num2 != null ? num2.intValue() : -1);
            }
            this.s2 = p7Var;
            b4();
        }
        bVar3.injectMembers(fVar2);
        in.swiggy.android.viewmodelfactoryutils.error.e eVar2 = new in.swiggy.android.viewmodelfactoryutils.error.e(fVar2, new in.swiggy.android.commonsui.view.illustration.g(29), new y0(this, 10), this.U);
        this.K2 = eVar2;
        this.f35090g.injectMembers(eVar2);
        if (this.n.f35039i) {
            aVar16.b(this.r.f77246f.observeOn(io.reactivex.android.schedulers.b.a()).subscribe(new x0(new ComposeCollectionViewModel$observeFavouriteChanges$1(1, this, j1.class, "onFavouriteChanged", "onFavouriteChanged(Lin/swiggy/android/tejas/Response;)V", 0), 0), new x0(new in.swiggy.android.commonsui.ui.arch.b(18), i4)));
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new ComposeCollectionViewModel$observeCollectionItemsChanged$1(this, null), 3);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new ComposeCollectionViewModel$observeFloatingCtaSectionAnchors$1(this, null), 3);
        String str5 = this.n.f35034d;
        if (str5 != null && StringsKt.K(str5, "SWIGGY_ONE", false)) {
            this.f35094k.l(((in.swiggy.android.repositories.saveablecontexts.f) this.f35093j).N());
        }
        this.f35956a.g();
        if (z) {
            this.P2 = !in.swiggy.android.partialcart.i.d(O3().f61694h.b());
            in.swiggy.android.partialcart.m.l(O3(), 1);
        }
        String str6 = this.n.p;
        String str7 = this.n.q;
        if (str6 != null) {
            strConcat = defpackage.w.n("source_widget_type=", str6, "~source_banner_id=", str7);
        } else {
            String str8 = this.n.o;
            strConcat = str8 != null ? "source_widget_type=".concat(str8) : "-";
        }
        this.t2 = strConcat;
        String str9 = this.n.z;
        str9 = (str9 != null ? str9 : "").length() <= 0 ? null : str9;
        if (str9 != null) {
            this.o.d(str9, this.n.f35035e, this.U);
        }
        in.swiggy.android.analytics.gtm.b.d(this.U);
    }

    public static in.swiggy.android.widget.compose.kit.h0 N3() {
        return new in.swiggy.android.widget.compose.kit.h0(kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new z())), null, null, null, null, "collection-filter-loading-filler", true, null, null, null, null, null, null, null, null, null, 65438);
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final void A1(in.swiggy.android.tejas.g gVar, WidgetListLoadSource widgetListLoadSource, boolean z) {
        widgetListLoadSource.getClass();
        if (this.t3) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new ComposeCollectionViewModel$retryPendingFoldRefresh$1(this, null), 3);
        }
        in.swiggy.android.tejas.commons.error.s sVarA = gVar.a();
        in.swiggy.android.feature.collection.compose.f fVar = (in.swiggy.android.feature.collection.compose.f) this.x;
        if (fVar.f48028c && fVar.f48029d) {
            fVar.f48029d = false;
            fVar.f48027a.f62801a.onNext(new in.swiggy.android.repositories.listing.a(sVarA));
        }
        ((androidx.compose.runtime.w2) this.d2).setValue(n7.f35304a);
        Boolean bool = Boolean.FALSE;
        kotlinx.coroutines.flow.q0 q0Var = this.f2;
        q0Var.getClass();
        q0Var.l(null, bool);
        kotlinx.coroutines.flow.q0 q0Var2 = this.h2;
        q0Var2.getClass();
        q0Var2.l(null, bool);
        this.D.f76522f.k(null);
        if (z || widgetListLoadSource == WidgetListLoadSource.Filter) {
            ((androidx.compose.runtime.w2) this.e2).setValue(Boolean.TRUE);
            in.swiggy.android.viewmodelfactoryutils.error.e eVar = this.K2;
            if (eVar != null) {
                in.swiggy.android.tejas.commons.error.s sVarA2 = gVar.a();
                i3 i3Var = this.n;
                in.swiggy.android.viewmodelfactoryutils.error.e.f(eVar, sVarA2, new in.swiggy.android.logging.error.a(this.U, i3Var.r, i3Var.f35035e), null, false, 12);
            }
        }
        this.R.b(widgetListLoadSource);
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final in.swiggy.android.widget.compose.kit.h F1(ListingCardEntity listingCardEntity, in.swiggy.android.widget.list.paging.i iVar) {
        int i2;
        listingCardEntity.getClass();
        synchronized (this.Y1) {
            try {
                boolean z = true;
                this.Y1.tailMap(Integer.valueOf(iVar.b), true).clear();
                Collection collectionValues = this.Y1.values();
                collectionValues.getClass();
                Collection<Boolean> collection = collectionValues;
                if ((collection instanceof Collection) && collection.isEmpty()) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    for (Boolean bool : collection) {
                        bool.getClass();
                        if (bool.booleanValue() && (i2 = i2 + 1) < 0) {
                            kotlin.collections.a0.o();
                            throw null;
                        }
                    }
                }
                TreeMap treeMap = this.Y1;
                Integer numValueOf = Integer.valueOf(iVar.b);
                if (!(listingCardEntity instanceof RIGEntity) && !(listingCardEntity instanceof RestaurantEntity) && !(listingCardEntity instanceof LabelEntity) && !(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.faq.model.a) && !(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.rdg.model.a) && !(listingCardEntity instanceof GridEntity) && !(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.presearchquery.model.b) && !(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a)) {
                    z = false;
                }
                treeMap.put(numValueOf, Boolean.valueOf(z));
            } catch (Throwable th) {
                throw th;
            }
        }
        int i3 = iVar.b;
        if (!(listingCardEntity instanceof RestaurantEntity)) {
            i2 = i3 + 1;
        }
        return new in.swiggy.android.widget.compose.kit.h(i3, i2, null, false, null, Q3(), null, null, null, null, null, null, null, false, false, new ComposeCollectionViewModel$factoryParamsFor$1(1, this, j1.class, "onComposeWidgetHostEvent", "onComposeWidgetHostEvent(Lin/swiggy/android/widget/compose/kit/ComposeWidgetHostEvent;)V", 0), null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 33488860);
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final void J(ListingCardEntity listingCardEntity, in.swiggy.android.widget.list.paging.i iVar) {
        String requestId;
        listingCardEntity.getClass();
        if ((listingCardEntity instanceof in.swiggy.android.tejas.feature.restaurant.model.p) || (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.cta.model.a)) {
            return;
        }
        HashMap mapP = androidx.compose.ui.unit.a.p("unsupported_scope", "top_level_entity");
        String canonicalName = listingCardEntity.getClass().getCanonicalName();
        if (StringsKt.T(canonicalName == null ? "" : canonicalName)) {
            canonicalName = null;
        }
        if (canonicalName == null) {
            canonicalName = listingCardEntity.getClass().getName();
        }
        mapP.put("entity_type", canonicalName);
        mapP.put("screen_name", this.U);
        mapP.put("load_source", iVar.f74681a.name());
        mapP.put("position", Integer.valueOf(iVar.b));
        i3 i3Var = this.n;
        String str = i3Var.f35034d;
        if (str != null) {
            mapP.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.COLLECTION_NAME, str);
        }
        String str2 = i3Var.f35035e;
        if (str2 != null) {
            mapP.put("collection_id", str2);
        }
        String str3 = i3Var.D;
        if (str3 != null) {
            mapP.put("page_type", str3);
        }
        String str4 = i3Var.o;
        if (str4 != null) {
            mapP.put("source_page", str4);
        }
        String str5 = iVar.f74682c;
        if (str5 != null) {
            mapP.put("page_offset", str5);
        }
        RequestContextMetadata contextMetadata = listingCardEntity.getContextMetadata();
        if (contextMetadata != null && (requestId = contextMetadata.getRequestId()) != null) {
            mapP.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId);
        }
        this.f35096m.a("compose_screen_unsupported_entity", mapP);
    }

    public final void K3() {
        if (T3(this.j3)) {
            return;
        }
        U3();
    }

    public final void L3() {
        if (Intrinsics.e(this.n.f35041k, "MEAL_COLLECTION")) {
            h4(q0.a((q0) this.G2.getValue(), null, null, true, false, false, false, false, false, false, 507));
        }
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final String M1(ListingCardEntity listingCardEntity) {
        Restaurant data;
        String str;
        listingCardEntity.getClass();
        RestaurantEntity restaurantEntity = listingCardEntity instanceof RestaurantEntity ? (RestaurantEntity) listingCardEntity : null;
        if (restaurantEntity == null || (data = restaurantEntity.getData()) == null || (str = data.mId) == null || StringsKt.T(str)) {
            return null;
        }
        return str;
    }

    public final void M3(Restaurant restaurant, boolean z) {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        Double dF = restaurant.f();
        MovComputationType movComputationTypeE = restaurant.e();
        movComputationTypeE.getClass();
        m5 m5Var = this.E;
        m5Var.getClass();
        ICartService iCartService = m5Var.n;
        if (iCartService == null || (cart = iCartService.getCart()) == null) {
            cart = m5Var.b().getCart();
        }
        String strA = m5Var.f35236j.a(cart, dF, movComputationTypeE, z);
        if (strA == null) {
            return;
        }
        kotlinx.coroutines.flow.q0 q0Var = m5Var.o;
        q0Var.l(null, j5.a((j5) q0Var.getValue(), false, null, null, false, strA, 15));
        in.swiggy.android.analytics.interfaces.a aVar = m5Var.f35233g;
        String str = m5Var.f35235i;
        String strG0 = cart.g0();
        double dDoubleValue = dF != null ? dF.doubleValue() : 0.0d;
        double dI0 = cart.i0();
        boolean z2 = dDoubleValue > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double d2 = dDoubleValue;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("threshold_amount", String.valueOf(d2));
        linkedHashMap.put("cart_amount", String.valueOf(dI0));
        linkedHashMap.put("is_extra_offer", String.valueOf(z2));
        m5Var.f35233g.a(aVar.v(9999, str, "impression-offer-unlocked-nudge-halfcard", strG0, linkedHashMap));
    }

    public final in.swiggy.android.partialcart.m O3() {
        return (in.swiggy.android.partialcart.m) this.Q2.getF87262a();
    }

    public final in.swiggy.android.floatingcta.g P3() {
        return (in.swiggy.android.floatingcta.g) this.l3.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    public final HashMap Q3() {
        Map map;
        i3 i3Var = this.n;
        String string = i3Var.f35032a.getString("animationType");
        if (string == null) {
            map = i3Var.A;
            if (map != null) {
                string = (String) map.get("animationType");
            } else {
                string = null;
            }
        } else {
            if (StringsKt.T(string)) {
                string = null;
            }
            if (string == null) {
                map = i3Var.A;
                if (map != null) {
                    string = (String) map.get("animationType");
                } else {
                    string = null;
                }
            }
        }
        k0 k0Var = this.v;
        boolean zIsEmpty = k0Var.f35144e.f35083a.isEmpty();
        ArrayList arrayList = k0Var.f35143d;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) k0Var.f35142c.get((String) it.next());
            if (str == null || str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                arrayList2.add(str);
            }
        }
        String strB0 = CollectionsKt.b0(arrayList2, ",", null, null, null, 62);
        String strName = ((VegModeSelectType) in.swiggy.android.vegmode.e.b.f87960a.getValue()).name();
        strName.getClass();
        HashMap map2 = new HashMap();
        if (string != null && string.length() != 0) {
            map2.put("animationType", string);
        }
        map2.put("filter_state", zIsEmpty ? "0" : "1");
        map2.put("filter_applied", strB0);
        map2.put("veg_mode_state", strName);
        return map2;
    }

    public final void R3() {
        boolean z = in.swiggy.android.apputils.g0.f30330c;
        if (!in.swiggy.android.apputils.g0.f30329a && !z && !in.swiggy.android.apputils.g0.f30331d && ((in.swiggy.android.repositories.saveablecontexts.f) this.f35093j).T()) {
            in.swiggy.koordinates.compass.core.b bVar = this.G;
            bVar.getClass();
            in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).b;
            this.f35094k.q(qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a : null, in.swiggy.android.apputils.g0.f30336i, in.swiggy.android.apputils.g0.f30337j);
        }
        if (z) {
            in.swiggy.android.apputils.g0.f30330c = false;
        }
    }

    public final void S3(String str) {
        String str2 = this.U;
        in.swiggy.android.analytics.interfaces.a aVar = this.f35092i;
        try {
            if (str == null) {
                aVar.a(aVar.t(str2, "impression-captive-error", str2, 9999));
            } else {
                aVar.d(aVar.t(str2, "click-captive-error", str, 9999));
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.d("CollectionExitDialog: failed to log analytics - " + e2.getMessage());
        }
    }

    public final boolean T3(in.swiggy.android.foodcart.partialcart.e eVar) {
        if (!this.N2) {
            return false;
        }
        if (!this.F.c()) {
            in.swiggy.android.floatingcta.g gVarP3 = P3();
            if (gVarP3 == null || !((Boolean) gVarP3.f50734f.getValue()).booleanValue()) {
                if (eVar == null) {
                    eVar = this.j3;
                }
                if (eVar == null || !eVar.l()) {
                    return false;
                }
                boolean zC = eVar.c();
                if (!eVar.g() && !zC) {
                    kotlinx.serialization.json.r rVar = in.swiggy.android.partialcart.r.f61710a;
                    in.swiggy.android.partialcart.u uVarA = in.swiggy.android.partialcart.r.a(this.z, this.n.y);
                    if (uVarA == null || StringsKt.T(uVarA.f61712a)) {
                        return false;
                    }
                    S3(null);
                    kotlinx.coroutines.flow.q0 q0Var = this.e3;
                    q0Var.getClass();
                    q0Var.l(null, uVarA);
                }
            } else {
                in.swiggy.android.floatingcta.g gVarP4 = P3();
                if (gVarP4 != null) {
                    gVarP4.b();
                    return true;
                }
            }
        }
        return true;
    }

    public final void U3() {
        i3 i3Var = this.n;
        this.s.a(i3Var.F, i3Var.D, false);
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        String str = i3Var.f35035e;
        String str2 = this.u2;
        aVar.getClass();
        this.f35092i.d(this.f35092i.v(9999, this.U, "click-back-button", "-", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str2, str)));
        this.f35088e.f69854a.a(in.swiggy.android.widget.compose.kit.d1.f69865a);
    }

    public final void V3(in.swiggy.android.widget.compose.kit.j1 j1Var) {
        j1Var.getClass();
        k0 k0Var = this.v;
        k0Var.b = false;
        k0Var.f35145f = null;
        j0 j0Var = k0Var.f35144e;
        Map map = j0Var.f35083a;
        boolean z = j0Var.b;
        map.getClass();
        k0Var.f35144e = new j0(null, map, z);
        v vVar = this.w;
        vVar.getClass();
        vVar.f35757a = true;
        vVar.b = true;
        vVar.f35760e = j1Var;
        LinkedHashMap linkedHashMapB = v.b(j1Var.f69910a);
        String str = j1Var.f69911c;
        Map mapB = linkedHashMapB.isEmpty() ? v.b(j1Var.b) : null;
        if (mapB == null) {
            mapB = kotlin.collections.p0.c();
        }
        vVar.f35759d = new u(str, linkedHashMapB, mapB, "SECONDARY_FILTER_MODE", true);
        c4(j1Var);
    }

    public final boolean W3() {
        in.swiggy.android.widget.list.paging.c0 c0Var = this.f35956a;
        if (c0Var.f74653j.f() || ((Boolean) c0Var.F.f87960a.getValue()).booleanValue() || c0Var.f74653j.f74668d.size() == 0) {
            this.t3 = true;
            return false;
        }
        this.t3 = false;
        b4();
        c0Var.j();
        return true;
    }

    public final void X3() {
        i3 i3Var = this.n;
        boolean zE = Intrinsics.e(i3Var.f35041k, "MEAL_COLLECTION");
        in.swiggy.android.widget.compose.kit.b2 b2Var = this.f35088e;
        in.swiggy.android.analytics.interfaces.a aVar = this.f35092i;
        IFeatureFlags iFeatureFlags = this.z;
        if (zE) {
            String value = iFeatureFlags.getValue("search_bar_placeholder_aip");
            if (value == null) {
                value = "Search for dishes or restaurants";
            }
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("swiggy").authority("contextualSearch").appendQueryParameter("entryPoint", SearchEntryPoint.AIP_SEARCH.getEntryPointName());
            MroCartScope mroCartScope = MroCartScope.AIP;
            String string = builderAppendQueryParameter.appendQueryParameter("cartScope", mroCartScope.getScopeValue()).appendQueryParameter("extra_mro_cart_scope", mroCartScope.getScopeValue()).appendQueryParameter(ComposeSessionReplayConstants.CSS.PLACEHOLDER, value).build().toString();
            string.getClass();
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            String str = this.u2;
            String str2 = i3Var.f35035e;
            aVar2.getClass();
            aVar.d(this.f35092i.s(this.U, "click-image-card-item", "-", 1, "AIP", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str, str2)));
            b2Var.f69854a.a(new in.swiggy.android.widget.compose.kit.n1(string));
            return;
        }
        String str3 = this.v2;
        if (str3 != null) {
            if (StringsKt.T(str3)) {
                str3 = null;
            }
            if (str3 == null) {
                return;
            }
            String strI = in.swiggy.android.searchutils.c.i(str3, this.w2);
            boolean zL = in.swiggy.android.searchutils.c.l(iFeatureFlags);
            if (zL) {
                strI = in.swiggy.android.searchutils.c.h(strI, "is_pre_search_xp_enabled=" + zL);
            }
            b2Var.f69854a.a(new in.swiggy.android.widget.compose.kit.n1(strI));
            String str4 = i3Var.f35036f;
            if (str4 == null) {
                str4 = "gourmet_searchBanner";
            }
            String str5 = str4;
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            String str6 = this.u2;
            String str7 = i3Var.f35035e;
            aVar3.getClass();
            aVar.d(this.f35092i.s(this.U, "click-image-card-item", "-", 1, str5, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str6, str7)));
        }
    }

    public final void Y3() {
        R3();
        this.v.a();
        this.w.a();
        in.swiggy.android.widget.list.paging.c0 c0Var = this.f35956a;
        in.swiggy.android.widget.list.paging.f0 f0Var = c0Var.f74653j;
        if (((Boolean) c0Var.E.getValue()).booleanValue() || f0Var.f()) {
            return;
        }
        in.swiggy.android.widget.list.paging.c0.p(c0Var, f0Var.b(WidgetListLoadSource.ResumeRefresh));
    }

    public final void Z3() {
        R3();
        in.swiggy.android.widget.compose.kit.j1 j1Var = this.w.f35760e;
        if (j1Var != null) {
            c4(j1Var);
            return;
        }
        in.swiggy.android.widget.compose.kit.q1 q1Var = this.v.f35145f;
        if (q1Var != null) {
            d4(q1Var);
        } else {
            b4();
            this.f35956a.n();
        }
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final void a0(WidgetListLoadSource widgetListLoadSource) {
        CollectionLoadingShimmerPolicy collectionLoadingShimmerPolicy;
        widgetListLoadSource.getClass();
        e5 e5Var = this.R;
        e5Var.getClass();
        WidgetListLoadSource widgetListLoadSource2 = WidgetListLoadSource.LoadMore;
        boolean z = widgetListLoadSource != widgetListLoadSource2 && e5Var.f34850i;
        if (z) {
            e5Var.f34851j = true;
        }
        if (widgetListLoadSource != widgetListLoadSource2) {
            Boolean bool = Boolean.FALSE;
            kotlinx.coroutines.flow.q0 q0Var = this.f2;
            q0Var.getClass();
            q0Var.l(null, bool);
            if (widgetListLoadSource != WidgetListLoadSource.Filter) {
                kotlinx.coroutines.flow.q0 q0Var2 = this.h2;
                q0Var2.getClass();
                q0Var2.l(null, bool);
            }
            this.D.f76522f.k(null);
            this.x2 = false;
            this.y2 = false;
            this.z2 = false;
            this.F2 = false;
        }
        int size = this.f35956a.f74653j.f74668d.size();
        boolean z2 = this.n.f35043m == ThemeColorMode.GourmetDark;
        if (widgetListLoadSource == widgetListLoadSource2 || widgetListLoadSource == WidgetListLoadSource.Filter) {
            collectionLoadingShimmerPolicy = CollectionLoadingShimmerPolicy.Hidden;
        } else if (z2) {
            collectionLoadingShimmerPolicy = CollectionLoadingShimmerPolicy.Gourmet;
        } else if (z) {
            collectionLoadingShimmerPolicy = CollectionLoadingShimmerPolicy.Selected;
        } else {
            collectionLoadingShimmerPolicy = (widgetListLoadSource != WidgetListLoadSource.PullToRefresh && size == 0) ? CollectionLoadingShimmerPolicy.Selected : CollectionLoadingShimmerPolicy.Hidden;
        }
        int i2 = c1.f34712a[collectionLoadingShimmerPolicy.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                b4();
            } else if (i2 == 3) {
                ((androidx.compose.runtime.w2) this.d2).setValue(m7.f35241a);
            } else {
                androidx.work.impl.model.p.j();
            }
        }
    }

    public final void a4() {
        int i2 = in.swiggy.android.commonsui.ui.n.misc_error_title;
        in.swiggy.android.mvvm.services.k kVar = this.q;
        String string = kVar.getString(i2);
        String string2 = kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_message);
        this.L2.Y3(new in.swiggy.android.commonsui.model.c(in.swiggy.android.viewmodelfactoryutils.h.error_generic), string, string2, kVar.getString(in.swiggy.android.commonsui.ui.n.retry), new f1(this));
        i3 i3Var = this.n;
        String str = i3Var.r;
        String str2 = i3Var.f35035e;
        String str3 = this.U;
        str3.getClass();
        str.getClass();
        in.swiggy.android.analytics.interfaces.a aVar = this.f35092i;
        aVar.getClass();
        if (str2 == null) {
            str2 = "-";
        }
        aVar.a(aVar.s(str3, "impression-error-card", str2, 9999, in.swiggy.android.logging.error.b.a(string, string2, "miscellaneous_error", str, null), null));
        ((androidx.compose.runtime.w2) this.e2).setValue(Boolean.TRUE);
    }

    public final void b4() {
        this.d2.setValue(this.s2);
    }

    public final void c4(in.swiggy.android.widget.compose.kit.j1 j1Var) {
        Integer numValueOf;
        ((androidx.compose.runtime.w2) this.e2).setValue(Boolean.FALSE);
        kotlinx.collections.immutable.b bVar = (kotlinx.collections.immutable.b) this.f35956a.A.f87960a.getValue();
        Iterator it = bVar.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (((in.swiggy.android.widget.compose.kit.h0) it.next()).f69889a.getValue() instanceof in.swiggy.android.widget.discovery.facets.compose.kit.l) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            numValueOf = Integer.valueOf(i2);
        } else {
            int i3 = this.m2;
            numValueOf = (i3 < 0 || i3 >= bVar.size()) ? null : Integer.valueOf(i3);
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) bVar.get(iIntValue);
            in.swiggy.android.widget.compose.kit.h0 h0Var2 = new in.swiggy.android.widget.compose.kit.h0(kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new e0(false, 56))), null, null, null, null, "collection-filter-loading-shimmer", true, null, null, null, null, null, null, null, null, null, 65438);
            ListBuilder listBuilderB = kotlin.collections.z.b();
            listBuilderB.addAll(CollectionsKt.w0(bVar, iIntValue + 1));
            listBuilderB.add(h0Var2);
            listBuilderB.add(N3());
            ListBuilder listBuilderA = kotlin.collections.z.a(listBuilderB);
            List listW0 = CollectionsKt.w0(bVar, iIntValue);
            List listC = kotlin.collections.z.c(h0Var);
            String str = h0Var.f69891d;
            boolean z = j1Var.f69912d;
            listBuilderA.getClass();
            listW0.getClass();
            listC.getClass();
            in.swiggy.android.widget.list.paging.c0.k(this.f35956a, listBuilderA, listW0, listC, str, z, false, 32);
        }
    }

    public final void d4(in.swiggy.android.widget.compose.kit.q1 q1Var) {
        ((androidx.compose.runtime.w2) this.e2).setValue(Boolean.FALSE);
        kotlinx.collections.immutable.b bVar = (kotlinx.collections.immutable.b) this.f35956a.A.f87960a.getValue();
        Iterator it = bVar.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (((in.swiggy.android.widget.compose.kit.h0) it.next()).f69889a.getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            return;
        }
        in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) bVar.get(i2);
        LinkedHashMap linkedHashMap = q1Var.f69944a;
        boolean z = q1Var.f69945c;
        sg sgVar = linkedHashMap.size() == 0 ? new sg(0, false, true) : new sg(i2, true, false);
        if (sgVar.f35589c) {
            this.w.a();
        }
        int i3 = i2 + (z ? 1 : 0);
        in.swiggy.android.widget.compose.kit.h0 h0Var2 = new in.swiggy.android.widget.compose.kit.h0(kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new e0(!z, 62))), null, null, null, null, "collection-filter-loading-shimmer", true, null, null, null, null, null, null, null, null, null, 65438);
        ListBuilder listBuilderB = kotlin.collections.z.b();
        listBuilderB.addAll(CollectionsKt.w0(bVar, i3));
        listBuilderB.add(h0Var2);
        listBuilderB.add(N3());
        ListBuilder listBuilderA = kotlin.collections.z.a(listBuilderB);
        String str = z ? h0Var.f69891d : h0Var2.f69891d;
        List listW0 = CollectionsKt.w0(bVar, sgVar.f35588a);
        List listC = sgVar.b ? kotlin.collections.z.c(h0Var) : EmptyList.f87280a;
        boolean z2 = sgVar.f35589c;
        if (z2) {
            str = null;
        }
        String str2 = str;
        boolean z3 = !z2 && q1Var.f69949g && (q1Var.f69947e || !z);
        listBuilderA.getClass();
        listW0.getClass();
        listC.getClass();
        in.swiggy.android.widget.list.paging.c0.k(this.f35956a, listBuilderA, listW0, listC, str2, z3, z2, 32);
    }

    /* JADX WARN: Code duplicated, block: B:195:0x040d  */
    /* JADX WARN: Code duplicated, block: B:205:0x042e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.widget.list.paging.i0
    public final void e3(ListingCardEntity listingCardEntity, in.swiggy.android.widget.list.paging.i iVar) {
        String link;
        SearchBarItem data;
        SearchBarItem data2;
        CTA cta;
        NavBarConfig navBarConfigA;
        String strD;
        Object next;
        boolean z;
        String strB;
        List<MealEntity> items;
        Object next2;
        Map<String, String> metaData;
        listingCardEntity.getClass();
        if (listingCardEntity.getContextMetadata() == null) {
            listingCardEntity.setContextMetadata(new RequestContextMetadata("null", null, null, null, 12, null));
        }
        HashMap mapQ3 = Q3();
        RequestContextMetadata contextMetadata = listingCardEntity.getContextMetadata();
        i3 i3Var = this.n;
        if (contextMetadata != null && (metaData = contextMetadata.getMetaData()) != 0) {
            String str = i3Var.f35035e;
            if (str != null) {
                if (StringsKt.T(str)) {
                    str = null;
                }
                if (str != null) {
                }
            }
            metaData.put("filter_state", kotlin.collections.p0.d(mapQ3, "filter_state"));
            metaData.put("filter_applied", kotlin.collections.p0.d(mapQ3, "filter_applied"));
            metaData.put("veg_mode_state", kotlin.collections.p0.d(mapQ3, "veg_mode_state"));
        }
        if (!this.V1) {
            if (!this.U1) {
                in.swiggy.android.tejas.feature.deferredaction.e eVar = in.swiggy.android.tejas.feature.deferredaction.e.INSTANCE;
                String str2 = i3Var.r;
                eVar.getClass();
                this.T1 = in.swiggy.android.tejas.feature.deferredaction.e.a(str2);
                this.U1 = true;
            }
            in.swiggy.android.tejas.feature.deferredaction.d dVar = this.T1;
            if (dVar != null) {
                if (dVar instanceof in.swiggy.android.tejas.feature.deferredaction.a) {
                    strB = ((in.swiggy.android.tejas.feature.deferredaction.a) dVar).b();
                } else {
                    if (!(dVar instanceof in.swiggy.android.tejas.feature.deferredaction.c)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    strB = ((in.swiggy.android.tejas.feature.deferredaction.c) dVar).b();
                }
                GridEntity gridEntity = listingCardEntity instanceof GridEntity ? (GridEntity) listingCardEntity : null;
                if (gridEntity != null) {
                    GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
                    GridMealsSection gridMealsSection = widgetItem instanceof GridMealsSection ? (GridMealsSection) widgetItem : null;
                    if (gridMealsSection != null && (items = gridMealsSection.getItems()) != null) {
                        Iterator<T> it = items.iterator();
                        do {
                            if (!it.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it.next();
                        } while (!Intrinsics.e(((MealEntity) next2).getId(), strB));
                        MealEntity mealEntity = (MealEntity) next2;
                        if (mealEntity != null) {
                            mealEntity.setDeferredAction(dVar);
                            this.V1 = true;
                        }
                    }
                }
            }
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) {
            in.swiggy.android.tejas.feature.home.model.primaryfilter.d dVar2 = (in.swiggy.android.tejas.feature.home.model.primaryfilter.d) listingCardEntity;
            k0 k0Var = this.v;
            k0Var.getClass();
            for (in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar2 : dVar2.a().c()) {
                if (eVar2.n().length() > 0) {
                    k0Var.f35142c.put(eVar2.g(), eVar2.n());
                }
            }
            List listC = dVar2.a().c();
            ArrayList<in.swiggy.android.tejas.feature.home.model.primaryfilter.e> arrayList = new ArrayList();
            for (Object obj : listC) {
                if (((in.swiggy.android.tejas.feature.home.model.primaryfilter.e) obj).p()) {
                    arrayList.add(obj);
                }
            }
            if (k0Var.f35141a) {
                ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((in.swiggy.android.tejas.feature.home.model.primaryfilter.e) it2.next()).g());
                }
                k0Var.b(arrayList2);
            }
            int iA = kotlin.collections.o0.a(kotlin.collections.b0.q(arrayList, 10));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVar3 : arrayList) {
                linkedHashMap.put(eVar3.g(), kotlin.collections.z.c(new in.swiggy.android.tejas.feature.restaurant.model.g(eVar3.j())));
            }
            if (arrayList.isEmpty()) {
                z = false;
                break;
            }
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (((in.swiggy.android.tejas.feature.home.model.primaryfilter.e) it3.next()).c()) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            k0Var.f35144e = new j0((k0Var.b && k0Var.f35141a && !linkedHashMap.isEmpty()) ? "PRIMARY_FILTER_MODE" : null, linkedHashMap, z);
        }
        boolean z2 = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b;
        if (z2) {
            in.swiggy.android.tejas.feature.listing.facets.model.b bVar = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity;
            v vVar = this.w;
            vVar.getClass();
            vVar.f35758c = bVar;
            List<in.swiggy.android.tejas.feature.listing.facets.model.e> listD = bVar.a().d();
            ArrayList arrayList3 = new ArrayList();
            for (in.swiggy.android.tejas.feature.listing.facets.model.e eVar4 : listD) {
                List listE = eVar4.e();
                ArrayList arrayList4 = new ArrayList();
                Iterator it4 = listE.iterator();
                while (it4.hasNext()) {
                    Facet facetA = ((in.swiggy.android.tejas.feature.listing.facets.model.d) it4.next()).a();
                    if (!facetA.getSelected()) {
                        facetA = null;
                    }
                    FacetSelectionRequest facetSelectionRequest = facetA != null ? new FacetSelectionRequest(facetA.getValue(), facetA.getTitle()) : null;
                    if (facetSelectionRequest != null) {
                        arrayList4.add(facetSelectionRequest);
                    }
                }
                if (arrayList4.isEmpty()) {
                    arrayList4 = null;
                }
                Pair pair = arrayList4 != null ? new Pair(eVar4.j(), arrayList4) : null;
                if (pair != null) {
                    arrayList3.add(pair);
                }
            }
            Map mapN = kotlin.collections.p0.n(arrayList3);
            u uVar = vVar.f35759d;
            List listL = bVar.a().l();
            if (listL == null) {
                listL = EmptyList.f87280a;
            }
            Iterator it5 = listL.iterator();
            do {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
            } while (!((in.swiggy.android.tejas.feature.listing.facets.model.n) next).h());
            in.swiggy.android.tejas.feature.listing.facets.model.n nVar = (in.swiggy.android.tejas.feature.listing.facets.model.n) next;
            String strE = nVar != null ? nVar.e() : null;
            Map mapC = kotlin.collections.p0.c();
            String str3 = (vVar.b && vVar.f35757a) ? "SECONDARY_FILTER_MODE" : null;
            boolean z3 = vVar.f35757a;
            uVar.getClass();
            mapN.getClass();
            vVar.f35759d = new u(strE, mapN, mapC, str3, z3);
        }
        boolean z4 = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b;
        Lazy lazy = this.B2;
        kotlinx.coroutines.flow.q0 q0Var = this.G2;
        if (z4) {
            in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar2 = (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) listingCardEntity;
            CardListType cardListTypeI = bVar2.a().i();
            int i2 = iVar.b;
            int iF = bVar2.a().f();
            cardListTypeI.getClass();
            if (kotlin.collections.x.U(new CardListType[]{CardListType.MASTHEAD, CardListType.STORIES}).contains(cardListTypeI) || (i2 == 0 && iF > 0)) {
                this.x2 = true;
                this.y2 = false;
                this.z2 = true;
                this.v2 = null;
                this.w2 = "";
                boolean z5 = bVar2.a().r() == ThemeType.THEME_TYPE_DARK;
                h4(q0.a((q0) q0Var.getValue(), null, null, Intrinsics.e(i3Var.f35041k, "MEAL_COLLECTION"), !z5, ((Boolean) lazy.getF87262a()).booleanValue() ? z5 : !z5, true, true, false, false, 1));
            }
        } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.restaurant.model.b) {
            in.swiggy.android.tejas.feature.restaurant.model.b bVar3 = (in.swiggy.android.tejas.feature.restaurant.model.b) listingCardEntity;
            this.x2 = true;
            this.y2 = true;
            this.z2 = true;
            q0 q0Var2 = (q0) q0Var.getValue();
            String strF = bVar3.a().f();
            if (StringsKt.T(strF)) {
                strF = null;
            }
            if (strF == null) {
                strF = ((q0) q0Var.getValue()).f35425a;
            }
            String str4 = strF;
            com.swiggy.gandalf.widgets.v2.ThemeType theme = bVar3.a().e().getTheme();
            com.swiggy.gandalf.widgets.v2.ThemeType.THEME_TYPE_DARK theme_type_dark = com.swiggy.gandalf.widgets.v2.ThemeType.THEME_TYPE_DARK.INSTANCE;
            boolean zE = Intrinsics.e(theme, theme_type_dark);
            com.swiggy.gandalf.widgets.v2.ThemeType theme2 = bVar3.a().e().getTheme();
            h4(q0.a(q0Var2, str4, null, false, zE, !((Boolean) lazy.getF87262a()).booleanValue() ? Intrinsics.e(theme2, theme_type_dark) : Intrinsics.e(theme2, com.swiggy.gandalf.widgets.v2.ThemeType.THEME_TYPE_LIGHT.INSTANCE), true, true, true, false, 6));
        } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.pageheader.model.a) {
            this.z2 = true;
            q0 q0Var3 = (q0) q0Var.getValue();
            in.swiggy.android.tejas.feature.listing.pageheader.model.a aVar = (in.swiggy.android.tejas.feature.listing.pageheader.model.a) listingCardEntity;
            String title = aVar.getData().getTitle();
            if (title == null) {
                title = ((q0) q0Var.getValue()).f35425a;
            } else {
                if (StringsKt.T(title)) {
                    title = null;
                }
                if (title == null) {
                    title = ((q0) q0Var.getValue()).f35425a;
                }
            }
            String str5 = title;
            String subtitle = aVar.getData().getSubtitle();
            if (subtitle == null) {
                subtitle = ((q0) q0Var.getValue()).b;
            } else {
                if (StringsKt.T(subtitle)) {
                    subtitle = null;
                }
                if (subtitle == null) {
                    subtitle = ((q0) q0Var.getValue()).b;
                }
            }
            h4(q0.a(q0Var3, str5, subtitle, false, false, false, true, false, false, false, 476));
        } else if (z2) {
            in.swiggy.android.tejas.feature.listing.facets.model.b bVar4 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity;
            this.n2 = bVar4.a().c();
            boolean z6 = this.x2;
            boolean z7 = this.y2;
            if (!z6 || z7) {
                h4(q0.a((q0) q0Var.getValue(), null, this.q.g(new Object[]{Integer.valueOf(bVar4.a().c())}, in.swiggy.android.compose.landing.collection.b.collection_item_quantity, bVar4.a().c()), false, false, false, false, false, false, false, 509));
            }
        } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a) {
            this.x2 = true;
            this.y2 = false;
            this.z2 = true;
            Object data3 = ((in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a) listingCardEntity).a().getData();
            in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c cVar = data3 instanceof in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c ? (in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c) data3 : null;
            SearchBarEntity searchBarEntityB = cVar != null ? cVar.b() : null;
            com.swiggy.gandalf.widgets.v2.ThemeType theme3 = (cVar == null || (navBarConfigA = cVar.a()) == null) ? null : navBarConfigA.getTheme();
            if (searchBarEntityB == null || (data2 = searchBarEntityB.getData()) == null || (cta = data2.getCta()) == null || (link = cta.getLink()) == null || StringsKt.T(link)) {
                link = null;
            }
            this.v2 = link;
            String placeholder = (searchBarEntityB == null || (data = searchBarEntityB.getData()) == null) ? null : data.getPlaceholder();
            if (placeholder == null) {
                placeholder = "";
            }
            this.w2 = placeholder;
            q0 q0Var4 = (q0) q0Var.getValue();
            boolean z8 = this.v2 != null;
            com.swiggy.gandalf.widgets.v2.ThemeType.THEME_TYPE_DARK theme_type_dark2 = com.swiggy.gandalf.widgets.v2.ThemeType.THEME_TYPE_DARK.INSTANCE;
            h4(q0.a(q0Var4, null, null, z8, Intrinsics.e(theme3, theme_type_dark2), !((Boolean) lazy.getF87262a()).booleanValue() ? Intrinsics.e(theme3, theme_type_dark2) : Intrinsics.e(theme3, com.swiggy.gandalf.widgets.v2.ThemeType.THEME_TYPE_LIGHT.INSTANCE), true, true, false, false, 1));
        } else if (listingCardEntity instanceof SearchBarEntity) {
            SearchBarEntity searchBarEntity = (SearchBarEntity) listingCardEntity;
            if (searchBarEntity.getData().getRenderType() == RenderType.SEARCH_ICON) {
                CTA cta2 = searchBarEntity.getData().getCta();
                this.v2 = cta2 != null ? cta2.getLink() : null;
                this.w2 = searchBarEntity.getData().getPlaceholder();
                q0 q0Var5 = (q0) q0Var.getValue();
                String str6 = this.v2;
                h4(q0.a(q0Var5, null, null, str6 != null && (StringsKt.T(str6) ^ true), false, false, false, false, false, false, 507));
            }
        }
        if (this.N2 || Intrinsics.e(i3Var.f35041k, "MEAL_COLLECTION")) {
            L3();
        }
        ((in.swiggy.android.compose.screen.host.usecase.c) this.Z1.getF87262a()).c(listingCardEntity);
        in.swiggy.android.compose.screen.host.usecase.b bVar5 = (in.swiggy.android.compose.screen.host.usecase.b) this.a2.getF87262a();
        bVar5.getClass();
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.cta.model.a) {
            in.swiggy.android.tejas.feature.restaurant.model.a aVarA = ((in.swiggy.android.tejas.feature.listing.cta.model.a) listingCardEntity).a();
            kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
            String strD2 = aVarA.d();
            String strC = aVarA.c();
            if (strC == null || strC.length() == 0) {
                strC = null;
            }
            in.swiggy.android.searchutils.analytics.c cVar2 = new in.swiggy.android.searchutils.analytics.c(strD2, strC);
            try {
                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                rVar2.getClass();
                strD = rVar2.d(in.swiggy.android.searchutils.analytics.c.Companion.serializer(), cVar2);
            } catch (Throwable th) {
                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while encoding : ", th.getMessage())));
                strD = null;
            }
            bVar5.f35743i = strD != null ? strD : "";
            boolean z9 = aVarA.a() != CtaBehaviourType.CTA_BEHAVIOUR_ON_SCROLL;
            kotlinx.coroutines.flow.q0 q0Var6 = bVar5.f35741g;
            in.swiggy.android.compose.screen.host.usecase.a aVar2 = new in.swiggy.android.compose.screen.host.usecase.a(aVarA, z9);
            q0Var6.getClass();
            q0Var6.l(null, aVar2);
            if (z9) {
                bVar5.a(aVarA);
            }
        }
    }

    public final void e4(String str, boolean z) throws JSONException {
        i3 i3Var = this.n;
        String str2 = i3Var.f35035e;
        String str3 = str2 == null ? "" : str2;
        JSONObject jSONObject = new JSONObject();
        String str4 = i3Var.f35033c;
        jSONObject.put("entry_shown", str4 != null ? str4 : "");
        in.swiggy.android.analytics.gtm.c cVarF = this.f35092i.f(9999, this.U, str, str3, androidx.appcompat.widget.a1.o(jSONObject, jSONObject, "collection_id", str3));
        in.swiggy.android.analytics.interfaces.a aVar = this.f35092i;
        if (z) {
            aVar.a(cVarF);
        } else {
            aVar.d(cVarF);
        }
    }

    public final void f4() {
        boolean z;
        if (Intrinsics.e(this.n.D, "GIFTING")) {
            if (this.o2 != null) {
                this.o2 = null;
                J3(null);
                return;
            }
            return;
        }
        in.swiggy.android.widget.list.paging.c0 c0Var = this.f35956a;
        kotlinx.collections.immutable.b bVar = (kotlinx.collections.immutable.b) c0Var.A.f87960a.getValue();
        if (this.m2 >= 0) {
            z = true;
        } else {
            if (bVar == null || !bVar.isEmpty()) {
                Iterator<E> it = bVar.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((in.swiggy.android.widget.compose.kit.h0) it.next()).f69889a.getValue() instanceof in.swiggy.android.widget.discovery.facets.compose.kit.l) {
                            z = true;
                        }
                    }
                }
            }
            z = false;
        }
        int i2 = this.n2;
        boolean z2 = kc.u(bVar) >= 0;
        boolean zD = c0Var.f74653j.d();
        if (!z || i2 != 0 || z2 || zD) {
            if (this.o2 != null) {
                this.o2 = null;
                J3(null);
                return;
            }
            return;
        }
        if (this.o2 == null) {
            int i3 = in.swiggy.android.foodcommons.d.sort_facets_no_results;
            int i4 = in.swiggy.android.compose.landing.collection.c.collection_facet_no_results_title;
            in.swiggy.android.mvvm.services.k kVar = this.q;
            this.o2 = new in.swiggy.android.widget.compose.kit.h0(kotlinx.coroutines.flow.i.d(kotlinx.coroutines.flow.i.a(new y(i3, kVar.getString(i4), kVar.getString(in.swiggy.android.compose.landing.collection.c.collection_facet_no_results_description)))), null, null, null, null, "collection-facet-no-results", false, null, null, null, null, null, null, null, null, null, 65502);
        }
        J3(this.o2);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0022  */
    public final void g4(q0 q0Var) {
        i3 i3Var = this.n;
        boolean z = false;
        boolean z2 = i3Var.f35043m == ThemeColorMode.GourmetDark;
        boolean z3 = i3Var.u;
        boolean z4 = this.A2;
        boolean z5 = q0Var.f35430g;
        boolean z6 = q0Var.f35428e;
        if (z3) {
            if (z2) {
                z = true;
            } else if (!z4) {
                if (z5) {
                    z = z6;
                } else {
                    z = true;
                }
            }
        }
        com.airbnb.lottie.compose.a.B(z, this.I2, null);
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final void h3() {
        R3();
        Boolean bool = Boolean.FALSE;
        ((androidx.compose.runtime.w2) this.e2).setValue(bool);
        kotlinx.coroutines.flow.q0 q0Var = this.f2;
        q0Var.getClass();
        q0Var.l(null, bool);
        kotlinx.coroutines.flow.q0 q0Var2 = this.h2;
        q0Var2.getClass();
        q0Var2.l(null, bool);
        this.D.f76522f.k(null);
        this.v.a();
        this.w.a();
        ((in.swiggy.android.compose.screen.host.usecase.c) this.Z1.getF87262a()).f35754k.k(null);
        ((in.swiggy.android.compose.screen.host.usecase.b) this.a2.getF87262a()).f35741g.k(null);
    }

    public final void h4(q0 q0Var) {
        kotlinx.coroutines.flow.q0 q0Var2 = this.G2;
        q0Var2.getClass();
        q0Var2.l(null, q0Var);
        g4(q0Var);
    }

    @Override // in.swiggy.android.compose.screen.host.yh, androidx.lifecycle.ViewModel
    public final void onCleared() {
        z5 z5Var = this.W;
        z5Var.f35962a.t();
        kotlinx.coroutines.flow.q0 q0Var = z5Var.f35964d;
        in.swiggy.matchhours.ui.compose.i iVar = new in.swiggy.matchhours.ui.compose.i();
        q0Var.getClass();
        q0Var.l(null, iVar);
        androidx.profileinstaller.a aVar = this.A0;
        kotlinx.coroutines.u1 u1Var = (kotlinx.coroutines.u1) aVar.f11316i;
        if (u1Var != null) {
            u1Var.e(null);
        }
        kotlinx.coroutines.u1 u1Var2 = (kotlinx.coroutines.u1) aVar.f11317j;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        aVar.f11310c = false;
        kotlinx.coroutines.flow.q0 q0Var2 = (kotlinx.coroutines.flow.q0) aVar.f11314g;
        s5 s5Var = new s5();
        q0Var2.getClass();
        q0Var2.l(null, s5Var);
        this.E2.e();
        m5 m5Var = this.E;
        LinkedHashSet linkedHashSet = m5Var.f35239m;
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((ICartService) it.next()).removeOnCartChangedListener(m5Var);
        }
        linkedHashSet.clear();
        m5Var.f35238l.e();
        m5Var.e();
        in.swiggy.android.feature.collection.compose.f fVar = (in.swiggy.android.feature.collection.compose.f) this.x;
        fVar.f48028c = false;
        fVar.f48029d = false;
        fVar.f48027a.f62804e = false;
        fVar.b.e();
        in.swiggy.android.floatingcta.g gVarP3 = P3();
        if (gVarP3 != null) {
            gVarP3.f50732d.a();
        }
        if (this.N2) {
            if (this.b3) {
                Object obj = this.L.get();
                in.swiggy.android.mvvm.services.g gVar = obj instanceof in.swiggy.android.mvvm.services.g ? (in.swiggy.android.mvvm.services.g) obj : null;
                if (gVar != null) {
                    gVar.f57937m = null;
                    gVar.n = null;
                }
                this.b3 = false;
            }
            this.j3 = null;
            in.swiggy.android.floatingcta.g gVarP4 = P3();
            if (gVarP4 != null) {
                gVarP4.f50732d.a();
            }
            O3().m();
        }
        in.swiggy.android.widget.grid.compose.factory.a aVar2 = this.f35087d;
        ConsumerSingleObserver consumerSingleObserver = aVar2.n;
        if (consumerSingleObserver != null) {
            DisposableHelper.dispose(consumerSingleObserver);
        }
        aVar2.n = null;
        ((HashSet) aVar2.f71575a.b).remove(aVar2);
        od odVar = aVar2.f71585l;
        if (odVar != null) {
            ((in.swiggy.android.widget.list.paging.c0) odVar.b).y = null;
        }
        if (odVar != null) {
            ((in.swiggy.android.widget.list.paging.c0) odVar.b).d();
        }
        aVar2.f71585l = null;
        aVar2.f71584k = null;
        aVar2.f71586m = null;
        aVar2.f71583j.clear();
        super.onCleared();
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final boolean u1() {
        return this.n.E;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x028f  */
    /* JADX WARN: Code duplicated, block: B:161:0x0324  */
    /* JADX WARN: Code duplicated, block: B:189:0x0378  */
    /* JADX WARN: Code duplicated, block: B:191:0x0382  */
    /* JADX WARN: Code duplicated, block: B:195:0x038d A[PHI: r6
  0x038d: PHI (r6v6 java.lang.String) = (r6v4 java.lang.String), (r6v4 java.lang.String), (r6v12 java.lang.String) binds: [B:190:0x0380, B:192:0x0388, B:188:0x0375] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:380:0x07bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:381:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:78:0x014f  */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v4, types: [kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    @Override // in.swiggy.android.widget.list.paging.i0
    public final void y2(in.swiggy.android.tejas.feature.listing.l lVar, WidgetListLoadSource widgetListLoadSource) throws JSONException {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        String str2;
        WidgetListLoadSource widgetListLoadSource2;
        String str3;
        int i2;
        ?? r9;
        String str4;
        String str5;
        in.swiggy.android.tejas.feature.home.model.g gVar;
        in.swiggy.android.tejas.feature.home.model.g gVar2;
        in.swiggy.android.floatingcta.g gVarP3;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b bVar;
        String strB;
        boolean z4;
        List listB;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.c cVarA;
        List listA;
        HomeConfig homeConfig;
        Object next;
        widgetListLoadSource.getClass();
        if (this.t3) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new ComposeCollectionViewModel$retryPendingFoldRefresh$1(this, null), 3);
        }
        Integer numC = lVar.c();
        androidx.browser.customtabs.d dVar = this.P;
        dVar.getClass();
        if (widgetListLoadSource != WidgetListLoadSource.LoadMore) {
            kotlinx.coroutines.u1 u1Var = (kotlinx.coroutines.u1) dVar.f898e;
            if (u1Var != null) {
                u1Var.e(null);
            }
            kotlinx.coroutines.u1 u1Var2 = (kotlinx.coroutines.u1) dVar.f899f;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            dVar.b = false;
            dVar.f898e = kotlinx.coroutines.n.w((kotlinx.coroutines.d0) dVar.f896c, null, null, new CollectionCacheExpiryRefreshController$onListingSucceeded$1(numC, dVar, null), 3);
        }
        boolean z5 = this.V;
        boolean z6 = this.N2;
        this.V = coil3.network.g.T(lVar, z5, z6);
        this.u2 = lVar.h();
        boolean z7 = this.s3;
        i3 i3Var = this.n;
        if (!z7) {
            this.s3 = true;
            List listF = lVar.f();
            if (listF != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listF) {
                    if (obj instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.b) {
                        arrayList.add(obj);
                    }
                }
                in.swiggy.android.tejas.feature.home.model.pageconfig.b bVar2 = (in.swiggy.android.tejas.feature.home.model.pageconfig.b) CollectionsKt.firstOrNull(arrayList);
                if (bVar2 != null) {
                    String strE = bVar2.getLottieUrl();
                    String strC = bVar2.getCtaAssetId();
                    String strB2 = bVar2.getBackgroundColor();
                    h0 h0Var = new h0(strE, strC, strB2);
                    if ((!StringsKt.T(strE) || !StringsKt.T(strC) || !StringsKt.T(strB2)) && !StringsKt.T(strE)) {
                        String str6 = i3Var.f35035e;
                        if (str6 == null) {
                            str6 = "";
                        }
                        int iD = bVar2.getFtueMaxFrequency();
                        if (iD <= 0) {
                            kotlinx.coroutines.flow.q0 q0Var = this.q3;
                            q0Var.getClass();
                            q0Var.l(null, h0Var);
                        } else if (Integer.valueOf(this.p.getInt("ftue_".concat(str6), 0)).intValue() < iD) {
                            kotlinx.coroutines.flow.q0 q0Var2 = this.q3;
                            q0Var2.getClass();
                            q0Var2.l(null, h0Var);
                        }
                    }
                }
            }
        }
        if (this.F2) {
            z = true;
        } else {
            List listI = lVar.i();
            if (!(listI instanceof Collection) || !listI.isEmpty()) {
                Iterator it = listI.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
                        if ((listingCardEntity instanceof MenuItemEntity) || (listingCardEntity instanceof RIGEntity)) {
                            z = true;
                        }
                    }
                }
            }
            z = false;
        }
        this.F2 = z;
        boolean z8 = i3Var.f35038h;
        boolean z9 = i3Var.f35040j;
        String str7 = i3Var.f35035e;
        boolean z10 = i3Var.f35039i;
        String str8 = i3Var.y;
        String str9 = i3Var.f35034d;
        String str10 = i3Var.D;
        if (!z8 ? i3Var.s || Intrinsics.e(str10, "GIFTING") || !i3Var.E : !(z || Intrinsics.e(str10, "POP_ITEM_COLLECTION_LANDING"))) {
            z2 = false;
        } else if (z6) {
            z2 = false;
        } else {
            z2 = true;
        }
        m5 m5Var = this.E;
        m5Var.q = z2;
        m5Var.f();
        in.swiggy.android.compose.mrocart.x xVar = this.F;
        xVar.r = z2;
        if (!xVar.b()) {
            xVar.o = false;
            xVar.p = false;
            xVar.q = false;
            xVar.n = false;
        }
        if (!xVar.q) {
            xVar.m(xVar.y, false);
            xVar.u();
        }
        WidgetListLoadSource widgetListLoadSource3 = WidgetListLoadSource.LoadMore;
        int i3 = 2;
        String str11 = this.U;
        if (widgetListLoadSource == widgetListLoadSource3 || !lVar.e()) {
            str = str7;
            z3 = z10;
            str2 = str8;
            widgetListLoadSource2 = widgetListLoadSource3;
            str3 = str11;
        } else {
            List listF2 = lVar.f();
            w0 w0Var = new w0(this, i3);
            widgetListLoadSource2 = widgetListLoadSource3;
            z3 = z10;
            str2 = str8;
            str = str7;
            ComposeCollectionViewModel$onLoadSucceeded$bannerState$2 composeCollectionViewModel$onLoadSucceeded$bannerState$2 = new ComposeCollectionViewModel$onLoadSucceeded$bannerState$2(0, this, j1.class, "isMroCartSession", "isMroCartSession()Z", 0);
            HashMap mapQ3 = Q3();
            str11.getClass();
            str3 = str11;
            in.swiggy.android.feature.landing.croutonbanner.c cVarA2 = this.f35086c.a(listF2, w0Var, new in.swiggy.android.feature.landing.croutonbanner.a(str3, composeCollectionViewModel$onLoadSucceeded$bannerState$2, mapQ3));
            xVar.q(new in.swiggy.android.compose.mrocart.a(cVarA2.f49260a, cVarA2.b));
        }
        boolean z11 = this.x2;
        kotlinx.coroutines.flow.q0 q0Var3 = this.G2;
        if (!z11 && widgetListLoadSource != widgetListLoadSource2 && widgetListLoadSource != WidgetListLoadSource.Filter) {
            boolean z12 = this.z2;
            this.v2 = null;
            this.w2 = "";
            h4(q0.a((q0) q0Var3.getValue(), null, null, Intrinsics.e(i3Var.f35041k, "MEAL_COLLECTION"), false, false, z12, false, false, false, 3));
        }
        List listF3 = lVar.f();
        z5 z5Var = this.W;
        in.swiggy.matchhours.viewmodel.b bVar3 = z5Var.f35962a;
        if (widgetListLoadSource != widgetListLoadSource2) {
            if (bVar3.q(listF3)) {
                bVar3.n();
                z5Var.b();
            } else {
                bVar3.f(listF3, false);
                bVar3.k();
            }
        }
        List listF4 = lVar.f();
        androidx.profileinstaller.a aVar = this.A0;
        aVar.getClass();
        if (widgetListLoadSource != widgetListLoadSource2) {
            kotlinx.coroutines.u1 u1Var3 = (kotlinx.coroutines.u1) aVar.f11316i;
            if (u1Var3 != null) {
                u1Var3.e(null);
            }
            kotlinx.coroutines.u1 u1Var4 = (kotlinx.coroutines.u1) aVar.f11317j;
            if (u1Var4 != null) {
                u1Var4.e(null);
            }
            aVar.f11310c = false;
            kotlinx.coroutines.flow.q0 q0Var4 = (kotlinx.coroutines.flow.q0) aVar.f11314g;
            s5 s5Var = new s5();
            q0Var4.getClass();
            q0Var4.l(null, s5Var);
            if (listF4 != null) {
                Iterator it2 = listF4.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!(((HomeConfig) next) instanceof ContextualTrigger));
                homeConfig = (HomeConfig) next;
            } else {
                homeConfig = null;
            }
            ContextualTrigger contextualTrigger = homeConfig instanceof ContextualTrigger ? (ContextualTrigger) homeConfig : null;
            if (contextualTrigger == null) {
                i2 = 3;
                r9 = 0;
            } else {
                kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) aVar.f11311d;
                r9 = 0;
                LandingCollectionContextualTriggerCoordinator$onListingResponse$1 landingCollectionContextualTriggerCoordinator$onListingResponse$1 = new LandingCollectionContextualTriggerCoordinator$onListingResponse$1(aVar, contextualTrigger, null);
                i2 = 3;
                aVar.f11316i = kotlinx.coroutines.n.w(d0Var, null, null, landingCollectionContextualTriggerCoordinator$onListingResponse$1, 3);
            }
        } else {
            i2 = 3;
            r9 = 0;
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r9, r9, new ComposeCollectionViewModel$onLoadSucceeded$2(this, lVar, widgetListLoadSource, r9), i2);
        if (widgetListLoadSource == WidgetListLoadSource.LoadMore || widgetListLoadSource == WidgetListLoadSource.Filter) {
            str4 = str2;
        } else {
            List listF5 = lVar.f();
            if (listF5 != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listF5) {
                    if (obj2 instanceof in.swiggy.android.tejas.feature.home.transformers.g) {
                        arrayList2.add(obj2);
                    }
                }
                in.swiggy.android.tejas.feature.home.transformers.g gVar3 = (in.swiggy.android.tejas.feature.home.transformers.g) CollectionsKt.firstOrNull(arrayList2);
                if (gVar3 == null || (listB = gVar3.b()) == null) {
                    bVar = null;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : listB) {
                        if (obj3 instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a) {
                            arrayList3.add(obj3);
                        }
                    }
                    in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a aVar2 = (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a) CollectionsKt.firstOrNull(arrayList3);
                    if (aVar2 == null || (cVarA = aVar2.a()) == null || (listA = cVarA.a()) == null) {
                        bVar = null;
                    } else {
                        bVar = (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b) CollectionsKt.firstOrNull(listA);
                    }
                }
            } else {
                bVar = null;
            }
            in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVarF = bVar != null ? bVar.f() : null;
            in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a aVar3 = bVarF instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a ? (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a) bVarF : null;
            if (aVar3 == null || (strB = aVar3.b()) == null || StringsKt.T(strB)) {
                strB = null;
            }
            if (Intrinsics.e(str9, "ITEM_COLLECTION")) {
                List listI2 = lVar.i();
                if ((listI2 instanceof Collection) && listI2.isEmpty()) {
                    str4 = str2;
                    if (!Intrinsics.e(str4, "layout_VALUE_MEALS_ITEM_ADD")) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                } else {
                    Iterator it3 = listI2.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            str4 = str2;
                            if (!Intrinsics.e(str4, "layout_VALUE_MEALS_ITEM_ADD") && !Intrinsics.e(str4, "layout_VALUE_MEALS_RESTAURANT_MENU")) {
                                z4 = false;
                            }
                        } else if (((ListingCardEntity) it3.next()) instanceof RIGEntity) {
                            str4 = str2;
                        }
                        z4 = true;
                    }
                }
            } else {
                str4 = str2;
                if (!Intrinsics.e(str4, "layout_VALUE_MEALS_ITEM_ADD")) {
                    z4 = true;
                } else {
                    z4 = true;
                }
            }
            boolean z13 = strB == null && z4;
            if (strB == null && ((strB = i3Var.w) == null || z4 || StringsKt.T(strB))) {
                strB = null;
            }
            o oVar = new o(z13, strB);
            kotlinx.coroutines.flow.q0 q0Var5 = this.q2;
            q0Var5.getClass();
            q0Var5.l(null, oVar);
            if (!this.x2 && bVar != null) {
                q0 q0Var6 = (q0) q0Var3.getValue();
                ThemeType themeTypeM = bVar.m();
                ThemeType themeType = ThemeType.THEME_TYPE_DARK;
                h4(q0.a(q0Var6, null, null, false, themeTypeM == themeType, false, false, false, false, bVar.m() == themeType, 247));
            }
        }
        in.swiggy.android.feature.collection.compose.f fVar = (in.swiggy.android.feature.collection.compose.f) this.x;
        in.swiggy.android.repositories.listing.d dVar2 = fVar.f48027a;
        if (fVar.f48028c && fVar.f48029d) {
            fVar.f48029d = false;
            dVar2.getClass();
            dVar2.f62803d = lVar;
            dVar2.f62801a.onNext(in.swiggy.android.repositories.listing.b.f62800a);
        }
        List listI3 = lVar.i();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : listI3) {
            if (obj4 instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                arrayList4.add(obj4);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            List listD = ((in.swiggy.android.tejas.feature.listing.facets.model.b) it4.next()).a().d();
            ArrayList arrayList6 = new ArrayList();
            for (Object obj5 : listD) {
                List<in.swiggy.android.tejas.feature.listing.facets.model.d> listE = ((in.swiggy.android.tejas.feature.listing.facets.model.e) obj5).e();
                if (!(listE instanceof Collection) || !listE.isEmpty()) {
                    for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar3 : listE) {
                        if (dVar3.a().getSelected() || dVar3.b()) {
                            arrayList6.add(obj5);
                            break;
                        }
                    }
                }
            }
            ArrayList arrayList7 = new ArrayList(kotlin.collections.b0.q(arrayList6, 10));
            Iterator it5 = arrayList6.iterator();
            while (it5.hasNext()) {
                arrayList7.add(((in.swiggy.android.tejas.feature.listing.facets.model.e) it5.next()).j());
            }
            kotlin.collections.f0.u(arrayList7, arrayList5);
        }
        List listE0 = CollectionsKt.E0(CollectionsKt.H0(arrayList5));
        u5 u5Var = this.u;
        u5Var.getClass();
        listE0.getClass();
        WidgetListLoadSource widgetListLoadSource4 = WidgetListLoadSource.LoadMore;
        if (widgetListLoadSource != widgetListLoadSource4 && !u5Var.f35690a) {
            u5Var.f35690a = true;
            in.swiggy.android.analytics.impl.a aVar4 = (in.swiggy.android.analytics.impl.a) u5Var.b;
            i3 i3Var2 = (i3) u5Var.f35692d;
            aVar4.n(i3Var2.f35035e, i3Var2.f35034d, CollectionsKt.b0(listE0, ",", null, null, null, 62), (com.google.android.play.core.integrity.d) u5Var.f35691c);
        }
        boolean z14 = this.C2;
        androidx.compose.runtime.h1 h1Var = this.e2;
        boolean z15 = !z14 && (widgetListLoadSource == WidgetListLoadSource.Initial || (widgetListLoadSource == WidgetListLoadSource.Retry && ((Boolean) ((androidx.compose.runtime.w2) h1Var).getValue()).booleanValue()));
        ((androidx.compose.runtime.w2) this.d2).setValue(n7.f35304a);
        in.swiggy.android.widget.list.paging.c0 c0Var = this.f35956a;
        boolean z16 = z3 && c0Var.f74653j.f74668d.size() == 0 && !c0Var.f74653j.d();
        kotlinx.coroutines.flow.q0 q0Var7 = this.f2;
        if (!z16 || ((Boolean) q0Var7.getValue()).booleanValue()) {
            str5 = "";
        } else {
            h4 h4Var = this.C;
            String str12 = h4Var.b;
            String str13 = h4Var.f34998c;
            String str14 = i3Var.r;
            str3.getClass();
            str14.getClass();
            in.swiggy.android.analytics.interfaces.a aVar5 = this.f35092i;
            aVar5.getClass();
            JSONObject jSONObjectPutOpt = new JSONObject().putOpt("error-title", str12).putOpt("error-description", str13).putOpt("error-type", "empty-response").putOpt("referrer", str14);
            jSONObjectPutOpt.getClass();
            aVar5.a(aVar5.s(str3, "impression-error-card", "-", 9999, in.swiggy.android.network.interceptors.v.q(jSONObjectPutOpt), null));
            boolean z17 = widgetListLoadSource != widgetListLoadSource4;
            in.swiggy.android.widget.list.paging.a0 a0Var = c0Var.f74653j.f74672h;
            String str15 = a0Var != null ? a0Var.f74639a : null;
            String str16 = str == null ? "" : str;
            in.swiggy.android.dagger.a7 a7Var = this.t;
            in.swiggy.koordinates.compass.core.b bVar4 = a7Var.f39326a;
            in.swiggy.android.analytics.newrelic.b bVar5 = a7Var.b;
            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar4).f85010f.getValue()).f84864a;
            str5 = "";
            HashMap mapE = kotlin.collections.p0.e(new Pair("paginated_request", Boolean.valueOf(z17)), new Pair("error_type", "server"), new Pair("error_message", "empty response"), new Pair(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, Double.valueOf(eVar.f85061a)), new Pair(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, Double.valueOf(eVar.b)), new Pair("collectionId", str16));
            if (str15 != null) {
                mapE.put("error_sub_message", str15);
            }
            bVar5.a("collection_listing_error", mapE);
        }
        com.airbnb.lottie.compose.a.B(z16, q0Var7, null);
        int size = c0Var.f74653j.f74668d.size();
        in.swiggy.android.widget.quick.item.compose.factory.h hVar = this.D;
        kotlinx.coroutines.flow.q0 q0Var8 = hVar.f76522f;
        in.swiggy.android.widget.compose.kit.h0 h0Var2 = (in.swiggy.android.widget.compose.kit.h0) hVar.f76521e.getF87262a();
        if (!Intrinsics.e(str4, CollectionType.QUICKS.getValue()) || size != 0) {
            h0Var2 = null;
        }
        q0Var8.k(h0Var2);
        kotlinx.coroutines.flow.q0 q0Var9 = this.h2;
        if (z9 == 0) {
            Boolean bool = Boolean.FALSE;
            q0Var9.getClass();
            gVar = null;
            q0Var9.l(null, bool);
        } else {
            gVar = null;
            com.airbnb.lottie.compose.a.B(kc.u((List) c0Var.A.f87960a.getValue()) < 0 && !c0Var.f74653j.d(), q0Var9, null);
        }
        f4();
        if (z3 || z9 || c0Var.f74653j.f74668d.size() != 0 || c0Var.f74653j.d()) {
            ((androidx.compose.runtime.w2) h1Var).setValue(Boolean.FALSE);
        } else {
            a4();
        }
        if (widgetListLoadSource != widgetListLoadSource4) {
            this.D2.clear();
        }
        if (z15) {
            this.C2 = true;
            in.swiggy.android.perfmetrics.b bVar6 = in.swiggy.android.perfmetrics.h.f62120a;
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(2, "compose-collection", kotlin.collections.p0.i(new Pair("collection_id", str == null ? str5 : str), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.COLLECTION_NAME, str9 == 0 ? str5 : str9))));
        }
        if (this.P2 && !((Boolean) ((androidx.compose.runtime.w2) h1Var).getValue()).booleanValue() && !((Boolean) this.g2.f87960a.getValue()).booleanValue() && !((Boolean) this.i2.f87960a.getValue()).booleanValue()) {
            this.P2 = false;
            in.swiggy.android.partialcart.i iVar = O3().f61694h;
            if (iVar.c() && !in.swiggy.android.partialcart.i.d(iVar.b())) {
                iVar.e();
            }
        }
        List listF6 = lVar.f();
        if (listF6 != null) {
            ArrayList arrayList8 = new ArrayList();
            for (Object obj6 : listF6) {
                if (obj6 instanceof in.swiggy.android.tejas.feature.home.model.g) {
                    arrayList8.add(obj6);
                }
            }
            gVar2 = (in.swiggy.android.tejas.feature.home.model.g) CollectionsKt.firstOrNull(arrayList8);
        } else {
            gVar2 = gVar;
        }
        boolean z18 = this.n3;
        if (z18 || gVar2 != null) {
            if (z18) {
                gVarP3 = P3();
                if (gVarP3 != null) {
                    if (gVar2 != null) {
                        gVarP3.c(gVar2);
                    }
                    gVarP3.z = true;
                    gVarP3.e();
                }
            } else {
                in.swiggy.android.floatingcta.g gVarP4 = P3();
                if (gVarP4 != null) {
                    this.n3 = true;
                    in.swiggy.android.floatingcta.kit.b bVar7 = (in.swiggy.android.floatingcta.kit.b) this.m3.getF87262a();
                    byte b = 0;
                    if (bVar7 != null) {
                        bVar7.a(0);
                    }
                    gVarP4.D = new y0(this, 8);
                    gVarP4.B = new v0(this, 1, b);
                    gVarP4.C = new y0(this, 9);
                    gVarP3 = P3();
                    if (gVarP3 != null) {
                        if (gVar2 != null) {
                            gVarP3.c(gVar2);
                        }
                        gVarP3.z = true;
                        gVarP3.e();
                    }
                }
            }
        }
        if (this.i3) {
            this.i3 = false;
            in.swiggy.android.foodcart.partialcart.e eVar2 = this.j3;
            if (eVar2 != null) {
                eVar2.m();
            }
        }
        if (widgetListLoadSource == WidgetListLoadSource.PullToRefresh) {
            ((in.swiggy.android.differentialapps.c) this.f35089f).getClass();
            this.f35088e.f69854a.a(new in.swiggy.android.widget.compose.kit.p1(in.swiggy.android.foodcommons.h.refresh_complete_sound));
        }
        this.R.b(widgetListLoadSource);
    }
}
