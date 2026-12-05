package in.swiggy.android.compose.screen.host;

import android.content.SharedPreferences;
import android.webkit.WebView;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFInAppEventType;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.presentation.food.v2.DishCollectionType;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.commonsui.view.storyView.model.BrandPageMediaType;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.lottieloader.ScreenName;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.header.model.FasterOutletBanner;
import in.swiggy.android.tejas.commons.feature.menu.pockethero.PocketHeroMenuHeaderPopUp;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.FastestOutletViewType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ExpectationNotifier;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.GroupUserType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantAvailability;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantBundle;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.feature.menu.filter.model.MenuFilterType;
import in.swiggy.android.tejas.feature.relevance.model.MenuToggleIdentifier;
import in.swiggy.android.widget.compose.kit.ItemFocusScrollBehavior;
import in.swiggy.android.widget.list.paging.WidgetListLoadSource;
import in.swiggy.grouporder.states.InteractionType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class pb extends ViewModel implements in.swiggy.android.widget.list.paging.i0 {
    public static final /* synthetic */ int D3 = 0;
    public final in.swiggy.android.dagger.m8 A;
    public kotlinx.coroutines.u1 A0;
    public final kotlinx.coroutines.flow.q0 A1;
    public final kotlinx.coroutines.flow.j0 A2;
    public in.swiggy.koordinates.core.e A3;
    public final in.swiggy.android.dagger.z7 B;
    public final kotlinx.coroutines.flow.d0 B2;
    public boolean B3;
    public final in.swiggy.android.analytics.impl.a C;
    public in.swiggy.android.tejas.h C0;
    public final kotlinx.coroutines.flow.q0 C1;
    public final kotlinx.coroutines.flow.j0 C2;
    public kotlinx.coroutines.u1 C3;
    public final in.swiggy.android.lottieloader.k D;
    public final kotlinx.coroutines.flow.d0 D2;
    public final in.swiggy.android.mvvm.services.k E;
    public final kotlinx.coroutines.flow.j0 E2;
    public final SharedPreferences F;
    public final kotlinx.coroutines.flow.d0 F2;
    public final in.swiggy.android.dagger.e8 G;
    public final od G2;
    public final androidx.browser.customtabs.d H;
    public final kotlinx.coroutines.flow.d0 H2;
    public final in.swiggy.android.dagger.p7 I;
    public final Lazy I2;
    public final in.swiggy.android.dagger.p8 J;
    public final kotlinx.coroutines.flow.e0 J2;
    public final in.swiggy.android.dagger.d9 K;
    public final kotlinx.coroutines.flow.e0 K2;
    public final in.swiggy.android.dagger.q7 L;
    public final kotlinx.coroutines.flow.e0 L2;
    public boolean M;
    public int M2;
    public String N;
    public String N2;
    public final kotlinx.coroutines.flow.j0 O;
    public boolean O2;
    public final kotlinx.coroutines.flow.d0 P;
    public boolean P2;
    public final kotlinx.coroutines.flow.q0 Q;
    public boolean Q2;
    public final kotlinx.coroutines.flow.e0 R;
    public final ArrayList R2;
    public final kotlinx.coroutines.flow.j0 S;
    public final ArrayList S2;
    public final kotlinx.coroutines.flow.d0 T;
    public final kotlinx.coroutines.flow.e0 T1;
    public final ConcurrentHashMap T2;
    public final androidx.compose.runtime.h1 U;
    public kotlinx.coroutines.u1 U1;
    public final LinkedHashMap U2;
    public final androidx.compose.runtime.g1 V;
    public final LinkedHashMap V1;
    public final LinkedHashMap V2;
    public final aa W;
    public final LinkedHashMap W1;
    public boolean W2;
    public final td X;
    public final kotlinx.coroutines.flow.e0 X1;
    public final androidx.camera.view.c X2;
    public final kotlinx.coroutines.flow.e0 Y;
    public final kotlinx.coroutines.flow.e0 Y1;
    public kotlinx.coroutines.u1 Y2;
    public final jd Z;
    public final androidx.compose.runtime.h1 Z1;
    public String Z2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuRoute f35370a;
    public final androidx.compose.runtime.h1 a2;
    public String a3;
    public final pd b;
    public final androidx.compose.runtime.h1 b2;
    public kotlinx.coroutines.u1 b3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.b2 f35371c;
    public final kotlinx.coroutines.flow.e0 c0;
    public xb c1;
    public final androidx.compose.runtime.h1 c2;
    public in.swiggy.localsearch.text.d c3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final jf f35372d;
    public final androidx.compose.runtime.h1 d2;
    public long d3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v5 f35373e;
    public boolean e1;
    public final androidx.compose.runtime.h1 e2;
    public kotlinx.coroutines.u1 e3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t9 f35374f;
    public final kotlinx.coroutines.flow.q0 f2;
    public kotlinx.coroutines.u1 f3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dagger.v7 f35375g;
    public boolean g1;
    public final kotlinx.coroutines.flow.e0 g2;
    public kotlinx.coroutines.u1 g3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.menucommons.datamodel.h1 f35376h;
    public final String h2;
    public kotlinx.coroutines.u1 h3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.swiggydirect.usecase.a f35377i;
    public final kotlinx.coroutines.flow.q0 i2;
    public boolean i3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IFeatureFlags f35378j;
    public final kotlinx.coroutines.flow.e0 j2;
    public boolean j3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f35379k;
    public final kotlinx.coroutines.flow.q0 k2;
    public boolean k3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f35380l;
    public final kotlinx.coroutines.flow.e0 l2;
    public boolean l3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ICartServiceProvider f35381m;
    public final kotlinx.coroutines.flow.e0 m2;
    public String m3;
    public final in.swiggy.koordinates.compass.core.b n;
    public final kotlinx.coroutines.flow.q0 n2;
    public Map n3;
    public final in.swiggy.android.cappingsdk.b o;
    public final kotlinx.coroutines.flow.e0 o2;
    public boolean o3;
    public final in.swiggy.android.analytics.interfaces.a p;
    public Set p0;
    public final kotlinx.coroutines.flow.q0 p1;
    public final kotlinx.coroutines.flow.q0 p2;
    public boolean p3;
    public final in.swiggy.android.dagger.f9 q;
    public final kotlinx.coroutines.flow.e0 q2;
    public String q3;
    public final in.swiggy.android.widget.menu.cross.sell.compose.factory.d r;
    public final kotlinx.coroutines.flow.q0 r2;
    public MenuSearchInputSource r3;
    public final in.swiggy.android.widget.menu.cross.sell.compose.factory.d s;
    public final kotlinx.coroutines.flow.e0 s2;
    public String s3;
    public final in.swiggy.android.repositories.saveablecontexts.d t;
    public final kotlinx.coroutines.flow.e0 t2;
    public final boolean t3;
    public final in.swiggy.android.repositories.interfaces.a u;
    public final kotlinx.coroutines.flow.q0 u2;
    public final Lazy u3;
    public final q8 v;
    public final kotlinx.coroutines.flow.e0 v2;
    public final Lazy v3;
    public final in.swiggy.android.dish.impl.c w;
    public final kotlinx.coroutines.flow.q0 w2;
    public final Lazy w3;
    public final in.swiggy.android.mxn.feature.menu.a x;
    public final kotlinx.coroutines.flow.e0 x1;
    public final kotlinx.coroutines.flow.e0 x2;
    public final Lazy x3;
    public final tb y;
    public final in.swiggy.android.widget.list.paging.c0 y1;
    public final kotlinx.coroutines.flow.j0 y2;
    public final Lazy y3;
    public final oc z;
    public final kotlinx.coroutines.flow.d0 z2;
    public final Lazy z3;

    /* JADX WARN: Code duplicated, block: B:82:0x0720  */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28, types: [kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30, types: [kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    public pb(MenuRoute menuRoute, pd pdVar, Set set, in.swiggy.android.widget.compose.kit.b2 b2Var, jf jfVar, v5 v5Var, t9 t9Var, in.swiggy.android.dagger.v7 v7Var, in.swiggy.android.menucommons.datamodel.h1 h1Var, in.swiggy.android.tejas.feature.menu.swiggydirect.usecase.a aVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.a aVar2, in.swiggy.android.repositories.interfaces.b bVar, ICartServiceProvider iCartServiceProvider, in.swiggy.koordinates.compass.core.b bVar2, in.swiggy.android.cappingsdk.b bVar3, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.dagger.f9 f9Var, in.swiggy.android.widget.menu.cross.sell.compose.factory.d dVar, in.swiggy.android.widget.menu.cross.sell.compose.factory.d dVar2, in.swiggy.android.repositories.saveablecontexts.d dVar3, in.swiggy.android.repositories.interfaces.a aVar4, q8 q8Var, in.swiggy.android.dish.impl.c cVar, in.swiggy.android.mxn.feature.menu.a aVar5, tb tbVar, oc ocVar, in.swiggy.android.dagger.m8 m8Var, in.swiggy.android.dagger.z7 z7Var, in.swiggy.android.analytics.impl.a aVar6, in.swiggy.android.lottieloader.k kVar, in.swiggy.android.mvvm.services.k kVar2, SharedPreferences sharedPreferences, in.swiggy.android.dagger.e8 e8Var, androidx.browser.customtabs.d dVar4, in.swiggy.android.dagger.p7 p7Var, in.swiggy.android.dagger.p8 p8Var, in.swiggy.android.dagger.d9 d9Var, in.swiggy.android.dagger.q7 q7Var, ud udVar) {
        String str;
        String str2;
        List listC;
        ?? r10;
        ?? r11;
        String str3;
        String str4;
        menuRoute.getClass();
        set.getClass();
        b2Var.getClass();
        v7Var.getClass();
        h1Var.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        aVar2.getClass();
        bVar.getClass();
        iCartServiceProvider.getClass();
        bVar2.getClass();
        bVar3.getClass();
        aVar3.getClass();
        f9Var.getClass();
        dVar.getClass();
        dVar2.getClass();
        dVar3.getClass();
        aVar4.getClass();
        cVar.getClass();
        aVar5.getClass();
        m8Var.getClass();
        z7Var.getClass();
        aVar6.getClass();
        kVar.getClass();
        kVar2.getClass();
        sharedPreferences.getClass();
        e8Var.getClass();
        p7Var.getClass();
        p8Var.getClass();
        d9Var.getClass();
        q7Var.getClass();
        this.f35370a = menuRoute;
        this.b = pdVar;
        this.f35371c = b2Var;
        this.f35372d = jfVar;
        this.f35373e = v5Var;
        this.f35374f = t9Var;
        this.f35375g = v7Var;
        this.f35376h = h1Var;
        this.f35377i = aVar;
        this.f35378j = iFeatureFlags;
        this.f35379k = aVar2;
        this.f35380l = bVar;
        this.f35381m = iCartServiceProvider;
        this.n = bVar2;
        this.o = bVar3;
        this.p = aVar3;
        this.q = f9Var;
        this.r = dVar;
        this.s = dVar2;
        this.t = dVar3;
        this.u = aVar4;
        this.v = q8Var;
        this.w = cVar;
        this.x = aVar5;
        this.y = tbVar;
        this.z = ocVar;
        this.A = m8Var;
        this.B = z7Var;
        this.C = aVar6;
        this.D = kVar;
        this.E = kVar2;
        this.F = sharedPreferences;
        this.G = e8Var;
        this.H = dVar4;
        this.I = p7Var;
        this.J = p8Var;
        this.K = d9Var;
        this.L = q7Var;
        kotlinx.coroutines.flow.j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 16, null, 5);
        this.O = j0VarB;
        this.P = kotlinx.coroutines.flow.i.c(j0VarB);
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(null);
        this.Q = q0VarA;
        this.R = kotlinx.coroutines.flow.i.d(q0VarA);
        kotlinx.coroutines.flow.j0 j0VarB2 = kotlinx.coroutines.flow.k.b(0, 4, null, 5);
        this.S = j0VarB2;
        this.T = kotlinx.coroutines.flow.i.c(j0VarB2);
        Boolean bool = Boolean.FALSE;
        this.U = androidx.compose.runtime.t.p(bool);
        this.V = androidx.compose.runtime.j.p(0);
        aa aaVar = new aa(ViewModelKt.getViewModelScope(this), this.f35380l, sharedPreferences, kVar2, this.p, new MenuComposeViewModel$closingTimerController$1(0, this, pb.class, "retryFirstPage", "retryFirstPage()V", 0));
        this.W = aaVar;
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        viewModelScope.getClass();
        dagger.a aVar7 = (dagger.a) udVar.f35722a;
        Object obj = ((dagger.a) udVar.b).get();
        obj.getClass();
        dagger.a aVar8 = (dagger.a) udVar.f35723c;
        IFeatureFlags iFeatureFlags2 = (IFeatureFlags) udVar.f35725e;
        in.swiggy.android.commons.utils.contextservice.c cVar2 = (in.swiggy.android.commons.utils.contextservice.c) udVar.f35726f;
        in.swiggy.android.mvvm.services.k kVar3 = (in.swiggy.android.mvvm.services.k) udVar.f35727g;
        in.swiggy.android.listingkit.interfaces.k kVar4 = (in.swiggy.android.listingkit.interfaces.k) udVar.f35728h;
        a8 a8Var = new a8(27);
        eg egVar = new eg(udVar, 17);
        Object obj2 = ((dagger.a) udVar.f35724d).get();
        obj2.getClass();
        this.X = new td(new in.swiggy.matchhours.viewmodel.b(viewModelScope, "menu", aVar7, (in.swiggy.matchhours.state.c) obj, aVar8, iFeatureFlags2, cVar2, kVar3, kVar4, a8Var, egVar, (in.swiggy.matchhours.utils.c) obj2, (in.swiggy.android.cappingsdk.b) udVar.f35729i, new eg(aaVar, 18), 8192), aaVar, (in.swiggy.android.commons.utils.contextservice.c) udVar.f35726f, (in.swiggy.android.commonsui.utils.dls.j) udVar.f35730j, new i2(udVar, 7));
        this.Y = aaVar.f34641j;
        jd jdVar = new jd(this.f35370a);
        this.Z = jdVar;
        this.c0 = jdVar.f35128e;
        kotlinx.coroutines.flow.q0 q0VarA2 = kotlinx.coroutines.flow.i.a(new yb(false, false));
        this.p1 = q0VarA2;
        this.x1 = kotlinx.coroutines.flow.i.d(q0VarA2);
        in.swiggy.android.widget.list.paging.c0 c0Var = new in.swiggy.android.widget.list.paging.c0(ViewModelKt.getViewModelScope(this), new ob(this), set, null, null, null, this, new in.swiggy.android.widget.list.paging.d0(null, 0, false, null, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU), null, null, null, 3896);
        this.y1 = c0Var;
        kotlinx.coroutines.flow.q0 q0VarA3 = kotlinx.coroutines.flow.i.a(EmptySet.f87282a);
        this.A1 = q0VarA3;
        kotlinx.coroutines.flow.q0 q0VarA4 = kotlinx.coroutines.flow.i.a(bool);
        this.C1 = q0VarA4;
        this.T1 = kotlinx.coroutines.flow.i.d(q0VarA4);
        this.V1 = new LinkedHashMap();
        this.W1 = new LinkedHashMap();
        kotlinx.coroutines.flow.o oVarA = kotlinx.coroutines.flow.m.a(c0Var.A, this.r.p, q0VarA3, new MenuComposeViewModel$displaySlots$1(this, null));
        kotlinx.coroutines.d0 viewModelScope2 = ViewModelKt.getViewModelScope(this);
        kotlinx.coroutines.flow.n0 n0Var = kotlinx.coroutines.flow.l0.f88055a;
        kotlinx.collections.immutable.implementations.immutableList.g gVar = kotlinx.collections.immutable.implementations.immutableList.g.b;
        this.X1 = kotlinx.coroutines.flow.i.u(oVarA, viewModelScope2, n0Var, gVar);
        this.Y1 = this.r.n;
        Boolean bool2 = Boolean.TRUE;
        this.Z1 = androidx.compose.runtime.t.p(bool2);
        Object sdVar = rd.f35521a;
        this.a2 = androidx.compose.runtime.t.p(sdVar);
        this.b2 = androidx.compose.runtime.t.p(ga.f34975a);
        this.c2 = androidx.compose.runtime.t.p(null);
        this.d2 = androidx.compose.runtime.t.p(null);
        this.e2 = androidx.compose.runtime.t.p(0);
        String strI = s0.I(this.f35370a);
        MenuRoute menuRoute2 = this.f35370a;
        menuRoute2.getClass();
        kotlinx.coroutines.flow.q0 q0VarA5 = kotlinx.coroutines.flow.i.a(new bg(strI, "Search in ".concat(s0.I(menuRoute2)), false, false, false));
        this.f2 = q0VarA5;
        this.g2 = kotlinx.coroutines.flow.i.d(q0VarA5);
        String str5 = this.f35370a.f34504j;
        str5 = (str5 == null || !((str4 = this.f35370a.f34500f) == null || str4.length() == 0) || str5.length() <= 0) ? null : str5;
        this.h2 = str5;
        boolean z = str5 != null;
        String str6 = "";
        String str7 = str5 == null ? "" : str5;
        MenuRoute menuRoute3 = this.f35370a;
        menuRoute3.getClass();
        kotlinx.coroutines.flow.q0 q0VarA6 = kotlinx.coroutines.flow.i.a(new vf(z, str7, "Search in ".concat(s0.I(menuRoute3)), W3(), str5 != null, of.f35350a));
        this.i2 = q0VarA6;
        this.j2 = kotlinx.coroutines.flow.i.d(q0VarA6);
        kotlinx.coroutines.flow.q0 q0VarA7 = kotlinx.coroutines.flow.i.a(gVar);
        this.k2 = q0VarA7;
        this.l2 = kotlinx.coroutines.flow.i.u(new kotlinx.coroutines.flow.z((kotlinx.coroutines.flow.g) q0VarA7, (kotlinx.coroutines.flow.g) this.s.p, (kotlin.jvm.functions.c) new MenuComposeViewModel$searchResultSlots$1(this, null)), ViewModelKt.getViewModelScope(this), n0Var, gVar);
        this.m2 = this.s.n;
        int i2 = 15;
        kotlinx.coroutines.flow.q0 q0VarA8 = kotlinx.coroutines.flow.i.a(new ld(15, false, false, false));
        this.n2 = q0VarA8;
        this.o2 = kotlinx.coroutines.flow.i.d(q0VarA8);
        kotlinx.coroutines.flow.q0 q0VarA9 = kotlinx.coroutines.flow.i.a(bool);
        this.p2 = q0VarA9;
        this.q2 = kotlinx.coroutines.flow.i.d(q0VarA9);
        kotlinx.coroutines.flow.q0 q0VarA10 = kotlinx.coroutines.flow.i.a(new m8(63, null));
        this.r2 = q0VarA10;
        kotlinx.coroutines.flow.e0 e0VarD = kotlinx.coroutines.flow.i.d(q0VarA10);
        this.s2 = e0VarD;
        kotlinx.coroutines.flow.g gVarI = kotlinx.coroutines.flow.i.i(new h1(e0VarD, 4));
        kotlinx.coroutines.d0 viewModelScope3 = ViewModelKt.getViewModelScope(this);
        m8 m8Var2 = (m8) q0VarA10.getValue();
        m8Var2.getClass();
        this.t2 = kotlinx.coroutines.flow.i.u(gVarI, viewModelScope3, n0Var, new d8(m8Var2.f35245e, m8Var2.f35246f, !m8Var2.f35242a.isEmpty(), m8Var2.f35243c));
        String str8 = "MENU";
        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.f35379k).a())) {
            String value = this.f35378j.getValue("menu_fab_label");
            if (Intrinsics.e(value, "test_dishes")) {
                str8 = "DISHES";
            } else if (Intrinsics.e(value, "test_items")) {
                str8 = "ITEMS";
            }
        }
        EmptyList emptyList = EmptyList.f87280a;
        kotlinx.coroutines.flow.q0 q0VarA11 = kotlinx.coroutines.flow.i.a(new wb(false, false, str8, null, 0, 1.0f, false, emptyList));
        this.u2 = q0VarA11;
        this.v2 = kotlinx.coroutines.flow.i.d(q0VarA11);
        kotlinx.coroutines.flow.q0 q0VarA12 = kotlinx.coroutines.flow.i.a(emptyList);
        this.w2 = q0VarA12;
        this.x2 = kotlinx.coroutines.flow.i.d(q0VarA12);
        kotlinx.coroutines.flow.j0 j0VarB3 = kotlinx.coroutines.flow.k.b(0, 1, null, 5);
        this.y2 = j0VarB3;
        this.z2 = kotlinx.coroutines.flow.i.c(j0VarB3);
        kotlinx.coroutines.flow.j0 j0VarB4 = kotlinx.coroutines.flow.k.b(0, 1, null, 5);
        this.A2 = j0VarB4;
        this.B2 = kotlinx.coroutines.flow.i.c(j0VarB4);
        kotlinx.coroutines.flow.j0 j0VarB5 = kotlinx.coroutines.flow.k.b(0, 1, null, 5);
        this.C2 = j0VarB5;
        this.D2 = kotlinx.coroutines.flow.i.c(j0VarB5);
        kotlinx.coroutines.flow.j0 j0VarB6 = kotlinx.coroutines.flow.k.b(0, 1, null, 5);
        this.E2 = j0VarB6;
        this.F2 = kotlinx.coroutines.flow.i.c(j0VarB6);
        od odVar = new od();
        this.G2 = odVar;
        this.H2 = (kotlinx.coroutines.flow.d0) odVar.f35348a;
        this.I2 = LazyKt.lazy(new la(this, 8));
        this.J2 = this.v.f35459i;
        this.K2 = this.y.f35638f;
        this.L2 = this.z.n;
        this.R2 = new ArrayList();
        this.S2 = new ArrayList();
        this.T2 = new ConcurrentHashMap();
        this.U2 = new LinkedHashMap();
        this.V2 = new LinkedHashMap();
        this.X2 = new androidx.camera.view.c(set, false, kotlin.collections.p0.c(), (Function1) new in.swiggy.android.widget.grid.dish.first.compose.b0(25), BusinessLine.Food, ThemeCategories.THEME_DEFAULT);
        String strD = s0.D(this.f35370a);
        this.m3 = strD == null ? "" : strD;
        this.n3 = kotlin.collections.p0.c();
        this.q3 = s0.F();
        this.r3 = MenuSearchInputSource.Typed;
        this.s3 = this.f35370a.c1;
        String strD2 = s0.D(this.f35370a);
        this.t3 = ((strD2 != null && !StringsKt.T(strD2)) || (str = this.f35370a.f34497c) == null || StringsKt.T(str)) ? false : true;
        this.u3 = LazyKt.lazy(new la(this, 9));
        this.v3 = LazyKt.lazy(new la(this, 10));
        this.w3 = LazyKt.lazy(new la(this, 11));
        this.x3 = LazyKt.lazy(new la(this, 12));
        this.y3 = LazyKt.lazy(new la(this, 13));
        this.z3 = LazyKt.lazy(new la(this, 14));
        this.A3 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.n).f85010f.getValue()).f84864a;
        in.swiggy.android.dagger.q7 q7Var2 = this.L;
        String str9 = this.f35370a.u;
        IFeatureFlags iFeatureFlags3 = q7Var2.f40203a;
        MenuRoute menuRoute4 = q7Var2.b;
        if (com.facebook.appevents.j.O(iFeatureFlags3.getValue("enable_cinepolis_additional_context_in_cart"), false)) {
            String strD3 = s0.D(menuRoute4);
            String strD4 = com.bumptech.glide.f.D(str9);
            String strD5 = com.bumptech.glide.f.D(strD3);
            if (strD4 != null && strD5 != null) {
                com.bumptech.glide.f.f15026i = new in.swiggy.android.foodcartcommons.services.deeplinkctx.a(strD5, strD4);
            }
        }
        in.swiggy.android.dagger.p7 p7Var2 = this.I;
        SharedPreferences sharedPreferences2 = p7Var2.b;
        if (p7Var2.f40143a.R) {
            in.swiggy.android.seo.a aVar9 = new in.swiggy.android.seo.a(sharedPreferences2.getString("app_launch_url", "-"), sharedPreferences2.getString("app_launch_referrer", "-"), false);
            SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
            editorEdit.remove("app_launch_source");
            editorEdit.remove("app_launch_referrer");
            editorEdit.remove("app_launch_url");
            editorEdit.apply();
            if (aVar9.f64248h) {
                in.swiggy.android.analytics.interfaces.a aVar10 = p7Var2.f40144c;
                aVar10.e(aVar10.n(aVar9.f64247g, aVar9.f64246f, aVar9.f64242a, aVar9.b, aVar9.f64243c, aVar9.f64244d, aVar9.f64245e));
            }
        }
        in.swiggy.android.dagger.z7 z7Var2 = this.B;
        boolean z2 = this.f35370a.Q;
        z7Var2.getClass();
        if (z2) {
            com.facebook.appevents.f.b = true;
        }
        oc ocVar2 = this.z;
        kotlinx.coroutines.d0 viewModelScope4 = ViewModelKt.getViewModelScope(this);
        MenuComposeViewModel$1 menuComposeViewModel$1 = new MenuComposeViewModel$1(0, this, pb.class, "refreshForGroupOrder", "refreshForGroupOrder()V", 0);
        ocVar2.getClass();
        viewModelScope4.getClass();
        ocVar2.o = viewModelScope4;
        ocVar2.p = menuComposeViewModel$1;
        pd pdVar2 = this.b;
        MenuComposeViewModel$2 menuComposeViewModel$2 = new MenuComposeViewModel$2(1, this.z, oc.class, "groupCartIdForListingRequest", "groupCartIdForListingRequest(Ljava/lang/String;)Ljava/lang/String;", 0);
        pdVar2.getClass();
        pdVar2.f35396i = menuComposeViewModel$2;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuComposeViewModel$3(this, null), 3);
        androidx.compose.runtime.h1 h1Var2 = this.a2;
        in.swiggy.android.lottieloader.k kVar5 = this.D;
        ScreenName screenName = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.f35379k).a()) ? ScreenName.MENU_TOING : ScreenName.MENU;
        MenuRoute menuRoute5 = this.f35370a;
        String str10 = menuRoute5.r;
        if ((str10 == null || StringsKt.T(str10)) && (((str2 = menuRoute5.s) == null || StringsKt.T(str2)) && !Intrinsics.e(menuRoute5.K, bool2))) {
            listC = null;
        } else {
            IFeatureFlags iFeatureFlags4 = this.f35378j;
            in.swiggy.android.repositories.interfaces.b bVar4 = this.f35380l;
            iFeatureFlags4.getClass();
            bVar4.getClass();
            boolean zO = com.facebook.appevents.j.O(iFeatureFlags4.getValue("android_enable_skip_to_dish_page"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
            boolean zEquals = ((in.swiggy.android.repositories.saveablecontexts.h) bVar4).b("search_skip_dish_add", "dish_page").equals("dish_page");
            if (!zO || zEquals) {
                listC = null;
            } else {
                listC = kotlin.collections.z.c(this.E.getString(in.swiggy.android.compose.menu.c.opening_menu_to_explore));
            }
        }
        in.swiggy.android.mvvm.base.a aVarD = in.swiggy.android.lottieloader.k.d(kVar5, screenName, listC, new r1(17), new MenuComposeViewModel$createMenuLoadingState$loaderViewModel$2(1, this, pb.class, "sendDevicePerfLoaderEvent", "sendDevicePerfLoaderEvent(Z)V", 0));
        in.swiggy.android.lottieloader.l lVar = aVarD instanceof in.swiggy.android.lottieloader.l ? (in.swiggy.android.lottieloader.l) aVarD : null;
        if (lVar != null) {
            try {
                try {
                    lVar.init();
                    String str11 = (String) lVar.f55617g.b;
                    if (str11 != null) {
                        str6 = str11;
                    }
                    Integer num = (Integer) lVar.f55618h.b;
                    int iIntValue = num != null ? num.intValue() : 0;
                    Integer num2 = (Integer) lVar.f55619i.b;
                    int iIntValue2 = num2 != null ? num2.intValue() : -1;
                    List listE0 = CollectionsKt.E0(lVar.o);
                    in.swiggy.android.lottieloader.h hVar = lVar.f55614d;
                    sdVar = new sd(str6, iIntValue, iIntValue2, listE0, ((long) (hVar != null ? hVar.f55609d : 0)) * 1000);
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("MenuComposeLoader", e2);
                }
                lVar.onDestroy();
            } catch (Throwable th) {
                lVar.onDestroy();
                throw th;
            }
        }
        ((androidx.compose.runtime.w2) h1Var2).setValue(sdVar);
        jf jfVar2 = this.f35372d;
        String str12 = this.f35370a.M;
        jfVar2.getClass();
        if (str12 != null) {
            str12 = StringsKt.T(str12) ? null : str12;
            if (str12 != null) {
                RestaurantBundle.INSTANCE.getClass();
                Restaurant restaurantB = RestaurantBundle.Companion.b(str12);
                if (restaurantB != null) {
                    jfVar2.b(new RestaurantEntity(restaurantB, null, null, null, null, null, false, null, null, 510, null));
                }
            }
        }
        v5 v5Var2 = this.f35373e;
        kotlinx.coroutines.d0 viewModelScope5 = ViewModelKt.getViewModelScope(this);
        v5Var2.getClass();
        viewModelScope5.getClass();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((ICartServiceProvider) v5Var2.f35778a).getCartService(new CartServiceProviderContext((String) v5Var2.b, null, 2, null)).getCart();
        if (cart != null) {
            cart.b((List) v5Var2.f35779c);
        }
        if (((kotlinx.coroutines.u1) v5Var2.f35780d) == null) {
            v5Var2.f35780d = kotlinx.coroutines.n.w(viewModelScope5, null, null, new MenuRequestContextUpdater$start$1(v5Var2, null), 3);
        }
        t9 t9Var2 = this.f35374f;
        kotlinx.coroutines.d0 viewModelScope6 = ViewModelKt.getViewModelScope(this);
        la laVar = new la(this, i2);
        in.swiggy.android.dagger.z8 z8Var = t9Var2.f35613d;
        viewModelScope6.getClass();
        if (t9Var2.f35617h == null) {
            t9Var2.f35617h = viewModelScope6;
            t9Var2.f35621l = laVar;
            z8Var.f40714a.b();
            z8Var.f40714a.f(viewModelScope6);
            t9Var2.a();
        }
        this.v.h(this.f35376h.a());
        q8 q8Var2 = this.v;
        kotlinx.coroutines.d0 viewModelScope7 = ViewModelKt.getViewModelScope(this);
        oc ocVar3 = this.z;
        q8Var2.getClass();
        viewModelScope7.getClass();
        ocVar3.getClass();
        if (q8Var2.n != null) {
            r10 = 0;
        } else {
            q8Var2.n = viewModelScope7;
            q8Var2.f35463m = ocVar3;
            z7 z7Var3 = q8Var2.f35457g;
            z7Var3.o = viewModelScope7;
            z7Var3.h();
            q8Var2.f();
            q8Var2.b();
            r10 = 0;
            kotlinx.coroutines.n.w(viewModelScope7, null, null, new MenuCartFooterController$start$1(q8Var2, null), 3);
            kotlinx.coroutines.n.w(viewModelScope7, null, null, new MenuCartFooterController$start$2(ocVar3, q8Var2, null), 3);
            kotlinx.coroutines.n.w(viewModelScope7, null, null, new MenuCartFooterController$start$3(q8Var2, null), 3);
            kotlinx.coroutines.n.w(viewModelScope7, null, null, new MenuCartFooterController$start$4(q8Var2, null), 3);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r10, r10, new MenuComposeViewModel$observeMenuCartRejectEvents$1(this, r10), 3);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r10, r10, new MenuComposeViewModel$observeLocationChanges$1(this, r10), 3);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r10, r10, new MenuComposeViewModel$observeLoggedInEvents$1(this, r10), 3);
        this.y.f35640h = this.f35376h.a();
        tb tbVar2 = this.y;
        kotlinx.coroutines.d0 viewModelScope8 = ViewModelKt.getViewModelScope(this);
        tbVar2.getClass();
        viewModelScope8.getClass();
        if (tbVar2.f35639g != null) {
            r11 = 0;
        } else {
            tbVar2.f35639g = viewModelScope8;
            r11 = 0;
            kotlinx.coroutines.n.w(viewModelScope8, null, null, new MenuEoUnlockAnimationController$start$1(tbVar2, null), 3);
            kotlinx.coroutines.n.w(viewModelScope8, null, null, new MenuEoUnlockAnimationController$start$2(tbVar2, null), 3);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r11, r11, new MenuComposeViewModel$observeCartPreheatEligibility$1(this, r11), 3);
        C4();
        if (this.t3 && ((str3 = this.b.f35390c) == null || StringsKt.T(str3))) {
            p4(false);
            return;
        }
        this.y1.g();
        Y3();
        if (this.h2 != null) {
            s4(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object J3(pb pbVar, String str, ContinuationImpl continuationImpl) throws Throwable {
        MenuComposeViewModel$handleSearchFailure$1 menuComposeViewModel$handleSearchFailure$1;
        List list;
        if (continuationImpl instanceof MenuComposeViewModel$handleSearchFailure$1) {
            menuComposeViewModel$handleSearchFailure$1 = (MenuComposeViewModel$handleSearchFailure$1) continuationImpl;
            int i2 = menuComposeViewModel$handleSearchFailure$1.f34353d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                menuComposeViewModel$handleSearchFailure$1.f34353d = i2 - Integer.MIN_VALUE;
            } else {
                menuComposeViewModel$handleSearchFailure$1 = new MenuComposeViewModel$handleSearchFailure$1(pbVar, continuationImpl);
            }
        } else {
            menuComposeViewModel$handleSearchFailure$1 = new MenuComposeViewModel$handleSearchFailure$1(pbVar, continuationImpl);
        }
        Object objZ3 = menuComposeViewModel$handleSearchFailure$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = menuComposeViewModel$handleSearchFailure$1.f34353d;
        if (i3 == 0) {
            kotlin.l.b(objZ3);
            if (((Boolean) pbVar.v3.getF87262a()).booleanValue()) {
                menuComposeViewModel$handleSearchFailure$1.f34351a = str;
                menuComposeViewModel$handleSearchFailure$1.f34353d = 1;
                objZ3 = pbVar.Z3(str, null, 0, menuComposeViewModel$handleSearchFailure$1);
                if (objZ3 == obj) {
                    return obj;
                }
            } else {
                list = kotlinx.collections.immutable.implementations.immutableList.g.b;
            }
            if (list.isEmpty()) {
                pbVar.y4(str, null);
            } else {
                pbVar.a3 = str;
                kotlinx.coroutines.flow.q0 q0Var = pbVar.k2;
                q0Var.getClass();
                q0Var.l(null, list);
                kotlinx.coroutines.flow.q0 q0Var2 = pbVar.i2;
                q0Var2.l(null, vf.a((vf) q0Var2.getValue(), false, null, null, false, false, pf.f35398a, 31));
            }
            return Unit.f87273a;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = menuComposeViewModel$handleSearchFailure$1.f34351a;
        kotlin.l.b(objZ3);
        list = (kotlinx.collections.immutable.b) objZ3;
        if (list.isEmpty()) {
            pbVar.y4(str, null);
        } else {
            pbVar.a3 = str;
            kotlinx.coroutines.flow.q0 q0Var3 = pbVar.k2;
            q0Var3.getClass();
            q0Var3.l(null, list);
            kotlinx.coroutines.flow.q0 q0Var4 = pbVar.i2;
            q0Var4.l(null, vf.a((vf) q0Var4.getValue(), false, null, null, false, false, pf.f35398a, 31));
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Failed to calculate best type for var: r0v37 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v37 ??, new type: in.swiggy.android.tejas.feature.listing.l
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v3 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v4 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v5 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v16 ??, new type: in.swiggy.android.tejas.g
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v16 ??, new type: in.swiggy.android.tejas.g
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v17 ??, new type: in.swiggy.android.tejas.g
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v17 ??, new type: in.swiggy.android.tejas.g
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v18 ??, new type: java.lang.Integer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v18 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v18 ??, new type: java.lang.Integer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v19 ??, new type: java.lang.Integer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v19 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v19 ??, new type: java.lang.Integer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v21 ??, new type: java.lang.Integer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v21 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v21 ??, new type: java.lang.Integer
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v23 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v23 ??, new type: in.swiggy.android.tejas.g
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v23 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v23 ??, new type: in.swiggy.android.tejas.g
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r1v30 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v30 ??, new type: kotlinx.coroutines.flow.q0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v29 ??, new type: java.lang.Object
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r44v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r44v0 ??, new type: in.swiggy.android.compose.screen.host.pb
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to set immutable type for var: r44v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r44v0 ??, new type: in.swiggy.android.compose.screen.host.pb
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r47v4 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final java.lang.Object K3(in.swiggy.android.compose.screen.host.pb r44, java.lang.String r45, in.swiggy.android.tejas.f r46, kotlin.coroutines.jvm.internal.ContinuationImpl r47) {
        /*
            Method dump skipped, instruction units count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.screen.host.pb.K3(in.swiggy.android.compose.screen.host.pb, java.lang.String, in.swiggy.android.tejas.f, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v71 */
    /* JADX WARN: Type inference failed for: r1v72 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void L3(pb pbVar, in.swiggy.android.widget.compose.kit.i iVar) {
        kotlinx.coroutines.flow.q0 q0Var = pbVar.A1;
        pd pdVar = pbVar.b;
        oc ocVar = pbVar.z;
        kotlinx.coroutines.flow.j0 j0Var = pbVar.O;
        kotlinx.coroutines.flow.j0 j0Var2 = pbVar.S;
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.r0) {
            j0Var.a(new mg(((in.swiggy.android.widget.dish.compose.kit.r0) iVar).f70947a));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.menu.filter.badge.compose.kit.q) {
            in.swiggy.android.widget.menu.filter.badge.compose.kit.q qVar = (in.swiggy.android.widget.menu.filter.badge.compose.kit.q) iVar;
            if (qVar instanceof in.swiggy.android.widget.menu.filter.badge.compose.kit.m) {
                boolean z = pbVar.M;
                boolean z2 = !z;
                if (!z) {
                    pbVar.M = true;
                }
                ((in.swiggy.android.widget.menu.filter.badge.compose.kit.m) iVar).f75275a.invoke(Boolean.valueOf(z2));
                return;
            }
            if (qVar instanceof in.swiggy.android.widget.menu.filter.badge.compose.kit.p) {
                in.swiggy.android.widget.menu.filter.badge.compose.kit.p pVar = (in.swiggy.android.widget.menu.filter.badge.compose.kit.p) iVar;
                j0Var.a(new lg(pVar.f75278a, pVar.b, pVar.f75279c));
                return;
            } else if (qVar instanceof in.swiggy.android.widget.menu.filter.badge.compose.kit.o) {
                in.swiggy.android.widget.menu.filter.badge.compose.kit.o oVar = (in.swiggy.android.widget.menu.filter.badge.compose.kit.o) iVar;
                j0Var.a(new kg(oVar.f75277a, oVar.b));
                return;
            } else if (qVar.equals(in.swiggy.android.widget.menu.filter.badge.compose.kit.n.f75276a)) {
                j0Var.a(jg.f35138a);
                return;
            } else {
                androidx.work.impl.model.p.j();
                return;
            }
        }
        od odVar = pbVar.G2;
        odVar.getClass();
        iVar.getClass();
        if (iVar instanceof in.swiggy.android.widget.compose.kit.t0) {
            ((kotlinx.coroutines.flow.j0) odVar.b).a(new rb(((in.swiggy.android.widget.compose.kit.t0) iVar).f69966a));
            return;
        }
        ?? r7 = 0;
        if (iVar.equals(in.swiggy.android.widget.menu.header.compose.kit.z0.f75618a)) {
            if (pbVar.O2) {
                return;
            }
            pbVar.O2 = true;
            in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(6, "compose-menu", (LinkedHashMap) r7));
            in.swiggy.android.menucommons.datamodel.h1 h1Var = pbVar.f35372d.f35136a;
            if (h1Var.f56065c == null) {
                h1Var.f56065c = Long.valueOf(System.currentTimeMillis());
                return;
            }
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.menu.header.compose.kit.y0) {
            in.swiggy.android.widget.menu.header.compose.kit.y0 y0Var = (in.swiggy.android.widget.menu.header.compose.kit.y0) iVar;
            j0Var2.a(new fd(y0Var.f75616a, y0Var.b));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.menu.header.compose.kit.w0) {
            j0Var2.a(new ad(((in.swiggy.android.widget.menu.header.compose.kit.w0) iVar).f75612a));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.menu.header.compose.kit.x0) {
            j0Var2.a(new ed(((in.swiggy.android.widget.menu.header.compose.kit.x0) iVar).f75614a));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.menu.header.compose.kit.s0) {
            in.swiggy.android.widget.menu.header.compose.kit.s0 s0Var = (in.swiggy.android.widget.menu.header.compose.kit.s0) iVar;
            j0Var2.a(new uc(s0Var.b, s0Var.f75603c, s0Var.f75602a));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.menu.header.compose.kit.u0) {
            in.swiggy.android.widget.menu.header.compose.kit.u0 u0Var = (in.swiggy.android.widget.menu.header.compose.kit.u0) iVar;
            j0Var2.a(new zc(u0Var.f75607a, u0Var.b, u0Var.f75608c));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.menu.header.compose.kit.t0) {
            j0Var2.a(new xc(((in.swiggy.android.widget.menu.header.compose.kit.t0) iVar).f75605a));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.menu.header.compose.kit.b1) {
            in.swiggy.android.widget.menu.header.compose.kit.b1 b1Var = (in.swiggy.android.widget.menu.header.compose.kit.b1) iVar;
            j0Var2.a(new gd(b1Var.f75489a, b1Var.b));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.menu.header.compose.kit.k0) {
            PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUp = ((in.swiggy.android.widget.menu.header.compose.kit.k0) iVar).f75558a.pocketHeroMenuPopup;
            if (pocketHeroMenuHeaderPopUp == null) {
                return;
            }
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pbVar), null, null, new MenuComposeViewModel$onComposeWidgetHostEvent$1(pocketHeroMenuHeaderPopUp, pbVar, iVar, null), 3);
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.n0) {
            in.swiggy.android.widget.dish.compose.kit.n0 n0Var = (in.swiggy.android.widget.dish.compose.kit.n0) iVar;
            Restaurant restaurant = n0Var.b;
            MenuItem menuItem = n0Var.f70929a;
            pbVar.Q3(n0Var.f70933f, menuItem, restaurant, pbVar.r);
            j0Var2.a(new vc(menuItem, restaurant, n0Var.f70930c));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.o0) {
            j0Var2.a(new wc(((in.swiggy.android.widget.dish.compose.kit.o0) iVar).f70935a));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.b) {
            j0Var2.a(new rc(((in.swiggy.android.widget.dish.compose.kit.b) iVar).f70852a));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.p) {
            j0Var2.a(new sc(((in.swiggy.android.widget.dish.compose.kit.p) iVar).f70936a));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.q0) {
            in.swiggy.android.widget.dish.compose.kit.q0 q0Var2 = (in.swiggy.android.widget.dish.compose.kit.q0) iVar;
            j0Var2.a(new dd(q0Var2.f70939a, q0Var2.b));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.l0) {
            j0Var2.a(new tc(((in.swiggy.android.widget.dish.compose.kit.l0) iVar).f70923a));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.p0) {
            j0Var2.a(new cd(((in.swiggy.android.widget.dish.compose.kit.p0) iVar).f70937a));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.loud.offer.compose.kit.e) {
            j0Var2.a(new ad(((in.swiggy.android.widget.loud.offer.compose.kit.e) iVar).f74841a));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.loud.offer.compose.kit.f) {
            j0Var2.a(new ed(((in.swiggy.android.widget.loud.offer.compose.kit.f) iVar).f74842a));
            return;
        }
        ?? r9 = "";
        if (iVar instanceof in.swiggy.android.widget.loud.offer.compose.kit.c) {
            String str = ((in.swiggy.android.widget.loud.offer.compose.kit.c) iVar).f74831a;
            boolean zT = StringsKt.T(str);
            ?? r1 = str;
            if (zT) {
                String str2 = pdVar.f35390c;
                ?? r10 = r9;
                if (str2 != null) {
                    r10 = str2;
                }
                r1 = r10;
            }
            pbVar.N = r1;
            pbVar.X3();
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.menu.header.compose.kit.r0) {
            String str3 = ((in.swiggy.android.widget.menu.header.compose.kit.r0) iVar).f75600a;
            boolean zT2 = StringsKt.T(str3);
            ?? r2 = str3;
            if (zT2) {
                String str4 = pdVar.f35390c;
                ?? r11 = r9;
                if (str4 != null) {
                    r11 = str4;
                }
                r2 = r11;
            }
            pbVar.N = r2;
            pbVar.X3();
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.menu.header.compose.kit.o0) {
            j0Var2.a(new qc(((in.swiggy.android.widget.menu.header.compose.kit.o0) iVar).f75591a));
            return;
        }
        if (iVar.equals(in.swiggy.android.widget.menu.header.compose.kit.v0.f75610a)) {
            j0Var2.a(bd.f34701a);
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.menu.header.compose.kit.c1) {
            j0Var2.a(new hd(((in.swiggy.android.widget.menu.header.compose.kit.c1) iVar).f75497a));
            return;
        }
        if (iVar.equals(in.swiggy.android.widget.menu.header.compose.kit.a1.f75486a)) {
            pbVar.x4(true);
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.menu.header.compose.kit.l0) {
            kotlinx.coroutines.flow.q0 q0Var3 = pbVar.r2;
            in.swiggy.android.widget.menu.header.compose.kit.l0 l0Var = (in.swiggy.android.widget.menu.header.compose.kit.l0) iVar;
            q0Var3.l(null, m8.a((m8) q0Var3.getValue(), null, 0, false, false, l0Var.f75566a, l0Var.b, 15));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.menu.header.compose.kit.d1) {
            pbVar.z4(((in.swiggy.android.widget.menu.header.compose.kit.d1) iVar).f75502a, null);
            return;
        }
        if (iVar.equals(in.swiggy.android.widget.menu.header.compose.kit.m0.f75570a)) {
            ocVar.f(true);
            return;
        }
        if (iVar.equals(in.swiggy.android.widget.menu.header.compose.kit.p0.f75596a)) {
            ocVar.k(true);
            return;
        }
        if (iVar.equals(in.swiggy.android.widget.menu.header.compose.kit.q0.f75598a)) {
            String strG = ocVar.g();
            if (strG == null) {
                return;
            }
            in.swiggy.grouporder.analytics.a aVar = ocVar.f35345k;
            Restaurant restaurant2 = ocVar.q;
            String str5 = restaurant2 != null ? restaurant2.mId : null;
            r9 = str5 != null ? str5 : "";
            in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f84381a;
            aVar2.d(aVar2.i("menu", "click-grp-leave-button", "leave-grp-cart", "-", in.swiggy.grouporder.analytics.a.b(aVar, r9), aVar.c()));
            in.swiggy.android.dagger.u8 u8Var = ocVar.f35346l;
            MenuGroupOrderController$leave$1 menuGroupOrderController$leave$1 = new MenuGroupOrderController$leave$1(0, ocVar, oc.class, "onInteractionRefresh", "onInteractionRefresh()V", 0);
            u8Var.getClass();
            in.swiggy.android.dagger.u8.a(u8Var, InteractionType.LEAVE, strG, null, null, null, null, menuGroupOrderController$leave$1, 60);
            return;
        }
        if (iVar.equals(in.swiggy.android.widget.menu.header.compose.kit.n0.f75584a)) {
            String strG2 = ocVar.g();
            if (strG2 == null) {
                return;
            }
            in.swiggy.grouporder.analytics.a aVar3 = ocVar.f35345k;
            Restaurant restaurant3 = ocVar.q;
            r7 = restaurant3 != null ? restaurant3.mId : 0;
            r9 = r7 != 0 ? r7 : "";
            in.swiggy.android.analytics.interfaces.a aVar4 = aVar3.f84381a;
            aVar4.d(aVar4.i("menu", "click-grp-delete-button", "delete-grp-cart", "-", in.swiggy.grouporder.analytics.a.b(aVar3, r9), aVar3.c()));
            in.swiggy.android.dagger.u8 u8Var2 = ocVar.f35346l;
            MenuGroupOrderController$delete$1 menuGroupOrderController$delete$1 = new MenuGroupOrderController$delete$1(0, ocVar, oc.class, "onInteractionRefresh", "onInteractionRefresh()V", 0);
            u8Var2.getClass();
            in.swiggy.android.dagger.u8.a(u8Var2, InteractionType.DELETE, strG2, null, null, null, null, menuGroupOrderController$delete$1, 60);
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.d) {
            in.swiggy.android.widget.dish.compose.kit.d dVar = (in.swiggy.android.widget.dish.compose.kit.d) iVar;
            pbVar.r.A(dVar.f70872a, dVar.b, dVar.f70873c, dVar.f70874d, dVar.f70875e, dVar.f70876f, dVar.f70877g, dVar.f70878h, dVar.f70879i, dVar.f70880j, dVar.f70881k);
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.d0) {
            pbVar.O3();
            in.swiggy.android.widget.dish.compose.kit.d0 d0Var = (in.swiggy.android.widget.dish.compose.kit.d0) iVar;
            String str6 = d0Var.f70882a;
            LinkedHashSet linkedHashSetG = d0Var.f70883c ? kotlin.collections.z0.g((Set) q0Var.getValue(), str6) : kotlin.collections.z0.j((Set) q0Var.getValue(), str6);
            q0Var.getClass();
            q0Var.l(null, linkedHashSetG);
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.menu.combo.item.compose.kit.a) {
            pbVar.O3();
            in.swiggy.android.widget.menu.combo.item.compose.kit.a aVar5 = (in.swiggy.android.widget.menu.combo.item.compose.kit.a) iVar;
            String str7 = aVar5.f74979a;
            LinkedHashSet linkedHashSetG2 = aVar5.b ? kotlin.collections.z0.g((Set) q0Var.getValue(), str7) : kotlin.collections.z0.j((Set) q0Var.getValue(), str7);
            q0Var.getClass();
            q0Var.l(null, linkedHashSetG2);
        }
    }

    public static final void M3(pb pbVar, in.swiggy.android.widget.compose.kit.i iVar) {
        kotlinx.coroutines.flow.j0 j0Var = pbVar.S;
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.r0) {
            pbVar.O.a(new mg(((in.swiggy.android.widget.dish.compose.kit.r0) iVar).f70947a));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.b) {
            j0Var.a(new rc(((in.swiggy.android.widget.dish.compose.kit.b) iVar).f70852a));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.p) {
            j0Var.a(new sc(((in.swiggy.android.widget.dish.compose.kit.p) iVar).f70936a));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.l0) {
            j0Var.a(new tc(((in.swiggy.android.widget.dish.compose.kit.l0) iVar).f70923a));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.q0) {
            in.swiggy.android.widget.dish.compose.kit.q0 q0Var = (in.swiggy.android.widget.dish.compose.kit.q0) iVar;
            j0Var.a(new dd(q0Var.f70939a, q0Var.b));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.p0) {
            j0Var.a(new cd(((in.swiggy.android.widget.dish.compose.kit.p0) iVar).f70937a));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.n0) {
            in.swiggy.android.widget.dish.compose.kit.n0 n0Var = (in.swiggy.android.widget.dish.compose.kit.n0) iVar;
            Restaurant restaurant = n0Var.b;
            MenuItem menuItem = n0Var.f70929a;
            pbVar.Q3(n0Var.f70933f, menuItem, restaurant, pbVar.s);
            j0Var.a(new vc(menuItem, restaurant, n0Var.f70930c));
            return;
        }
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.o0) {
            j0Var.a(new wc(((in.swiggy.android.widget.dish.compose.kit.o0) iVar).f70935a));
        } else if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.d) {
            in.swiggy.android.widget.dish.compose.kit.d dVar = (in.swiggy.android.widget.dish.compose.kit.d) iVar;
            pbVar.s.A(dVar.f70872a, dVar.b, dVar.f70873c, dVar.f70874d, dVar.f70875e, dVar.f70876f, dVar.f70877g, dVar.f70878h, dVar.f70879i, dVar.f70880j, dVar.f70881k);
        }
    }

    public static boolean N3(ListingCardEntity listingCardEntity) {
        return ((listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) || (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) || (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.filter.model.b) || (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.carousel.model.c) || (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b) || (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.progressivebanner.c) || (listingCardEntity instanceof GridEntity)) ? false : true;
    }

    public static void t4(pb pbVar, String str) {
        in.swiggy.android.analytics.interfaces.a aVar = pbVar.p;
        aVar.d(aVar.f(9999, "menu", "click-menu-fab", "", str));
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final void A1(in.swiggy.android.tejas.g gVar, WidgetListLoadSource widgetListLoadSource, boolean z) {
        widgetListLoadSource.getClass();
        if (this.B3) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuComposeViewModel$retryPendingFoldRefresh$1(this, null), 3);
        }
        if (widgetListLoadSource == WidgetListLoadSource.PullToRefresh && this.g1) {
            this.g1 = false;
            ((androidx.compose.runtime.w2) this.U).setValue(Boolean.FALSE);
        }
        ((androidx.compose.runtime.w2) this.Z1).setValue(Boolean.FALSE);
        WidgetListLoadSource widgetListLoadSource2 = WidgetListLoadSource.LoadMore;
        if (widgetListLoadSource != widgetListLoadSource2) {
            if (this.l3) {
                this.C2.a(MenuFilterResultsAnimation.RELEASE);
            }
            this.l3 = false;
        }
        if (z || widgetListLoadSource != widgetListLoadSource2) {
            ((androidx.compose.runtime.w2) this.d2).setValue(null);
            this.y1.m();
            ((androidx.compose.runtime.w2) this.c2).setValue(new da(gVar.a()));
        }
    }

    public final void A4() {
        kotlinx.coroutines.u1 u1Var = this.e3;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.e3 = null;
        m8 m8Var = (m8) this.r2.getValue();
        c8 c8Var = (c8) CollectionsKt.W(m8Var.b, m8Var.f35242a);
        if (c8Var != null && m8Var.f35243c && m8Var.f35244d && c8Var.f34745j && c8Var.f34742g > 0) {
            this.e3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuComposeViewModel$syncBrandPagesPlayback$1(this, null), 3);
        }
    }

    public final void B4() {
        kotlinx.coroutines.u1 u1VarW = null;
        if (this.f35370a.Q || !this.i3 || !this.j3 || ((pc) this.z.n.f87960a.getValue()).f35383c) {
            kotlinx.coroutines.u1 u1Var = this.h3;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.h3 = null;
            return;
        }
        kotlinx.coroutines.u1 u1Var2 = this.h3;
        if (u1Var2 == null || !u1Var2.a()) {
            String str = (String) this.w3.getF87262a();
            if (Intrinsics.e(str, "preheat_once")) {
                if (this.k3) {
                    return;
                } else {
                    u1VarW = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuComposeViewModel$updateCartPreheat$1(this, null), 3);
                }
            } else if (Intrinsics.e(str, "enabled")) {
                u1VarW = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuComposeViewModel$updateCartPreheat$2(this, null), 3);
            }
            this.h3 = u1VarW;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:44:0x006a  */
    public final void C4() {
        String strI;
        String str;
        Restaurant restaurantA = this.f35376h.a();
        MenuRoute menuRoute = this.f35370a;
        if (restaurantA == null || (strI = restaurantA.mName) == null) {
            strI = s0.I(menuRoute);
        } else {
            if (StringsKt.T(strI)) {
                strI = null;
            }
            if (strI == null) {
                strI = s0.I(menuRoute);
            }
        }
        if (restaurantA == null) {
            str = strI;
        } else {
            String strM = restaurantA.mName;
            if (strM == null || StringsKt.T(strM)) {
                strM = null;
            }
            if (strM == null) {
                strM = "";
            }
            String str2 = menuRoute.y;
            String strO = (str2 == null || StringsKt.T(str2)) ? restaurantA.o() : restaurantA.k();
            if (strO == null || StringsKt.T(strO)) {
                strO = null;
            }
            if (!StringsKt.T(strM) && strO != null) {
                strM = defpackage.w.m(strM, " • ", strO);
            }
            if (StringsKt.T(strM)) {
                strM = null;
            }
            if (strM == null) {
                str = strI;
            } else {
                str = strM;
            }
        }
        boolean zE = restaurantA != null ? Intrinsics.e(restaurantA.disableSearch, Boolean.TRUE) : false;
        bg bgVar = new bg(str, "Search in ".concat(strI), (zE || (restaurantA != null && restaurantA.p())) ? false : true, W3(), zE);
        kotlinx.coroutines.flow.q0 q0Var = this.f2;
        q0Var.getClass();
        q0Var.l(null, bgVar);
        kotlinx.coroutines.flow.q0 q0Var2 = this.i2;
        vf vfVarA = vf.a((vf) q0Var2.getValue(), false, null, "Search in ".concat(strI), W3(), false, null, 51);
        q0Var2.getClass();
        q0Var2.l(null, vfVarA);
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final in.swiggy.android.widget.compose.kit.h F1(ListingCardEntity listingCardEntity, in.swiggy.android.widget.list.paging.i iVar) {
        Restaurant data;
        String str;
        String str2;
        in.swiggy.android.repositories.saveablecontexts.d dVar;
        int i2;
        listingCardEntity.getClass();
        int i3 = iVar.b;
        ListingCardEntity listingCardEntity2 = iVar.f74683d;
        boolean zN3 = listingCardEntity2 != null ? N3(listingCardEntity2) : false;
        Map mapC = null;
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.header.model.f) {
            data = ((in.swiggy.android.tejas.feature.menu.header.model.f) listingCardEntity).a().e().getData();
        } else {
            data = listingCardEntity instanceof RestaurantEntity ? ((RestaurantEntity) listingCardEntity).getData() : null;
        }
        if (data != null) {
            if (((m8) this.r2.getValue()).f35242a.isEmpty()) {
                data = null;
            }
            if (data != null) {
                kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.menu.header.model.f.class);
                if (!data.q() || (str2 = data.brandHeaderText) == null || StringsKt.T(str2) || (i2 = (dVar = this.t).f62840i) >= 3) {
                    str = "brand_pages";
                } else {
                    dVar.f62840i = i2 + 1;
                    dVar.f();
                    str = "brand_pages_ftue";
                }
                mapC = kotlin.collections.o0.b(new Pair(fVarA, str));
            }
        }
        if (mapC == null) {
            mapC = kotlin.collections.p0.c();
        }
        Map map = mapC;
        MenuRoute menuRoute = this.f35370a;
        String str3 = menuRoute.v;
        boolean z = str3 == null || StringsKt.T(str3);
        String str4 = menuRoute.v;
        return new in.swiggy.android.widget.compose.kit.h(i3, 0, null, false, map, null, null, null, null, null, null, null, null, z, str4 == null || StringsKt.T(str4), new MenuComposeViewModel$factoryParamsFor$3(1, this, pb.class, "onComposeWidgetHostEvent", "onComposeWidgetHostEvent(Lin/swiggy/android/widget/compose/kit/ComposeWidgetHostEvent;)V", 0), Boolean.valueOf(zN3), null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 33308654);
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final void J(ListingCardEntity listingCardEntity, in.swiggy.android.widget.list.paging.i iVar) {
        listingCardEntity.getClass();
        if (s0.K(listingCardEntity) != null) {
            return;
        }
        androidx.compose.runtime.w2 w2Var = (androidx.compose.runtime.w2) this.e2;
        w2Var.setValue(Integer.valueOf(((Number) w2Var.getValue()).intValue() + 1));
    }

    public final void O3() {
        kotlinx.coroutines.u1 u1Var = this.U1;
        if (u1Var != null) {
            u1Var.e(null);
        }
        Boolean bool = Boolean.TRUE;
        kotlinx.coroutines.flow.q0 q0Var = this.C1;
        q0Var.getClass();
        q0Var.l(null, bool);
        this.U1 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuComposeViewModel$animateCategoryPlacement$1(this, null), 3);
    }

    public final void P3(m8 m8Var, int i2) {
        List list = m8Var.f35242a;
        m8 m8VarA = m8.a(m8Var, s0.G(list, i2, c8.a((c8) list.get(i2), 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 767)), i2, false, false, 0, 0, 60);
        kotlinx.coroutines.flow.q0 q0Var = this.r2;
        q0Var.getClass();
        q0Var.l(null, m8VarA);
    }

    public final void Q3(in.swiggy.android.widget.dish.compose.kit.u uVar, MenuItem menuItem, Restaurant restaurant, in.swiggy.android.widget.menu.cross.sell.compose.factory.d dVar) {
        kotlinx.coroutines.u1 u1Var = this.C3;
        if (u1Var != null) {
            u1Var.e(null);
        }
        if (StringsKt.T(uVar.f70960a)) {
            return;
        }
        String str = restaurant.mId;
        if (str == null) {
            str = "";
        }
        ICartService cartService = this.f35381m.getCartService(new CartServiceProviderContext(str, null, 2, null));
        if (cartService.getCart().c0(menuItem) > 0) {
            return;
        }
        this.C3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuComposeViewModel$beginPdpCrossSellTracking$1(cartService, uVar, menuItem, dVar, this, null), 3);
    }

    public final void R3() {
        this.d3++;
        kotlinx.coroutines.u1 u1Var = this.Y2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.Y2 = null;
    }

    public final void S3() {
        this.k2.k(kotlinx.collections.immutable.implementations.immutableList.g.b);
        this.s.v(true);
        this.Z2 = null;
        this.a3 = null;
    }

    public final void T3() {
        kotlinx.coroutines.flow.q0 q0Var = this.u2;
        wb wbVar = (wb) q0Var.getValue();
        if (wbVar.b) {
            wb wbVarA = wb.a(wbVar, false, false, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, 253);
            q0Var.getClass();
            q0Var.l(null, wbVarA);
            t4(this, a4());
        }
        X3();
    }

    public final void U3() {
        BrandPageMediaType brandPageMediaType;
        if (this.p3) {
            this.p3 = false;
            kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
            List<c8> list = ((m8) this.r2.getValue()).f35242a;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            for (c8 c8Var : list) {
                int i2 = nb.f35309c[c8Var.b.ordinal()];
                if (i2 == 1) {
                    brandPageMediaType = BrandPageMediaType.IMAGE;
                } else {
                    if (i2 != 2) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    brandPageMediaType = BrandPageMediaType.LOTTIE;
                }
                arrayList.add(new in.swiggy.android.commonsui.view.storyView.model.d(brandPageMediaType, c8Var.f34738c, String.valueOf(c8Var.f34743h), String.valueOf(c8Var.f34742g), null));
            }
            in.swiggy.android.commonsui.view.storyView.model.g gVar = new in.swiggy.android.commonsui.view.storyView.model.g(arrayList);
            kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
            rVar2.getClass();
            String strD = rVar2.d(in.swiggy.android.commonsui.view.storyView.model.g.Companion.serializer(), gVar);
            String str = this.m3;
            Map map = this.n3;
            in.swiggy.android.analytics.interfaces.a aVar = this.p;
            aVar.d(aVar.s("menu", "click-brand-page-info", str, 0, strD, map));
        }
    }

    public final ICartService V3() {
        String strD = this.b.f35390c;
        if (strD == null && (strD = s0.D(this.f35370a)) == null) {
            strD = "";
        }
        return this.f35381m.getCartService(new CartServiceProviderContext(strD, null, 2, null));
    }

    public final boolean W3() {
        return Intrinsics.e(this.f35378j.getValue("enable_menu_voice_search"), "true") && !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.f35379k).a());
    }

    public final void X3() {
        String str;
        if (!this.i3 || ((vf) this.i2.getValue()).f35810a || ((wb) this.u2.getValue()).b || (str = this.N) == null) {
            return;
        }
        this.N = null;
        this.S.a(new yc(str));
    }

    public final void Y3() {
        String str = this.b.f35390c;
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                kotlinx.coroutines.u1 u1Var = this.g3;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                this.g3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuComposeViewModel$loadCrossSellData$1(this, str, null), 3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:46:0x0103 A[LOOP:0: B:42:0x00f5->B:46:0x0103, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object Z3(String str, Integer num, int i2, ContinuationImpl continuationImpl) throws Throwable {
        MenuComposeViewModel$localSearchSlots$1 menuComposeViewModel$localSearchSlots$1;
        String str2;
        Integer num2;
        int i3;
        MenuDietaryFilterPreference menuDietaryFilterPreference;
        String str3;
        Integer num3;
        int i4;
        int iIntValue;
        ArrayList arrayList;
        int i5;
        int i6;
        if (continuationImpl instanceof MenuComposeViewModel$localSearchSlots$1) {
            menuComposeViewModel$localSearchSlots$1 = (MenuComposeViewModel$localSearchSlots$1) continuationImpl;
            int i7 = menuComposeViewModel$localSearchSlots$1.f34365f;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                menuComposeViewModel$localSearchSlots$1.f34365f = i7 - Integer.MIN_VALUE;
            } else {
                menuComposeViewModel$localSearchSlots$1 = new MenuComposeViewModel$localSearchSlots$1(this, continuationImpl);
            }
        } else {
            menuComposeViewModel$localSearchSlots$1 = new MenuComposeViewModel$localSearchSlots$1(this, continuationImpl);
        }
        Object objD = menuComposeViewModel$localSearchSlots$1.f34363d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i8 = menuComposeViewModel$localSearchSlots$1.f34365f;
        if (i8 != 0) {
            if (i8 == 1) {
                int i9 = menuComposeViewModel$localSearchSlots$1.f34362c;
                num2 = menuComposeViewModel$localSearchSlots$1.b;
                String str4 = menuComposeViewModel$localSearchSlots$1.f34361a;
                kotlin.l.b(objD);
                i3 = i9;
                str2 = str4;
            } else {
                if (i8 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i4 = menuComposeViewModel$localSearchSlots$1.f34362c;
                num3 = menuComposeViewModel$localSearchSlots$1.b;
                str3 = menuComposeViewModel$localSearchSlots$1.f34361a;
                kotlin.l.b(objD);
            }
            List list = (List) objD;
            if (num3 != null) {
                iIntValue = num3.intValue();
            } else {
                iIntValue = 200;
            }
            com.facebook.appevents.j.H("local_menu_search_enabled", kotlin.collections.p0.g(new Pair("error_code", String.valueOf(iIntValue)), new Pair("remote_results_count", new Integer(i4)), new Pair("local_results_count", new Integer(list.size())), new Pair("search_query", str3)));
            arrayList = new ArrayList();
            i5 = 0;
            for (Object obj : list) {
                i6 = i5 + 1;
                if (i5 >= 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) obj;
                in.swiggy.android.widget.compose.kit.h hVar = new in.swiggy.android.widget.compose.kit.h(i5, 0, "menu-search", false, null, null, null, null, null, null, null, null, null, false, false, new MenuComposeViewModel$localSearchSlots$2$1(1, this, pb.class, "onSearchComposeWidgetHostEvent", "onSearchComposeWidgetHostEvent(Lin/swiggy/android/widget/compose/kit/ComposeWidgetHostEvent;)V", 0), null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32440314);
                androidx.camera.view.c cVar = this.X2;
                cVar.getClass();
                menuItemV2Entity.getClass();
                kotlin.collections.f0.u(cVar.e(menuItemV2Entity, hVar), arrayList);
                i5 = i6;
            }
            return s0.P(arrayList, ViewModelKt.getViewModelScope(this));
        }
        kotlin.l.b(objD);
        kotlinx.coroutines.u1 u1Var = this.b3;
        str2 = str;
        if (u1Var != null) {
            menuComposeViewModel$localSearchSlots$1.f34361a = str2;
            num2 = num;
            menuComposeViewModel$localSearchSlots$1.b = num2;
            i3 = i2;
            menuComposeViewModel$localSearchSlots$1.f34362c = i3;
            menuComposeViewModel$localSearchSlots$1.f34365f = 1;
            if (u1Var.M(menuComposeViewModel$localSearchSlots$1) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        num2 = num;
        i3 = i2;
        xb xbVar = this.c1;
        if (xbVar != null) {
            Set set = this.p0;
            if (set == null) {
                set = EmptySet.f87282a;
            }
            menuDietaryFilterPreference = w9.j(xbVar, set).f34649a;
        } else {
            menuDietaryFilterPreference = null;
        }
        boolean z = menuDietaryFilterPreference == MenuDietaryFilterPreference.VEG;
        kotlinx.coroutines.z zVar = in.swiggy.android.commons.utils.f.b().getDefault();
        MenuComposeViewModel$localSearchSlots$results$1 menuComposeViewModel$localSearchSlots$results$1 = new MenuComposeViewModel$localSearchSlots$results$1(this, str2, z, null);
        menuComposeViewModel$localSearchSlots$1.f34361a = str2;
        menuComposeViewModel$localSearchSlots$1.b = num2;
        menuComposeViewModel$localSearchSlots$1.f34362c = i3;
        menuComposeViewModel$localSearchSlots$1.f34365f = 2;
        objD = kotlinx.coroutines.n.D(zVar, menuComposeViewModel$localSearchSlots$results$1, menuComposeViewModel$localSearchSlots$1);
        if (objD != coroutineSingletons) {
            str3 = str2;
            num3 = num2;
            i4 = i3;
            List list2 = (List) objD;
            if (num3 != null) {
                iIntValue = num3.intValue();
            } else {
                iIntValue = 200;
            }
            com.facebook.appevents.j.H("local_menu_search_enabled", kotlin.collections.p0.g(new Pair("error_code", String.valueOf(iIntValue)), new Pair("remote_results_count", new Integer(i4)), new Pair("local_results_count", new Integer(list2.size())), new Pair("search_query", str3)));
            arrayList = new ArrayList();
            i5 = 0;
            while (r9.hasNext()) {
                i6 = i5 + 1;
                if (i5 >= 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                MenuItemV2Entity menuItemV2Entity2 = (MenuItemV2Entity) obj;
                in.swiggy.android.widget.compose.kit.h hVar2 = new in.swiggy.android.widget.compose.kit.h(i5, 0, "menu-search", false, null, null, null, null, null, null, null, null, null, false, false, new MenuComposeViewModel$localSearchSlots$2$1(1, this, pb.class, "onSearchComposeWidgetHostEvent", "onSearchComposeWidgetHostEvent(Lin/swiggy/android/widget/compose/kit/ComposeWidgetHostEvent;)V", 0), null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32440314);
                androidx.camera.view.c cVar2 = this.X2;
                cVar2.getClass();
                menuItemV2Entity2.getClass();
                kotlin.collections.f0.u(cVar2.e(menuItemV2Entity2, hVar2), arrayList);
                i5 = i6;
            }
            return s0.P(arrayList, ViewModelKt.getViewModelScope(this));
        }
        return coroutineSingletons;
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final void a0(WidgetListLoadSource widgetListLoadSource) {
        widgetListLoadSource.getClass();
        WidgetListLoadSource widgetListLoadSource2 = WidgetListLoadSource.PullToRefresh;
        if (widgetListLoadSource != widgetListLoadSource2 && this.g1) {
            this.g1 = false;
            ((androidx.compose.runtime.w2) this.U).setValue(Boolean.FALSE);
        }
        WidgetListLoadSource widgetListLoadSource3 = WidgetListLoadSource.LoadMore;
        if (widgetListLoadSource != widgetListLoadSource3 && !this.l3) {
            if (widgetListLoadSource != widgetListLoadSource2) {
                aa aaVar = this.W;
                x9 x9Var = aaVar.f34644m;
                if ((x9Var != null ? x9Var.f35891l : null) == null && !aaVar.w) {
                    kotlinx.coroutines.u1 u1Var = aaVar.f34642k;
                    if (u1Var != null) {
                        u1Var.e(null);
                    }
                    aaVar.f34642k = null;
                    aaVar.f34644m = null;
                    aaVar.n = null;
                    aaVar.o = null;
                    if (!aaVar.v) {
                        kotlinx.coroutines.flow.q0 q0Var = aaVar.f34640i;
                        in.swiggy.android.widget.menu.header.compose.kit.a aVar = new in.swiggy.android.widget.menu.header.compose.kit.a(null, null, null, null, 0L, 0L, false, 1023);
                        q0Var.getClass();
                        q0Var.l(null, aVar);
                    }
                }
            }
            oc ocVar = this.z;
            ocVar.A = false;
            ocVar.B = false;
            ocVar.C = null;
            this.N2 = null;
            U3();
            kotlinx.coroutines.u1 u1Var2 = this.e3;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            this.e3 = null;
            m8 m8Var = new m8(63, null);
            kotlinx.coroutines.flow.q0 q0Var2 = this.r2;
            q0Var2.getClass();
            q0Var2.l(null, m8Var);
            this.o3 = false;
            this.p3 = false;
            this.n3 = kotlin.collections.p0.c();
            this.R2.clear();
            this.S2.clear();
            z7 z7Var = this.v.f35457g;
            kotlinx.coroutines.flow.q0 q0Var3 = z7Var.f35978k;
            z7Var.f35975h.f43728a = false;
            if (z7Var.C || (q0Var3.getValue() instanceof l9)) {
                kotlinx.coroutines.u1 u1Var3 = z7Var.s;
                if (u1Var3 != null) {
                    u1Var3.e(null);
                }
                z7Var.C = false;
                z7Var.B = kotlin.collections.p0.c();
                z7Var.D = false;
                z7Var.F = 0;
                q0Var3.getClass();
                q0Var3.l(null, p9.f35365a);
            }
            this.A1.k(EmptySet.f87282a);
        }
        in.swiggy.android.widget.menu.cross.sell.compose.factory.d dVar = this.r;
        if (widgetListLoadSource == widgetListLoadSource2 || widgetListLoadSource == WidgetListLoadSource.Retry) {
            dVar.v(true);
            dVar.s.clear();
        }
        if (widgetListLoadSource == widgetListLoadSource3 || this.y1.f74653j.f74668d.size() != 0) {
            return;
        }
        ((androidx.compose.runtime.w2) this.Z1).setValue(Boolean.TRUE);
        ((androidx.compose.runtime.w2) this.c2).setValue(null);
        ((androidx.compose.runtime.w2) this.d2).setValue(null);
        this.M2 = 0;
        ((androidx.compose.runtime.w2) this.e2).setValue(0);
        this.Q2 = false;
        ld ldVar = new ld(15, false, false, false);
        kotlinx.coroutines.flow.q0 q0Var4 = this.n2;
        q0Var4.getClass();
        q0Var4.l(null, ldVar);
        Boolean bool = Boolean.FALSE;
        kotlinx.coroutines.flow.q0 q0Var5 = this.p2;
        q0Var5.getClass();
        q0Var5.l(null, bool);
        o4();
        this.T2.clear();
        dVar.F();
        this.s.F();
        if (widgetListLoadSource == widgetListLoadSource2 || widgetListLoadSource == WidgetListLoadSource.Retry) {
            Y3();
        }
    }

    public final String a4() {
        String str;
        Restaurant restaurantA = this.f35376h.a();
        MenuType menuType = restaurantA != null ? restaurantA.menuType : null;
        int i2 = menuType == null ? -1 : nb.f35310d[menuType.ordinal()];
        if (i2 == 1) {
            str = "swiggy_cafe";
        } else {
            if (i2 != 2) {
                return "";
            }
            str = "swiggy_daily";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("category", str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            return string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("DishUtils", e2);
            return "{}";
        }
    }

    public final void b4(int i2) {
        m8 m8Var = (m8) this.r2.getValue();
        if (m8Var.f35242a.isEmpty()) {
            return;
        }
        int i3 = m8Var.b;
        int i4 = kotlin.collections.a0.i(m8Var.f35242a);
        int i5 = 0;
        if (i4 >= 0 && (i2 <= 0 || i3 < i4)) {
            if (i2 > 0) {
                i5 = i3 + 1;
            } else if (i3 > 0) {
                i5 = i3 - 1;
            }
        }
        P3(m8Var, i5);
        A4();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    public final void c4() {
        Restaurant restaurantA;
        androidx.browser.customtabs.d dVar = this.H;
        MenuRoute menuRoute = (MenuRoute) dVar.f896c;
        String str = menuRoute.Y;
        if (str == null) {
            str = menuRoute.F;
            if (str == null) {
                str = "";
            }
        } else {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                str = menuRoute.F;
                if (str == null) {
                    str = "";
                }
            }
        }
        boolean z = false;
        if (StringsKt.K(str, "meta-brandverse", false) && !dVar.b) {
            in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) dVar.f898e;
            kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
            Map mapQ = androidx.compose.ui.unit.a.q("deeplink", str);
            kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
            rVar2.getClass();
            kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
            aVar.a(aVar.f(9999, "menu", "realtime_deeplink_instrumentation", "back_press", rVar2.d(new kotlinx.serialization.internal.r0(z1Var, z1Var), mapQ)));
        }
        if (((m8) this.r2.getValue()).f35243c) {
            x4(false);
            return;
        }
        if (!Intrinsics.e(this.f35370a.f34500f, "similar_restaurants") && (restaurantA = this.f35376h.a()) != null) {
            oc ocVar = this.z;
            in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar = ocVar.f35337c.f84375d;
            if (eVar == null || !((pc) ocVar.n.f87960a.getValue()).f35383c) {
                eVar = null;
            }
            in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar2 = ((eVar != null ? eVar.getLatitude() : null) == null || eVar.getLongitude() == null) ? null : new in.swiggy.android.tejas.commons.oldapi.models.restaurant.e(eVar.getLatitude(), eVar.getLongitude());
            String string = this.F.getString("android_food_similar_rest_cache_enabled_v2", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            if (com.facebook.appevents.j.O(string != null ? string : "", false) && com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) this.f35380l).b("food_similar_rest_cache_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false)) {
                z = true;
            }
            this.x.c(restaurantA, eVar2, new in.swiggy.android.mxn.feature.menu.model.a(null, kotlin.collections.p0.i(new Pair("is_cache_enabled", Boolean.valueOf(z)), new Pair("is_cache_expired", Boolean.FALSE))));
        }
        this.f35371c.f69854a.a(in.swiggy.android.widget.compose.kit.d1.f69865a);
    }

    public final void d4() {
        if (!this.l3) {
            in.swiggy.android.widget.list.paging.c0 c0Var = this.y1;
            if (!((Boolean) c0Var.F.f87960a.getValue()).booleanValue() && this.C0 != null) {
                this.B3 = false;
                this.r.v(true);
                this.g1 = true;
                ((androidx.compose.runtime.w2) this.U).setValue(Boolean.TRUE);
                this.e1 = false;
                c0Var.j();
                return;
            }
        }
        this.B3 = true;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x015f  */
    /* JADX WARN: Code duplicated, block: B:133:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:208:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:275:0x0449  */
    /* JADX WARN: Code duplicated, block: B:379:0x0647  */
    /* JADX WARN: Code duplicated, block: B:384:0x0662  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:75:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:76:0x0100  */
    /* JADX WARN: Code duplicated, block: B:78:0x0103  */
    /* JADX WARN: Code duplicated, block: B:79:0x0108  */
    /* JADX WARN: Code duplicated, block: B:82:0x0111  */
    /* JADX WARN: Code duplicated, block: B:83:0x0119  */
    /* JADX WARN: Code duplicated, block: B:85:0x011d  */
    @Override // in.swiggy.android.widget.list.paging.i0
    public final void e3(ListingCardEntity listingCardEntity, in.swiggy.android.widget.list.paging.i iVar) {
        GridEntity gridEntity;
        GridWidgetItem widgetItem;
        GridDishFirstSection gridDishFirstSection;
        DishCollectionType dishCollectionType;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Map<String, String> mapC;
        ExpectationNotifier expectationNotifier;
        IconData icon;
        String strG;
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.a aVarK;
        long jLongValue;
        c8 c8Var;
        CardGrid data;
        RestaurantEntity restaurantEntity;
        Restaurant data2;
        listingCardEntity.getClass();
        this.M2++;
        jf jfVar = this.f35372d;
        jfVar.getClass();
        in.swiggy.android.menucommons.datamodel.h1 h1Var = jfVar.f35136a;
        hf hfVarA = jf.a(listingCardEntity);
        if (hfVarA != null) {
            jfVar.b(hfVarA.f35018a);
            Relevance relevance = hfVarA.b;
            if (relevance != null && (restaurantEntity = h1Var.f56064a) != null && (data2 = restaurantEntity.getData()) != null) {
                data2.relevance = relevance;
            }
        } else {
            h1Var.b(listingCardEntity);
        }
        boolean z6 = listingCardEntity instanceof GridEntity;
        GridEntity gridEntity2 = z6 ? (GridEntity) listingCardEntity : null;
        GridWidgetItem widgetItem2 = (gridEntity2 == null || (data = gridEntity2.getData()) == null) ? null : data.getWidgetItem();
        GridSimilarRestaurantSection gridSimilarRestaurantSection = widgetItem2 instanceof GridSimilarRestaurantSection ? (GridSimilarRestaurantSection) widgetItem2 : null;
        in.swiggy.android.menucommons.datamodel.h1 h1Var2 = this.f35376h;
        if (gridSimilarRestaurantSection != null) {
            Restaurant restaurantA = h1Var2.a();
            gridSimilarRestaurantSection.setAnchorRestId(restaurantA != null ? restaurantA.mId : null);
        }
        WidgetListLoadSource widgetListLoadSource = iVar.f74681a;
        if (widgetListLoadSource == WidgetListLoadSource.Initial || widgetListLoadSource == WidgetListLoadSource.Retry) {
            String strB = ((in.swiggy.android.repositories.saveablecontexts.h) this.f35380l).b("bysf_auto_scroll", "v3");
            if (!strB.equals("v3") && !h1Var2.f56068f) {
                boolean z7 = listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d;
                jd jdVar = this.Z;
                if (z7) {
                    in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar = (in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity;
                    Integer numK = dVar.c().k();
                    if ((numK != null ? numK.intValue() : 0) > 0) {
                        String widgetId = dVar.getWidgetId();
                        in.swiggy.android.tejas.feature.menu.header.model.d dVarG = dVar.c().g();
                        String strD = (dVarG == null || (cVarA2 = dVarG.a()) == null) ? null : cVarA2.d();
                        if (!(strD == null || StringsKt.T(strD))) {
                            widgetId = null;
                        }
                        in.swiggy.android.tejas.feature.menu.header.model.d dVarG2 = dVar.c().g();
                        jdVar.a(1, widgetId, (dVarG2 == null || (cVarA = dVarG2.a()) == null) ? null : cVarA.d());
                    } else if (z6) {
                        gridEntity = (GridEntity) listingCardEntity;
                        widgetItem = gridEntity.getData().getWidgetItem();
                        if (widgetItem instanceof GridDishFirstSection) {
                            gridDishFirstSection = (GridDishFirstSection) widgetItem;
                        } else {
                            gridDishFirstSection = null;
                        }
                        if (gridDishFirstSection != null) {
                            dishCollectionType = gridDishFirstSection.getDishCollectionType();
                        } else {
                            dishCollectionType = null;
                        }
                        if (Intrinsics.e(dishCollectionType, DishCollectionType.DISH_COLLECTION_TYPE_REORDER.INSTANCE)) {
                            jdVar.a(2, gridEntity.getWidgetId(), null);
                        } else if ((listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b) && strB.equals("v2")) {
                            jdVar.a(0, ((in.swiggy.android.tejas.feature.menu.reorder.model.b) listingCardEntity).getWidgetId(), null);
                        }
                    } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b) {
                        jdVar.a(0, ((in.swiggy.android.tejas.feature.menu.reorder.model.b) listingCardEntity).getWidgetId(), null);
                    }
                } else if (z6) {
                    gridEntity = (GridEntity) listingCardEntity;
                    widgetItem = gridEntity.getData().getWidgetItem();
                    if (widgetItem instanceof GridDishFirstSection) {
                        gridDishFirstSection = (GridDishFirstSection) widgetItem;
                    } else {
                        gridDishFirstSection = null;
                    }
                    if (gridDishFirstSection != null) {
                        dishCollectionType = gridDishFirstSection.getDishCollectionType();
                    } else {
                        dishCollectionType = null;
                    }
                    if (Intrinsics.e(dishCollectionType, DishCollectionType.DISH_COLLECTION_TYPE_REORDER.INSTANCE)) {
                        jdVar.a(2, gridEntity.getWidgetId(), null);
                    } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b) {
                        jdVar.a(0, ((in.swiggy.android.tejas.feature.menu.reorder.model.b) listingCardEntity).getWidgetId(), null);
                    }
                } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b) {
                    jdVar.a(0, ((in.swiggy.android.tejas.feature.menu.reorder.model.b) listingCardEntity).getWidgetId(), null);
                }
            }
        }
        int i2 = iVar.b;
        kotlinx.coroutines.flow.q0 q0Var = this.r2;
        if (i2 == 0 && !this.l3 && (aVarK = s0.K(listingCardEntity)) != null) {
            Long imageMaxDuration = aVarK.getImageMaxDuration();
            long jLongValue2 = 0;
            if (imageMaxDuration == null) {
                jLongValue = 5000;
            } else {
                if (imageMaxDuration.longValue() <= 0) {
                    imageMaxDuration = null;
                }
                if (imageMaxDuration != null) {
                    jLongValue = imageMaxDuration.longValue() * 1000;
                } else {
                    jLongValue = 5000;
                }
            }
            long j2 = jLongValue;
            Long lottieMaxDuration = aVarK.getLottieMaxDuration();
            if (lottieMaxDuration != null) {
                if (lottieMaxDuration.longValue() <= 0) {
                    lottieMaxDuration = null;
                }
                if (lottieMaxDuration != null) {
                    jLongValue2 = lottieMaxDuration.longValue() * 1000;
                }
            }
            long j3 = jLongValue2;
            List info = aVarK.getInfo();
            if (info == null) {
                info = EmptyList.f87280a;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : info) {
                if (obj instanceof GridImageItem) {
                    GridImageItem gridImageItem = (GridImageItem) obj;
                    String imageId = gridImageItem.getImageId();
                    if (StringsKt.T(imageId)) {
                        imageId = null;
                    }
                    if (imageId != null) {
                        String id = gridImageItem.getId();
                        if (StringsKt.T(id)) {
                            id = "brand_page_image_".concat(imageId);
                        }
                        String str = id;
                        MenuBrandPageMediaType menuBrandPageMediaType = MenuBrandPageMediaType.Image;
                        String altText = gridImageItem.getAltText();
                        c8Var = new c8(str, menuBrandPageMediaType, imageId, null, altText == null ? "" : altText, j2, j2, 904);
                    } else {
                        c8Var = null;
                    }
                } else if (obj instanceof RemoteLottieEntity) {
                    RemoteLottieEntity remoteLottieEntity = (RemoteLottieEntity) obj;
                    String lottieUrl = remoteLottieEntity.getData().getLottieUrl();
                    if (StringsKt.T(lottieUrl)) {
                        lottieUrl = null;
                    }
                    if (lottieUrl != null) {
                        String id2 = remoteLottieEntity.getData().getId();
                        if (StringsKt.T(id2)) {
                            id2 = "brand_page_lottie_".concat(lottieUrl);
                        }
                        String str2 = id2;
                        MenuBrandPageMediaType menuBrandPageMediaType2 = MenuBrandPageMediaType.Lottie;
                        String thumbnail = remoteLottieEntity.getData().getThumbnail();
                        String str3 = thumbnail == null ? "" : thumbnail;
                        AccessibilityData accessibility = remoteLottieEntity.getData().getAccessibility();
                        String altText2 = accessibility != null ? accessibility.getAltText() : null;
                        c8Var = new c8(str2, menuBrandPageMediaType2, lottieUrl, str3, altText2 == null ? "" : altText2, j3, 0L, 896);
                    } else {
                        c8Var = null;
                    }
                } else {
                    c8Var = null;
                }
                if (c8Var != null) {
                    arrayList.add(c8Var);
                }
            }
            if (!arrayList.isEmpty()) {
                m8 m8Var = new m8(62, arrayList);
                q0Var.getClass();
                q0Var.l(null, m8Var);
                this.o3 = false;
                this.p3 = false;
            }
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.filter.model.b) {
            this.Q2 = true;
        }
        boolean z8 = listingCardEntity instanceof RestaurantEntity;
        RestaurantEntity restaurantEntityE = z8 ? (RestaurantEntity) listingCardEntity : listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.header.model.f ? ((in.swiggy.android.tejas.feature.menu.header.model.f) listingCardEntity).a().e() : null;
        oc ocVar = this.z;
        if (restaurantEntityE != null) {
            Boolean bool = Boolean.TRUE;
            kotlinx.coroutines.flow.q0 q0Var2 = this.p2;
            q0Var2.getClass();
            q0Var2.l(null, bool);
            this.v.h(restaurantEntityE.getData());
            String str4 = restaurantEntityE.getData().mId;
            t9 t9Var = this.f35374f;
            t9Var.getClass();
            if (str4 == null) {
                str4 = "";
            }
            if (!Intrinsics.e(t9Var.f35616g, str4)) {
                t9Var.f35616g = str4;
                t9Var.a();
            }
            Restaurant data3 = restaurantEntityE.getData();
            List<ExpectationNotifier> list = data3.expectationNotifiers;
            if (list == null || (expectationNotifier = (ExpectationNotifier) CollectionsKt.firstOrNull(list)) == null || (icon = expectationNotifier.getIcon()) == null || !icon.getClickable()) {
                z5 = false;
            } else {
                FasterOutletBanner fasterOutletBanner = data3.fasterOutletBanner;
                if ((fasterOutletBanner != null ? fasterOutletBanner.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HALF_CARD) {
                    z5 = false;
                } else {
                    FasterOutletBanner fasterOutletBanner2 = data3.fasterOutletBanner;
                    if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : null) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION || (!((strG = ocVar.g()) == null || strG.length() == 0) || this.f35370a.Q)) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                }
            }
            com.airbnb.lottie.compose.a.B(z5, this.Q, null);
            kotlinx.coroutines.flow.q0 q0Var3 = this.u2;
            wb wbVarA = wb.a((wb) q0Var3.getValue(), false, false, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Intrinsics.e(restaurantEntityE.getData().isGuiltFreeBrand, bool), null, 191);
            q0Var3.getClass();
            q0Var3.l(null, wbVarA);
            this.y.f35640h = restaurantEntityE.getData();
            String str5 = restaurantEntityE.getData().mId;
            if (str5 == null) {
                str5 = "";
            }
            this.m3 = str5;
            AnalyticsData analyticsData = listingCardEntity.getAnalyticsData();
            if (analyticsData == null || (mapC = analyticsData.getExtraData()) == null) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata = listingCardEntity.getContextMetadata();
                String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                String widgetId2 = z8 ? ((RestaurantEntity) listingCardEntity).getWidgetId() : listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.header.model.f ? ((in.swiggy.android.tejas.feature.menu.header.model.f) listingCardEntity).getWidgetId() : "null";
                aVar.getClass();
                mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId2);
            }
            this.n3 = mapC;
            if (!((m8) q0Var.getValue()).f35242a.isEmpty() && !this.o3) {
                this.o3 = true;
                String str6 = this.m3;
                Map map = this.n3;
                in.swiggy.android.analytics.interfaces.a aVar2 = this.p;
                aVar2.a(aVar2.v(0, "menu", "impression-brand-page", str6, map));
            }
        }
        Restaurant restaurantA2 = h1Var2.a();
        if (restaurantA2 != null) {
            String str7 = restaurantA2.mId;
            if (str7 == null) {
                str7 = "";
            }
            if (str7.equals(this.N2)) {
                restaurantA2 = null;
            }
            if (restaurantA2 != null) {
                String str8 = restaurantA2.mId;
                if (str8 == null) {
                    str8 = "";
                }
                this.N2 = str8;
                RestaurantEntity restaurantEntity2 = h1Var2.f56064a;
                in.swiggy.android.tejas.commons.oldapi.models.restaurant.c groupCartData = restaurantEntity2 != null ? restaurantEntity2.getGroupCartData() : null;
                in.swiggy.grouporder.analytics.a aVar3 = ocVar.f35345k;
                in.swiggy.android.commons.utils.a aVar4 = ocVar.f35344j;
                in.swiggy.android.repositories.interfaces.a aVar5 = ocVar.f35343i;
                kotlinx.coroutines.flow.q0 q0Var4 = ocVar.f35347m;
                in.swiggy.grouporder.m mVar = ocVar.b;
                ocVar.q = restaurantA2;
                ocVar.f35342h.b = restaurantA2;
                in.swiggy.grouporder.a aVar6 = ocVar.f35337c;
                aVar6.f84376e = restaurantA2.mId;
                boolean z9 = Intrinsics.e(restaurantA2.hideGroupOrder, Boolean.FALSE) && mVar.k() && ((in.swiggy.android.repositories.saveablecontexts.f) aVar5).T() && !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar4).a());
                if (((pc) q0Var4.getValue()).f35383c) {
                    z4 = true;
                } else {
                    Boolean bool2 = restaurantA2.hideGroupOrder;
                    if ((bool2 != null ? bool2.booleanValue() : false) || !mVar.k() || !((in.swiggy.android.repositories.saveablecontexts.f) aVar5).T() || com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar4).a())) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                }
                q0Var4.l(null, pc.a((pc) q0Var4.getValue(), z9, z4, false, false, null, null, 0, false, 252));
                mc mcVar = groupCartData != null ? new mc(groupCartData.getStatusCode(), groupCartData.getGroupUserType(), groupCartData.getStatusMessage()) : null;
                if (!ocVar.B || !Intrinsics.e(mcVar, ocVar.C)) {
                    ocVar.B = true;
                    ocVar.C = mcVar;
                    Integer statusCode = groupCartData != null ? groupCartData.getStatusCode() : null;
                    if (statusCode != null && statusCode.intValue() == 0) {
                        GroupUserType groupUserType = groupCartData.getGroupUserType();
                        int i3 = groupUserType == null ? -1 : nc.f35311a[groupUserType.ordinal()];
                        if (i3 == 1) {
                            ocVar.e(groupCartData, true);
                        } else if (i3 != 2) {
                            ocVar.l();
                            ocVar.n();
                        } else {
                            ocVar.e(groupCartData, false);
                        }
                    } else if (statusCode != null && statusCode.intValue() == 87) {
                        ocVar.n();
                    } else if (statusCode != null && statusCode.intValue() == 94) {
                        String statusMessage = groupCartData.getStatusMessage();
                        if (statusMessage == null) {
                            statusMessage = "";
                        }
                        if (StringsKt.T(statusMessage)) {
                            statusMessage = ocVar.h();
                        }
                        oc.o(ocVar, statusMessage, false);
                    } else if (statusCode != null) {
                        oc.o(ocVar, ocVar.h(), false);
                    }
                }
                if (!ocVar.y && z9 && !((pc) q0Var4.getValue()).f35383c && restaurantA2.q() && restaurantA2.menuType != MenuType.HOMESTYLE_FOOD && mVar.b()) {
                    ocVar.y = true;
                    SharedPreferences sharedPreferences = mVar.f84530f;
                    com.facebook.appevents.internal.e.P(sharedPreferences, "group_cart_menu_header_ftue", String.valueOf(com.facebook.appevents.j.S(-1, sharedPreferences.getString("group_cart_menu_header_ftue", "0")) + 1));
                    String str9 = restaurantA2.mId;
                    if (str9 == null) {
                        str9 = "";
                    }
                    aVar3.getClass();
                    in.swiggy.android.analytics.interfaces.a aVar7 = aVar3.f84381a;
                    aVar7.a(aVar7.q("menu", "impression-grp-order-ftue", "grp-order-ftue", "-", in.swiggy.grouporder.analytics.a.b(aVar3, str9)));
                    aVar6.f84380i = true;
                    q0Var4.l(null, pc.a((pc) q0Var4.getValue(), false, false, false, false, null, null, 0, true, 127));
                }
                if (!ocVar.A && !((pc) q0Var4.getValue()).f35383c && mVar.k() && ((in.swiggy.android.repositories.saveablecontexts.f) aVar5).T()) {
                    ocVar.A = true;
                    String str10 = restaurantA2.mId;
                    String str11 = str10 != null ? str10 : "";
                    aVar3.getClass();
                    in.swiggy.android.analytics.interfaces.a aVar8 = aVar3.f84381a;
                    aVar8.a(aVar8.q("menu", "impression-grp-order", "grp-order-button", "-", in.swiggy.grouporder.analytics.a.b(aVar3, str11)));
                }
            }
        }
        if (((Boolean) this.y3.getF87262a()).booleanValue()) {
            kotlin.collections.f0.u(s0.C(listingCardEntity), this.R2);
        }
        if (((Boolean) this.v3.getF87262a()).booleanValue()) {
            kotlin.collections.f0.u(s0.B(listingCardEntity), this.S2);
        }
        for (ListingMenuItem listingMenuItem : s0.A(listingCardEntity, null)) {
            String str12 = listingMenuItem.getMenuItem().mId;
            if (str12 != null) {
                if (StringsKt.T(str12)) {
                    str12 = null;
                }
                if (str12 != null) {
                    this.T2.put(str12, listingMenuItem);
                }
            }
        }
        C4();
        Restaurant restaurantA3 = h1Var2.a();
        boolean zE = restaurantA3 != null ? Intrinsics.e(restaurantA3.disableSearch, Boolean.TRUE) : false;
        if (restaurantA3 != null) {
            z = true;
            boolean z10 = restaurantA3.p();
            if (this.Q2) {
                z2 = false;
                if (!com.facebook.appevents.j.O(this.f35378j.getValue("android_enable_irctc_menu_search"), com.facebook.appevents.j.O("true", false)) && !zE && !z10) {
                    z3 = z;
                }
                ld ldVar = new ld(2, z3, W3(), com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.f35379k).a()));
                kotlinx.coroutines.flow.q0 q0Var5 = this.n2;
                q0Var5.getClass();
                q0Var5.l(null, ldVar);
            }
            z2 = false;
            z3 = z2;
            ld ldVar2 = new ld(2, z3, W3(), com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.f35379k).a()));
            kotlinx.coroutines.flow.q0 q0Var6 = this.n2;
            q0Var6.getClass();
            q0Var6.l(null, ldVar2);
        }
        z = true;
        if (this.Q2) {
            z2 = false;
            if (!com.facebook.appevents.j.O(this.f35378j.getValue("android_enable_irctc_menu_search"), com.facebook.appevents.j.O("true", false))) {
            }
            ld ldVar3 = new ld(2, z3, W3(), com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.f35379k).a()));
            kotlinx.coroutines.flow.q0 q0Var7 = this.n2;
            q0Var7.getClass();
            q0Var7.l(null, ldVar3);
        }
        z2 = false;
        z3 = z2;
        ld ldVar4 = new ld(2, z3, W3(), com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.f35379k).a()));
        kotlinx.coroutines.flow.q0 q0Var8 = this.n2;
        q0Var8.getClass();
        q0Var8.l(null, ldVar4);
    }

    public final void e4(in.swiggy.android.widget.compose.kit.r0 r0Var) {
        in.swiggy.android.widget.compose.kit.h0 h0Var;
        kotlinx.coroutines.flow.p0 p0Var;
        in.swiggy.android.widget.compose.kit.c2 c2Var;
        String str;
        String str2;
        jd jdVar = this.Z;
        kotlinx.coroutines.flow.q0 q0Var = jdVar.f35127d;
        kd kdVar = (kd) q0Var.getValue();
        String str3 = null;
        if (kdVar != null && (r0Var == null || r0Var.f69951a.f69844a == kdVar.f35163a.f69844a)) {
            q0Var.k(null);
            jdVar.f35131h = true;
        } else {
            kdVar = null;
        }
        if (kdVar == null) {
            return;
        }
        if (kdVar.b == MenuInitialFocusSource.Explicit && r0Var != null) {
            int i2 = r0Var.b;
            String str4 = kdVar.f35163a.b;
            if (str4 != null) {
                IFeatureFlags iFeatureFlags = this.f35378j;
                iFeatureFlags.getClass();
                in.swiggy.android.repositories.interfaces.b bVar = this.f35380l;
                bVar.getClass();
                boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_skip_to_dish_page"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                boolean zEquals = ((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("search_skip_dish_add", "dish_page").equals("menu_page_with_cross_sell");
                if (zO && zEquals && (h0Var = (in.swiggy.android.widget.compose.kit.h0) CollectionsKt.W(i2, (List) this.X1.f87960a.getValue())) != null && (p0Var = h0Var.f69889a) != null && (c2Var = (in.swiggy.android.widget.compose.kit.c2) p0Var.getValue()) != null) {
                    if (c2Var instanceof in.swiggy.android.widget.dish.compose.kit.b0) {
                        str2 = ((in.swiggy.android.widget.dish.compose.kit.b0) c2Var).f70854d;
                    } else if (c2Var instanceof in.swiggy.android.widget.grid.compose.i1) {
                        str2 = ((in.swiggy.android.widget.grid.compose.i1) c2Var).f71619c;
                    } else if (c2Var instanceof in.swiggy.android.widget.menu.vertical.item.compose.kit.e) {
                        str2 = ((in.swiggy.android.widget.menu.vertical.item.compose.kit.e) c2Var).f75854c;
                    } else {
                        String strK = c2Var.k();
                        strK.getClass();
                        if (Intrinsics.e(c2Var.i(), "MenuReorderUiItem") && Intrinsics.e(c2Var.k(), strK)) {
                            str3 = strK;
                        }
                        if (str3 != null) {
                            str = str3;
                            int i3 = i2 + 1;
                            in.swiggy.android.widget.menu.cross.sell.compose.factory.d dVar = this.r;
                            dVar.getClass();
                            str.getClass();
                            dVar.H = new in.swiggy.android.widget.menu.cross.sell.compose.factory.h(str4, str, null, false, i3, null, false);
                            dVar.g();
                        }
                    }
                    str = str2;
                    int i4 = i2 + 1;
                    in.swiggy.android.widget.menu.cross.sell.compose.factory.d dVar2 = this.r;
                    dVar2.getClass();
                    str.getClass();
                    dVar2.H = new in.swiggy.android.widget.menu.cross.sell.compose.factory.h(str4, str, null, false, i4, null, false);
                    dVar2.g();
                }
            }
        }
        this.y.c();
    }

    public final void f4(Set set) {
        in.swiggy.android.tejas.feature.listing.l lVar;
        List listI;
        boolean z;
        Relevance relevance;
        set.getClass();
        if (Intrinsics.e(this.p0, set)) {
            return;
        }
        Set set2 = this.p0;
        if (set2 == null) {
            set2 = EmptySet.f87282a;
        }
        xb xbVar = this.c1;
        if (xbVar != null) {
            ac acVarJ = w9.j(xbVar, set2);
            ac acVarJ2 = w9.j(xbVar, set);
            MenuDietaryFilterPreference menuDietaryFilterPreference = acVarJ2.f34649a;
            if (acVarJ.f34649a != menuDietaryFilterPreference) {
                ef efVar = (ef) this.I2.getF87262a();
                efVar.getClass();
                menuDietaryFilterPreference.getClass();
                int i2 = efVar.f34881d.i(menuDietaryFilterPreference.getRestaurantContextFilterType());
                if (efVar.b) {
                    List list = xbVar.f35904a;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                            in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) it.next();
                            if (cVar.getFilterType().isVegToggle() && cVar.getIsSelected()) {
                                z = true;
                                break;
                            }
                        }
                    } else {
                        z = false;
                        break;
                    }
                    gf gfVar = efVar.f34880c;
                    MenuToggleIdentifier menuToggleIdentifier = (!z || menuDietaryFilterPreference == MenuDietaryFilterPreference.VEG || i2 <= gfVar.b) ? (z || menuDietaryFilterPreference != MenuDietaryFilterPreference.VEG || i2 < gfVar.f34984a) ? null : MenuToggleIdentifier.VEG_SET : MenuToggleIdentifier.VEG_UNSET;
                    if (menuToggleIdentifier != null && (relevance = xbVar.f35905c) != null) {
                        kotlinx.coroutines.n.w(efVar.f34879a, null, null, new MenuProgressiveProfilingController$onDietaryPreferenceChanged$1(efVar, relevance, menuToggleIdentifier, null), 3);
                    }
                }
            }
            boolean z2 = acVarJ.b;
            boolean z3 = acVarJ2.b;
            if (z2 != z3) {
                in.swiggy.android.repositories.saveablecontexts.d dVar = this.t;
                if (z3) {
                    dVar.f62839h = 0;
                } else {
                    dVar.f62839h++;
                }
            }
        }
        this.p0 = set;
        this.f35371c.f69854a.a(new in.swiggy.android.widget.compose.kit.m1(set));
        this.l3 = true;
        this.C2.a(MenuFilterResultsAnimation.HOLD);
        in.swiggy.android.tejas.h hVar = this.C0;
        if (hVar != null && (lVar = (in.swiggy.android.tejas.feature.listing.l) hVar.c()) != null && (listI = lVar.i()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listI) {
                if (obj instanceof in.swiggy.android.tejas.feature.menu.filter.model.b) {
                    arrayList.add(obj);
                }
            }
            ArrayList<in.swiggy.android.tejas.feature.menu.vegfilter.model.c> arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                kotlin.collections.f0.u(((in.swiggy.android.tejas.feature.menu.filter.model.b) it2.next()).a().b(), arrayList2);
            }
            if (!arrayList2.isEmpty()) {
                loop3: for (in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar2 : arrayList2) {
                    if (cVar2.getDisableCrossSellOnSelection()) {
                        Set set3 = set;
                        if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                            Iterator it3 = set3.iterator();
                            while (it3.hasNext()) {
                                if (w9.g(cVar2, (String) it3.next())) {
                                    this.r.v(true);
                                    break loop3;
                                }
                            }
                        }
                    }
                }
            }
        }
        this.e1 = this.C0 != null;
        kotlinx.coroutines.u1 u1Var = this.A0;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.A0 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuComposeViewModel$onMenuFiltersChanged$1(this, null), 3);
    }

    public final void g4() {
        if (this.i3) {
            this.i3 = false;
            this.f35374f.f35618i = false;
            this.O.a(jg.f35138a);
            this.I.f40150i.b("menu");
            this.X.f35646a.t();
            aa aaVar = this.W;
            aaVar.p = false;
            kotlinx.coroutines.u1 u1Var = aaVar.f34642k;
            if (u1Var != null) {
                u1Var.e(null);
            }
            aaVar.f34642k = null;
            tb tbVar = this.y;
            tbVar.f35644l = false;
            kotlinx.coroutines.u1 u1Var2 = tbVar.f35641i;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            n4();
            oc ocVar = this.z;
            ocVar.v = false;
            ocVar.q(false);
            kotlinx.coroutines.u1 u1Var3 = this.h3;
            if (u1Var3 != null) {
                u1Var3.e(null);
            }
            this.h3 = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0202  */
    /* JADX WARN: Code duplicated, block: B:103:0x020c  */
    /* JADX WARN: Code duplicated, block: B:12:0x003f  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:59:0x0154  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void h4() {
        String strConcat;
        String str;
        Object[] objArr;
        String strD;
        x9 x9Var;
        if (this.i3) {
            return;
        }
        this.i3 = true;
        in.swiggy.android.analytics.gtm.b.d("menu");
        this.f35374f.f35618i = true;
        in.swiggy.android.dagger.p7 p7Var = this.I;
        p7Var.f40150i.a("menu");
        in.swiggy.android.analytics.gtm.b.d("menu");
        boolean z = false;
        z = false;
        if (p7Var.f40152k.equals("-")) {
            strConcat = in.swiggy.android.analytics.gtm.b.f30011c;
            strConcat.getClass();
        } else {
            String str2 = p7Var.f40152k;
            if (StringsKt.K(str2, "com.whatsapp", false)) {
                strConcat = "whatsapp";
            } else if (StringsKt.K(str2, "com.facebook", false)) {
                strConcat = "facebook";
            } else if (StringsKt.K(str2, "com.instagram", false)) {
                strConcat = "instagram";
            } else if (StringsKt.K(str2, "com.telegram", false)) {
                strConcat = "facebook";
            } else if (StringsKt.K(str2, "com.signal", false)) {
                strConcat = "instagram";
            } else {
                strConcat = "other~".concat(str2);
            }
        }
        p7Var.f40152k = strConcat;
        in.swiggy.android.analytics.interfaces.a aVar = p7Var.f40144c;
        Restaurant restaurantA = p7Var.f40149h.a();
        if (restaurantA == null || (str = restaurantA.mId) == null) {
            str = p7Var.f40143a.f34496a;
        }
        aVar.p(aVar.f(9999, "menu", "-", str, p7Var.f40152k));
        aa aaVar = this.W;
        if (!aaVar.p) {
            aaVar.p = true;
            if (!aaVar.w && (x9Var = aaVar.f34644m) != null) {
                aaVar.h(x9Var);
                if (((in.swiggy.android.widget.menu.header.compose.kit.a) aaVar.f34640i.getValue()).b) {
                    aaVar.f();
                }
            }
        }
        td tdVar = this.X;
        tdVar.f35646a.g(new a8(26), new MenuMatchHourCoordinator$observeMatchState$2(1, tdVar, td.class, "showMatchHour", "showMatchHour(Lin/swiggy/matchhours_kit/state/MatchState;)V", 0), null);
        tdVar.f35646a.k();
        q8 q8Var = this.v;
        z7 z7Var = q8Var.f35457g;
        boolean zO = com.facebook.appevents.j.O(z7Var.f35970c.getValue("wp_menu_progress_bar_refresh_on_resume"), true);
        Restaurant restaurant = z7Var.p;
        ICartService iCartServiceD = z7Var.d();
        androidx.compose.foundation.pager.s sVar = new androidx.compose.foundation.pager.s(zO, restaurant, z7Var, 2);
        iCartServiceD.getClass();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartServiceD.getCart();
        if (cart == null) {
            iCartServiceD.setOnCartChangedListener(new in.swiggy.android.cartkit.a(iCartServiceD, new com.moengage.pushbase.internal.action.b(iCartServiceD, sVar, z, 29), z ? 1 : 0));
        } else {
            sVar.invoke(cart);
        }
        this.y.f35644l = true;
        pd pdVar = this.b;
        String str3 = pdVar.f35390c;
        in.swiggy.android.dagger.v7 v7Var = this.f35375g;
        IFeatureFlags iFeatureFlags = v7Var.f40443a;
        in.swiggy.android.apputils.c0 c0Var = v7Var.b;
        Object[] objArr2 = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_menu_refresh_kill_switch"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && Intrinsics.e(c0Var.f30303g, Boolean.TRUE) && str3 != null && str3.equals(c0Var.f30304h);
        if (objArr2 != false) {
            c0Var.f30303g = Boolean.FALSE;
            c0Var.f30304h = null;
        }
        String str4 = pdVar.f35390c;
        if (q8Var.q) {
            q8Var.q = false;
            in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = q8Var.c().getCart();
            if (cart2 != null && cart2.W() && Intrinsics.e(cart2.g0(), str4)) {
                objArr = true;
            } else {
                objArr = false;
            }
        } else {
            objArr = false;
        }
        if (objArr2 != false || objArr != false) {
            r4();
        }
        q4();
        X3();
        oc ocVar = this.z;
        ocVar.v = true;
        in.swiggy.grouporder.a aVar2 = ocVar.f35337c;
        in.swiggy.grouporder.m mVar = ocVar.b;
        kotlinx.coroutines.flow.q0 q0Var = ocVar.f35347m;
        pc pcVar = (pc) q0Var.getValue();
        String str5 = pcVar.f35386f;
        if (str5 != null) {
            if (StringsKt.T(str5)) {
                str5 = null;
            }
            if (str5 != null && pcVar.f35383c) {
                Pair pairD = mVar.d();
                Restaurant restaurant2 = ocVar.q;
                if (restaurant2 == null || (strD = restaurant2.mId) == null) {
                    strD = s0.D(ocVar.f35336a);
                }
                if (Intrinsics.e(pairD.f87263a, str5) && Intrinsics.e(pairD.b, strD)) {
                    z = true;
                }
                if (!mVar.f84534j.b && !aVar2.b.b && !z) {
                    ocVar.q(true);
                    ocVar.l();
                    aVar2.f84377f = null;
                    q0Var.l(null, pc.a((pc) q0Var.getValue(), false, false, false, false, null, null, 0, false, 159));
                    Function0 function0 = ocVar.p;
                    if (function0 != null) {
                        ((MenuComposeViewModel$1) function0).invoke();
                    }
                } else if (((pc) q0Var.getValue()).f35383c) {
                    ocVar.p();
                }
            } else if (((pc) q0Var.getValue()).f35383c) {
                ocVar.p();
            }
        } else if (((pc) q0Var.getValue()).f35383c && !mVar.i()) {
            ocVar.p();
        }
        B4();
    }

    public final void i4(MenuMicrophoneOrigin menuMicrophoneOrigin) {
        List listC;
        menuMicrophoneOrigin.getClass();
        int[] iArr = nb.b;
        int i2 = iArr[menuMicrophoneOrigin.ordinal()];
        if (i2 == 1) {
            kotlinx.coroutines.flow.q0 q0Var = this.f2;
            if (!((bg) q0Var.getValue()).f34705c || !((bg) q0Var.getValue()).f34706d) {
                return;
            }
        } else if (i2 == 2) {
            kotlinx.coroutines.flow.q0 q0Var2 = this.n2;
            if (!((ld) q0Var2.getValue()).f35214a || !((ld) q0Var2.getValue()).f35215c) {
                return;
            }
        } else {
            if (i2 != 3) {
                androidx.work.impl.model.p.j();
                return;
            }
            kotlinx.coroutines.flow.q0 q0Var3 = this.i2;
            if (!((vf) q0Var3.getValue()).f35810a || !((vf) q0Var3.getValue()).f35812d) {
                return;
            }
        }
        int[] iArr2 = qg.f35487a;
        int i3 = iArr2[menuMicrophoneOrigin.ordinal()];
        String str = "menu-search";
        if (i3 == 1) {
            listC = kotlin.collections.z.c(new og("menu", "menu_toolbar"));
        } else if (i3 == 2) {
            listC = kotlin.collections.a0.j(new og("menu", ""), new og("menu", "menu_toolbar"));
        } else {
            if (i3 != 3) {
                androidx.work.impl.model.p.j();
                return;
            }
            listC = kotlin.collections.z.c(new og("menu-search", "menu_toolbar"));
        }
        int i4 = iArr[menuMicrophoneOrigin.ordinal()];
        if (i4 == 1) {
            v4("menu landing search bar", "scrolled");
            w4((og) CollectionsKt.o0(listC));
        } else if (i4 == 2) {
            w4((og) CollectionsKt.U(listC));
            v4("menu landing search bar", "normal");
            w4((og) CollectionsKt.c0(listC));
        } else {
            if (i4 != 3) {
                androidx.work.impl.model.p.j();
                return;
            }
            w4((og) CollectionsKt.o0(listC));
        }
        int i5 = iArr2[menuMicrophoneOrigin.ordinal()];
        if (i5 == 1 || i5 == 2) {
            str = "menu";
        } else if (i5 != 3) {
            androidx.work.impl.model.p.j();
            return;
        }
        this.A2.a(new pg(str));
    }

    public final void j4() {
        R3();
        kotlinx.coroutines.flow.q0 q0Var = this.i2;
        vf vfVarA = vf.a((vf) q0Var.getValue(), false, "", null, false, false, of.f35350a, 12);
        q0Var.getClass();
        q0Var.l(null, vfVarA);
        S3();
        this.q3 = s0.F();
        this.r3 = MenuSearchInputSource.Typed;
        this.W2 = false;
        X3();
    }

    public final void k4(String str) {
        str.getClass();
        this.r3 = MenuSearchInputSource.Typed;
        String strI = kotlin.text.b0.I(50, str);
        kotlinx.coroutines.flow.q0 q0Var = this.i2;
        vf vfVarA = vf.a((vf) q0Var.getValue(), false, strI, null, false, false, null, 45);
        q0Var.getClass();
        q0Var.l(null, vfVarA);
        if (StringsKt.T(strI)) {
            this.q3 = s0.F();
            u4();
        }
        s4(true);
    }

    public final void l4(MenuToolbarSearchOrigin menuToolbarSearchOrigin) {
        String str;
        String str2;
        menuToolbarSearchOrigin.getClass();
        if (((bg) this.f2.getValue()).f34705c) {
            int[] iArr = nb.f35308a;
            int i2 = iArr[menuToolbarSearchOrigin.ordinal()];
            if (i2 == 1 || i2 == 2) {
                str = "menu header";
            } else {
                if (i2 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                str = "menu landing search bar";
            }
            int i3 = iArr[menuToolbarSearchOrigin.ordinal()];
            if (i3 == 1) {
                str2 = "normal";
            } else {
                if (i3 != 2 && i3 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                str2 = "scrolled";
            }
            m4(str, str2);
        }
    }

    public final void m4(String str, String str2) {
        v4(str, str2);
        R3();
        kotlinx.coroutines.flow.q0 q0Var = this.i2;
        vf vfVarA = vf.a((vf) q0Var.getValue(), true, "", null, false, false, of.f35350a, 12);
        q0Var.getClass();
        q0Var.l(null, vfVarA);
        S3();
        this.q3 = s0.F();
        this.r3 = MenuSearchInputSource.Typed;
        this.W2 = false;
        u4();
    }

    public final void n4() {
        kotlinx.coroutines.flow.q0 q0Var = this.r2;
        m8 m8VarA = m8.a((m8) q0Var.getValue(), null, 0, false, false, 0, 0, 55);
        q0Var.getClass();
        q0Var.l(null, m8VarA);
        A4();
    }

    public final void o4() {
        this.R2.clear();
        this.S2.clear();
        kotlinx.coroutines.u1 u1Var = this.b3;
        if (u1Var != null) {
            u1Var.e(null);
        }
        in.swiggy.localsearch.text.d dVar = this.c3;
        if (dVar != null) {
            dVar.b();
        }
        this.c3 = null;
        this.U2.clear();
        LinkedHashMap linkedHashMap = this.V2;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((kotlinx.coroutines.g1) it.next()).e(null);
        }
        linkedHashMap.clear();
        this.w2.k(EmptyList.f87280a);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.y1.e();
        td tdVar = this.X;
        tdVar.f35646a.t();
        tdVar.f35650f = null;
        tdVar.f35651g = false;
        tdVar.b.b();
        oc ocVar = this.z;
        ocVar.q(false);
        ocVar.b.f84534j.f(false);
        ocVar.f35337c.b.f(false);
        ocVar.o = null;
        ocVar.p = null;
        tb tbVar = this.y;
        kotlinx.coroutines.u1 u1Var = tbVar.f35641i;
        if (u1Var != null) {
            u1Var.e(null);
        }
        kotlinx.coroutines.u1 u1Var2 = tbVar.f35642j;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        tbVar.f35637e.k(null);
        tbVar.f35644l = false;
        tbVar.f35639g = null;
        U3();
        kotlinx.coroutines.u1 u1Var3 = this.e3;
        if (u1Var3 != null) {
            u1Var3.e(null);
        }
        kotlinx.coroutines.u1 u1Var4 = this.f3;
        if (u1Var4 != null) {
            u1Var4.e(null);
        }
        kotlinx.coroutines.u1 u1Var5 = this.b3;
        if (u1Var5 != null) {
            u1Var5.e(null);
        }
        in.swiggy.localsearch.text.d dVar = this.c3;
        if (dVar != null) {
            dVar.b();
        }
        if (this.t3) {
            this.f35377i.f();
        }
        kotlinx.coroutines.u1 u1Var6 = this.h3;
        if (u1Var6 != null) {
            u1Var6.e(null);
        }
        this.h3 = null;
        in.swiggy.android.dagger.m8 m8Var = this.A;
        m8Var.getClass();
        try {
            try {
                WebView webView = m8Var.f40007a;
                if (webView != null) {
                    webView.destroy();
                }
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("MenuCartPreheater", e2);
            }
            m8Var.f40007a = null;
            t9 t9Var = this.f35374f;
            kotlinx.coroutines.u1 u1Var7 = t9Var.f35619j;
            if (u1Var7 != null) {
                u1Var7.e(null);
            }
            t9Var.f35619j = null;
            kotlinx.coroutines.u1 u1Var8 = t9Var.f35620k;
            if (u1Var8 != null) {
                u1Var8.e(null);
            }
            t9Var.f35620k = null;
            t9Var.f35617h = null;
            t9Var.f35613d.f40714a.b();
            super.onCleared();
        } catch (Throwable th) {
            m8Var.f40007a = null;
            throw th;
        }
    }

    public final void p4(boolean z) {
        MenuRoute menuRoute = this.f35370a;
        String str = menuRoute.f34497c;
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                return;
            }
            kotlinx.coroutines.u1 u1Var = this.f3;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.f3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuComposeViewModel$resolveBrandAndLoad$1(this, str, null), 3);
            in.swiggy.android.tejas.feature.menu.swiggydirect.usecase.a aVar = this.f35377i;
            if (z || !Intrinsics.e(aVar.c(), str)) {
                kotlinx.coroutines.flow.i.o(aVar.e(new in.swiggy.android.tejas.feature.menu.swiggydirect.model.a(str, menuRoute.n)), ViewModelKt.getViewModelScope(this));
            }
        }
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final boolean q1(ListingCardEntity listingCardEntity, in.swiggy.android.widget.list.paging.i iVar) {
        listingCardEntity.getClass();
        return s0.K(listingCardEntity) == null;
    }

    public final void q4() {
        kotlinx.coroutines.flow.q0 q0Var = this.r2;
        if (((m8) q0Var.getValue()).f35243c) {
            m8 m8VarA = m8.a((m8) q0Var.getValue(), null, 0, false, true, 0, 0, 55);
            q0Var.getClass();
            q0Var.l(null, m8VarA);
            A4();
        }
    }

    public final void r4() {
        String str;
        this.M2 = 0;
        ((androidx.compose.runtime.w2) this.e2).setValue(0);
        ((androidx.compose.runtime.w2) this.c2).setValue(null);
        ((androidx.compose.runtime.w2) this.d2).setValue(null);
        ((androidx.compose.runtime.w2) this.Z1).setValue(Boolean.TRUE);
        this.Q2 = false;
        ld ldVar = new ld(15, false, false, false);
        kotlinx.coroutines.flow.q0 q0Var = this.n2;
        q0Var.getClass();
        q0Var.l(null, ldVar);
        Boolean bool = Boolean.FALSE;
        kotlinx.coroutines.flow.q0 q0Var2 = this.p2;
        q0Var2.getClass();
        q0Var2.l(null, bool);
        o4();
        boolean z = this.e1;
        in.swiggy.android.widget.list.paging.c0 c0Var = this.y1;
        if (z && this.C0 != null) {
            c0Var.n();
        } else if (this.t3 && ((str = this.b.f35390c) == null || StringsKt.T(str))) {
            p4(true);
        } else {
            c0Var.n();
        }
    }

    public final void s4(boolean z) {
        kotlinx.coroutines.flow.q0 q0Var = this.i2;
        String string = StringsKt.u0(((vf) q0Var.getValue()).b).toString();
        R3();
        if (string.length() >= ((Number) this.u3.getF87262a()).intValue()) {
            this.Y2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuComposeViewModel$scheduleSearch$1(z, this.d3, this, string, this.r3, null), 3);
        } else {
            S3();
            vf vfVarA = vf.a((vf) q0Var.getValue(), false, null, null, false, false, of.f35350a, 31);
            q0Var.getClass();
            q0Var.l(null, vfVarA);
        }
    }

    @Override // in.swiggy.android.widget.list.paging.i0
    public final boolean u1() {
        return false;
    }

    public final void u4() {
        vf vfVar = (vf) this.i2.getValue();
        List list = (List) this.w2.getValue();
        if (this.W2 || !vfVar.f35810a || !StringsKt.T(vfVar.b) || list.isEmpty()) {
            return;
        }
        this.W2 = true;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            kotlinx.serialization.json.d0 d0VarC = kotlinx.serialization.json.m.c(((xe) it.next()).b);
            d0VarC.getClass();
            arrayList.add(d0VarC);
        }
        this.p.a(this.p.q("menu-pre-search", "impression-pre-search-widget", new kotlinx.serialization.json.d(arrayList).toString(), "", ""));
    }

    public final void v4(String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strR = com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap);
        this.p.d(this.p.f(9999, "menu", "click-menu-search", this.b.f35390c, strR));
    }

    public final void w4(og ogVar) {
        this.p.d(this.p.q(ogVar.f35351a, "click-voice-search-mic", ogVar.b, "", ""));
    }

    public final void x4(boolean z) {
        kotlinx.coroutines.flow.q0 q0Var = this.r2;
        m8 m8Var = (m8) q0Var.getValue();
        if (m8Var.f35242a.isEmpty() || m8Var.f35243c == z) {
            return;
        }
        if (!z) {
            U3();
        }
        this.p3 = z;
        m8 m8VarA = m8.a(m8Var, null, 0, z, z, 0, 0, 51);
        q0Var.getClass();
        q0Var.l(null, m8VarA);
        A4();
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0314  */
    /* JADX WARN: Code duplicated, block: B:27:0x008d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0091  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v81 */
    /* JADX WARN: Type inference failed for: r5v9, types: [int] */
    @Override // in.swiggy.android.widget.list.paging.i0
    public final void y2(in.swiggy.android.tejas.feature.listing.l lVar, WidgetListLoadSource widgetListLoadSource) {
        RestaurantAvailability restaurantAvailability;
        RestaurantSla restaurantSla;
        boolean z;
        boolean z2;
        DishImageBadge dishImageBadge;
        ba baVar;
        MenuFilterType filterType;
        String filterId;
        kd kdVar;
        m mVar;
        GridSimilarRestaurantSection gridSimilarRestaurantSection;
        String str;
        widgetListLoadSource.getClass();
        if (this.B3) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuComposeViewModel$retryPendingFoldRefresh$1(this, null), 3);
        }
        ConcurrentHashMap concurrentHashMap = this.T2;
        if (!concurrentHashMap.isEmpty()) {
            Map mapO = kotlin.collections.p0.o(concurrentHashMap);
            this.r.J(mapO);
            this.s.J(mapO);
        }
        boolean z3 = this.g1 && widgetListLoadSource == WidgetListLoadSource.PullToRefresh;
        if (z3) {
            this.g1 = false;
            androidx.compose.runtime.s2 s2Var = (androidx.compose.runtime.s2) this.V;
            s2Var.j(s2Var.i() + 1);
            ((androidx.compose.runtime.w2) this.U).setValue(Boolean.FALSE);
        }
        ((androidx.compose.runtime.w2) this.Z1).setValue(Boolean.FALSE);
        in.swiggy.android.menucommons.datamodel.h1 h1Var = this.f35376h;
        Restaurant restaurantA = h1Var.a();
        pd pdVar = this.b;
        String str2 = pdVar.f35390c;
        boolean z4 = pdVar.f35391d;
        androidx.browser.customtabs.d dVar = this.H;
        boolean z5 = dVar.b;
        MenuRoute menuRoute = (MenuRoute) dVar.f896c;
        if (!z5) {
            dVar.b = true;
            in.swiggy.android.apputils.usecase.a aVar = (in.swiggy.android.apputils.usecase.a) dVar.f897d;
            String str3 = menuRoute.Y;
            if (str3 == null) {
                str3 = menuRoute.F;
                if (str3 == null) {
                    str3 = "";
                }
            } else {
                if (StringsKt.T(str3)) {
                    str3 = null;
                }
                if (str3 == null) {
                    str3 = menuRoute.F;
                    if (str3 == null) {
                        str3 = "";
                    }
                }
            }
            aVar.e(str3, z4, str2, "menu", menuRoute.f34497c, restaurantA != null ? restaurantA.parentId : null, (restaurantA == null || (restaurantSla = restaurantA.sla) == null) ? null : restaurantSla.serviceability, (restaurantA == null || (restaurantAvailability = restaurantA.availability) == null) ? null : Boolean.valueOf(restaurantAvailability.isOpen), in.swiggy.android.apputils.g0.b((IFeatureFlags) dVar.f899f));
        }
        if (this.l3 || z3) {
            z = false;
        } else {
            in.swiggy.android.dagger.p7 p7Var = this.I;
            in.swiggy.android.analytics.impl.a aVar2 = p7Var.f40145d;
            in.swiggy.android.analytics.interfaces.a aVar3 = p7Var.f40144c;
            in.swiggy.android.menucommons.datamodel.h1 h1Var2 = p7Var.f40149h;
            List listI = lVar.i();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listI) {
                if (obj instanceof GridEntity) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    gridSimilarRestaurantSection = null;
                    break;
                } else {
                    GridWidgetItem widgetItem = ((GridEntity) it.next()).getData().getWidgetItem();
                    gridSimilarRestaurantSection = widgetItem instanceof GridSimilarRestaurantSection ? (GridSimilarRestaurantSection) widgetItem : null;
                }
            } while (gridSimilarRestaurantSection == null);
            if (gridSimilarRestaurantSection != null) {
                StringBuilder sb = new StringBuilder();
                if (gridSimilarRestaurantSection.getTheme().length() > 0) {
                    sb.append("t=" + gridSimilarRestaurantSection.getTheme());
                }
                if (gridSimilarRestaurantSection.getCollectionId().length() > 0) {
                    sb.append("~");
                    sb.append("collid=" + gridSimilarRestaurantSection.getCollectionId());
                }
                p7Var.f40151j = sb.toString();
            }
            Restaurant restaurantA2 = h1Var2.a();
            String strH = lVar.h();
            String str4 = restaurantA2 != null ? restaurantA2.mId : null;
            z = false;
            aVar3.k(new in.swiggy.android.analytics.attribution.b("menu", (String) null, str4 == null ? "" : str4, (String) null, new in.swiggy.android.analytics.attribution.a(null, null, null, null, null, null, strH, null, p7Var.f40151j, null, strH == null ? "null" : strH, null, null, null, 15039), 42));
            if (restaurantA2 == null) {
                str = null;
            } else if (restaurantA2.q()) {
                str = "serviceable";
            } else {
                str = !restaurantA2.s() ? "unservicable" : "closed";
            }
            List listC = kotlin.collections.z.c(str);
            Long lJ = lVar.j();
            aVar3.u(strH, String.valueOf(lJ != null ? lJ.longValue() : 0L), listC);
            in.swiggy.android.commons.utils.a aVar4 = p7Var.f40146e;
            Restaurant restaurantA3 = h1Var2.a();
            if (restaurantA3 != null) {
                HashMap map = new HashMap();
                String str5 = restaurantA3.mId;
                if (str5 != null) {
                    map.put(AFInAppEventParameterName.CONTENT_ID, str5);
                }
                map.put(AFInAppEventParameterName.CONTENT_TYPE, JSONArrayInstrumentation.toString(new JSONArray((Collection) kotlin.collections.a0.j("product", "local_service_business"))));
                map.put(AFInAppEventParameterName.REVENUE, 0);
                map.put(AFInAppEventParameterName.CURRENCY, "INR");
                in.swiggy.android.dependencyconfig.d dVar2 = (in.swiggy.android.dependencyconfig.d) aVar4;
                AppType appTypeA = dVar2.a();
                appTypeA.getClass();
                aVar2.j(in.swiggy.android.analytics.appsflyer.e.f29963a[appTypeA.ordinal()] == 1 ? "af_toing_content_view" : AFInAppEventType.CONTENT_VIEW, map);
                AppType appTypeA2 = dVar2.a();
                appTypeA2.getClass();
                String str6 = in.swiggy.android.analytics.firebase.d.f30003a[appTypeA2.ordinal()] == 1 ? "toing_content_view" : "firebase_content_view";
                try {
                    if (aVar2.c().y()) {
                        aVar2.c().z(str6, map);
                    }
                } catch (Throwable th) {
                    in.swiggy.android.analytics.impl.a.i(th);
                }
            }
            Restaurant restaurantA4 = h1Var2.a();
            if (restaurantA4 != null) {
                aVar2.u(restaurantA4, p7Var.f40147f, Boolean.valueOf(!restaurantA4.isVeg && p7Var.f40148g.h() == 0));
            }
        }
        WidgetListLoadSource widgetListLoadSource2 = WidgetListLoadSource.LoadMore;
        if (widgetListLoadSource != widgetListLoadSource2) {
            Restaurant restaurantA5 = h1Var.a();
            tb tbVar = this.y;
            tbVar.f35640h = restaurantA5;
            if (widgetListLoadSource == WidgetListLoadSource.Initial || widgetListLoadSource == WidgetListLoadSource.Retry) {
                boolean z6 = ((pc) this.z.n.f87960a.getValue()).f35388h;
                jd jdVar = this.Z;
                kotlinx.coroutines.flow.q0 q0Var = jdVar.f35127d;
                if (!jdVar.f35131h && q0Var.getValue() == null) {
                    if (jdVar.f35126c) {
                        long j2 = jdVar.f35130g;
                        jdVar.f35130g = 1 + j2;
                        kdVar = new kd(new in.swiggy.android.widget.compose.kit.a0(j2, jdVar.f35125a, jdVar.b, ItemFocusScrollBehavior.Immediate), MenuInitialFocusSource.Explicit);
                    } else {
                        kdVar = (z6 || (mVar = jdVar.f35129f) == null) ? null : new kd(mVar.b, MenuInitialFocusSource.Browsability);
                    }
                    if (kdVar == null) {
                        jdVar.f35131h = true;
                        tbVar.c();
                    } else {
                        q0Var.l(null, kdVar);
                    }
                } else if (q0Var.getValue() == null) {
                    tbVar.c();
                }
            } else {
                tbVar.c();
            }
        }
        if (this.f35370a.Q && !this.P2 && widgetListLoadSource != widgetListLoadSource2) {
            this.P2 = true;
            this.C.k("IRCTC_MenuPage", null);
            in.swiggy.android.analytics.interfaces.a aVar5 = this.p;
            aVar5.p(aVar5.t("menu", "irctc_menu_screen_view", r14, 9999));
        }
        if (widgetListLoadSource != widgetListLoadSource2) {
            Set set = this.p0;
            if (set == null) {
                set = EmptySet.f87282a;
            }
            set.getClass();
            if (set.isEmpty()) {
                baVar = null;
            } else {
                List listI2 = lVar.i();
                if (!(listI2 instanceof Collection) || !listI2.isEmpty()) {
                    Iterator it2 = listI2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (s0.y((ListingCardEntity) it2.next())) {
                                baVar = null;
                            }
                        }
                    }
                }
                List listI3 = lVar.i();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listI3) {
                    if (obj2 instanceof in.swiggy.android.tejas.feature.menu.filter.model.b) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    kotlin.collections.f0.u(((in.swiggy.android.tejas.feature.menu.filter.model.b) it3.next()).a().b(), arrayList3);
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : arrayList3) {
                    in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) obj3;
                    if (!cVar.getFilterType().isImageViewEnlarged() && !cVar.getFilterType().isPureVegDisplay() && (filterId = cVar.getFilterId()) != null) {
                        Set set2 = set;
                        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                            Iterator it4 = set2.iterator();
                            while (it4.hasNext()) {
                                if (kotlin.text.x.q((String) it4.next(), filterId, true)) {
                                    arrayList4.add(obj3);
                                    break;
                                }
                            }
                        }
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                Iterator it5 = arrayList4.iterator();
                while (it5.hasNext()) {
                    String title = ((in.swiggy.android.tejas.feature.menu.vegfilter.model.c) it5.next()).getTitle();
                    if (title == null || StringsKt.T(title)) {
                        title = null;
                    }
                    if (title != null) {
                        arrayList5.add(title);
                    }
                }
                in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar2 = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) CollectionsKt.p0(arrayList4);
                baVar = new ba(arrayList5, (cVar2 == null || (filterType = cVar2.getFilterType()) == null || !filterType.isNormal()) ? z : true);
            }
            ((androidx.compose.runtime.w2) this.d2).setValue(baVar);
        }
        WidgetListLoadSource widgetListLoadSource3 = WidgetListLoadSource.LoadMore;
        if (widgetListLoadSource == widgetListLoadSource3 || !this.l3) {
            z2 = z;
        } else {
            boolean z7 = z;
            this.l3 = z7;
            this.C2.a(MenuFilterResultsAnimation.RESULTS_READY);
            this.E2.a(Unit.f87273a);
            z2 = z7;
        }
        if (widgetListLoadSource != widgetListLoadSource3 && ((Boolean) this.y3.getF87262a()).booleanValue()) {
            LinkedHashMap linkedHashMap = this.U2;
            linkedHashMap.clear();
            LinkedHashMap linkedHashMap2 = this.V2;
            Iterator it6 = linkedHashMap2.values().iterator();
            while (it6.hasNext()) {
                ((kotlinx.coroutines.g1) it6.next()).e(null);
            }
            linkedHashMap2.clear();
            ArrayList arrayList6 = new ArrayList();
            for (Object obj4 : this.R2) {
                MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) obj4;
                menuItemV2Entity.getClass();
                String str7 = menuItemV2Entity.getData().getMenuItem().mImagePath;
                if (str7 != null && str7.length() > 0 && menuItemV2Entity.getData().getMenuItem().mIsInStock && menuItemV2Entity.getData().getRestaurant().q()) {
                    arrayList6.add(obj4);
                }
            }
            ArrayList<xe> arrayList7 = new ArrayList(kotlin.collections.b0.q(arrayList6, 10));
            ?? r5 = z2;
            for (Object obj5 : arrayList6) {
                int i2 = r5 + 1;
                if (r5 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                MenuItemV2Entity menuItemV2Entity2 = (MenuItemV2Entity) obj5;
                MenuItem menuItem = menuItemV2Entity2.getData().getMenuItem();
                String str8 = menuItem.mId;
                if (str8 == null) {
                    str8 = r14;
                }
                String str9 = r5 + "_" + str8;
                linkedHashMap.put(str9, menuItemV2Entity2);
                String str10 = menuItem.mId;
                String str11 = str10 == null ? r14 : str10;
                String str12 = menuItem.mName;
                String str13 = str12 == null ? r14 : str12;
                String str14 = menuItem.mImagePath;
                String str15 = str14 == null ? r14 : str14;
                List<DishImageBadge> list = menuItem.imageBadges;
                arrayList7.add(new xe(str9, str11, str13, str15, (list == null || (dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list)) == null) ? null : dishImageBadge.getImageId(), Intrinsics.e(menuItem.r(), MenuItem.VEG) ? MenuPreSearchDietaryType.VEG : MenuPreSearchDietaryType.NON_VEG, V3().getCart().c0(menuItem)));
                r5 = i2;
            }
            kotlinx.coroutines.flow.q0 q0Var2 = this.w2;
            q0Var2.getClass();
            q0Var2.l(null, arrayList7);
            for (xe xeVar : arrayList7) {
                MenuItemV2Entity menuItemV2Entity3 = (MenuItemV2Entity) linkedHashMap.get(xeVar.f35908a);
                if (menuItemV2Entity3 != null) {
                    linkedHashMap2.put(xeVar.f35908a, kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuComposeViewModel$subscribeToCartChanges$1(this, xeVar, menuItemV2Entity3, null), 3));
                }
            }
            u4();
        }
        if (((Boolean) this.v3.getF87262a()).booleanValue()) {
            HashSet hashSet = new HashSet();
            ArrayList arrayList8 = new ArrayList();
            for (Object obj6 : this.S2) {
                if (hashSet.add(((MenuItemV2Entity) obj6).getItemId())) {
                    arrayList8.add(obj6);
                }
            }
            kotlinx.coroutines.u1 u1Var = this.b3;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.b3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuComposeViewModel$rebuildLocalSearchSession$1(this, arrayList8, null), 3);
        }
        ((androidx.compose.runtime.w2) this.c2).setValue(this.y1.f74653j.f74668d.size() <= 0 ? lVar.i().isEmpty() ? ca.f34748a : new ea(this.M2, ((Number) ((androidx.compose.runtime.w2) this.e2).getValue()).intValue()) : null);
    }

    public final void y4(String str, String str2) {
        S3();
        kotlinx.coroutines.flow.q0 q0Var = this.i2;
        vf vfVarA = vf.a((vf) q0Var.getValue(), false, null, null, false, false, mf.f35271a, 31);
        q0Var.getClass();
        q0Var.l(null, vfVarA);
        com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(8);
        String str3 = this.b.f35390c;
        if (str3 == null) {
            str3 = "";
        }
        in.swiggy.android.feature.logout.a.S(fVar, DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, str3);
        in.swiggy.android.feature.logout.a.S(fVar, "query", str);
        in.swiggy.android.feature.logout.a.S(fVar, "tid", this.q3);
        if (str2 == null) {
            str2 = "";
        }
        in.swiggy.android.feature.logout.a.S(fVar, "grid", str2);
        this.p.a(this.p.q("menu-search", "null-search-impression", "", "", fVar.b().toString()));
    }

    public final void z4(String str, String str2) {
        pd pdVar = this.b;
        pdVar.getClass();
        str.getClass();
        if (StringsKt.T(str) || str.equals(pdVar.f35390c)) {
            return;
        }
        if (Intrinsics.e(str2, "faster-outlet")) {
            pdVar.f35391d = true;
        }
        pdVar.f35392e = pdVar.f35390c;
        pdVar.f35390c = str;
        pdVar.f35393f = str2;
        pdVar.f35394g = false;
        pdVar.f35395h = false;
        t9 t9Var = this.f35374f;
        t9Var.getClass();
        if (!Intrinsics.e(t9Var.f35616g, str)) {
            t9Var.f35616g = str;
            t9Var.a();
        }
        this.Q.k(null);
        this.p0 = null;
        this.C0 = null;
        this.c1 = null;
        this.e1 = false;
        R3();
        q8 q8Var = this.v;
        q8Var.getClass();
        if (!StringsKt.T(str) && !Intrinsics.e(q8Var.f35461k, str)) {
            q8Var.f35461k = str;
            q8Var.f35460j = null;
            q8Var.f35457g.p(null);
            q8Var.b();
            q8Var.f();
        }
        this.y.f35640h = null;
        kotlinx.coroutines.u1 u1Var = this.g3;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.T2.clear();
        this.r.F();
        jd jdVar = this.Z;
        jdVar.f35127d.k(null);
        jdVar.f35131h = true;
        this.s.F();
        Y3();
        in.swiggy.android.widget.list.paging.c0 c0Var = this.y1;
        c0Var.m();
        c0Var.n();
    }
}
