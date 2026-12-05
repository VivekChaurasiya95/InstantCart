package in.swiggy.android.food.pageviewmodels;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.payu.threedsui.constants.UIConstant;
import com.swiggy.gandalf.widgets.v2.BlPathwaysWidget;
import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.pageviewmodels.e0;
import in.swiggy.android.discovery.pageviewmodels.f0;
import in.swiggy.android.discovery.pageviewmodels.i0;
import in.swiggy.android.discovery.pmm.FoodPmmOrchestrator$PmmType;
import in.swiggy.android.discovery.usecases.t0;
import in.swiggy.android.discovery.usecases.v1;
import in.swiggy.android.discovery.usecases.w0;
import in.swiggy.android.discovery.usecases.x0;
import in.swiggy.android.discovery.usecases.z1;
import in.swiggy.android.discovery.utils.PrimaryFilterSource;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.landing.croutonbanner.CartCroutonPage;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.mndutils.enums.LocationHalfCardAction;
import in.swiggy.android.mndutils.navigation.b1;
import in.swiggy.android.mndutils.navigation.b3;
import in.swiggy.android.mndutils.navigation.c4;
import in.swiggy.android.mndutils.navigation.e4;
import in.swiggy.android.mndutils.navigation.g3;
import in.swiggy.android.mndutils.navigation.h2;
import in.swiggy.android.mndutils.navigation.j0;
import in.swiggy.android.mndutils.navigation.j3;
import in.swiggy.android.mndutils.navigation.m0;
import in.swiggy.android.mndutils.navigation.m1;
import in.swiggy.android.mndutils.navigation.m2;
import in.swiggy.android.mndutils.navigation.n1;
import in.swiggy.android.mndutils.navigation.n2;
import in.swiggy.android.mndutils.navigation.o3;
import in.swiggy.android.mndutils.navigation.p1;
import in.swiggy.android.mndutils.navigation.p3;
import in.swiggy.android.mndutils.navigation.p4;
import in.swiggy.android.mndutils.navigation.q4;
import in.swiggy.android.mndutils.navigation.t2;
import in.swiggy.android.mndutils.navigation.t4;
import in.swiggy.android.mndutils.navigation.u0;
import in.swiggy.android.mndutils.navigation.v0;
import in.swiggy.android.mndutils.navigation.w3;
import in.swiggy.android.mndutils.navigation.z2;
import in.swiggy.android.moviebeam.context.MovieBeamLoginContextManager$State;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.BoltMenuItemEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType;
import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.ActionScrollToWidgetType;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.FacetAnimationType;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.VegModePopupInfo;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.ViewType;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListType;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionRequest;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.u1;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes6.dex */
public final class y extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.facets.a, in.swiggy.android.listingkit.handlers.a, in.swiggy.android.bottombar.interfaces.e, in.swiggy.android.listingkit.handlers.c, in.swiggy.android.mndutils.explicitSignals.helpers.a, in.swiggy.android.commonapp_kit.discovery.a, in.swiggy.android.discovery.itemremover.a {
    public static final int B6 = Color.parseColor("#FF000000");
    public static final int C6 = Color.parseColor("#FFFFFFFF");
    public int A;
    public final Lazy A0;
    public ValueAnimator A1;
    public in.swiggy.android.analytics.impl.a A2;
    public Set A3;
    public boolean A4;
    public final ObservableBoolean A5;
    public final in.swiggy.android.dinersone.viewmodel.scenes.h A6;
    public int B;
    public in.swiggy.android.repositories.saveablecontexts.d B2;
    public final z1 B3;
    public boolean B4;
    public Object B5;
    public LocationHalfCardAction C;
    public final Lazy C0;
    public int C1;
    public in.swiggy.android.analytics.newrelic.b C2;
    public boolean C3;
    public String C4;
    public boolean C5;
    public in.swiggy.koordinates.core.e D;
    public dagger.b D2;
    public final Lazy D3;
    public in.swiggy.android.repositories.listing.d D4;
    public boolean D5;
    public String E;
    public dagger.b E2;
    public final Lazy E3;
    public dagger.a E4;
    public final HashMap E5;
    public String F;
    public dagger.b F2;
    public final Lazy F3;
    public in.swiggy.android.dls.span.d F4;
    public final String F5;
    public final Lazy G;
    public in.swiggy.android.analytics.interfaces.a G2;
    public boolean G3;
    public dagger.a G4;
    public boolean G5;
    public final kotlinx.coroutines.sync.c H;
    public in.swiggy.android.repositories.interfaces.b H2;
    public boolean H3;
    public dagger.a H4;
    public final in.swiggy.android.logging.listing.a H5;
    public final ObservableBoolean I;
    public in.swiggy.android.feature.splash.a I2;
    public boolean I3;
    public dagger.a I4;
    public final ObservableBoolean I5;
    public final ObservableField J;
    public in.swiggy.android.feature.homevideopopup.c J2;
    public boolean J3;
    public LambdaSubscriber J4;
    public final ObservableBoolean J5;
    public final ObservableField K;
    public in.swiggy.android.fragments.p004dynamicwidget.k K2;
    public u1 K3;
    public final int K4;
    public final ObservableBoolean K5;
    public dagger.a L;
    public in.swiggy.android.discovery.permissions.pushnotification.a L2;
    public u1 L3;
    public final ObservableBoolean L4;
    public final ObservableField L5;
    public in.swiggy.android.food.helpers.a M;
    public in.swiggy.android.feature.dbbpopup.datamanager.d M2;
    public boolean M3;
    public boolean M4;
    public final ObservableField M5;
    public dagger.a N;
    public dagger.b N2;
    public final ObservableBoolean N3;
    public final ObservableField N4;
    public final ObservableField N5;
    public in.swiggy.android.commoninterfaces.d O;
    public dagger.b O2;
    public final ObservableBoolean O3;
    public final ObservableField O4;
    public Map O5;
    public dagger.a P;
    public in.swiggy.android.discovery.contextualtrigger.triggers.d P2;
    public final ObservableBoolean P3;
    public final ObservableField P4;
    public final Lazy P5;
    public in.swiggy.android.tejas.feature.overlay.a Q;
    public in.swiggy.android.discovery.backToTop.b Q2;
    public final ObservableField Q3;
    public final ObservableInt Q4;
    public final ObservableField Q5;
    public in.swiggy.android.blpathways.b R;
    public in.swiggy.android.discovery.pageskeleton.datamanager.b R2;
    public final ObservableBoolean R3;
    public boolean R4;
    public final MutableLiveData R5;
    public final MediatorLiveData S;
    public in.swiggy.android.mndutils.e S2;
    public final ObservableBoolean S3;
    public int S4;
    public boolean S5;
    public final MediatorLiveData T;
    public final MediatorLiveData T1;
    public in.swiggy.android.discovery.utils.cache.f T2;
    public final ObservableBoolean T3;
    public int T4;
    public final Lazy T5;
    public final MutableLiveData U;
    public final MediatorLiveData U1;
    public dagger.a U2;
    public final ObservableBoolean U3;
    public int U4;
    public final ObservableField U5;
    public final MutableLiveData V;
    public final in.swiggy.android.mvvm.aarch.g V1;
    public in.swiggy.android.discovery.usecases.e V2;
    public final ObservableBoolean V3;
    public final ObservableBoolean V4;
    public final ObservableField V5;
    public final MutableLiveData W;
    public final MutableLiveData W1;
    public in.swiggy.android.feature.header.e W2;
    public final ObservableInt W3;
    public final q0 W4;
    public final Lazy W5;
    public final MutableLiveData X;
    public final MutableLiveData X1;
    public in.swiggy.android.widget.restaurant.commons.services.i X2;
    public in.swiggy.koordinates.core.e X3;
    public boolean X4;
    public final Lazy X5;
    public final in.swiggy.android.blpathways.analytics.a Y;
    public final String Y1;
    public io.reactivex.processors.c Y2;
    public boolean Y3;
    public final boolean Y4;
    public final Lazy Y5;
    public String Z;
    public final ObservableBoolean Z1;
    public dagger.a Z2;
    public final Lazy Z3;
    public final in.swiggy.android.dish.customisation.viewmodels.n Z4;
    public final Lazy Z5;
    public boolean a2;
    public final io.reactivex.disposables.a a3;
    public in.swiggy.android.viewmodelfactoryutils.error.e a4;
    public in.swiggy.android.discovery.renderer.a a5;
    public in.swiggy.android.contextualtriggerkit.interfaces.a a6;
    public boolean b2;
    public final ArrayList b3;
    public final Lazy b4;
    public in.swiggy.android.commonsui.utils.dls.j b5;
    public in.swiggy.android.discovery.backToTop.c b6;
    public int c0;
    public final Lazy c1;
    public int c2;
    public io.reactivex.internal.disposables.a c3;
    public u1 c4;
    public in.swiggy.android.commonsui.utils.dls.i c5;
    public in.swiggy.android.discovery.permissions.pushnotification.c c6;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f50965d;
    public String d2;
    public in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a d3;
    public int d4;
    public dagger.a d5;
    public final ObservableField d6;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f50966e;
    public final ObservableBoolean e1;
    public final LinkedHashMap e2;
    public in.swiggy.android.mndutils.d e3;
    public int e4;
    public final in.swiggy.android.listingkit.c e5;
    public boolean e6;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f50967f;
    public boolean f2;
    public in.swiggy.android.overlay.handler.b f3;
    public boolean f4;
    public final Lazy f5;
    public boolean f6;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.compass.defaulting.d f50968g;
    public final ObservableField g1;
    public k0 g2;
    public in.swiggy.android.mndutils.locationintelligence.a g3;
    public boolean g4;
    public final Lazy g5;
    public boolean g6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.feature.address.dormantNudges.a f50969h;
    public in.swiggy.android.discovery.timetracker.a h2;
    public in.swiggy.android.utils.locationdefaulting.a h3;
    public final io.reactivex.android.schedulers.e h4;
    public final Lazy h5;
    public boolean h6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.nudgeFramework.d f50970i;
    public in.swiggy.android.commons.utils.contextservice.c i2;
    public in.swiggy.android.discovery.utils.k i3;
    public final io.reactivex.s i4;
    public final Lazy i5;
    public boolean i6;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IFeatureFlags f50971j;
    public ICartServiceProvider j2;
    public dagger.a j3;
    public final e j4;
    public final Lazy j5;
    public final Lazy j6;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.discovery.models.d f50972k;
    public ICartOperationsService k2;
    public dagger.a k3;
    public final ObservableInt k4;
    public final Lazy k5;
    public final MutableLiveData k6;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f50973l;
    public dagger.a l2;
    public in.swiggy.android.clusterwidget.masthead.d l3;
    public final ObservableBoolean l4;
    public boolean l5;
    public final MutableLiveData l6;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final f0 f50974m;
    public dagger.a m2;
    public in.swiggy.android.cappingsdk.b m3;
    public final ObservableInt m4;
    public final Lazy m5;
    public final Lazy m6;
    public final FilterUiType n;
    public dagger.a n2;
    public in.swiggy.matchhours.ui.margin.a n3;
    public final ObservableInt n4;
    public final Lazy n5;
    public final in.swiggy.android.commonsui.utils.a n6;
    public final in.swiggy.android.food.behaviour.b o;
    public in.swiggy.android.tejas.feature.discovery.food.d o2;
    public dagger.a o3;
    public final ObservableInt o4;
    public final Lazy o5;
    public boolean o6;
    public final in.swiggy.android.food.interfaces.a p;
    public boolean p0;
    public int p1;
    public in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a p2;
    public dagger.a p3;
    public final ObservableInt p4;
    public final Lazy p5;
    public final t0 p6;
    public final in.swiggy.android.discovery.dynamicbottombar.d q;
    public in.swiggy.android.listingkit.interfaces.k q2;
    public dagger.a q3;
    public final ObservableBoolean q4;
    public final Lazy q5;
    public boolean q6;
    public final in.swiggy.android.commons.utils.a r;
    public dagger.a r2;
    public dagger.a r3;
    public final ObservableBoolean r4;
    public final Lazy r5;
    public final m r6;
    public final in.swiggy.android.splashcommon.b s;
    public final HashMap s2;
    public c0 s3;
    public final d s4;
    public FacetAnimationType s5;
    public final ObservableBoolean s6;
    public final in.swiggy.android.commons.utils.s t;
    public dagger.b t2;
    public final ObservableArrayList t3;
    public final ObservableField t4;
    public ViewType t5;
    public final Lazy t6;
    public Integer u;
    public in.swiggy.android.landingkit.b u2;
    public final ObservableInt u3;
    public final Lazy u4;
    public final in.swiggy.android.mxn.grid.helpers.f u5;
    public final Lazy u6;
    public int v;
    public io.reactivex.processors.b v2;
    public final ObservableInt v3;
    public String v4;
    public final ObservableBoolean v5;
    public final Lazy v6;
    public final MutableLiveData w;
    public in.swiggy.android.ratingkit.interfaces.a w2;
    public final ObservableInt w3;
    public String w4;
    public final Lazy w5;
    public in.swiggy.android.feature.landing.viewmodel.m w6;
    public final MutableLiveData x;
    public boolean x1;
    public in.swiggy.android.ratingkit.a x2;
    public boolean x3;
    public final ObservableField x4;
    public final Lazy x5;
    public boolean x6;
    public WeakReference y;
    public int y1;
    public in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a y2;
    public boolean y3;
    public final ObservableInt y4;
    public final ObservableBoolean y5;
    public boolean y6;
    public boolean z;
    public in.swiggy.android.repositories.interfaces.a z2;
    public final ObservableBoolean z3;
    public boolean z4;
    public final ObservableBoolean z5;
    public final Lazy z6;

    public y(SharedPreferences sharedPreferences, in.swiggy.android.mvvm.services.k kVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.compass.defaulting.d dVar, in.swiggy.android.feature.address.dormantNudges.a aVar, in.swiggy.android.nudgeFramework.d dVar2, IFeatureFlags iFeatureFlags, in.swiggy.android.discovery.models.d dVar3, in.swiggy.android.differentialapps.b bVar2, f0 f0Var, FilterUiType filterUiType, in.swiggy.android.food.behaviour.b bVar3, in.swiggy.android.food.interfaces.a aVar2, in.swiggy.android.discovery.dynamicbottombar.d dVar4, in.swiggy.android.commons.utils.a aVar3, in.swiggy.android.splashcommon.b bVar4) {
        sharedPreferences.getClass();
        kVar.getClass();
        bVar.getClass();
        dVar.getClass();
        aVar.getClass();
        dVar2.getClass();
        iFeatureFlags.getClass();
        bVar2.getClass();
        f0Var.getClass();
        bVar3.getClass();
        aVar2.getClass();
        dVar4.getClass();
        aVar3.getClass();
        bVar4.getClass();
        this.f50965d = sharedPreferences;
        this.f50966e = kVar;
        this.f50967f = bVar;
        this.f50968g = dVar;
        this.f50969h = aVar;
        this.f50970i = dVar2;
        this.f50971j = iFeatureFlags;
        this.f50972k = dVar3;
        this.f50973l = bVar2;
        this.f50974m = f0Var;
        this.n = filterUiType;
        this.o = bVar3;
        this.p = aVar2;
        this.q = dVar4;
        this.r = aVar3;
        this.s = bVar4;
        this.t = in.swiggy.android.commons.utils.f.b();
        this.v = -1;
        this.w = new MutableLiveData();
        this.x = new MutableLiveData();
        this.A = -1;
        this.B = -1;
        this.E = "";
        this.F = "";
        this.G = LazyKt.lazy(new in.swiggy.android.feature.rating.sampling.ui.c(26));
        this.H = kotlinx.coroutines.sync.d.a();
        this.I = new ObservableBoolean(f0Var.c());
        this.J = new ObservableField();
        Boolean bool = Boolean.FALSE;
        this.K = new ObservableField(bool);
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this.S = mediatorLiveData;
        this.T = mediatorLiveData;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.U = mutableLiveData;
        this.V = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.W = mutableLiveData2;
        this.X = mutableLiveData2;
        this.Y = new in.swiggy.android.blpathways.analytics.a();
        this.A0 = LazyKt.lazy(new b(this, 1));
        this.C0 = LazyKt.lazy(new m(this, 5));
        this.c1 = LazyKt.lazy(new b(this, 4));
        this.e1 = new ObservableBoolean(true);
        this.g1 = new ObservableField();
        this.C1 = 1;
        MediatorLiveData mediatorLiveData2 = new MediatorLiveData();
        this.T1 = mediatorLiveData2;
        this.U1 = mediatorLiveData2;
        in.swiggy.android.mvvm.aarch.g gVar = new in.swiggy.android.mvvm.aarch.g();
        this.V1 = gVar;
        MutableLiveData mutableLiveData3 = new MutableLiveData(bool);
        this.W1 = mutableLiveData3;
        this.X1 = mutableLiveData3;
        this.Y1 = "food-page";
        this.Z1 = new ObservableBoolean(false);
        this.d2 = "";
        this.e2 = new LinkedHashMap();
        this.E = "food-page";
        in.swiggy.android.utils.toolargetool.d.h(gVar, mediatorLiveData);
        this.s2 = new HashMap();
        this.a3 = new io.reactivex.disposables.a();
        this.b3 = new ArrayList();
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.t3 = observableArrayList;
        this.u3 = new ObservableInt(-1);
        this.v3 = new ObservableInt();
        this.w3 = new ObservableInt();
        this.z3 = new ObservableBoolean(false);
        this.A3 = new HashSet();
        this.B3 = new z1();
        this.D3 = LazyKt.lazy(new b(this, 5));
        this.E3 = LazyKt.lazy(new m(this, 15));
        this.F3 = LazyKt.lazy(new m(this, 16));
        this.N3 = new ObservableBoolean(false);
        this.O3 = new ObservableBoolean(false);
        this.P3 = new ObservableBoolean(false);
        in.swiggy.android.dependencyconfig.d dVar5 = (in.swiggy.android.dependencyconfig.d) aVar3;
        AppType appTypeA = dVar5.a();
        appTypeA.getClass();
        this.Q3 = new ObservableField(Integer.valueOf(com.bumptech.glide.d.h0(appTypeA) ? in.swiggy.android.dls.g.darkSpringGreen : in.swiggy.android.dls.g.orange1));
        this.R3 = new ObservableBoolean(false);
        this.S3 = new ObservableBoolean(true);
        this.T3 = new ObservableBoolean(in.swiggy.android.perfmetrics.utils.b.f62146a.a(iFeatureFlags));
        this.U3 = new ObservableBoolean(false);
        this.V3 = new ObservableBoolean(false);
        this.W3 = new ObservableInt();
        this.Z3 = LazyKt.lazy(new in.swiggy.android.feature.rating.sampling.ui.c(29));
        this.b4 = LazyKt.lazy(new m(this, 17));
        this.d4 = -1;
        this.e4 = -1;
        this.h4 = io.reactivex.android.schedulers.b.a();
        io.reactivex.s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        this.i4 = sVar;
        this.j4 = new e(this, 3);
        this.k4 = new ObservableInt(-1);
        this.l4 = new ObservableBoolean(false);
        this.m4 = new ObservableInt(-1);
        this.n4 = new ObservableInt(-1);
        this.o4 = new ObservableInt(0);
        this.p4 = new ObservableInt(0);
        this.q4 = new ObservableBoolean(false);
        this.r4 = new ObservableBoolean(false);
        this.s4 = new d(this, 7);
        this.t4 = new ObservableField("");
        this.u4 = LazyKt.lazy(new b(this, 17));
        this.x4 = new ObservableField();
        this.y4 = new ObservableInt();
        this.z4 = true;
        this.K4 = -1;
        this.L4 = new ObservableBoolean(true);
        this.M4 = true;
        this.N4 = new ObservableField();
        this.O4 = new ObservableField();
        this.P4 = new ObservableField(8);
        this.Q4 = new ObservableInt(8);
        this.S4 = -1;
        this.T4 = -1;
        this.V4 = new ObservableBoolean(false);
        this.W4 = kotlinx.coroutines.flow.i.a(0);
        this.Y4 = com.bumptech.glide.d.h0(dVar5.a());
        this.Z4 = new in.swiggy.android.dish.customisation.viewmodels.n(this);
        this.e5 = new in.swiggy.android.listingkit.c();
        this.f5 = LazyKt.lazy(new b(this, 20));
        this.g5 = LazyKt.lazy(new in.swiggy.android.feature.rating.sampling.ui.c(27));
        this.h5 = LazyKt.lazy(new b(this, 21));
        this.i5 = LazyKt.lazy(new b(this, 22));
        this.j5 = LazyKt.lazy(new b(this, 23));
        this.k5 = LazyKt.lazy(new b(this, 24));
        this.m5 = LazyKt.lazy(new b(this, 25));
        this.n5 = LazyKt.lazy(new b(this, 26));
        this.o5 = LazyKt.lazy(new b(this, 27));
        this.p5 = LazyKt.lazy(new b(this, 28));
        this.q5 = LazyKt.lazy(new b(this, 29));
        this.r5 = LazyKt.lazy(new b(this, 2));
        this.s5 = FacetAnimationType.ANIMATION_TYPE_INVALID;
        this.t5 = ViewType.VIEW_TYPE_INVALID;
        this.u5 = new in.swiggy.android.mxn.grid.helpers.f(observableArrayList, "food-page", null, new in.swiggy.android.feature.rating.sampling.ui.c(this, 28), 12);
        this.v5 = new ObservableBoolean(false);
        this.w5 = LazyKt.lazy(new m(this, 0));
        this.x5 = LazyKt.lazy(new m(this, 1));
        this.y5 = new ObservableBoolean(false);
        this.z5 = new ObservableBoolean(false);
        this.A5 = new ObservableBoolean(false);
        this.E5 = new HashMap();
        this.F5 = "food-page-proto";
        in.swiggy.android.logging.listing.a aVar4 = new in.swiggy.android.logging.listing.a();
        aVar4.f55574a = "food_listing_error";
        this.H5 = aVar4;
        this.I5 = new ObservableBoolean();
        this.J5 = new ObservableBoolean();
        this.K5 = new ObservableBoolean(false);
        this.L5 = new ObservableField("");
        this.M5 = new ObservableField("");
        this.N5 = new ObservableField("");
        this.P5 = LazyKt.lazy(new m(this, 2));
        this.Q5 = new ObservableField();
        this.R5 = new MutableLiveData(p0.c());
        this.T5 = LazyKt.lazy(new m(this, 3));
        this.U5 = new ObservableField(bool);
        this.V5 = new ObservableField(ThemeCategories.THEME_DEFAULT);
        this.W5 = LazyKt.lazy(new m(this, 4));
        this.X5 = LazyKt.lazy(new m(this, 6));
        this.Y5 = LazyKt.lazy(new m(this, 7));
        this.Z5 = LazyKt.lazy(new m(this, 8));
        this.d6 = new ObservableField(8);
        this.j6 = LazyKt.lazy(new b(this, 3));
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        this.k6 = mutableLiveData4;
        this.l6 = mutableLiveData4;
        this.m6 = LazyKt.lazy(new m(this, 9));
        this.n6 = new in.swiggy.android.commonsui.utils.a(new kotlin.jvm.functions.c() { // from class: in.swiggy.android.food.pageviewmodels.o
            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                RecyclerView recyclerView = (RecyclerView) obj;
                Integer num = (Integer) obj2;
                int iIntValue = num.intValue();
                int iIntValue2 = ((Integer) obj3).intValue();
                recyclerView.getClass();
                y yVar = this.f50948a;
                if (yVar.z4 || yVar.q6) {
                    yVar.u = num;
                    yVar.Y6(iIntValue);
                    boolean z = yVar.x1;
                    yVar.f50974m.i(iIntValue, z ? 0 : iIntValue2, new c(yVar, z, 2));
                    yVar.o.a(iIntValue, iIntValue2, new d(yVar, 18));
                    yVar.z4().a4(iIntValue, yVar.y4.b, ((in.swiggy.android.clusterwidget.masthead.b) yVar.N4().get()).b());
                    if (((Boolean) yVar.w5.getF87262a()).booleanValue()) {
                        yVar.S4().k(iIntValue);
                        i0.d(yVar.n5(), recyclerView, iIntValue, iIntValue2, CollectionsKt.d0(yVar.t3) instanceof in.swiggy.android.feature.landing.viewmodel.m);
                        yVar.o5().d(iIntValue2, iIntValue);
                    }
                }
                return Unit.f87273a;
            }
        });
        this.p6 = new t0(this, 2);
        this.r6 = new m(this, 10);
        this.s6 = new ObservableBoolean(false);
        this.t6 = LazyKt.lazy(new m(this, 11));
        this.u6 = LazyKt.lazy(new m(this, 12));
        this.v6 = LazyKt.lazy(new m(this, 13));
        this.z6 = LazyKt.lazy(new m(this, 14));
        this.A6 = new in.swiggy.android.dinersone.viewmodel.scenes.h(2);
    }

    public static final boolean R3(y yVar, in.swiggy.matchhours_kit.state.f fVar) {
        if (Intrinsics.e(yVar.T4().w, IplFloatyWidget.FloatyType.FLOATY_TYPE_TIMED_FREE_CASH.INSTANCE)) {
            return in.swiggy.android.dodineoutwidgets.di.a.u(fVar);
        }
        if (Intrinsics.e(yVar.T4().w, IplFloatyWidget.FloatyType.FLOATY_TYPE_FOOD_DEALS.INSTANCE) && !yVar.C3) {
            return in.swiggy.android.dodineoutwidgets.di.a.u(fVar);
        }
        if (yVar.C3) {
            return in.swiggy.android.dodineoutwidgets.di.a.w(fVar);
        }
        return !(fVar instanceof in.swiggy.matchhours_kit.state.b);
    }

    public static final void S3(y yVar) {
        in.swiggy.android.feature.home.c cVar;
        in.swiggy.android.feature.home.c cVar2;
        boolean z;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        ObservableBoolean observableBoolean = yVar.v5;
        ObservableArrayList observableArrayList = yVar.t3;
        if (!yVar.x1) {
            observableArrayList.clear();
        }
        in.swiggy.android.blpathways.e eVarQ4 = yVar.q4();
        in.swiggy.android.blpathways.cache.d dVarD = eVarQ4.d();
        in.swiggy.android.blpathways.viewmodel.c cVar3 = eVarQ4.x;
        dVarD.getClass();
        Object obj = null;
        List list = cVar3 == null ? null : cVar3.t;
        if (list == null || list.isEmpty()) {
            y6(yVar, RequestMode.REQUEST_MODE_TAB_CLICK.INSTANCE);
            return;
        }
        yVar.e4 = -1;
        in.swiggy.android.blpathways.e eVarQ5 = yVar.q4();
        in.swiggy.android.blpathways.cache.d dVarD2 = eVarQ5.d();
        in.swiggy.android.blpathways.viewmodel.c cVar4 = eVarQ5.x;
        if (cVar4 == null) {
            cVar = dVarD2.f30543h;
        } else {
            dVarD2.getClass();
            cVar = cVar4.s;
        }
        yVar.J6(cVar != null ? cVar.f49026a : null);
        in.swiggy.android.blpathways.e eVarQ6 = yVar.q4();
        in.swiggy.android.blpathways.cache.d dVarD3 = eVarQ6.d();
        in.swiggy.android.blpathways.viewmodel.c cVar5 = eVarQ6.x;
        if (cVar5 == null) {
            cVar2 = dVarD3.f30543h;
        } else {
            dVarD3.getClass();
            cVar2 = cVar5.s;
        }
        List list2 = cVar2 != null ? cVar2.f49026a : null;
        Boolean boolValueOf = list2 != null ? Boolean.valueOf(coil3.network.g.E(list2)) : null;
        if (boolValueOf != null) {
            yVar.G3 = boolValueOf.booleanValue();
        }
        yVar.q4().h();
        ArrayList arrayList = new ArrayList(list);
        Object objFirstOrNull = CollectionsKt.firstOrNull(arrayList);
        in.swiggy.android.clusterwidget.k kVar = objFirstOrNull instanceof in.swiggy.android.clusterwidget.k ? (in.swiggy.android.clusterwidget.k) objFirstOrNull : null;
        if (kVar != null) {
            if (!kVar.h1()) {
                kVar = null;
            }
            if (kVar != null) {
                HashMap mapE = p0.e(new Pair(kotlin.jvm.internal.q.a(in.swiggy.android.clusterwidget.k.class), WidgetVariant.VARIANT_BL_PATHWAYS));
                Object obj2 = yVar.v5().get();
                obj2.getClass();
                in.swiggy.android.listingkit.widgets.d dVarB = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj2, 0, kVar.f31194c, null, null, mapE, null, 44);
                in.swiggy.android.clusterwidget.k kVar2 = dVarB instanceof in.swiggy.android.clusterwidget.k ? (in.swiggy.android.clusterwidget.k) dVarB : null;
                if (kVar2 == null) {
                    kVar2 = null;
                } else {
                    Object obj3 = yVar.v5().get();
                    obj3.getClass();
                    in.swiggy.android.listingkit.widgets.c cVar6 = (in.swiggy.android.listingkit.widgets.c) obj3;
                    dagger.a aVar = yVar.l2;
                    if (aVar == null) {
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    }
                    Object obj4 = aVar.get();
                    obj4.getClass();
                    in.swiggy.android.clusterwidget.k.I0(kVar2, cVar6, (in.swiggy.android.viewmodelfactoryutils.l) obj4, yVar.E5, (HashMap) yVar.x5.getF87262a(), null, 112);
                }
                if (kVar2 != null) {
                    arrayList.set(0, kVar2);
                }
            }
        }
        in.swiggy.android.food.utils.m mVarO5 = yVar.o5();
        if (arrayList.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) it.next();
            if (aVar2 instanceof in.swiggy.android.discovery.viewmodels.e) {
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar = ((in.swiggy.android.discovery.viewmodels.e) aVar2).l2;
                if (((bVar == null || (aVarA = bVar.a()) == null) ? null : aVarA.o()) == UIType.SWIGGY_AI) {
                    z = true;
                    break;
                }
            }
        }
        mVarO5.k(z);
        observableArrayList.addAll(arrayList);
        yVar.d4 = observableArrayList.size();
        yVar.e4 = -1;
        in.swiggy.android.clusterwidget.masthead.i iVarS4 = yVar.S4();
        ObservableArrayList observableArrayList2 = iVarS4.f31259f;
        ObservableBoolean observableBoolean2 = iVarS4.w;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj5 : observableArrayList2) {
            if (obj5 instanceof in.swiggy.android.clusterwidget.k) {
                arrayList2.add(obj5);
            }
        }
        for (Object obj6 : arrayList2) {
            if (((in.swiggy.android.clusterwidget.k) obj6).h1()) {
                obj = obj6;
                break;
            }
        }
        in.swiggy.android.clusterwidget.k kVar3 = (in.swiggy.android.clusterwidget.k) obj;
        if (kVar3 == null) {
            iVarS4.d(true);
        } else {
            iVarS4.E = Integer.valueOf(iVarS4.f().a());
            observableBoolean2.f(true);
            iVarS4.A = kVar3.f31194c.a().r();
            iVarS4.a(kVar3.x1);
            iVarS4.o();
            ((in.swiggy.android.clusterwidget.usecase.a) iVarS4.f31258e.invoke()).f31292c.f(observableBoolean2.b ? iVarS4.g() * (-1) : 0);
        }
        in.swiggy.android.blpathways.e eVarQ7 = yVar.q4();
        in.swiggy.android.blpathways.cache.d dVarD4 = eVarQ7.d();
        in.swiggy.android.blpathways.viewmodel.c cVar7 = eVarQ7.x;
        if (cVar7 == null) {
            dVarD4.f30541f = false;
        } else {
            dVarD4.getClass();
            cVar7.r = false;
        }
        yVar.U3.f(false);
        yVar.S3.f(false);
        yVar.O3.f(true);
        yVar.P3.f(true);
        observableBoolean.f(true);
        observableBoolean.b();
        yVar.I5.f(false);
        yVar.Q5.f(yVar.p6);
        yVar.F6();
        yVar.W6();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object T3(y yVar, ContinuationImpl continuationImpl) {
        FoodDiscoveryFragmentViewModel$probeHalfCardVisible$1 foodDiscoveryFragmentViewModel$probeHalfCardVisible$1;
        if (continuationImpl instanceof FoodDiscoveryFragmentViewModel$probeHalfCardVisible$1) {
            foodDiscoveryFragmentViewModel$probeHalfCardVisible$1 = (FoodDiscoveryFragmentViewModel$probeHalfCardVisible$1) continuationImpl;
            int i2 = foodDiscoveryFragmentViewModel$probeHalfCardVisible$1.f50895c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                foodDiscoveryFragmentViewModel$probeHalfCardVisible$1.f50895c = i2 - Integer.MIN_VALUE;
            } else {
                foodDiscoveryFragmentViewModel$probeHalfCardVisible$1 = new FoodDiscoveryFragmentViewModel$probeHalfCardVisible$1(yVar, continuationImpl);
            }
        } else {
            foodDiscoveryFragmentViewModel$probeHalfCardVisible$1 = new FoodDiscoveryFragmentViewModel$probeHalfCardVisible$1(yVar, continuationImpl);
        }
        Object objH = foodDiscoveryFragmentViewModel$probeHalfCardVisible$1.f50894a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = foodDiscoveryFragmentViewModel$probeHalfCardVisible$1.f50895c;
        int i4 = 1;
        if (i3 == 0) {
            kotlin.l.b(objH);
            kotlinx.coroutines.t tVar = new kotlinx.coroutines.t();
            yVar.T1.setValue(new in.swiggy.android.commons.utils.l(new m0(new n(tVar, i4))));
            FoodDiscoveryFragmentViewModel$probeHalfCardVisible$3 foodDiscoveryFragmentViewModel$probeHalfCardVisible$3 = new FoodDiscoveryFragmentViewModel$probeHalfCardVisible$3(tVar, null);
            foodDiscoveryFragmentViewModel$probeHalfCardVisible$1.f50895c = 1;
            objH = kotlinx.coroutines.f0.h(50L, foodDiscoveryFragmentViewModel$probeHalfCardVisible$3, foodDiscoveryFragmentViewModel$probeHalfCardVisible$1);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objH);
        }
        Boolean bool = (Boolean) objH;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007c A[EDGE_INSN: B:29:0x007c->B:30:0x007d BREAK  A[LOOP:0: B:23:0x0067->B:28:0x0079]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object U3(y yVar, ObservableArrayList observableArrayList, long j2, ContinuationImpl continuationImpl) {
        FoodDiscoveryFragmentViewModel$triggerAutoScroll$1 foodDiscoveryFragmentViewModel$triggerAutoScroll$1;
        kotlinx.coroutines.sync.c cVar;
        int i2;
        if (continuationImpl instanceof FoodDiscoveryFragmentViewModel$triggerAutoScroll$1) {
            foodDiscoveryFragmentViewModel$triggerAutoScroll$1 = (FoodDiscoveryFragmentViewModel$triggerAutoScroll$1) continuationImpl;
            int i3 = foodDiscoveryFragmentViewModel$triggerAutoScroll$1.f50913f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                foodDiscoveryFragmentViewModel$triggerAutoScroll$1.f50913f = i3 - Integer.MIN_VALUE;
            } else {
                foodDiscoveryFragmentViewModel$triggerAutoScroll$1 = new FoodDiscoveryFragmentViewModel$triggerAutoScroll$1(yVar, continuationImpl);
            }
        } else {
            foodDiscoveryFragmentViewModel$triggerAutoScroll$1 = new FoodDiscoveryFragmentViewModel$triggerAutoScroll$1(yVar, continuationImpl);
        }
        Object obj = foodDiscoveryFragmentViewModel$triggerAutoScroll$1.f50911d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = foodDiscoveryFragmentViewModel$triggerAutoScroll$1.f50913f;
        if (i4 == 0) {
            kotlin.l.b(obj);
            cVar = yVar.H;
            foodDiscoveryFragmentViewModel$triggerAutoScroll$1.f50909a = observableArrayList;
            foodDiscoveryFragmentViewModel$triggerAutoScroll$1.b = cVar;
            foodDiscoveryFragmentViewModel$triggerAutoScroll$1.f50910c = j2;
            foodDiscoveryFragmentViewModel$triggerAutoScroll$1.f50913f = 1;
            if (cVar.a(foodDiscoveryFragmentViewModel$triggerAutoScroll$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = foodDiscoveryFragmentViewModel$triggerAutoScroll$1.f50910c;
            kotlinx.coroutines.sync.c cVar2 = foodDiscoveryFragmentViewModel$triggerAutoScroll$1.b;
            ObservableArrayList observableArrayList2 = foodDiscoveryFragmentViewModel$triggerAutoScroll$1.f50909a;
            kotlin.l.b(obj);
            cVar = cVar2;
            observableArrayList = observableArrayList2;
        }
        long j3 = j2;
        try {
            boolean z = in.swiggy.android.discovery.utils.f.f43186a;
            observableArrayList.getClass();
            if (!in.swiggy.android.discovery.utils.f.f43186a) {
                i2 = -1;
                break;
            }
            if (in.swiggy.android.discovery.utils.e.f43185a[in.swiggy.android.discovery.utils.f.b.ordinal()] != 1) {
                i2 = -1;
                break;
            }
            Iterator<T> it = observableArrayList.iterator();
            int i5 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.mxn.feature.habitforming.b) {
                    i2 = i5;
                    break;
                }
                i5++;
            }
            if (i2 != -1) {
                in.swiggy.android.discovery.utils.f.f43186a = false;
                in.swiggy.android.discovery.utils.f.b = ActionScrollToWidgetType.INVALID;
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), in.swiggy.android.commons.utils.f.c().plus(in.swiggy.android.commons.utils.f.b().w2()), null, new FoodDiscoveryFragmentViewModel$triggerAutoScroll$lambda$0$$inlined$delayOnUiThread$1(j3, null, yVar, i2), 2);
            }
            return Unit.f87273a;
        } finally {
            cVar.e(null);
        }
    }

    public static in.swiggy.android.tejas.feature.listing.facets.model.b e5(List list) {
        Object next;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((in.swiggy.android.tejas.feature.listing.facets.model.b) next).a().o() != UIType.SWIGGY_AI) {
                return (in.swiggy.android.tejas.feature.listing.facets.model.b) next;
            }
        }
        next = null;
        return (in.swiggy.android.tejas.feature.listing.facets.model.b) next;
    }

    public static /* synthetic */ void y6(y yVar, RequestMode requestMode) {
        yVar.x6(ApiSource.Others, requestMode);
    }

    @Override // in.swiggy.android.facets.a
    public final void A(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, View view, HashMap map, String str) {
        view.getClass();
        map.getClass();
    }

    public final Set A4() {
        return this.A3;
    }

    public final void A5(ListingMenuItem listingMenuItem, String str) {
        ICartServiceProvider iCartServiceProvider = this.j2;
        if (iCartServiceProvider == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        String str2 = listingMenuItem.getRestaurant().mId;
        str2.getClass();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str2).getCart();
        int iS = cart.S();
        String strG0 = cart.g0();
        strG0.getClass();
        if (StringsKt.T(strG0)) {
            strG0 = null;
        }
        if (strG0 == null && (strG0 = listingMenuItem.getRestaurant().mId) == null) {
            strG0 = "";
        }
        boolean z = this.f2;
        LinkedHashMap linkedHashMap = this.e2;
        if (!z) {
            ICartServiceProvider iCartServiceProvider2 = this.j2;
            if (iCartServiceProvider2 == null) {
                Intrinsics.l("cartServiceProvider");
                throw null;
            }
            for (MroCartEntry mroCartEntry : iCartServiceProvider2.getActiveCartEntries()) {
                in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = mroCartEntry.getCart();
                String restaurantId = mroCartEntry.getContext().getRestaurantId();
                if (StringsKt.T(restaurantId)) {
                    restaurantId = null;
                }
                if (restaurantId != null) {
                    linkedHashMap.put(restaurantId, Integer.valueOf(cart2.S()));
                }
            }
            this.f2 = true;
        }
        Integer num = (Integer) linkedHashMap.get(strG0);
        int iIntValue = num != null ? num.intValue() : Intrinsics.e(this.d2, strG0) ? this.c2 : 0;
        if (iIntValue > iS) {
            iIntValue = 0;
        }
        if (StringsKt.T(this.d2) && iIntValue > 0) {
            this.d2 = strG0;
        }
        if ((iS == 1 && iIntValue - iS == 0) || !Intrinsics.e(this.d2, strG0)) {
            this.d2 = "";
            iIntValue = 0;
        }
        boolean zE = Intrinsics.e(this.d2, strG0);
        boolean z2 = iIntValue < iS;
        boolean z3 = this.G3;
        if (!zE && z2) {
            in.swiggy.android.repositories.interfaces.b bVar = this.H2;
            if (bVar == null) {
                Intrinsics.l("xpExperimentContext");
                throw null;
            }
            IFeatureFlags iFeatureFlags = this.f50971j;
            iFeatureFlags.getClass();
            boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_skip_to_dish_page"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
            boolean zEquals = ((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("search_skip_dish_add", "dish_page").equals("dish_page");
            if (zO && !zEquals && !this.b2 && !z3) {
                this.b2 = true;
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new FoodDiscoveryFragmentViewModel$handleMenuCartItemNavigation$1(this, listingMenuItem, str, null), 3);
            }
        }
        this.d2 = strG0;
        this.c2 = iS;
        if (StringsKt.T(strG0)) {
            return;
        }
        if (iS == 0) {
            linkedHashMap.remove(strG0);
        } else {
            linkedHashMap.put(strG0, Integer.valueOf(iS));
        }
    }

    public final void A6() {
        ObservableBoolean observableBoolean;
        if (this.I.b) {
            return;
        }
        ObservableField observableField = this.J;
        in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
        if (iVar != null) {
            iVar.q0 = "";
        }
        if (iVar != null && (observableBoolean = iVar.e0) != null) {
            observableBoolean.f(false);
        }
        in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
        if (iVar2 != null) {
            iVar2.l(false);
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void B() {
        S4().y();
    }

    @Override // in.swiggy.android.mndutils.explicitSignals.helpers.a
    public final void B1() {
        this.S.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.u.f57388a));
    }

    @Override // in.swiggy.android.facets.a
    public final void B2(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, HashMap map, String str, Map map2) {
        eVar.getClass();
        map.getClass();
        String str2 = this.E;
        w4();
        str2.getClass();
        AnalyticsData analyticsData = new AnalyticsData(str2, null, "null~".concat(str2), null, null, null, null, map2, ModuleDescriptor.MODULE_VERSION, null);
        FoodDiscoveryFragmentViewModel$onHalfCardFacetSelected$1 foodDiscoveryFragmentViewModel$onHalfCardFacetSelected$1 = new FoodDiscoveryFragmentViewModel$onHalfCardFacetSelected$1(3, this, y.class, "onHalfCardApplyClicked", "onHalfCardApplyClicked(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/HashMap;)V", 0);
        BusinessLine businessLine = BusinessLine.Food;
        String str3 = this.E;
        this.f50973l.getClass();
        this.S.setValue(new in.swiggy.android.commons.utils.l(new u0(businessLine, ThemeType.DEFAULT, analyticsData, eVar, str, str3, map, foodDiscoveryFragmentViewModel$onHalfCardFacetSelected$1)));
    }

    public final in.swiggy.android.feature.explicitSignals.helpers.d B4() {
        return (in.swiggy.android.feature.explicitSignals.helpers.d) this.Z5.getF87262a();
    }

    public final void B5(String str) {
        w4().b.a(str);
        if (w4().b.f23836a) {
            y6(this, RequestMode.REQUEST_MODE_MANUAL_REFRESH.INSTANCE);
            w4().b.f23836a = false;
        }
    }

    public final void B6() {
        in.swiggy.android.blpathways.cache.d dVarD = q4().d();
        ((in.swiggy.android.blpathways.cache.e) dVarD.f30540e.getF87262a()).b.clear();
        Iterator it = ((Iterable) dVarD.f30538c.invoke()).iterator();
        while (it.hasNext()) {
            in.swiggy.android.nux.fragments.b.w((in.swiggy.android.blpathways.viewmodel.c) it.next());
        }
        dVarD.c();
        this.s2.clear();
    }

    public final dagger.a C4() {
        dagger.a aVar = this.E4;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("filterSuggestionsViewModel");
        throw null;
    }

    public final void C5(in.swiggy.koordinates.addressDefaulting.models.i iVar, Nudge nudge) {
        if (iVar != null) {
            this.f50968g.getClass();
            if ((iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f) || (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.d)) {
                return;
            }
        }
        ObservableField observableField = this.J;
        if (nudge != null) {
            in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
            if (iVar2 != null) {
                W4();
                androidx.transition.h.I(iVar2, nudge);
                return;
            }
            return;
        }
        in.swiggy.android.feature.address.dormantNudges.a aVar = this.f50969h;
        if (aVar.f47633d || this.s.f64514f) {
            return;
        }
        aVar.f47633d = true;
        in.swiggy.android.discovery.viewmodels.i iVar3 = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
        if (iVar3 != null) {
            W4();
            iVar3.A();
        }
    }

    public final void C6() {
        this.p0 = false;
    }

    public final in.swiggy.android.discovery.utils.cache.f D4() {
        in.swiggy.android.discovery.utils.cache.f fVar = this.T2;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.l("foodDiscoveryCacheUtils");
        throw null;
    }

    public final void D5(String str, String str2, boolean z) {
        str2.getClass();
        in.swiggy.android.analytics.interfaces.a aVarQ4 = Q4();
        aVarQ4.a(aVarQ4.t(this.E, "impression-successful-opt-notification", str, 9999));
        this.S.setValue(new in.swiggy.android.commons.utils.l(new c4(Z4().a(new s(this, 2)))));
    }

    public final void D6() {
        ObservableBoolean observableBoolean = this.z5;
        observableBoolean.f(false);
        observableBoolean.b();
        ObservableBoolean observableBoolean2 = this.A5;
        observableBoolean2.f(false);
        observableBoolean2.b();
    }

    public final MutableLiveData E4() {
        return this.X1;
    }

    public final void E5() {
        if (this.M3) {
            u1 u1Var = this.L3;
            if (u1Var != null) {
                u1Var.e(null);
            }
            u1 u1VarW = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new FoodDiscoveryFragmentViewModel$handleRefreshListing$1(this, null), 3);
            this.L3 = u1VarW;
            this.b3.add(u1VarW);
        }
    }

    public final void E6(int i2, int i3) {
        this.j4.invoke(Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public final String F4() {
        return (String) this.o5.getF87262a();
    }

    public final void F5(in.swiggy.android.discovery.pageskeleton.datamanager.e eVar) {
        BottomBarInfo data;
        BottomBarEntity bottomBarEntityD = this.f50974m.d(this.q, "swiggy://restaurantList");
        BottomBarItemThemeConfig lightThemeConfigs = null;
        if (!(eVar instanceof in.swiggy.android.discovery.pageskeleton.datamanager.c)) {
            in.swiggy.android.mndutils.theming.f fVarK4 = K4();
            fVarK4.f57454c[4] = null;
            fVarK4.g(fVarK4.b(), false, true);
            B();
            return;
        }
        in.swiggy.android.mndutils.theming.f fVarK5 = K4();
        if (bottomBarEntityD != null && (data = bottomBarEntityD.getData()) != null) {
            lightThemeConfigs = data.getLightThemeConfigs();
        }
        fVarK5.f(lightThemeConfigs, in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_LIGHT);
    }

    public final void F6() {
        if (!this.x1) {
            h4();
            return;
        }
        int i2 = this.p1;
        f0 f0Var = this.f50974m;
        ObservableInt observableInt = f0Var.o;
        int iZ3 = observableInt.b + q4().e().Z3();
        Integer num = (Integer) f0Var.f42216k.getF87262a();
        int i3 = observableInt.b;
        com.google.android.play.core.appupdate.b.Q(f0Var.f42209d.c(), ((in.swiggy.android.commons.utils.contextservice.b) f0Var.f42208c).f31949a);
        o4().b();
        q4().e().getClass();
        num.getClass();
        this.g1.f(new in.swiggy.android.food.utils.l(iZ3, i2, Integer.valueOf(iZ3), new t(this, i2, 0), new t(this, i2, 1)));
    }

    @Override // in.swiggy.android.mndutils.explicitSignals.helpers.a
    public final void G2(String str, int i2, List list) {
        list.getClass();
        str.getClass();
        this.S.setValue(new in.swiggy.android.commons.utils.l(new n1(str, i2, B4().d())));
    }

    public final in.swiggy.android.feature.header.e G4() {
        in.swiggy.android.feature.header.e eVar = this.W2;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.l("headerWidgetUseCase");
        throw null;
    }

    public final void G5() {
        w4().f43199d.clear();
        w4().f43202g.clear();
        y6(this, RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE);
    }

    public final void G6() {
        ObservableBoolean observableBoolean = this.V3;
        observableBoolean.f(true);
        observableBoolean.b();
        ObservableBoolean observableBoolean2 = this.l4;
        observableBoolean2.f(true);
        observableBoolean2.b();
        ObservableInt observableInt = this.o4;
        observableInt.f(0);
        observableInt.b();
        n4().a(0);
    }

    public final String H4() {
        String value;
        IFeatureFlags iFeatureFlags = this.f50971j;
        return (com.facebook.appevents.j.O(iFeatureFlags.getValue("hide_overlay_kill_switch"), false) || (value = iFeatureFlags.getValue("hide_overlays")) == null) ? "default" : value;
    }

    public final boolean H5() {
        Bundle bundle = this.f57508a;
        String string = bundle != null ? bundle.getString("deeplink") : null;
        dagger.a aVar = this.U2;
        if (aVar == null) {
            Intrinsics.l("dynamicBottomBarHelper");
            throw null;
        }
        List listB = ((in.swiggy.android.apputils.bottombar.d) aVar.get()).b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (Intrinsics.e(((BottomBarInfo) obj).getCta().getLink(), string)) {
                arrayList.add(obj);
            }
        }
        BottomBarInfo bottomBarInfo = (BottomBarInfo) CollectionsKt.firstOrNull(arrayList);
        return Intrinsics.e(bottomBarInfo != null ? bottomBarInfo.getBlIdentifier() : null, in.swiggy.android.apputils.discovery.a.f30319c) && in.swiggy.android.apputils.discovery.a.f30318a && in.swiggy.android.apputils.discovery.a.b != null && in.swiggy.android.apputils.discovery.a.f30320d != null;
    }

    public final void H6(String str) {
        in.swiggy.android.analytics.interfaces.a aVarQ4 = Q4();
        aVarQ4.a(aVarQ4.f(9999, this.E, "timer-refresh", String.valueOf(this.z4), str));
    }

    public final in.swiggy.android.listingkit.interfaces.k I() {
        in.swiggy.android.listingkit.interfaces.k kVar = this.q2;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void I2(final in.swiggy.android.listingkit.actions.c cVar, final in.swiggy.android.mvvm.base.a aVar) {
        cVar.getClass();
        aVar.getClass();
        if (aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.g) {
            if (cVar instanceof in.swiggy.android.listingkit.actions.a) {
                B4().b(((in.swiggy.android.listingkit.actions.a) cVar).f55412a, (in.swiggy.android.widget.rxcards.kit.contracts.g) aVar);
                return;
            } else {
                if (cVar instanceof in.swiggy.android.listingkit.actions.b) {
                    B4().n((in.swiggy.android.widget.rxcards.kit.contracts.g) aVar);
                    return;
                }
                return;
            }
        }
        if (aVar instanceof in.swiggy.android.feature.explicitSignals.viewmodels.d) {
            if (cVar instanceof in.swiggy.android.feature.explicitSignals.viewmodels.g) {
                B4().o(((in.swiggy.android.feature.explicitSignals.viewmodels.g) cVar).f48701a, (in.swiggy.android.feature.explicitSignals.viewmodels.d) aVar);
                return;
            } else if (cVar instanceof in.swiggy.android.feature.explicitSignals.viewmodels.e) {
                B4().a((in.swiggy.android.feature.explicitSignals.viewmodels.d) aVar);
                return;
            } else {
                if (cVar instanceof in.swiggy.android.feature.explicitSignals.viewmodels.f) {
                    B4().l((in.swiggy.android.feature.explicitSignals.viewmodels.d) aVar);
                    return;
                }
                return;
            }
        }
        if (aVar instanceof in.swiggy.android.widget.primaryfilters.internal.e) {
            in.swiggy.android.widget.primaryfilters.internal.e eVar = (in.swiggy.android.widget.primaryfilters.internal.e) aVar;
            w4().f43198c.c(cVar, eVar, new in.swiggy.android.tejas.feature.restaurant.model.f(PrimaryFilterSource.SELECTED_PRIMARY_FILTER_SOURCE_INLINE_MODE.toString(), String.valueOf(eVar.f76437l)));
            return;
        }
        if (!(aVar instanceof in.swiggy.android.widget.primaryfilters.internal.n)) {
            if (aVar instanceof in.swiggy.android.widgetitem.dishfirst.kit.b) {
                final int i2 = 0;
                x5(cVar, new Function0(this) { // from class: in.swiggy.android.food.pageviewmodels.p
                    public final /* synthetic */ y b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i3 = i2;
                        in.swiggy.android.mvvm.base.a aVar2 = aVar;
                        in.swiggy.android.listingkit.actions.c cVar2 = cVar;
                        y yVar = this.b;
                        switch (i3) {
                            case 0:
                                ((w0) yVar.E3.getF87262a()).c(cVar2, (in.swiggy.android.widgetitem.dishfirst.kit.b) aVar2);
                                break;
                            default:
                                ((w0) yVar.E3.getF87262a()).d(cVar2, (in.swiggy.android.widgetitem.dishfirst.kit.a) aVar2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                });
                return;
            } else {
                if (aVar instanceof in.swiggy.android.widgetitem.dishfirst.kit.a) {
                    final int i3 = 1;
                    x5(cVar, new Function0(this) { // from class: in.swiggy.android.food.pageviewmodels.p
                        public final /* synthetic */ y b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i4 = i3;
                            in.swiggy.android.mvvm.base.a aVar2 = aVar;
                            in.swiggy.android.listingkit.actions.c cVar2 = cVar;
                            y yVar = this.b;
                            switch (i4) {
                                case 0:
                                    ((w0) yVar.E3.getF87262a()).c(cVar2, (in.swiggy.android.widgetitem.dishfirst.kit.b) aVar2);
                                    break;
                                default:
                                    ((w0) yVar.E3.getF87262a()).d(cVar2, (in.swiggy.android.widgetitem.dishfirst.kit.a) aVar2);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    });
                    return;
                }
                return;
            }
        }
        in.swiggy.android.widget.primaryfilters.internal.h hVar = cVar instanceof in.swiggy.android.widget.primaryfilters.internal.h ? (in.swiggy.android.widget.primaryfilters.internal.h) cVar : null;
        if (hVar != null) {
            in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVar2 = hVar.f76440a;
            if (!kotlin.collections.a0.j(VegModeSelectType.VEG_MODE_TYPE_INVALID, VegModeSelectType.VEG_MODE_TYPE_NONE).contains(hVar2.d())) {
                c0 c0Var = this.s3;
                if (c0Var == null) {
                    Intrinsics.l("swiggyDataSourceHandler");
                    throw null;
                }
                if (!c0Var.c()) {
                    String strC = hVar2.c();
                    w4().f43199d.clear();
                    w4().f43202g.clear();
                    x0(strC, RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE);
                    return;
                }
            }
            X6(hVar2.b());
        }
    }

    public final in.swiggy.android.feature.home.c I4() {
        in.swiggy.android.blpathways.e eVarQ4 = q4();
        in.swiggy.android.blpathways.cache.d dVarD = eVarQ4.d();
        in.swiggy.android.blpathways.viewmodel.c cVar = eVarQ4.x;
        if (cVar == null) {
            return dVarD.f30543h;
        }
        dVarD.getClass();
        return cVar.s;
    }

    public final boolean I5() {
        return this.z4;
    }

    public final void I6(Boolean bool, boolean z) {
        if (bool != null) {
            in.swiggy.android.analytics.newrelic.b bVar = this.C2;
            if (bVar == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            Pair pair = new Pair("home_cached_response", bool);
            Pair pair2 = new Pair("home_first_page", Boolean.valueOf(z));
            D4();
            Boolean bool2 = Boolean.FALSE;
            Pair pair3 = new Pair("is_cached_from_splash", bool2);
            D4();
            bVar.a("food_api_response_cache", p0.i(pair, pair2, pair3, new Pair("is_from_splash", bool2)));
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void J1(RestaurantEntity restaurantEntity, Map map, in.swiggy.koordinates.core.e eVar, Map map2, in.swiggy.android.widget.rxcards.viewmodels.l lVar) {
        restaurantEntity.getClass();
        eVar.getClass();
        this.S.setValue(new in.swiggy.android.commons.utils.l(new m1(restaurantEntity, map, eVar, map2, lVar)));
    }

    public final f0 J4() {
        return this.f50974m;
    }

    public final boolean J5() {
        HashMap map = w4().n;
        if (map == null) {
            return false;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (!((Collection) ((Map.Entry) it.next()).getValue()).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    public final void J6(List list) {
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVarF;
        String strB;
        List listB;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.c cVarA;
        List listA;
        in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b bVar;
        boolean zE = Intrinsics.e(this.U5.b, Boolean.TRUE);
        ObservableInt observableInt = this.u3;
        if (zE) {
            observableInt.f(B6);
            return;
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof in.swiggy.android.tejas.feature.home.transformers.g) {
                    arrayList.add(obj);
                }
            }
            in.swiggy.android.tejas.feature.home.transformers.g gVar = (in.swiggy.android.tejas.feature.home.transformers.g) CollectionsKt.firstOrNull(arrayList);
            if (gVar == null || (listB = gVar.b()) == null) {
                bVarF = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listB) {
                    if (obj2 instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a) {
                        arrayList2.add(obj2);
                    }
                }
                in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a aVar = (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a) CollectionsKt.firstOrNull(arrayList2);
                if (aVar == null || (cVarA = aVar.a()) == null || (listA = cVarA.a()) == null || (bVar = (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b) CollectionsKt.firstOrNull(listA)) == null) {
                    bVarF = null;
                } else {
                    bVarF = bVar.f();
                }
            }
        } else {
            bVarF = null;
        }
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a aVar2 = bVarF instanceof in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a ? (in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a) bVarF : null;
        int iQ = -1;
        if (aVar2 != null && (strB = aVar2.b()) != null) {
            iQ = com.facebook.appevents.internal.e.Q(strB, -1);
        }
        observableInt.f(iQ);
    }

    @Override // in.swiggy.android.bottombar.interfaces.e
    public final void K1(boolean z) {
        int i2;
        in.swiggy.android.mvvm.services.k kVar = this.f50966e;
        ObservableInt observableInt = this.W3;
        if (z) {
            observableInt.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_56dp));
            i2 = 0;
        } else {
            observableInt.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
            i2 = 8;
        }
        this.d6.f(Integer.valueOf(i2));
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void K3(int i2, int i3, Intent intent) throws Throwable {
        String stringExtra;
        String stringExtra2;
        IFeatureFlags iFeatureFlags = this.f50971j;
        SharedPreferences sharedPreferences = this.f50965d;
        Lazy lazy = this.v6;
        f0 f0Var = this.f50974m;
        MediatorLiveData mediatorLiveData = this.S;
        if (i3 == -1) {
            if (i2 == 22) {
                if (intent != null) {
                    in.swiggy.android.ratingkit.a aVar = this.x2;
                    if (aVar == null) {
                        Intrinsics.l("rateLessThanFourUtility");
                        throw null;
                    }
                    aVar.a(intent);
                }
                if (intent != null && (stringExtra2 = intent.getStringExtra("rating")) != null) {
                    mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.f(stringExtra2)));
                    in.swiggy.android.ratingkit.interfaces.a aVar2 = this.w2;
                    if (aVar2 == null) {
                        Intrinsics.l("ratingLauncherUtility");
                        throw null;
                    }
                    ((in.swiggy.android.feature.rating.b) aVar2).e(stringExtra2);
                }
                if (intent != null && (stringExtra = intent.getStringExtra("ratingDE")) != null) {
                    in.swiggy.android.ratingkit.interfaces.a aVar3 = this.w2;
                    if (aVar3 == null) {
                        Intrinsics.l("ratingLauncherUtility");
                        throw null;
                    }
                    ((in.swiggy.android.feature.rating.b) aVar3).d(stringExtra);
                }
            } else if (i2 == 145) {
                boolean z = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
                in.swiggy.android.discovery.category.p pVar = (in.swiggy.android.discovery.category.p) lazy.getF87262a();
                boolean zO = com.facebook.appevents.j.O(pVar != null ? pVar.getIsEnabled() : null, false);
                s4();
                boolean zD = in.swiggy.android.discovery.pageviewmodels.n.d(f0Var, zO, sharedPreferences, iFeatureFlags);
                if (zD && P5()) {
                    mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new g3(BusinessLine.Food)));
                } else {
                    if (q4().a(!zD && P5())) {
                        q4().g();
                    } else {
                        S6(M5() && P5());
                    }
                }
            }
        } else if (i2 == 145) {
            boolean z2 = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
            in.swiggy.android.discovery.category.p pVar2 = (in.swiggy.android.discovery.category.p) lazy.getF87262a();
            boolean zO2 = com.facebook.appevents.j.O(pVar2 != null ? pVar2.getIsEnabled() : null, false);
            s4();
            boolean zD2 = in.swiggy.android.discovery.pageviewmodels.n.d(f0Var, zO2, sharedPreferences, iFeatureFlags);
            if (zD2 && P5()) {
                mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new g3(BusinessLine.Food)));
            } else {
                if (q4().a(!zD2 && P5())) {
                    q4().g();
                } else {
                    S6(M5() && P5());
                }
            }
        }
        if (i2 == 257) {
            LambdaSubscriber lambdaSubscriber = this.J4;
            if (com.facebook.appevents.j.C(lambdaSubscriber != null ? Boolean.valueOf(lambdaSubscriber.isDisposed()) : null)) {
                k5().f62804e = false;
                LambdaSubscriber lambdaSubscriber2 = this.J4;
                if (lambdaSubscriber2 != null) {
                    SubscriptionHelper.cancel(lambdaSubscriber2);
                }
            }
            if (i3 != -1) {
                in.swiggy.android.discovery.utils.j jVarW4 = w4();
                ArrayList arrayList = k5().f62807h;
                arrayList.getClass();
                jVarW4.f43205j = in.swiggy.android.mxn.feature.filters.a.f(arrayList);
                w4().f43208m = in.swiggy.android.mxn.feature.filters.a.b(k5().f62805f);
                return;
            }
            in.swiggy.koordinates.core.e eVar = this.X3;
            Double dValueOf = eVar != null ? Double.valueOf(eVar.f85061a) : null;
            in.swiggy.koordinates.core.e eVar2 = this.X3;
            Double dValueOf2 = eVar2 != null ? Double.valueOf(eVar2.b) : null;
            if (eVar == null || dValueOf == null || dValueOf2 == null) {
                return;
            }
            z5(k5().a(), ApiSource.Filters, RequestMode.REQUEST_MODE_INVALID.INSTANCE);
        }
    }

    public final in.swiggy.android.mndutils.theming.f K4() {
        return (in.swiggy.android.mndutils.theming.f) this.T5.getF87262a();
    }

    public final boolean K5() {
        in.swiggy.android.feature.home.c cVarI4 = I4();
        if (cVarI4 == null || !com.facebook.appevents.j.O(this.f50971j.getValue("enable_food_page_cppopup"), com.facebook.appevents.j.O("true", true)) || cVarI4.s.isEmpty()) {
            return false;
        }
        cVarI4.b();
        return false;
    }

    public final void K6(k0 k0Var) {
        this.g2 = k0Var;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void L3() {
        Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) t4()).u().z();
        numZ.getClass();
        this.y4.f(numZ.intValue());
        boolean z = in.swiggy.android.constants.f.f39054a;
        MediatorLiveData mediatorLiveData = this.S;
        if (z && !in.swiggy.android.constants.f.b && !in.swiggy.android.constants.f.f39055c) {
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(p3.f57355a));
        } else if (in.swiggy.android.constants.f.b) {
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(o3.f57349a));
        }
        this.G5 = true;
        in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) this.J.b;
        if (iVar != null) {
            iVar.s();
        }
        this.f4 = false;
        if (this.g4 && this.z4) {
            b4();
            y6(this, RequestMode.REQUEST_MODE_LOCATION_UPDATE.INSTANCE);
        } else {
            E5();
        }
        this.g4 = false;
    }

    public final boolean L4() {
        in.swiggy.android.blpathways.e eVarQ4 = q4();
        in.swiggy.android.blpathways.cache.d dVarD = eVarQ4.d();
        in.swiggy.android.blpathways.viewmodel.c cVar = eVarQ4.x;
        if (cVar == null) {
            return dVarD.f30541f;
        }
        dVarD.getClass();
        return cVar.r;
    }

    public final boolean L5() {
        return S5() || U5();
    }

    public final void L6(boolean z) {
        this.z4 = z;
        this.u5.f59413i = z;
        String strC = q4().c();
        dagger.a aVar = this.r2;
        if (aVar == null) {
            Intrinsics.l("cartCroutonBannerUseCase");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        in.swiggy.android.feature.landing.croutonbanner.b bVar = (in.swiggy.android.feature.landing.croutonbanner.b) obj;
        if (!z) {
            bVar.c(CartCroutonPage.FOOD, this);
            return;
        }
        CartCroutonPage cartCroutonPage = CartCroutonPage.FOOD;
        in.swiggy.android.feature.landing.croutonbanner.c cVar = (in.swiggy.android.feature.landing.croutonbanner.c) this.s2.get(strC);
        if (cVar == null) {
            cVar = new in.swiggy.android.feature.landing.croutonbanner.c();
        }
        bVar.b(cartCroutonPage, cVar, strC, this);
    }

    public final MutableLiveData M4() {
        return this.l6;
    }

    public final boolean M5() {
        if (O5() || this.f50969h.f47634e || in.swiggy.android.utils.w.f68107g || !this.z4 || this.S5) {
            return false;
        }
        in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) this.J.b;
        return com.facebook.appevents.j.C(iVar != null ? Boolean.valueOf(iVar.A0) : null) && !in.swiggy.android.moviebeam.context.b.e();
    }

    public final void M6() {
        this.z = true;
    }

    @Override // in.swiggy.android.discovery.itemremover.a
    public final void N2(in.swiggy.android.feature.listing.reminderbanner.a aVar) {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new FoodDiscoveryFragmentViewModel$removeItem$1(this, aVar, null), 3);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void N3() {
        this.G5 = false;
        this.f4 = true;
        this.S.setValue(new in.swiggy.android.commons.utils.l(j0.f57304a));
    }

    public final dagger.a N4() {
        dagger.a aVar = this.k3;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("lazyAppBarLayoutConfig");
        throw null;
    }

    public final void N5(in.swiggy.android.searchresults.f fVar) {
        y yVar;
        Function0 foodDiscoveryFragmentViewModel$isInternetConnected$1;
        fVar.getClass();
        if (this.a2) {
            m mVar = new m(this, 20);
            if (!this.z4 || this.f4) {
                yVar = this;
                foodDiscoveryFragmentViewModel$isInternetConnected$1 = mVar;
            } else {
                yVar = this;
                foodDiscoveryFragmentViewModel$isInternetConnected$1 = new FoodDiscoveryFragmentViewModel$isInternetConnected$1(0, yVar, y.class, "forceRefreshFromRetry", "forceRefreshFromRetry()V", 0);
            }
            fVar.a(foodDiscoveryFragmentViewModel$isInternetConnected$1, yVar.Q4(), "food-page", ViewModelKt.getViewModelScope(yVar), false);
            yVar.a2 = false;
        }
    }

    public final void N6(boolean z) {
        this.x6 = z;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        g6();
    }

    public final MediatorLiveData O4() {
        return this.U1;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    public final boolean O5() {
        in.swiggy.koordinates.addressDefaulting.models.i iVar;
        boolean z;
        if (!this.A4 && !this.B4) {
            if (this.G5 && ((in.swiggy.android.commons.utils.contextservice.b) t4()).J() && !Y5() && !com.facebook.appevents.codeless.i.f15996a) {
                in.swiggy.android.compass.defaulting.d dVar = this.f50968g;
                if (!dVar.f33062f && (iVar = dVar.f33063g) != null) {
                    if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.c) {
                        LinkedList linkedListE = ((in.swiggy.android.repositories.saveablecontexts.f) R4()).E();
                        linkedListE.getClass();
                        if (linkedListE.isEmpty()) {
                            z = false;
                        } else {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                    if ((iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f) || (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.d) || (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.e) || z) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void O6() {
        if (com.facebook.appevents.j.O(this.f50971j.getValue("enable_food_page_cppopup"), com.facebook.appevents.j.O("true", true))) {
            P6();
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        V4().h(null, this.E, null);
        WeakReference weakReference = new WeakReference(this);
        int i2 = 0;
        if (V4().c() == null) {
            V4().g(new l(weakReference, i2));
        }
        if (V4().b() == null) {
            V4().f(new n(weakReference, i2));
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), this.t.R0(), null, new FoodDiscoveryFragmentViewModel$evaluateReDefaultingL2$1(this, null), 2);
        if (this.x6) {
            return;
        }
        h6();
    }

    public final MutableLiveData P4() {
        return this.X;
    }

    public final boolean P5() {
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f50967f).f85010f.getValue()).f84864a;
        in.swiggy.koordinates.core.e eVar2 = this.D;
        if (!Intrinsics.b(eVar2 != null ? Double.valueOf(eVar2.f85061a) : null, eVar.f85061a)) {
            return false;
        }
        in.swiggy.koordinates.core.e eVar3 = this.D;
        return Intrinsics.b(eVar3 != null ? Double.valueOf(eVar3.b) : null, eVar.b);
    }

    public final void P6() {
        in.swiggy.android.feature.home.c cVarI4;
        in.swiggy.android.feature.home.c cVarI5 = I4();
        if (Intrinsics.e(cVarI5 != null ? Boolean.valueOf(!cVarI5.s.isEmpty()) : null, Boolean.TRUE)) {
            if (!com.facebook.appevents.j.O(this.f50971j.getValue("wp_cp_popup_location_half_card_overlap_fix"), com.facebook.appevents.j.O("true", true))) {
                if ((!this.A4 || W4().e()) && (cVarI4 = I4()) != null) {
                    W4();
                    cVarI4.i(1);
                    return;
                }
                return;
            }
            if (O5()) {
                this.f6 = true;
                this.g6 = true;
                return;
            }
            in.swiggy.android.feature.home.c cVarI6 = I4();
            if (cVarI6 != null) {
                W4();
                cVarI6.i(1);
            }
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.a
    public final void Q0(ListingCardEntity listingCardEntity) {
        ArrayList arrayList;
        String requestId;
        String str;
        listingCardEntity.getClass();
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b)) {
            if (listingCardEntity instanceof MenuItemV2Entity) {
                if (this.Y4) {
                    MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity;
                    A5(menuItemV2Entity.getData(), menuItemV2Entity.getDeeplink());
                    return;
                }
                return;
            }
            if (listingCardEntity instanceof BoltMenuItemEntity) {
                BoltMenuItemEntity boltMenuItemEntity = (BoltMenuItemEntity) listingCardEntity;
                A5(boltMenuItemEntity.getData(), boltMenuItemEntity.getDeeplink());
                return;
            }
            return;
        }
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity;
        List listL = bVar.a().l();
        if (listL != null) {
            List<in.swiggy.android.tejas.feature.listing.facets.model.n> list = listL;
            arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            for (in.swiggy.android.tejas.feature.listing.facets.model.n nVar : list) {
                arrayList.add(new in.swiggy.android.tejas.oldapi.models.listing.e(nVar.e(), nVar.i(), nVar.g(), nVar.c(), nVar.d(), nVar.h() ? 1 : 0, 1, nVar.f()));
            }
        } else {
            arrayList = null;
        }
        k5().e(arrayList);
        k5().f62812m = bVar.a().m();
        List<in.swiggy.android.tejas.feature.listing.facets.model.e> listD = bVar.a().d();
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(listD, 10));
        for (in.swiggy.android.tejas.feature.listing.facets.model.e eVar : listD) {
            List<in.swiggy.android.tejas.feature.listing.facets.model.d> listE = eVar.e();
            ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(listE, 10));
            for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar : listE) {
                arrayList3.add(new in.swiggy.android.tejas.oldapi.models.listing.c(dVar.a().getTitle(), dVar.a().getId(), dVar.a().getSelected() ? 1 : 0, 1, null));
            }
            int i2 = w.f50961c[eVar.r().ordinal()];
            if (i2 == 1) {
                in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                str = in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RADIO;
            } else if (i2 == 2) {
                in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                str = in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_CHECKBOX;
            } else if (i2 != 3) {
                androidx.work.impl.model.p.j();
                return;
            } else {
                in.swiggy.android.tejas.oldapi.models.listing.b.INSTANCE.getClass();
                str = in.swiggy.android.tejas.oldapi.models.listing.b.TYPE_RANGE;
            }
            arrayList2.add(new in.swiggy.android.tejas.oldapi.models.listing.b(eVar.k(), eVar.j(), arrayList3, str, 1, eVar.t(), Boolean.TRUE, Boolean.valueOf(eVar.b()), eVar.n()));
        }
        k5().d(arrayList2);
        k5().b(arrayList2);
        this.J4 = (LambdaSubscriber) k5().b.p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).l(new g(4, new in.swiggy.android.dls.span.d(14, this, arrayList2)), new in.swiggy.android.docamerapaybill.fragments.a(new in.swiggy.android.feature.menuv2.viewmodel.c(18), 14));
        BusinessLine businessLine = BusinessLine.Food;
        String str2 = this.E;
        Boolean bool = (Boolean) this.U5.b;
        this.S.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.t0(businessLine, str2, bool != null ? bool.booleanValue() : false ? "gourmet_dark" : null)));
        in.swiggy.android.analytics.interfaces.a aVarQ4 = Q4();
        String str3 = this.E;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata = bVar.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = "null";
        }
        String widgetId = bVar.getWidgetId();
        aVar.getClass();
        Q4().d(aVarQ4.v(9999, str3, "click-sort-filter", str3, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId)));
    }

    @Override // in.swiggy.android.facets.a
    public final void Q2(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, View view, HashMap map, String str, Function1 function1) {
        view.getClass();
        map.getClass();
        function1.getClass();
    }

    public final in.swiggy.android.analytics.interfaces.a Q4() {
        in.swiggy.android.analytics.interfaces.a aVar = this.G2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final boolean Q5() {
        return com.facebook.appevents.j.O(this.f50971j.getValue("wp_masthead_pre_draw_sync_enabled_v2"), com.facebook.appevents.j.O("true", true));
    }

    public final void Q6() {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new FoodDiscoveryFragmentViewModel$showDynamicWidget$1(this, null), 3);
    }

    @Override // in.swiggy.android.facets.a
    public final void R(HashMap map, String str, Pair pair, boolean z) {
        String str2;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        map.getClass();
        o5().a();
        w4().f43199d.clear();
        if (this.I4 != null) {
            ((in.swiggy.android.smart_filters.f) h5().get()).f64445f = false;
        }
        w4().n = d4(map);
        Object objW = CollectionsKt.W(this.S4, this.t3);
        in.swiggy.android.discovery.viewmodels.e eVar = objW instanceof in.swiggy.android.discovery.viewmodels.e ? (in.swiggy.android.discovery.viewmodels.e) objW : null;
        if (eVar != null) {
            in.swiggy.android.tejas.feature.listing.facets.model.b bVar = eVar.l2;
            if (((bVar == null || (aVarA = bVar.a()) == null) ? null : aVarA.o()) != UIType.SWIGGY_AI && (str2 = eVar.D) != null) {
                ObservableArrayList observableArrayList = eVar.U;
                if (observableArrayList != null && observableArrayList.isEmpty()) {
                    eVar.D = null;
                    break;
                }
                Iterator<T> it = observableArrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        eVar.D = null;
                        break;
                    }
                    in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
                    if (aVar instanceof in.swiggy.android.viewmodels.c) {
                        Intrinsics.e(((in.swiggy.android.viewmodels.c) aVar).f68456a, str2);
                    } else if (aVar instanceof in.swiggy.android.viewmodels.l) {
                        in.swiggy.android.viewmodels.l lVar = (in.swiggy.android.viewmodels.l) aVar;
                        if ("sort".equals(str2) && lVar.f68517m) {
                            break;
                        }
                    } else if (aVar instanceof in.swiggy.android.view.filtergroup.d) {
                        in.swiggy.android.view.filtergroup.d dVar = (in.swiggy.android.view.filtergroup.d) aVar;
                        if (Intrinsics.e(dVar.getId(), str2) && dVar.isChecked()) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        int i2 = this.T4;
        if (i2 == -1) {
            i2 = this.S4;
        }
        y5(i2, true);
    }

    public final in.swiggy.android.repositories.interfaces.a R4() {
        in.swiggy.android.repositories.interfaces.a aVar = this.z2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mUser");
        throw null;
    }

    public final boolean R5() {
        return this.n == FilterUiType.New;
    }

    public final boolean R6(long j2) {
        in.swiggy.android.widget.primaryfilters.b bVar;
        int i2;
        boolean z = false;
        if (this.Y4 && this.z4 && !this.B4 && !in.swiggy.android.utils.w.f68107g && !this.f50969h.f47634e && !this.S5) {
            in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) this.J.b;
            if (com.facebook.appevents.j.C(iVar != null ? Boolean.valueOf(iVar.A0) : null) && !in.swiggy.android.moviebeam.context.b.e() && !in.swiggy.android.mxn.toing.a.b) {
                WeakReference weakReference = this.y;
                if (weakReference == null || (bVar = (in.swiggy.android.widget.primaryfilters.b) weakReference.get()) == null) {
                    this.z = true;
                    return true;
                }
                Iterator it = bVar.F.iterator();
                int i3 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i3 = -1;
                        break;
                    }
                    in.swiggy.android.widget.primaryfilters.internal.a aVar = (in.swiggy.android.widget.primaryfilters.internal.a) it.next();
                    if ((aVar instanceof in.swiggy.android.widget.primaryfilters.internal.c) && ((in.swiggy.android.widget.primaryfilters.internal.c) aVar).f76427a.c()) {
                        break;
                    }
                    i3++;
                }
                List listP = bVar.F;
                if (i3 >= 0) {
                    listP = CollectionsKt.P(listP, i3 + 1);
                }
                if (listP.size() >= 5) {
                    List<in.swiggy.android.widget.primaryfilters.internal.a> list = bVar.F;
                    if ((list instanceof Collection) && list.isEmpty()) {
                        i2 = 0;
                    } else {
                        i2 = 0;
                        for (in.swiggy.android.widget.primaryfilters.internal.a aVar2 : list) {
                            if ((aVar2 instanceof in.swiggy.android.widget.primaryfilters.internal.c) && ((in.swiggy.android.widget.primaryfilters.internal.c) aVar2).f76427a.m() != null && (i2 = i2 + 1) < 0) {
                                kotlin.collections.a0.o();
                                throw null;
                            }
                        }
                    }
                    if (i2 >= 5) {
                        z = true;
                    }
                }
                if (z && this.z) {
                    bVar.w = new m(this, 18);
                    bVar.x = new m(this, 19);
                    bVar.M.postDelayed(new in.swiggy.android.widget.multisizemxn.item.e(bVar, 2), j2);
                }
                return true;
            }
        }
        return false;
    }

    public final in.swiggy.android.clusterwidget.masthead.i S4() {
        return (in.swiggy.android.clusterwidget.masthead.i) this.D3.getF87262a();
    }

    public final boolean S5() {
        return (w4().f43203h.isEmpty() && w4().f43199d.isEmpty()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    public final boolean S6(boolean z) {
        boolean z2;
        boolean z3;
        FoodPmmOrchestrator$PmmType foodPmmOrchestrator$PmmType;
        in.swiggy.android.feature.home.c cVarI4;
        FoodPmmOrchestrator$PmmType foodPmmOrchestrator$PmmType2 = null;
        if (z) {
            boolean z4 = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
            f0 f0Var = this.f50974m;
            in.swiggy.android.discovery.category.p pVar = (in.swiggy.android.discovery.category.p) this.v6.getF87262a();
            boolean zO = com.facebook.appevents.j.O(pVar != null ? pVar.getIsEnabled() : null, false);
            s4();
            if (in.swiggy.android.discovery.pageviewmodels.n.d(f0Var, zO, this.f50965d, this.f50971j)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (z) {
            boolean z5 = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
            if (in.swiggy.android.discovery.pageviewmodels.n.a(BusinessLine.Food)) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = false;
        }
        boolean zA = q4().a(z3);
        K5();
        boolean z6 = l4().a(z3) && !O5() && (cVarI4 = I4()) != null && cVarI4.n == null;
        synchronized (in.swiggy.android.discovery.pmm.a.f42307a) {
            try {
                if (in.swiggy.android.discovery.pmm.a.f42308c == null && in.swiggy.android.discovery.pmm.a.b == null) {
                    if (z2) {
                        foodPmmOrchestrator$PmmType = FoodPmmOrchestrator$PmmType.BL_FTUE;
                    } else if (zA) {
                        foodPmmOrchestrator$PmmType = FoodPmmOrchestrator$PmmType.PATHWAYS;
                    } else {
                        foodPmmOrchestrator$PmmType = (!z6 || in.swiggy.android.discovery.pmm.a.f42310e) ? null : FoodPmmOrchestrator$PmmType.AI_SEARCH;
                    }
                    if (foodPmmOrchestrator$PmmType != null) {
                        in.swiggy.android.discovery.pmm.a.b = foodPmmOrchestrator$PmmType;
                        foodPmmOrchestrator$PmmType2 = foodPmmOrchestrator$PmmType;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i2 = foodPmmOrchestrator$PmmType2 == null ? -1 : w.f50960a[foodPmmOrchestrator$PmmType2.ordinal()];
        if (i2 != -1) {
            if (i2 == 1) {
                this.S.setValue(new in.swiggy.android.commons.utils.l(new g3(BusinessLine.Food)));
                return true;
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    q4().g();
                    return true;
                }
                if (i2 != 4) {
                    androidx.work.impl.model.p.j();
                    return false;
                }
                in.swiggy.android.food.pmm.l lVarL4 = l4();
                lVarL4.f51058f.setValue(new in.swiggy.android.commons.utils.l((in.swiggy.android.food.pmm.m) lVarL4.f51062j.getF87262a()));
                return true;
            }
        }
        return false;
    }

    public final in.swiggy.matchhours.viewmodel.b T4() {
        return (in.swiggy.matchhours.viewmodel.b) this.r5.getF87262a();
    }

    public final boolean T5() {
        IFeatureFlags iFeatureFlags = this.f50971j;
        return com.bumptech.glide.e.J(iFeatureFlags.getValue("screenshot_capture_kill_switch"), iFeatureFlags.getValue("screenshot_capture_config"));
    }

    public final void T6(in.swiggy.koordinates.addressDefaulting.models.i iVar, Function0 function0) {
        iVar.getClass();
        function0.getClass();
        h hVar = new h(this, iVar, 0);
        com.facebook.appevents.codeless.i.f15996a = true;
        this.A4 = true;
        G4().i(true);
        this.S.setValue(new in.swiggy.android.commons.utils.l(new v0(function0, hVar, new b(this, 18))));
    }

    public final int U4() {
        if (this.I.b) {
            return this.f50974m.e(o5().b());
        }
        in.swiggy.android.food.behaviour.b bVar = this.o;
        int i2 = bVar.f50778g;
        in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) bVar.f50773a;
        return bVar.b.n(in.swiggy.android.commonsui.ui.g.dimen_8dp) + ((bVar2.u().z().intValue() + (((Number) bVar.f50780i.getF87262a()).intValue() + (com.google.android.play.core.appupdate.b.Q(bVar.f50774c.c(), bVar2.f31949a) + i2))) - Math.abs(bVar.f50777f.b));
    }

    public final boolean U5() {
        HashMap map = w4().f43208m;
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                if (!((Collection) ((Map.Entry) it.next()).getValue()).isEmpty()) {
                    return true;
                }
            }
        }
        return (!J5() && W5() && w4().f43202g.isEmpty()) ? false : true;
    }

    public final void U6(in.swiggy.koordinates.addressDefaulting.models.i iVar) {
        boolean z = iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f;
        boolean z2 = iVar instanceof in.swiggy.koordinates.addressDefaulting.models.c;
        if (((in.swiggy.android.repositories.saveablecontexts.f) R4()).G) {
            return;
        }
        if (((Boolean) this.m6.getF87262a()).booleanValue() && !z && !z2) {
            in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f50967f).f85010f.getValue()).b;
            in.swiggy.koordinates.compass.core.dataModels.l lVar = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? (in.swiggy.koordinates.compass.core.dataModels.l) qVar : null;
            this.C4 = lVar != null ? lVar.f84868a : null;
            this.S.setValue(new in.swiggy.android.commons.utils.l(new p1()));
            return;
        }
        int i2 = 1;
        this.B4 = true;
        h hVar = new h(this, iVar, 1);
        m mVar = new m(this, 26);
        if (!W4().e()) {
            hVar.invoke();
            return;
        }
        in.swiggy.android.overlay.handler.b bVarW4 = W4();
        in.swiggy.android.overlay.handler.b bVarW5 = W4();
        OverlayType overlayType = OverlayType.LOCATION_HALF_CARD;
        int iC = bVarW5.c(overlayType);
        W4();
        bVarW4.a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(iC, kotlin.collections.z.c(1), overlayType, (Function0) new l(hVar, i2), (Function0) new l(mVar, 2), false, (String) null, 224)), false);
    }

    @Override // in.swiggy.android.facets.a
    public final void V0(HashMap map, String str, Pair pair, boolean z, boolean z2) {
        HashMap map2;
        HashMap map3;
        HashMap map4;
        map.getClass();
        o5().a();
        w4().f43199d.clear();
        if (str != null && !StringsKt.T(str)) {
            w4().f43205j = str;
        }
        HashMap map5 = w4().f43208m;
        if (map5 == null || map5.isEmpty()) {
            w4().f43208m = d4(map);
        } else {
            HashMap mapD4 = d4(map);
            if (mapD4 != null && (map4 = w4().f43208m) != null) {
                map4.putAll(mapD4);
            }
        }
        ObservableField observableField = this.N4;
        in.swiggy.android.discovery.viewmodels.e eVar = (in.swiggy.android.discovery.viewmodels.e) observableField.b;
        HashMap map6 = eVar != null ? eVar.Z : null;
        if (map6 != null) {
            for (Map.Entry entry : map6.entrySet()) {
                HashMap map7 = w4().f43208m;
                if (Intrinsics.e(map7 != null ? Boolean.valueOf(map7.containsKey(entry.getKey())) : null, Boolean.TRUE) && (map3 = w4().f43208m) != null) {
                }
                w4().f43202g.put(entry.getKey(), entry.getValue());
            }
        }
        in.swiggy.android.discovery.viewmodels.e eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.b;
        if (eVar2 != null && (map2 = eVar2.Z) != null) {
            map2.clear();
        }
        y5(this.S4, false);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    public final void V3(in.swiggy.koordinates.addressDefaulting.models.i iVar) {
        boolean z;
        if (iVar == null) {
            return;
        }
        in.swiggy.android.compass.defaulting.d dVar = this.f50968g;
        dVar.getClass();
        if (dVar.f33062f) {
            return;
        }
        if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.c) {
            LinkedList linkedListE = ((in.swiggy.android.repositories.saveablecontexts.f) R4()).E();
            linkedListE.getClass();
            if (linkedListE.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        boolean z2 = iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f;
        if ((z2 || (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.d) || (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.e) || z) && ((Boolean) this.m6.getF87262a()).booleanValue() && !z2 && !this.A4) {
            this.A4 = true;
            G4().i(true);
        }
    }

    public final in.swiggy.android.tejas.feature.overlay.a V4() {
        in.swiggy.android.tejas.feature.overlay.a aVar = this.Q;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("overlayDataProvider");
        throw null;
    }

    public final boolean V5(int i2) {
        in.swiggy.android.widget.primaryfilters.b bVar = null;
        if (i2 >= 0) {
            ObservableArrayList observableArrayList = this.t3;
            if (i2 < observableArrayList.size()) {
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) observableArrayList.get(i2);
                if (aVar instanceof in.swiggy.android.widget.primaryfilters.b) {
                    bVar = (in.swiggy.android.widget.primaryfilters.b) aVar;
                }
            }
        }
        if (bVar != null) {
            return bVar.q;
        }
        return false;
    }

    public final boolean V6() {
        in.swiggy.android.tejas.feature.blpathways.model.b bVarA;
        Object next;
        if (!this.p0) {
            in.swiggy.android.blpathways.e eVarQ4 = q4();
            SharedPreferences sharedPreferences = eVarQ4.n;
            in.swiggy.android.tejas.feature.blpathways.model.a aVar = eVarQ4.y;
            in.swiggy.android.blpathways.datamodel.f fVar = null;
            if (aVar != null && (bVarA = aVar.a()) != null && bVarA.a()) {
                in.swiggy.android.blpathways.datamodel.i tooltipInfo = ((in.swiggy.android.blpathways.datamodel.h) eVarQ4.B.getF87262a()).getTooltipInfo();
                if (tooltipInfo.getEnabled() && eVarQ4.e().w.b) {
                    ObservableArrayList observableArrayList = eVarQ4.e().v;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : observableArrayList) {
                        if (obj instanceof in.swiggy.android.blpathways.viewmodel.c) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!((in.swiggy.android.blpathways.viewmodel.c) next).f30752m.b);
                    in.swiggy.android.blpathways.viewmodel.c cVar = (in.swiggy.android.blpathways.viewmodel.c) next;
                    if (cVar != null) {
                        in.swiggy.android.tejas.feature.blpathways.model.c cVar2 = cVar.f30751l;
                        int i2 = sharedPreferences.getInt("bl_pathways_tooltip_shown_count_key", 0);
                        if (i2 < tooltipInfo.getUserViewCapping()) {
                            String str = (String) eVarQ4.u.invoke();
                            if (!Intrinsics.e(sharedPreferences.getString("bl_pathways_tooltip_ftue_session_id_key", null), str)) {
                                sharedPreferences.edit().putString("bl_pathways_tooltip_ftue_session_id_key", str).putInt("bl_pathways_tooltip_shown_count_key", i2 + 1).apply();
                                fVar = new in.swiggy.android.blpathways.datamodel.f(cVar2.k(), tooltipInfo.getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String(), cVar2.f(), tooltipInfo.getAutoDismissalTimeInMs());
                            }
                        }
                    }
                }
            }
            if (fVar != null) {
                String str2 = fVar.b;
                this.Z = str2;
                int i3 = fVar.f30587a;
                this.c0 = i3;
                in.swiggy.android.blpathways.analytics.a aVar2 = this.Y;
                aVar2.getClass();
                str2.getClass();
                Map mapQ = androidx.compose.ui.unit.a.q(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, aVar2.b);
                in.swiggy.android.analytics.interfaces.a aVar3 = aVar2.f30520a;
                if (aVar3 != null) {
                    aVar3.a(aVar3.s("food-page", "pathways_onboarding", "personalisation_pmm_tab_landing", i3, str2, mapQ));
                }
                this.S.setValue(new in.swiggy.android.commons.utils.l(new b3(fVar.f30587a, fVar.f30588c, fVar.f30589d)));
                return true;
            }
        }
        return false;
    }

    public final void W3(in.swiggy.android.discovery.viewmodels.i iVar) {
        dagger.b bVar = this.O2;
        if (bVar == null) {
            Intrinsics.l("discoveryPageHeaderVmMembersInjector");
            throw null;
        }
        bVar.injectMembers(iVar);
        iVar.y0 = new b(this, 0);
        this.J.f(iVar);
    }

    public final in.swiggy.android.overlay.handler.b W4() {
        in.swiggy.android.overlay.handler.b bVar = this.f3;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("overlayUseCase");
        throw null;
    }

    public final boolean W5() {
        in.swiggy.android.discovery.viewmodels.e eVar;
        if (!((w4().f43205j == null || (eVar = (in.swiggy.android.discovery.viewmodels.e) this.N4.b) == null) ? true : eVar.d2(w4().f43205j))) {
            return false;
        }
        ArrayList arrayList = k5().f62807h;
        arrayList.getClass();
        return in.swiggy.android.mxn.feature.filters.a.h(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00ff  */
    public final void W6() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (((in.swiggy.android.repositories.saveablecontexts.f) R4()).G || this.p.a()) {
            return;
        }
        if (w4().b.b) {
            Q6();
            return;
        }
        if (this.s.f64514f) {
            this.g6 = true;
            return;
        }
        in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) this.J.b;
        if (iVar == null || !com.facebook.appevents.j.C(Boolean.valueOf(iVar.z0))) {
            return;
        }
        in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) this.J.b;
        if (!com.facebook.appevents.j.C(iVar2 != null ? Boolean.valueOf(iVar2.A0) : null) || R6(1000L)) {
            return;
        }
        boolean z5 = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
        f0 f0Var = this.f50974m;
        in.swiggy.android.discovery.category.p pVar = (in.swiggy.android.discovery.category.p) this.v6.getF87262a();
        boolean zO = com.facebook.appevents.j.O(pVar != null ? pVar.getIsEnabled() : null, false);
        s4();
        boolean zD = in.swiggy.android.discovery.pageviewmodels.n.d(f0Var, zO, this.f50965d, this.f50971j);
        if (zD && !this.f50969h.f47634e && !in.swiggy.android.utils.w.f68107g && this.z4 && !this.S5) {
            in.swiggy.android.discovery.viewmodels.i iVar3 = (in.swiggy.android.discovery.viewmodels.i) this.J.b;
            if (com.facebook.appevents.j.C(iVar3 != null ? Boolean.valueOf(iVar3.A0) : null) && !in.swiggy.android.moviebeam.context.b.e()) {
                this.S.setValue(new in.swiggy.android.commons.utils.l(new g3(BusinessLine.Food)));
                return;
            }
        }
        in.swiggy.android.blpathways.e eVarQ4 = q4();
        if (zD || this.f50969h.f47634e || in.swiggy.android.utils.w.f68107g || !this.z4 || this.S5) {
            z = false;
        } else {
            in.swiggy.android.discovery.viewmodels.i iVar4 = (in.swiggy.android.discovery.viewmodels.i) this.J.b;
            if (!com.facebook.appevents.j.C(iVar4 != null ? Boolean.valueOf(iVar4.A0) : null) || in.swiggy.android.moviebeam.context.b.e()) {
                z = false;
            } else {
                z = true;
            }
        }
        if (eVarQ4.a(z)) {
            q4().g();
            return;
        }
        if (!zD && !this.f50969h.f47634e && !in.swiggy.android.utils.w.f68107g && this.z4 && !this.S5) {
            in.swiggy.android.discovery.viewmodels.i iVar5 = (in.swiggy.android.discovery.viewmodels.i) this.J.b;
            if (com.facebook.appevents.j.C(iVar5 != null ? Boolean.valueOf(iVar5.A0) : null) && !in.swiggy.android.moviebeam.context.b.e() && !in.swiggy.android.blpathways.e.G && V6()) {
                return;
            }
        }
        if (S6(M5())) {
            return;
        }
        in.swiggy.android.discovery.pmm.a aVar = in.swiggy.android.discovery.pmm.a.f42307a;
        synchronized (aVar) {
            z2 = (in.swiggy.android.discovery.pmm.a.b == null && in.swiggy.android.discovery.pmm.a.f42309d == null) ? false : true;
        }
        if (z2 || !in.swiggy.android.discovery.pageviewmodels.n.a(BusinessLine.Food) || in.swiggy.android.blpathways.e.G) {
            return;
        }
        synchronized (aVar) {
            z3 = in.swiggy.android.discovery.pmm.a.f42308c != null;
        }
        if (z3) {
            FoodPmmOrchestrator$PmmType foodPmmOrchestrator$PmmType = FoodPmmOrchestrator$PmmType.AI_SEARCH;
            synchronized (aVar) {
                foodPmmOrchestrator$PmmType.getClass();
                z4 = in.swiggy.android.discovery.pmm.a.f42308c == foodPmmOrchestrator$PmmType;
            }
            if (!z4) {
                return;
            }
        }
        in.swiggy.android.feature.home.c cVarI4 = I4();
        if (cVarI4 != null) {
            cVarI4.j();
        }
        if (W4().e()) {
            if (com.facebook.appevents.j.O(this.f50971j.getValue("enable_food_page_cppopup"), com.facebook.appevents.j.O("true", true))) {
                P6();
                return;
            }
            return;
        }
        if (!this.f50969h.f47634e) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new FoodDiscoveryFragmentViewModel$showMultiCTAPopUp$1(this, null), 3);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new FoodDiscoveryFragmentViewModel$showVideoPopUp$1(this, null), 3);
            Q6();
            if (com.facebook.appevents.j.O(this.f50971j.getValue("enable_food_page_cppopup"), com.facebook.appevents.j.O("true", true))) {
                P6();
                return;
            }
            return;
        }
        if (this.f50970i.f60514c) {
            return;
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new FoodDiscoveryFragmentViewModel$showMultiCTAPopUp$1(this, null), 3);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new FoodDiscoveryFragmentViewModel$showVideoPopUp$1(this, null), 3);
        Q6();
        if (com.facebook.appevents.j.O(this.f50971j.getValue("enable_food_page_cppopup"), com.facebook.appevents.j.O("true", true))) {
            P6();
        }
    }

    public final void X3(boolean z) {
        ObservableInt observableInt = this.u3;
        ObservableField observableField = this.U5;
        if (z) {
            observableField.f(Boolean.TRUE);
            observableInt.f(B6);
            n5().n(l5());
            S4().t(ThemeType.DARK);
            S4().F(this.f50966e.a(in.swiggy.android.commonsui.ui.f.black100));
        } else {
            observableField.f(Boolean.FALSE);
            int i2 = C6;
            observableInt.f(i2);
            n5().n(l5());
            S4().t(ThemeType.LIGHT);
            S4().F(i2);
        }
        S4().n();
        this.S.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.j(true)));
    }

    public final in.swiggy.android.discovery.overlay.a X4() {
        return (in.swiggy.android.discovery.overlay.a) this.Y5.getF87262a();
    }

    public final boolean X5() {
        return this.x6;
    }

    public final void X6(VegModePopupInfo vegModePopupInfo) {
        this.S.setValue(new in.swiggy.android.commons.utils.l(new h2(vegModePopupInfo, new d(this, 24), Intrinsics.e(this.U5.b, Boolean.TRUE))));
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0256  */
    /* JADX WARN: Code duplicated, block: B:104:0x025b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0274  */
    /* JADX WARN: Code duplicated, block: B:112:0x027e  */
    /* JADX WARN: Code duplicated, block: B:114:0x028e  */
    /* JADX WARN: Code duplicated, block: B:120:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:127:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:129:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:130:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:133:0x02db  */
    /* JADX WARN: Code duplicated, block: B:134:0x02de  */
    /* JADX WARN: Code duplicated, block: B:153:0x031d  */
    /* JADX WARN: Code duplicated, block: B:156:0x0332  */
    /* JADX WARN: Code duplicated, block: B:162:0x0348  */
    /* JADX WARN: Code duplicated, block: B:168:0x0362  */
    /* JADX WARN: Code duplicated, block: B:171:0x036b  */
    /* JADX WARN: Code duplicated, block: B:175:0x0382  */
    /* JADX WARN: Code duplicated, block: B:176:0x038c  */
    /* JADX WARN: Code duplicated, block: B:180:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:186:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:18:0x0080  */
    /* JADX WARN: Code duplicated, block: B:195:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:198:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:202:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:204:0x0410  */
    /* JADX WARN: Code duplicated, block: B:205:0x0415  */
    /* JADX WARN: Code duplicated, block: B:207:0x0419  */
    /* JADX WARN: Code duplicated, block: B:214:0x044c  */
    /* JADX WARN: Code duplicated, block: B:215:0x044f  */
    /* JADX WARN: Code duplicated, block: B:218:0x0470  */
    /* JADX WARN: Code duplicated, block: B:21:0x0099  */
    /* JADX WARN: Code duplicated, block: B:221:0x047b  */
    /* JADX WARN: Code duplicated, block: B:224:0x0487  */
    /* JADX WARN: Code duplicated, block: B:226:0x0491  */
    /* JADX WARN: Code duplicated, block: B:228:0x049a  */
    /* JADX WARN: Code duplicated, block: B:229:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:238:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:239:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:242:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:244:0x050c  */
    /* JADX WARN: Code duplicated, block: B:246:0x0517  */
    /* JADX WARN: Code duplicated, block: B:249:0x0526  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:252:0x0558  */
    /* JADX WARN: Code duplicated, block: B:254:0x0561  */
    /* JADX WARN: Code duplicated, block: B:257:0x0567  */
    /* JADX WARN: Code duplicated, block: B:259:0x057a  */
    /* JADX WARN: Code duplicated, block: B:262:0x059f  */
    /* JADX WARN: Code duplicated, block: B:263:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:266:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:268:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:275:0x0606  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:285:0x0631  */
    /* JADX WARN: Code duplicated, block: B:286:0x065f  */
    /* JADX WARN: Code duplicated, block: B:294:0x0696  */
    /* JADX WARN: Code duplicated, block: B:295:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:297:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:299:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:309:0x0717  */
    /* JADX WARN: Code duplicated, block: B:311:0x071b  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:342:0x0782  */
    /* JADX WARN: Code duplicated, block: B:345:0x079d  */
    /* JADX WARN: Code duplicated, block: B:346:0x07a1  */
    /* JADX WARN: Code duplicated, block: B:348:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:352:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:355:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:358:0x07c6 A[LOOP:8: B:353:0x07b5->B:358:0x07c6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:362:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:366:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:368:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:373:0x0803  */
    /* JADX WARN: Code duplicated, block: B:382:0x081f  */
    /* JADX WARN: Code duplicated, block: B:388:0x0835  */
    /* JADX WARN: Code duplicated, block: B:391:0x083e  */
    /* JADX WARN: Code duplicated, block: B:399:0x0852  */
    /* JADX WARN: Code duplicated, block: B:39:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0107  */
    /* JADX WARN: Code duplicated, block: B:427:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:428:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:431:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:432:0x08d7  */
    /* JADX WARN: Code duplicated, block: B:434:0x08da  */
    /* JADX WARN: Code duplicated, block: B:43:0x011b  */
    /* JADX WARN: Code duplicated, block: B:443:0x0902  */
    /* JADX WARN: Code duplicated, block: B:446:0x090c  */
    /* JADX WARN: Code duplicated, block: B:448:0x0916  */
    /* JADX WARN: Code duplicated, block: B:452:0x091d  */
    /* JADX WARN: Code duplicated, block: B:456:0x0923  */
    /* JADX WARN: Code duplicated, block: B:459:0x0945  */
    /* JADX WARN: Code duplicated, block: B:462:0x0982  */
    /* JADX WARN: Code duplicated, block: B:463:0x0987  */
    /* JADX WARN: Code duplicated, block: B:46:0x012c  */
    /* JADX WARN: Code duplicated, block: B:473:0x09c4  */
    /* JADX WARN: Code duplicated, block: B:479:0x09d8  */
    /* JADX WARN: Code duplicated, block: B:484:0x0a1a  */
    /* JADX WARN: Code duplicated, block: B:488:0x0a27 A[LOOP:13: B:482:0x0a14->B:488:0x0a27, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0136  */
    /* JADX WARN: Code duplicated, block: B:498:0x0a48  */
    /* JADX WARN: Code duplicated, block: B:504:0x0a5c  */
    /* JADX WARN: Code duplicated, block: B:506:0x0a70  */
    /* JADX WARN: Code duplicated, block: B:509:0x0a8c  */
    /* JADX WARN: Code duplicated, block: B:511:0x0a8f  */
    /* JADX WARN: Code duplicated, block: B:512:0x0aaa  */
    /* JADX WARN: Code duplicated, block: B:522:0x0aeb  */
    /* JADX WARN: Code duplicated, block: B:523:0x0af4  */
    /* JADX WARN: Code duplicated, block: B:53:0x0148  */
    /* JADX WARN: Code duplicated, block: B:561:0x0bc0  */
    /* JADX WARN: Code duplicated, block: B:563:0x0bcd  */
    /* JADX WARN: Code duplicated, block: B:567:0x0be8  */
    /* JADX WARN: Code duplicated, block: B:569:0x0c09  */
    /* JADX WARN: Code duplicated, block: B:576:0x0c22  */
    /* JADX WARN: Code duplicated, block: B:578:0x0c25  */
    /* JADX WARN: Code duplicated, block: B:580:0x0c2d  */
    /* JADX WARN: Code duplicated, block: B:583:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:585:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:587:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:593:0x033a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:595:0x032c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:597:0x035c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x03b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:603:0x03a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:605:0x03dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:609:0x08e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x059b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:613:0x08e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:614:0x08e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x07c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:616:0x07ca A[EDGE_INSN: B:616:0x07ca->B:360:0x07ca BREAK  A[LOOP:8: B:353:0x07b5->B:358:0x07c6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x080d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:618:0x080e A[EDGE_INSN: B:618:0x080e->B:379:0x080e BREAK  A[LOOP:9: B:364:0x07e2->B:377:0x080a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:0x080a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:620:0x080a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x0827 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:624:0x0819 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:627:0x0843 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:633:0x082f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:638:0x09d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x09ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:? A[LOOP:12: B:471:0x09be->B:640:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:641:0x0a2a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:642:0x0a24 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x0a58 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x0a52 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:645:? A[LOOP:14: B:496:0x0a42->B:645:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:646:0x0920 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:647:0x0900 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:650:? A[LOOP:15: B:444:0x0906->B:650:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:651:0x0298 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:653:0x0272 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:654:0x02b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:658:? A[LOOP:17: B:118:0x029c->B:658:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:661:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:662:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:675:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:676:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x01db  */
    /* JADX WARN: Code duplicated, block: B:79:0x01df  */
    /* JADX WARN: Code duplicated, block: B:95:0x0215  */
    /* JADX WARN: Code duplicated, block: B:99:0x0249  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v23, types: [in.swiggy.android.food.utils.h] */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r12v111 */
    /* JADX WARN: Type inference failed for: r12v33, types: [in.swiggy.android.smart_filters.j] */
    /* JADX WARN: Type inference failed for: r12v42 */
    /* JADX WARN: Type inference failed for: r12v43, types: [java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r12v58 */
    /* JADX WARN: Type inference failed for: r13v102 */
    /* JADX WARN: Type inference failed for: r13v67 */
    /* JADX WARN: Type inference failed for: r13v68, types: [in.swiggy.android.interfaces.c] */
    /* JADX WARN: Type inference failed for: r14v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v7, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r14v70 */
    /* JADX WARN: Type inference failed for: r14v71, types: [in.swiggy.android.tejas.feature.blpathways.model.a] */
    /* JADX WARN: Type inference failed for: r14v90 */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v12, types: [kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r4v44, types: [in.swiggy.android.mvvm.base.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v78 */
    /* JADX WARN: Type inference failed for: r4v79 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v80 */
    /* JADX WARN: Type inference failed for: r4v81 */
    /* JADX WARN: Type inference failed for: r4v82 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v100 */
    /* JADX WARN: Type inference failed for: r6v101 */
    /* JADX WARN: Type inference failed for: r6v102 */
    /* JADX WARN: Type inference failed for: r6v38, types: [in.swiggy.android.discovery.viewmodels.e, in.swiggy.android.feature.search.facets.f] */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41, types: [in.swiggy.android.tejas.feature.listing.facets.model.m] */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v49, types: [androidx.databinding.ObservableArrayList] */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r6v54, types: [in.swiggy.android.discovery.viewmodels.e] */
    /* JADX WARN: Type inference failed for: r6v55, types: [androidx.databinding.ObservableArrayList] */
    /* JADX WARN: Type inference failed for: r6v56, types: [androidx.databinding.ObservableArrayList] */
    /* JADX WARN: Type inference failed for: r6v57, types: [in.swiggy.android.discovery.helpers.c] */
    /* JADX WARN: Type inference failed for: r6v60, types: [in.swiggy.android.discovery.usecases.v1] */
    /* JADX WARN: Type inference failed for: r6v62 */
    /* JADX WARN: Type inference failed for: r6v63, types: [in.swiggy.android.feature.listing.reminderbanner.a] */
    /* JADX WARN: Type inference failed for: r6v64 */
    /* JADX WARN: Type inference failed for: r6v77 */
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
    public final void Y3(ApiSource apiSource, in.swiggy.android.tejas.feature.listing.l lVar) throws Throwable {
        in.swiggy.android.tejas.feature.listing.l lVar2;
        Object objC;
        String strH;
        ArrayList<ListingCardEntity> arrayListG0;
        String strB;
        dagger.a aVar;
        in.swiggy.android.smart_filters.g gVar;
        boolean zE;
        ArrayList arrayList;
        Iterator it;
        Object next;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar;
        ArrayList arrayList2;
        Throwable th;
        Iterator it2;
        Object next2;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar2;
        ?? arrayList3;
        Object objI;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVarD;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        List listL;
        Object next3;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA2;
        List listD;
        in.swiggy.android.smart_filters.f fVar;
        boolean zE2;
        List listD2;
        Iterator it3;
        List listE;
        Iterator it4;
        boolean z;
        ?? hVar;
        in.swiggy.android.blpathways.e eVarQ4;
        String strA;
        HashMap map;
        ArrayList arrayList4;
        Iterator it5;
        Object next4;
        in.swiggy.android.blpathways.viewmodel.c cVar;
        ?? K;
        k0 k0Var;
        ?? r4;
        List listI;
        Iterator it6;
        ListingCardEntity listingCardEntity;
        boolean z2;
        boolean z3;
        int i2;
        String strH2;
        ObservableArrayList observableArrayList;
        ObservableBoolean observableBoolean;
        in.swiggy.android.food.interfaces.a aVar2;
        in.swiggy.android.mvvm.services.k kVar;
        ObservableArrayList observableArrayList2;
        Iterator it7;
        int i3;
        int i4;
        in.swiggy.android.mvvm.base.a aVar3;
        in.swiggy.android.discovery.helpers.c cVarC5;
        boolean z4;
        ViewType viewType;
        in.swiggy.android.blpathways.e eVarQ5;
        in.swiggy.android.blpathways.viewmodel.c cVar2;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVarE5;
        boolean z5;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA3;
        ListIterator listIterator;
        int iNextIndex;
        ListIterator listIterator2;
        int iNextIndex2;
        RequestContextMetadata contextMetadata;
        Object metaData;
        RequestContextMetadata contextMetadata2;
        Object obj;
        ThemeCategories themeCategories;
        HashMap map2;
        dagger.a aVar4;
        in.swiggy.android.mvvm.base.a aVarB;
        ListingCardEntity listingCardEntity2;
        ?? r5;
        in.swiggy.android.mvvm.services.k kVar2;
        ObservableArrayList observableArrayList3;
        f0 f0Var;
        in.swiggy.android.mvvm.services.k kVar3;
        ObservableArrayList observableArrayList4;
        ObservableArrayList observableArrayList5;
        Iterator it8;
        int i5;
        Iterator it9;
        int i6;
        ArrayList<in.swiggy.android.discovery.viewmodels.e> arrayList5;
        boolean z6;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar3;
        boolean z7;
        ?? r6;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar4;
        Object objO;
        ?? I5;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA4;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA5;
        in.swiggy.android.mvvm.base.a aVar5;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar5;
        Object objO2;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA6;
        ObservableArrayList observableArrayList6;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA7;
        ?? r7;
        int i7;
        in.swiggy.android.widget.primaryfilters.b bVar6;
        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVarI0;
        HashMap map3;
        in.swiggy.android.listingkit.widgets.d dVarB;
        boolean z8;
        in.swiggy.android.clusterwidget.k kVar4;
        HashMap map4;
        in.swiggy.android.listingkit.widgets.c cVar3;
        dagger.a aVar6;
        String strValueOf;
        RequestContextMetadata contextMetadata3;
        Map<String, String> metaData2;
        AnalyticsData analyticsData;
        Map metaData3;
        String str;
        in.swiggy.android.tejas.feature.blpathways.model.c cVar4;
        ListingCardEntity listingCardEntityB;
        Object data;
        ?? r14;
        ArrayList arrayList6;
        Iterator it10;
        Object next5;
        in.swiggy.android.blpathways.viewmodel.c cVar5;
        String strC;
        in.swiggy.android.tejas.feature.blpathways.model.c cVar6;
        in.swiggy.android.tejas.feature.blpathways.model.b bVarA;
        List listB;
        Object next6;
        String strC2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zE3 = false;
        this.Y3 = false;
        this.U3.f(false);
        this.S3.f(false);
        in.swiggy.android.tejas.feature.home.model.m mVarG = lVar.g();
        int i8 = 1;
        if (mVarG != null) {
            w4().f43197a.d(mVarG, lVar.i(), !c5().f(apiSource));
        }
        ObservableArrayList observableArrayList7 = this.t3;
        apiSource.getClass();
        in.swiggy.android.discovery.helpers.c cVarC6 = c5();
        cVarC6.getClass();
        Throwable th2 = null;
        if (cVarC6.g(apiSource)) {
            ObservableBoolean observableBoolean2 = this.l4;
            observableBoolean2.f(true);
            observableBoolean2.b();
            c5().b();
            lVar2 = lVar;
            if (c5().j(apiSource, lVar2)) {
                objC = c5().c();
                if (objC != null) {
                    j4.r(observableArrayList7, 1);
                } else {
                    observableArrayList7.clear();
                }
            } else {
                observableArrayList7.clear();
            }
            if (L4()) {
                this.v5.f(true);
                this.v5.b();
                this.d4 = 0;
            }
            in.swiggy.android.pageconfigs.d dVarU5 = u5();
            strH = lVar2.h();
            dVarU5.getClass();
            if (strH == null) {
                strH = "null";
            }
            dVarU5.t = strH;
            arrayListG0 = CollectionsKt.G0(lVar2.i());
            strB = w4().f43198c.b();
            aVar = this.H4;
            if (aVar != null) {
                Intrinsics.l("smartFilterAnalyticsManager");
                throw null;
            }
            Object obj2 = aVar.get();
            obj2.getClass();
            gVar = (in.swiggy.android.smart_filters.g) obj2;
            zE = lVar2.e();
            arrayList = new ArrayList();
            for (Object obj3 : arrayListG0) {
                if (obj3 instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                    arrayList.add(obj3);
                }
            }
            it = arrayList.iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((in.swiggy.android.tejas.feature.listing.facets.model.b) next).a().o() != UIType.SWIGGY_AI);
            bVar = (in.swiggy.android.tejas.feature.listing.facets.model.b) next;
            if (bVar == null) {
                if (zE) {
                    gVar.b = "";
                    gVar.f64449e = null;
                    gVar.f64450f = null;
                    gVar.f64451g = "";
                    gVar.f64448d = "explore";
                }
                bVarD = null;
                th = null;
            } else {
                gVar.b = "";
                arrayList2 = new ArrayList();
                for (Object obj4 : arrayListG0) {
                    Throwable th3 = th2;
                    if (obj4 instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                        arrayList2.add(obj4);
                    }
                    th2 = th3;
                }
                th = th2;
                it2 = arrayList2.iterator();
                do {
                    if (it2.hasNext()) {
                        next2 = th;
                        break;
                    }
                    next2 = it2.next();
                } while (((in.swiggy.android.tejas.feature.listing.facets.model.b) next2).a().o() == UIType.SWIGGY_AI);
                bVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.b) next2;
                if (bVar2 != null || (aVarA2 = bVar2.a()) == null || (listD = aVarA2.d()) == null) {
                    arrayList3 = th;
                } else {
                    ArrayList arrayList7 = new ArrayList();
                    Iterator it11 = listD.iterator();
                    while (it11.hasNext()) {
                        kotlin.collections.f0.u(((in.swiggy.android.tejas.feature.listing.facets.model.e) it11.next()).e(), arrayList7);
                    }
                    ArrayList arrayList8 = new ArrayList();
                    for (Object obj5 : arrayList7) {
                        if (((in.swiggy.android.tejas.feature.listing.facets.model.d) obj5).a().getSelected()) {
                            arrayList8.add(obj5);
                        }
                    }
                    arrayList3 = new ArrayList(kotlin.collections.b0.q(arrayList8, 10));
                    Iterator it12 = arrayList8.iterator();
                    while (it12.hasNext()) {
                        arrayList3.add(((in.swiggy.android.tejas.feature.listing.facets.model.d) it12.next()).a().getTitle());
                    }
                }
                if (arrayList3 == 0) {
                    arrayList3 = EmptyList.f87280a;
                }
                if (bVar2 != null || (aVarA = bVar2.a()) == null || (listL = aVarA.l()) == null) {
                    objI = th;
                } else {
                    Iterator it13 = listL.iterator();
                    do {
                        if (!it13.hasNext()) {
                            next3 = th;
                            break;
                        }
                        next3 = it13.next();
                    } while (!((in.swiggy.android.tejas.feature.listing.facets.model.n) next3).h());
                    in.swiggy.android.tejas.feature.listing.facets.model.n nVar = (in.swiggy.android.tejas.feature.listing.facets.model.n) next3;
                    if (nVar != null) {
                        objI = nVar.i();
                    } else {
                        objI = th;
                    }
                }
                bVarD = gVar.d(bVar2, bVar, "food-page", new Pair(objI, arrayList3.toString()), null, strB);
            }
            Object obj6 = h5().get();
            obj6.getClass();
            fVar = (in.swiggy.android.smart_filters.f) obj6;
            boolean z9 = o5().n;
            boolean zJ5 = J5();
            zE2 = lVar2.e();
            if (bVarD == null) {
                listD2 = bVarD.a().d();
                if (!(listD2 instanceof Collection) && listD2.isEmpty()) {
                    z = false;
                    break;
                }
                it3 = listD2.iterator();
                loop16: while (true) {
                    if (!it3.hasNext()) {
                        z = false;
                        break;
                    }
                    listE = ((in.swiggy.android.tejas.feature.listing.facets.model.e) it3.next()).e();
                    if ((listE instanceof Collection) || !listE.isEmpty()) {
                        it4 = listE.iterator();
                        while (it4.hasNext()) {
                            if (((in.swiggy.android.tejas.feature.listing.facets.model.d) it4.next()).a().getSelected()) {
                                z = true;
                                break loop16;
                            }
                        }
                    }
                }
                fVar.f64443d = z;
                hVar = new in.swiggy.android.food.utils.h(z);
            } else if (zE2 && z9) {
                fVar.f64443d = zJ5;
                hVar = new in.swiggy.android.food.utils.h(zJ5);
            } else {
                fVar.f64443d = false;
                hVar = th;
            }
            eVarQ4 = q4();
            eVarQ4.getClass();
            strA = lVar2.a();
            if (strA != null) {
                listingCardEntityB = lVar2.b();
                if (listingCardEntityB != null) {
                    data = listingCardEntityB.getData();
                } else {
                    data = th;
                }
                if (data instanceof in.swiggy.android.tejas.feature.blpathways.model.a) {
                    r14 = (in.swiggy.android.tejas.feature.blpathways.model.a) data;
                } else {
                    r14 = th;
                }
                if (r14 != 0 || (bVarA = r14.a()) == null || (listB = bVarA.b()) == null) {
                    ObservableArrayList observableArrayList8 = eVarQ4.e().v;
                    arrayList6 = new ArrayList();
                    for (Object obj7 : observableArrayList8) {
                        if (obj7 instanceof in.swiggy.android.blpathways.viewmodel.c) {
                            arrayList6.add(obj7);
                        }
                    }
                    it10 = arrayList6.iterator();
                    do {
                        if (it10.hasNext()) {
                            next5 = th;
                            break;
                        }
                        next5 = it10.next();
                    } while (!kotlin.text.x.q(((in.swiggy.android.blpathways.viewmodel.c) next5).f30751l.i(), strA, true));
                    cVar5 = (in.swiggy.android.blpathways.viewmodel.c) next5;
                    if (cVar5 != null || (cVar6 = cVar5.f30751l) == null) {
                        strC = "";
                    } else {
                        strC = cVar6.c();
                    }
                } else {
                    Iterator it14 = listB.iterator();
                    do {
                        if (!it14.hasNext()) {
                            next6 = th;
                            break;
                        }
                        next6 = it14.next();
                    } while (!kotlin.text.x.q(((in.swiggy.android.tejas.feature.blpathways.model.c) next6).i(), strA, true));
                    in.swiggy.android.tejas.feature.blpathways.model.c cVar7 = (in.swiggy.android.tejas.feature.blpathways.model.c) next6;
                    if (cVar7 == null || (strC2 = cVar7.c()) == null) {
                        ObservableArrayList observableArrayList9 = eVarQ4.e().v;
                        arrayList6 = new ArrayList();
                        while (r4.hasNext()) {
                            if (obj7 instanceof in.swiggy.android.blpathways.viewmodel.c) {
                                arrayList6.add(obj7);
                            }
                        }
                        it10 = arrayList6.iterator();
                        do {
                            if (it10.hasNext()) {
                                next5 = th;
                                break;
                            }
                            next5 = it10.next();
                        } while (!kotlin.text.x.q(((in.swiggy.android.blpathways.viewmodel.c) next5).f30751l.i(), strA, true));
                        cVar5 = (in.swiggy.android.blpathways.viewmodel.c) next5;
                        if (cVar5 != null) {
                            strC = "";
                        } else {
                            strC = "";
                        }
                    } else {
                        strC = strC2;
                    }
                }
                zE3 = Intrinsics.e(Uri.parse(strC).getQueryParameter("layout_type"), "ITEM_COLLECTION");
            }
            map = this.E5;
            if (zE3) {
                map.put(kotlin.jvm.internal.q.a(in.swiggy.android.discovery.viewmodels.e.class), WidgetVariant.VARIANT_ITEM_COLLECTION);
            } else {
                map.put(kotlin.jvm.internal.q.a(in.swiggy.android.discovery.viewmodels.e.class), WidgetVariant.VARIANT_FOOD);
            }
            ObservableArrayList observableArrayList10 = q4().e().v;
            arrayList4 = new ArrayList();
            for (Object obj8 : observableArrayList10) {
                if (obj8 instanceof in.swiggy.android.blpathways.viewmodel.c) {
                    arrayList4.add(obj8);
                }
            }
            it5 = arrayList4.iterator();
            do {
                if (it5.hasNext()) {
                    next4 = th;
                    break;
                }
                next4 = it5.next();
            } while (!Intrinsics.e(((in.swiggy.android.blpathways.viewmodel.c) next4).f30751l.i(), lVar2.a()));
            cVar = (in.swiggy.android.blpathways.viewmodel.c) next4;
            if (cVar != null || (cVar4 = cVar.f30751l) == null) {
                K = th;
            } else {
                K = cVar4.k();
            }
            k0Var = this.g2;
            if (k0Var != null) {
                k0Var.Z1 = K;
            }
            com.google.android.gms.dynamite.f.f20941g = K;
            r4 = K;
            for (ListingCardEntity listingCardEntity3 : arrayListG0) {
                this.d4 += i8;
                contextMetadata = listingCardEntity3.getContextMetadata();
                if (contextMetadata != null) {
                    metaData = contextMetadata.getMetaData();
                } else {
                    metaData = th;
                }
                if (metaData == null) {
                    listingCardEntity3.setContextMetadata(new RequestContextMetadata("null", null, new LinkedHashMap(), null, 8, null));
                }
                contextMetadata2 = listingCardEntity3.getContextMetadata();
                if (contextMetadata2 != null && (metaData3 = contextMetadata2.getMetaData()) != null) {
                    if (w4().f43203h.isEmpty()) {
                        str = "0";
                    } else {
                        str = "1";
                    }
                    metaData3.put("filter_state", str);
                    metaData3.put("filter_applied", strB);
                    metaData3.put("veg_mode_state", ((VegModeSelectType) in.swiggy.android.vegmode.e.b.f87960a.getValue()).name());
                    if (r4 != 0) {
                    }
                    if (hVar != 0) {
                        metaData3.put("smart_facet_enabled", String.valueOf(hVar.f51090a));
                    }
                }
                if (hVar != 0) {
                    strValueOf = String.valueOf(hVar.f51090a);
                    if (listingCardEntity3 instanceof RestaurantEntity) {
                        analyticsData = ((RestaurantEntity) listingCardEntity3).getAnalyticsData();
                        if (analyticsData != null) {
                            analyticsData.addExtraParam(new Pair("smart_facet_enabled", strValueOf));
                        }
                    } else if ((listingCardEntity3 instanceof GridEntity) && (contextMetadata3 = ((GridEntity) listingCardEntity3).getContextMetadata()) != null && (metaData2 = contextMetadata3.getMetaData()) != null) {
                        metaData2.put("smart_facet_enabled", strValueOf);
                    }
                }
                obj = this.V5.b;
                themeCategories = ThemeCategories.THEME_GOURMET;
                map2 = this.E5;
                if (obj == themeCategories) {
                    map2.put(kotlin.jvm.internal.q.a(in.swiggy.android.mxn.feature.reels.b.class), WidgetVariant.VARIANT_GOURMET_DARK);
                } else {
                    map2.remove(kotlin.jvm.internal.q.a(in.swiggy.android.mxn.feature.reels.b.class));
                }
                aVar4 = this.l2;
                if (aVar4 != null) {
                    Intrinsics.l("viewModelFactory");
                    throw th;
                }
                Object obj9 = aVar4.get();
                obj9.getClass();
                ?? r29 = r4;
                aVarB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj9, this.d4, listingCardEntity3, this.t3, this.E5, null, null, null, 112);
                if (aVarB == null) {
                    map3 = new HashMap();
                    if (this.V5.b == themeCategories) {
                        map3.put(kotlin.jvm.internal.q.a(in.swiggy.android.mxn.feature.reels.b.class), WidgetVariant.VARIANT_GOURMET_DARK);
                    }
                    if (lVar2.a() != null) {
                        map3.put(kotlin.jvm.internal.q.a(in.swiggy.android.clusterwidget.k.class), WidgetVariant.VARIANT_BL_PATHWAYS);
                    }
                    Object obj10 = v5().get();
                    obj10.getClass();
                    dVarB = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj10, this.d4, listingCardEntity3, null, null, map3, null, 44);
                    listingCardEntity2 = listingCardEntity3;
                    z8 = dVarB instanceof in.swiggy.android.clusterwidget.k;
                    r5 = dVarB;
                    if (z8) {
                        kVar4 = (in.swiggy.android.clusterwidget.k) dVarB;
                        if (kVar4.C != CardListType.MASTHEAD) {
                            objC = th;
                        }
                        map4 = this.E5;
                        if (objC == null) {
                            Object obj11 = v5().get();
                            obj11.getClass();
                            cVar3 = (in.swiggy.android.listingkit.widgets.c) obj11;
                            aVar6 = this.l2;
                            if (aVar6 != null) {
                                Intrinsics.l("viewModelFactory");
                                throw th;
                            }
                            Object obj12 = aVar6.get();
                            obj12.getClass();
                            in.swiggy.android.clusterwidget.k.I0(kVar4, cVar3, (in.swiggy.android.viewmodelfactoryutils.l) obj12, map4, (HashMap) this.x5.getF87262a(), null, 112);
                            r5 = dVarB;
                        } else {
                            c5().k(kVar4);
                            r5 = th;
                        }
                    }
                } else {
                    listingCardEntity2 = listingCardEntity3;
                    r5 = aVarB;
                }
                if (r5 instanceof in.swiggy.android.widget.primaryfilters.b) {
                    bVar6 = (in.swiggy.android.widget.primaryfilters.b) r5;
                    this.s5 = bVar6.o;
                    this.t5 = bVar6.f76412f;
                    this.y = new WeakReference(r5);
                    if (bVar6.K0()) {
                        w4().f43198c.f42982e = true;
                        if (w4().f43203h.isEmpty() && (eVarI0 = bVar6.I0()) != null) {
                            w4().f43203h.put(eVarI0.g(), kotlin.collections.a0.l(new in.swiggy.android.tejas.feature.restaurant.model.g(eVarI0.j())));
                        }
                        if (this.v == -1) {
                            this.v = this.t3.size();
                        }
                    }
                }
                kVar2 = this.f50966e;
                observableArrayList3 = this.t3;
                f0Var = this.f50974m;
                if (f0Var.c() && observableArrayList3.isEmpty() && !S4().w.b) {
                    if (lVar2.l()) {
                        int i9 = f0Var.o.b;
                        Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) t4()).u().z();
                        numZ.getClass();
                        observableArrayList3.add(new in.swiggy.android.discovery.viewmodels.p(v6() + numZ.intValue() + i9, kVar2.a(in.swiggy.android.commonsui.ui.f.transparent)));
                    } else {
                        observableArrayList3.add(new in.swiggy.android.discovery.viewmodels.p(((in.swiggy.android.clusterwidget.masthead.b) N4().get()).a(), kVar2.a(in.swiggy.android.commonsui.ui.f.transparent)));
                    }
                }
                kVar3 = this.f50966e;
                observableArrayList4 = this.t3;
                if (observableArrayList4.isEmpty() && !S4().w.b) {
                    if (lVar2.l()) {
                        observableArrayList4.add(new in.swiggy.android.discovery.viewmodels.p(((in.swiggy.android.clusterwidget.masthead.b) N4().get()).b(), kVar3.a(in.swiggy.android.commonsui.ui.f.transparent)));
                    } else {
                        observableArrayList4.add(new in.swiggy.android.discovery.viewmodels.p(((in.swiggy.android.clusterwidget.masthead.b) N4().get()).a(), kVar3.a(in.swiggy.android.commonsui.ui.f.transparent)));
                    }
                }
                if (r5 != 0) {
                    observableArrayList6 = this.t3;
                    if (r5 instanceof in.swiggy.android.widget.primaryfilters.b) {
                        int size = observableArrayList6.size();
                        i7 = this.v;
                        if (i7 < 0 && i7 < size && (observableArrayList6.get(i7) instanceof in.swiggy.android.widget.primaryfilters.b)) {
                            Object obj13 = observableArrayList6.get(this.v);
                            obj13.getClass();
                            if (((in.swiggy.android.widget.primaryfilters.b) obj13).q) {
                                if (L4()) {
                                    Object obj14 = this.t3.get(this.v);
                                    obj14.getClass();
                                    ((in.swiggy.android.widget.primaryfilters.b) obj14).P0(((in.swiggy.android.widget.primaryfilters.b) r5).F, true, false);
                                }
                            } else if (!(r5 instanceof in.swiggy.android.discovery.viewmodels.e)) {
                                this.t3.add(r5);
                            } else {
                                this.t3.add(r5);
                            }
                        } else if (!(r5 instanceof in.swiggy.android.discovery.viewmodels.e) && R5() && apiSource == ApiSource.Filters && L5()) {
                            ?? r8 = (in.swiggy.android.discovery.viewmodels.e) r5;
                            in.swiggy.android.tejas.feature.listing.facets.model.b bVar7 = r8.l2;
                            ?? O = (bVar7 == null || (aVarA7 = bVar7.a()) == null) ? th : aVarA7.o();
                            int i10 = (O == 0 ? -1 : w.b[O.ordinal()]) == 1 ? this.T4 : this.S4;
                            if (i10 == -1 || !(CollectionsKt.W(i10, this.t3) instanceof in.swiggy.android.discovery.viewmodels.e)) {
                                this.t3.add(r5);
                            } else {
                                Object obj15 = this.t3.get(i10);
                                ?? r13 = obj15 instanceof in.swiggy.android.discovery.viewmodels.e ? (in.swiggy.android.discovery.viewmodels.e) obj15 : th;
                                if (r13 != 0) {
                                    r8.O(r13);
                                }
                                this.t3.set(i10, r5);
                            }
                        } else {
                            this.t3.add(r5);
                        }
                    } else if (!(r5 instanceof in.swiggy.android.discovery.viewmodels.e)) {
                        this.t3.add(r5);
                    } else {
                        this.t3.add(r5);
                    }
                    c5().e(r5, apiSource);
                    ((v1) this.X5.getF87262a()).a(r5, listingCardEntity2);
                    if (r5 instanceof in.swiggy.android.feature.listing.reminderbanner.a) {
                        r7 = (in.swiggy.android.feature.listing.reminderbanner.a) r5;
                    } else {
                        r7 = th;
                    }
                    if (r7 != 0) {
                        r7.D = jCurrentTimeMillis;
                    }
                    com.google.android.gms.ads.y.S(this, r5);
                }
                observableArrayList5 = this.t3;
                if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                    it8 = observableArrayList5.iterator();
                    i5 = 0;
                    while (true) {
                        if (it8.hasNext()) {
                            i5 = -1;
                            break;
                        } else if (((in.swiggy.android.mvvm.base.a) it8.next()) instanceof in.swiggy.android.discovery.viewmodels.e) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                    this.S4 = i5;
                    if (i5 != -1) {
                        Object obj16 = observableArrayList5.get(i5);
                        obj16.getClass();
                        this.N4.f((in.swiggy.android.discovery.viewmodels.e) obj16);
                    }
                    it9 = observableArrayList5.iterator();
                    i6 = 0;
                    while (true) {
                        if (it9.hasNext()) {
                            i6 = -1;
                            break;
                        }
                        aVar5 = (in.swiggy.android.mvvm.base.a) it9.next();
                        if (!(aVar5 instanceof in.swiggy.android.discovery.viewmodels.e)) {
                            bVar5 = ((in.swiggy.android.discovery.viewmodels.e) aVar5).l2;
                            if (bVar5 != null || (aVarA6 = bVar5.a()) == null) {
                                objO2 = th;
                            } else {
                                objO2 = aVarA6.o();
                            }
                            if (objO2 == UIType.SWIGGY_AI) {
                                break;
                            }
                        }
                        i6++;
                    }
                    this.T4 = i6;
                    arrayList5 = new ArrayList();
                    for (Object obj17 : observableArrayList5) {
                        if (obj17 instanceof in.swiggy.android.discovery.viewmodels.e) {
                            arrayList5.add(obj17);
                        }
                    }
                    for (in.swiggy.android.discovery.viewmodels.e eVar : arrayList5) {
                        r6 = eVar;
                        if (eVar == null) {
                            r6 = th;
                        }
                        if (r6 != 0) {
                            bVar4 = r6.l2;
                            if (bVar4 != null || (aVarA5 = bVar4.a()) == null) {
                                objO = th;
                            } else {
                                objO = aVarA5.o();
                            }
                            if (objO == UIType.SWIGGY_AI && (I5 = i5()) != 0) {
                                Object obj18 = this.B5;
                                in.swiggy.android.smart_filters.j jVarI5 = i5();
                                if (jVarI5 != null) {
                                    jVarI5.r = obj18;
                                    jVarI5.s = "SMART_FILTERS_VL";
                                }
                                r6.w = (in.swiggy.android.smart_filters.localsearch.c) C4().get();
                                dagger.a aVar7 = this.H4;
                                if (aVar7 == null) {
                                    Intrinsics.l("smartFilterAnalyticsManager");
                                    throw th;
                                }
                                r6.q = (in.swiggy.android.smart_filters.g) aVar7.get();
                                r6.F1(true);
                                r6.r = new d(this, 22);
                                if (r6.o == null) {
                                    r6.o = I5;
                                    r6.a2();
                                }
                                in.swiggy.android.tejas.feature.listing.facets.model.b bVar8 = r6.l2;
                                ?? H = (bVar8 == null || (aVarA4 = bVar8.a()) == null) ? th : aVarA4.h();
                                if (H != 0) {
                                    I5.j(H);
                                } else {
                                    I5.b();
                                }
                            }
                        }
                    }
                    if (this.S4 > -1) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    this.R4 = z6;
                    bVar3 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity2;
                    if (bVar3.a().o() != UIType.SWIGGY_AI) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        this.U4 = bVar3.a().c();
                    }
                }
                r4 = r29;
                i8 = 1;
            }
            listI = lVar2.i();
            if (!(listI instanceof Collection) && listI.isEmpty()) {
                z3 = false;
                break;
            }
            it6 = listI.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    z3 = false;
                    break;
                }
                listingCardEntity = (ListingCardEntity) it6.next();
                if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) || (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    z3 = true;
                    break;
                }
            }
            if (z3) {
                ObservableBoolean observableBoolean3 = n5().r;
                observableBoolean3.f(true);
                observableBoolean3.b();
            }
            ?? r9 = th;
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r9, r9, new FoodDiscoveryFragmentViewModel$callListingResponse$1$3(this, r9), 3);
            if (L4()) {
                this.S.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.l.f57319a));
            }
            in.swiggy.android.searchresults.e.b(this.t3, this.f50966e, null, new in.swiggy.android.commonapp.navigator.d(false), 4);
            this.Q5.f(this.p6);
            this.I5.f(L4());
            in.swiggy.android.pagination.d dVar = w4().f43197a;
            if (Intrinsics.e(this.U5.b, Boolean.TRUE)) {
                i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Gourmet_Dark;
            } else {
                i2 = 0;
            }
            in.swiggy.android.pagination.d.e(dVar, false, null, 0, null, null, false, 0, 0, i2, 255);
            strH2 = lVar2.h();
            observableArrayList = this.t3;
            if (this.R4 && this.U4 == 0 && !this.p.b(observableArrayList)) {
                listIterator2 = observableArrayList.listIterator(observableArrayList.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        if (((in.swiggy.android.mvvm.base.a) listIterator2.previous()) instanceof in.swiggy.android.pagination.viewmodels.e) {
                            iNextIndex2 = listIterator2.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex2 = -1;
                        break;
                    }
                }
                if (iNextIndex2 > -1) {
                    observableArrayList.remove(iNextIndex2);
                }
                observableArrayList.add(j5(strH2));
                this.P4.f(8);
                E6(iNextIndex2, 0);
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new FoodDiscoveryFragmentViewModel$setNoResultsUiOnFacetFilter$$inlined$delayOnUiThread$default$1(this, null), 2);
            }
            observableBoolean = this.V3;
            aVar2 = this.p;
            kVar = this.f50966e;
            observableArrayList2 = this.t3;
            it7 = observableArrayList2.iterator();
            i3 = 0;
            while (true) {
                if (it7.hasNext()) {
                    i4 = -1;
                    break;
                } else {
                    if (((in.swiggy.android.mvvm.base.a) it7.next()) instanceof in.swiggy.android.widget.primaryfilters.b) {
                        i4 = i3;
                        break;
                    }
                    i3++;
                }
            }
            if (i4 != -1 && lVar2.e() && !aVar2.e(observableArrayList2)) {
                listIterator = observableArrayList2.listIterator(observableArrayList2.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (((in.swiggy.android.mvvm.base.a) listIterator.previous()) instanceof in.swiggy.android.pagination.viewmodels.e) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex = -1;
                        break;
                    }
                }
                if (iNextIndex > -1) {
                    observableArrayList2.remove(iNextIndex);
                    observableArrayList2.add(j5(lVar2.h()));
                    if (aVar2.f(apiSource)) {
                        E6(i4, Math.abs(U4()));
                        aVar2.c(this.r4);
                    }
                }
            }
            aVar3 = (in.swiggy.android.mvvm.base.a) com.facebook.appevents.j.K(this.S4, observableArrayList2);
            if (aVar3 instanceof in.swiggy.android.discovery.viewmodels.e) {
                if (i4 != -1) {
                    ((in.swiggy.android.discovery.viewmodels.e) aVar3).E.f(kVar.m(in.swiggy.android.commonsui.ui.g.dimen_4dp));
                    z4().h4(kVar.m(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                } else {
                    z4().h4(kVar.m(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    ((in.swiggy.android.discovery.viewmodels.e) aVar3).E.f(kVar.m(in.swiggy.android.commonsui.ui.g.dimen_4dp));
                }
            }
            if (lVar2.e() && !L5() && !k5().f62804e) {
                observableBoolean.f(true);
                observableBoolean.b();
            }
            in.swiggy.android.mvvm.services.k kVar5 = this.f50966e;
            in.swiggy.android.food.behaviour.b bVar9 = this.o;
            f0 f0Var2 = this.f50974m;
            if (!L4()) {
                z4 = false;
                o5().r = false;
            } else if (apiSource == ApiSource.PullToRefresh && L5()) {
                if (this.R4 && L5() && n5().i()) {
                    if (n5().o.size() > 1) {
                        f0Var2.u = true;
                        bVar9.f50776e = true;
                        E6(this.S4, Math.abs(U4()) + kVar5.m((this.p.d() || (viewType = this.t5) == ViewType.VIEW_TYPE_TABBED_UI || viewType == ViewType.VIEW_TYPE_SQUARE_WITH_TICK || viewType == ViewType.VIEW_TYPE_SQUARE_WITH_CHECKED) ? in.swiggy.android.commonsui.ui.g.dimen_80dp : in.swiggy.android.commonsui.ui.g.dimen_95dp));
                    } else if (n5().e()) {
                        f0Var2.u = true;
                        bVar9.f50776e = true;
                        E6(this.S4, Math.abs(U4()) + kVar5.m(in.swiggy.android.commonsui.ui.g.dimen_10dp));
                    }
                } else if (S5() && w4().f43198c.b) {
                    f0Var2.u = true;
                    bVar9.f50776e = true;
                    E6(this.v, Math.abs(U4()) + 1 + (q4().e().w.b ? kVar5.n(in.swiggy.android.commonsui.ui.g.dimen_6dp) : 0));
                }
                z.b(this, 200L, new m(this, 28));
                z4 = false;
            } else {
                cVarC5 = c5();
                cVarC5.getClass();
                if (cVarC5.g(apiSource)) {
                    n5().j();
                }
                z4 = false;
                E6(0, Math.abs(U4()));
            }
            eVarQ5 = q4();
            cVar2 = eVarQ5.x;
            if (cVar2 != null) {
                cVar2.t = new ArrayList(eVarQ5.f30606i);
                cVar2.u = (in.swiggy.android.blpathways.cache.f) ((FoodDiscoveryFragmentViewModel$blPathwaysUseCase$2$4) eVarQ5.q).invoke();
                in.swiggy.android.blpathways.cache.d dVarD = eVarQ5.d();
                dVarD.getClass();
                dVarD.b(cVar2);
            }
            if (z3) {
                bVarE5 = e5(lVar2.i());
                if (bVarE5 != null || (aVarA3 = bVarE5.a()) == null || aVarA3.c() > 1) {
                    z5 = z4;
                } else {
                    z5 = true;
                }
                if (z5) {
                    n5().j();
                }
            }
        }
        lVar2 = lVar;
        objC = null;
        if (L4()) {
            this.v5.f(true);
            this.v5.b();
            this.d4 = 0;
        }
        in.swiggy.android.pageconfigs.d dVarU6 = u5();
        strH = lVar2.h();
        dVarU6.getClass();
        if (strH == null) {
            strH = "null";
        }
        dVarU6.t = strH;
        arrayListG0 = CollectionsKt.G0(lVar2.i());
        strB = w4().f43198c.b();
        aVar = this.H4;
        if (aVar != null) {
            Intrinsics.l("smartFilterAnalyticsManager");
            throw null;
        }
        Object obj19 = aVar.get();
        obj19.getClass();
        gVar = (in.swiggy.android.smart_filters.g) obj19;
        zE = lVar2.e();
        arrayList = new ArrayList();
        while (r13.hasNext()) {
            if (obj3 instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                arrayList.add(obj3);
            }
        }
        it = arrayList.iterator();
        do {
            if (it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((in.swiggy.android.tejas.feature.listing.facets.model.b) next).a().o() != UIType.SWIGGY_AI);
        bVar = (in.swiggy.android.tejas.feature.listing.facets.model.b) next;
        if (bVar == null) {
            if (zE) {
                gVar.b = "";
                gVar.f64449e = null;
                gVar.f64450f = null;
                gVar.f64451g = "";
                gVar.f64448d = "explore";
            }
            bVarD = null;
            th = null;
        } else {
            gVar.b = "";
            arrayList2 = new ArrayList();
            while (r14.hasNext()) {
                Throwable th4 = th2;
                if (obj4 instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                    arrayList2.add(obj4);
                }
                th2 = th4;
            }
            th = th2;
            it2 = arrayList2.iterator();
            do {
                if (it2.hasNext()) {
                    next2 = th;
                    break;
                }
                next2 = it2.next();
            } while (((in.swiggy.android.tejas.feature.listing.facets.model.b) next2).a().o() == UIType.SWIGGY_AI);
            bVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.b) next2;
            if (bVar2 != null) {
                arrayList3 = th;
            } else {
                arrayList3 = th;
            }
            if (arrayList3 == 0) {
                arrayList3 = EmptyList.f87280a;
            }
            if (bVar2 != null) {
                objI = th;
            } else {
                objI = th;
            }
            bVarD = gVar.d(bVar2, bVar, "food-page", new Pair(objI, arrayList3.toString()), null, strB);
        }
        Object obj20 = h5().get();
        obj20.getClass();
        fVar = (in.swiggy.android.smart_filters.f) obj20;
        boolean z10 = o5().n;
        boolean zJ6 = J5();
        zE2 = lVar2.e();
        if (bVarD == null) {
            listD2 = bVarD.a().d();
            if (!(listD2 instanceof Collection)) {
                it3 = listD2.iterator();
                loop16: while (true) {
                    if (!it3.hasNext()) {
                        z = false;
                        break;
                    }
                    listE = ((in.swiggy.android.tejas.feature.listing.facets.model.e) it3.next()).e();
                    if (listE instanceof Collection) {
                    }
                    it4 = listE.iterator();
                    while (it4.hasNext()) {
                        if (((in.swiggy.android.tejas.feature.listing.facets.model.d) it4.next()).a().getSelected()) {
                            z = true;
                            break loop16;
                        }
                    }
                }
            } else {
                it3 = listD2.iterator();
                loop16: while (true) {
                    if (!it3.hasNext()) {
                        z = false;
                        break;
                    }
                    listE = ((in.swiggy.android.tejas.feature.listing.facets.model.e) it3.next()).e();
                    if (listE instanceof Collection) {
                    }
                    it4 = listE.iterator();
                    while (it4.hasNext()) {
                        if (((in.swiggy.android.tejas.feature.listing.facets.model.d) it4.next()).a().getSelected()) {
                            z = true;
                            break loop16;
                        }
                    }
                }
            }
            fVar.f64443d = z;
            hVar = new in.swiggy.android.food.utils.h(z);
        } else if (zE2) {
            fVar.f64443d = false;
            hVar = th;
        } else {
            fVar.f64443d = false;
            hVar = th;
        }
        eVarQ4 = q4();
        eVarQ4.getClass();
        strA = lVar2.a();
        if (strA != null) {
            listingCardEntityB = lVar2.b();
            if (listingCardEntityB != null) {
                data = listingCardEntityB.getData();
            } else {
                data = th;
            }
            if (data instanceof in.swiggy.android.tejas.feature.blpathways.model.a) {
                r14 = (in.swiggy.android.tejas.feature.blpathways.model.a) data;
            } else {
                r14 = th;
            }
            if (r14 != 0) {
                ObservableArrayList observableArrayList11 = eVarQ4.e().v;
                arrayList6 = new ArrayList();
                while (r4.hasNext()) {
                    if (obj7 instanceof in.swiggy.android.blpathways.viewmodel.c) {
                        arrayList6.add(obj7);
                    }
                }
                it10 = arrayList6.iterator();
                do {
                    if (it10.hasNext()) {
                        next5 = th;
                        break;
                    }
                    next5 = it10.next();
                } while (!kotlin.text.x.q(((in.swiggy.android.blpathways.viewmodel.c) next5).f30751l.i(), strA, true));
                cVar5 = (in.swiggy.android.blpathways.viewmodel.c) next5;
                if (cVar5 != null) {
                    strC = "";
                } else {
                    strC = "";
                }
            } else {
                ObservableArrayList observableArrayList12 = eVarQ4.e().v;
                arrayList6 = new ArrayList();
                while (r4.hasNext()) {
                    if (obj7 instanceof in.swiggy.android.blpathways.viewmodel.c) {
                        arrayList6.add(obj7);
                    }
                }
                it10 = arrayList6.iterator();
                do {
                    if (it10.hasNext()) {
                        next5 = th;
                        break;
                    }
                    next5 = it10.next();
                } while (!kotlin.text.x.q(((in.swiggy.android.blpathways.viewmodel.c) next5).f30751l.i(), strA, true));
                cVar5 = (in.swiggy.android.blpathways.viewmodel.c) next5;
                if (cVar5 != null) {
                    strC = "";
                } else {
                    strC = "";
                }
            }
            zE3 = Intrinsics.e(Uri.parse(strC).getQueryParameter("layout_type"), "ITEM_COLLECTION");
        }
        map = this.E5;
        if (zE3) {
            map.put(kotlin.jvm.internal.q.a(in.swiggy.android.discovery.viewmodels.e.class), WidgetVariant.VARIANT_ITEM_COLLECTION);
        } else {
            map.put(kotlin.jvm.internal.q.a(in.swiggy.android.discovery.viewmodels.e.class), WidgetVariant.VARIANT_FOOD);
        }
        ObservableArrayList observableArrayList13 = q4().e().v;
        arrayList4 = new ArrayList();
        while (r4.hasNext()) {
            if (obj8 instanceof in.swiggy.android.blpathways.viewmodel.c) {
                arrayList4.add(obj8);
            }
        }
        it5 = arrayList4.iterator();
        do {
            if (it5.hasNext()) {
                next4 = th;
                break;
            }
            next4 = it5.next();
        } while (!Intrinsics.e(((in.swiggy.android.blpathways.viewmodel.c) next4).f30751l.i(), lVar2.a()));
        cVar = (in.swiggy.android.blpathways.viewmodel.c) next4;
        if (cVar != null) {
            K = th;
        } else {
            K = th;
        }
        k0Var = this.g2;
        if (k0Var != null) {
            k0Var.Z1 = K;
        }
        com.google.android.gms.dynamite.f.f20941g = K;
        r4 = K;
        while (r5.hasNext()) {
            this.d4 += i8;
            contextMetadata = listingCardEntity3.getContextMetadata();
            if (contextMetadata != null) {
                metaData = contextMetadata.getMetaData();
            } else {
                metaData = th;
            }
            if (metaData == null) {
                listingCardEntity3.setContextMetadata(new RequestContextMetadata("null", null, new LinkedHashMap(), null, 8, null));
            }
            contextMetadata2 = listingCardEntity3.getContextMetadata();
            if (contextMetadata2 != null) {
                if (w4().f43203h.isEmpty()) {
                    str = "0";
                } else {
                    str = "1";
                }
                metaData3.put("filter_state", str);
                metaData3.put("filter_applied", strB);
                metaData3.put("veg_mode_state", ((VegModeSelectType) in.swiggy.android.vegmode.e.b.f87960a.getValue()).name());
                if (r4 != 0) {
                }
                if (hVar != 0) {
                    metaData3.put("smart_facet_enabled", String.valueOf(hVar.f51090a));
                }
            }
            if (hVar != 0) {
                strValueOf = String.valueOf(hVar.f51090a);
                if (listingCardEntity3 instanceof RestaurantEntity) {
                    analyticsData = ((RestaurantEntity) listingCardEntity3).getAnalyticsData();
                    if (analyticsData != null) {
                        analyticsData.addExtraParam(new Pair("smart_facet_enabled", strValueOf));
                    }
                } else if (listingCardEntity3 instanceof GridEntity) {
                    metaData2.put("smart_facet_enabled", strValueOf);
                }
            }
            obj = this.V5.b;
            themeCategories = ThemeCategories.THEME_GOURMET;
            map2 = this.E5;
            if (obj == themeCategories) {
                map2.put(kotlin.jvm.internal.q.a(in.swiggy.android.mxn.feature.reels.b.class), WidgetVariant.VARIANT_GOURMET_DARK);
            } else {
                map2.remove(kotlin.jvm.internal.q.a(in.swiggy.android.mxn.feature.reels.b.class));
            }
            aVar4 = this.l2;
            if (aVar4 != null) {
                Intrinsics.l("viewModelFactory");
                throw th;
            }
            Object obj21 = aVar4.get();
            obj21.getClass();
            ?? r210 = r4;
            aVarB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj21, this.d4, listingCardEntity3, this.t3, this.E5, null, null, null, 112);
            if (aVarB == null) {
                map3 = new HashMap();
                if (this.V5.b == themeCategories) {
                    map3.put(kotlin.jvm.internal.q.a(in.swiggy.android.mxn.feature.reels.b.class), WidgetVariant.VARIANT_GOURMET_DARK);
                }
                if (lVar2.a() != null) {
                    map3.put(kotlin.jvm.internal.q.a(in.swiggy.android.clusterwidget.k.class), WidgetVariant.VARIANT_BL_PATHWAYS);
                }
                Object obj110 = v5().get();
                obj110.getClass();
                dVarB = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj110, this.d4, listingCardEntity3, null, null, map3, null, 44);
                listingCardEntity2 = listingCardEntity3;
                z8 = dVarB instanceof in.swiggy.android.clusterwidget.k;
                r5 = dVarB;
                if (z8) {
                    kVar4 = (in.swiggy.android.clusterwidget.k) dVarB;
                    if (kVar4.C != CardListType.MASTHEAD) {
                        objC = th;
                    }
                    map4 = this.E5;
                    if (objC == null) {
                        Object obj111 = v5().get();
                        obj111.getClass();
                        cVar3 = (in.swiggy.android.listingkit.widgets.c) obj111;
                        aVar6 = this.l2;
                        if (aVar6 != null) {
                            Intrinsics.l("viewModelFactory");
                            throw th;
                        }
                        Object obj112 = aVar6.get();
                        obj112.getClass();
                        in.swiggy.android.clusterwidget.k.I0(kVar4, cVar3, (in.swiggy.android.viewmodelfactoryutils.l) obj112, map4, (HashMap) this.x5.getF87262a(), null, 112);
                        r5 = dVarB;
                    } else {
                        c5().k(kVar4);
                        r5 = th;
                    }
                }
            } else {
                listingCardEntity2 = listingCardEntity3;
                r5 = aVarB;
            }
            if (r5 instanceof in.swiggy.android.widget.primaryfilters.b) {
                bVar6 = (in.swiggy.android.widget.primaryfilters.b) r5;
                this.s5 = bVar6.o;
                this.t5 = bVar6.f76412f;
                this.y = new WeakReference(r5);
                if (bVar6.K0()) {
                    w4().f43198c.f42982e = true;
                    if (w4().f43203h.isEmpty()) {
                        w4().f43203h.put(eVarI0.g(), kotlin.collections.a0.l(new in.swiggy.android.tejas.feature.restaurant.model.g(eVarI0.j())));
                    }
                    if (this.v == -1) {
                        this.v = this.t3.size();
                    }
                }
            }
            kVar2 = this.f50966e;
            observableArrayList3 = this.t3;
            f0Var = this.f50974m;
            if (f0Var.c()) {
                if (lVar2.l()) {
                    int i11 = f0Var.o.b;
                    Integer numZ2 = ((in.swiggy.android.commons.utils.contextservice.b) t4()).u().z();
                    numZ2.getClass();
                    observableArrayList3.add(new in.swiggy.android.discovery.viewmodels.p(v6() + numZ2.intValue() + i11, kVar2.a(in.swiggy.android.commonsui.ui.f.transparent)));
                } else {
                    observableArrayList3.add(new in.swiggy.android.discovery.viewmodels.p(((in.swiggy.android.clusterwidget.masthead.b) N4().get()).a(), kVar2.a(in.swiggy.android.commonsui.ui.f.transparent)));
                }
            }
            kVar3 = this.f50966e;
            observableArrayList4 = this.t3;
            if (observableArrayList4.isEmpty()) {
                if (lVar2.l()) {
                    observableArrayList4.add(new in.swiggy.android.discovery.viewmodels.p(((in.swiggy.android.clusterwidget.masthead.b) N4().get()).b(), kVar3.a(in.swiggy.android.commonsui.ui.f.transparent)));
                } else {
                    observableArrayList4.add(new in.swiggy.android.discovery.viewmodels.p(((in.swiggy.android.clusterwidget.masthead.b) N4().get()).a(), kVar3.a(in.swiggy.android.commonsui.ui.f.transparent)));
                }
            }
            if (r5 != 0) {
                observableArrayList6 = this.t3;
                if (r5 instanceof in.swiggy.android.widget.primaryfilters.b) {
                    int size2 = observableArrayList6.size();
                    i7 = this.v;
                    if (i7 < 0) {
                        if (!(r5 instanceof in.swiggy.android.discovery.viewmodels.e)) {
                            this.t3.add(r5);
                        } else {
                            this.t3.add(r5);
                        }
                    } else if (!(r5 instanceof in.swiggy.android.discovery.viewmodels.e)) {
                        this.t3.add(r5);
                    } else {
                        this.t3.add(r5);
                    }
                } else if (!(r5 instanceof in.swiggy.android.discovery.viewmodels.e)) {
                    this.t3.add(r5);
                } else {
                    this.t3.add(r5);
                }
                c5().e(r5, apiSource);
                ((v1) this.X5.getF87262a()).a(r5, listingCardEntity2);
                if (r5 instanceof in.swiggy.android.feature.listing.reminderbanner.a) {
                    r7 = (in.swiggy.android.feature.listing.reminderbanner.a) r5;
                } else {
                    r7 = th;
                }
                if (r7 != 0) {
                    r7.D = jCurrentTimeMillis;
                }
                com.google.android.gms.ads.y.S(this, r5);
            }
            observableArrayList5 = this.t3;
            if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                it8 = observableArrayList5.iterator();
                i5 = 0;
                while (true) {
                    if (it8.hasNext()) {
                        i5 = -1;
                        break;
                    } else {
                        if (((in.swiggy.android.mvvm.base.a) it8.next()) instanceof in.swiggy.android.discovery.viewmodels.e) {
                            break;
                            break;
                        }
                        i5++;
                    }
                }
                this.S4 = i5;
                if (i5 != -1) {
                    Object obj113 = observableArrayList5.get(i5);
                    obj113.getClass();
                    this.N4.f((in.swiggy.android.discovery.viewmodels.e) obj113);
                }
                it9 = observableArrayList5.iterator();
                i6 = 0;
                while (true) {
                    if (it9.hasNext()) {
                        i6 = -1;
                        break;
                    }
                    aVar5 = (in.swiggy.android.mvvm.base.a) it9.next();
                    if (!(aVar5 instanceof in.swiggy.android.discovery.viewmodels.e)) {
                        bVar5 = ((in.swiggy.android.discovery.viewmodels.e) aVar5).l2;
                        if (bVar5 != null) {
                            objO2 = th;
                        } else {
                            objO2 = th;
                        }
                        if (objO2 == UIType.SWIGGY_AI) {
                            break;
                            break;
                        }
                    }
                    i6++;
                }
                this.T4 = i6;
                arrayList5 = new ArrayList();
                while (r4.hasNext()) {
                    if (obj17 instanceof in.swiggy.android.discovery.viewmodels.e) {
                        arrayList5.add(obj17);
                    }
                }
                while (r4.hasNext()) {
                    r6 = eVar;
                    if (eVar == null) {
                        r6 = th;
                    }
                    if (r6 != 0) {
                        bVar4 = r6.l2;
                        if (bVar4 != null) {
                            objO = th;
                        } else {
                            objO = th;
                        }
                        if (objO == UIType.SWIGGY_AI) {
                            continue;
                        }
                    }
                }
                if (this.S4 > -1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                this.R4 = z6;
                bVar3 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity2;
                if (bVar3.a().o() != UIType.SWIGGY_AI) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    this.U4 = bVar3.a().c();
                }
            }
            r4 = r210;
            i8 = 1;
        }
        listI = lVar2.i();
        if (!(listI instanceof Collection)) {
            it6 = listI.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    z3 = false;
                    break;
                }
                listingCardEntity = (ListingCardEntity) it6.next();
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (z2) {
                    z3 = true;
                    break;
                }
            }
        } else {
            it6 = listI.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    z3 = false;
                    break;
                }
                listingCardEntity = (ListingCardEntity) it6.next();
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (z2) {
                    z3 = true;
                    break;
                }
            }
        }
        if (z3) {
            ObservableBoolean observableBoolean4 = n5().r;
            observableBoolean4.f(true);
            observableBoolean4.b();
        }
        ?? r10 = th;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r10, r10, new FoodDiscoveryFragmentViewModel$callListingResponse$1$3(this, r10), 3);
        if (L4()) {
            this.S.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.l.f57319a));
        }
        in.swiggy.android.searchresults.e.b(this.t3, this.f50966e, null, new in.swiggy.android.commonapp.navigator.d(false), 4);
        this.Q5.f(this.p6);
        this.I5.f(L4());
        in.swiggy.android.pagination.d dVar2 = w4().f43197a;
        if (Intrinsics.e(this.U5.b, Boolean.TRUE)) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Gourmet_Dark;
        } else {
            i2 = 0;
        }
        in.swiggy.android.pagination.d.e(dVar2, false, null, 0, null, null, false, 0, 0, i2, 255);
        strH2 = lVar2.h();
        observableArrayList = this.t3;
        if (this.R4) {
            listIterator2 = observableArrayList.listIterator(observableArrayList.size());
            while (true) {
                if (listIterator2.hasPrevious()) {
                    if (((in.swiggy.android.mvvm.base.a) listIterator2.previous()) instanceof in.swiggy.android.pagination.viewmodels.e) {
                        iNextIndex2 = listIterator2.nextIndex();
                        break;
                    }
                } else {
                    iNextIndex2 = -1;
                    break;
                }
            }
            if (iNextIndex2 > -1) {
                observableArrayList.remove(iNextIndex2);
            }
            observableArrayList.add(j5(strH2));
            this.P4.f(8);
            E6(iNextIndex2, 0);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new FoodDiscoveryFragmentViewModel$setNoResultsUiOnFacetFilter$$inlined$delayOnUiThread$default$1(this, null), 2);
        }
        observableBoolean = this.V3;
        aVar2 = this.p;
        kVar = this.f50966e;
        observableArrayList2 = this.t3;
        it7 = observableArrayList2.iterator();
        i3 = 0;
        while (true) {
            if (it7.hasNext()) {
                i4 = -1;
                break;
            } else {
                if (((in.swiggy.android.mvvm.base.a) it7.next()) instanceof in.swiggy.android.widget.primaryfilters.b) {
                    i4 = i3;
                    break;
                }
                i3++;
            }
        }
        if (i4 != -1) {
            listIterator = observableArrayList2.listIterator(observableArrayList2.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (((in.swiggy.android.mvvm.base.a) listIterator.previous()) instanceof in.swiggy.android.pagination.viewmodels.e) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                } else {
                    iNextIndex = -1;
                    break;
                }
            }
            if (iNextIndex > -1) {
                observableArrayList2.remove(iNextIndex);
                observableArrayList2.add(j5(lVar2.h()));
                if (aVar2.f(apiSource)) {
                    E6(i4, Math.abs(U4()));
                    aVar2.c(this.r4);
                }
            }
        }
        aVar3 = (in.swiggy.android.mvvm.base.a) com.facebook.appevents.j.K(this.S4, observableArrayList2);
        if (aVar3 instanceof in.swiggy.android.discovery.viewmodels.e) {
            if (i4 != -1) {
                ((in.swiggy.android.discovery.viewmodels.e) aVar3).E.f(kVar.m(in.swiggy.android.commonsui.ui.g.dimen_4dp));
                z4().h4(kVar.m(in.swiggy.android.commonsui.ui.g.dimen_8dp));
            } else {
                z4().h4(kVar.m(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                ((in.swiggy.android.discovery.viewmodels.e) aVar3).E.f(kVar.m(in.swiggy.android.commonsui.ui.g.dimen_4dp));
            }
        }
        if (lVar2.e()) {
            observableBoolean.f(true);
            observableBoolean.b();
        }
        in.swiggy.android.mvvm.services.k kVar6 = this.f50966e;
        in.swiggy.android.food.behaviour.b bVar10 = this.o;
        f0 f0Var3 = this.f50974m;
        if (!L4()) {
            z4 = false;
            o5().r = false;
        } else if (apiSource == ApiSource.PullToRefresh) {
            cVarC5 = c5();
            cVarC5.getClass();
            if (cVarC5.g(apiSource)) {
                n5().j();
            }
            z4 = false;
            E6(0, Math.abs(U4()));
        } else {
            cVarC5 = c5();
            cVarC5.getClass();
            if (cVarC5.g(apiSource)) {
                n5().j();
            }
            z4 = false;
            E6(0, Math.abs(U4()));
        }
        eVarQ5 = q4();
        cVar2 = eVarQ5.x;
        if (cVar2 != null) {
            cVar2.t = new ArrayList(eVarQ5.f30606i);
            cVar2.u = (in.swiggy.android.blpathways.cache.f) ((FoodDiscoveryFragmentViewModel$blPathwaysUseCase$2$4) eVarQ5.q).invoke();
            in.swiggy.android.blpathways.cache.d dVarD2 = eVarQ5.d();
            dVarD2.getClass();
            dVarD2.b(cVar2);
        }
        if (z3) {
            bVarE5 = e5(lVar2.i());
            if (bVarE5 != null) {
                z5 = z4;
            } else {
                z5 = z4;
            }
            if (z5) {
                n5().j();
            }
        }
    }

    public final in.swiggy.android.discovery.pageskeleton.datamanager.b Y4() {
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.R2;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("pageSkeletonDataManager");
        throw null;
    }

    public final boolean Y5() {
        return Boolean.valueOf(this.f50965d.getBoolean("launched_from_deeplink", false)).booleanValue();
    }

    public final void Y6(int i2) {
        int i3;
        if (this.x1 && i2 < (i3 = this.y1)) {
            i2 = i3;
        }
        int i4 = this.f50974m.o.b;
        int iA4 = q4().e().a4();
        if (i4 > 0) {
            int i5 = (int) ((((long) i2) * ((long) iA4)) / ((long) i4));
            if (i5 < 0) {
                i5 = 0;
            }
            iA4 = i5;
        }
        q4().e().d4(iA4);
    }

    public final void Z3() {
        u1 u1Var = this.K3;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.K3 = null;
        u1 u1Var2 = this.L3;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.L3 = null;
        ArrayList arrayList = this.b3;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((g1) it.next()).e(null);
        }
        arrayList.clear();
    }

    public final in.swiggy.android.discovery.permissions.pushnotification.c Z4() {
        in.swiggy.android.discovery.permissions.pushnotification.c cVar = this.c6;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("pnPermissionHelper");
        throw null;
    }

    public final void Z5(in.swiggy.koordinates.core.e eVar, ApiSource apiSource, in.swiggy.android.tejas.feature.restaurant.model.f fVar, RequestMode requestMode) {
        in.swiggy.android.tejas.feature.restaurant.model.h hVar;
        String strC;
        in.swiggy.android.tejas.feature.blpathways.model.c cVar;
        RequestMode.REQUEST_MODE_BL_LAUNCH request_mode_bl_launch;
        eVar.getClass();
        apiSource.getClass();
        requestMode.getClass();
        this.S.setValue(new in.swiggy.android.commons.utils.l(new t4(new d(this, 15))));
        w4().f43207l = fVar;
        w4().f43200e.clear();
        w4().f43201f.clear();
        HashMap map = w4().f43208m;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (!((Collection) entry.getValue()).isEmpty()) {
                    HashMap map2 = w4().f43200e;
                    Object key = entry.getKey();
                    Iterable<Facet> iterable = (Iterable) entry.getValue();
                    ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(iterable, 10));
                    for (Facet facet : iterable) {
                        arrayList.add(new FacetSelectionRequest(facet.getValue(), facet.getTitle()));
                    }
                    map2.put(key, arrayList);
                }
            }
        }
        HashMap map3 = w4().n;
        if (map3 != null) {
            for (Map.Entry entry2 : map3.entrySet()) {
                if (!((Collection) entry2.getValue()).isEmpty()) {
                    HashMap map4 = w4().f43201f;
                    Object key2 = entry2.getKey();
                    Iterable<Facet> iterable2 = (Iterable) entry2.getValue();
                    ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(iterable2, 10));
                    for (Facet facet2 : iterable2) {
                        arrayList2.add(new FacetSelectionRequest(facet2.getValue(), facet2.getTitle()));
                    }
                    map4.put(key2, arrayList2);
                }
            }
        }
        String str = D4().f43141d;
        if (str == null || StringsKt.T(str)) {
            String str2 = D4().f43142e;
            if (str2 != null) {
                in.swiggy.android.discovery.utils.j.o = str2;
                D4().f43142e = null;
            }
        } else {
            in.swiggy.android.discovery.utils.j.o = str;
        }
        if (((in.swiggy.android.discovery.datamanager.c) Y4()).t()) {
            String strD = p4().d();
            if (strD != null && (request_mode_bl_launch = RequestMode.REQUEST_MODE_BL_LAUNCH.INSTANCE) != null) {
                requestMode = request_mode_bl_launch;
            }
            String strC2 = q4().c();
            String string = requestMode.toString();
            in.swiggy.android.blpathways.viewmodel.c cVar2 = q4().x;
            if (cVar2 == null || (cVar = cVar2.f30751l) == null || (strC = cVar.c()) == null) {
                strC = "";
            }
            hVar = new in.swiggy.android.tejas.feature.restaurant.model.h(strC2, string, strC, p4().e(), strD, p4().f());
        } else {
            hVar = null;
        }
        in.swiggy.android.tejas.feature.restaurant.model.d dVarA = w4().a(L5(), L4(), hVar);
        this.B5 = dVarA;
        in.swiggy.android.smart_filters.j jVarI5 = i5();
        if (jVarI5 != null) {
            jVarI5.r = dVarA;
            jVarI5.s = "SMART_FILTERS_VL";
        }
        this.Y3 = true;
        u1 u1Var = this.c4;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        this.c4 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new FoodDiscoveryFragmentViewModel$makeAPICall$$inlined$ioScope$1(null, this, eVar, apiSource), 2);
        in.swiggy.android.commons.utils.j jVar = ((in.swiggy.android.commons.utils.contextservice.b) t4()).b;
        if (jVar.o || jVar.f32011k == null || jVar.f32010j == null || !com.facebook.appevents.j.O(this.f50971j.getValue("android_enable_display_metrics_logging"), true)) {
            return;
        }
        Q4().a(Q4().v(9999, this.E, "display-metrics", ((in.swiggy.android.commons.utils.contextservice.b) t4()).b.b(), ((in.swiggy.android.commons.utils.contextservice.b) t4()).b.a()));
    }

    public final void a4() {
        for (in.swiggy.android.mvvm.base.a aVar : this.t3) {
            in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d dVar = aVar instanceof in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d ? (in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d) aVar : null;
            if (dVar != null) {
                dVar.Z.f(false);
            }
        }
    }

    public final MutableLiveData a5() {
        return this.x;
    }

    public final void a6() {
        String str;
        if (U5()) {
            in.swiggy.android.mndutils.m mVar = w4().f43204i;
            mVar.getClass();
            mVar.f57184c = "SECONDARY_FILTER_MODE";
        } else if (S5()) {
            in.swiggy.android.mndutils.m mVar2 = w4().f43204i;
            mVar2.getClass();
            mVar2.f57184c = "PRIMARY_FILTER_MODE";
        }
        w4().f43198c.b = n5().i();
        in.swiggy.koordinates.core.e eVar = this.X3;
        in.swiggy.android.tejas.feature.restaurant.model.f fVar = null;
        Double dValueOf = eVar != null ? Double.valueOf(eVar.f85061a) : null;
        in.swiggy.koordinates.core.e eVar2 = this.X3;
        Double dValueOf2 = eVar2 != null ? Double.valueOf(eVar2.b) : null;
        if (eVar == null || dValueOf == null || dValueOf2 == null) {
            return;
        }
        ApiSource apiSource = ApiSource.Filters;
        String str2 = this.v4;
        if (str2 != null && (str = this.w4) != null) {
            fVar = new in.swiggy.android.tejas.feature.restaurant.model.f(str, str2);
        }
        Z5(eVar, apiSource, fVar, RequestMode.REQUEST_MODE_INVALID.INSTANCE);
    }

    public final void b4() {
        w4().f43203h.clear();
        w4().f43208m = null;
        w4().n = null;
        w4().f43205j = null;
        w4().f43199d.clear();
        w4().f43202g.clear();
    }

    public final MutableLiveData b5() {
        return this.w;
    }

    public final void b6() {
        in.swiggy.koordinates.core.e eVar = this.X3;
        if (eVar != null) {
            in.swiggy.android.food.helpers.a aVar = this.M;
            if (aVar != null) {
                aVar.a(((Number) this.F3.getF87262a()).intValue(), ((in.swiggy.android.discovery.datamanager.c) Y4()).F, eVar, ViewModelKt.getViewModelScope(this));
            } else {
                Intrinsics.l("pageSkeletonApiHelper");
                throw null;
            }
        }
    }

    public final void c4() {
        int i2;
        this.Q4.f(8);
        boolean z = this.R4;
        ObservableArrayList observableArrayList = this.t3;
        if (z && U5() && this.S4 < observableArrayList.size()) {
            j4.r(observableArrayList, this.S4);
        } else {
            if (!U5() || (i2 = this.K4 + 1) >= observableArrayList.size() || k5().f62804e) {
                return;
            }
            j4.r(observableArrayList, i2);
        }
    }

    public final in.swiggy.android.discovery.helpers.c c5() {
        return (in.swiggy.android.discovery.helpers.c) this.b4.getF87262a();
    }

    public final void c6() {
        in.swiggy.matchhours.viewmodel.b bVarT4 = T4();
        bVarT4.g(new FoodDiscoveryFragmentViewModel$observeMatchState$1(1, this, y.class, "isActionable", "isActionable(Lin/swiggy/matchhours_kit/state/MatchState;)Z", 0), new FoodDiscoveryFragmentViewModel$observeMatchState$2(1, this, y.class, "updateMatchState", "updateMatchState(Lin/swiggy/matchhours_kit/state/MatchState;)V", 0), new in.swiggy.dls.componentkit.orderitemcard.ui.c(bVarT4, 8));
    }

    public final HashMap d4(HashMap map) {
        map.getClass();
        if (map.isEmpty()) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            map2.put((String) entry.getKey(), CollectionsKt.E0((List) entry.getValue()));
        }
        return map2;
    }

    public final in.swiggy.android.mvvm.services.k d5() {
        return this.f50966e;
    }

    public final void d6(in.swiggy.android.tejas.commons.error.s sVar) {
        sVar.getClass();
        if ((sVar instanceof in.swiggy.android.tejas.commons.error.r) && (((in.swiggy.android.tejas.commons.error.r) sVar).a() instanceof CancellationException)) {
            return;
        }
        c4();
        if (this.R4) {
            r6(sVar);
            return;
        }
        if (!k5().f62804e) {
            r6(sVar);
        }
        k5().f62801a.onNext(new in.swiggy.android.repositories.listing.a(sVar));
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void e0(PopupInfo popupInfo) {
        popupInfo.getClass();
        this.S.setValue(new in.swiggy.android.commons.utils.l(new w3(popupInfo, this.E, "")));
    }

    public final void e4(LocationHalfCardAction locationHalfCardAction) {
        in.swiggy.android.feature.home.c cVarI4;
        boolean zA;
        this.B4 = false;
        this.C = locationHalfCardAction;
        this.e6 = true;
        this.f6 = true;
        com.facebook.appevents.codeless.i.f15996a = true;
        if (!this.A4) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new FoodDiscoveryFragmentViewModel$dismissedByUserAction$1(this, null), 3);
        }
        in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f50967f).f85010f.getValue()).b;
        LocationHalfCardAction locationHalfCardAction2 = this.C;
        LocationHalfCardAction locationHalfCardAction3 = LocationHalfCardAction.EnterLocationManually;
        if (locationHalfCardAction2 == locationHalfCardAction3 && (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l)) {
            this.C4 = ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a;
        }
        if ((!P5() || locationHalfCardAction == locationHalfCardAction3 || locationHalfCardAction == LocationHalfCardAction.AskedForPermission) && com.facebook.appevents.j.O(this.f50971j.getValue("enable_food_page_cppopup"), com.facebook.appevents.j.O("true", true)) && (cVarI4 = I4()) != null) {
            cVarI4.q = null;
            cVarI4.s.clear();
            cVarI4.n = null;
            cVarI4.r = null;
        }
        ObservableField observableField = this.J;
        in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
        Nudge nudgeC = iVar != null ? iVar.c() : null;
        if (nudgeC != null) {
            in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
            if (iVar2 != null) {
                W4();
                androidx.transition.h.I(iVar2, nudgeC);
            }
        } else {
            LocationHalfCardAction locationHalfCardAction4 = this.C;
            if (P5() && locationHalfCardAction4 != locationHalfCardAction3 && locationHalfCardAction4 != LocationHalfCardAction.AskedForPermission) {
                in.swiggy.android.discovery.viewmodels.i iVar3 = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
                if (iVar3 != null) {
                    W4();
                    zA = iVar3.A();
                } else {
                    zA = true;
                }
                if (!zA && this.f6) {
                    W6();
                }
            }
        }
        if (this.C == LocationHalfCardAction.AskedForPermission) {
            this.S5 = true;
        } else {
            this.S5 = false;
        }
    }

    public final void e6(boolean z) {
        boolean z2 = this.p0 != z;
        this.p0 = z;
        if (z || !z2) {
            return;
        }
        V6();
    }

    public final void f4() {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), this.t.R0(), null, new FoodDiscoveryFragmentViewModel$evaluateReDefaulting$1(this, null), 2);
    }

    public final String f5() {
        return this.Y1;
    }

    public final void f6() {
        ObservableField observableField = this.J;
        in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
        Nudge nudgeC = iVar != null ? iVar.c() : null;
        if (nudgeC == null) {
            if (this.f6) {
                W6();
            }
        } else {
            in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
            if (iVar2 != null) {
                W4();
                androidx.transition.h.I(iVar2, nudgeC);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object g4(in.swiggy.koordinates.core.e eVar, kotlin.coroutines.d dVar) {
        FoodDiscoveryFragmentViewModel$fetchData$1 foodDiscoveryFragmentViewModel$fetchData$1;
        String tab;
        RequestMode requestMode;
        in.swiggy.android.tejas.feature.restaurant.model.h selectedPathwayDetails;
        in.swiggy.android.tejas.feature.restaurant.model.h selectedPathwayDetails2;
        if (dVar instanceof FoodDiscoveryFragmentViewModel$fetchData$1) {
            foodDiscoveryFragmentViewModel$fetchData$1 = (FoodDiscoveryFragmentViewModel$fetchData$1) dVar;
            int i2 = foodDiscoveryFragmentViewModel$fetchData$1.f50849d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                foodDiscoveryFragmentViewModel$fetchData$1.f50849d = i2 - Integer.MIN_VALUE;
            } else {
                foodDiscoveryFragmentViewModel$fetchData$1 = new FoodDiscoveryFragmentViewModel$fetchData$1(this, (ContinuationImpl) dVar);
            }
        } else {
            foodDiscoveryFragmentViewModel$fetchData$1 = new FoodDiscoveryFragmentViewModel$fetchData$1(this, (ContinuationImpl) dVar);
        }
        Object objA = foodDiscoveryFragmentViewModel$fetchData$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = foodDiscoveryFragmentViewModel$fetchData$1.f50849d;
        if (i3 == 0) {
            kotlin.l.b(objA);
            Object obj = this.B5;
            Object dVar2 = obj == null ? new in.swiggy.android.tejas.feature.restaurant.model.d(null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, -1, 15) : obj;
            this.B5 = dVar2;
            in.swiggy.android.smart_filters.j jVarI5 = i5();
            if (jVarI5 != null) {
                jVarI5.r = dVar2;
                jVarI5.s = "SMART_FILTERS_VL";
            }
            w4();
            double d2 = eVar.f85061a;
            double d3 = eVar.b;
            long jB = D4().b();
            in.swiggy.android.mndutils.e eVar2 = this.S2;
            if (eVar2 == null) {
                Intrinsics.l("cacheClearHandler");
                throw null;
            }
            boolean zB = eVar2.b();
            boolean z = this.o6;
            in.swiggy.android.mndutils.locationintelligence.a aVar = this.g3;
            if (aVar == null) {
                Intrinsics.l("locationIntelligenceUseCase");
                throw null;
            }
            Boolean boolA = aVar.a();
            boolean zU = ((in.swiggy.android.discovery.datamanager.c) Y4()).u();
            String str = Z4().f42293g ? "enabled" : "disabled";
            boolean zT = ((in.swiggy.android.discovery.datamanager.c) Y4()).t();
            boolean zL4 = L4();
            in.swiggy.android.tejas.feature.restaurant.model.d dVar3 = dVar2 instanceof in.swiggy.android.tejas.feature.restaurant.model.d ? (in.swiggy.android.tejas.feature.restaurant.model.d) dVar2 : null;
            if (dVar3 == null || (selectedPathwayDetails2 = dVar3.getSelectedPathwayDetails()) == null || (tab = selectedPathwayDetails2.getTab()) == null) {
                tab = "";
            }
            in.swiggy.android.tejas.feature.home.model.configs.b bVar = new in.swiggy.android.tejas.feature.home.model.configs.b(d2, d3, dVar2, jB, zB, true, z, boolA, zU, str, zL4, zT, tab);
            Object objE = bVar.e();
            in.swiggy.android.tejas.feature.restaurant.model.d dVar4 = objE instanceof in.swiggy.android.tejas.feature.restaurant.model.d ? (in.swiggy.android.tejas.feature.restaurant.model.d) objE : null;
            RequestMode requestModeValueOf = in.swiggy.android.tejas.feature.blpathways.b.valueOf(RequestMode.b, (dVar4 == null || (selectedPathwayDetails = dVar4.getSelectedPathwayDetails()) == null) ? null : selectedPathwayDetails.getMode(), RequestMode.REQUEST_MODE_INVALID.INSTANCE);
            dagger.a aVar2 = this.n2;
            if (aVar2 == null) {
                Intrinsics.l("foodDiscoveryManager");
                throw null;
            }
            in.swiggy.android.tejas.feature.discovery.food.b bVar2 = (in.swiggy.android.tejas.feature.discovery.food.b) aVar2.get();
            foodDiscoveryFragmentViewModel$fetchData$1.f50847a = requestModeValueOf;
            foodDiscoveryFragmentViewModel$fetchData$1.f50849d = 1;
            objA = bVar2.a(bVar, foodDiscoveryFragmentViewModel$fetchData$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            requestMode = requestModeValueOf;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            requestMode = foodDiscoveryFragmentViewModel$fetchData$1.f50847a;
            kotlin.l.b(objA);
        }
        return new in.swiggy.android.tejas.feature.listing.b((in.swiggy.android.tejas.f) objA, requestMode);
    }

    public final Function2 g5() {
        return this.j4;
    }

    public final void g6() {
        int i2 = 0;
        com.google.android.gms.dynamite.f.f20943i = false;
        f0 f0Var = this.f50974m;
        if (f0Var.c() && f0Var.n.b < f0Var.o.b * (-1)) {
            com.bumptech.glide.f.n(UIConstant.DOUBLE_CLICK_TIME_INTERVAL, new e0(f0Var, i2));
        }
        this.o.getClass();
        L6(false);
        this.z4 = false;
        this.f4 = true;
        io.reactivex.processors.b bVar = this.v2;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.FALSE);
        this.q4.f(false);
        this.u5.m();
        in.swiggy.android.discovery.timetracker.a aVar = this.h2;
        if (aVar == null) {
            Intrinsics.l("pageTimeTracker");
            throw null;
        }
        aVar.b(this.E);
        v4().l();
        this.q6 = true;
        z4().e4(false);
        z4().Y3().a();
        T4().t();
    }

    public final void h4() {
        f0 f0Var = this.f50974m;
        f0Var.u = false;
        this.o.f50776e = false;
        this.x1 = false;
        ObservableInt observableInt = f0Var.o;
        Integer num = f0Var.p;
        if (num == null) {
            int i2 = observableInt.b;
            return;
        }
        int iIntValue = num.intValue();
        int iG = f0Var.g();
        f0Var.p = null;
        ObservableInt observableInt2 = f0Var.n;
        if (iIntValue == iG) {
            return;
        }
        observableInt.f(iG);
        observableInt2.f(observableInt2.b - (iG - iIntValue));
        f0Var.m();
        f0Var.b(observableInt2.b);
    }

    public final dagger.a h5() {
        dagger.a aVar = this.I4;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("searchFilterStateManager");
        throw null;
    }

    public final void h6() {
        com.google.android.gms.dynamite.f.f20943i = true;
        L6(true);
        this.S.setValue(new in.swiggy.android.commons.utils.l(p4.f57356a));
        this.S.setValue(new in.swiggy.android.commons.utils.l(q4.f57364a));
        ObservableBoolean observableBoolean = this.R3;
        if (observableBoolean.b) {
            l6(true);
        } else {
            observableBoolean.f(true);
        }
        if (this.f50974m.c() && this.X4) {
            this.k4.f(((Number) this.u4.getF87262a()).intValue() * (-1));
        }
        this.q4.f(true);
        in.swiggy.android.discovery.overlay.a aVarX4 = X4();
        boolean z = this.V4.b;
        in.swiggy.android.discovery.overlay.a.b(aVarX4);
        in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) this.J.b;
        if (iVar != null) {
            iVar.s();
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new FoodDiscoveryFragmentViewModel$onFragmentVisible$1(this, null), 3);
        if (this.q6) {
            this.q6 = false;
            in.swiggy.android.discovery.viewmodels.n nVarZ4 = z4();
            Integer num = this.u;
            nVarZ4.a4(num != null ? num.intValue() : 0, this.y4.b, ((in.swiggy.android.clusterwidget.masthead.b) N4().get()).b());
        }
        c6();
        f0 f0Var = this.f50974m;
        f0Var.getClass();
        in.swiggy.android.discovery.datamanager.c cVar = (in.swiggy.android.discovery.datamanager.c) f0Var.f42207a;
        cVar.getClass();
        ArrayList<BottomBarEntity> arrayListH = cVar.h();
        if (arrayListH != null) {
            for (BottomBarEntity bottomBarEntity : arrayListH) {
                String link = bottomBarEntity.getData().getCta().getLink();
                if (link != null && StringsKt.K(link, "swiggy://restaurantList", false)) {
                    String blIdentifier = bottomBarEntity.getData().getBlIdentifier();
                    String title = bottomBarEntity.getData().getTitle();
                    if (blIdentifier != null && !StringsKt.T(blIdentifier)) {
                        in.swiggy.android.analytics.interfaces.a aVar = f0Var.f42212g;
                        if (title == null) {
                            title = "";
                        }
                        aVar.getClass();
                        in.swiggy.android.analytics.gtm.c cVarG = aVar.g(title, "bu-visited", blIdentifier, "-");
                        cVarG.getClass();
                        aVar.a(cVarG);
                    }
                }
            }
        }
        T4().k();
        if (q4().e().w.b) {
            q4().h();
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void i3(String str) {
        str.getClass();
        ((x0) this.G.getF87262a()).getClass();
        x0.a(this.t3, str);
    }

    public final void i4(ApiSource apiSource, RequestMode.REQUEST_MODE_MANUAL_REFRESH request_mode_manual_refresh) {
        apiSource.getClass();
        request_mode_manual_refresh.getClass();
        this.P4.f(8);
        x6(apiSource, request_mode_manual_refresh);
    }

    public final in.swiggy.android.smart_filters.j i5() {
        dagger.a aVar = this.G4;
        if (aVar == null) {
            return null;
        }
        if (aVar != null) {
            return (in.swiggy.android.smart_filters.j) aVar.get();
        }
        Intrinsics.l("smartFilterUseCase");
        throw null;
    }

    public final void i6(boolean z) {
        if (this.A4) {
            this.A4 = false;
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new FoodDiscoveryFragmentViewModel$onGpsHalfCardDismissed$1(z, this, null), 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() throws Throwable {
        Throwable th;
        String name;
        String strT;
        List<String> listPathSegments;
        io.reactivex.processors.a aVar;
        String string;
        MutableLiveData mutableLiveData = S4().D;
        MediatorLiveData mediatorLiveData = this.S;
        in.swiggy.android.utils.toolargetool.d.h(mutableLiveData, mediatorLiveData);
        in.swiggy.android.utils.toolargetool.d.h(w4().f43198c.f42984g, mediatorLiveData);
        in.swiggy.android.utils.toolargetool.d.h(this.f50974m.f42218m, mediatorLiveData);
        in.swiggy.android.utils.toolargetool.d.h(q4().w, mediatorLiveData);
        ObservableField observableField = this.J;
        in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
        if (iVar != null) {
            in.swiggy.android.utils.toolargetool.d.h(iVar.B, mediatorLiveData);
        }
        boolean z = false;
        z = false;
        this.v3.f(0);
        this.w3.f(64);
        Bundle bundle = this.f57508a;
        Boolean boolValueOf = bundle != null ? Boolean.valueOf(bundle.containsKey("launch_call_completed")) : null;
        Boolean bool = Boolean.TRUE;
        int i2 = 1;
        if (Intrinsics.e(boolValueOf, bool)) {
            Bundle bundle2 = this.f57508a;
            if (Intrinsics.e(bundle2 != null ? Boolean.valueOf(bundle2.getBoolean("launch_call_completed")) : null, bool)) {
                mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.z1.f57436a));
            }
        } else {
            this.I3 = true;
        }
        Bundle bundle3 = this.f57508a;
        String str = "";
        if (bundle3 != null && (string = bundle3.getString("launchReferrer", "")) != null) {
            str = string;
        }
        this.F = str;
        Bundle bundle4 = this.f57508a;
        String string2 = bundle4 != null ? bundle4.getString("deeplink") : null;
        in.swiggy.android.mndutils.m mVar = w4().f43204i;
        mVar.getClass();
        if (string2 == null) {
            th = null;
        } else {
            try {
                th = null;
                try {
                    if (kotlin.text.x.x(string2, "swiggy://", false)) {
                        strT = kotlin.text.x.t(string2, "swiggy://", "https://www.swiggy.com/", false);
                    } else if (kotlin.text.x.x(string2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                        strT = kotlin.text.x.t(string2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                    } else if (kotlin.text.x.x(string2, "toing://", false)) {
                        strT = kotlin.text.x.t(string2, "toing://", "https://www.swiggy.com/", false);
                    } else {
                        strT = kotlin.text.x.x(string2, "instamart://", false) ? kotlin.text.x.t(string2, "instamart://", "https://www.swiggy.com/", false) : string2;
                    }
                    HttpUrl httpUrl = HttpUrl.INSTANCE.parse(StringsKt.u0(strT).toString());
                    if (kotlin.text.x.x(string2, "swiggy://", false) || kotlin.text.x.x(string2, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(string2, "instamart://", false) || kotlin.text.x.x(string2, "swiggydiners://", false) || kotlin.text.x.x(string2, "toing://", false)) {
                        try {
                            int length = string2.length();
                            int iQ = StringsKt.Q(string2, ':', 0, 6);
                            int i3 = iQ + 2;
                            if (length > i3 && string2.charAt(iQ + 1) == '/' && string2.charAt(i3) == '/') {
                                int i4 = iQ + 3;
                                int i5 = i4;
                                while (i5 < length) {
                                    char cCharAt = string2.charAt(i5);
                                    if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                                        break;
                                    } else {
                                        i5++;
                                    }
                                }
                                string2.substring(i4, i5);
                            }
                        } catch (Exception unused) {
                        }
                    } else if (httpUrl != null) {
                        httpUrl.getHost();
                    }
                    if (httpUrl != null) {
                        httpUrl.query();
                    }
                    if (httpUrl == null || (listPathSegments = httpUrl.pathSegments()) == null) {
                        kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                    } else {
                        new ArrayList(listPathSegments);
                    }
                    if (httpUrl != null) {
                        httpUrl.encodedPath();
                    }
                    mVar.b = httpUrl != null ? httpUrl.queryParameter("mode") : null;
                } catch (Exception e2) {
                    e = e2;
                    if (in.swiggy.android.mndutils.m.class.isAnonymousClass()) {
                        name = in.swiggy.android.mndutils.m.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = in.swiggy.android.mndutils.m.class.getSimpleName();
                        if (name.length() > 23) {
                            name = name.substring(0, 23);
                        }
                    }
                    in.swiggy.android.commons.utils.w.l(name, e);
                }
            } catch (Exception e3) {
                e = e3;
                th = null;
            }
        }
        w4().b.b(string2);
        w4().b.a(string2);
        if (w4().b.f23836a) {
            y6(this, RequestMode.REQUEST_MODE_LOCATION_UPDATE.INSTANCE);
            w4().b.f23836a = false;
        }
        in.swiggy.android.discovery.utils.k kVar = this.i3;
        if (kVar == null) {
            Intrinsics.l("hideOverlayV2Utils");
            throw th;
        }
        this.V4.f(kVar.a());
        dagger.b bVar = this.D2;
        if (bVar == null) {
            Intrinsics.l("paginationDelegateMembersInjector");
            throw th;
        }
        bVar.injectMembers(w4().f43197a);
        dagger.b bVar2 = this.E2;
        if (bVar2 == null) {
            Intrinsics.l("errorLoggerMembersInjector");
            throw th;
        }
        bVar2.injectMembers(this.H5);
        dagger.b bVar3 = this.N2;
        if (bVar3 == null) {
            Intrinsics.l("discoverySearchVmMembersInjector");
            throw th;
        }
        bVar3.injectMembers(z4());
        in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
        if (iVar2 != null) {
            iVar2.k();
        }
        boolean z2 = this.Y4;
        Lazy lazy = this.Z3;
        in.swiggy.android.viewmodelfactoryutils.error.e lVar = z2 ? new in.swiggy.android.viewmodelfactoryutils.error.l((in.swiggy.android.viewmodelfactoryutils.f) lazy.getF87262a(), new b(this, 6), new FoodDiscoveryFragmentViewModel$baseInit$2(0, this, y.class, "forceRefreshFromRetry", "forceRefreshFromRetry()V", 0), this.E) : new in.swiggy.android.viewmodelfactoryutils.error.e((in.swiggy.android.viewmodelfactoryutils.f) lazy.getF87262a(), new b(this, 7), new FoodDiscoveryFragmentViewModel$baseInit$4(0, this, y.class, "forceRefreshFromRetry", "forceRefreshFromRetry()V", 0), this.E);
        this.a4 = lVar;
        dagger.b bVar4 = this.F2;
        if (bVar4 == null) {
            Intrinsics.l("errorVmFactoryMembersInjector");
            throw th;
        }
        bVar4.injectMembers(lVar);
        dagger.a aVar2 = this.U2;
        if (aVar2 == null) {
            Intrinsics.l("dynamicBottomBarHelper");
            throw th;
        }
        boolean zE = ((in.swiggy.android.apputils.bottombar.d) aVar2.get()).e();
        this.o6 = !zE;
        in.swiggy.android.splashcommon.b bVar5 = this.s;
        this.y5.f((zE || bVar5.f64512d) ? false : true);
        in.swiggy.android.repositories.interfaces.b bVar6 = this.H2;
        if (bVar6 == null) {
            Intrinsics.l("xpExperimentContext");
            throw th;
        }
        androidx.transition.o.w(bVar6);
        in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar3 = this.p2;
        if (aVar3 == null) {
            Intrinsics.l("locationEventManager");
            throw th;
        }
        in.swiggy.koordinates.compass.analytics.l lVarG = in.swiggy.android.widget.instamart.grid.di.a.g(this.f50968g);
        String str2 = ((in.swiggy.koordinates.compass.impl.c) this.f50967f).f85008d;
        lVarG.f84842i = str2;
        lVarG.f84841h = str2;
        ((in.swiggy.android.swiggylocation.utils.eventmanager.c) aVar3).f64820a = lVarG;
        k4().a();
        in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar4 = this.p2;
        if (aVar4 == null) {
            Intrinsics.l("locationEventManager");
            throw th;
        }
        in.swiggy.android.analytics.interfaces.a aVarQ4 = Q4();
        dagger.a aVar5 = this.j3;
        if (aVar5 == null) {
            Intrinsics.l("addressDefaulting");
            throw th;
        }
        in.swiggy.android.apputils.n.f("food-page", aVar4, aVarQ4, aVar5.get() instanceof in.swiggy.koordinates.addressDefaulting.impl.d);
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(in.swiggy.android.discovery.viewmodels.e.class);
        WidgetVariant widgetVariant = WidgetVariant.VARIANT_FOOD;
        HashMap map = this.E5;
        map.put(fVarA, widgetVariant);
        kotlin.jvm.internal.f fVarA2 = kotlin.jvm.internal.q.a(FilterUiType.class);
        if (R5()) {
            widgetVariant = WidgetVariant.VARIANT_NEW_FILTERS;
        }
        map.put(fVarA2, widgetVariant);
        map.put(kotlin.jvm.internal.q.a(RestaurantEntity.class), WidgetVariant.VARIANT_BIG_CARD);
        in.swiggy.android.discovery.viewmodels.i iVar3 = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
        int i6 = 17;
        io.reactivex.s sVar = this.i4;
        io.reactivex.android.schedulers.e eVar = this.h4;
        Object objL = (iVar3 == null || (aVar = iVar3.N) == null) ? th : aVar.p(sVar).i(eVar).l(new g(z ? 1 : 0, new d(this, 9)), new in.swiggy.android.docamerapaybill.fragments.a(new in.swiggy.android.feature.menuv2.viewmodel.c(17), 13));
        io.reactivex.processors.c cVar = ((in.swiggy.android.discovery.datamanager.c) Y4()).D;
        cVar.getClass();
        int i7 = 2;
        io.reactivex.disposables.b[] bVarArr = {objL, new io.reactivex.internal.operators.flowable.e0(cVar, 1).k(new g(i2, new d(this, 10)))};
        io.reactivex.disposables.a aVar6 = this.a3;
        aVar6.d(bVarArr);
        F5(new in.swiggy.android.discovery.pageskeleton.datamanager.c(((in.swiggy.android.discovery.datamanager.c) Y4()).j()));
        aVar6.d(((in.swiggy.android.repositories.saveablecontexts.f) R4()).O.p(sVar).i(eVar).k(new g(3, new d(this, i6))));
        this.f50973l.getClass();
        SharedPreferences sharedPreferences = this.f50965d;
        String string3 = sharedPreferences.getString("in_app_review_home_v2", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (string3 != null) {
            Boolean.parseBoolean(string3);
        }
        String string4 = sharedPreferences.getString("in_app_review_home_delay", "5");
        if (string4 != null) {
            Integer.parseInt(string4);
        }
        this.E = "food-page";
        in.swiggy.android.discovery.viewmodels.n nVarZ4 = z4();
        String str3 = this.E;
        nVarZ4.getClass();
        str3.getClass();
        nVarZ4.E = str3;
        in.swiggy.android.discovery.viewmodels.i iVar4 = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
        if (iVar4 != null) {
            iVar4.x(this.E);
        }
        in.swiggy.android.discovery.viewmodels.i iVar5 = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
        if (iVar5 != null) {
            iVar5.r();
        }
        z4().g4();
        dagger.a aVar7 = this.l2;
        if (aVar7 == null) {
            Intrinsics.l("viewModelFactory");
            throw th;
        }
        Object obj = aVar7.get();
        obj.getClass();
        in.swiggy.android.viewmodelfactoryutils.l lVar2 = (in.swiggy.android.viewmodelfactoryutils.l) obj;
        in.swiggy.android.commons.utils.contextservice.c cVarT4 = t4();
        m mVar2 = new m(this, 23);
        m mVar3 = new m(this, 24);
        ObservableArrayList observableArrayList = this.t3;
        observableArrayList.getClass();
        ObservableInt observableInt = this.m4;
        observableInt.getClass();
        e eVar2 = this.j4;
        eVar2.getClass();
        IFeatureFlags iFeatureFlags = this.f50971j;
        iFeatureFlags.getClass();
        this.a5 = new in.swiggy.android.discovery.renderer.a(observableArrayList, observableInt, lVar2, eVar2, cVarT4, mVar2, mVar3, null, null, iFeatureFlags, 384);
        in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a aVar8 = this.y2;
        if (aVar8 == null) {
            Intrinsics.l("locationRefreshUtils");
            throw th;
        }
        if (aVar8 == null) {
            Intrinsics.l("locationRefreshUtils");
            throw th;
        }
        System.currentTimeMillis();
        mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.a0()));
        g0.f30332e = true;
        g0.f30335h = this.o6;
        io.reactivex.processors.c cVar2 = this.Y2;
        if (cVar2 == null) {
            Intrinsics.l("hideRestoSubmitFeedback");
            throw th;
        }
        aVar6.b(cVar2.i(eVar).k(new g(i7, new d(this, 16))));
        T4().i(new FoodDiscoveryFragmentViewModel$init$5(0, this, y.class, "observeMatchState", "observeMatchState()V", 0));
        S4().u = !bVar5.f64514f;
        boolean zU = ((in.swiggy.android.discovery.datamanager.c) Y4()).u();
        if (bVar5.c() && !zU) {
            z = true;
        }
        this.K.f(Boolean.valueOf(z));
        this.B3.c(this.z3, new b(this, 14), new b(this, 15), new b(this, 16));
        in.swiggy.android.analytics.interfaces.a aVarQ5 = Q4();
        in.swiggy.android.blpathways.analytics.a aVar9 = this.Y;
        aVar9.getClass();
        aVar9.f30520a = aVarQ5;
    }

    @Override // in.swiggy.android.commonapp_kit.discovery.a
    public final String j() {
        return this.E;
    }

    public final void j4() {
        if (!((in.swiggy.android.discovery.datamanager.c) Y4()).y) {
            i4(ApiSource.Others, RequestMode.REQUEST_MODE_MANUAL_REFRESH.INSTANCE);
        } else {
            this.W.setValue(new in.swiggy.android.commons.utils.l(((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f50967f).f85010f.getValue()).f84864a));
        }
    }

    public final in.swiggy.android.feature.landing.viewmodel.m j5(String str) {
        in.swiggy.android.feature.landing.viewmodel.m mVar;
        boolean zE = Intrinsics.e(this.U5.b, Boolean.TRUE);
        in.swiggy.android.commons.utils.a aVar = this.r;
        in.swiggy.android.mvvm.services.k kVar = this.f50966e;
        if (zE) {
            in.swiggy.android.commons.utils.contextservice.c cVarT4 = t4();
            AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar).a();
            kVar.getClass();
            appTypeA.getClass();
            mVar = new in.swiggy.android.feature.landing.viewmodel.n(cVarT4, kVar, appTypeA);
        } else {
            mVar = new in.swiggy.android.feature.landing.viewmodel.m(t4(), kVar, ((in.swiggy.android.dependencyconfig.d) aVar).a());
        }
        in.swiggy.android.feature.landing.viewmodel.m mVar2 = mVar;
        in.swiggy.android.analytics.interfaces.a aVarQ4 = Q4();
        String str2 = this.E;
        boolean zIsEmpty = w4().f43203h.isEmpty();
        String strB = w4().f43198c.b();
        str2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("filter_state", zIsEmpty ? "0" : "1");
        linkedHashMap.put("filter_applied", strB);
        linkedHashMap.put("veg_mode_state", ((VegModeSelectType) in.swiggy.android.vegmode.e.b.f87960a.getValue()).name());
        linkedHashMap.putAll(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, str, null, 2));
        aVarQ4.a(aVarQ4.v(9999, str2, "impression-empty-rx-list-error", "-", linkedHashMap));
        mVar2.Y3(new in.swiggy.android.commonsui.model.c(0), kVar.getString(in.swiggy.android.food.f.empty_results_title), kVar.getString(in.swiggy.android.food.f.empty_results_description), null, null);
        return mVar2;
    }

    public final void j6() {
        c4();
        this.P3.f(false);
        D6();
        u5().d();
        A6();
        S4().d(true);
        in.swiggy.android.food.behaviour.b bVar = this.o;
        bVar.f50777f.f(0);
        bVar.f50783l.f(false);
        androidx.browser.customtabs.d dVar = bVar.f50781j;
        dVar.i();
        ((ObservableFloat) dVar.f899f).f(1.0f);
        this.u = 0;
        this.P4.f(8);
        G4().f(BusinessLine.Food);
        if (this.R4) {
            s6();
        } else {
            if (!k5().f62804e) {
                s6();
            }
            k5().f62801a.onNext(new in.swiggy.android.repositories.listing.a(new in.swiggy.android.tejas.commons.error.r(3, null, null)));
        }
        this.a2 = true;
    }

    public final in.swiggy.android.utils.locationdefaulting.a k4() {
        in.swiggy.android.utils.locationdefaulting.a aVar = this.h3;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("addressReDefaultingUtil");
        throw null;
    }

    public final in.swiggy.android.repositories.listing.d k5() {
        in.swiggy.android.repositories.listing.d dVar = this.D4;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("sortFilterContext");
        throw null;
    }

    public final void k6(in.swiggy.koordinates.core.e eVar) {
        this.X3 = eVar;
        if (((in.swiggy.android.repositories.saveablecontexts.f) R4()).v()) {
            ((in.swiggy.android.repositories.saveablecontexts.f) R4()).e0();
        } else {
            this.f50965d.edit().putBoolean("IM_SHOULD_NOT_MAKE_API_CALL", false).apply();
        }
        in.swiggy.android.repositories.saveablecontexts.d dVar = this.B2;
        if (dVar == null) {
            Intrinsics.l("mRestaurantsContext");
            throw null;
        }
        in.swiggy.koordinates.core.e eVar2 = this.X3;
        in.swiggy.koordinates.compass.core.b bVar = this.f50967f;
        bVar.getClass();
        q0 q0Var = ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f;
        in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).b;
        dVar.f62835d.onNext(eVar2);
        ICartOperationsService iCartOperationsService = this.k2;
        if (iCartOperationsService == null) {
            Intrinsics.l("cartOperationsService");
            throw null;
        }
        in.swiggy.koordinates.compass.core.dataModels.q qVar2 = ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).b;
        iCartOperationsService.clearStaleFoodCartDeliveryAddress(qVar2 instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar2).f84868a : null);
        if (this.f4 || !this.z4) {
            this.g4 = true;
        } else {
            boolean z = this.I3;
            ObservableField observableField = this.J;
            if (z) {
                this.J3 = true;
                this.I3 = false;
            } else {
                b4();
                this.V3.f(true);
                n5().n(l5());
                in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
                if (iVar != null) {
                    iVar.A0 = false;
                }
                y6(this, RequestMode.REQUEST_MODE_LOCATION_UPDATE.INSTANCE);
                if (!this.B4) {
                    boolean z2 = this.M4;
                    Object obj = observableField.b;
                    if (z2) {
                        in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) obj;
                        if (iVar2 != null) {
                            W4();
                            iVar2.A();
                        }
                    } else {
                        in.swiggy.android.discovery.viewmodels.i iVar3 = (in.swiggy.android.discovery.viewmodels.i) obj;
                        if (iVar3 != null) {
                            W4();
                            iVar3.d();
                        }
                    }
                }
            }
        }
        this.u5.g();
        n4().f41645c.f317a = false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0022  */
    @Override // in.swiggy.android.listingkit.handlers.c
    public final void l0(boolean z) {
        String str;
        if (z) {
            Object objFirstOrNull = CollectionsKt.firstOrNull(this.t3);
            in.swiggy.android.clusterwidget.k kVar = objFirstOrNull instanceof in.swiggy.android.clusterwidget.k ? (in.swiggy.android.clusterwidget.k) objFirstOrNull : null;
            if (kVar == null) {
                str = "";
            } else {
                if (!kVar.h1()) {
                    kVar = null;
                }
                if (kVar == null || (str = kVar.x1) == null) {
                    str = "";
                }
            }
            S4().a(str);
        }
        S4().i();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new FoodDiscoveryFragmentViewModel$updateMastheadTheme$1(this, null), 3);
    }

    public final in.swiggy.android.food.pmm.l l4() {
        return (in.swiggy.android.food.pmm.l) this.c1.getF87262a();
    }

    public final String l5() {
        Boolean bool = (Boolean) this.U5.b;
        if (bool != null ? bool.booleanValue() : false) {
            return F4();
        }
        return this.f50974m.c() ? (String) this.p5.getF87262a() : (String) this.q5.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00d7  */
    public final void l6(boolean z) {
        boolean z2;
        in.swiggy.android.discovery.viewmodels.i iVar;
        Nudge nudgeC;
        in.swiggy.android.discovery.viewmodels.i iVar2;
        String str;
        MovieBeamLoginContextManager$State movieBeamLoginContextManager$State = in.swiggy.android.moviebeam.context.b.f57473a;
        MovieBeamLoginContextManager$State movieBeamLoginContextManager$State2 = MovieBeamLoginContextManager$State.IDLE;
        if (movieBeamLoginContextManager$State == movieBeamLoginContextManager$State2 && in.swiggy.android.moviebeam.context.b.c() && !((in.swiggy.android.repositories.saveablecontexts.f) R4()).T() && in.swiggy.android.moviebeam.context.b.f57473a == MovieBeamLoginContextManager$State.LOGIN_PENDING) {
            in.swiggy.android.moviebeam.context.b.l(movieBeamLoginContextManager$State2);
        }
        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.INSTANCE.getClass();
        in.swiggy.koordinates.core.e eVarC = in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.c();
        int i2 = 1;
        if (!this.y6 && H5()) {
            this.y6 = true;
            in.swiggy.koordinates.core.e eVar = in.swiggy.android.apputils.discovery.a.f30320d;
            if (eVar == null) {
                eVar = new in.swiggy.koordinates.core.e(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            }
            k6(eVar);
        } else if (!((Boolean) this.z6.getF87262a()).booleanValue() ? !(!in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.d() || eVarC == null) : !(!in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.d() && eVarC == null)) {
            if (eVarC != null) {
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.h(true);
                k6(eVarC);
            }
        }
        in.swiggy.android.analytics.gtm.b.d(this.E);
        in.swiggy.android.widget.restaurant.commons.services.i iVar3 = this.X2;
        if (iVar3 == null) {
            Intrinsics.l("saveRestaurantService");
            throw null;
        }
        iVar3.c();
        boolean z3 = this.e6;
        in.swiggy.koordinates.compass.core.b bVar = this.f50967f;
        ObservableField observableField = this.J;
        if (!z3 || this.D5) {
            in.swiggy.android.compass.defaulting.d dVar = this.f50968g;
            V3(dVar.f33063g);
            if (this.G5) {
                if (!((in.swiggy.android.commons.utils.contextservice.b) t4()).J() || Y5() || com.facebook.appevents.codeless.i.f15996a) {
                    this.D5 = true;
                } else {
                    this.D = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a;
                    in.swiggy.koordinates.addressDefaulting.models.i iVar4 = dVar.f33063g;
                    if (iVar4 != null) {
                        if (iVar4 instanceof in.swiggy.koordinates.addressDefaulting.models.c) {
                            LinkedList linkedListE = ((in.swiggy.android.repositories.saveablecontexts.f) R4()).E();
                            linkedListE.getClass();
                            if (linkedListE.isEmpty()) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                        } else {
                            z2 = false;
                        }
                        boolean z4 = iVar4 instanceof in.swiggy.koordinates.addressDefaulting.models.f;
                        if ((z4 || (iVar4 instanceof in.swiggy.koordinates.addressDefaulting.models.d) || (iVar4 instanceof in.swiggy.koordinates.addressDefaulting.models.e) || z2) && !dVar.f33062f) {
                            if (!((Boolean) this.m6.getF87262a()).booleanValue() || z4) {
                                U6(iVar4);
                            } else {
                                V3(dVar.f33063g);
                                if (!this.f4) {
                                    V3(iVar4);
                                    if (W4().e()) {
                                        in.swiggy.android.overlay.handler.b bVarW4 = W4();
                                        in.swiggy.android.overlay.handler.b bVarW5 = W4();
                                        OverlayType overlayType = OverlayType.LOCATION_HALF_CARD_V4;
                                        int iC = bVarW5.c(overlayType);
                                        W4();
                                        bVarW4.a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(iC, kotlin.collections.z.c(1), overlayType, (Function0) new h(this, iVar4, 2), (Function0) new s(this, 9), false, (String) null, 224)), false);
                                    } else {
                                        T6(iVar4, this.r6);
                                    }
                                }
                            }
                        }
                    }
                    in.swiggy.android.discovery.viewmodels.i iVar5 = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
                    C5(iVar4, iVar5 != null ? iVar5.c() : null);
                    this.D5 = false;
                }
            }
        }
        in.swiggy.android.splashcommon.b bVar2 = this.s;
        if (!bVar2.f64514f && (str = this.C4) != null) {
            in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).b;
            if ((qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l) && Intrinsics.e(((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a, str)) {
                this.C4 = null;
                in.swiggy.android.discovery.viewmodels.i iVar6 = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
                if (iVar6 != null) {
                    W4();
                    iVar6.A();
                }
            }
        }
        if (this.G5 && !this.B4 && !this.A4 && (iVar = (in.swiggy.android.discovery.viewmodels.i) observableField.b) != null && (nudgeC = iVar.c()) != null && (iVar2 = (in.swiggy.android.discovery.viewmodels.i) observableField.b) != null) {
            W4();
            androidx.transition.h.I(iVar2, nudgeC);
        }
        S4().i();
        b6();
        this.f4 = false;
        if (this.y6 || in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.e() || (!this.g4 && !this.J3)) {
            E5();
        } else {
            b4();
            y6(this, RequestMode.REQUEST_MODE_LOCATION_UPDATE.INSTANCE);
        }
        this.J5.f(false);
        this.T1.setValue(new in.swiggy.android.commons.utils.l(new m0(new c(this, bVar2.f64514f, i2))));
        this.g4 = false;
        io.reactivex.processors.b bVar3 = this.v2;
        if (bVar3 == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar3.onNext(Boolean.TRUE);
        ((in.swiggy.android.commons.utils.contextservice.b) t4()).M(y.class, this.f50966e.getString(in.swiggy.android.food.f.announce_home_page_content_description));
        if (this.G5) {
            Q4().p(Q4().t("food-page", "-", "-", 9999));
        }
        this.u5.n();
        S4().j();
        in.swiggy.android.discovery.timetracker.a aVar = this.h2;
        if (aVar == null) {
            Intrinsics.l("pageTimeTracker");
            throw null;
        }
        aVar.a(this.E);
        v4().f();
        T4().k();
    }

    public final in.swiggy.android.discovery.backToTop.b m4() {
        in.swiggy.android.discovery.backToTop.b bVar = this.Q2;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("backToTopMarginManager");
        throw null;
    }

    public final ObservableInt m5() {
        in.swiggy.android.food.utils.m mVarO5 = o5();
        ObservableBoolean observableBoolean = n5().q;
        ObservableBoolean observableBoolean2 = q4().e().w;
        mVarO5.getClass();
        observableBoolean.getClass();
        observableBoolean2.getClass();
        if (!mVarO5.t) {
            in.swiggy.android.composer.common.m mVar = new in.swiggy.android.composer.common.m(9, observableBoolean2, mVarO5);
            observableBoolean.z(mVar);
            mVarO5.f51115l.z(mVar);
            observableBoolean2.z(mVar);
            mVarO5.u = mVar;
            mVarO5.v = observableBoolean;
            mVarO5.w = observableBoolean2;
            mVarO5.t = true;
            mVarO5.l();
        }
        return o5().f51116m;
    }

    public final void m6(String str) {
        String strT;
        List<String> listPathSegments;
        if (kotlin.text.x.x(str, "swiggy://", false)) {
            strT = kotlin.text.x.t(str, "swiggy://", "https://www.swiggy.com/", false);
        } else if (kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = kotlin.text.x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (kotlin.text.x.x(str, "toing://", false)) {
            strT = kotlin.text.x.t(str, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT = kotlin.text.x.x(str, "instamart://", false) ? kotlin.text.x.t(str, "instamart://", "https://www.swiggy.com/", false) : str;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        if (kotlin.text.x.x(str, "swiggy://", false) || kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(str, "instamart://", false) || kotlin.text.x.x(str, "swiggydiners://", false) || kotlin.text.x.x(str, "toing://", false)) {
            try {
                int length = str.length();
                int iQ = StringsKt.Q(str, ':', 0, 6);
                int i2 = iQ + 2;
                if (length > i2 && str.charAt(iQ + 1) == '/' && str.charAt(i2) == '/') {
                    int i3 = iQ + 3;
                    int i4 = i3;
                    while (i4 < length) {
                        char cCharAt = str.charAt(i4);
                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    str.substring(i3, i4);
                }
            } catch (Exception unused) {
            }
        } else if (httpUrlV != null) {
            httpUrlV.getHost();
        }
        if (httpUrlV != null) {
            httpUrlV.query();
        }
        if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
            kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
        } else {
            new ArrayList(listPathSegments);
        }
        if (httpUrlV != null) {
            httpUrlV.encodedPath();
        }
        String strQueryParameter = httpUrlV != null ? httpUrlV.queryParameter("mode") : null;
        if (strQueryParameter != null && !Intrinsics.e((String) w4().f43204i.b, strQueryParameter)) {
            w4().f43204i.b = strQueryParameter;
            y6(this, RequestMode.REQUEST_MODE_LOCATION_UPDATE.INSTANCE);
        }
        w4().b.b(str);
        w4().b.a(str);
        if (w4().b.f23836a) {
            y6(this, RequestMode.REQUEST_MODE_MANUAL_REFRESH.INSTANCE);
            w4().b.f23836a = false;
        }
    }

    public final in.swiggy.android.discovery.backToTop.c n4() {
        in.swiggy.android.discovery.backToTop.c cVar = this.b6;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("backToTopUseCase");
        throw null;
    }

    public final i0 n5() {
        return (i0) this.n5.getF87262a();
    }

    public final void n6(int i2, int i3) {
        if (i2 != this.p1) {
            return;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        this.y1 = i3;
        this.u = Integer.valueOf(i3);
        Y6(this.y1);
        in.swiggy.android.clusterwidget.masthead.i iVarS4 = S4();
        int i4 = this.y1;
        iVarS4.getClass();
        if (i4 < 0) {
            i4 = 0;
        }
        iVarS4.H = -i4;
        if (iVarS4.y.b) {
            iVarS4.P = true;
            in.swiggy.android.clusterwidget.masthead.d dVar = iVarS4.f().f31242k;
            if (dVar != null) {
                dVar.f31246d = true;
            }
            iVarS4.i();
        }
        if (this.x1) {
            int i5 = this.y1;
            if (i5 < 0) {
                i5 = 0;
            }
            d dVar2 = new d(this, 13);
            f0 f0Var = this.f50974m;
            f0Var.i(i5, 0, dVar2);
            q4().e().d4(q4().e().a4());
            h4();
            if (f0Var.c()) {
                f0Var.b(f0Var.n.b);
            }
        }
    }

    public final in.swiggy.android.clusterwidget.masthead.d o4() {
        in.swiggy.android.clusterwidget.masthead.d dVar = this.l3;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("blPathwaysDataProvider");
        throw null;
    }

    public final in.swiggy.android.food.utils.m o5() {
        return (in.swiggy.android.food.utils.m) this.m5.getF87262a();
    }

    public final void o6(int i2, int i3) {
        if (i2 != this.p1) {
            return;
        }
        if (i3 < 0) {
            i3 = 0;
        }
        this.y1 = i3;
        this.u = Integer.valueOf(i3);
        f0 f0Var = this.f50974m;
        int i4 = f0Var.o.b;
        if (i4 < 0) {
            i4 = 0;
        }
        if (i4 < 0) {
            i4 = 0;
        }
        f0Var.i(i4, 0, new d(this, 13));
        q4().e().d4(q4().e().a4());
        f0Var.p = Integer.valueOf(f0Var.o.b);
        f0Var.u = true;
        this.o.f50776e = true;
        Y6(this.y1);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new FoodDiscoveryFragmentViewModel$onPathwaysStickyAnimationSettled$$inlined$launch$1(this, null), 2);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        V4().g(null);
        V4().f(null);
        ArrayList arrayList = new ArrayList();
        ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList = this.t3;
        for (Object obj : observableArrayList) {
            if (obj instanceof in.swiggy.android.discovery.viewmodels.e) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.discovery.viewmodels.e) it.next()).r2 = null;
        }
        for (in.swiggy.android.mvvm.base.a aVar : observableArrayList) {
            in.swiggy.android.mxn.grid.viewmodels.remotelottie.h hVar = aVar instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.h ? (in.swiggy.android.mxn.grid.viewmodels.remotelottie.h) aVar : null;
            if (hVar != null) {
                hVar.r0();
            }
        }
        io.reactivex.internal.disposables.a aVar2 = this.c3;
        if (aVar2 == null) {
            Intrinsics.l("disposableContainer");
            throw null;
        }
        io.reactivex.disposables.a aVar3 = aVar2 instanceof io.reactivex.disposables.a ? (io.reactivex.disposables.a) aVar2 : null;
        if (aVar3 != null) {
            aVar3.dispose();
        }
        ValueAnimator valueAnimator = this.A1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.A1 = null;
        Z3();
        z1 z1Var = this.B3;
        z1Var.getClass();
        ObservableBoolean observableBoolean = this.z3;
        observableBoolean.getClass();
        in.swiggy.android.commonapp.search.compose.result.g0 g0Var = z1Var.f43049a;
        if (g0Var != null) {
            observableBoolean.y3(g0Var);
        }
        z1Var.f43049a = null;
        in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) this.J.b;
        if (iVar != null) {
            iVar.e();
        }
        in.swiggy.android.smart_filters.j jVarI5 = i5();
        if (jVarI5 != null) {
            u1 u1Var = jVarI5.f64469f;
            if (u1Var != null) {
                u1Var.e(null);
            }
            jVarI5.f64469f = null;
            jVarI5.i();
        }
        dagger.a aVar4 = this.H4;
        if (aVar4 != null) {
            if (aVar4 == null) {
                Intrinsics.l("smartFilterAnalyticsManager");
                throw null;
            }
            in.swiggy.android.smart_filters.g gVar = (in.swiggy.android.smart_filters.g) aVar4.get();
            gVar.b = "";
            gVar.f64449e = null;
            gVar.f64450f = null;
            gVar.f64451g = "";
            gVar.f64448d = "explore";
        }
        if (this.I4 != null) {
            ((in.swiggy.android.smart_filters.f) h5().get()).a();
        }
        Lazy lazy = this.m5;
        if (lazy.isInitialized()) {
            in.swiggy.android.food.utils.m mVar = (in.swiggy.android.food.utils.m) lazy.getF87262a();
            in.swiggy.android.composer.common.m mVar2 = mVar.u;
            if (mVar2 != null) {
                ObservableBoolean observableBoolean2 = mVar.v;
                if (observableBoolean2 != null) {
                    observableBoolean2.y3(mVar2);
                }
                mVar.f51115l.y3(mVar2);
                ObservableBoolean observableBoolean3 = mVar.w;
                if (observableBoolean3 != null) {
                    observableBoolean3.y3(mVar2);
                }
            }
            mVar.u = null;
            mVar.v = null;
            mVar.w = null;
            mVar.t = false;
        }
        super.onCleared();
        this.X3 = null;
        this.a3.dispose();
        in.swiggy.android.discovery.permissions.pushnotification.c.f42287i = false;
        this.g2 = null;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        u1 u1Var = this.c4;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.c4 = null;
        this.Y3 = false;
        this.a3.e();
        u1 u1Var2 = this.K3;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.K3 = null;
        if (this.X5.isInitialized()) {
            ((v1) this.X5.getF87262a()).b = null;
        }
        this.t2 = null;
        in.swiggy.android.landingkit.b bVar = this.u2;
        if (bVar == null) {
            Intrinsics.l("landingCallbacksObservable");
            throw null;
        }
        bVar.w();
        this.X3 = null;
        io.reactivex.subjects.b bVar2 = in.swiggy.android.mxn.utils.g.f60107a;
        in.swiggy.android.mxn.utils.g.d(this.t3);
        this.u5.l();
        x0 x0Var = (x0) this.G.getF87262a();
        ObservableArrayList observableArrayList = this.t3;
        x0Var.getClass();
        x0.b(observableArrayList);
        z4().Y3().a();
        v4().e(null);
        com.google.android.gms.dynamite.f.f20941g = null;
        com.google.android.gms.dynamite.f.f20943i = false;
    }

    public final in.swiggy.android.blpathways.b p4() {
        in.swiggy.android.blpathways.b bVar = this.R;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("blPathwaysLastTabInteractor");
        throw null;
    }

    public final ObservableField p5() {
        return this.V5;
    }

    public final void p6() {
        if (this.f6) {
            W6();
        }
    }

    public final in.swiggy.android.blpathways.e q4() {
        return (in.swiggy.android.blpathways.e) this.A0.getF87262a();
    }

    public final z1 q5() {
        return this.B3;
    }

    public final void q6() {
        S4().u = true;
        if (S4().v.length() > 0) {
            S4().a(S4().v);
        }
        this.W1.setValue(Boolean.TRUE);
        in.swiggy.koordinates.addressDefaulting.models.i iVar = this.f50968g.f33063g;
        in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) this.J.b;
        C5(iVar, iVar2 != null ? iVar2.c() : null);
        W6();
    }

    @Override // in.swiggy.android.facets.a
    public final void r(List list, View view, HashMap map, boolean z) {
        list.getClass();
        view.getClass();
        map.getClass();
        String str = this.E;
        w4();
        str.getClass();
        this.S.setValue(new in.swiggy.android.commons.utils.l(new e4(list, view, map, new AnalyticsData(str, null, "null~".concat(str), "impression-image-card-item", "click-image-card-item", null, null, null, 98, null), new FoodDiscoveryFragmentViewModel$onSortFilterClicked$1(2, this, y.class, "onSortItemClicked", "onSortItemClicked(Lin/swiggy/android/tejas/feature/listing/facets/model/SortItem;Ljava/util/HashMap;)V", 0))));
    }

    public final MutableLiveData r4() {
        return this.V;
    }

    public final boolean r5() {
        return this.z;
    }

    public final void r6(in.swiggy.android.tejas.commons.error.s sVar) {
        in.swiggy.android.tejas.commons.error.s sVar2;
        if (L4()) {
            this.V3.f(true);
            j6();
            in.swiggy.android.viewmodelfactoryutils.error.e eVar = this.a4;
            if (eVar != null) {
                in.swiggy.android.logging.error.a aVar = new in.swiggy.android.logging.error.a(this.E, this.F);
                Boolean bool = (Boolean) this.U5.b;
                sVar2 = sVar;
                in.swiggy.android.viewmodelfactoryutils.error.e.f(eVar, sVar2, aVar, null, bool != null ? bool.booleanValue() : false, 4);
            } else {
                sVar2 = sVar;
            }
        } else {
            sVar2 = sVar;
            w4().f43197a.c();
        }
        this.H5.b(!L4(), sVar2, p0.c());
    }

    public final void s4() {
        if (this.O != null) {
            return;
        }
        Intrinsics.l("buildConfigDataPRovider");
        throw null;
    }

    public final m s5() {
        return this.r6;
    }

    public final void s6() {
        if (this.x1) {
            h4();
        }
        ObservableBoolean observableBoolean = this.V3;
        observableBoolean.f(true);
        observableBoolean.b();
        this.N3.f(false);
        this.U3.f(true);
        this.O3.f(false);
        this.P3.f(true);
        this.S3.f(false);
    }

    @Override // in.swiggy.android.mndutils.explicitSignals.helpers.a
    public final void t3(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar) {
        this.S.setValue(new in.swiggy.android.commons.utils.l(new c4(gVar)));
    }

    public final in.swiggy.android.commons.utils.contextservice.c t4() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.i2;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.food.behaviour.b t5() {
        return this.o;
    }

    public final void t6() {
        z4().d4();
    }

    public final in.swiggy.android.discovery.contextualtrigger.triggers.d u4() {
        in.swiggy.android.discovery.contextualtrigger.triggers.d dVar = this.P2;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("contextualTriggerMarginManager");
        throw null;
    }

    public final in.swiggy.android.pageconfigs.d u5() {
        return (in.swiggy.android.pageconfigs.d) this.W5.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:167:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:181:0x0426  */
    /* JADX WARN: Code duplicated, block: B:218:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v49, types: [in.swiggy.android.food.pageviewmodels.u] */
    public final Object u6(in.swiggy.android.tejas.f fVar, in.swiggy.koordinates.core.e eVar, ApiSource apiSource, RequestMode requestMode, ContinuationImpl continuationImpl) throws Throwable {
        FoodDiscoveryFragmentViewModel$parseResponse$1 foodDiscoveryFragmentViewModel$parseResponse$1;
        in.swiggy.android.tejas.feature.listing.l lVar;
        Throwable th;
        int i2;
        boolean z;
        boolean z2;
        in.swiggy.koordinates.core.e eVar2;
        in.swiggy.android.tejas.feature.listing.l lVar2;
        boolean z3;
        in.swiggy.android.tejas.f fVar2;
        RequestMode requestMode2;
        in.swiggy.android.tejas.feature.listing.l lVar3;
        in.swiggy.android.tejas.feature.listing.pagination.model.a aVarD;
        Object next;
        Object next2;
        String strName;
        boolean z4;
        Object next3;
        in.swiggy.android.tejas.feature.blpathways.model.c cVar;
        boolean z5;
        in.swiggy.android.tejas.feature.blpathways.model.b bVarA;
        List listB;
        Object next4;
        if (continuationImpl instanceof FoodDiscoveryFragmentViewModel$parseResponse$1) {
            foodDiscoveryFragmentViewModel$parseResponse$1 = (FoodDiscoveryFragmentViewModel$parseResponse$1) continuationImpl;
            int i3 = foodDiscoveryFragmentViewModel$parseResponse$1.f50892g;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                foodDiscoveryFragmentViewModel$parseResponse$1.f50892g = i3 - Integer.MIN_VALUE;
            } else {
                foodDiscoveryFragmentViewModel$parseResponse$1 = new FoodDiscoveryFragmentViewModel$parseResponse$1(this, continuationImpl);
            }
        } else {
            foodDiscoveryFragmentViewModel$parseResponse$1 = new FoodDiscoveryFragmentViewModel$parseResponse$1(this, continuationImpl);
        }
        FoodDiscoveryFragmentViewModel$parseResponse$1 foodDiscoveryFragmentViewModel$parseResponse$2 = foodDiscoveryFragmentViewModel$parseResponse$1;
        Object obj = foodDiscoveryFragmentViewModel$parseResponse$2.f50890e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = foodDiscoveryFragmentViewModel$parseResponse$2.f50892g;
        if (i4 == 0) {
            kotlin.l.b(obj);
            String str = w4().f43197a.f61615l;
            boolean z6 = str == null || StringsKt.T(str);
            this.I.f(this.f50974m.c());
            this.K.f(Boolean.valueOf(!this.f50974m.c() && this.s.c()));
            if (fVar instanceof in.swiggy.android.tejas.h) {
                in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
                in.swiggy.android.tejas.feature.listing.l lVar4 = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
                in.swiggy.android.tejas.feature.home.model.m mVarG = lVar4.g();
                if (com.facebook.appevents.j.C(mVarG != null ? Boolean.valueOf(mVarG.f()) : null) && lVar4.i().isEmpty() && L4()) {
                    in.swiggy.android.blpathways.e eVarQ4 = q4();
                    eVarQ4.getClass();
                    if (((in.swiggy.android.discovery.datamanager.c) eVarQ4.o).t()) {
                        ListingCardEntity listingCardEntityB = lVar4.b();
                        th = null;
                        in.swiggy.android.tejas.feature.blpathways.model.a aVar = listingCardEntityB instanceof in.swiggy.android.tejas.feature.blpathways.model.a ? (in.swiggy.android.tejas.feature.blpathways.model.a) listingCardEntityB : null;
                        if (aVar == null || (bVarA = aVar.a()) == null || (listB = bVarA.b()) == null) {
                            z4 = z6;
                        } else {
                            Iterator it = listB.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z4 = z6;
                                    next4 = null;
                                    break;
                                }
                                next4 = it.next();
                                z4 = z6;
                                if (kotlin.text.x.q(((in.swiggy.android.tejas.feature.blpathways.model.c) next4).i(), lVar4.a(), true)) {
                                    break;
                                }
                                z6 = z4;
                            }
                            in.swiggy.android.tejas.feature.blpathways.model.c cVar2 = (in.swiggy.android.tejas.feature.blpathways.model.c) next4;
                            if (cVar2 == null || (strC = cVar2.c()) == null) {
                            }
                            strC.getClass();
                            z5 = !com.facebook.appevents.cloudbridge.c.C(strC);
                        }
                        ObservableArrayList observableArrayList = eVarQ4.e().v;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : observableArrayList) {
                            if (obj2 instanceof in.swiggy.android.blpathways.viewmodel.c) {
                                arrayList.add(obj2);
                            }
                        }
                        Iterator it2 = arrayList.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it2.next();
                        } while (!kotlin.text.x.q(((in.swiggy.android.blpathways.viewmodel.c) next3).f30751l.i(), lVar4.a(), true));
                        in.swiggy.android.blpathways.viewmodel.c cVar3 = (in.swiggy.android.blpathways.viewmodel.c) next3;
                        String strC = (cVar3 == null || (cVar = cVar3.f30751l) == null) ? "" : cVar.c();
                        strC.getClass();
                        z5 = !com.facebook.appevents.cloudbridge.c.C(strC);
                    } else {
                        z4 = z6;
                        th = null;
                        z5 = false;
                    }
                    if (z5) {
                        Object obj3 = this.U5.b;
                        Boolean bool = Boolean.TRUE;
                        if (Intrinsics.e(obj3, bool)) {
                            S4().F(this.f50966e.a(in.swiggy.android.commonsui.ui.f.black100));
                            this.S.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.j(true)));
                        }
                        in.swiggy.android.feature.landing.viewmodel.m mVar = new in.swiggy.android.feature.landing.viewmodel.m(t4(), this.f50966e, ((in.swiggy.android.dependencyconfig.d) this.r).a());
                        mVar.Y3(new in.swiggy.android.commonsui.model.c(0), this.f50966e.getString(in.swiggy.android.food.f.pathway_unservicable), null, null, null);
                        mVar.f68438m.f(bool);
                        mVar.f68437l = new in.swiggy.android.commons.utils.e0() { // from class: in.swiggy.android.food.pageviewmodels.u
                            @Override // in.swiggy.android.commons.utils.e0
                            public final void run() {
                                Object next5;
                                String strC2;
                                y yVar = this.f50958a;
                                yVar.s6.f(false);
                                ObservableArrayList observableArrayList2 = yVar.q4().e().v;
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj4 : observableArrayList2) {
                                    if (obj4 instanceof in.swiggy.android.blpathways.viewmodel.c) {
                                        arrayList2.add(obj4);
                                    }
                                }
                                Iterator it3 = arrayList2.iterator();
                                do {
                                    if (!it3.hasNext()) {
                                        next5 = null;
                                        break;
                                    } else {
                                        next5 = it3.next();
                                        strC2 = ((in.swiggy.android.blpathways.viewmodel.c) next5).f30751l.c();
                                        strC2.getClass();
                                    }
                                } while (!com.facebook.appevents.cloudbridge.c.C(strC2));
                                in.swiggy.android.blpathways.viewmodel.c cVar4 = (in.swiggy.android.blpathways.viewmodel.c) next5;
                                if (cVar4 != null) {
                                    cVar4.f30748i.invoke(cVar4);
                                }
                            }
                        };
                        this.w6 = mVar;
                        this.s6.f(true);
                    }
                    j6();
                    dagger.a aVar2 = this.P;
                    if (aVar2 == null) {
                        Intrinsics.l("flavourAssetProvider");
                        throw th;
                    }
                    ((in.swiggy.android.flavour.asset.a) aVar2.get()).getClass();
                    int i5 = in.swiggy.android.viewmodelfactoryutils.h.error_generic;
                    in.swiggy.android.mvvm.services.k kVar = this.f50966e;
                    AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) this.r).a();
                    appTypeA.getClass();
                    final String string = kVar.getString(com.bumptech.glide.d.h0(appTypeA) ? in.swiggy.android.viewmodelfactoryutils.k.empty_home_response_title : in.swiggy.android.commonsui.ui.n.misc_error_title);
                    in.swiggy.android.mvvm.services.k kVar2 = this.f50966e;
                    AppType appTypeA2 = ((in.swiggy.android.dependencyconfig.d) this.r).a();
                    appTypeA2.getClass();
                    final String string2 = kVar2.getString(com.bumptech.glide.d.h0(appTypeA2) ? in.swiggy.android.viewmodelfactoryutils.k.empty_home_response_subtitle : in.swiggy.android.commonsui.ui.n.misc_error_message);
                    in.swiggy.android.mvvm.services.k kVar3 = this.f50966e;
                    AppType appTypeA3 = ((in.swiggy.android.dependencyconfig.d) this.r).a();
                    appTypeA3.getClass();
                    final String string3 = kVar3.getString(com.bumptech.glide.d.h0(appTypeA3) ? in.swiggy.android.viewmodelfactoryutils.k.try_again : in.swiggy.android.commonsui.ui.n.retry);
                    final in.swiggy.android.logging.error.a aVar3 = new in.swiggy.android.logging.error.a(this.E, this.F);
                    boolean z7 = z4;
                    i2 = 1;
                    z = z7;
                    lVar = lVar4;
                    ((in.swiggy.android.viewmodelfactoryutils.f) this.Z3.getF87262a()).Y3(new in.swiggy.android.commonsui.model.c(i5), string, string2, string3, new in.swiggy.android.commons.utils.e0() { // from class: in.swiggy.android.food.pageviewmodels.f
                        @Override // in.swiggy.android.commons.utils.e0
                        public final void run() {
                            RequestMode.REQUEST_MODE_MANUAL_REFRESH request_mode_manual_refresh = RequestMode.REQUEST_MODE_MANUAL_REFRESH.INSTANCE;
                            y yVar = this.f50930a;
                            y.y6(yVar, request_mode_manual_refresh);
                            in.swiggy.android.logging.error.b.b(yVar.Q4(), string, string2, string3, "listing-api-error", aVar3, null);
                        }
                    });
                    in.swiggy.android.logging.error.b.e(Q4(), string, string2, "listing-api-error", aVar3, null, null, 96);
                    in.swiggy.android.logging.error.b.c(Q4(), string, string2, string3, "listing-api-error", aVar3, null);
                    z2 = true;
                } else {
                    lVar = lVar4;
                    th = null;
                    i2 = 1;
                    z = z6;
                    z5(lVar, apiSource, requestMode);
                    z2 = false;
                }
                I6(hVar.d(), z);
                if (z) {
                    if (Intrinsics.e(this.U5.b, Boolean.TRUE) && !z2) {
                        S4().F(Color.parseColor(this.f50966e.b(in.swiggy.android.commonsui.ui.f.gourmet_dark_bg_primary)));
                    }
                    this.S.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.j(false)));
                    List listF = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).f();
                    if (listF != null && !listF.isEmpty()) {
                        in.swiggy.android.blpathways.analytics.a aVar4 = this.Y;
                        apiSource.getClass();
                        List list = listF;
                        Iterator it3 = list.iterator();
                        do {
                            if (!it3.hasNext()) {
                                next = th;
                                break;
                            }
                            next = it3.next();
                        } while (!(((HomeConfig) next) instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.h));
                        Object obj4 = next instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.h ? (in.swiggy.android.tejas.feature.home.model.primaryfilter.h) next : th;
                        if (q4().b(lVar) || obj4 != null) {
                            if (obj4 == null && apiSource == ApiSource.PullToRefresh) {
                                u5().d();
                                aVar4.f30521c = th;
                            } else {
                                u5().b(listF);
                                Iterator it4 = list.iterator();
                                do {
                                    if (!it4.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it4.next();
                                } while (!(((HomeConfig) next2) instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.h));
                                HomeConfig homeConfig = (HomeConfig) next2;
                                in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVar2 = homeConfig instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.h ? (in.swiggy.android.tejas.feature.home.model.primaryfilter.h) homeConfig : null;
                                VegModeSelectType vegModeSelectTypeD = hVar2 != null ? hVar2.d() : null;
                                if (vegModeSelectTypeD != null) {
                                    aVar4.getClass();
                                    strName = vegModeSelectTypeD.name();
                                } else {
                                    strName = null;
                                }
                                aVar4.f30521c = strName;
                            }
                            if (S4().w.b) {
                                in.swiggy.android.discovery.helpers.c cVarC5 = c5();
                                cVarC5.getClass();
                                if (cVarC5.g(apiSource)) {
                                    u5().e();
                                } else {
                                    c0 c0Var = this.s3;
                                    if (c0Var == null) {
                                        Intrinsics.l("swiggyDataSourceHandler");
                                        throw null;
                                    }
                                    if (c0Var.c()) {
                                        u5().e();
                                    }
                                }
                            } else {
                                u5().e();
                            }
                        }
                    }
                    this.L4.f(!((in.swiggy.android.tejas.feature.listing.l) hVar.c()).l());
                    in.swiggy.android.tejas.feature.listing.l lVar5 = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
                    foodDiscoveryFragmentViewModel$parseResponse$2.f50887a = hVar;
                    foodDiscoveryFragmentViewModel$parseResponse$2.b = eVar;
                    foodDiscoveryFragmentViewModel$parseResponse$2.f50888c = requestMode;
                    foodDiscoveryFragmentViewModel$parseResponse$2.f50889d = lVar;
                    foodDiscoveryFragmentViewModel$parseResponse$2.f50892g = i2;
                    eVar.getClass();
                    lVar5.getClass();
                    double d2 = eVar.f85061a;
                    in.swiggy.koordinates.core.e eVar3 = D4().b;
                    if (Intrinsics.a(d2, eVar3 != null ? Double.valueOf(eVar3.f85061a) : null)) {
                        double d3 = eVar.b;
                        in.swiggy.koordinates.core.e eVar4 = D4().b;
                        if (Intrinsics.a(d3, eVar4 != null ? Double.valueOf(eVar4.b) : null)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else {
                        z3 = false;
                    }
                    in.swiggy.android.tejas.feature.home.model.m mVarG2 = lVar5.g();
                    boolean z8 = ((mVarG2 == null || (aVarD = mVarG2.d()) == null) ? null : aVarD.getNextOffset()) == null;
                    in.swiggy.android.discovery.datamanager.c cVar4 = (in.swiggy.android.discovery.datamanager.c) Y4();
                    boolean z9 = cVar4.f41792i.a().a() && !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) cVar4.o).a());
                    boolean z10 = D4().f43143f;
                    if (z8 && !z10 && z9 && z3) {
                        in.swiggy.android.tejas.feature.discovery.food.d dVar = this.o2;
                        if (dVar == null) {
                            Intrinsics.l("foodDiscoveryStoreManager");
                            throw null;
                        }
                        dVar.b(false);
                        D4().f43143f = true;
                        Z5(eVar, ApiSource.Others, null, RequestMode.REQUEST_MODE_INVALID.INSTANCE);
                    }
                    if (Unit.f87273a == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    fVar2 = fVar;
                    eVar2 = eVar;
                    requestMode2 = requestMode;
                    lVar3 = lVar;
                } else {
                    eVar2 = eVar;
                    lVar2 = lVar;
                }
                if (lVar2.i().isEmpty()) {
                    this.H5.a(L4(), eVar2, w4().f43197a.f61615l, "");
                }
            } else {
                boolean z11 = z6;
                if (fVar instanceof in.swiggy.android.tejas.g) {
                    if (!q4().e().w.b) {
                        k0 k0Var = this.g2;
                        if (k0Var != null) {
                            k0Var.Z1 = null;
                        }
                        com.google.android.gms.dynamite.f.f20941g = null;
                    }
                    if (z11) {
                        boolean z12 = q4().e().w.b;
                    }
                    in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
                    d6(gVar.a());
                    I6(gVar.e(), z11);
                    if (z11) {
                        in.swiggy.android.tejas.commons.error.s sVarA = gVar.a();
                        sVarA.getClass();
                        boolean z13 = (sVarA instanceof in.swiggy.android.tejas.commons.error.j) || (sVarA instanceof in.swiggy.android.tejas.commons.error.b);
                        ObservableBoolean observableBoolean = this.L4;
                        if (z13) {
                            observableBoolean.f(false);
                        } else {
                            observableBoolean.f(true);
                        }
                    }
                }
            }
            return Unit.f87273a;
        }
        if (i4 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        lVar3 = foodDiscoveryFragmentViewModel$parseResponse$2.f50889d;
        requestMode2 = foodDiscoveryFragmentViewModel$parseResponse$2.f50888c;
        eVar2 = foodDiscoveryFragmentViewModel$parseResponse$2.b;
        fVar2 = foodDiscoveryFragmentViewModel$parseResponse$2.f50887a;
        kotlin.l.b(obj);
        D4().f43143f = true;
        if (!Intrinsics.e(requestMode2, RequestMode.REQUEST_MODE_INVALID.INSTANCE)) {
            J6(((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar2).c()).f());
        }
        lVar2 = lVar3;
        if (lVar2.i().isEmpty()) {
            this.H5.a(L4(), eVar2, w4().f43197a.f61615l, "");
        }
        return Unit.f87273a;
    }

    public final in.swiggy.android.contextualtriggerkit.interfaces.a v4() {
        in.swiggy.android.contextualtriggerkit.interfaces.a aVar = this.a6;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("contextualTriggerUseCase");
        throw null;
    }

    public final dagger.a v5() {
        dagger.a aVar = this.m2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("widgetRegistry");
        throw null;
    }

    public final int v6() {
        int iIntValue;
        if (!o4().c()) {
            return o4().b();
        }
        in.swiggy.android.blpathways.viewmodel.f fVarE = q4().e();
        int i2 = fVarE.x.b;
        Lazy lazy = fVarE.G;
        if (i2 <= 0) {
            iIntValue = 0;
        } else {
            iIntValue = fVarE.t;
            if (i2 < iIntValue) {
                iIntValue = ((Number) lazy.getF87262a()).intValue() * (i2 / ((Number) lazy.getF87262a()).intValue());
            }
        }
        ObservableArrayList observableArrayList = fVarE.v;
        ArrayList arrayList = new ArrayList();
        for (Object obj : observableArrayList) {
            if (obj instanceof in.swiggy.android.blpathways.viewmodel.c) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            in.swiggy.android.blpathways.datamodel.g gVar = (in.swiggy.android.blpathways.datamodel.g) ((in.swiggy.android.blpathways.viewmodel.c) it.next()).w.b;
            Integer numValueOf = gVar == null ? null : Integer.valueOf(fVarE.b4(gVar) - fVarE.c4(gVar, iIntValue));
            if (numValueOf != null) {
                arrayList2.add(numValueOf);
            }
        }
        Integer num = (Integer) CollectionsKt.e0(arrayList2);
        return fVarE.p.n(in.swiggy.android.blpathways.h.bl_pathways_bottom_spacing) + fVarE.Y3() + (num != null ? num.intValue() : 0);
    }

    public final in.swiggy.android.discovery.utils.j w4() {
        in.swiggy.android.blpathways.e eVarQ4 = q4();
        dagger.b bVar = eVarQ4.f30608k;
        in.swiggy.android.blpathways.cache.d dVarD = eVarQ4.d();
        in.swiggy.android.blpathways.viewmodel.c cVar = eVarQ4.x;
        in.swiggy.android.blpathways.c cVar2 = new in.swiggy.android.blpathways.c(eVarQ4, 1);
        dVarD.getClass();
        if (cVar != null) {
            in.swiggy.android.discovery.utils.j jVar = cVar.q;
            if (jVar != null) {
                return jVar;
            }
            in.swiggy.android.discovery.utils.j jVar2 = (in.swiggy.android.discovery.utils.j) cVar2.invoke();
            bVar.injectMembers(jVar2.f43197a);
            cVar.q = jVar2;
            return jVar2;
        }
        in.swiggy.android.discovery.utils.j jVar3 = dVarD.f30542g;
        if (jVar3 != null) {
            return jVar3;
        }
        in.swiggy.android.discovery.utils.j jVar4 = (in.swiggy.android.discovery.utils.j) cVar2.invoke();
        bVar.injectMembers(jVar4.f43197a);
        dVarD.f30542g = jVar4;
        return jVar4;
    }

    public final void w5() {
        this.S5 = false;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new FoodDiscoveryFragmentViewModel$gpsWasGranted$1(this, null), 3);
    }

    public final void w6() {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), this.t.R0(), null, new FoodDiscoveryFragmentViewModel$performDefaulting$1(this, null), 2);
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void x0(String str, RequestMode requestMode) {
        requestMode.getClass();
        ((in.swiggy.android.clusterwidget.usecase.a) w4().f43206k.getF87262a()).d(str);
        y6(this, requestMode);
    }

    public final LiveData x4() {
        return this.T;
    }

    public final void x5(in.swiggy.android.listingkit.actions.c cVar, Function0 function0) {
        boolean z = cVar instanceof in.swiggy.android.widgetitem.dishfirst.kit.actions.a;
        ObservableBoolean observableBoolean = this.V4;
        if (!z) {
            in.swiggy.android.discovery.overlay.a aVarX4 = X4();
            boolean z2 = observableBoolean.b;
            in.swiggy.android.discovery.overlay.a.b(aVarX4);
            function0.invoke();
            return;
        }
        in.swiggy.android.discovery.overlay.a aVarX5 = X4();
        boolean z3 = observableBoolean.b;
        in.swiggy.android.discovery.overlay.a.b(aVarX5);
        w0 w0Var = (w0) this.E3.getF87262a();
        in.swiggy.android.widgetitem.dishfirst.kit.actions.a aVar = (in.swiggy.android.widgetitem.dishfirst.kit.actions.a) cVar;
        MenuItemV2Entity menuItemV2Entity = aVar.f79488a;
        boolean zG = w0Var.g(aVar);
        function0.invoke();
        Double dF = menuItemV2Entity.getData().getRestaurant().f();
        MovComputationType movComputationTypeE = menuItemV2Entity.getData().getRestaurant().e();
        k0 k0Var = this.g2;
        if (k0Var != null) {
            movComputationTypeE.getClass();
            k0Var.g(zG, dF, movComputationTypeE, this.E, menuItemV2Entity.getData().getRestaurant().mId);
        }
    }

    /* JADX WARN: Code duplicated, block: B:149:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:151:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f9  */
    public final void x6(ApiSource apiSource, RequestMode requestMode) {
        boolean z;
        in.swiggy.android.discovery.viewmodels.i iVar;
        ObservableField observableField;
        Float height;
        float height2;
        SearchBarItem searchBarItem;
        apiSource.getClass();
        requestMode.getClass();
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) this.r;
        String str = null;
        if (com.bumptech.glide.d.h0(dVar.a())) {
            in.swiggy.android.commonsui.utils.dls.i iVar2 = this.c5;
            if (iVar2 == null) {
                Intrinsics.l("dlsImageLoader");
                throw null;
            }
            in.swiggy.android.mxn.toing.a.b(iVar2.b);
        }
        if (this.x1 && !requestMode.equals(RequestMode.REQUEST_MODE_TAB_CLICK.INSTANCE)) {
            ValueAnimator valueAnimator = this.A1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.A1 = null;
            this.p1++;
            this.g1.f(null);
            this.y1 = 0;
            h4();
        }
        boolean z2 = ApiSource.PullToRefresh == apiSource || ApiSource.SilentRefresh == apiSource;
        ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList = this.t3;
        for (in.swiggy.android.mvvm.base.a aVar : observableArrayList) {
            in.swiggy.android.widget.rxcards.kit.contracts.d dVar2 = aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.d ? (in.swiggy.android.widget.rxcards.kit.contracts.d) aVar : null;
            if (dVar2 != null) {
                ((in.swiggy.android.widget.rxcards.viewmodels.e) dVar2).I2.f(true);
            }
        }
        for (in.swiggy.android.mvvm.base.a aVar2 : observableArrayList) {
            in.swiggy.android.mxn.grid.viewmodels.remotelottie.h hVar = aVar2 instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.h ? (in.swiggy.android.mxn.grid.viewmodels.remotelottie.h) aVar2 : null;
            if (hVar != null) {
                hVar.r0();
            }
        }
        w4().f43203h.clear();
        w4().f43199d.clear();
        w4().f43202g.clear();
        w4().f43208m = null;
        w4().n = null;
        w4().f43205j = null;
        this.v = -1;
        w4().f43204i.f57184c = null;
        w4().f43198c.b = false;
        this.N3.f(false);
        this.U3.f(false);
        w4().f43198c.f42982e = false;
        if (z2) {
            in.swiggy.android.discovery.models.d dVar3 = this.f50972k;
            dVar3.getClass();
            if (dVar3 instanceof in.swiggy.android.discovery.models.a) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        f0 f0Var = this.f50974m;
        ObservableBoolean observableBoolean = this.O3;
        if (z) {
            observableBoolean.f(true);
        } else {
            this.P3.f(requestMode.equals(RequestMode.REQUEST_MODE_TAB_CLICK.INSTANCE));
            observableBoolean.f(false);
            this.I.f(f0Var.c());
            this.K.f(Boolean.valueOf(!f0Var.c() && this.s.c()));
            this.S3.f(true);
        }
        in.swiggy.android.discovery.helpers.c cVarC5 = c5();
        cVarC5.getClass();
        if (cVarC5.g(apiSource)) {
            this.A5.f(true);
        } else {
            D6();
        }
        if (!g0.f30335h && !g0.f30330c && ((in.swiggy.android.repositories.saveablecontexts.f) R4()).T()) {
            in.swiggy.android.analytics.impl.a aVar3 = this.A2;
            if (aVar3 == null) {
                Intrinsics.l("mSwiggyEventLogger");
                throw null;
            }
            aVar3.p();
        }
        g0.f30330c = false;
        ObservableInt observableInt = this.m4;
        observableInt.f(0);
        observableInt.b();
        ObservableInt observableInt2 = this.o4;
        observableInt2.f(0);
        observableInt2.b();
        in.swiggy.android.mxn.utils.g.d(observableArrayList);
        w4().f43197a.g();
        f0Var.i(0, 0, null);
        in.swiggy.android.food.behaviour.b bVar = this.o;
        bVar.a(0, 0, null);
        bVar.f50777f.f(0);
        bVar.f50783l.f(false);
        androidx.browser.customtabs.d dVar4 = bVar.f50781j;
        dVar4.i();
        ((ObservableFloat) dVar4.f899f).f(1.0f);
        this.d4 = -1;
        in.swiggy.android.blpathways.e eVarQ4 = q4();
        in.swiggy.android.blpathways.cache.d dVarD = eVarQ4.d();
        in.swiggy.android.blpathways.viewmodel.c cVar = eVarQ4.x;
        if (cVar == null) {
            dVarD.f30541f = true;
        } else {
            dVarD.getClass();
            cVar.r = true;
        }
        u1 u1Var = this.c4;
        if (u1Var != null) {
            if (u1Var.isCancelled()) {
                u1Var = null;
            }
            if (u1Var != null) {
                u1Var.e(null);
            }
        }
        this.M3 = false;
        w4().f43200e.clear();
        k5().f62804e = false;
        k5().e(new ArrayList());
        k5().d(new ArrayList());
        k5().b(new ArrayList());
        w4().f43198c.a();
        this.P4.f(8);
        this.R4 = false;
        this.V3.f(false);
        String strC = q4().c();
        in.swiggy.android.blpathways.cache.d dVarD2 = q4().d();
        in.swiggy.android.blpathways.viewmodel.c cVarA = dVarD2.a(strC);
        if (cVarA != null) {
            cVarA.s = null;
            dVarD2.b(cVarA);
        } else {
            dVarD2.f30543h = null;
        }
        in.swiggy.android.discovery.helpers.c cVarC6 = c5();
        cVarC6.getClass();
        if (!cVarC6.g(apiSource)) {
            this.S4 = -1;
            this.T4 = -1;
            ((x0) this.G.getF87262a()).getClass();
            x0.b(observableArrayList);
            observableArrayList.clear();
            A6();
            in.swiggy.android.discovery.helpers.c cVarC7 = c5();
            cVarC7.getClass();
            in.swiggy.android.discovery.models.d dVar5 = cVarC7.f42004a;
            dVar5.getClass();
            S4().d((in.swiggy.android.menu.header.s.x(apiSource) && (dVar5 instanceof in.swiggy.android.discovery.models.c)) ? false : true);
        }
        this.u5.g();
        n5().j();
        c5().a(apiSource);
        this.u = 0;
        o5().k(false);
        if (L4()) {
            Pair pairL = ((in.swiggy.android.discovery.datamanager.c) Y4()).l();
            this.x4.f(pairL != null ? (SearchBarItem) pairL.f87263a : null);
            this.t4.f((pairL == null || (searchBarItem = (SearchBarItem) pairL.f87263a) == null) ? null : searchBarItem.getPlaceholder());
            in.swiggy.android.discovery.viewmodels.n nVarZ4 = z4();
            SearchBarItem searchBarItem2 = pairL != null ? (SearchBarItem) pairL.f87263a : null;
            AppType appTypeA = dVar.a();
            SharedPreferences sharedPreferences = this.f50965d;
            sharedPreferences.getClass();
            appTypeA.getClass();
            if (in.swiggy.android.food.utils.g.f51089a[appTypeA.ordinal()] == 1) {
                Float f2 = in.swiggy.android.discovery.viewmodels.l.f43267a;
                if (f2 != null) {
                    height2 = f2.floatValue();
                } else {
                    height2 = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.r(sharedPreferences.getString("search_bar_config_toing_v2", "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Burger'\",\"'Pizza'\",\"'Fries'\"]},\"height\":52,\"searchLink\":\"toing://explore?keyboard=true\"}")).getHeight();
                    in.swiggy.android.discovery.viewmodels.l.f43267a = Float.valueOf(height2);
                }
                height = Float.valueOf(height2);
            } else {
                height = searchBarItem2 != null ? searchBarItem2.getHeight() : null;
            }
            nVarZ4.i4(height);
        }
        in.swiggy.android.discovery.renderer.a aVar4 = this.a5;
        if (aVar4 != null) {
            aVar4.o(-1);
        }
        if (apiSource == ApiSource.PullToRefresh || requestMode.equals(RequestMode.REQUEST_MODE_MANUAL_REFRESH.INSTANCE)) {
            String strC2 = q4().c();
            in.swiggy.android.blpathways.cache.d dVarD3 = q4().d();
            dVarD3.getClass();
            if (StringsKt.T(strC2)) {
                dVarD3.c();
            } else {
                in.swiggy.android.blpathways.cache.e eVar = (in.swiggy.android.blpathways.cache.e) dVarD3.f30540e.getF87262a();
                eVar.getClass();
                eVar.b.remove(strC2);
                in.swiggy.android.blpathways.viewmodel.c cVarA2 = dVarD3.a(strC2);
                if (cVarA2 != null) {
                    in.swiggy.android.nux.fragments.b.w(cVarA2);
                }
            }
            this.s2.remove(strC2);
        } else if (kotlin.collections.a0.j(RequestMode.REQUEST_MODE_AUTO_REFRESH.INSTANCE, RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE, RequestMode.REQUEST_MODE_LOCATION_UPDATE.INSTANCE).contains(requestMode)) {
            B6();
        }
        in.swiggy.android.discovery.helpers.c cVarC8 = c5();
        cVarC8.getClass();
        if (in.swiggy.android.menu.header.s.x(apiSource)) {
            in.swiggy.android.discovery.models.d dVar6 = cVarC8.f42004a;
            dVar6.getClass();
            if (dVar6 instanceof in.swiggy.android.discovery.models.a) {
                if (!requestMode.equals(RequestMode.REQUEST_MODE_TAB_CLICK.INSTANCE)) {
                    u5().d();
                }
            }
        } else if (!requestMode.equals(RequestMode.REQUEST_MODE_TAB_CLICK.INSTANCE)) {
            u5().d();
        }
        this.S.setValue(new in.swiggy.android.commons.utils.l(new t2(H4())));
        in.swiggy.koordinates.core.e eVar2 = this.X3;
        if (eVar2 != null) {
            Z5(eVar2, apiSource, null, requestMode);
        }
        ObservableField observableField2 = this.J;
        in.swiggy.android.discovery.viewmodels.i iVar3 = (in.swiggy.android.discovery.viewmodels.i) observableField2.b;
        if (iVar3 != null && (observableField = iVar3.Q) != null) {
            str = (String) observableField.b;
        }
        if (!Intrinsics.e(str, this.f50966e.getString(in.swiggy.android.food.f.listing_toolbar_default_title)) || (iVar = (in.swiggy.android.discovery.viewmodels.i) observableField2.b) == null) {
            return;
        }
        iVar.s();
    }

    public final ObservableField y4() {
        return this.J;
    }

    public final void y5(int i2, boolean z) {
        Integer num;
        f0 f0Var = this.f50974m;
        f0Var.u = true;
        this.o.f50776e = true;
        D6();
        z6();
        int iN = 0;
        ObservableArrayList observableArrayList = this.t3;
        if (i2 != -1 && i2 < observableArrayList.size()) {
            if (z) {
                this.B = i2;
            } else {
                this.A = i2;
            }
            z.a(this, new r(this, i2, 0));
        }
        boolean zE = Intrinsics.e(this.U5.b, Boolean.TRUE);
        in.swiggy.android.mvvm.services.k kVar = this.f50966e;
        in.swiggy.android.feature.search.facets.u iVar = zE ? new in.swiggy.android.feature.search.facets.i(kVar.m(in.swiggy.android.commonsui.ui.g.dimen_4dp), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, !R5(), false, false) : new in.swiggy.android.feature.search.facets.u(kVar.m(in.swiggy.android.commonsui.ui.g.dimen_4dp), !R5(), false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 56);
        this.O4.f(iVar);
        z.a(this, new j(this, iVar, 1));
        if (!R5()) {
            n5().l(this.S4, true);
            this.Q4.f(0);
        }
        if (this.R4 && (num = (Integer) this.P4.b) != null && num.intValue() == 0) {
            int iIndexOf = observableArrayList.indexOf(iVar);
            if (f0Var.c()) {
                int iE = f0Var.e(o5().b());
                ArrayList arrayList = new ArrayList();
                for (Object obj : observableArrayList) {
                    if (obj instanceof in.swiggy.android.widget.primaryfilters.b) {
                        arrayList.add(obj);
                    }
                }
                iN = !arrayList.isEmpty() ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_112dp) + iE : iE;
            }
            E6(iIndexOf, iN);
        }
        a6();
        z.b(this, 1000L, new m(this, 25));
    }

    public final in.swiggy.android.discovery.viewmodels.n z4() {
        return (in.swiggy.android.discovery.viewmodels.n) this.j6.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:117:0x023f A[Catch: all -> 0x0247, TRY_LEAVE, TryCatch #0 {all -> 0x0247, blocks: (B:115:0x0233, B:117:0x023f), top: B:543:0x0233 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0252  */
    /* JADX WARN: Code duplicated, block: B:128:0x0281  */
    /* JADX WARN: Code duplicated, block: B:131:0x0288  */
    /* JADX WARN: Code duplicated, block: B:132:0x028b  */
    /* JADX WARN: Code duplicated, block: B:135:0x0290  */
    /* JADX WARN: Code duplicated, block: B:137:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:138:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:141:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:147:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:153:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:158:0x0315  */
    /* JADX WARN: Code duplicated, block: B:166:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:169:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:171:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:178:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:182:0x0400  */
    /* JADX WARN: Code duplicated, block: B:184:0x040d  */
    /* JADX WARN: Code duplicated, block: B:189:0x041a  */
    /* JADX WARN: Code duplicated, block: B:192:0x0421  */
    /* JADX WARN: Code duplicated, block: B:194:0x0425  */
    /* JADX WARN: Code duplicated, block: B:195:0x0428  */
    /* JADX WARN: Code duplicated, block: B:198:0x0445  */
    /* JADX WARN: Code duplicated, block: B:204:0x0462  */
    /* JADX WARN: Code duplicated, block: B:205:0x0467  */
    /* JADX WARN: Code duplicated, block: B:208:0x046e  */
    /* JADX WARN: Code duplicated, block: B:209:0x0471  */
    /* JADX WARN: Code duplicated, block: B:211:0x0479  */
    /* JADX WARN: Code duplicated, block: B:214:0x0493  */
    /* JADX WARN: Code duplicated, block: B:216:0x049d  */
    /* JADX WARN: Code duplicated, block: B:219:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:220:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:222:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:291:0x064e  */
    /* JADX WARN: Code duplicated, block: B:296:0x0660 A[EDGE_INSN: B:296:0x0660->B:303:0x0679 BREAK  A[LOOP:4: B:298:0x0666->B:571:?]] */
    /* JADX WARN: Code duplicated, block: B:297:0x0662  */
    /* JADX WARN: Code duplicated, block: B:300:0x066c  */
    /* JADX WARN: Code duplicated, block: B:306:0x069f  */
    /* JADX WARN: Code duplicated, block: B:307:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:310:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:315:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:321:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:327:0x070e  */
    /* JADX WARN: Code duplicated, block: B:333:0x0729  */
    /* JADX WARN: Code duplicated, block: B:337:0x0736  */
    /* JADX WARN: Code duplicated, block: B:339:0x0744  */
    /* JADX WARN: Code duplicated, block: B:350:0x0774  */
    /* JADX WARN: Code duplicated, block: B:353:0x0783  */
    /* JADX WARN: Code duplicated, block: B:356:0x0795  */
    /* JADX WARN: Code duplicated, block: B:359:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:373:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:386:0x0818  */
    /* JADX WARN: Code duplicated, block: B:388:0x081c  */
    /* JADX WARN: Code duplicated, block: B:392:0x0835  */
    /* JADX WARN: Code duplicated, block: B:394:0x083b  */
    /* JADX WARN: Code duplicated, block: B:396:0x0841  */
    /* JADX WARN: Code duplicated, block: B:398:0x0845  */
    /* JADX WARN: Code duplicated, block: B:399:0x0858  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:401:0x085c  */
    /* JADX WARN: Code duplicated, block: B:402:0x085e  */
    /* JADX WARN: Code duplicated, block: B:406:0x0875  */
    /* JADX WARN: Code duplicated, block: B:409:0x0881  */
    /* JADX WARN: Code duplicated, block: B:414:0x0890  */
    /* JADX WARN: Code duplicated, block: B:415:0x0892  */
    /* JADX WARN: Code duplicated, block: B:419:0x0899  */
    /* JADX WARN: Code duplicated, block: B:421:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:423:0x08a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:454:0x090e  */
    /* JADX WARN: Code duplicated, block: B:465:0x093d  */
    /* JADX WARN: Code duplicated, block: B:467:0x0943  */
    /* JADX WARN: Code duplicated, block: B:471:0x0956  */
    /* JADX WARN: Code duplicated, block: B:474:0x0976  */
    /* JADX WARN: Code duplicated, block: B:476:0x0985  */
    /* JADX WARN: Code duplicated, block: B:477:0x0998  */
    /* JADX WARN: Code duplicated, block: B:479:0x09b1  */
    /* JADX WARN: Code duplicated, block: B:481:0x09b7  */
    /* JADX WARN: Code duplicated, block: B:483:0x09bd  */
    /* JADX WARN: Code duplicated, block: B:484:0x09d7  */
    /* JADX WARN: Code duplicated, block: B:486:0x09dd  */
    /* JADX WARN: Code duplicated, block: B:488:0x09e7  */
    /* JADX WARN: Code duplicated, block: B:493:0x09f5  */
    /* JADX WARN: Code duplicated, block: B:495:0x09f8  */
    /* JADX WARN: Code duplicated, block: B:497:0x0a07  */
    /* JADX WARN: Code duplicated, block: B:503:0x0a20  */
    /* JADX WARN: Code duplicated, block: B:507:0x0a30  */
    /* JADX WARN: Code duplicated, block: B:509:0x0a38  */
    /* JADX WARN: Code duplicated, block: B:510:0x0a40  */
    /* JADX WARN: Code duplicated, block: B:512:0x0a44  */
    /* JADX WARN: Code duplicated, block: B:513:0x0a4c  */
    /* JADX WARN: Code duplicated, block: B:515:0x0a50  */
    /* JADX WARN: Code duplicated, block: B:516:0x0a58  */
    /* JADX WARN: Code duplicated, block: B:519:0x0a5f  */
    /* JADX WARN: Code duplicated, block: B:520:0x0a6d  */
    /* JADX WARN: Code duplicated, block: B:524:0x0a86  */
    /* JADX WARN: Code duplicated, block: B:527:0x0a9a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0112  */
    /* JADX WARN: Code duplicated, block: B:541:0x0b00  */
    /* JADX WARN: Code duplicated, block: B:554:0x02d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:556:0x02c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:558:0x02f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:565:0x0656 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:567:0x0648 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:569:0x0660 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:570:0x0678 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:571:? A[LOOP:4: B:298:0x0666->B:571:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:573:0x07ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:575:0x07a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:582:0x088d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:585:0x045c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:592:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:593:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x00d1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:598:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v106, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v107 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v47, types: [in.swiggy.android.discovery.pageviewmodels.i0] */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v54, types: [in.swiggy.android.discovery.pageviewmodels.i0] */
    /* JADX WARN: Type inference failed for: r0v64, types: [androidx.databinding.ObservableBoolean] */
    /* JADX WARN: Type inference failed for: r0v76, types: [androidx.databinding.ObservableBoolean, androidx.databinding.a] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Throwable, kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v41 */
    /* JADX WARN: Type inference failed for: r13v42 */
    /* JADX WARN: Type inference failed for: r13v43 */
    /* JADX WARN: Type inference failed for: r13v44 */
    /* JADX WARN: Type inference failed for: r13v45 */
    /* JADX WARN: Type inference failed for: r13v46 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [in.swiggy.android.discovery.viewmodels.e] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r1v99, types: [androidx.databinding.ObservableBoolean] */
    /* JADX WARN: Type inference failed for: r4v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean, int] */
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
    public final void z5(in.swiggy.android.tejas.feature.listing.l lVar, ApiSource apiSource, RequestMode requestMode) throws Throwable {
        List listI;
        Iterator it;
        ListingCardEntity listingCardEntity;
        boolean z;
        char c2;
        char c3;
        ListingCardEntity listingCardEntityB;
        String strA;
        RequestMode[] requestModeArr;
        in.swiggy.android.tejas.feature.blpathways.model.a aVar;
        List listF;
        in.swiggy.android.tejas.feature.listing.l lVar2;
        in.swiggy.android.repositories.listing.b bVar;
        ?? r5;
        ?? r10;
        int i2;
        List listF2;
        ?? D;
        in.swiggy.android.discovery.viewmodels.i iVar;
        String str;
        ?? r4;
        List listI2;
        in.swiggy.android.discovery.helpers.c cVarC5;
        boolean zV5;
        int i3;
        ?? r0;
        in.swiggy.android.discovery.helpers.c cVarC6;
        in.swiggy.koordinates.addressDefaulting.models.i iVar2;
        ?? r13;
        boolean z2;
        MediatorLiveData mediatorLiveData;
        ObservableArrayList observableArrayList;
        ObservableInt observableInt;
        in.swiggy.android.discovery.helpers.c cVarC7;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVarE5;
        int i4;
        int i5;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar2;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        Iterator it2;
        ?? next;
        ?? r1;
        in.swiggy.android.mndutils.d dVar;
        in.swiggy.android.mndutils.d dVar2;
        ArrayList arrayList;
        in.swiggy.android.tejas.feature.home.transformers.d dVar3;
        List listB;
        in.swiggy.android.blpathways.viewmodel.c cVarA;
        Object next2;
        String str2;
        ObservableBoolean observableBoolean;
        in.swiggy.android.feature.home.c cVarI4;
        boolean zK;
        in.swiggy.android.feature.home.c cVarI5;
        String strC;
        in.swiggy.android.feature.home.c cVarI6;
        String strB;
        in.swiggy.android.feature.home.c cVarI7;
        String strD;
        in.swiggy.android.feature.home.c cVarI8;
        ?? E;
        in.swiggy.android.tejas.feature.home.model.pageconfig.e eVar;
        in.swiggy.android.tejas.feature.home.model.pageconfig.e eVar2;
        in.swiggy.android.tejas.feature.home.model.pageconfig.e eVar3;
        in.swiggy.android.tejas.feature.home.model.pageconfig.e eVar4;
        ArrayList arrayList2;
        Iterator it3;
        boolean z3;
        List listF3;
        String strA2;
        String str3;
        dagger.a aVar2;
        in.swiggy.android.blpathways.e eVarQ4;
        Iterator it4;
        Object next3;
        in.swiggy.android.tejas.feature.blpathways.model.c cVar;
        String strC2;
        ThemeCategories themeCategories;
        in.swiggy.android.blpathways.viewmodel.c cVar2;
        String strC3;
        in.swiggy.android.tejas.feature.blpathways.model.c cVar3;
        in.swiggy.android.blpathways.e eVarQ5;
        ArrayList arrayList3;
        Iterator it5;
        Object next4;
        in.swiggy.android.blpathways.viewmodel.c cVar4;
        in.swiggy.android.tejas.feature.blpathways.model.a aVar3;
        BlPathwaysWidget.ViewType viewTypeE;
        in.swiggy.android.tejas.feature.blpathways.model.b bVarA;
        in.swiggy.android.blpathways.viewmodel.c cVar5;
        String strC4;
        in.swiggy.android.clusterwidget.masthead.d dVar4;
        ?? r6;
        k0 k0Var;
        in.swiggy.android.tejas.feature.blpathways.model.c cVar6;
        boolean z4;
        char c4;
        char c5;
        char c6;
        char c7;
        y yVar = this;
        apiSource = apiSource;
        RequestMode requestMode2 = requestMode;
        in.swiggy.android.repositories.listing.b bVar3 = in.swiggy.android.repositories.listing.b.f62800a;
        apiSource.getClass();
        requestMode2.getClass();
        if (!yVar.L4() || lVar.e()) {
            if (yVar.E4 != null) {
                ((in.swiggy.android.smart_filters.localsearch.c) yVar.C4().get()).R3();
            }
            yVar.P3.f(true);
            if (!requestMode2.equals(RequestMode.REQUEST_MODE_TAB_CLICK.INSTANCE)) {
                yVar.O3.f(true);
            }
            String strH = lVar.h();
            in.swiggy.android.discovery.viewmodels.i iVar3 = (in.swiggy.android.discovery.viewmodels.i) yVar.J.b;
            if (iVar3 != null) {
                iVar3.s0 = strH == null ? "null" : strH;
            }
            MutableLiveData mutableLiveData = yVar.R5;
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            mutableLiveData.setValue(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(aVar4, strH, null, 2));
            yVar.k6.postValue(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(aVar4, strH, null, 2));
            yVar.Y.b = lVar.h();
            yVar.G3 = coil3.network.g.T(lVar, yVar.G3, false);
            in.swiggy.android.food.utils.m mVarO5 = yVar.o5();
            mVarO5.getClass();
            if (lVar.e()) {
                listI = lVar.i();
                if (!(listI instanceof Collection)) {
                    it = listI.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        } else {
                            listingCardEntity = (ListingCardEntity) it.next();
                            if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b)) {
                            }
                        }
                    }
                } else {
                    it = listI.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        } else {
                            listingCardEntity = (ListingCardEntity) it.next();
                            if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b)) {
                            }
                        }
                    }
                }
                mVarO5.k(z);
            } else {
                List listI3 = lVar.i();
                if (!(listI3 instanceof Collection) || !listI3.isEmpty()) {
                    Iterator it6 = listI3.iterator();
                    while (true) {
                        if (it6.hasNext()) {
                            ListingCardEntity listingCardEntity2 = (ListingCardEntity) it6.next();
                            if ((listingCardEntity2 instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) || (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.listing.facets.model.b)) {
                                listI = lVar.i();
                                if (!(listI instanceof Collection) || !listI.isEmpty()) {
                                    it = listI.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            z = false;
                                            break;
                                        }
                                        listingCardEntity = (ListingCardEntity) it.next();
                                        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) && ((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity).a().o() == UIType.SWIGGY_AI) {
                                            z = true;
                                            break;
                                        }
                                    }
                                } else {
                                    z = false;
                                    break;
                                }
                                mVarO5.k(z);
                            }
                        }
                    }
                }
            }
            if (yVar.L4()) {
                yVar.q4().getClass();
                in.swiggy.android.blpathways.e eVarQ6 = yVar.q4();
                eVarQ6.getClass();
                if (((in.swiggy.android.discovery.datamanager.c) eVarQ6.o).t() && lVar.b() == null) {
                    Integer numC = lVar.c();
                    if ((numC != null ? numC.intValue() : 0) > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } else {
                    z4 = true;
                }
                if (z4) {
                    u1 u1Var = yVar.K3;
                    if (u1Var != null) {
                        u1Var.e(null);
                    }
                    dagger.a aVar5 = yVar.Z2;
                    if (aVar5 == null) {
                        Intrinsics.l("listingRefreshUtils");
                        throw null;
                    }
                    u1 u1VarW = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), null, null, new FoodDiscoveryFragmentViewModel$initialiseTimer$1(((in.swiggy.android.apputils.l) aVar5.get()).a(lVar.c()), yVar, null), 3);
                    yVar.K3 = u1VarW;
                    yVar.b3.add(u1VarW);
                }
                yVar.v4().j(null);
                yVar.v4().init();
                yVar.v4().e(yVar.T4());
                if (!yVar.f4 && yVar.z4) {
                    yVar.v4().f();
                }
                if (lVar.i().isEmpty()) {
                    in.swiggy.android.analytics.newrelic.b bVar4 = yVar.C2;
                    if (bVar4 == null) {
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    }
                    HashMap map = new HashMap();
                    map.put("error_type", "empty_food_page_cards");
                    bVar4.a("app_launch_apis_call_event", map);
                }
                com.mixpanel.android.util.b bVar5 = yVar.w4().b;
                if (((Map) bVar5.f23838d) != null) {
                    bVar5.f23838d = null;
                }
                if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) yVar.r).a())) {
                    in.swiggy.android.analytics.impl.a aVar6 = yVar.A2;
                    if (aVar6 == null) {
                        Intrinsics.l("mSwiggyEventLogger");
                        throw null;
                    }
                    in.swiggy.koordinates.compass.core.b bVar6 = yVar.f50967f;
                    bVar6.getClass();
                    in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar6).f85010f.getValue()).b;
                    String str4 = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a : null;
                    String str5 = g0.f30336i;
                    String str6 = g0.f30337j;
                    try {
                        if (aVar6.a().f29959f.b()) {
                            in.swiggy.android.analytics.appsflyer.b bVarA2 = aVar6.a();
                            bVarA2.getClass();
                            c4 = 2;
                            try {
                                c5 = 0;
                                try {
                                    bVarA2.a("af_toing_homepageview", new HashMap());
                                    c7 = c4;
                                    c6 = c5;
                                } catch (Throwable th) {
                                    th = th;
                                    in.swiggy.android.analytics.impl.a.i(th);
                                    c7 = c4;
                                    c6 = c5;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                c5 = 0;
                                in.swiggy.android.analytics.impl.a.i(th);
                                c7 = c4;
                                c6 = c5;
                                ((in.swiggy.android.analytics.thirdparty.a) aVar6.b()).getClass();
                                ((in.swiggy.android.analytics.thirdparty.a) aVar6.b()).u(str4, str5, str6);
                                c2 = c7;
                                c3 = c6;
                                if (((in.swiggy.android.analytics.firebase.b) aVar6.c().b).f30000c) {
                                    aVar6.c().H();
                                    c2 = c7;
                                    c3 = c6;
                                }
                                listingCardEntityB = lVar.b();
                                strA = lVar.a();
                                yVar.Y.f30522d = strA;
                                requestModeArr = new RequestMode[3];
                                requestModeArr[c3] = RequestMode.REQUEST_MODE_LOCATION_UPDATE.INSTANCE;
                                requestModeArr[1] = RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE;
                                requestModeArr[c2] = RequestMode.REQUEST_MODE_AUTO_REFRESH.INSTANCE;
                                if (kotlin.collections.a0.j(requestModeArr).contains(requestMode2)) {
                                    yVar.B6();
                                }
                                if (listingCardEntityB instanceof in.swiggy.android.tejas.feature.blpathways.model.a) {
                                    aVar = (in.swiggy.android.tejas.feature.blpathways.model.a) listingCardEntityB;
                                } else {
                                    aVar = null;
                                }
                                if (aVar != null) {
                                    yVar.B6();
                                    in.swiggy.android.blpathways.e eVarQ7 = yVar.q4();
                                    eVarQ7.getClass();
                                    eVarQ7.y = aVar;
                                    eVarQ7.z = strA;
                                    eVarQ7.e().h4(aVar, strA);
                                    in.swiggy.android.mndutils.theming.f.a(yVar.K4());
                                    eVarQ5 = yVar.q4();
                                    if (strA == null) {
                                        eVarQ5.x = null;
                                    } else {
                                        ObservableArrayList observableArrayList2 = eVarQ5.e().v;
                                        arrayList3 = new ArrayList();
                                        for (Object obj : observableArrayList2) {
                                            if (obj instanceof in.swiggy.android.blpathways.viewmodel.c) {
                                                arrayList3.add(obj);
                                            }
                                        }
                                        it5 = arrayList3.iterator();
                                        do {
                                            if (it5.hasNext()) {
                                                next4 = null;
                                                break;
                                            }
                                            next4 = it5.next();
                                        } while (!kotlin.text.x.q(((in.swiggy.android.blpathways.viewmodel.c) next4).f30751l.i(), strA, true));
                                        cVar4 = (in.swiggy.android.blpathways.viewmodel.c) next4;
                                        if (cVar4 != null) {
                                            eVarQ5.x = cVar4;
                                            in.swiggy.android.clusterwidget.masthead.d dVar5 = eVarQ5.p;
                                            boolean z5 = eVarQ5.e().w.b;
                                            aVar3 = eVarQ5.y;
                                            if (aVar3 != null) {
                                                viewTypeE = null;
                                            } else {
                                                viewTypeE = null;
                                            }
                                            boolean zE = Intrinsics.e(viewTypeE, BlPathwaysWidget.ViewType.VIEW_TYPE_VERTICAL.INSTANCE);
                                            int iX3 = eVarQ5.e().X3();
                                            int iU3 = eVarQ5.e().U3();
                                            String strC5 = cVar4.f30751l.c();
                                            strC5.getClass();
                                            dVar5.b = z5;
                                            dVar5.f31245c = zE;
                                            dVar5.f31247e = iX3;
                                            dVar5.f31248f = iU3;
                                            dVar5.f31249g = strC5;
                                            eVarQ5.e().R3(cVar4);
                                            in.swiggy.android.blpathways.cache.d dVarD = eVarQ5.d();
                                            dVarD.getClass();
                                            cVar4.r = dVarD.f30541f;
                                            cVar4.q = dVarD.f30542g;
                                            cVar4.s = dVarD.f30543h;
                                            cVar4.u = null;
                                            eVarQ5.d().d(cVar4);
                                        }
                                    }
                                    yVar.q4().h();
                                    in.swiggy.android.clusterwidget.masthead.d dVarO4 = yVar.o4();
                                    boolean z6 = yVar.q4().e().w.b;
                                    boolean zE2 = Intrinsics.e(aVar.a().e(), BlPathwaysWidget.ViewType.VIEW_TYPE_VERTICAL.INSTANCE);
                                    int iX4 = yVar.q4().e().X3();
                                    int iU4 = yVar.q4().e().U3();
                                    cVar5 = yVar.q4().x;
                                    if (cVar5 != null) {
                                        strC4 = "";
                                    } else {
                                        strC4 = "";
                                    }
                                    dVarO4.b = z6;
                                    dVarO4.f31245c = zE2;
                                    dVarO4.f31247e = iX4;
                                    dVarO4.f31248f = iU4;
                                    dVarO4.f31249g = strC4;
                                    if (!yVar.q4().e().w.b) {
                                        k0Var = yVar.g2;
                                        if (k0Var != null) {
                                            k0Var.Z1 = null;
                                        }
                                        com.google.android.gms.dynamite.f.f20941g = null;
                                    }
                                    f0 f0Var = yVar.f50974m;
                                    ?? r2 = f0Var.r;
                                    dVar4 = f0Var.f42209d.f31242k;
                                    if (dVar4 == null) {
                                        r6 = c3;
                                    } else {
                                        r6 = c3;
                                    }
                                    r2.f(r6);
                                    ((ObservableInt) f0Var.q.getF87262a()).f(f0Var.a());
                                }
                                if (yVar.L4()) {
                                    eVarQ4 = yVar.q4();
                                    eVarQ4.getClass();
                                    if (lVar.b() == null) {
                                        cVar2 = eVarQ4.x;
                                        if (cVar2 != null) {
                                            strC3 = null;
                                        } else {
                                            strC3 = null;
                                        }
                                        if (in.swiggy.android.nux.loginlimit.h.I(strC3)) {
                                            themeCategories = ThemeCategories.THEME_GOURMET;
                                        } else {
                                            themeCategories = ThemeCategories.THEME_DEFAULT;
                                        }
                                    } else {
                                        ListingCardEntity listingCardEntityB2 = lVar.b();
                                        listingCardEntityB2.getClass();
                                        it4 = ((in.swiggy.android.tejas.feature.blpathways.model.a) listingCardEntityB2).a().b().iterator();
                                        do {
                                            if (it4.hasNext()) {
                                                next3 = null;
                                                break;
                                            }
                                            next3 = it4.next();
                                        } while (!kotlin.text.x.q(((in.swiggy.android.tejas.feature.blpathways.model.c) next3).i(), lVar.a(), true));
                                        cVar = (in.swiggy.android.tejas.feature.blpathways.model.c) next3;
                                        if (cVar != null) {
                                            strC2 = cVar.c();
                                        } else {
                                            strC2 = null;
                                        }
                                        if (in.swiggy.android.nux.loginlimit.h.I(strC2)) {
                                            themeCategories = ThemeCategories.THEME_GOURMET;
                                        } else {
                                            themeCategories = ThemeCategories.THEME_DEFAULT;
                                        }
                                    }
                                    yVar.V5.f(themeCategories);
                                }
                                yVar.S4().w(lVar, yVar.L5(), yVar.c5().i(apiSource, lVar));
                                if (yVar.L4()) {
                                    listF3 = lVar.f();
                                    strA2 = lVar.a();
                                    if (strA2 == null) {
                                        strA2 = yVar.q4().c();
                                    }
                                    str3 = strA2;
                                    aVar2 = yVar.r2;
                                    if (aVar2 != null) {
                                        Intrinsics.l("cartCroutonBannerUseCase");
                                        throw null;
                                    }
                                    Object obj2 = aVar2.get();
                                    obj2.getClass();
                                    in.swiggy.android.feature.landing.croutonbanner.b bVar7 = (in.swiggy.android.feature.landing.croutonbanner.b) obj2;
                                    in.swiggy.android.feature.landing.croutonbanner.c cVarA2 = bVar7.a(listF3, new d(yVar, 19), in.swiggy.android.widget.list.label.di.a.n(yVar.E, new FoodDiscoveryFragmentViewModel$applyCartCroutonBannerConfig$state$2(0, yVar, y.class, "isMroCartSession", "isMroCartSession()Z", 0)));
                                    yVar.s2.put(str3, cVarA2);
                                    bVar7.d(CartCroutonPage.FOOD, cVarA2, str3, yVar);
                                }
                                listF = lVar.f();
                                if (listF != null) {
                                    lVar2 = lVar;
                                    bVar = bVar3;
                                    r5 = c3;
                                    r10 = r13;
                                    i2 = 3;
                                } else {
                                    lVar2 = lVar;
                                    bVar = bVar3;
                                    r5 = c3;
                                    r10 = r13;
                                    i2 = 3;
                                }
                                if (yVar.L4()) {
                                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), r10, r10, new FoodDiscoveryFragmentViewModel$initOverlayUseCase$1(yVar, r10), i2);
                                }
                                listF2 = lVar2.f();
                                if (listF2 != null) {
                                    arrayList = new ArrayList();
                                    for (Object obj3 : listF2) {
                                        if (obj3 instanceof in.swiggy.android.tejas.feature.home.transformers.d) {
                                            arrayList.add(obj3);
                                        }
                                    }
                                    dVar3 = (in.swiggy.android.tejas.feature.home.transformers.d) CollectionsKt.firstOrNull(arrayList);
                                    if (dVar3 != null) {
                                        D = r5;
                                    } else {
                                        D = r5;
                                    }
                                } else {
                                    D = r5;
                                }
                                if (yVar.q4().b(lVar2)) {
                                    in.swiggy.android.mvvm.aarch.g gVar = yVar.V1;
                                    List listF4 = lVar2.f();
                                    iVar = (in.swiggy.android.discovery.viewmodels.i) yVar.J.b;
                                    if (iVar != null) {
                                        str = "";
                                    } else {
                                        str = "";
                                    }
                                    gVar.setValue(new in.swiggy.android.commons.utils.l(new n2(listF4, str, BusinessLine.Food)));
                                } else {
                                    in.swiggy.android.mvvm.aarch.g gVar2 = yVar.V1;
                                    List listF5 = lVar2.f();
                                    iVar = (in.swiggy.android.discovery.viewmodels.i) yVar.J.b;
                                    if (iVar != null) {
                                        str = "";
                                    } else {
                                        str = "";
                                    }
                                    gVar2.setValue(new in.swiggy.android.commons.utils.l(new n2(listF5, str, BusinessLine.Food)));
                                }
                                if (lVar2.i().isEmpty()) {
                                    r4 = 1;
                                } else {
                                    dVar = yVar.e3;
                                    if (dVar != null) {
                                        Intrinsics.l("fullHomeScreenAnimationUtils");
                                        throw r10;
                                    }
                                    if (dVar.a()) {
                                        dVar2 = yVar.e3;
                                        if (dVar2 != null) {
                                            Intrinsics.l("fullHomeScreenAnimationUtils");
                                            throw r10;
                                        }
                                        r4 = 1;
                                        dVar2.b = true;
                                        yVar.S.setValue(new in.swiggy.android.commons.utils.l(new j3()));
                                    } else {
                                        r4 = 1;
                                    }
                                }
                                listI2 = lVar2.i();
                                listI2.getClass();
                                if (com.facebook.appevents.j.C(Boolean.valueOf(yVar.R4))) {
                                    it2 = listI2.iterator();
                                    do {
                                        if (it2.hasNext()) {
                                            next = r10;
                                            break;
                                        }
                                        next = it2.next();
                                    } while (!(((ListingCardEntity) next) instanceof in.swiggy.android.tejas.feature.listing.facets.model.b));
                                    if (next != 0) {
                                        r1 = r4;
                                    } else {
                                        r1 = r5;
                                    }
                                    yVar.R4 = r1;
                                }
                                if (yVar.R4) {
                                    yVar.k5().f62803d = lVar2;
                                    yVar.k5().f62801a.onNext(bVar);
                                    if (!yVar.k5().f62804e) {
                                        if (yVar.L5()) {
                                            if (yVar.U5()) {
                                                ObservableArrayList observableArrayList3 = yVar.t3;
                                                observableArrayList3.subList(yVar.K4 + r4, observableArrayList3.size()).clear();
                                                yVar.n5().l(yVar.S4, r5);
                                            } else if (yVar.S5()) {
                                                zV5 = yVar.V5(yVar.v);
                                                i3 = yVar.v;
                                                if (zV5) {
                                                    i3++;
                                                }
                                                if (i3 >= 0) {
                                                    r0 = r5;
                                                } else {
                                                    r0 = r5;
                                                }
                                                if (r0 != 0) {
                                                    j4.r(yVar.t3, i3);
                                                }
                                                yVar.n5().l(yVar.v, r5);
                                            }
                                        } else if (lVar2.e()) {
                                            cVarC5 = yVar.c5();
                                            cVarC5.getClass();
                                            if (!cVarC5.g(apiSource)) {
                                                yVar.t3.clear();
                                            }
                                        }
                                        yVar.Y3(apiSource, lVar2);
                                    }
                                } else if (yVar.k5().f62804e) {
                                    yVar.k5().f62803d = lVar2;
                                    yVar.k5().f62801a.onNext(bVar);
                                } else {
                                    observableArrayList = yVar.t3;
                                    observableInt = yVar.Q4;
                                    if (observableInt.b == 0) {
                                        observableInt.f(8);
                                    }
                                    yVar.n5().getClass();
                                    if (yVar.L5()) {
                                        if (lVar2.e()) {
                                            cVarC7 = yVar.c5();
                                            cVarC7.getClass();
                                            if (!cVarC7.g(apiSource)) {
                                                yVar.n5().j();
                                                observableArrayList.clear();
                                                z.b(yVar, 200L, new m(yVar, 27));
                                            }
                                        }
                                    } else if (lVar2.e()) {
                                        cVarC7 = yVar.c5();
                                        cVarC7.getClass();
                                        if (!cVarC7.g(apiSource)) {
                                            yVar.n5().j();
                                            observableArrayList.clear();
                                            z.b(yVar, 200L, new m(yVar, 27));
                                        }
                                    }
                                    bVarE5 = e5(lVar2.i());
                                    if (bVarE5 != null) {
                                        yVar.U4 = bVarE5.a().c();
                                    }
                                    yVar.Y3(apiSource, lVar2);
                                }
                                if (yVar.k4().f68074m) {
                                    iVar2 = yVar.f50968g.f33063g;
                                    if (iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.d) {
                                        r13 = ((in.swiggy.koordinates.addressDefaulting.models.d) iVar2).f84788a.f85041a;
                                    } else if (iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.f) {
                                        r13 = ((in.swiggy.koordinates.addressDefaulting.models.f) iVar2).f84790a.f85041a;
                                    } else if (iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.g) {
                                        r13 = ((in.swiggy.koordinates.addressDefaulting.models.g) iVar2).f84792a.f85041a;
                                    } else {
                                        r13 = r10;
                                    }
                                    z2 = iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.f;
                                    mediatorLiveData = yVar.S;
                                    if (z2) {
                                        mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new b1(iVar2)));
                                    } else {
                                        mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new z2(r13)));
                                    }
                                    yVar.k4().f68074m = r5;
                                }
                                if (!yVar.s.f64514f) {
                                    yVar.W1.setValue(Boolean.TRUE);
                                }
                                cVarC6 = yVar.c5();
                                cVarC6.getClass();
                                if (cVarC6.g(apiSource)) {
                                    yVar.S.setValue(new in.swiggy.android.commons.utils.l(new m2(in.swiggy.android.foodcommons.h.refresh_complete_sound)));
                                    ?? r3 = yVar.z5;
                                    r3.f(r5);
                                    r3.b();
                                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), r10, r10, new FoodDiscoveryFragmentViewModel$enableAnimatorAfterDelay$1(yVar, r10), i2);
                                }
                                if (yVar.L4()) {
                                    yVar.T4().n();
                                }
                                if (requestMode2.equals(RequestMode.REQUEST_MODE_TAB_CLICK.INSTANCE)) {
                                    yVar.F6();
                                    yVar.O3.f(r4);
                                }
                            }
                        } else {
                            c7 = 2;
                            c6 = 0;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        c4 = 2;
                    }
                    try {
                        ((in.swiggy.android.analytics.thirdparty.a) aVar6.b()).getClass();
                        ((in.swiggy.android.analytics.thirdparty.a) aVar6.b()).u(str4, str5, str6);
                    } catch (Throwable th4) {
                        in.swiggy.android.analytics.impl.a.i(th4);
                    }
                    try {
                        c2 = c7;
                        c3 = c6;
                        if (((in.swiggy.android.analytics.firebase.b) aVar6.c().b).f30000c) {
                            aVar6.c().H();
                            c2 = c7;
                            c3 = c6;
                        }
                    } catch (Throwable th5) {
                        in.swiggy.android.analytics.impl.a.i(th5);
                        c2 = c7;
                        c3 = c6;
                    }
                } else {
                    c2 = 2;
                    c3 = 0;
                }
            } else {
                c2 = 2;
                c3 = 0;
            }
            listingCardEntityB = lVar.b();
            strA = lVar.a();
            yVar.Y.f30522d = strA;
            requestModeArr = new RequestMode[3];
            requestModeArr[c3] = RequestMode.REQUEST_MODE_LOCATION_UPDATE.INSTANCE;
            requestModeArr[1] = RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE;
            requestModeArr[c2] = RequestMode.REQUEST_MODE_AUTO_REFRESH.INSTANCE;
            if (kotlin.collections.a0.j(requestModeArr).contains(requestMode2)) {
                yVar.B6();
            }
            if (listingCardEntityB instanceof in.swiggy.android.tejas.feature.blpathways.model.a) {
                aVar = (in.swiggy.android.tejas.feature.blpathways.model.a) listingCardEntityB;
            } else {
                aVar = null;
            }
            if (aVar != null) {
                yVar.B6();
                in.swiggy.android.blpathways.e eVarQ8 = yVar.q4();
                eVarQ8.getClass();
                eVarQ8.y = aVar;
                eVarQ8.z = strA;
                eVarQ8.e().h4(aVar, strA);
                in.swiggy.android.mndutils.theming.f.a(yVar.K4());
                eVarQ5 = yVar.q4();
                if (strA == null) {
                    eVarQ5.x = null;
                } else {
                    ObservableArrayList observableArrayList4 = eVarQ5.e().v;
                    arrayList3 = new ArrayList();
                    while (r5.hasNext()) {
                        if (obj instanceof in.swiggy.android.blpathways.viewmodel.c) {
                            arrayList3.add(obj);
                        }
                    }
                    it5 = arrayList3.iterator();
                    do {
                        if (it5.hasNext()) {
                            next4 = null;
                            break;
                        }
                        next4 = it5.next();
                    } while (!kotlin.text.x.q(((in.swiggy.android.blpathways.viewmodel.c) next4).f30751l.i(), strA, true));
                    cVar4 = (in.swiggy.android.blpathways.viewmodel.c) next4;
                    if (cVar4 != null) {
                        eVarQ5.x = cVar4;
                        in.swiggy.android.clusterwidget.masthead.d dVar6 = eVarQ5.p;
                        boolean z7 = eVarQ5.e().w.b;
                        aVar3 = eVarQ5.y;
                        if (aVar3 != null || (bVarA = aVar3.a()) == null) {
                            viewTypeE = null;
                        } else {
                            viewTypeE = bVarA.e();
                        }
                        boolean zE3 = Intrinsics.e(viewTypeE, BlPathwaysWidget.ViewType.VIEW_TYPE_VERTICAL.INSTANCE);
                        int iX5 = eVarQ5.e().X3();
                        int iU5 = eVarQ5.e().U3();
                        String strC6 = cVar4.f30751l.c();
                        strC6.getClass();
                        dVar6.b = z7;
                        dVar6.f31245c = zE3;
                        dVar6.f31247e = iX5;
                        dVar6.f31248f = iU5;
                        dVar6.f31249g = strC6;
                        eVarQ5.e().R3(cVar4);
                        in.swiggy.android.blpathways.cache.d dVarD2 = eVarQ5.d();
                        dVarD2.getClass();
                        cVar4.r = dVarD2.f30541f;
                        cVar4.q = dVarD2.f30542g;
                        cVar4.s = dVarD2.f30543h;
                        cVar4.u = null;
                        eVarQ5.d().d(cVar4);
                    }
                }
                yVar.q4().h();
                in.swiggy.android.clusterwidget.masthead.d dVarO5 = yVar.o4();
                boolean z8 = yVar.q4().e().w.b;
                boolean zE4 = Intrinsics.e(aVar.a().e(), BlPathwaysWidget.ViewType.VIEW_TYPE_VERTICAL.INSTANCE);
                int iX6 = yVar.q4().e().X3();
                int iU6 = yVar.q4().e().U3();
                cVar5 = yVar.q4().x;
                if (cVar5 != null || (cVar6 = cVar5.f30751l) == null || (strC4 = cVar6.c()) == null) {
                    strC4 = "";
                }
                dVarO5.b = z8;
                dVarO5.f31245c = zE4;
                dVarO5.f31247e = iX6;
                dVarO5.f31248f = iU6;
                dVarO5.f31249g = strC4;
                if (!yVar.q4().e().w.b) {
                    k0Var = yVar.g2;
                    if (k0Var != null) {
                        k0Var.Z1 = null;
                    }
                    com.google.android.gms.dynamite.f.f20941g = null;
                }
                f0 f0Var2 = yVar.f50974m;
                ?? r7 = f0Var2.r;
                dVar4 = f0Var2.f42209d.f31242k;
                if (dVar4 == null && dVar4.c()) {
                    r6 = 1;
                } else {
                    r6 = c3;
                }
                r7.f(r6);
                ((ObservableInt) f0Var2.q.getF87262a()).f(f0Var2.a());
            }
            if (yVar.L4()) {
                eVarQ4 = yVar.q4();
                eVarQ4.getClass();
                if (lVar.b() == null) {
                    cVar2 = eVarQ4.x;
                    if (cVar2 != null || (cVar3 = cVar2.f30751l) == null) {
                        strC3 = null;
                    } else {
                        strC3 = cVar3.c();
                    }
                    if (in.swiggy.android.nux.loginlimit.h.I(strC3)) {
                        themeCategories = ThemeCategories.THEME_GOURMET;
                    } else {
                        themeCategories = ThemeCategories.THEME_DEFAULT;
                    }
                } else {
                    ListingCardEntity listingCardEntityB3 = lVar.b();
                    listingCardEntityB3.getClass();
                    it4 = ((in.swiggy.android.tejas.feature.blpathways.model.a) listingCardEntityB3).a().b().iterator();
                    do {
                        if (it4.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it4.next();
                    } while (!kotlin.text.x.q(((in.swiggy.android.tejas.feature.blpathways.model.c) next3).i(), lVar.a(), true));
                    cVar = (in.swiggy.android.tejas.feature.blpathways.model.c) next3;
                    if (cVar != null) {
                        strC2 = cVar.c();
                    } else {
                        strC2 = null;
                    }
                    if (in.swiggy.android.nux.loginlimit.h.I(strC2)) {
                        themeCategories = ThemeCategories.THEME_GOURMET;
                    } else {
                        themeCategories = ThemeCategories.THEME_DEFAULT;
                    }
                }
                yVar.V5.f(themeCategories);
            }
            yVar.S4().w(lVar, yVar.L5(), yVar.c5().i(apiSource, lVar));
            if (yVar.L4()) {
                listF3 = lVar.f();
                strA2 = lVar.a();
                if (strA2 == null) {
                    strA2 = yVar.q4().c();
                }
                str3 = strA2;
                aVar2 = yVar.r2;
                if (aVar2 != null) {
                    Intrinsics.l("cartCroutonBannerUseCase");
                    throw null;
                }
                Object obj4 = aVar2.get();
                obj4.getClass();
                in.swiggy.android.feature.landing.croutonbanner.b bVar8 = (in.swiggy.android.feature.landing.croutonbanner.b) obj4;
                in.swiggy.android.feature.landing.croutonbanner.c cVarA3 = bVar8.a(listF3, new d(yVar, 19), in.swiggy.android.widget.list.label.di.a.n(yVar.E, new FoodDiscoveryFragmentViewModel$applyCartCroutonBannerConfig$state$2(0, yVar, y.class, "isMroCartSession", "isMroCartSession()Z", 0)));
                yVar.s2.put(str3, cVarA3);
                bVar8.d(CartCroutonPage.FOOD, cVarA3, str3, yVar);
            }
            listF = lVar.f();
            if (listF != null || listF.isEmpty()) {
                lVar2 = lVar;
                bVar = bVar3;
                r5 = c3;
                r10 = r13;
                i2 = 3;
            } else {
                Long lJ = lVar.j();
                String strH2 = lVar.h();
                String strA3 = lVar.a();
                MediatorLiveData mediatorLiveData2 = yVar.S;
                yVar.s4();
                in.swiggy.android.feature.homevideopopup.c cVar7 = yVar.J2;
                if (cVar7 == null) {
                    Intrinsics.l("videoDataManager");
                    throw null;
                }
                in.swiggy.android.fragments.p004dynamicwidget.k kVar = yVar.K2;
                if (kVar == null) {
                    Intrinsics.l("dynamicWidgetDataManger");
                    throw null;
                }
                in.swiggy.android.feature.dbbpopup.datamanager.d dVar7 = yVar.M2;
                if (dVar7 == null) {
                    Intrinsics.l("bottomBarPopupDataManager");
                    throw null;
                }
                in.swiggy.android.discovery.permissions.pushnotification.a aVar7 = yVar.L2;
                if (aVar7 == null) {
                    Intrinsics.l("multiCTAPopUpWidgetDataManager");
                    throw null;
                }
                SharedPreferences sharedPreferences = yVar.f50965d;
                in.swiggy.android.overlay.handler.b bVarW4 = yVar.W4();
                yVar.W4();
                String str7 = strH2 != null ? strH2 : "null";
                in.swiggy.android.feature.splash.a aVar8 = yVar.I2;
                if (aVar8 == null) {
                    Intrinsics.l("splashDataManager");
                    throw null;
                }
                bVar = bVar3;
                in.swiggy.android.feature.home.c cVar8 = new in.swiggy.android.feature.home.c(listF, cVar7, kVar, dVar7, aVar7, mediatorLiveData2, sharedPreferences, bVarW4, this, 1, lJ, str7, aVar8, BusinessLine.Food, false, 32800);
                yVar = this;
                in.swiggy.android.blpathways.cache.d dVarD3 = yVar.q4().d();
                if (strA3 == null || (cVarA = dVarD3.a(strA3)) == null) {
                    dVarD3.f30543h = cVar8;
                } else {
                    cVarA.s = cVar8;
                    dVarD3.b(cVarA);
                }
                in.swiggy.android.discovery.viewmodels.i iVar4 = (in.swiggy.android.discovery.viewmodels.i) yVar.J.b;
                if (iVar4 != null) {
                    iVar4.p(listF);
                }
                List list = listF;
                Iterator it7 = list.iterator();
                do {
                    if (!it7.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it7.next();
                } while (!(((HomeConfig) next2) instanceof in.swiggy.android.tejas.feature.home.model.b));
                in.swiggy.android.tejas.feature.home.model.b bVar9 = next2 instanceof in.swiggy.android.tejas.feature.home.model.b ? (in.swiggy.android.tejas.feature.home.model.b) next2 : null;
                if (bVar9 != null) {
                    yVar.n4().b(bVar9);
                }
                in.swiggy.android.feature.header.e eVarG4 = yVar.G4();
                boolean z9 = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
                f0 f0Var3 = yVar.f50974m;
                in.swiggy.android.discovery.category.p pVar = (in.swiggy.android.discovery.category.p) yVar.v6.getF87262a();
                String isEnabled = pVar != null ? pVar.getIsEnabled() : null;
                r5 = 0;
                r5 = 0;
                boolean zO = com.facebook.appevents.j.O(isEnabled, false);
                yVar.s4();
                boolean zD = in.swiggy.android.discovery.pageviewmodels.n.d(f0Var3, zO, yVar.f50965d, yVar.f50971j);
                if (!eVarG4.b()) {
                    eVarG4.f48918a.f48909e = zD;
                }
                yVar.V3(yVar.f50968g.f33063g);
                yVar.G4().c(listF, BusinessLine.Food, in.swiggy.android.menu.header.s.x(apiSource));
                lVar2 = lVar;
                if (yVar.q4().b(lVar2) || !yVar.q4().e().w.b) {
                    requestMode2 = requestMode;
                    if (!requestMode2.equals(RequestMode.REQUEST_MODE_TAB_CLICK.INSTANCE)) {
                        apiSource = apiSource;
                        str2 = null;
                        i2 = 3;
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), null, null, new FoodDiscoveryFragmentViewModel$handleHomeConfigData$1(yVar, listF, apiSource, null), 3);
                    }
                    if (!yVar.h6 && !requestMode2.equals(RequestMode.REQUEST_MODE_TAB_CLICK.INSTANCE)) {
                        arrayList2 = new ArrayList();
                        for (Object obj5 : list) {
                            if (obj5 instanceof in.swiggy.android.tejas.feature.header.model.c) {
                                arrayList2.add(obj5);
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            z3 = false;
                            break;
                        }
                        it3 = arrayList2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (((in.swiggy.android.tejas.feature.header.model.c) it3.next()).d() != null) {
                                    z3 = true;
                                    break;
                                }
                            } else {
                                z3 = false;
                                break;
                            }
                        }
                        yVar.T1.setValue(new in.swiggy.android.commons.utils.l(new m0(new c(yVar, Boolean.valueOf(z3).equals(Boolean.TRUE)))));
                    }
                    observableBoolean = yVar.K5;
                    cVarI4 = yVar.I4();
                    if (cVarI4 != null) {
                        zK = cVarI4.k();
                    } else {
                        zK = false;
                    }
                    observableBoolean.f(zK);
                    if (observableBoolean.b) {
                        mediatorLiveData2.setValue(new in.swiggy.android.commons.utils.l(j0.f57304a));
                        ObservableField observableField = yVar.L5;
                        cVarI5 = yVar.I4();
                        if (cVarI5 != null || (eVar4 = cVarI5.p) == null) {
                            strC = str2;
                        } else {
                            strC = eVar4.c();
                        }
                        observableField.f(strC);
                        ObservableField observableField2 = yVar.M5;
                        cVarI6 = yVar.I4();
                        if (cVarI6 != null || (eVar3 = cVarI6.p) == null) {
                            strB = str2;
                        } else {
                            strB = eVar3.b();
                        }
                        observableField2.f(strB);
                        ObservableField observableField3 = yVar.N5;
                        in.swiggy.android.commons.utils.contextservice.c cVarT4 = yVar.t4();
                        int iIntValue = ((Number) yVar.P5.getF87262a()).intValue();
                        int iIntValue2 = ((Number) yVar.P5.getF87262a()).intValue();
                        cVarI7 = yVar.I4();
                        if (cVarI7 != null || (eVar2 = cVarI7.p) == null) {
                            strD = str2;
                        } else {
                            strD = eVar2.d();
                        }
                        observableField3.f(in.swiggy.android.commons.utils.contextservice.c.l(cVarT4, iIntValue, iIntValue2, strD, null, 56));
                        cVarI8 = yVar.I4();
                        if (cVarI8 != null || (eVar = cVarI8.p) == null) {
                            E = str2;
                        } else {
                            E = eVar.e();
                        }
                        yVar.O5 = E;
                    }
                    if (yVar.q4().b(lVar2)) {
                        yVar.T4().f(listF, false);
                        r10 = str2;
                    } else {
                        r10 = str2;
                        if (!yVar.q4().e().w.b) {
                            yVar.T4().f(listF, false);
                            r10 = str2;
                        }
                    }
                } else {
                    requestMode2 = requestMode;
                }
                str2 = null;
                i2 = 3;
                if (!yVar.h6) {
                    arrayList2 = new ArrayList();
                    while (r0.hasNext()) {
                        if (obj5 instanceof in.swiggy.android.tejas.feature.header.model.c) {
                            arrayList2.add(obj5);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        z3 = false;
                        break;
                    }
                    it3 = arrayList2.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (((in.swiggy.android.tejas.feature.header.model.c) it3.next()).d() != null) {
                                z3 = true;
                                break;
                            }
                        } else {
                            z3 = false;
                            break;
                        }
                    }
                    yVar.T1.setValue(new in.swiggy.android.commons.utils.l(new m0(new c(yVar, Boolean.valueOf(z3).equals(Boolean.TRUE)))));
                }
                observableBoolean = yVar.K5;
                cVarI4 = yVar.I4();
                if (cVarI4 != null) {
                    zK = cVarI4.k();
                } else {
                    zK = false;
                }
                observableBoolean.f(zK);
                if (observableBoolean.b) {
                    mediatorLiveData2.setValue(new in.swiggy.android.commons.utils.l(j0.f57304a));
                    ObservableField observableField4 = yVar.L5;
                    cVarI5 = yVar.I4();
                    if (cVarI5 != null) {
                        strC = str2;
                    } else {
                        strC = str2;
                    }
                    observableField4.f(strC);
                    ObservableField observableField5 = yVar.M5;
                    cVarI6 = yVar.I4();
                    if (cVarI6 != null) {
                        strB = str2;
                    } else {
                        strB = str2;
                    }
                    observableField5.f(strB);
                    ObservableField observableField6 = yVar.N5;
                    in.swiggy.android.commons.utils.contextservice.c cVarT5 = yVar.t4();
                    int iIntValue3 = ((Number) yVar.P5.getF87262a()).intValue();
                    int iIntValue4 = ((Number) yVar.P5.getF87262a()).intValue();
                    cVarI7 = yVar.I4();
                    if (cVarI7 != null) {
                        strD = str2;
                    } else {
                        strD = str2;
                    }
                    observableField6.f(in.swiggy.android.commons.utils.contextservice.c.l(cVarT5, iIntValue3, iIntValue4, strD, null, 56));
                    cVarI8 = yVar.I4();
                    if (cVarI8 != null) {
                        E = str2;
                    } else {
                        E = str2;
                    }
                    yVar.O5 = E;
                }
                if (yVar.q4().b(lVar2)) {
                    r10 = str2;
                    if (!yVar.q4().e().w.b) {
                        yVar.T4().f(listF, false);
                        r10 = str2;
                    }
                } else {
                    yVar.T4().f(listF, false);
                    r10 = str2;
                }
            }
            if (yVar.L4()) {
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), r10, r10, new FoodDiscoveryFragmentViewModel$initOverlayUseCase$1(yVar, r10), i2);
            }
            listF2 = lVar2.f();
            if (listF2 != null) {
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (obj3 instanceof in.swiggy.android.tejas.feature.home.transformers.d) {
                        arrayList.add(obj3);
                    }
                }
                dVar3 = (in.swiggy.android.tejas.feature.home.transformers.d) CollectionsKt.firstOrNull(arrayList);
                if (dVar3 != null || (listB = dVar3.b()) == null) {
                    D = r5;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj6 : listB) {
                        if (obj6 instanceof BottomBarEntity) {
                            arrayList4.add(obj6);
                        }
                    }
                    D = com.facebook.appevents.j.D(r5, Integer.valueOf(arrayList4.size()));
                }
            } else {
                D = r5;
            }
            if ((yVar.q4().b(lVar2) || D != 0) && lVar2.e() && !yVar.L5()) {
                in.swiggy.android.mvvm.aarch.g gVar3 = yVar.V1;
                List listF6 = lVar2.f();
                iVar = (in.swiggy.android.discovery.viewmodels.i) yVar.J.b;
                if (iVar != null || (str = iVar.s0) == null) {
                    str = "";
                }
                gVar3.setValue(new in.swiggy.android.commons.utils.l(new n2(listF6, str, BusinessLine.Food)));
            }
            if (lVar2.i().isEmpty()) {
                r4 = 1;
            } else {
                dVar = yVar.e3;
                if (dVar != null) {
                    Intrinsics.l("fullHomeScreenAnimationUtils");
                    throw r10;
                }
                if (dVar.a()) {
                    dVar2 = yVar.e3;
                    if (dVar2 != null) {
                        Intrinsics.l("fullHomeScreenAnimationUtils");
                        throw r10;
                    }
                    r4 = 1;
                    dVar2.b = true;
                    yVar.S.setValue(new in.swiggy.android.commons.utils.l(new j3()));
                } else {
                    r4 = 1;
                }
            }
            listI2 = lVar2.i();
            listI2.getClass();
            if (com.facebook.appevents.j.C(Boolean.valueOf(yVar.R4))) {
                it2 = listI2.iterator();
                do {
                    if (it2.hasNext()) {
                        next = r10;
                        break;
                    }
                    next = it2.next();
                } while (!(((ListingCardEntity) next) instanceof in.swiggy.android.tejas.feature.listing.facets.model.b));
                if (next != 0) {
                    r1 = r4;
                } else {
                    r1 = r5;
                }
                yVar.R4 = r1;
            }
            if (yVar.R4) {
                yVar.k5().f62803d = lVar2;
                yVar.k5().f62801a.onNext(bVar);
                if (!yVar.k5().f62804e) {
                    if (yVar.L5()) {
                        if (yVar.U5()) {
                            ObservableArrayList observableArrayList5 = yVar.t3;
                            observableArrayList5.subList(yVar.K4 + r4, observableArrayList5.size()).clear();
                            yVar.n5().l(yVar.S4, r5);
                        } else if (yVar.S5()) {
                            zV5 = yVar.V5(yVar.v);
                            i3 = yVar.v;
                            if (zV5) {
                                i3++;
                            }
                            if (i3 >= 0 || i3 > yVar.t3.size()) {
                                r0 = r5;
                            } else {
                                r0 = r4;
                            }
                            if (r0 != 0) {
                                j4.r(yVar.t3, i3);
                            }
                            yVar.n5().l(yVar.v, r5);
                        }
                    } else if (lVar2.e() && yVar.L4()) {
                        cVarC5 = yVar.c5();
                        cVarC5.getClass();
                        if (!cVarC5.g(apiSource)) {
                            yVar.t3.clear();
                        }
                    }
                    yVar.Y3(apiSource, lVar2);
                }
            } else if (yVar.k5().f62804e) {
                observableArrayList = yVar.t3;
                observableInt = yVar.Q4;
                if (observableInt.b == 0) {
                    observableInt.f(8);
                }
                yVar.n5().getClass();
                if (yVar.L5() || yVar.w4().f43197a.f61615l != null) {
                    if (lVar2.e() && yVar.L4()) {
                        cVarC7 = yVar.c5();
                        cVarC7.getClass();
                        if (!cVarC7.g(apiSource)) {
                            yVar.n5().j();
                            observableArrayList.clear();
                            z.b(yVar, 200L, new m(yVar, 27));
                        }
                    }
                } else if (yVar.U5() && apiSource == ApiSource.Filters && observableArrayList.size() > 0 && (i4 = yVar.S4) > -1 && i4 < observableArrayList.size()) {
                    if (yVar.J5()) {
                        Object objW = CollectionsKt.W(yVar.T4, observableArrayList);
                        ?? r14 = objW instanceof in.swiggy.android.discovery.viewmodels.e ? (in.swiggy.android.discovery.viewmodels.e) objW : r10;
                        if (((r14 == 0 || (bVar2 = r14.l2) == null || (aVarA = bVar2.a()) == null) ? r10 : aVarA.o()) == UIType.SWIGGY_AI) {
                            i5 = yVar.T4;
                        } else {
                            i5 = yVar.S4;
                        }
                    } else {
                        i5 = yVar.S4;
                    }
                    z.a(yVar, new r(yVar, i5, r4));
                } else if (yVar.S5()) {
                    boolean zV6 = yVar.V5(yVar.v);
                    int i6 = yVar.v;
                    if (zV6) {
                        i6++;
                    }
                    if (i6 >= 0 && i6 <= observableArrayList.size()) {
                        z.a(yVar, new r(yVar, i6, 2));
                    }
                }
                bVarE5 = e5(lVar2.i());
                if (bVarE5 != null) {
                    yVar.U4 = bVarE5.a().c();
                }
                yVar.Y3(apiSource, lVar2);
            } else {
                yVar.k5().f62803d = lVar2;
                yVar.k5().f62801a.onNext(bVar);
            }
            if (yVar.k4().f68074m) {
                iVar2 = yVar.f50968g.f33063g;
                if (iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.d) {
                    r13 = ((in.swiggy.koordinates.addressDefaulting.models.d) iVar2).f84788a.f85041a;
                } else if (iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.f) {
                    r13 = ((in.swiggy.koordinates.addressDefaulting.models.f) iVar2).f84790a.f85041a;
                } else if (iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.g) {
                    r13 = ((in.swiggy.koordinates.addressDefaulting.models.g) iVar2).f84792a.f85041a;
                } else {
                    r13 = r10;
                }
                z2 = iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.f;
                mediatorLiveData = yVar.S;
                if (z2) {
                    mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new b1(iVar2)));
                } else {
                    mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new z2(r13)));
                }
                yVar.k4().f68074m = r5;
            }
            if (!yVar.s.f64514f) {
                yVar.W1.setValue(Boolean.TRUE);
            }
            cVarC6 = yVar.c5();
            cVarC6.getClass();
            if (cVarC6.g(apiSource)) {
                yVar.S.setValue(new in.swiggy.android.commons.utils.l(new m2(in.swiggy.android.foodcommons.h.refresh_complete_sound)));
                ?? r8 = yVar.z5;
                r8.f(r5);
                r8.b();
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(yVar), r10, r10, new FoodDiscoveryFragmentViewModel$enableAnimatorAfterDelay$1(yVar, r10), i2);
            }
            if (yVar.L4() && !yVar.L5() && yVar.T4().q(lVar2.f()) && (yVar.q4().b(lVar2) || !yVar.q4().e().w.b)) {
                yVar.T4().n();
            }
            if (requestMode2.equals(RequestMode.REQUEST_MODE_TAB_CLICK.INSTANCE)) {
                yVar.F6();
                yVar.O3.f(r4);
            }
        }
    }

    public final void z6() {
        u1 u1Var = this.c4;
        if (u1Var != null) {
            if (u1Var.isCancelled()) {
                u1Var = null;
            }
            if (u1Var != null) {
                u1Var.e(null);
            }
        }
        in.swiggy.android.blpathways.e eVarQ4 = q4();
        in.swiggy.android.blpathways.cache.d dVarD = eVarQ4.d();
        in.swiggy.android.blpathways.viewmodel.c cVar = eVarQ4.x;
        if (cVar == null) {
            dVarD.f30541f = true;
        } else {
            dVarD.getClass();
            cVar.r = true;
        }
        w4().f43197a.g();
        int i2 = this.S4;
        in.swiggy.android.discovery.renderer.a aVar = this.a5;
        if (aVar != null) {
            aVar.o(i2);
        }
        in.swiggy.android.food.utils.m mVarO5 = o5();
        if (!mVarO5.f51106c) {
            mVarO5.k(false);
        } else {
            if (mVarO5.r && mVarO5.f51115l.b) {
                return;
            }
            mVarO5.k(false);
        }
    }
}
