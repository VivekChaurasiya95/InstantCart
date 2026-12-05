package in.swiggy.android.discovery.usecases;

import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.deeplinks.processor.DiscoveryScreenLinkProcessor;
import in.swiggy.android.discovery.instamart.InstamartL2PageType;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery_kit.CollectionType;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.doutils.DineoutMnDPage;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.instamart.models.InstamartMnDPage;
import in.swiggy.android.instamart.utils.InstamartCacheMissReason;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mndutils.navigation.a4;
import in.swiggy.android.mndutils.navigation.h3;
import in.swiggy.android.mndutils.navigation.j2;
import in.swiggy.android.mndutils.navigation.k2;
import in.swiggy.android.mndutils.navigation.k4;
import in.swiggy.android.mndutils.navigation.m2;
import in.swiggy.android.mndutils.navigation.m3;
import in.swiggy.android.mndutils.navigation.m4;
import in.swiggy.android.mndutils.navigation.n2;
import in.swiggy.android.mndutils.navigation.o4;
import in.swiggy.android.mndutils.navigation.t2;
import in.swiggy.android.mndutils.navigation.t3;
import in.swiggy.android.mndutils.navigation.w2;
import in.swiggy.android.mndutils.navigation.z2;
import in.swiggy.android.splashrevamped.SplashInstrumentationEvent;
import in.swiggy.android.tejas.commons.cache.CacheEvaluateResponseInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GridSkuCollectionsSection;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarBackgroundDetails;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.IconOpacity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.StrokeDetails;
import in.swiggy.android.tejas.commons.feature.events.grid.model.ContainerWithElementsV2Entity;
import in.swiggy.android.tejas.commons.feature.home.model.ListingCard;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarItem;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor;
import in.swiggy.android.tejas.commons.listing.grid.model.ImageWidgetType;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.widgets.model.NudgeListingCardEntity;
import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;
import in.swiggy.android.tejas.feature.instamart.pathways.model.LoaderAnimationStats;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayData;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListType;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionRequest;
import in.swiggy.android.tejas.im.clustercard.data.ClusterCardContainerEntity;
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
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class o0 extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.discovery.itemremover.a {
    public static final AtomicBoolean T4 = new AtomicBoolean(false);
    public final MediatorLiveData A;
    public dagger.a A0;
    public dagger.a A1;
    public final in.swiggy.android.dineout.viewmodels.rdp.a A2;
    public final ObservableBoolean A3;
    public final ObservableBoolean A4;
    public final MediatorLiveData B;
    public in.swiggy.android.feature.scenes.viewmodel.b B2;
    public boolean B3;
    public final ObservableInt B4;
    public final MediatorLiveData C;
    public dagger.a C0;
    public in.swiggy.android.repositories.listing.d C1;
    public final ObservableField C2;
    public LambdaSubscriber C3;
    public final ObservableInt C4;
    public final MediatorLiveData D;
    public final ObservableField D2;
    public String D3;
    public final ObservableInt D4;
    public final Lazy E;
    public final ObservableBoolean E2;
    public LinkedHashMap E3;
    public final ObservableInt E4;
    public dagger.a F;
    public final Lazy F2;
    public String F3;
    public final ObservableBoolean F4;
    public in.swiggy.android.discovery.utils.cache.f G;
    public final ObservableInt G2;
    public String G3;
    public final ObservableInt G4;
    public in.swiggy.android.discovery.instamart.b H;
    public final Lazy H2;
    public String H3;
    public final d0 H4;
    public in.swiggy.android.analytics.impl.a I;
    public boolean I2;
    public final ObservableBoolean I3;
    public final Lazy I4;
    public dagger.a J;
    public int J2;
    public final Lazy J3;
    public final in.swiggy.android.mndutils.m J4;
    public dagger.a K;
    public kotlinx.coroutines.u1 K2;
    public final Lazy K3;
    public final Lazy K4;
    public FilterUiType L;
    public final in.swiggy.android.mvvm.aarch.g L2;
    public final Lazy L3;
    public final Lazy L4;
    public in.swiggy.android.discovery.reorder.p M;
    public final Lazy M2;
    public final Lazy M3;
    public dagger.b M4;
    public in.swiggy.android.itemcollection.quicks.analytics.a N;
    public final HashMap N2;
    public final in.swiggy.android.listingkit.c N3;
    public final Lazy N4;
    public in.swiggy.android.repositories.interfaces.a O;
    public in.swiggy.android.tejas.feature.listing.l O2;
    public final ObservableBoolean O3;
    public final Lazy O4;
    public dagger.a P;
    public final Lazy P2;
    public final String P3;
    public ArrayList P4;
    public dagger.a Q;
    public final Lazy Q2;
    public int Q3;
    public h0 Q4;
    public dagger.b R;
    public final HashMap R2;
    public int R3;
    public MutableLiveData R4;
    public dagger.b S;
    public int S2;
    public final int S3;
    public final m0 S4;
    public dagger.b T;
    public in.swiggy.android.analytics.interfaces.a T1;
    public final Lazy T2;
    public final ObservableInt T3;
    public dagger.b U;
    public in.swiggy.android.discovery.reorder.n U1;
    public final Lazy U2;
    public final Lazy U3;
    public dagger.b V;
    public dagger.a V1;
    public final Lazy V2;
    public kotlinx.coroutines.u1 V3;
    public dagger.b W;
    public dagger.a W1;
    public final ObservableBoolean W2;
    public kotlinx.coroutines.u1 W3;
    public dagger.b X;
    public in.swiggy.android.splashcommon.b X1;
    public final in.swiggy.android.doutils.viewmodels.b X2;
    public boolean X3;
    public in.swiggy.android.mvvm.services.k Y;
    public dagger.a Y1;
    public in.swiggy.android.viewmodelfactoryutils.error.e Y2;
    public final ObservableField Y3;
    public in.swiggy.android.instamart.repository.k Z;
    public dagger.a Z1;
    public in.swiggy.android.viewmodelfactoryutils.error.c Z2;
    public final Lazy Z3;
    public in.swiggy.android.discovery.models.d a2;
    public final io.reactivex.disposables.a a3;
    public final ObservableBoolean a4;
    public in.swiggy.android.discovery.pageskeleton.datamanager.b b2;
    public final z1 b3;
    public final ObservableBoolean b4;
    public in.swiggy.android.instamart.repository.a c0;
    public s c1;
    public dagger.a c2;
    public final Lazy c3;
    public boolean c4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f42908d;
    public dagger.a d2;
    public in.swiggy.android.doutils.factories.a d3;
    public final Lazy d4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y0 f42909e;
    public dagger.a e1;
    public dagger.a e2;
    public in.swiggy.android.viewmodelfactoryutils.error.g e3;
    public final in.swiggy.android.viewutils.k e4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f42910f;
    public dagger.a f2;
    public LambdaSubscriber f3;
    public final Lazy f4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f42911g;
    public SharedPreferences g1;
    public in.swiggy.android.doutils.viewmodels.a g2;
    public final ObservableBoolean g3;
    public final in.swiggy.android.commonsui.utils.a g4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.discovery.backToTop.c f42912h;
    public dagger.a h2;
    public boolean h3;
    public final Lazy h4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.couponlessoffers.usecases.a f42913i;
    public dagger.a i2;
    public final ObservableBoolean i3;
    public final ObservableField i4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.clusterwidget.masthead.i f42914j;
    public dagger.a j2;
    public final ObservableBoolean j3;
    public final io.ktor.client.plugins.api.c j4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.a f42915k;
    public in.swiggy.android.deeplink.interfaces.b k2;
    public final ObservableBoolean k3;
    public final z0 k4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableArrayList f42916l;
    public dagger.a l2;
    public final ObservableBoolean l3;
    public final in.swiggy.android.mxn.grid.helpers.f l4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.clusterwidget.usecase.a f42917m;
    public Set m2;
    public final u m3;
    public dagger.b m4;
    public final in.swiggy.android.clusterwidget.themedCluster.b n;
    public boolean n2;
    public final ObservableBoolean n3;
    public String n4;
    public final in.swiggy.android.imCart.y o;
    public boolean o2;
    public final ObservableField o3;
    public final Lazy o4;
    public final kotlinx.coroutines.d0 p;
    public dagger.a p0;
    public dagger.a p1;
    public final ObservableBoolean p2;
    public final ObservableBoolean p3;
    public final in.swiggy.android.pagination.d p4;
    public final in.swiggy.android.discovery.helpers.c q;
    public final ObservableField q2;
    public final ObservableBoolean q3;
    public final ObservableBoolean q4;
    public final in.swiggy.android.discovery.pageviewmodels.f0 r;
    public final boolean r2;
    public final ObservableBoolean r3;
    public final ObservableBoolean r4;
    public final ThemeType s;
    public final ObservableField s2;
    public final ObservableBoolean s3;
    public final ObservableField s4;
    public final dagger.a t;
    public boolean t2;
    public final ObservableBoolean t3;
    public final ObservableBoolean t4;
    public final in.swiggy.android.commonsui.lifecycle.a u;
    public boolean u2;
    public final ObservableBoolean u3;
    public final ObservableBoolean u4;
    public final in.swiggy.android.mxn.feature.habitforming.j v;
    public InstamartCacheMissReason v2;
    public int v3;
    public final ObservableBoolean v4;
    public final in.swiggy.android.mndutils.theming.f w;
    public boolean w2;
    public int w3;
    public final ObservableBoolean w4;
    public final b2 x;
    public in.swiggy.android.mxn.grid.viewmodels.utils.a x1;
    public boolean x2;
    public int x3;
    public final ObservableBoolean x4;
    public final in.swiggy.android.discovery.pageviewmodels.d y;
    public in.swiggy.android.itemcollection.quicks.analytics.a y1;
    public boolean y2;
    public final ObservableBoolean y3;
    public final ObservableBoolean y4;
    public boolean z;
    public boolean z2;
    public g0 z3;
    public final ObservableBoolean z4;

    public o0(q qVar, y0 y0Var, in.swiggy.android.commons.utils.contextservice.c cVar, IFeatureFlags iFeatureFlags, in.swiggy.android.discovery.backToTop.c cVar2, in.swiggy.android.couponlessoffers.usecases.a aVar, in.swiggy.android.clusterwidget.masthead.i iVar, dagger.a aVar2, ObservableArrayList observableArrayList, in.swiggy.android.clusterwidget.usecase.a aVar3, in.swiggy.android.clusterwidget.themedCluster.b bVar, in.swiggy.android.imCart.y yVar, kotlinx.coroutines.d0 d0Var, in.swiggy.android.discovery.helpers.c cVar3, in.swiggy.android.discovery.pageviewmodels.f0 f0Var, ThemeType themeType, dagger.a aVar4, in.swiggy.android.commonsui.lifecycle.a aVar5, in.swiggy.android.mxn.feature.habitforming.j jVar, in.swiggy.android.mndutils.theming.f fVar, b2 b2Var, in.swiggy.android.discovery.pageviewmodels.d dVar) {
        qVar.getClass();
        aVar.getClass();
        iVar.getClass();
        observableArrayList.getClass();
        aVar3.getClass();
        bVar.getClass();
        yVar.getClass();
        d0Var.getClass();
        cVar3.getClass();
        f0Var.getClass();
        themeType.getClass();
        aVar4.getClass();
        fVar.getClass();
        this.f42908d = qVar;
        this.f42909e = y0Var;
        this.f42910f = cVar;
        this.f42911g = iFeatureFlags;
        this.f42912h = cVar2;
        this.f42913i = aVar;
        this.f42914j = iVar;
        this.f42915k = aVar2;
        this.f42916l = observableArrayList;
        this.f42917m = aVar3;
        this.n = bVar;
        this.o = yVar;
        this.p = d0Var;
        this.q = cVar3;
        this.r = f0Var;
        this.s = themeType;
        this.t = aVar4;
        this.u = aVar5;
        this.v = jVar;
        this.w = fVar;
        this.x = b2Var;
        this.y = dVar;
        int i2 = 1;
        this.z = true;
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this.A = mediatorLiveData;
        this.B = mediatorLiveData;
        MediatorLiveData mediatorLiveData2 = new MediatorLiveData();
        this.C = mediatorLiveData2;
        this.D = mediatorLiveData2;
        this.E = LazyKt.lazy(new e0(this, i2));
        this.m2 = new HashSet();
        int i3 = 0;
        this.p2 = new ObservableBoolean(false);
        this.q2 = new ObservableField();
        this.r2 = qVar.w();
        this.s2 = new ObservableField();
        this.v2 = InstamartCacheMissReason.PRECACHE_NOT_TRIGGERED;
        this.y2 = true;
        this.A2 = new in.swiggy.android.dineout.viewmodels.rdp.a();
        this.C2 = new ObservableField();
        this.D2 = new ObservableField();
        this.E2 = new ObservableBoolean(false);
        this.F2 = LazyKt.lazy(new e0(this, 6));
        this.G2 = new ObservableInt(-1);
        int i4 = 14;
        this.H2 = LazyKt.lazy(new e0(this, i4));
        in.swiggy.android.mvvm.aarch.g gVar = new in.swiggy.android.mvvm.aarch.g();
        this.L2 = gVar;
        this.M2 = LazyKt.lazy(new e0(this, 16));
        this.N2 = new HashMap();
        this.P2 = LazyKt.lazy(new in.swiggy.android.discovery.fragment.c(22));
        this.Q2 = LazyKt.lazy(new e0(this, 17));
        this.R2 = new HashMap();
        this.T2 = LazyKt.lazy(new e0(this, 18));
        this.U2 = LazyKt.lazy(new e0(this, 19));
        this.V2 = LazyKt.lazy(new e0(this, 20));
        this.W2 = new ObservableBoolean(false);
        this.X2 = new in.swiggy.android.doutils.viewmodels.b();
        this.a3 = new io.reactivex.disposables.a();
        this.b3 = new z1();
        this.c3 = LazyKt.lazy(new in.swiggy.android.discovery.fragment.c(23));
        this.g3 = new ObservableBoolean(true);
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.i3 = observableBoolean;
        this.j3 = new ObservableBoolean(false);
        this.k3 = new ObservableBoolean(false);
        this.l3 = new ObservableBoolean(false);
        this.m3 = new u(this, i2);
        this.n3 = new ObservableBoolean(l5());
        this.o3 = new ObservableField(Integer.valueOf(in.swiggy.android.dish.dishviewmodels.s.R(qVar) ? in.swiggy.android.dls.g.brightBlue : in.swiggy.android.foodcommons.b.bottom_bar_selected_color));
        this.p3 = new ObservableBoolean(false);
        this.q3 = new ObservableBoolean(false);
        this.r3 = new ObservableBoolean(false);
        this.s3 = new ObservableBoolean(false);
        this.t3 = new ObservableBoolean(false);
        this.u3 = new ObservableBoolean(false);
        this.v3 = -1;
        this.x3 = -1;
        this.y3 = new ObservableBoolean(true);
        this.A3 = new ObservableBoolean(true);
        this.D3 = qVar.j();
        Map mapP = qVar.p();
        this.E3 = mapP != null ? new LinkedHashMap(mapP) : new LinkedHashMap();
        this.F3 = qVar.u();
        this.H3 = qVar.e();
        this.I3 = new ObservableBoolean();
        this.J3 = LazyKt.lazy(new f0(this, 2));
        int i5 = 9;
        this.K3 = LazyKt.lazy(new f0(this, i5));
        int i6 = 12;
        this.L3 = LazyKt.lazy(new f0(this, i6));
        int i7 = 13;
        this.M3 = LazyKt.lazy(new f0(this, i7));
        this.N3 = new in.swiggy.android.listingkit.c();
        ObservableBoolean observableBoolean2 = new ObservableBoolean(false);
        this.O3 = observableBoolean2;
        this.P3 = qVar.e();
        this.Q3 = -1;
        this.R3 = -1;
        this.S3 = (qVar.z() || qVar.k() == DiscoveryType.LANDING) ? -1 : 0;
        this.T3 = new ObservableInt();
        Lazy lazy = LazyKt.lazy(new f0(this, i4));
        this.U3 = lazy;
        this.Y3 = new ObservableField(0);
        this.Z3 = LazyKt.lazy(new e0(this, 3));
        this.a4 = new ObservableBoolean(false);
        this.b4 = new ObservableBoolean(false);
        this.d4 = LazyKt.lazy(new e0(this, 4));
        this.e4 = qVar.k() == DiscoveryType.LANDING ? (v0) lazy.getF87262a() : new in.swiggy.android.viewutils.b(observableBoolean2, observableBoolean);
        this.f4 = LazyKt.lazy(new e0(this, 5));
        mediatorLiveData.addSource(gVar, new in.swiggy.android.activities.l(i7, new a0(this, i3)));
        this.g4 = new in.swiggy.android.commonsui.utils.a(new b0(this, i3));
        this.h4 = LazyKt.lazy(new e0(this, 7));
        this.i4 = new ObservableField();
        io.ktor.client.plugins.api.c cVar4 = qVar.c() == BusinessLine.Instamart ? new io.ktor.client.plugins.api.c(observableArrayList) : null;
        this.j4 = cVar4;
        this.k4 = cVar4 != null ? (z0) cVar4.f85984d : null;
        this.l4 = new in.swiggy.android.mxn.grid.helpers.f(observableArrayList, z4(), null, null, 28);
        this.n4 = androidx.compose.ui.unit.a.g();
        this.o4 = LazyKt.lazy(new e0(this, 8));
        this.p4 = new in.swiggy.android.pagination.d(observableArrayList, qVar.c(), new DiscoveryListingUseCase$paginationDelegate$1(0, this, o0.class, "loadMore", "loadMore()V", 0), new e0(this, i5), new e0(this, 10));
        this.q4 = new ObservableBoolean(false);
        this.r4 = new ObservableBoolean(false);
        this.s4 = new ObservableField(8);
        this.t4 = new ObservableBoolean(false);
        this.u4 = new ObservableBoolean(false);
        this.v4 = new ObservableBoolean(false);
        this.w4 = new ObservableBoolean(false);
        this.x4 = new ObservableBoolean(false);
        this.y4 = new ObservableBoolean(true);
        this.z4 = new ObservableBoolean(false);
        this.A4 = new ObservableBoolean(false);
        this.B4 = new ObservableInt(0);
        this.C4 = new ObservableInt(0);
        this.D4 = new ObservableInt(-1);
        this.E4 = new ObservableInt(0);
        this.F4 = new ObservableBoolean(false);
        this.G4 = new ObservableInt(0);
        this.H4 = new d0(this, i3);
        this.I4 = LazyKt.lazy(new e0(this, i3));
        this.J4 = new in.swiggy.android.mndutils.m(0);
        this.K4 = LazyKt.lazy(new e0(this, 11));
        this.L4 = LazyKt.lazy(new e0(this, i6));
        this.N4 = LazyKt.lazy(new e0(this, i7));
        this.O4 = LazyKt.lazy(new e0(this, 15));
        this.S4 = new m0();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object R3(o0 o0Var, ContinuationImpl continuationImpl) {
        DiscoveryListingUseCase$canUseDineoutHomeCacheResponse$1 discoveryListingUseCase$canUseDineoutHomeCacheResponse$1;
        if (continuationImpl instanceof DiscoveryListingUseCase$canUseDineoutHomeCacheResponse$1) {
            discoveryListingUseCase$canUseDineoutHomeCacheResponse$1 = (DiscoveryListingUseCase$canUseDineoutHomeCacheResponse$1) continuationImpl;
            int i2 = discoveryListingUseCase$canUseDineoutHomeCacheResponse$1.f42648c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                discoveryListingUseCase$canUseDineoutHomeCacheResponse$1.f42648c = i2 - Integer.MIN_VALUE;
            } else {
                discoveryListingUseCase$canUseDineoutHomeCacheResponse$1 = new DiscoveryListingUseCase$canUseDineoutHomeCacheResponse$1(o0Var, continuationImpl);
            }
        } else {
            discoveryListingUseCase$canUseDineoutHomeCacheResponse$1 = new DiscoveryListingUseCase$canUseDineoutHomeCacheResponse$1(o0Var, continuationImpl);
        }
        Object objS3 = discoveryListingUseCase$canUseDineoutHomeCacheResponse$1.f42647a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = discoveryListingUseCase$canUseDineoutHomeCacheResponse$1.f42648c;
        if (i3 == 0) {
            kotlin.l.b(objS3);
            if (!in.swiggy.android.dish.dishviewmodels.s.H(o0Var.f42908d)) {
                return in.swiggy.android.discovery.utils.cache.viewmodel.a.f43183a;
            }
            dagger.a aVar = o0Var.J;
            if (aVar == null) {
                Intrinsics.l("dineoutDiscoveryCacheManager");
                throw null;
            }
            in.swiggy.android.discovery.utils.cache.b bVar = (in.swiggy.android.discovery.utils.cache.b) aVar.get();
            discoveryListingUseCase$canUseDineoutHomeCacheResponse$1.f42648c = 1;
            objS3 = bVar.S3(discoveryListingUseCase$canUseDineoutHomeCacheResponse$1);
            if (objS3 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objS3);
        }
        return (in.swiggy.android.discovery.utils.cache.viewmodel.c) objS3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object S3(o0 o0Var, ContinuationImpl continuationImpl) {
        DiscoveryListingUseCase$canUseGiftingHomeCacheResponse$1 discoveryListingUseCase$canUseGiftingHomeCacheResponse$1;
        if (continuationImpl instanceof DiscoveryListingUseCase$canUseGiftingHomeCacheResponse$1) {
            discoveryListingUseCase$canUseGiftingHomeCacheResponse$1 = (DiscoveryListingUseCase$canUseGiftingHomeCacheResponse$1) continuationImpl;
            int i2 = discoveryListingUseCase$canUseGiftingHomeCacheResponse$1.f42650c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                discoveryListingUseCase$canUseGiftingHomeCacheResponse$1.f42650c = i2 - Integer.MIN_VALUE;
            } else {
                discoveryListingUseCase$canUseGiftingHomeCacheResponse$1 = new DiscoveryListingUseCase$canUseGiftingHomeCacheResponse$1(o0Var, continuationImpl);
            }
        } else {
            discoveryListingUseCase$canUseGiftingHomeCacheResponse$1 = new DiscoveryListingUseCase$canUseGiftingHomeCacheResponse$1(o0Var, continuationImpl);
        }
        Object objS3 = discoveryListingUseCase$canUseGiftingHomeCacheResponse$1.f42649a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = discoveryListingUseCase$canUseGiftingHomeCacheResponse$1.f42650c;
        if (i3 == 0) {
            kotlin.l.b(objS3);
            if (!in.swiggy.android.dish.dishviewmodels.s.K(o0Var.f42908d)) {
                return in.swiggy.android.discovery.utils.cache.viewmodel.a.f43183a;
            }
            dagger.a aVar = o0Var.K;
            if (aVar == null) {
                Intrinsics.l("giftingDiscoveryCacheManager");
                throw null;
            }
            in.swiggy.android.discovery.utils.cache.h hVar = (in.swiggy.android.discovery.utils.cache.h) aVar.get();
            discoveryListingUseCase$canUseGiftingHomeCacheResponse$1.f42650c = 1;
            objS3 = hVar.S3(discoveryListingUseCase$canUseGiftingHomeCacheResponse$1);
            if (objS3 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(objS3);
        }
        return (in.swiggy.android.discovery.utils.cache.viewmodel.c) objS3;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0220  */
    /* JADX WARN: Code duplicated, block: B:112:0x0228  */
    /* JADX WARN: Code duplicated, block: B:115:0x0236  */
    /* JADX WARN: Code duplicated, block: B:118:0x0249  */
    /* JADX WARN: Code duplicated, block: B:120:0x0251  */
    /* JADX WARN: Code duplicated, block: B:121:0x0256  */
    /* JADX WARN: Code duplicated, block: B:136:0x0287  */
    /* JADX WARN: Code duplicated, block: B:139:0x0292  */
    /* JADX WARN: Code duplicated, block: B:140:0x0295  */
    /* JADX WARN: Code duplicated, block: B:143:0x029f  */
    /* JADX WARN: Code duplicated, block: B:144:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:147:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:148:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:151:0x02cf A[Catch: all -> 0x02d4, TryCatch #0 {all -> 0x02d4, blocks: (B:149:0x02c7, B:151:0x02cf, B:156:0x02da), top: B:173:0x02c7 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:158:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:163:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:166:0x0308  */
    /* JADX WARN: Code duplicated, block: B:168:0x030f  */
    /* JADX WARN: Code duplicated, block: B:181:0x0249 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x0256 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[LOOP:2: B:113:0x0230->B:183:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final in.swiggy.android.tejas.feature.restaurant.model.d T3(o0 o0Var, ApiSource apiSource) {
        boolean z;
        Integer num;
        in.swiggy.android.mndutils.m mVar;
        String str;
        Object obj;
        String str2;
        String str3;
        Bundle bundle;
        String string;
        boolean z2;
        Object failure;
        String str4;
        String strI;
        Uri uri;
        HashMap map;
        Iterator it;
        int i2;
        HashMap map2;
        in.swiggy.android.clusterwidget.usecase.a aVar = o0Var.f42917m;
        HashMap map3 = o0Var.R2;
        in.swiggy.android.pagination.d dVar = o0Var.p4;
        q qVar = o0Var.f42908d;
        o0Var.o4().I.clear();
        HashMap map4 = o0Var.o4().D;
        if (map4 != null) {
            for (Map.Entry entry : map4.entrySet()) {
                if (!((Collection) entry.getValue()).isEmpty()) {
                    HashMap map5 = o0Var.o4().I;
                    Object key = entry.getKey();
                    List list = (List) entry.getValue();
                    list.getClass();
                    List<Facet> list2 = list;
                    ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
                    for (Facet facet : list2) {
                        facet.getClass();
                        arrayList.add(new FacetSelectionRequest(facet.getValue(), facet.getTitle()));
                    }
                    map5.put(key, new arrow.core.d(arrayList));
                }
            }
        }
        HashMap mapA = in.swiggy.android.mxn.feature.filters.a.a(!o0Var.o4().I.isEmpty() ? new LinkedHashMap() : o0Var.o4().J);
        in.swiggy.android.discovery.utils.cache.f fVar = o0Var.G;
        if (fVar == null) {
            Intrinsics.l("foodDiscoveryCacheUtils");
            throw null;
        }
        String str5 = fVar.f43141d;
        if (str5 != null && !StringsKt.T(str5)) {
            o0Var.n4 = str5;
        }
        in.swiggy.android.pagination.b bVar = dVar.o;
        if (bVar != null) {
            String strC = bVar.f61603d;
            String strF = bVar.b;
            if (strF == null) {
                strF = o0Var.I4().f(StoreType.PRIMARY);
            }
            if (strF != null) {
                o0Var.E3.put("pod_id", strF);
            }
            LinkedHashMap linkedHashMap = o0Var.E3;
            linkedHashMap.getClass();
            String strF2 = bVar.f61602c;
            if (strF2 == null) {
                strF2 = o0Var.I4().f(StoreType.SECONDARY);
            }
            if (strF2 != null) {
                linkedHashMap.put("sec_pod_id", strF2);
            }
            LinkedHashMap linkedHashMap2 = o0Var.E3;
            linkedHashMap2.getClass();
            if (strC == null || StringsKt.T(strC)) {
                strC = o0Var.I4().c();
            }
            if (strC == null) {
                strC = "";
            }
            linkedHashMap2.put("metainfo", strC);
            o0Var.E3.put("layout_id", String.valueOf(bVar.f61601a.intValue()));
        } else if (in.swiggy.android.dish.dishviewmodels.s.R(qVar) && in.swiggy.android.dish.dishviewmodels.s.P(qVar)) {
            String strF3 = o0Var.I4().f(StoreType.PRIMARY);
            if (strF3 != null) {
                o0Var.E3.put("pod_id", strF3);
            }
            String strF4 = o0Var.I4().f(StoreType.SECONDARY);
            if (strF4 != null) {
                o0Var.E3.put("sec_pod_id", strF4);
            }
            String strC2 = o0Var.I4().c();
            if (strC2 != null) {
                o0Var.E3.put("metainfo", strC2);
            }
        }
        HashMap map6 = new HashMap();
        map6.putAll(o0Var.o4().I);
        in.swiggy.android.discovery.viewmodels.y yVar = (in.swiggy.android.discovery.viewmodels.y) o0Var.C2.b;
        boolean z3 = false;
        if (yVar == null || (map2 = yVar.d3) == null) {
            z = false;
        } else {
            map6.putAll(map2);
            z = !map2.isEmpty();
        }
        ApiSource apiSource2 = ApiSource.Filters;
        boolean z4 = apiSource == apiSource2 && in.swiggy.android.dish.dishviewmodels.s.I(qVar) && o0Var.j5();
        if (o0Var.o4().L || z || z4 || o0Var.k5()) {
            z3 = true;
        }
        if (o0Var.z4.b && apiSource == apiSource2) {
            o0Var.y2 = true;
            dVar.g();
        }
        LinkedHashMap linkedHashMap3 = (map3 == null || map3.isEmpty()) ? o0Var.o4().K : new LinkedHashMap();
        String str6 = dVar.f61615l;
        String str7 = o0Var.o4().O;
        Map map7 = dVar.n;
        HashMap mapA2 = in.swiggy.android.mxn.feature.filters.a.a(linkedHashMap3);
        String str8 = o0Var.n4;
        Object obj2 = "";
        String str9 = o0Var.D3;
        try {
            if (in.swiggy.android.dish.dishviewmodels.s.S(qVar)) {
                num = null;
                in.swiggy.android.discovery.reorder.n nVar = o0Var.U1;
                if (nVar == null) {
                    Intrinsics.l("reorderSearchBarHandler");
                    throw null;
                }
                i2 = nVar.a() ? 50 : 8;
                mVar = o0Var.J4;
                if (o0Var.k5()) {
                    str = (String) mVar.f57184c;
                } else {
                    map = o0Var.o4().D;
                    if (map != null) {
                        it = map.entrySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!((Collection) ((Map.Entry) it.next()).getValue()).isEmpty()) {
                                }
                            } else if (o0Var.o4().D == null) {
                                str = (String) mVar.b;
                            }
                            str = (String) mVar.f57184c;
                        }
                    } else if (o0Var.o4().D == null) {
                        str = (String) mVar.b;
                    } else {
                        str = (String) mVar.f57184c;
                    }
                }
                if (!qVar.z() || qVar.y() || qVar.x()) {
                    obj = o0Var.F3;
                } else {
                    obj = (mapA.isEmpty() && o0Var.o4().I.isEmpty()) ? o0Var.F3 : num;
                }
                String str10 = obj;
                str2 = o0Var.G3;
                if (qVar.y()) {
                    str3 = str2;
                } else {
                    str3 = num;
                }
                LinkedHashMap linkedHashMap4 = o0Var.E3;
                bundle = qVar.f42935a;
                if (bundle != null) {
                    string = bundle.getString("trackingId");
                } else {
                    string = num;
                }
                String strB = aVar.b(o0Var.y2);
                String strC3 = aVar.c(o0Var.y2);
                if (in.swiggy.android.vegmode.e.b.f87960a.getValue() == VegModeSelectType.VEG_MODE_TYPE_VEG_ITEM) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                kotlin.k kVar = Result.b;
                strI = qVar.i();
                if (strI != null) {
                    uri = Uri.parse(strI);
                } else {
                    uri = num;
                }
                if (uri != 0 || (failure = uri.getQueryParameter("businessLine")) == null) {
                    failure = obj2;
                }
                String str11 = (String) (failure instanceof Result.Failure ? "" : failure);
                if (l0.f42876c[qVar.c().ordinal()] == 1) {
                    str4 = "dineout_v2";
                } else {
                    str4 = num;
                }
                return new in.swiggy.android.tejas.feature.restaurant.model.d(str6, str7, map7, mapA2, mapA, map6, null, z3, str8, str9, null, null, null, str, null, num, Boolean.valueOf(z2), str11, linkedHashMap4, null, string, str10, strB, strC3, null, map3, false, null, false, null, null, null, null, str3, str4, null, -49783744, 9);
            }
            num = null;
            kotlin.k kVar2 = Result.b;
            strI = qVar.i();
            if (strI != null) {
                uri = Uri.parse(strI);
            } else {
                uri = num;
            }
            if (uri != 0) {
                failure = obj2;
            } else {
                failure = obj2;
            }
        } catch (Throwable th) {
            kotlin.k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        Integer num2 = in.swiggy.android.dish.dishviewmodels.s.S(qVar) ? i2 : num;
        mVar = o0Var.J4;
        if (o0Var.k5()) {
            str = (String) mVar.f57184c;
        } else {
            map = o0Var.o4().D;
            if (map != null) {
                it = map.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!((Collection) ((Map.Entry) it.next()).getValue()).isEmpty()) {
                        }
                    } else if (o0Var.o4().D == null) {
                        str = (String) mVar.b;
                    }
                    str = (String) mVar.f57184c;
                }
            } else if (o0Var.o4().D == null) {
                str = (String) mVar.b;
            } else {
                str = (String) mVar.f57184c;
            }
        }
        if (qVar.z()) {
            obj = o0Var.F3;
        } else {
            obj = o0Var.F3;
        }
        String str12 = obj;
        str2 = o0Var.G3;
        if (qVar.y()) {
            str3 = str2;
        } else {
            str3 = num;
        }
        LinkedHashMap linkedHashMap5 = o0Var.E3;
        bundle = qVar.f42935a;
        if (bundle != null) {
            string = bundle.getString("trackingId");
        } else {
            string = num;
        }
        String strB2 = aVar.b(o0Var.y2);
        String strC4 = aVar.c(o0Var.y2);
        if (in.swiggy.android.vegmode.e.b.f87960a.getValue() == VegModeSelectType.VEG_MODE_TYPE_VEG_ITEM) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str13 = (String) (failure instanceof Result.Failure ? "" : failure);
        if (l0.f42876c[qVar.c().ordinal()] == 1) {
            str4 = "dineout_v2";
        } else {
            str4 = num;
        }
        return new in.swiggy.android.tejas.feature.restaurant.model.d(str6, str7, map7, mapA2, mapA, map6, null, z3, str8, str9, null, null, null, str, null, num2, Boolean.valueOf(z2), str13, linkedHashMap5, null, string, str12, strB2, strC4, null, map3, false, null, false, null, null, null, null, str3, str4, null, -49783744, 9);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:179:0x0427  */
    /* JADX WARN: Code duplicated, block: B:227:0x0561  */
    /* JADX WARN: Code duplicated, block: B:228:0x0568  */
    public static final Object U3(o0 o0Var, in.swiggy.android.discovery.e eVar, DiscoveryListingUseCase$makeApiCall$$inlined$ioScope$1 discoveryListingUseCase$makeApiCall$$inlined$ioScope$1) {
        String pageName;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        kotlinx.coroutines.flow.n nVarD;
        String str8;
        byte[] byteArray;
        String str9 = eVar.b;
        in.swiggy.android.tejas.feature.restaurant.model.d dVar = eVar.f41843c;
        dagger.a aVar = o0Var.Q;
        if (aVar == null) {
            Intrinsics.l("discoveryRepository");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        in.swiggy.android.discovery.d dVar2 = (in.swiggy.android.discovery.d) obj;
        in.swiggy.android.instamart.repository.e eVar2 = dVar2.f41777e;
        String str10 = o0Var.H3;
        String strS = o0Var.f42908d.s();
        CacheEvaluateResponseInfo cacheEvaluateResponseInfoA4 = o0Var.a4();
        boolean zU = ((in.swiggy.android.discovery.datamanager.c) o0Var.v4()).u();
        in.swiggy.koordinates.compass.core.b bVar = dVar2.f41778f;
        DiscoveryType discoveryType = eVar.f41842a;
        in.swiggy.android.instamart.models.g gVar = eVar.f41846f;
        String str11 = gVar.f53995d;
        LayoutType layoutType = eVar.f41845e;
        int i2 = in.swiggy.android.discovery.c.f41656a[discoveryType.ordinal()];
        if (i2 == 1) {
            CollectionType collectionType = eVar.f41844d;
            int i3 = in.swiggy.android.discovery.c.b[layoutType.ordinal()];
            if (i3 == 1) {
                String str12 = str9;
                switch (eVar.f41847g) {
                    case "voucherhome":
                        pageName = DineoutMnDPage.DINEOUT_MND_PAGE_STEAL_DEAL.getPageName();
                        break;
                    case "collectionvouchers":
                        pageName = DineoutMnDPage.DINEOUT_MND_PAGE_STEAL_DEAL_VOUCHER_COLLECTIONS.getPageName();
                        break;
                    case "couponshome":
                        pageName = DineoutMnDPage.DINEOUT_MND_PAGE_UPCOMING_BOOKINGS.getPageName();
                        break;
                    case "dinecashstorehome":
                        pageName = DineoutMnDPage.DINEOUT_MND_PAGE_STEAL_DEAL.getPageName();
                        break;
                    default:
                        pageName = DineoutMnDPage.DINEOUT_MND_PAGE_COLLECTION.getPageName();
                        break;
                }
                String str13 = pageName;
                in.swiggy.android.dosceneshome.repository.a aVar2 = dVar2.f41776d;
                if (str10 != null) {
                    str12 = str10;
                }
                in.swiggy.koordinates.compass.impl.c cVar = (in.swiggy.koordinates.compass.impl.c) bVar;
                Object objK = kotlinx.coroutines.flow.i.k(aVar2.a(str13, str12, ((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue()).f84864a.f85061a, ((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue()).f84864a.b, in.swiggy.android.tejas.feature.restaurant.model.d.a(dVar, -131073), zU, null), discoveryListingUseCase$makeApiCall$$inlined$ioScope$1);
                return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : (in.swiggy.android.tejas.f) objK;
            }
            if (i3 == 2) {
                String str14 = str9;
                in.swiggy.android.dosceneshome.repository.a aVar3 = dVar2.f41776d;
                String pageName2 = DineoutMnDPage.DINEOUT_MND_EVENTS_COLLECTION.getPageName();
                if (str10 != null) {
                    str14 = str10;
                }
                in.swiggy.koordinates.compass.impl.c cVar2 = (in.swiggy.koordinates.compass.impl.c) bVar;
                Object objK2 = kotlinx.coroutines.flow.i.k(aVar3.a(pageName2, str14, ((in.swiggy.koordinates.compass.core.dataModels.j) cVar2.f85010f.getValue()).f84864a.f85061a, ((in.swiggy.koordinates.compass.core.dataModels.j) cVar2.f85010f.getValue()).f84864a.b, in.swiggy.android.tejas.feature.restaurant.model.d.a(dVar, -131073), zU, null), discoveryListingUseCase$makeApiCall$$inlined$ioScope$1);
                return objK2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objK2 : (in.swiggy.android.tejas.f) objK2;
            }
            if (i3 == 3) {
                String str15 = gVar.f53994c;
                String str16 = gVar.f53993a;
                String str17 = gVar.b;
                if (str11 != null && !StringsKt.T(str11)) {
                    str11.getClass();
                    Object objK3 = kotlinx.coroutines.flow.i.k(eVar2.e(str11, strS, null, ((in.swiggy.android.instamart.repository.k) dVar2.f41780h.get()).c()), discoveryListingUseCase$makeApiCall$$inlined$ioScope$1);
                    return objK3 == CoroutineSingletons.COROUTINE_SUSPENDED ? objK3 : (in.swiggy.android.tejas.f) objK3;
                }
                if (cacheEvaluateResponseInfoA4 != null && cacheEvaluateResponseInfoA4.getEnableCaching() && !cacheEvaluateResponseInfoA4.getPerformRemoteCaching() && (byteArray = cacheEvaluateResponseInfoA4.getByteArray()) != null) {
                    if (!(byteArray.length == 0)) {
                        byte[] byteArray2 = cacheEvaluateResponseInfoA4.getByteArray();
                        byteArray2.getClass();
                        Object objK4 = kotlinx.coroutines.flow.i.k(eVar2.a(byteArray2), discoveryListingUseCase$makeApiCall$$inlined$ioScope$1);
                        return objK4 == CoroutineSingletons.COROUTINE_SUSPENDED ? objK4 : (in.swiggy.android.tejas.f) objK4;
                    }
                }
                if (collectionType == CollectionType.CATEGORY) {
                    str = str15;
                    if (com.facebook.appevents.j.O(((IFeatureFlags) dVar2.f41779g.get()).getValue("categories_cdn_cache_enabled"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                        if (str17 == null) {
                            str17 = "";
                        }
                        in.swiggy.koordinates.compass.impl.c cVar3 = (in.swiggy.koordinates.compass.impl.c) bVar;
                        double d2 = ((in.swiggy.koordinates.compass.core.dataModels.j) cVar3.f85010f.getValue()).f84864a.f85061a;
                        double d3 = ((in.swiggy.koordinates.compass.core.dataModels.j) cVar3.f85010f.getValue()).f84864a.b;
                        in.swiggy.android.instamart.models.d dVar3 = gVar.f53996e;
                        Map mapC = kotlin.collections.p0.c();
                        eVar2.getClass();
                        in.swiggy.android.instamart.transformers.b bVar2 = eVar2.b;
                        AtomicBoolean atomicBoolean = in.swiggy.android.apputils.network.f.f30374a;
                        if (in.swiggy.android.apputils.network.f.d(eVar2.f54071f) && (in.swiggy.android.apputils.network.f.b() instanceof in.swiggy.android.apputils.network.b)) {
                            nVarD = eVar2.f();
                        } else {
                            String strG = dVar.getNextOffset();
                            if (str16 == null) {
                                Map mapF = dVar.getMetaMap();
                                str16 = mapF != null ? (String) mapF.get("pod_id") : null;
                            }
                            Map mapF2 = dVar.getMetaMap();
                            String str18 = mapF2 != null ? (String) mapF2.get("sec_pod_id") : null;
                            Map mapF3 = dVar.getMetaMap();
                            String str19 = (mapF3 == null || (str8 = (String) mapF3.get("metainfo")) == null) ? null : str8;
                            if (str == null) {
                                Map mapF4 = dVar.getMetaMap();
                                str5 = mapF4 != null ? (String) mapF4.get("layout_id") : null;
                            } else {
                                str5 = str;
                            }
                            Map<String, String> mapH = kotlin.collections.p0.h("metainfo", mapC);
                            in.swiggy.android.instamart.api.b bVar3 = eVar2.f54067a;
                            String strValueOf = String.valueOf(d2);
                            String strValueOf2 = String.valueOf(d3);
                            if (dVar3 != null) {
                                str7 = dVar3.f53979a;
                                str6 = strS;
                            } else {
                                str6 = strS;
                                str7 = null;
                            }
                            String str20 = str16;
                            kotlinx.coroutines.flow.g<Response<EvaluatePageResponse>> gVarC = bVar3.c(str17, strValueOf, strValueOf2, strG, str20, str18, str19, str5, str6, str7, dVar3 != null ? dVar3.b : null, dVar3 != null ? dVar3.f53980c : null, dVar3 != null ? dVar3.f53981d : null, dVar3 != null ? dVar3.f53982e : null, mapH);
                            bVar2.c(str17, str6, in.swiggy.android.instamart.repository.e.b(d2, d3, strG, str20, str18, str5, mapC, null));
                            nVarD = in.swiggy.android.tejas.r.d(in.swiggy.android.tejas.r.INSTANCE, gVarC, eVar2.f54068c, bVar2, eVar2.f54069d, eVar2.f54070e, cacheEvaluateResponseInfoA4, 2);
                        }
                        Object objK5 = kotlinx.coroutines.flow.i.k(nVarD, discoveryListingUseCase$makeApiCall$$inlined$ioScope$1);
                        return objK5 == CoroutineSingletons.COROUTINE_SUSPENDED ? objK5 : (in.swiggy.android.tejas.f) objK5;
                    }
                } else {
                    str = str15;
                }
                in.swiggy.android.tejas.feature.search.request.srp.d dVar4 = gVar.f53998g;
                in.swiggy.android.instamart.repository.e eVar3 = dVar2.f41777e;
                if (dVar4 == null) {
                    in.swiggy.koordinates.compass.impl.c cVar4 = (in.swiggy.koordinates.compass.impl.c) bVar;
                    Object objK6 = kotlinx.coroutines.flow.i.k(eVar3.c(str17 == null ? "" : str17, ((in.swiggy.koordinates.compass.core.dataModels.j) cVar4.f85010f.getValue()).f84864a.f85061a, ((in.swiggy.koordinates.compass.core.dataModels.j) cVar4.f85010f.getValue()).f84864a.b, dVar, gVar.f53993a, gVar.f53994c, strS, gVar.f53996e, gVar.f53997f, cacheEvaluateResponseInfoA4), discoveryListingUseCase$makeApiCall$$inlined$ioScope$1);
                    return objK6 == CoroutineSingletons.COROUTINE_SUSPENDED ? objK6 : (in.swiggy.android.tejas.f) objK6;
                }
                String str21 = str17 == null ? "" : str17;
                in.swiggy.koordinates.compass.impl.c cVar5 = (in.swiggy.koordinates.compass.impl.c) bVar;
                double d4 = ((in.swiggy.koordinates.compass.core.dataModels.j) cVar5.f85010f.getValue()).f84864a.f85061a;
                double d5 = ((in.swiggy.koordinates.compass.core.dataModels.j) cVar5.f85010f.getValue()).f84864a.b;
                Map map = gVar.f53997f;
                in.swiggy.android.tejas.feature.search.request.srp.d dVar5 = gVar.f53998g;
                eVar3.getClass();
                in.swiggy.android.instamart.transformers.b bVar4 = eVar3.b;
                String strG2 = dVar.getNextOffset();
                if (str16 != null) {
                    str2 = str16;
                } else {
                    Map mapF5 = dVar.getMetaMap();
                    if (mapF5 != null) {
                        str16 = (String) mapF5.get("pod_id");
                        str2 = str16;
                    } else {
                        str2 = null;
                    }
                }
                Map mapF6 = dVar.getMetaMap();
                String str22 = mapF6 != null ? (String) mapF6.get("sec_pod_id") : null;
                Map mapF7 = dVar.getMetaMap();
                if (mapF7 != null && (str = (String) mapF7.get("metainfo")) != null) {
                    str3 = str;
                } else if (map != null) {
                    String str23 = (String) map.get("metainfo");
                    str3 = str23;
                } else {
                    str3 = null;
                }
                if (map != null && map.containsKey("layout_id")) {
                    str4 = null;
                } else if (str == null) {
                    Map mapF8 = dVar.getMetaMap();
                    if (mapF8 != null) {
                        str4 = (String) mapF8.get("layout_id");
                    } else {
                        str4 = null;
                    }
                } else {
                    str4 = str;
                }
                String str24 = str21;
                kotlinx.coroutines.flow.g<Response<EvaluatePageResponse>> gVarJ = eVar3.f54067a.j(str24, String.valueOf(d4), String.valueOf(d5), strG2, str2, str22, str3, str21, str4, strS, map != null ? kotlin.collections.p0.h("metainfo", map) : null, dVar5);
                bVar4.c(str24, strS, in.swiggy.android.instamart.repository.e.b(d4, d5, strG2, str2, str22, str4, map, str21));
                Object objK7 = kotlinx.coroutines.flow.i.k(in.swiggy.android.tejas.r.d(in.swiggy.android.tejas.r.INSTANCE, gVarJ, eVar3.f54068c, bVar4, eVar3.f54069d, eVar3.f54070e, null, 66), discoveryListingUseCase$makeApiCall$$inlined$ioScope$1);
                return objK7 == CoroutineSingletons.COROUTINE_SUSPENDED ? objK7 : (in.swiggy.android.tejas.f) objK7;
            }
            in.swiggy.android.discovery.collection.b bVar5 = dVar2.f41774a;
            in.swiggy.koordinates.compass.core.b bVar6 = bVar5.b;
            int i4 = collectionType == null ? -1 : in.swiggy.android.discovery.collection.a.f41694a[collectionType.ordinal()];
            if (i4 == 1 || i4 == 2) {
                in.swiggy.koordinates.compass.impl.c cVar6 = (in.swiggy.koordinates.compass.impl.c) bVar6;
                Object objI = bVar5.f41695a.i(str9, String.valueOf(((in.swiggy.koordinates.compass.core.dataModels.j) cVar6.f85010f.getValue()).f84864a.f85061a), String.valueOf(((in.swiggy.koordinates.compass.core.dataModels.j) cVar6.f85010f.getValue()).f84864a.b), dVar, discoveryListingUseCase$makeApiCall$$inlined$ioScope$1);
                return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : (in.swiggy.android.tejas.f) objI;
            }
        } else if (i2 == 2) {
            kotlinx.coroutines.flow.q0 q0Var = ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f;
            in.swiggy.koordinates.core.e eVar4 = ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).f84864a;
            int i5 = in.swiggy.android.discovery.c.b[layoutType.ordinal()];
            if (i5 == 1) {
                Object objK8 = kotlinx.coroutines.flow.i.k(dVar2.f41776d.a(DineoutMnDPage.DINEOUT_MND_PAGE_HOME.getPageName(), null, ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).f84864a.f85061a, ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).f84864a.b, dVar, zU, null), discoveryListingUseCase$makeApiCall$$inlined$ioScope$1);
                return objK8 == CoroutineSingletons.COROUTINE_SUSPENDED ? objK8 : (in.swiggy.android.tejas.f) objK8;
            }
            if (i5 == 2) {
                Object objK9 = kotlinx.coroutines.flow.i.k(dVar2.f41776d.a(DineoutMnDPage.DINEOUT_MND_EVENTS_HOME.getPageName(), null, ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).f84864a.f85061a, ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).f84864a.b, dVar, zU, null), discoveryListingUseCase$makeApiCall$$inlined$ioScope$1);
                return objK9 == CoroutineSingletons.COROUTINE_SUSPENDED ? objK9 : (in.swiggy.android.tejas.f) objK9;
            }
            if (i5 == 3) {
                Object objK10 = kotlinx.coroutines.flow.i.k(in.swiggy.android.instamart.repository.e.d(dVar2.f41777e, InstamartMnDPage.IM_MND_PAGE_HOME.getPageName(), ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).f84864a.f85061a, ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).f84864a.b, dVar, gVar.f53993a, gVar.f53994c, strS, gVar.f53996e, gVar.f53997f, 512), discoveryListingUseCase$makeApiCall$$inlined$ioScope$1);
                return objK10 == CoroutineSingletons.COROUTINE_SUSPENDED ? objK10 : (in.swiggy.android.tejas.f) objK10;
            }
            if (i5 != 4) {
                if (i5 == 5) {
                    Object objA = dVar2.b.a(String.valueOf(((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).f84864a.f85061a), String.valueOf(((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).f84864a.b), "GIFTING", dVar, discoveryListingUseCase$makeApiCall$$inlined$ioScope$1);
                    return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : (in.swiggy.android.tejas.f) objA;
                }
            } else if (eVar4 != null) {
                Object objA2 = ((in.swiggy.android.tejas.feature.discovery.food.b) dVar2.f41775c.b).a(new in.swiggy.android.tejas.feature.home.model.configs.b(eVar4.f85061a, eVar4.b, dVar, 60L, false, false, false, Boolean.FALSE, zU, null, false, ((in.swiggy.android.discovery.datamanager.c) dVar2.f41781i).t(), null), discoveryListingUseCase$makeApiCall$$inlined$ioScope$1);
                return objA2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objA2 : (in.swiggy.android.tejas.f) objA2;
            }
        }
        return null;
    }

    public static final void V3(o0 o0Var, Tab tab) {
        ObservableArrayList observableArrayList = o0Var.f42916l;
        if (o0Var.f42908d.y()) {
            String id = tab.getId();
            String str = null;
            String string = id != null ? StringsKt.u0(id).toString() : null;
            if (string == null) {
                string = "";
            }
            if (string.length() != 0 && !string.equalsIgnoreCase("all")) {
                str = string;
            }
            if (Intrinsics.e(o0Var.G3, str)) {
                return;
            }
            o0Var.G3 = str;
            Iterator<T> it = observableArrayList.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 == -1) {
                return;
            }
            int i3 = i2 + 1;
            o0Var.p4.g();
            o0Var.Y3(i3, observableArrayList.size());
            if (i3 >= 0 && i3 <= observableArrayList.size()) {
                j4.r(observableArrayList, i3);
            }
            observableArrayList.add(new in.swiggy.android.feature.search.facets.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 56));
            o0Var.x5();
            o0Var.m5(ApiSource.Filters);
        }
    }

    public static final void W3(o0 o0Var, String str) {
        Long l2;
        LinkedHashMap linkedHashMap = in.swiggy.android.perfmetrics.utils.a.f62144a;
        IFeatureFlags iFeatureFlags = o0Var.f42911g;
        iFeatureFlags.getClass();
        str.getClass();
        if (!in.swiggy.android.perfmetrics.utils.a.c(iFeatureFlags) || (l2 = (Long) in.swiggy.android.perfmetrics.utils.a.b.remove("discovery_network_request")) == null) {
            return;
        }
        in.swiggy.android.perfmetrics.utils.a.a(Long.valueOf(SystemClock.uptimeMillis() - l2.longValue()), str, "discovery_network_request_ms");
    }

    public static /* synthetic */ void n5(o0 o0Var) {
        o0Var.m5(ApiSource.Others);
    }

    public static /* synthetic */ void u5(o0 o0Var) {
        o0Var.t5(ApiSource.Others);
    }

    public final ObservableInt A4() {
        return this.D4;
    }

    public final void A5(boolean z) {
        kotlinx.coroutines.u1 u1Var = this.W3;
        if (z) {
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.W3 = kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(new coil.compose.h(this.o.q(), 8), new DiscoveryListingUseCase$listenCartFailures$1(this, null), 3), this.p);
        } else if (u1Var != null) {
            u1Var.e(null);
        }
    }

    public final Function2 B4() {
        return this.H4;
    }

    public final void B5() {
        in.swiggy.android.mxn.grid.nativemxn.u uVarX0;
        for (in.swiggy.android.mvvm.base.a aVar : this.f42916l) {
            if (aVar != null && (aVar instanceof in.swiggy.android.mxn.grid.helpers.g) && (uVarX0 = ((in.swiggy.android.clusterwidget.k) ((in.swiggy.android.mxn.grid.helpers.g) aVar)).X0()) != null) {
                in.swiggy.android.mxn.utils.g.c(uVarX0);
            }
        }
    }

    public final SharedPreferences C4() {
        SharedPreferences sharedPreferences = this.g1;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    public final int C5() {
        int i2;
        if (!c5()) {
            return -1;
        }
        in.swiggy.android.mvvm.services.k kVarY4 = y4();
        int i3 = in.swiggy.android.dls.f.canvasSecondary;
        ThemeType themeType = this.s;
        int i4 = themeType != null ? in.swiggy.android.dlsutils.g.b[themeType.ordinal()] : -1;
        if (i4 == 1) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
        } else if (i4 != 2) {
            i2 = i4 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
        }
        return kVarY4.t(i3, i2);
    }

    public final ObservableBoolean D4() {
        return this.k3;
    }

    public final void D5() {
        dagger.a aVar = this.e2;
        if (aVar == null) {
            Intrinsics.l(DiscoveryScreenLinkProcessor.QUERY_PARAM_OPEN_GIFTING_CART);
            throw null;
        }
        if (((in.swiggy.android.giftingCart.d) aVar.get()).f51641a.G() == null) {
            String strT = null;
            for (in.swiggy.android.mvvm.base.a aVar2 : this.f42916l) {
                if (aVar2 instanceof in.swiggy.android.giftingCartKit.interfaces.b) {
                    in.swiggy.android.giftingCartKit.interfaces.b bVar = (in.swiggy.android.giftingCartKit.interfaces.b) aVar2;
                    if (bVar.T() != null) {
                        strT = bVar.T();
                    }
                }
            }
            if (strT != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new in.swiggy.android.instamart_base.store.l(strT, 200, 38000.0d, 80000.0d, new in.swiggy.android.instamart_base.store.c(200, 15000.0d), null, 480));
                in.swiggy.android.instamart_base.store.m mVar = new in.swiggy.android.instamart_base.store.m(arrayList);
                dagger.a aVar3 = this.e2;
                if (aVar3 != null) {
                    ((in.swiggy.android.giftingCart.d) aVar3.get()).f51641a.J(mVar, (in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) r4().get())).f85010f.getValue(), z4());
                    return;
                } else {
                    Intrinsics.l(DiscoveryScreenLinkProcessor.QUERY_PARAM_OPEN_GIFTING_CART);
                    throw null;
                }
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new in.swiggy.android.instamart_base.store.l("", 200, 38000.0d, 80000.0d, new in.swiggy.android.instamart_base.store.c(200, 15000.0d), null, 480));
            in.swiggy.android.instamart_base.store.m mVar2 = new in.swiggy.android.instamart_base.store.m(arrayList2);
            dagger.a aVar4 = this.e2;
            if (aVar4 == null) {
                Intrinsics.l(DiscoveryScreenLinkProcessor.QUERY_PARAM_OPEN_GIFTING_CART);
                throw null;
            }
            ((in.swiggy.android.giftingCart.d) aVar4.get()).f51641a.J(mVar2, (in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) r4().get())).f85010f.getValue(), z4());
        }
    }

    public final in.swiggy.android.repositories.listing.d E4() {
        in.swiggy.android.repositories.listing.d dVar = this.C1;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("sortFilterContext");
        throw null;
    }

    public final in.swiggy.android.splashcommon.b F4() {
        in.swiggy.android.splashcommon.b bVar = this.X1;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("splashRevampUseCase");
        throw null;
    }

    public final String G4() {
        return this.P3;
    }

    public final in.swiggy.android.discovery.pageviewmodels.i0 H4() {
        return (in.swiggy.android.discovery.pageviewmodels.i0) this.K4.getF87262a();
    }

    public final in.swiggy.android.instamart.repository.k I4() {
        in.swiggy.android.instamart.repository.k kVar = this.Z;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("storeIdRepository");
        throw null;
    }

    public final HashMap J4() {
        return (HashMap) this.o4.getF87262a();
    }

    public final z1 K4() {
        return this.b3;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void L3() {
        Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) this.f42910f).u().z();
        numZ.getClass();
        this.T3.f(numZ.intValue());
    }

    public final in.swiggy.android.repositories.interfaces.a L4() {
        in.swiggy.android.repositories.interfaces.a aVar = this.O;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l(LogSubCategory.Action.USER);
        throw null;
    }

    public final dagger.a M4() {
        dagger.a aVar = this.A0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("viewModelFactory");
        throw null;
    }

    @Override // in.swiggy.android.discovery.itemremover.a
    public final void N2(in.swiggy.android.feature.listing.reminderbanner.a aVar) {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$removeItem$$inlined$uiScope$1(null, this, aVar), 2);
    }

    public final dagger.a N4() {
        dagger.a aVar = this.C0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("widgetRegistry");
        throw null;
    }

    public final void O4() {
        int iA;
        int i2;
        in.swiggy.android.lottieloader.l lVar;
        ObservableBoolean observableBoolean;
        y0 y0Var = this.f42909e;
        if (y0Var != null) {
            in.swiggy.android.discovery.pageviewmodels.k kVar = (in.swiggy.android.discovery.pageviewmodels.k) y0Var;
            ThemeType themeTypeO4 = kVar.O4();
            o oVar = kVar.O3;
            if (oVar != null) {
                themeTypeO4.getClass();
                if (!oVar.p0.b || (((lVar = oVar.Y) != null && (observableBoolean = lVar.f55623m) != null && observableBoolean.b) || !oVar.c0.b)) {
                    oVar.H.f(0);
                }
                oVar.I.f(false);
                oVar.y4(oVar.r4(themeTypeO4) ? false : oVar.D);
            }
            ObservableField observableField = (ObservableField) kVar.Z3.getF87262a();
            if (kVar.f42242d.c() == BusinessLine.Dineout) {
                in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) kVar.S4().get();
                int i3 = in.swiggy.android.dls.f.canvasPrimary;
                int i4 = themeTypeO4 == null ? -1 : in.swiggy.android.dlsutils.g.b[themeTypeO4.ordinal()];
                if (i4 == 1) {
                    i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
                } else if (i4 != 2) {
                    i2 = i4 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                } else {
                    i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                }
                iA = kVar2.t(i3, i2);
            } else {
                iA = ((in.swiggy.android.mvvm.services.k) kVar.S4().get()).a(themeTypeO4 == ThemeType.DARK ? in.swiggy.android.commonsui.ui.f.black100 : in.swiggy.android.commonsui.ui.f.white100);
            }
            observableField.f(Integer.valueOf(iA));
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        CacheEvaluateResponseInfo cacheEvaluateResponseInfoA4;
        in.swiggy.android.commons.utils.l lVar = new in.swiggy.android.commons.utils.l(new k4(true));
        MediatorLiveData mediatorLiveData = this.A;
        mediatorLiveData.setValue(lVar);
        q qVar = this.f42908d;
        if (((in.swiggy.android.dish.dishviewmodels.s.S(qVar) || qVar.j().equals(CollectionType.QUICKS_OFFERZONE.getValue())) && this.z) || in.swiggy.android.dish.dishviewmodels.s.N(qVar) || in.swiggy.android.dish.dishviewmodels.s.T(qVar)) {
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new w2(true)));
        } else if (this.z4.b) {
            ThemeType themeType = ThemeType.DEFAULT;
        } else if (((Boolean) this.H2.getF87262a()).booleanValue() && qVar.f42944k && !this.x2) {
            this.y2 = true;
            this.p4.g();
            n5(this);
        }
        ObservableField observableField = this.s2;
        if (observableField != null) {
        }
        if (in.swiggy.android.dish.dishviewmodels.s.N(qVar) && qVar.f42944k && (cacheEvaluateResponseInfoA4 = a4()) != null && cacheEvaluateResponseInfoA4.getEnableCaching()) {
            kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
            kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
            kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new DiscoveryListingUseCase$onResume$2(this, null), 2);
        }
        if (qVar.o() != LayoutType.INSTAMART) {
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.i0.f57297a));
        }
        mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(o4.f57350a));
        if (in.swiggy.android.dish.dishviewmodels.s.L(qVar)) {
            T4(in.swiggy.android.giftingCartKit.operations.e.f51701a);
        }
    }

    public final void P4(int i2) {
        y0 y0Var;
        ObservableArrayList observableArrayList;
        if (this.f42908d.k() == DiscoveryType.LANDING && ((Boolean) this.d4.getF87262a()).booleanValue() && (y0Var = this.f42909e) != null) {
            in.swiggy.android.discovery.pageviewmodels.k kVar = (in.swiggy.android.discovery.pageviewmodels.k) y0Var;
            t1 t1VarW4 = kVar.t4().w4();
            if (t1VarW4.B.b) {
                int iX3 = t1VarW4.X3();
                in.swiggy.android.mxn.instamart.pathways.g gVar = t1VarW4.x;
                in.swiggy.android.mvvm.base.a aVar = (gVar == null || (observableArrayList = gVar.f59918k) == null) ? null : (in.swiggy.android.mvvm.base.a) CollectionsKt.W(iX3, observableArrayList);
                in.swiggy.android.mxn.instamart.pathways.d dVar = aVar instanceof in.swiggy.android.mxn.instamart.pathways.d ? (in.swiggy.android.mxn.instamart.pathways.d) aVar : null;
                if ((dVar != null ? dVar.U3() : null) == null) {
                    return;
                }
            }
            y yVar = kVar.L3;
            if (yVar != null) {
                yVar.f4().j(i2);
                yVar.f43020l.k(i2);
            }
        }
    }

    public final void Q4() {
        ObservableBoolean observableBoolean = this.r3;
        observableBoolean.f(true);
        observableBoolean.b();
        ObservableBoolean observableBoolean2 = this.j3;
        observableBoolean2.f(true);
        observableBoolean2.b();
        this.H4.invoke(0, 0);
        this.r.i(0, 0, null);
        in.swiggy.android.discovery.backToTop.c cVar = this.f42912h;
        cVar.a(0);
        in.swiggy.android.tejas.feature.home.model.b bVar = cVar.p;
        Integer num = cVar.o;
        if (bVar != null && num != null) {
            int iIntValue = num.intValue();
            androidx.appcompat.app.t0 t0Var = cVar.f41645c;
            String requestId = bVar.getRequestId();
            String strD = bVar.d();
            requestId.getClass();
            strD.getClass();
            in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) t0Var.b;
            aVar.d(aVar.s("food-page", "click-back-to-top-crouton", "", 0, androidx.appcompat.app.t0.h(strD), androidx.appcompat.app.t0.j(iIntValue, requestId)));
        }
        ObservableBoolean observableBoolean3 = this.l3;
        observableBoolean3.f(true);
        observableBoolean3.b();
        t1 t1VarW4 = w4();
        if (t1VarW4.x != null) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(t1VarW4), null, null, new PathwayUseCase$onBackTopTop$1$1(t1VarW4, null), 3);
        }
    }

    public final boolean R4(in.swiggy.android.clusterwidget.k kVar, in.swiggy.android.clusterwidget.k kVar2, in.swiggy.android.tejas.feature.listing.l lVar) {
        ObservableInt observableInt;
        kVar.getClass();
        lVar.getClass();
        int i2 = 0;
        if (kVar2 != null) {
            this.q.k(kVar);
            return false;
        }
        Object obj = N4().get();
        obj.getClass();
        in.swiggy.android.listingkit.widgets.c cVar = (in.swiggy.android.listingkit.widgets.c) obj;
        Object obj2 = M4().get();
        obj2.getClass();
        in.swiggy.android.viewmodelfactoryutils.l lVar2 = (in.swiggy.android.viewmodelfactoryutils.l) obj2;
        HashMap mapJ4 = J4();
        String strF = I4().f(StoreType.PRIMARY);
        String str = strF == null ? "" : strF;
        y0 y0Var = this.f42909e;
        String str2 = y0Var != null ? ((in.swiggy.android.discovery.pageviewmodels.k) y0Var).x3 : null;
        kVar.F0(cVar, lVar2, this.N2, mapJ4, str, str2 == null ? "" : str2, w4().b4());
        if (kVar.S == null) {
            return true;
        }
        boolean z = w4().D;
        ObservableBoolean observableBoolean = this.g3;
        if (z) {
            observableBoolean.f(true);
        }
        t1 t1VarW4 = w4();
        t1VarW4.getClass();
        observableBoolean.getClass();
        t1VarW4.x = kVar.S;
        t1VarW4.z.f(kVar);
        t1VarW4.B.f(true);
        in.swiggy.android.mxn.grid.viewmodels.utils.a aVar = t1VarW4.q;
        aVar.getClass();
        HashMap map = new HashMap();
        map.put("pathway_visible", Boolean.TRUE);
        aVar.f59717a.a("pathway_widget_visibility", map);
        in.swiggy.android.mxn.instamart.pathways.g gVar = kVar.S;
        if (gVar != null) {
            t1VarW4.S3(gVar);
        }
        t1VarW4.R3();
        if (t1VarW4.D) {
            t1VarW4.s.f(false);
            t1VarW4.E.f(true);
            t1VarW4.n.setValue(new in.swiggy.android.commons.utils.l(new k2(true, in.swiggy.android.tejas.feature.instamart.pathways.model.b.a((in.swiggy.android.tejas.feature.instamart.pathways.model.b) t1VarW4.N.getF87262a(), LoaderAnimationStats.PLAY_LOTTIE_LOADER), new p1(i2, observableBoolean, t1VarW4))));
        } else {
            in.swiggy.android.mxn.instamart.pathways.g gVar2 = t1VarW4.x;
            if (gVar2 != null) {
                gVar2.f59913f = true;
            }
        }
        t1VarW4.d4();
        t1VarW4.e4();
        t1VarW4.f4();
        in.swiggy.android.mxn.instamart.pathways.g gVar3 = t1VarW4.x;
        if (gVar3 != null && (observableInt = gVar3.f59919l) != null) {
            observableInt.z(t1VarW4.S);
        }
        kVar.init();
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:125:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:90:0x0212  */
    /* JADX WARN: Code duplicated, block: B:98:0x022e  */
    public final void S4(in.swiggy.android.tejas.commons.error.s sVar, Integer num, ApiSource apiSource) {
        int i2;
        Function0 function0;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        q qVar = this.f42908d;
        if (in.swiggy.android.dish.dishviewmodels.s.S(qVar)) {
            in.swiggy.android.discovery.reorder.p pVar = this.M;
            if (pVar == null) {
                Intrinsics.l("reOrderOnSearchRepository");
                throw null;
            }
            pVar.a(EmptyList.f87280a);
        }
        if (this.q.f(apiSource)) {
            x5();
        }
        y0 y0Var = this.f42909e;
        if (y0Var != null) {
            ((in.swiggy.android.discovery.pageviewmodels.k) y0Var).X3();
        }
        y0 y0Var2 = this.f42909e;
        final int i3 = 0;
        if (y0Var2 != null) {
            in.swiggy.android.discovery.pageviewmodels.k kVar = (in.swiggy.android.discovery.pageviewmodels.k) y0Var2;
            q qVar2 = kVar.f42242d;
            kVar.y3.setValue(new in.swiggy.android.commons.utils.l(j2.f57306a));
            y yVar = kVar.L3;
            if (yVar != null) {
                yVar.U1 = false;
                in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) yVar.o.e();
                if (iVar != null) {
                    iVar.u(false);
                }
            }
            kVar.m2.f(false);
            o oVar = kVar.O3;
            if (oVar != null && (observableBoolean3 = oVar.Z) != null) {
                observableBoolean3.f(false);
            }
            o oVar2 = kVar.O3;
            if (oVar2 != null && (observableBoolean2 = oVar2.c0) != null) {
                observableBoolean2.f(false);
            }
            o oVar3 = kVar.O3;
            if (oVar3 != null && (observableInt = oVar3.H) != null) {
                observableInt.f(0);
            }
            o oVar4 = kVar.O3;
            if (oVar4 != null && (observableBoolean = oVar4.I) != null) {
                observableBoolean.f(false);
            }
            if (kVar.e1 == null) {
                Intrinsics.l("differentialAppExperienceProvider");
                throw null;
            }
            if (qVar2.k() == DiscoveryType.LANDING) {
                kVar.A4().f(qVar2.c());
            }
        }
        final int i4 = 1;
        this.W2.f(true);
        if (!qVar.z()) {
            in.swiggy.android.discovery.splitpage.i iVar2 = new in.swiggy.android.discovery.splitpage.i("", "", this.T3.b, null, qVar.c(), null, false, z4(), null, null, null, null, null, 129984);
            dagger.b bVar = this.X;
            if (bVar == null) {
                Intrinsics.l("splitCardHeaderViewModelMembersInjector");
                throw null;
            }
            bVar.injectMembers(iVar2);
            this.q2.f(iVar2);
        }
        ObservableBoolean observableBoolean4 = this.j3;
        observableBoolean4.f(true);
        observableBoolean4.b();
        this.O3.f(false);
        this.s3.f(false);
        this.t3.f(false);
        this.i3.f(true);
        this.g3.f(false);
        if (this.y2 && in.swiggy.android.dish.dishviewmodels.s.O(qVar) && com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) Z3().get())).a())) {
            dagger.a aVar = this.l2;
            if (aVar == null) {
                Intrinsics.l("splashTimeInstrumenter");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            in.swiggy.android.splashrevamped.b.a((in.swiggy.android.splashrevamped.b) obj, SplashInstrumentationEvent.IMHomeItemVisibleTime);
        }
        boolean zR = in.swiggy.android.dish.dishviewmodels.s.R(qVar);
        ObservableBoolean observableBoolean5 = this.x4;
        if (zR) {
            observableBoolean5.f(true);
        }
        in.swiggy.android.logging.error.a aVar2 = new in.swiggy.android.logging.error.a(z4(), "mReferrer");
        boolean zContains = kotlin.collections.a0.j(LayoutType.DINEOUT, LayoutType.EVENTS).contains(qVar.o());
        ObservableBoolean observableBoolean6 = this.z4;
        if (zContains && !observableBoolean6.b) {
            final in.swiggy.android.viewmodelfactoryutils.error.c cVar = this.Z2;
            if (cVar != null) {
                in.swiggy.android.viewmodelfactoryutils.f fVar = cVar.f68391a;
                sVar.getClass();
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
                Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
                if (sVar instanceof in.swiggy.android.tejas.commons.error.g) {
                    ref$ObjectRef.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.dineout_something_went_wrong);
                    ref$ObjectRef2.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.dineout_something_went_wrong_description);
                    i2 = in.swiggy.dls.componentkit.f.dls_ck_error_placeholder;
                    ref$ObjectRef3.f87429a = "internal-server-error";
                    ref$ObjectRef4.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.refresh);
                    function0 = new Function0() { // from class: in.swiggy.android.viewmodelfactoryutils.error.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i5 = i3;
                            c cVar2 = cVar;
                            switch (i5) {
                                case 0:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 1:
                                    cVar2.b.invoke();
                                    break;
                                case 2:
                                    cVar2.b.invoke();
                                    break;
                                case 3:
                                    cVar2.b.invoke();
                                    break;
                                case 4:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 5:
                                    cVar2.b.invoke();
                                    break;
                                case 6:
                                    cVar2.b.invoke();
                                    break;
                                case 7:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 8:
                                    cVar2.f68392c.invoke();
                                    break;
                                default:
                                    cVar2.f68392c.invoke();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else if (sVar instanceof in.swiggy.android.tejas.commons.error.j) {
                    ref$ObjectRef.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.we_are_sorry);
                    ref$ObjectRef2.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.dineout_unavailable);
                    i2 = in.swiggy.dls.componentkit.f.dls_ck_error_placeholder;
                    ref$ObjectRef3.f87429a = "click-location-unserviceable-retry";
                    ref$ObjectRef4.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.change_location);
                    final int i5 = 2;
                    function0 = new Function0() { // from class: in.swiggy.android.viewmodelfactoryutils.error.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i6 = i5;
                            c cVar2 = cVar;
                            switch (i6) {
                                case 0:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 1:
                                    cVar2.b.invoke();
                                    break;
                                case 2:
                                    cVar2.b.invoke();
                                    break;
                                case 3:
                                    cVar2.b.invoke();
                                    break;
                                case 4:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 5:
                                    cVar2.b.invoke();
                                    break;
                                case 6:
                                    cVar2.b.invoke();
                                    break;
                                case 7:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 8:
                                    cVar2.f68392c.invoke();
                                    break;
                                default:
                                    cVar2.f68392c.invoke();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else if (sVar instanceof in.swiggy.android.tejas.commons.error.b) {
                    in.swiggy.android.tejas.commons.error.b bVar2 = (in.swiggy.android.tejas.commons.error.b) sVar;
                    String strB = bVar2.b();
                    if (strB == null) {
                        strB = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.we_are_sorry);
                    } else {
                        if (StringsKt.T(strB)) {
                            strB = null;
                        }
                        if (strB == null) {
                            strB = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.we_are_sorry);
                        }
                    }
                    ref$ObjectRef.f87429a = strB;
                    String strA = bVar2.a();
                    if (strA == null) {
                        strA = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.dineout_unavailable);
                    } else {
                        if (StringsKt.T(strA)) {
                            strA = null;
                        }
                        if (strA == null) {
                            strA = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.dineout_unavailable);
                        }
                    }
                    ref$ObjectRef2.f87429a = strA;
                    i2 = in.swiggy.dls.componentkit.f.dls_ck_error_placeholder;
                    ref$ObjectRef3.f87429a = "click-location-black-zone-retry";
                    ref$ObjectRef4.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.change_location);
                    final int i6 = 3;
                    function0 = new Function0() { // from class: in.swiggy.android.viewmodelfactoryutils.error.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i7 = i6;
                            c cVar2 = cVar;
                            switch (i7) {
                                case 0:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 1:
                                    cVar2.b.invoke();
                                    break;
                                case 2:
                                    cVar2.b.invoke();
                                    break;
                                case 3:
                                    cVar2.b.invoke();
                                    break;
                                case 4:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 5:
                                    cVar2.b.invoke();
                                    break;
                                case 6:
                                    cVar2.b.invoke();
                                    break;
                                case 7:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 8:
                                    cVar2.f68392c.invoke();
                                    break;
                                default:
                                    cVar2.f68392c.invoke();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else if (sVar instanceof in.swiggy.android.tejas.commons.error.o) {
                    ref$ObjectRef.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.dineout_something_went_wrong);
                    ref$ObjectRef2.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.dineout_something_went_wrong_description);
                    i2 = in.swiggy.dls.componentkit.f.dls_ck_error_placeholder;
                    ref$ObjectRef3.f87429a = "throttle-error";
                    ref$ObjectRef4.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.refresh);
                    final int i7 = 4;
                    function0 = new Function0() { // from class: in.swiggy.android.viewmodelfactoryutils.error.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i8 = i7;
                            c cVar2 = cVar;
                            switch (i8) {
                                case 0:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 1:
                                    cVar2.b.invoke();
                                    break;
                                case 2:
                                    cVar2.b.invoke();
                                    break;
                                case 3:
                                    cVar2.b.invoke();
                                    break;
                                case 4:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 5:
                                    cVar2.b.invoke();
                                    break;
                                case 6:
                                    cVar2.b.invoke();
                                    break;
                                case 7:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 8:
                                    cVar2.f68392c.invoke();
                                    break;
                                default:
                                    cVar2.f68392c.invoke();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else if ((sVar instanceof in.swiggy.android.tejas.commons.error.m) || (sVar instanceof in.swiggy.android.tejas.commons.error.l)) {
                    ref$ObjectRef.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.we_are_sorry);
                    ref$ObjectRef2.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.dineout_unavailable);
                    i2 = in.swiggy.dls.componentkit.f.dls_ck_error_placeholder;
                    ref$ObjectRef3.f87429a = "click-location-unserviceable-retry";
                    ref$ObjectRef4.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.change_location);
                    final int i8 = 5;
                    function0 = new Function0() { // from class: in.swiggy.android.viewmodelfactoryutils.error.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i9 = i8;
                            c cVar2 = cVar;
                            switch (i9) {
                                case 0:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 1:
                                    cVar2.b.invoke();
                                    break;
                                case 2:
                                    cVar2.b.invoke();
                                    break;
                                case 3:
                                    cVar2.b.invoke();
                                    break;
                                case 4:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 5:
                                    cVar2.b.invoke();
                                    break;
                                case 6:
                                    cVar2.b.invoke();
                                    break;
                                case 7:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 8:
                                    cVar2.f68392c.invoke();
                                    break;
                                default:
                                    cVar2.f68392c.invoke();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else if (sVar instanceof in.swiggy.android.tejas.commons.error.e) {
                    in.swiggy.android.tejas.commons.error.e eVar = (in.swiggy.android.tejas.commons.error.e) sVar;
                    String strB2 = eVar.b();
                    if (strB2 == null) {
                        strB2 = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.we_are_sorry);
                    } else {
                        if (StringsKt.T(strB2)) {
                            strB2 = null;
                        }
                        if (strB2 == null) {
                            strB2 = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.we_are_sorry);
                        }
                    }
                    ref$ObjectRef.f87429a = strB2;
                    String strA2 = eVar.a();
                    if (strA2 == null) {
                        strA2 = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.dineout_unavailable);
                    } else {
                        if (StringsKt.T(strA2)) {
                            strA2 = null;
                        }
                        if (strA2 == null) {
                            strA2 = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.dineout_unavailable);
                        }
                    }
                    ref$ObjectRef2.f87429a = strA2;
                    i2 = in.swiggy.dls.componentkit.f.dls_ck_error_placeholder;
                    ref$ObjectRef3.f87429a = "faulty_link_error";
                    ref$ObjectRef4.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.change_location);
                    final int i9 = 6;
                    function0 = new Function0() { // from class: in.swiggy.android.viewmodelfactoryutils.error.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i10 = i9;
                            c cVar2 = cVar;
                            switch (i10) {
                                case 0:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 1:
                                    cVar2.b.invoke();
                                    break;
                                case 2:
                                    cVar2.b.invoke();
                                    break;
                                case 3:
                                    cVar2.b.invoke();
                                    break;
                                case 4:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 5:
                                    cVar2.b.invoke();
                                    break;
                                case 6:
                                    cVar2.b.invoke();
                                    break;
                                case 7:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 8:
                                    cVar2.f68392c.invoke();
                                    break;
                                default:
                                    cVar2.f68392c.invoke();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else if (sVar instanceof in.swiggy.android.tejas.commons.error.c) {
                    ref$ObjectRef.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.dineout_something_went_wrong);
                    ref$ObjectRef2.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.dineout_something_went_wrong_description);
                    i2 = in.swiggy.dls.componentkit.f.dls_ck_error_placeholder;
                    ref$ObjectRef3.f87429a = "service-error";
                    ref$ObjectRef4.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.refresh);
                    final int i10 = 7;
                    function0 = new Function0() { // from class: in.swiggy.android.viewmodelfactoryutils.error.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i11 = i10;
                            c cVar2 = cVar;
                            switch (i11) {
                                case 0:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 1:
                                    cVar2.b.invoke();
                                    break;
                                case 2:
                                    cVar2.b.invoke();
                                    break;
                                case 3:
                                    cVar2.b.invoke();
                                    break;
                                case 4:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 5:
                                    cVar2.b.invoke();
                                    break;
                                case 6:
                                    cVar2.b.invoke();
                                    break;
                                case 7:
                                    cVar2.f68392c.invoke();
                                    break;
                                case 8:
                                    cVar2.f68392c.invoke();
                                    break;
                                default:
                                    cVar2.f68392c.invoke();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                } else if (sVar instanceof in.swiggy.android.tejas.commons.error.q) {
                    in.swiggy.android.commons.utils.contextservice.c cVar2 = cVar.f68393d;
                    if (cVar2 == null) {
                        Intrinsics.l("contextService");
                        throw null;
                    }
                    if (((in.swiggy.android.commons.utils.contextservice.b) cVar2).J()) {
                        ref$ObjectRef.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.dineout_something_went_wrong);
                        ref$ObjectRef2.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.dineout_something_went_wrong_description);
                        i2 = in.swiggy.dls.componentkit.f.dls_ck_error_placeholder;
                        ref$ObjectRef3.f87429a = "miscellaneous_error";
                        ref$ObjectRef4.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.refresh);
                        final int i11 = 8;
                        function0 = new Function0() { // from class: in.swiggy.android.viewmodelfactoryutils.error.a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i12 = i11;
                                c cVar3 = cVar;
                                switch (i12) {
                                    case 0:
                                        cVar3.f68392c.invoke();
                                        break;
                                    case 1:
                                        cVar3.b.invoke();
                                        break;
                                    case 2:
                                        cVar3.b.invoke();
                                        break;
                                    case 3:
                                        cVar3.b.invoke();
                                        break;
                                    case 4:
                                        cVar3.f68392c.invoke();
                                        break;
                                    case 5:
                                        cVar3.b.invoke();
                                        break;
                                    case 6:
                                        cVar3.b.invoke();
                                        break;
                                    case 7:
                                        cVar3.f68392c.invoke();
                                        break;
                                    case 8:
                                        cVar3.f68392c.invoke();
                                        break;
                                    default:
                                        cVar3.f68392c.invoke();
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    } else {
                        ref$ObjectRef.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.no_internet);
                        ref$ObjectRef2.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.no_internet_description);
                        i2 = in.swiggy.dls.componentkit.f.dls_ck_error_placeholder;
                        ref$ObjectRef3.f87429a = "internet-error";
                        ref$ObjectRef4.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.refresh);
                        final int i12 = 9;
                        function0 = new Function0() { // from class: in.swiggy.android.viewmodelfactoryutils.error.a
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i13 = i12;
                                c cVar3 = cVar;
                                switch (i13) {
                                    case 0:
                                        cVar3.f68392c.invoke();
                                        break;
                                    case 1:
                                        cVar3.b.invoke();
                                        break;
                                    case 2:
                                        cVar3.b.invoke();
                                        break;
                                    case 3:
                                        cVar3.b.invoke();
                                        break;
                                    case 4:
                                        cVar3.f68392c.invoke();
                                        break;
                                    case 5:
                                        cVar3.b.invoke();
                                        break;
                                    case 6:
                                        cVar3.b.invoke();
                                        break;
                                    case 7:
                                        cVar3.f68392c.invoke();
                                        break;
                                    case 8:
                                        cVar3.f68392c.invoke();
                                        break;
                                    default:
                                        cVar3.f68392c.invoke();
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    }
                } else {
                    ref$ObjectRef.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.we_are_sorry);
                    ref$ObjectRef2.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.dineout_unavailable);
                    i2 = in.swiggy.dls.componentkit.f.dls_ck_error_placeholder;
                    ref$ObjectRef3.f87429a = "click-location-unserviceable-retry";
                    ref$ObjectRef4.f87429a = cVar.a().getString(in.swiggy.android.viewmodelfactoryutils.k.change_location);
                    function0 = new Function0() { // from class: in.swiggy.android.viewmodelfactoryutils.error.a
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i13 = i4;
                            c cVar3 = cVar;
                            switch (i13) {
                                case 0:
                                    cVar3.f68392c.invoke();
                                    break;
                                case 1:
                                    cVar3.b.invoke();
                                    break;
                                case 2:
                                    cVar3.b.invoke();
                                    break;
                                case 3:
                                    cVar3.b.invoke();
                                    break;
                                case 4:
                                    cVar3.f68392c.invoke();
                                    break;
                                case 5:
                                    cVar3.b.invoke();
                                    break;
                                case 6:
                                    cVar3.b.invoke();
                                    break;
                                case 7:
                                    cVar3.f68392c.invoke();
                                    break;
                                case 8:
                                    cVar3.f68392c.invoke();
                                    break;
                                default:
                                    cVar3.f68392c.invoke();
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
                CharSequence charSequence = (CharSequence) ref$ObjectRef.f87429a;
                if (charSequence != null && charSequence.length() != 0) {
                    in.swiggy.android.analytics.interfaces.a aVar3 = cVar.f68395f;
                    if (aVar3 == null) {
                        Intrinsics.l("eventHandler");
                        throw null;
                    }
                    in.swiggy.android.logging.error.b.e(aVar3, (String) ref$ObjectRef.f87429a, (String) ref$ObjectRef2.f87429a, (String) ref$ObjectRef3.f87429a, aVar2, null, null, 96);
                    in.swiggy.android.analytics.interfaces.a aVar4 = cVar.f68395f;
                    if (aVar4 == null) {
                        Intrinsics.l("eventHandler");
                        throw null;
                    }
                    in.swiggy.android.logging.error.b.c(aVar4, (String) ref$ObjectRef.f87429a, (String) ref$ObjectRef2.f87429a, (String) ref$ObjectRef4.f87429a, (String) ref$ObjectRef3.f87429a, aVar2, null);
                    in.swiggy.android.viewmodelfactoryutils.error.b bVar3 = new in.swiggy.android.viewmodelfactoryutils.error.b(function0, cVar, ref$ObjectRef, ref$ObjectRef2, ref$ObjectRef4, ref$ObjectRef3, aVar2, 0);
                    in.swiggy.android.commonsui.model.c cVar3 = new in.swiggy.android.commonsui.model.c(i2);
                    String str = (String) ref$ObjectRef.f87429a;
                    String str2 = (String) ref$ObjectRef2.f87429a;
                    String str3 = (String) ref$ObjectRef4.f87429a;
                    fVar.getClass();
                    fVar.Y3(cVar3, str, str2, str3, bVar3);
                }
            }
            boolean zC5 = c5();
            in.swiggy.android.doutils.viewmodels.b bVar4 = this.X2;
            if (!zC5 || ((in.swiggy.android.commons.utils.contextservice.b) this.f42910f).J()) {
                bVar4.R3();
            } else {
                bVar4.T3(a5(), new f0(this, 0));
            }
        } else if (in.swiggy.android.dish.dishviewmodels.s.L(qVar)) {
            in.swiggy.android.viewmodelfactoryutils.error.g gVar = this.e3;
            if (gVar != null) {
                gVar.b(sVar, aVar2);
            }
        } else if (observableBoolean6.b) {
            in.swiggy.android.doutils.factories.a aVar5 = this.d3;
            if (aVar5 != null) {
                aVar5.b(sVar, aVar2);
            }
        } else if (observableBoolean5.b) {
            n4().d(sVar, aVar2, num);
        } else {
            in.swiggy.android.viewmodelfactoryutils.error.e eVar2 = this.Y2;
            if (eVar2 != null) {
                in.swiggy.android.viewmodelfactoryutils.error.e.f(eVar2, sVar, aVar2, null, false, 12);
            }
        }
        if (this.t2 && com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) Z3().get())).a())) {
            t1 t1VarW4 = w4();
            if (this.w2) {
                t1VarW4.a4(false);
                y0 y0Var3 = t1VarW4.r;
                if (y0Var3 != null) {
                    ((in.swiggy.android.discovery.pageviewmodels.k) y0Var3).N5(false);
                }
            } else {
                t1VarW4.getClass();
            }
            v5();
            b4().d();
        }
    }

    public final void T4(in.swiggy.android.giftingCartKit.operations.f fVar) {
        fVar.getClass();
        for (in.swiggy.android.mvvm.base.a aVar : this.f42916l) {
            if (aVar instanceof in.swiggy.android.giftingCartKit.interfaces.a) {
                ((in.swiggy.android.giftingCartKit.interfaces.a) aVar).O1(fVar);
            }
        }
    }

    public final void U4() {
        d4().q.f("");
        d4().f47373h.f(in.swiggy.dls.componentkit.d.dls_ck_shimmer_bg_color);
        d4().p.f(false);
        ObservableInt observableInt = d4().n;
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f42910f;
        observableInt.f(com.google.android.play.core.appupdate.b.Q(100.0f, bVar.f31949a));
        d4().f47374i.f(Integer.valueOf(bVar.b.c()));
        d4().f47375j.f(y4().getString(in.swiggy.android.commonapp.m.no_scenes_found_title));
        d4().f47377l.f(y4().getString(in.swiggy.android.commonapp.m.no_scenes_found_desc));
        d4().o.f(in.swiggy.android.commonapp.g.scene_table_error);
    }

    public final void V4(in.swiggy.android.tejas.feature.listing.l lVar) {
        in.swiggy.android.discovery.pageviewmodels.f0 f0Var = this.r;
        boolean zC = f0Var.c();
        ObservableInt observableInt = f0Var.o;
        if (zC) {
            ObservableArrayList observableArrayList = this.f42916l;
            if (!observableArrayList.isEmpty() || this.f42914j.w.b) {
                return;
            }
            boolean zL = lVar.l();
            in.swiggy.android.commons.utils.contextservice.c cVar = this.f42910f;
            if (zL) {
                int i2 = observableInt.b;
                Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().z();
                numZ.getClass();
                observableArrayList.add(new in.swiggy.android.discovery.viewmodels.p(numZ.intValue() + i2, y4().a(in.swiggy.android.commonsui.ui.f.transparent)));
                return;
            }
            List listI = lVar.i();
            if (!(listI instanceof Collection) || !listI.isEmpty()) {
                Iterator it = listI.iterator();
                while (it.hasNext()) {
                    if (((ListingCardEntity) it.next()) instanceof ClusterCardContainerEntity) {
                        int iIntValue = ((Number) this.h4.getF87262a()).intValue() + observableInt.b;
                        Integer numZ2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().z();
                        numZ2.getClass();
                        observableArrayList.add(new in.swiggy.android.discovery.viewmodels.p(numZ2.intValue() + iIntValue, y4().a(in.swiggy.android.commonsui.ui.f.transparent)));
                        return;
                    }
                }
            }
            observableArrayList.add(new in.swiggy.android.discovery.viewmodels.p(((in.swiggy.android.clusterwidget.masthead.b) this.f42915k.get()).a(), y4().a(in.swiggy.android.commonsui.ui.f.transparent)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:339:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:353:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:426:0x088f  */
    /* JADX WARN: Code duplicated, block: B:527:0x0abc  */
    /* JADX WARN: Code duplicated, block: B:541:0x0b33  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [in.swiggy.android.tejas.im.configs.k] */
    /* JADX WARN: Type inference failed for: r12v52 */
    /* JADX WARN: Type inference failed for: r27v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r28v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r28v5 */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r29v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r2v132, types: [java.lang.Integer, java.lang.String] */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r6v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v27, types: [java.util.ArrayList] */
    public final void W4(in.swiggy.android.tejas.h hVar, int i2, ApiSource apiSource) throws Throwable {
        Throwable th;
        ?? r12;
        in.swiggy.android.tejas.feature.listing.l lVar;
        String str;
        int iIntValue;
        String strN;
        Map mapL;
        String strF;
        Object next;
        String title;
        String str2;
        String title2;
        in.swiggy.android.tejas.feature.home.transformers.config.i iVar;
        SearchBarItem searchBarItem;
        String strA;
        String strA2;
        ?? C;
        in.swiggy.android.tejas.feature.listing.searchbarhint.model.b bVarA;
        List listA;
        in.swiggy.android.tejas.feature.listing.searchbarhint.model.b bVarA2;
        in.swiggy.android.tejas.feature.listing.searchbarhint.model.b bVarA3;
        List listB;
        SearchBarItem searchBarItem2;
        boolean z;
        String str3;
        boolean z2;
        CTA cta;
        CTA cta2;
        CTA cta3;
        boolean z3;
        boolean z4;
        HashMap map;
        ObservableBoolean observableBoolean = this.l3;
        MediatorLiveData mediatorLiveData = this.A;
        ObservableBoolean observableBoolean2 = this.E2;
        ObservableArrayList observableArrayList = this.f42916l;
        in.swiggy.android.discovery.helpers.c cVar = this.q;
        HashMap map2 = this.N2;
        q qVar = this.f42908d;
        in.swiggy.android.pagination.d dVar = this.p4;
        String str4 = dVar.f61615l;
        boolean z5 = str4 == null || StringsKt.T(str4);
        this.s3.f(true);
        if (cVar.f(apiSource)) {
            y5();
        }
        in.swiggy.android.discovery.viewmodels.y yVar = (in.swiggy.android.discovery.viewmodels.y) this.C2.b;
        boolean z6 = (yVar == null || (map = yVar.d3) == null || !(map.isEmpty() ^ true)) ? false : true;
        if (o4().L || !this.y2 || z6) {
            observableBoolean = observableBoolean;
            z5 = z5;
            th = null;
        } else {
            in.swiggy.android.tejas.feature.listing.l lVar2 = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
            qVar.getClass();
            if (in.swiggy.android.dish.dishviewmodels.s.O(qVar)) {
                LambdaSubscriber lambdaSubscriber = this.f3;
                if (lambdaSubscriber != null) {
                    if (lambdaSubscriber.isDisposed()) {
                        lambdaSubscriber = null;
                    }
                    if (lambdaSubscriber != null) {
                        SubscriptionHelper.cancel(lambdaSubscriber);
                    }
                }
                dagger.a aVar = this.p0;
                if (aVar == null) {
                    Intrinsics.l("listingRefreshUtils");
                    throw null;
                }
                th = null;
                long jA = ((in.swiggy.android.apputils.l) aVar.get()).a(lVar2.c());
                Object f87262a = this.c3.getF87262a();
                f87262a.getClass();
                io.reactivex.disposables.b bVarL = io.reactivex.d.q(jA, TimeUnit.SECONDS, (io.reactivex.s) f87262a).l(new v(3, new a0(this, 2)), new com.squareup.wire.a(new in.swiggy.android.discovery.pageviewmodels.z(7), 24));
                this.f3 = (LambdaSubscriber) bVarL;
                this.a3.b(bVarL);
            } else {
                th = null;
            }
            y0 y0Var = this.f42909e;
            if (y0Var != null) {
                ((in.swiggy.android.discovery.pageviewmodels.k) y0Var).b5(apiSource, (in.swiggy.android.tejas.feature.listing.l) hVar.c());
            }
            if (!qVar.y() || apiSource != ApiSource.Filters || (observableArrayList != null && observableArrayList.isEmpty())) {
                z3 = false;
                break;
            }
            Iterator it = observableArrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                        z3 = true;
                        break;
                    }
                } else {
                    z3 = false;
                    break;
                }
            }
            if (k5() || z3) {
                z4 = true;
            } else if (cVar.j(apiSource, (in.swiggy.android.tejas.feature.listing.l) hVar.c())) {
                z4 = true;
                j4.r(observableArrayList, 1);
            } else {
                z4 = true;
                observableArrayList.clear();
            }
            observableBoolean2.f(z4);
            observableBoolean2.b();
        }
        in.swiggy.android.tejas.feature.listing.l lVar3 = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
        List listF = lVar3.f();
        if (listF != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listF) {
                if (obj instanceof in.swiggy.android.tejas.im.configs.k) {
                    arrayList.add(obj);
                }
            }
            r12 = (in.swiggy.android.tejas.im.configs.k) CollectionsKt.firstOrNull(arrayList);
        } else {
            r12 = th;
        }
        if (r12 != 0) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listF) {
                in.swiggy.android.tejas.feature.listing.l lVar4 = lVar3;
                if (obj2 instanceof in.swiggy.android.tejas.im.configs.c) {
                    arrayList2.add(obj2);
                }
                lVar3 = lVar4;
            }
            lVar = lVar3;
            in.swiggy.android.tejas.im.configs.c cVar2 = (in.swiggy.android.tejas.im.configs.c) CollectionsKt.firstOrNull(arrayList2);
            String strF2 = r12.f();
            int iG = r12.g();
            int iD = r12.d();
            int iC = r12.c();
            Object text = (cVar2 == null || (cta3 = cVar2.getCta()) == null) ? th : cta3.getText();
            ?? r28 = text == null ? "" : text;
            Object type = (cVar2 == null || (cta2 = cVar2.getCta()) == null) ? th : cta2.getType();
            ?? r29 = type == null ? "" : type;
            Object link = (cVar2 == null || (cta = cVar2.getCta()) == null) ? th : cta.getLink();
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.n0(new in.swiggy.android.mndutils.model.h(strF2, iG, iD, iC, r28, r29, link == null ? "" : link, (String) this.E3.get("metainfo"), r12.e().a(), r12.b().a()))));
        } else {
            lVar = lVar3;
        }
        map2.put(kotlin.jvm.internal.q.a(in.swiggy.android.discovery.viewmodels.e.class), qVar.v());
        if (in.swiggy.android.dish.dishviewmodels.s.I(qVar)) {
            IFeatureFlags iFeatureFlags = this.f42911g;
            boolean zR = ((in.swiggy.android.discovery.datamanager.c) v4()).r();
            boolean Z = com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) Z3().get())).a());
            iFeatureFlags.getClass();
            if (Z || (com.facebook.appevents.j.O(iFeatureFlags.getValue("and_dineout_scenes_revamp_enabled_v2"), false) && zR)) {
                if (apiSource == ApiSource.Filters) {
                    y5();
                }
                map2.put(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.facets.model.b.class), WidgetVariant.VARIANT_DO_SCENES_CATEGORY_FILTERS);
            }
        }
        if (in.swiggy.android.dish.dishviewmodels.s.H(qVar)) {
            map2.put(kotlin.jvm.internal.q.a(NudgeListingCardEntity.class), WidgetVariant.VARIANT_DO_NUDGE_CALLOUT_V2);
        }
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(FilterUiType.class);
        FilterUiType filterUiType = this.L;
        if (filterUiType == null) {
            Intrinsics.l("filterUiType");
            throw null;
        }
        map2.put(fVarA, filterUiType == FilterUiType.New ? WidgetVariant.VARIANT_NEW_FILTERS : WidgetVariant.DEFAULT);
        boolean z7 = w4().B.b;
        if (((Boolean) this.H2.getF87262a()).booleanValue()) {
            map2.put(kotlin.jvm.internal.q.a(Variation.class), WidgetVariant.VARIANT_INSTAMART_SPIN_COLLECTION_ITEM);
        }
        in.swiggy.android.tejas.feature.listing.l lVar5 = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
        Bundle bundle = qVar.f42935a;
        if ((bundle != null ? bundle.getBoolean("has_its_own_bottom_bar") : false) && lVar5.e() && !o4().L && !z7) {
            y0 y0Var2 = this.f42909e;
            if (y0Var2 != null) {
                List listF2 = lVar5.f();
                y yVar2 = ((in.swiggy.android.discovery.pageviewmodels.k) y0Var2).L3;
                if (yVar2 != null) {
                    yVar2.S3(listF2);
                }
            }
            in.swiggy.android.mvvm.aarch.g gVar = this.L2;
            List listF3 = lVar5.f();
            String strH = lVar5.h();
            if (strH == null) {
                strH = "";
            }
            gVar.setValue(new in.swiggy.android.commons.utils.l(new n2(listF3, strH, qVar.c())));
        }
        if (in.swiggy.android.dish.dishviewmodels.s.L(qVar)) {
            dagger.a aVar2 = this.f2;
            if (aVar2 == null) {
                Intrinsics.l("giftingWrapperUseCase");
                throw th;
            }
            ((in.swiggy.android.discovery.gifting.f) aVar2.get()).a().a();
        }
        if (lVar.i().isEmpty() && this.y2) {
            boolean zEquals = qVar.j().equals(CollectionType.QUICKS_OFFERZONE.getValue());
            int i3 = in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL;
            if (zEquals) {
                List listF4 = lVar.f();
                if (listF4 != null && !listF4.isEmpty()) {
                    r5(lVar.f());
                    return;
                } else {
                    ?? r2 = th;
                    S4(new in.swiggy.android.tejas.commons.error.g(7, r2, r2, r2), Integer.valueOf(in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL), apiSource);
                    return;
                }
            }
            if (qVar.g() == CollectionType.QUICKS) {
                r5(lVar.f());
                Y4(apiSource);
                in.swiggy.android.discovery.reorder.p pVar = this.M;
                if (pVar == null) {
                    Intrinsics.l("reOrderOnSearchRepository");
                    throw null;
                }
                pVar.a(EmptyList.f87280a);
                y0 y0Var3 = this.f42909e;
                if (y0Var3 != null) {
                    ((in.swiggy.android.discovery.pageviewmodels.k) y0Var3).m5();
                }
            } else {
                in.swiggy.android.tejas.commons.error.s mVar = in.swiggy.android.dish.dishviewmodels.s.R(qVar) ? new in.swiggy.android.tejas.commons.error.m() : (lVar.l() && kotlin.collections.a0.j(LayoutType.DINEOUT, LayoutType.EVENTS).contains(qVar.o())) ? new in.swiggy.android.tejas.commons.error.j(null, null) : new in.swiggy.android.tejas.commons.error.g(7, null, null, null);
                if (in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
                    i3 = -2;
                }
                S4(mVar, Integer.valueOf(i3), apiSource);
            }
            str = "";
        } else {
            this.W2.f(false);
            in.swiggy.android.repositories.listing.b bVar = in.swiggy.android.repositories.listing.b.f62800a;
            in.swiggy.android.tejas.feature.listing.l lVar6 = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
            k1 k1VarO4 = o4();
            List listI = lVar6.i();
            k1VarO4.getClass();
            listI.getClass();
            str = "";
            if (com.facebook.appevents.j.C(Boolean.valueOf(k1VarO4.F))) {
                Iterator it2 = listI.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    Iterator it3 = it2;
                    if (((ListingCardEntity) next) instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                        break;
                    } else {
                        it2 = it3;
                    }
                }
                k1VarO4.F = next != null;
            }
            if (k1VarO4.F) {
                if (E4().f62804e) {
                    E4().f62803d = lVar6;
                    E4().f62801a.onNext(bVar);
                } else {
                    q5(i2, apiSource, hVar, lVar6);
                }
            } else if (E4().f62804e) {
                E4().f62803d = lVar6;
                E4().f62801a.onNext(bVar);
            } else {
                if (o4().L && observableArrayList.size() > 0) {
                    observableArrayList.subList(o4().G + 1, observableArrayList.size()).clear();
                    this.v3 = observableArrayList.size();
                } else if (k5() && dVar.f61615l == null && observableArrayList.size() > 0 && qVar.z()) {
                    int size = observableArrayList.size();
                    int i4 = this.R3;
                    if (i4 >= 0 && i4 <= size) {
                        j4.r(observableArrayList, i4);
                    }
                    H4().l(this.R3, false);
                } else {
                    int i5 = -1;
                    if (qVar.y() && apiSource == ApiSource.Filters && dVar.f61615l == null && observableArrayList.size() > 0) {
                        Iterator it4 = observableArrayList.iterator();
                        int i6 = 0;
                        while (true) {
                            if (!it4.hasNext()) {
                                i6 = -1;
                                break;
                            } else if (((in.swiggy.android.mvvm.base.a) it4.next()) instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                        if (i6 >= 0) {
                            iIntValue = i6 + 1;
                        } else {
                            Iterator it5 = observableArrayList.iterator();
                            int i7 = 0;
                            while (it5.hasNext()) {
                                if (((in.swiggy.android.mvvm.base.a) it5.next()) instanceof in.swiggy.android.feature.search.facets.u) {
                                    i5 = i7;
                                    break;
                                }
                                i7++;
                            }
                            Integer numValueOf = Integer.valueOf(i5);
                            if (i5 < 0) {
                                numValueOf = null;
                            }
                            iIntValue = numValueOf != null ? numValueOf.intValue() : observableArrayList.size();
                        }
                        if (iIntValue >= 0 && iIntValue <= observableArrayList.size()) {
                            j4.r(observableArrayList, iIntValue);
                        }
                        this.v3 = observableArrayList.size() - 1;
                    } else if (dVar.f61615l == null && this.y2) {
                        if (cVar.j(apiSource, (in.swiggy.android.tejas.feature.listing.l) hVar.c())) {
                            j4.r(observableArrayList, 1);
                        } else {
                            observableArrayList.clear();
                        }
                        this.v3 = -1;
                    }
                }
                o4().L = false;
                q5(i2, apiSource, hVar, lVar6);
            }
            Map mapG = in.swiggy.android.dish.dishviewmodels.s.T(qVar) ? kotlin.collections.p0.g(new Pair("bl", "IM"), new Pair("storeId", I4().f(StoreType.PRIMARY)), new Pair("pageType", in.swiggy.android.dish.dishviewmodels.s.C(qVar) ? "global_reorder" : "IM_reorder")) : kotlin.collections.p0.g(new Pair("bl", "IM"), new Pair("storeId", I4().f(StoreType.PRIMARY)));
            Map map3 = (!qVar.A() ? !(!qVar.B() || (strN = qVar.n()) == null || (mapL = kotlin.collections.p0.l(mapG, new Pair("layoutId", strN))) == null) : !((strF = qVar.f()) == null || (mapL = kotlin.collections.p0.l(mapG, new Pair("collectionId", strF))) == null)) ? mapG : mapL;
            if (this.y2 && in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
                s4().p(s4().v(9999, qVar.s(), "screen-view", "-", map3));
            }
            ObservableBoolean observableBoolean3 = this.j3;
            if (cVar.g(apiSource)) {
                mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new m2(in.swiggy.android.foodcommons.h.refresh_complete_sound)));
                ObservableBoolean observableBoolean4 = this.p3;
                observableBoolean4.f(false);
                observableBoolean4.b();
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryListingUseCase$handleSuccessResponseEnd$1(this, null), 3);
                observableBoolean3.f(true);
                observableBoolean3.b();
                mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new m4(in.swiggy.android.dish.dishviewmodels.s.S(qVar) ? "hide_location_and_bottom_bar" : "default", 4, true, false)));
                mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.y(new a0(this, 4))));
            }
        }
        if (in.swiggy.android.dish.dishviewmodels.s.O(qVar) && this.y2 && apiSource == ApiSource.Others) {
            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) r4().get())).f85010f.getValue()).f84864a;
            if (in.swiggy.android.restaurantlistingpage.repeatitems.e.f62869a) {
                z2 = false;
            } else {
                in.swiggy.koordinates.core.e eVar2 = in.swiggy.android.restaurantlistingpage.repeatitems.e.f62870c;
                if (eVar2 != null) {
                    if (eVar != null) {
                        double dAbs = Math.abs(eVar2.f85061a - eVar.f85061a);
                        in.swiggy.koordinates.core.e eVar3 = in.swiggy.android.restaurantlistingpage.repeatitems.e.f62870c;
                        double dAbs2 = Math.abs((eVar3 != null ? eVar3.b : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) - eVar.b);
                        if (dAbs < 0.001d && dAbs2 < 0.001d) {
                            if (System.currentTimeMillis() - in.swiggy.android.restaurantlistingpage.repeatitems.e.f62871d >= 300000) {
                                z2 = false;
                            }
                        }
                    } else if (System.currentTimeMillis() - in.swiggy.android.restaurantlistingpage.repeatitems.e.f62871d >= 300000) {
                        z2 = false;
                    }
                }
                z2 = true;
            }
            if (z2) {
                in.swiggy.android.restaurantlistingpage.repeatitems.e.f62869a = false;
                in.swiggy.android.restaurantlistingpage.repeatitems.e.b = false;
                kotlinx.coroutines.n.w(this.p, null, null, new DiscoveryListingUseCase$triggerSearchPrefetchAfterHomeApiSuccess$1(this, null), 3);
            }
            if (!h4().b && (CollectionsKt.firstOrNull(observableArrayList) instanceof in.swiggy.android.discovery.viewmodels.p)) {
                ObservableBoolean observableBoolean5 = observableBoolean;
                observableBoolean5.f(true);
                observableBoolean5.b();
            }
        }
        if (z5) {
            y0 y0Var4 = this.f42909e;
            if (y0Var4 != null) {
                boolean z8 = !((in.swiggy.android.tejas.feature.listing.l) hVar.c()).l();
                in.swiggy.android.discovery.pageviewmodels.k kVar = (in.swiggy.android.discovery.pageviewmodels.k) y0Var4;
                if (kVar.f42242d.k() == DiscoveryType.LANDING) {
                    y yVarS4 = kVar.s4();
                    if (in.swiggy.android.dish.dishviewmodels.s.R(yVarS4.f43012d)) {
                        yVarS4.U3().g4();
                    }
                    kVar.s4().y1.f(z8);
                    b2 b2VarY4 = kVar.Y4();
                    if (!b2VarY4.p && in.swiggy.android.widget.rxcards.viewmodels.rig.o.Y(b2VarY4.f42785f, b2VarY4.f42786g, b2VarY4.f42783d)) {
                        b2VarY4.f42788i.a(b2VarY4.f42788i.s("store-menu-instamart", "impression-wishlist-cta", "-", 9999, null, androidx.compose.ui.unit.a.q("bl", "IM")));
                        b2VarY4.p = true;
                    }
                }
            }
            y0 y0Var5 = this.f42909e;
            if (y0Var5 != null) {
                in.swiggy.android.discovery.pageviewmodels.k kVar2 = (in.swiggy.android.discovery.pageviewmodels.k) y0Var5;
                MediatorLiveData mediatorLiveData2 = kVar2.y3;
                q qVar2 = kVar2.f42242d;
                if (((in.swiggy.android.utils.locationdefaulting.a) kVar2.c4().get()).f68074m) {
                    dagger.a aVar3 = kVar2.S;
                    if (aVar3 == null) {
                        Intrinsics.l("appDefaultingContext");
                        throw null;
                    }
                    in.swiggy.koordinates.addressDefaulting.models.i iVar2 = ((in.swiggy.android.compass.defaulting.d) aVar3.get()).f33063g;
                    if (iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.d) {
                        str3 = ((in.swiggy.koordinates.addressDefaulting.models.d) iVar2).f84788a.f85041a;
                    } else if (iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.f) {
                        str3 = ((in.swiggy.koordinates.addressDefaulting.models.f) iVar2).f84790a.f85041a;
                    } else {
                        str3 = iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.g ? ((in.swiggy.koordinates.addressDefaulting.models.g) iVar2).f84792a.f85041a : null;
                    }
                    if (in.swiggy.android.dish.dishviewmodels.s.O(qVar2)) {
                        if (iVar2 instanceof in.swiggy.koordinates.addressDefaulting.models.f) {
                            mediatorLiveData2.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.b1(iVar2, qVar2.c())));
                        } else {
                            mediatorLiveData2.setValue(new in.swiggy.android.commons.utils.l(new z2(str3)));
                        }
                    } else if (in.swiggy.android.dish.dishviewmodels.s.H(qVar2)) {
                        mediatorLiveData2.setValue(new in.swiggy.android.commons.utils.l(new z2(str3)));
                    }
                    ((in.swiggy.android.utils.locationdefaulting.a) kVar2.c4().get()).f68074m = false;
                }
                if (in.swiggy.android.dish.dishviewmodels.s.K(qVar2)) {
                    Object obj3 = kVar2.U4().get();
                    obj3.getClass();
                    SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                    if (!in.swiggy.android.instamart_widgets.di.b.f54524c && Integer.valueOf(sharedPreferences.getInt("giftingTooltipShownCount", 0)).intValue() < 3 && kVar2.Z1) {
                        mediatorLiveData2.setValue(new in.swiggy.android.commons.utils.l(h3.f57294a));
                    }
                }
                b2 b2VarY5 = kVar2.Y4();
                y yVar3 = kVar2.L3;
                if (yVar3 == null || !yVar3.d4()) {
                    w wVar = ((in.swiggy.android.discovery.datamanager.c) kVar2.N4()).J;
                    if (wVar != null ? ((Boolean) wVar.invoke()).booleanValue() : false) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = true;
                }
                b2VarY5.getClass();
                if (!z && b2VarY5.f42791l.b) {
                    SharedPreferences sharedPreferences2 = b2VarY5.f42787h;
                    sharedPreferences2.getClass();
                    if (!sharedPreferences2.getBoolean("bookmark_tooltip_shown_in_session", false)) {
                        b2VarY5.f42784e.setValue(new in.swiggy.android.commons.utils.l(m3.f57332a));
                    }
                }
            }
            y0 y0Var6 = this.f42909e;
            if (y0Var6 != null) {
                List listF5 = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).f();
                if (listF5 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj4 : listF5) {
                        if (obj4 instanceof in.swiggy.android.tejas.feature.home.transformers.config.i) {
                            arrayList3.add(obj4);
                        }
                    }
                    iVar = (in.swiggy.android.tejas.feature.home.transformers.config.i) CollectionsKt.firstOrNull(arrayList3);
                } else {
                    iVar = null;
                }
                y yVar4 = ((in.swiggy.android.discovery.pageviewmodels.k) y0Var6).L3;
                if (yVar4 != null) {
                    q qVar3 = yVar4.f43012d;
                    ObservableField observableField = yVar4.p1;
                    Pair pairL = ((in.swiggy.android.discovery.datamanager.c) yVar4.Z3()).l();
                    ObservableField observableField2 = yVar4.x1;
                    observableField2.f((pairL == null || (searchBarItem2 = (SearchBarItem) pairL.f87263a) == null) ? null : searchBarItem2.getPlaceholder());
                    if (kotlin.collections.a0.j(LayoutType.DINEOUT, LayoutType.EVENTS).contains(qVar3.o())) {
                        observableField.f(new SearchBarItem("", "", null, null, null, null, null, null, 252, null));
                    } else if (qVar3.o() == LayoutType.INSTAMART) {
                        ListingCardEntity listingCardEntity = (iVar == null || (listB = iVar.b()) == null) ? null : (ListingCardEntity) CollectionsKt.firstOrNull(listB);
                        in.swiggy.android.tejas.feature.listing.searchbarhint.model.c cVar3 = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.searchbarhint.model.c ? (in.swiggy.android.tejas.feature.listing.searchbarhint.model.c) listingCardEntity : null;
                        in.swiggy.android.tejas.feature.listing.searchbar.model.a aVarO = in.swiggy.android.feature.fingerprint.e.O(yVar4.b4());
                        if (cVar3 == null || (bVarA3 = cVar3.a()) == null || (strA = bVarA3.b()) == null) {
                            strA = aVarO.getPlaceholderData().getInitialPlaceHolder();
                        }
                        String str5 = strA;
                        Float fValueOf = Float.valueOf(aVarO.getHeight());
                        CTA cta4 = new CTA(aVarO.getSearchLink(), null, null, null, null, null, null, null, null, null, null, null, 4094, null);
                        if (cVar3 == null || (bVarA2 = cVar3.a()) == null || (strA2 = bVarA2.b()) == null) {
                            strA2 = aVarO.getPlaceholderData().getInitialPlaceHolder();
                        }
                        String str6 = strA2;
                        if (cVar3 == null || (bVarA = cVar3.a()) == null || (listA = bVarA.a()) == null) {
                            C = aVarO.getPlaceholderData().getTokens();
                        } else {
                            List list = listA;
                            C = new ArrayList(kotlin.collections.b0.q(list, 10));
                            Iterator it6 = list.iterator();
                            while (it6.hasNext()) {
                                C.add(((in.swiggy.android.tejas.feature.listing.searchbarhint.model.a) it6.next()).a());
                            }
                        }
                        SearchBarItem searchBarItem3 = new SearchBarItem(str5, "", fValueOf, cta4, null, str6, C, aVarO.getPlaceholderData().getStaticPlaceholder(), 16, null);
                        observableField2.f(searchBarItem3.getStaticPlaceholder());
                        observableField.f(searchBarItem3);
                        in.swiggy.android.discovery.viewmodels.n nVarU3 = yVar4.U3();
                        nVarU3.getClass();
                        nVarU3.K = searchBarItem3;
                        nVarU3.J.f(nVarU3.Z3(searchBarItem3.getInitialPlaceHolder(), searchBarItem3.getStaticPlaceholder(), searchBarItem3.getTokens()));
                    } else {
                        observableField.f(pairL != null ? (SearchBarItem) pairL.f87263a : null);
                        yVar4.U3().i4((pairL == null || (searchBarItem = (SearchBarItem) pairL.f87263a) == null) ? null : searchBarItem.getHeight());
                    }
                }
            }
        }
        if (this.y2) {
            if (qVar.A()) {
                List listF6 = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).f();
                if (listF6 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj5 : listF6) {
                        if (obj5 instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.a) {
                            arrayList4.add(obj5);
                        }
                    }
                    in.swiggy.android.tejas.feature.listing.splitcard.model.a aVar4 = (in.swiggy.android.tejas.feature.listing.splitcard.model.a) CollectionsKt.firstOrNull(arrayList4);
                    if (aVar4 == null || (title = aVar4.getTitle()) == null) {
                        title = str;
                    }
                } else {
                    title = str;
                }
                Map mapG2 = kotlin.collections.p0.g(new Pair("Name", title), new Pair("Collection ID", String.valueOf(qVar.f())), new Pair("swuid", ((in.swiggy.android.repositories.saveablecontexts.f) L4()).J()));
                Pair pair = new Pair("collection_id", String.valueOf(qVar.f()));
                List listF7 = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).f();
                if (listF7 != null) {
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj6 : listF7) {
                        if (obj6 instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.a) {
                            arrayList5.add(obj6);
                        }
                    }
                    in.swiggy.android.tejas.feature.listing.splitcard.model.a aVar5 = (in.swiggy.android.tejas.feature.listing.splitcard.model.a) CollectionsKt.firstOrNull(arrayList5);
                    if (aVar5 == null || (title2 = aVar5.getTitle()) == null) {
                        str2 = str;
                    } else {
                        str2 = title2;
                    }
                } else {
                    str2 = str;
                }
                Map mapG3 = kotlin.collections.p0.g(pair, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.COLLECTION_NAME, str2), new Pair("sid", ((in.swiggy.android.repositories.saveablecontexts.f) L4()).G()), new Pair("tid", ((in.swiggy.android.repositories.saveablecontexts.f) L4()).K()), new Pair("swuid", ((in.swiggy.android.repositories.saveablecontexts.f) L4()).J()));
                in.swiggy.android.discovery.instamart.b bVar2 = this.H;
                if (bVar2 == null) {
                    Intrinsics.l("instamartHomePageEventLogger");
                    throw null;
                }
                bVar2.a(InstamartL2PageType.COLLECTION, mapG2, mapG3);
            } else if (in.swiggy.android.dish.dishviewmodels.s.O(qVar)) {
                in.swiggy.android.discovery.instamart.b bVar3 = this.H;
                if (bVar3 == null) {
                    Intrinsics.l("instamartHomePageEventLogger");
                    throw null;
                }
                String strG = ((in.swiggy.android.repositories.saveablecontexts.f) L4()).G();
                strG.getClass();
                String strK = ((in.swiggy.android.repositories.saveablecontexts.f) L4()).K();
                strK.getClass();
                String strJ = ((in.swiggy.android.repositories.saveablecontexts.f) L4()).J();
                strJ.getClass();
                String strF3 = I4().f(StoreType.PRIMARY);
                androidx.compose.ui.unit.a.u(strG, strK, strJ);
                in.swiggy.android.analytics.impl.a aVar6 = bVar3.f42007a;
                aVar6.j("instamart_HomePage_view", kotlin.collections.p0.e(new Pair("store_Id", strF3), new Pair("sid", strG), new Pair("tid", strK), new Pair("swuid", strJ)));
                aVar6.k("IM Home Menu Viewed", kotlin.collections.p0.e(new Pair("Store ID", strF3), new Pair("Store Name", "Instamart"), new Pair("swuid", strJ)));
            } else if (in.swiggy.android.dish.dishviewmodels.s.K(qVar) && !this.z2) {
                this.z2 = true;
                in.swiggy.android.analytics.impl.a aVar7 = this.I;
                if (aVar7 == null) {
                    Intrinsics.l("mSwiggyEventLogger");
                    throw null;
                }
                aVar7.k("giftables_session", null);
            } else if (in.swiggy.android.dish.dishviewmodels.s.H(qVar)) {
                in.swiggy.android.analytics.impl.a aVar8 = this.I;
                if (aVar8 == null) {
                    Intrinsics.l("mSwiggyEventLogger");
                    throw null;
                }
                try {
                    if (aVar8.a().f29959f.b()) {
                        in.swiggy.android.analytics.appsflyer.b bVarA4 = aVar8.a();
                        bVarA4.getClass();
                        bVarA4.a("af_dineout_homepage_view", new HashMap());
                    }
                } catch (Throwable th2) {
                    in.swiggy.android.analytics.impl.a.i(th2);
                }
            } else if (in.swiggy.android.dish.dishviewmodels.s.G(qVar)) {
                boolean zE = Intrinsics.e(qVar.t(), "voucherhome");
                in.swiggy.android.analytics.impl.a aVar9 = this.I;
                if (zE) {
                    if (aVar9 == null) {
                        Intrinsics.l("mSwiggyEventLogger");
                        throw null;
                    }
                    aVar9.h();
                } else {
                    if (aVar9 == null) {
                        Intrinsics.l("mSwiggyEventLogger");
                        throw null;
                    }
                    Bundle bundle2 = qVar.f42935a;
                    String string = bundle2 != null ? bundle2.getString("header_title") : null;
                    aVar9.d(string == null ? str : string);
                }
            }
        }
        if (in.swiggy.android.dish.dishviewmodels.s.L(qVar)) {
            D5();
        }
        this.w2 = false;
    }

    public final void X3(in.swiggy.android.widget.primaryfilters.b bVar) {
        in.swiggy.android.tejas.feature.home.model.primaryfilter.e eVarI0;
        HashMap map = this.R2;
        if (!map.isEmpty() || (eVarI0 = bVar.I0()) == null) {
            return;
        }
        map.put(eVarI0.g(), kotlin.collections.a0.l(new in.swiggy.android.tejas.feature.restaurant.model.g(eVarI0.j())));
    }

    public final boolean X4() {
        return this.q4.b || this.r4.b || this.t4.b || this.v4.b || this.A4.b || this.u4.b || this.w4.b;
    }

    public final void Y3(int i2, int i3) {
        Iterable iterableSubList = this.f42916l.subList(i2, i3);
        iterableSubList.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterableSubList) {
            if (obj instanceof in.swiggy.swiggy.mxn_kit.interfaces.b) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.swiggy.mxn_kit.interfaces.b) it.next()).onDestroy();
        }
    }

    public final void Y4(ApiSource apiSource) {
        in.swiggy.android.itemcollection.quicks.datamodel.a aVar;
        ObservableArrayList observableArrayList = this.f42916l;
        if (observableArrayList.isEmpty()) {
            if (this.q.f(apiSource)) {
                x5();
            }
            s sVar = this.c1;
            if (sVar == null) {
                Intrinsics.l("emptyStateUseCase");
                throw null;
            }
            Lazy lazy = sVar.f42961e;
            int i2 = 1;
            a0 a0Var = new a0(this, i2);
            in.swiggy.android.mvvm.services.k kVar = sVar.f42959c;
            q qVar = sVar.f42960d;
            if (qVar.k() == DiscoveryType.COLLECTION && qVar.g() == CollectionType.QUICKS) {
                aVar = new in.swiggy.android.itemcollection.quicks.datamodel.a(((in.swiggy.android.discovery.quicksconfig.c) lazy.getF87262a()).f42312a, ((in.swiggy.android.discovery.quicksconfig.c) lazy.getF87262a()).b, ((in.swiggy.android.discovery.quicksconfig.c) lazy.getF87262a()).f42313c, in.swiggy.android.commons.utils.contextservice.c.i(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_252dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_144dp), 224, sVar.b, null, ((in.swiggy.android.discovery.quicksconfig.c) lazy.getF87262a()).f42315e, false, false), kVar.f(com.bumptech.glide.d.Q()), new d(i2, sVar, a0Var));
            } else {
                aVar = null;
            }
            if (aVar != null) {
                observableArrayList.add(aVar);
            } else if (com.facebook.appevents.j.C(Boolean.valueOf(this.p4.f61614k))) {
                S4(new in.swiggy.android.tejas.commons.error.g(7, null, null, null), Integer.valueOf(in.swiggy.android.tejas.r.ERROR_CODE_INTERNAL), apiSource);
            }
        }
    }

    public final dagger.a Z3() {
        dagger.a aVar = this.A1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    public final ObservableBoolean Z4() {
        return this.q4;
    }

    public final CacheEvaluateResponseInfo a4() {
        return (CacheEvaluateResponseInfo) this.f4.getF87262a();
    }

    public final boolean a5() {
        return ((Boolean) this.y.invoke()).booleanValue();
    }

    public final f b4() {
        return (f) this.V2.getF87262a();
    }

    public final ObservableBoolean b5() {
        return this.z4;
    }

    public final in.swiggy.android.feature.scenes.viewmodel.b c4(ContainerWithElementsV2Entity containerWithElementsV2Entity, int i2) {
        ContainerWithElementsV2Entity containerWithElementsV2Entity2;
        if (this.B2 == null) {
            Object obj = M4().get();
            obj.getClass();
            in.swiggy.android.viewmodelfactoryutils.e eVar = (in.swiggy.android.viewmodelfactoryutils.e) obj;
            q qVar = this.f42908d;
            containerWithElementsV2Entity2 = containerWithElementsV2Entity;
            Object objB = in.swiggy.android.viewmodelfactoryutils.e.b(eVar, i2, containerWithElementsV2Entity2, this.f42916l, this.N2, qVar.c(), new f0(this, 11), null, 64);
            if (objB == null) {
                Object obj2 = N4().get();
                obj2.getClass();
                in.swiggy.android.listingkit.widgets.c cVar = (in.swiggy.android.listingkit.widgets.c) obj2;
                BusinessLine businessLineC = qVar.c();
                objB = in.swiggy.android.listingkit.widgets.c.b(cVar, i2, containerWithElementsV2Entity2, null, null, null, businessLineC == BusinessLine.Dineout ? businessLineC : null, 28);
            }
            if (objB instanceof in.swiggy.android.feature.scenes.viewmodel.b) {
                dagger.b bVar = this.S;
                if (bVar == null) {
                    Intrinsics.l("containerWithElementsV2ViewmodelMemberInjector");
                    throw null;
                }
                bVar.injectMembers(objB);
                this.B2 = (in.swiggy.android.feature.scenes.viewmodel.b) objB;
            }
        } else {
            containerWithElementsV2Entity2 = containerWithElementsV2Entity;
        }
        in.swiggy.android.feature.scenes.viewmodel.b bVar2 = this.B2;
        if (bVar2 != null) {
            bVar2.R3(containerWithElementsV2Entity2.getData());
        }
        return this.B2;
    }

    public final boolean c5() {
        return this.f42908d.o() == LayoutType.DINEOUT;
    }

    public final in.swiggy.android.doutils.viewmodels.a d4() {
        in.swiggy.android.doutils.viewmodels.a aVar = this.g2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("dineoutErrorViewModel");
        throw null;
    }

    public final ObservableBoolean d5() {
        return this.x4;
    }

    public final in.swiggy.android.doutils.viewmodels.b e4() {
        return this.X2;
    }

    public final ObservableBoolean e5() {
        return this.t4;
    }

    public final q f4() {
        return this.f42908d;
    }

    public final ObservableBoolean f5() {
        return this.A4;
    }

    public final in.swiggy.android.clusterwidget.usecase.a g4() {
        return this.f42917m;
    }

    public final ObservableBoolean g5() {
        return this.v4;
    }

    public final ObservableBoolean h4() {
        return (ObservableBoolean) this.F2.getF87262a();
    }

    public final boolean h5() {
        q qVar = this.f42908d;
        return (qVar.k() == DiscoveryType.LANDING) && (qVar.o() == LayoutType.INSTAMART);
    }

    public final ObservableBoolean i4() {
        return this.W2;
    }

    public final ObservableBoolean i5() {
        return this.w4;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x020b  */
    /* JADX WARN: Type inference failed for: r5v11, types: [in.swiggy.android.discovery.usecases.g0] */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String queryParameter;
        io.ktor.client.plugins.api.c cVar = this.j4;
        if (cVar != null) {
            com.mixpanel.android.util.b bVar = (com.mixpanel.android.util.b) cVar.f85983c;
            if (!bVar.b) {
                ((ObservableArrayList) ((androidx.databinding.q) bVar.f23837c)).a((a1) bVar.f23839e);
                bVar.b = true;
                bVar.f23836a = true;
            }
        }
        q qVar = this.f42908d;
        if (in.swiggy.android.dish.dishviewmodels.s.H(qVar) || in.swiggy.android.dish.dishviewmodels.s.G(qVar)) {
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            ref$BooleanRef.f87424a = ((in.swiggy.android.repositories.saveablecontexts.f) L4()).T();
            dagger.a aVar = this.h2;
            if (aVar == null) {
                Intrinsics.l("voucherCartSyncManager");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            this.a3.b(((in.swiggy.android.repositories.saveablecontexts.f) L4()).O.p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).l(new v(5, new k0(ref$BooleanRef, this.p, (in.swiggy.android.dovoucher.usecase.d) obj)), new v(6, new in.swiggy.android.discovery.pageviewmodels.z(9))));
        }
        if (in.swiggy.android.dish.dishviewmodels.s.H(qVar) || in.swiggy.android.dish.dishviewmodels.s.G(qVar)) {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.f87429a = C4().getString("current_city_id", null);
            this.z3 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: in.swiggy.android.discovery.usecases.g0
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                    if (str != null && str.hashCode() == 1037547433 && str.equals("current_city_id")) {
                        String string = sharedPreferences.getString("current_city_id", null);
                        Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
                        Object obj2 = ref$ObjectRef2.f87429a;
                        if (obj2 != null && !obj2.equals(string)) {
                            o0 o0Var = this;
                            kotlinx.coroutines.n.w(o0Var.p, null, null, new DiscoveryListingUseCase$observeCityChangeForVoucherCartClear$1$1(o0Var, null), 3);
                        }
                        ref$ObjectRef2.f87429a = string;
                    }
                }
            };
            C4().registerOnSharedPreferenceChangeListener(this.z3);
        }
        MutableLiveData mutableLiveData = o4().B;
        MediatorLiveData mediatorLiveData = this.A;
        in.swiggy.android.utils.toolargetool.d.h(mutableLiveData, mediatorLiveData);
        in.swiggy.android.utils.toolargetool.d.h(((v0) this.U3.getF87262a()).o, mediatorLiveData);
        in.swiggy.android.clusterwidget.masthead.i iVar = this.f42914j;
        in.swiggy.android.utils.toolargetool.d.h(iVar.D, mediatorLiveData);
        in.swiggy.android.utils.toolargetool.d.h(this.n.f31276d, mediatorLiveData);
        if (qVar.b()) {
            in.swiggy.android.utils.toolargetool.d.h(((in.swiggy.android.discovery.viewmodels.o) this.Q2.getF87262a()).r, mediatorLiveData);
        }
        in.swiggy.android.clusterwidget.usecase.a aVar2 = this.f42917m;
        aVar2.f31291a.f(0);
        aVar2.b.f(64);
        dagger.b bVar2 = this.m4;
        if (bVar2 == null) {
            Intrinsics.l("paginationDelegateMembersInjector");
            throw null;
        }
        bVar2.injectMembers(this.p4);
        this.Y2 = new in.swiggy.android.viewmodelfactoryutils.error.e(m4(), new e0(this, 21), new e0(this, 22), z4());
        this.Z2 = new in.swiggy.android.viewmodelfactoryutils.error.c(m4(), new e0(this, 23), new e0(this, 24), z4());
        this.d3 = new in.swiggy.android.doutils.factories.a(d4(), new e0(this, 25), z4());
        this.e3 = new in.swiggy.android.viewmodelfactoryutils.error.g(m4(), new e0(this, 26), new e0(this, 27), z4());
        in.swiggy.android.viewmodelfactoryutils.error.c cVar2 = this.Z2;
        if (cVar2 != null) {
            dagger.b bVar3 = this.T;
            if (bVar3 == null) {
                Intrinsics.l("dineOutErrorVmFactoryMembersInjector");
                throw null;
            }
            bVar3.injectMembers(cVar2);
        }
        in.swiggy.android.viewmodelfactoryutils.error.e eVar = this.Y2;
        if (eVar != null) {
            dagger.b bVar4 = this.R;
            if (bVar4 == null) {
                Intrinsics.l("errorVmFactoryMembersInjector");
                throw null;
            }
            bVar4.injectMembers(eVar);
        }
        in.swiggy.android.doutils.factories.a aVar3 = this.d3;
        if (aVar3 != null) {
            dagger.b bVar5 = this.V;
            if (bVar5 == null) {
                Intrinsics.l("dineoutScenesErrorViewModelFactoryMembersInjector");
                throw null;
            }
            bVar5.injectMembers(aVar3);
        }
        in.swiggy.android.viewmodelfactoryutils.error.g gVar = this.e3;
        if (gVar != null) {
            dagger.b bVar6 = this.W;
            if (bVar6 == null) {
                Intrinsics.l("giftingErrorVmFactoryMembersInjector");
                throw null;
            }
            bVar6.injectMembers(gVar);
        }
        if (in.swiggy.android.dish.dishviewmodels.s.L(qVar)) {
            dagger.a aVar4 = this.f2;
            if (aVar4 == null) {
                Intrinsics.l("giftingWrapperUseCase");
                throw null;
            }
            ((in.swiggy.android.discovery.gifting.f) aVar4.get()).a().f51637f.f(false);
        }
        if (in.swiggy.android.dish.dishviewmodels.s.G(qVar)) {
            m1 m1VarT4 = t4();
            String strI = qVar.i();
            if (!m1VarT4.f42895i) {
                if (strI == null || StringsKt.T(strI)) {
                    queryParameter = null;
                } else {
                    try {
                        queryParameter = Uri.parse(strI).getQueryParameter("scrollTo");
                        if (queryParameter == null || StringsKt.T(queryParameter)) {
                            queryParameter = null;
                        }
                    } catch (Exception unused) {
                    }
                }
                if (queryParameter == null || StringsKt.T(queryParameter)) {
                    queryParameter = null;
                }
                m1VarT4.f42894h = queryParameter;
            }
        }
        if (qVar.k() != DiscoveryType.LANDING) {
            n5(this);
        }
        if (in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
            this.x4.f(true);
        }
        if (in.swiggy.android.dish.dishviewmodels.s.M(qVar)) {
            String strR = qVar.r("contextual_discovery.widget_context");
            if (strR == null) {
                strR = "WIDGET_CONTEXT_YMAL";
            }
            if (strR.equals("WIDGET_CONTEXT_YMAL")) {
                this.y4.f(false);
            }
        }
        if (qVar.o() == LayoutType.DINEOUT) {
            this.q4.f(true);
        } else if (qVar.o() == LayoutType.EVENTS) {
            if (j5()) {
                this.z4.f(true);
            } else {
                this.r4.f(true);
            }
        } else if (in.swiggy.android.dish.dishviewmodels.s.R(qVar) && qVar.j().equals("im_collection") && (qVar.u().equals("instamart/collection-listing-subpage") || qVar.u().equals("instamart/wishlist-collection-subpage"))) {
            this.A4.f(true);
        } else if (in.swiggy.android.dish.dishviewmodels.s.R(qVar) && qVar.j().equals("im_collection") && Intrinsics.e(qVar.h(), "item_pass")) {
            this.w4.f(true);
        } else if (in.swiggy.android.dish.dishviewmodels.s.R(qVar) && qVar.j().equals("im_collection")) {
            this.v4.f(true);
        } else if (in.swiggy.android.dish.dishviewmodels.s.R(qVar) && qVar.j().equals("im_category")) {
            this.t4.f(true);
        } else if (in.swiggy.android.dish.dishviewmodels.s.M(qVar)) {
            this.u4.f(true);
        }
        String value = this.f42911g.getValue("taxanomy_new_shimmer_enabled");
        if (value == null) {
            value = "true";
        }
        boolean zO = com.facebook.appevents.j.O(value, false);
        String strD = qVar.d();
        if (strD == null) {
            strD = "";
        }
        String str = strD;
        if (in.swiggy.android.dish.dishviewmodels.s.T(qVar) && zO && str.length() != 0) {
            in.swiggy.android.discovery.splitpage.i iVar2 = new in.swiggy.android.discovery.splitpage.i(str, "", this.T3.b, new CTA("/instamart/search?custom_back=true", null, null, null, null, null, null, null, null, null, null, null, 4094, null), BusinessLine.Instamart, null, true, z4(), null, null, null, null, null, 129472);
            dagger.b bVar7 = this.X;
            if (bVar7 == null) {
                Intrinsics.l("splitCardHeaderViewModelMembersInjector");
                throw null;
            }
            bVar7.injectMembers(iVar2);
            this.q2.f(iVar2);
        }
        if (in.swiggy.android.dish.dishviewmodels.s.I(qVar) && j5()) {
            iVar.t(this.s);
        }
        this.b3.c(this.p2, new f0(this, 7), new f0(this, 8), new f0(this, 10));
    }

    public final Set j4() {
        return this.m2;
    }

    public final boolean j5() {
        boolean zR = ((in.swiggy.android.discovery.datamanager.c) v4()).r();
        boolean Z = com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) Z3().get())).a());
        IFeatureFlags iFeatureFlags = this.f42911g;
        iFeatureFlags.getClass();
        if (Z) {
            return true;
        }
        return com.facebook.appevents.j.O(iFeatureFlags.getValue("and_dineout_scenes_revamp_enabled_v2"), false) && zR;
    }

    public final ObservableBoolean k4() {
        return this.j3;
    }

    public final boolean k5() {
        return (this.R2.isEmpty() && o4().K.isEmpty()) ? false : true;
    }

    public final in.swiggy.android.mxn.grid.helpers.f l4() {
        return this.l4;
    }

    public final boolean l5() {
        LayoutType layoutTypeO = this.f42908d.o();
        LayoutType layoutType = LayoutType.DINEOUT;
        boolean z = layoutTypeO == layoutType && in.swiggy.android.mndutils.litemode.a.b;
        q qVar = this.f42908d;
        int i2 = p.f42919a[qVar.k().ordinal()];
        return (i2 == 1 || (i2 == 2 && (qVar.g() == CollectionType.QUICKS || qVar.g() == CollectionType.QUICKS_OFFERZONE || qVar.A() || qVar.B() || kotlin.collections.a0.j(layoutType, LayoutType.EVENTS).contains(qVar.o()) || qVar.D()))) && !z;
    }

    public final in.swiggy.android.viewmodelfactoryutils.f m4() {
        return (in.swiggy.android.viewmodelfactoryutils.f) this.P2.getF87262a();
    }

    public final void m5(ApiSource apiSource) {
        int iX3 = w4().X3();
        in.swiggy.android.discovery.splitpage.s sVar = (in.swiggy.android.discovery.splitpage.s) this.s2.b;
        if (in.swiggy.android.dish.dishviewmodels.s.T(this.f42908d) && sVar != null) {
            HashMap map = o4().D;
            String str = o4().O;
            Pair pair = o4().E;
            sVar.r2 = map;
            sVar.u2 = str;
            sVar.s2 = pair;
            sVar.S3(apiSource);
            return;
        }
        y0 y0Var = this.f42909e;
        if (y0Var != null) {
            in.swiggy.android.discovery.pageviewmodels.k kVar = (in.swiggy.android.discovery.pageviewmodels.k) y0Var;
            if (this.y2) {
                kVar.o4().a();
                kVar.o4().g();
            }
        }
        this.n3.f(l5());
        this.x2 = true;
        kotlinx.coroutines.u1 u1Var = this.V3;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        if (apiSource == ApiSource.Filters) {
            in.swiggy.android.feature.scenes.viewmodel.b bVar = this.B2;
            if (bVar != null) {
                bVar.S3();
            }
            ObservableArrayList observableArrayList = this.f42916l;
            Iterator<T> it = observableArrayList.iterator();
            it.getClass();
            while (it.hasNext()) {
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
                if ((aVar instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) || (aVar instanceof in.swiggy.android.pagination.viewmodels.f)) {
                    it.remove();
                }
            }
            if (observableArrayList.contains(d4())) {
                observableArrayList.remove(d4());
            }
            in.swiggy.android.dineout.viewmodels.rdp.a aVar2 = this.A2;
            if (!observableArrayList.contains(aVar2) && this.B2 != null) {
                observableArrayList.add(aVar2);
            }
        }
        this.t2 = h5();
        this.V3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$makeApiCall$$inlined$ioScope$1(null, this, apiSource, iX3), 2);
    }

    public final in.swiggy.android.viewmodelfactoryutils.error.j n4() {
        return (in.swiggy.android.viewmodelfactoryutils.error.j) this.L3.getF87262a();
    }

    public final k1 o4() {
        return (k1) this.I4.getF87262a();
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.lifecycle.Observer, in.swiggy.android.discovery.usecases.h0] */
    public final void o5() {
        v5();
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f42916l) {
            if (obj instanceof in.swiggy.android.widget.clustercard.i) {
                arrayList.add(obj);
            }
        }
        final in.swiggy.android.widget.clustercard.i iVar = (in.swiggy.android.widget.clustercard.i) CollectionsKt.firstOrNull(arrayList);
        if (iVar != null) {
            this.f42914j.G(true);
            b4().b(0, iVar.J);
            ?? r1 = new Observer() { // from class: in.swiggy.android.discovery.usecases.h0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    o0 o0Var = this.f42829a;
                    in.swiggy.android.widget.clustercard.i iVar2 = iVar;
                    int iIntValue = ((Integer) obj2).intValue();
                    in.swiggy.android.commonsui.lifecycle.a aVar = o0Var.u;
                    if (aVar != null ? aVar.f32296a : true) {
                        in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(iIntValue, iVar2.z);
                        if (!(aVar2 instanceof in.swiggy.android.widget.clustercard.r) && !(aVar2 instanceof in.swiggy.android.widget.clustercard.l)) {
                            o0Var.b4().b(iIntValue, iVar2.J);
                            return;
                        }
                        f fVarB4 = o0Var.b4();
                        in.swiggy.android.mndutils.theming.f fVar = fVarB4.f42816a;
                        if (fVarB4.f42817c) {
                            fVarB4.a();
                            return;
                        }
                        if (iIntValue == fVarB4.f42818d) {
                            return;
                        }
                        boolean z = fVar.b() instanceof in.swiggy.android.mndutils.theming.a;
                        String strConcat = ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(kotlin.text.d.a(-1));
                        String strConcat2 = ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(kotlin.text.d.a(-16777216));
                        fVarB4.f42818d = iIntValue;
                        BottomBarBackgroundDetails bottomBarBackgroundDetails = new BottomBarBackgroundDetails(strConcat, null, null, null, null, 30, null);
                        StrokeDetails strokeDetails = new StrokeDetails(0, 0, strConcat2);
                        BottomBarItemThemeConfig bottomBarItemThemeConfig = new BottomBarItemThemeConfig(bottomBarBackgroundDetails, bottomBarBackgroundDetails, strokeDetails, strokeDetails, strConcat2, strConcat2, strConcat, new IconOpacity(null, null, 3, null));
                        in.swiggy.android.commonsui.model.b bVar = new in.swiggy.android.commonsui.model.b(bottomBarItemThemeConfig.getSelectedTextColor());
                        int iQ = com.facebook.appevents.internal.e.Q(bottomBarItemThemeConfig.getSelectedBackgroundDetails().getColor(), 0);
                        fVarB4.f42822h.f(true);
                        fVarB4.f42821g.f(z);
                        fVarB4.f42819e.f(iQ);
                        fVar.f57454c[1] = new in.swiggy.android.mndutils.theming.a(bVar, bottomBarItemThemeConfig, in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_LIGHT);
                        fVar.g(fVar.b(), z, true);
                        fVarB4.c(bottomBarItemThemeConfig.getSelectedTextColor());
                    }
                }
            };
            this.Q4 = r1;
            MutableLiveData mutableLiveData = iVar.Y;
            this.R4 = mutableLiveData;
            mutableLiveData.observeForever(r1);
        }
    }

    public final ObservableBoolean p4() {
        return this.i3;
    }

    public final void p5(in.swiggy.android.listingkit.actions.c cVar, in.swiggy.android.mvvm.base.a aVar) {
        cVar.getClass();
        aVar.getClass();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryListingUseCase$onItemAction$1(this, cVar, aVar, null), 3);
    }

    public final ObservableBoolean q4() {
        return this.g3;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:212:0x0352  */
    /* JADX WARN: Code duplicated, block: B:356:0x0631  */
    /* JADX WARN: Code duplicated, block: B:359:0x063f  */
    /* JADX WARN: Code duplicated, block: B:365:0x0653  */
    /* JADX WARN: Code duplicated, block: B:377:0x067a  */
    /* JADX WARN: Code duplicated, block: B:379:0x0684  */
    /* JADX WARN: Code duplicated, block: B:380:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:384:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:424:0x064f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:0x0649 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:426:? A[LOOP:5: B:357:0x0639->B:426:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void q5(int i2, ApiSource apiSource, in.swiggy.android.tejas.h hVar, in.swiggy.android.tejas.feature.listing.l lVar) throws Throwable {
        boolean z;
        Throwable th;
        boolean z2;
        int i3;
        Object next;
        Object obj;
        Object obj2;
        boolean z3;
        ListIterator listIterator;
        int iNextIndex;
        in.swiggy.android.mvvm.services.k kVar;
        Object obj3;
        AnalyticsData analyticsDataB;
        Map<String, String> extraData;
        Object next2;
        String strA;
        PathwayData pathwayDataA;
        CTA cta;
        Object next3;
        String str;
        in.swiggy.android.tejas.im.configs.p pVarL;
        String strA2;
        y0 y0Var;
        boolean z4;
        y0 y0Var2;
        boolean z5;
        in.swiggy.android.clusterwidget.masthead.i iVar;
        in.swiggy.android.clusterwidget.themedrop.c cVarF4;
        int i4;
        this.O2 = lVar;
        in.swiggy.android.pagination.d dVar = this.p4;
        String str2 = dVar.f61615l;
        boolean z6 = str2 == null || StringsKt.T(str2);
        q qVar = this.f42908d;
        Throwable th2 = null;
        if (in.swiggy.android.dish.dishviewmodels.s.G(qVar) && z6) {
            m1 m1VarT4 = t4();
            m1VarT4.f42893g = false;
            m1VarT4.f42889c.f(null);
            m1VarT4.f42890d.f(false);
            m1VarT4.f42891e.f(-1);
            J4().put(in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.dodineoutwidgets.e.dineout_page_section_navigator_item_hidden));
        }
        boolean z7 = this.F3 != null;
        if (z7 && !qVar.z() && !qVar.y() && !qVar.x()) {
            this.F3 = null;
        }
        boolean z8 = o4().L;
        in.swiggy.android.discovery.helpers.c cVar = this.q;
        this.f42914j.w(lVar, z8, cVar.i(apiSource, lVar) || cVar.c() == null);
        if (in.swiggy.android.dish.dishviewmodels.s.S(qVar)) {
            in.swiggy.android.discovery.reorder.n nVar = this.U1;
            if (nVar == null) {
                Intrinsics.l("reorderSearchBarHandler");
                throw null;
            }
            if (nVar.a()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (!o4().L && this.y2 && z) {
            List listI = lVar.i();
            ArrayList arrayList = new ArrayList();
            for (Object obj4 : listI) {
                Throwable th3 = th2;
                if (obj4 instanceof in.swiggy.android.tejas.feature.discovery.c) {
                    arrayList.add(obj4);
                }
                th2 = th3;
            }
            th = th2;
            z2 = true;
            in.swiggy.android.discovery.reorder.p pVar = this.M;
            if (pVar == null) {
                Intrinsics.l("reOrderOnSearchRepository");
                throw th;
            }
            pVar.a(arrayList);
            if (!arrayList.isEmpty()) {
                in.swiggy.android.itemcollection.quicks.analytics.a aVar = this.N;
                if (aVar == null) {
                    Intrinsics.l("quicksAnalyticsEventHandler");
                    throw th;
                }
                in.swiggy.android.analytics.gtm.c cVarT = aVar.a().t(aVar.f55332a, "impression-search-bar", "-", 9999);
                if (cVarT != null) {
                    aVar.a().a(cVarT);
                }
            }
        } else {
            th = null;
            z2 = true;
        }
        k1 k1VarO4 = o4();
        boolean z9 = this.y2;
        boolean z10 = (!z7 || Intrinsics.e(this.F3, "VOUCHER_COLLECTION")) ? false : z2;
        boolean zJ = cVar.j(apiSource, lVar);
        Function2 function2 = k1VarO4.f42869i;
        q qVar2 = k1VarO4.o;
        ObservableArrayList observableArrayList = k1VarO4.f42864d;
        boolean z11 = z10;
        y1 y1Var = k1VarO4.C;
        ObservableInt observableInt = y1Var.f43031k;
        if (observableInt.b == 0) {
            observableInt.f(8);
        }
        if (com.facebook.appevents.j.C(Boolean.valueOf(z11))) {
            if (!k1VarO4.L || observableArrayList.size() <= 0) {
                i3 = 8;
            } else {
                i3 = 8;
                if (qVar2.g() != CollectionType.QUICKS || ((i4 = y1Var.f43032l) > -1 && i4 < observableArrayList.size())) {
                    j4.r(observableArrayList, (k1VarO4.W3() && apiSource == ApiSource.Filters) ? y1Var.f43032l + 1 : y1Var.f43032l);
                }
            }
            in.swiggy.android.pagination.d dVar2 = k1VarO4.f42870j;
            if ((dVar2 != null ? dVar2.f61615l : th) == null && z9) {
                if (zJ && (CollectionsKt.W(0, observableArrayList) instanceof in.swiggy.android.clusterwidget.k)) {
                    j4.r(observableArrayList, z2 ? 1 : 0);
                } else {
                    observableArrayList.clear();
                }
            }
        } else {
            i3 = 8;
        }
        Iterator it = lVar.i().iterator();
        do {
            if (!it.hasNext()) {
                next = th;
                break;
            }
            next = it.next();
        } while (!(((ListingCardEntity) next) instanceof in.swiggy.android.tejas.feature.listing.facets.model.b));
        ListingCardEntity listingCardEntity = (ListingCardEntity) next;
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
            k1VarO4.N = ((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity).a().c();
        }
        if (k1VarO4.F && k1VarO4.N > 0 && !k1VarO4.M && k1VarO4.L && y1Var.a()) {
            if (qVar2.k() == DiscoveryType.COLLECTION && (qVar2.o() == LayoutType.DINEOUT || qVar2.o() == LayoutType.EVENTS)) {
                function2.invoke(Integer.valueOf(y1Var.f43032l), Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) k1VarO4.f42868h).u().z().intValue() + k1VarO4.f42867g.n(in.swiggy.android.commonsui.ui.g.dimen_56dp)));
            } else {
                function2.invoke(Integer.valueOf(y1Var.f43032l), 0);
            }
        }
        k1VarO4.M = false;
        k1VarO4.L = false;
        if (this.y2) {
            r5(lVar.f());
            t1 t1VarW4 = w4();
            if (t1VarW4.x != null) {
                t1VarW4.e4();
                t1VarW4.R3();
            }
            in.swiggy.android.discovery.models.d dVar3 = this.a2;
            if (dVar3 == null) {
                Intrinsics.l("pullToRefreshShimmerVariant");
                throw th;
            }
            if ((dVar3 instanceof in.swiggy.android.discovery.models.c) && (y0Var2 = this.f42909e) != null) {
                in.swiggy.android.discovery.pageviewmodels.k kVar2 = (in.swiggy.android.discovery.pageviewmodels.k) y0Var2;
                y yVar = kVar2.L3;
                if (yVar == null || (cVarF4 = yVar.f4()) == null) {
                    z5 = true;
                } else {
                    z5 = true;
                    cVarF4.b(true);
                }
                y yVar2 = kVar2.L3;
                if (yVar2 != null && (iVar = yVar2.f43020l) != null) {
                    iVar.d(z5);
                }
            }
            hVar.getClass();
            ListingCardEntity listingCardEntity2 = (ListingCardEntity) CollectionsKt.firstOrNull(((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i());
            if (listingCardEntity2 != null && (listingCardEntity2 instanceof GridEntity) && qVar.A() && !qVar.u().equals("instamart/wishlist-collection-subpage")) {
                GridWidgetItem widgetItem = ((GridEntity) listingCardEntity2).getData().getWidgetItem();
                if ((widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) || (widgetItem instanceof GridImageSection) || (widgetItem instanceof GridMediaSection)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
            this.c4 = z4;
        }
        if (cVar.i(apiSource, lVar)) {
            boolean z12 = o4().L;
            this.n.d(lVar);
        }
        List listF = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).f();
        if (listF != null && !listF.isEmpty()) {
            String str3 = dVar.f61615l;
            Integer numValueOf = str3 != null ? Integer.valueOf(Integer.parseInt(str3)) : th;
            if (numValueOf == 0 || numValueOf.intValue() == 0) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj5 : listF) {
                    if (obj5 instanceof in.swiggy.android.tejas.im.configs.i) {
                        arrayList2.add(obj5);
                    }
                }
                in.swiggy.android.tejas.im.configs.i iVar2 = (in.swiggy.android.tejas.im.configs.i) CollectionsKt.firstOrNull(arrayList2);
                if (iVar2 == null || (pVarL = iVar2.l()) == null || (strA2 = pVarL.a()) == null) {
                    str = th;
                } else {
                    boolean zT = StringsKt.T(strA2);
                    str = strA2;
                    if (zT) {
                        str = th;
                    }
                }
                in.swiggy.android.discovery.services.b0.f42385e = str;
            }
            if (i2 == 0 && (y0Var = this.f42909e) != null) {
                ((in.swiggy.android.discovery.pageviewmodels.k) y0Var).a5(apiSource, ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).j(), ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).h(), listF);
            }
        }
        List listF2 = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).f();
        if (listF2 != null) {
            Iterator it2 = listF2.iterator();
            do {
                if (!it2.hasNext()) {
                    next3 = th;
                    break;
                }
                next3 = it2.next();
            } while (!(((HomeConfig) next3) instanceof in.swiggy.android.tejas.im.configs.i));
            obj = (HomeConfig) next3;
        } else {
            obj = th;
        }
        in.swiggy.android.tejas.im.configs.i iVar3 = obj instanceof in.swiggy.android.tejas.im.configs.i ? (in.swiggy.android.tejas.im.configs.i) obj : th;
        if (iVar3 != 0) {
            dVar.o = new in.swiggy.android.pagination.b(in.swiggy.android.pagination.d.b(iVar3, StoreType.PRIMARY), in.swiggy.android.pagination.d.b(iVar3, StoreType.SECONDARY), iVar3.e(), Integer.valueOf(iVar3.d()));
        }
        in.swiggy.android.tejas.feature.home.model.m mVarG = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).g();
        if (mVarG != null) {
            t1 t1VarW5 = w4();
            List listI2 = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
            t1VarW5.getClass();
            listI2.getClass();
            in.swiggy.android.mxn.instamart.pathways.g gVar = t1VarW5.x;
            if (gVar != null) {
                in.swiggy.android.mxn.instamart.pathways.f fVar = new in.swiggy.android.mxn.instamart.pathways.f(mVarG, listI2);
                T t = gVar.f59918k.get(i2);
                t.getClass();
                ((in.swiggy.android.mxn.instamart.pathways.d) t).F = fVar;
            }
            ListingCard listingCard = (ListingCard) CollectionsKt.firstOrNull(listI2);
            if (listingCard != null && (listingCard instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b)) {
                ListingCardEntity listingCardEntity3 = (ListingCardEntity) CollectionsKt.d0(((in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) listingCard).a().g());
                if (listingCardEntity3 instanceof in.swiggy.android.tejas.feature.instamart.pathways.model.d) {
                    q qVar3 = t1VarW5.f42968e;
                    in.swiggy.android.tejas.feature.instamart.pathways.model.a aVar2 = (in.swiggy.android.tejas.feature.instamart.pathways.model.a) CollectionsKt.firstOrNull(((in.swiggy.android.tejas.feature.instamart.pathways.model.d) listingCardEntity3).a().getInfo());
                    qVar3.o = (aVar2 == null || (pathwayDataA = aVar2.a()) == null || (cta = pathwayDataA.getCta()) == null) ? th : cta.getLink();
                }
            }
            boolean zS = in.swiggy.android.dish.dishviewmodels.s.S(qVar);
            in.swiggy.android.discovery.reorder.n nVar2 = this.U1;
            if (nVar2 == null) {
                Intrinsics.l("reorderSearchBarHandler");
                throw th;
            }
            if ((!nVar2.a() && zS) || !zS) {
                dVar.d(mVarG, ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i(), !cVar.g(apiSource));
            }
            in.swiggy.android.tejas.feature.listing.pagination.model.a aVarD = mVarG.d();
            String nextOffset = aVarD != null ? aVarD.getNextOffset() : th;
            if ((nextOffset == 0 || nextOffset.length() == 0) && (strA = mVarG.a()) != null) {
                String strF = I4().f(StoreType.PRIMARY);
                String strF2 = I4().f(StoreType.SECONDARY);
                Uri uri = Uri.parse(strA);
                Uri.Builder builderBuildUpon = uri.buildUpon();
                if (strF != null) {
                    builderBuildUpon.getClass();
                    if (uri.getQueryParameter("pod_id") == null) {
                        builderBuildUpon.appendQueryParameter("pod_id", strF);
                    }
                }
                if (strF2 != null) {
                    builderBuildUpon.getClass();
                    if (uri.getQueryParameter("sec_pod_id") == null) {
                        builderBuildUpon.appendQueryParameter("sec_pod_id", strF2);
                    }
                }
                String string = builderBuildUpon.build().toString();
                string.getClass();
                qVar.f42946m = string;
            }
        }
        List listF3 = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).f();
        boolean z13 = this.c4;
        if (listF3 != null) {
            Iterator it3 = listF3.iterator();
            do {
                if (!it3.hasNext()) {
                    next2 = th;
                    break;
                }
                next2 = it3.next();
            } while (!(((HomeConfig) next2) instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.a));
            obj2 = (HomeConfig) next2;
        } else {
            obj2 = th;
        }
        in.swiggy.android.tejas.feature.listing.splitcard.model.a aVar3 = obj2 instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.a ? (in.swiggy.android.tejas.feature.listing.splitcard.model.a) obj2 : th;
        if (aVar3 != 0 && (analyticsDataB = aVar3.b()) != null && (extraData = analyticsDataB.getExtraData()) != null) {
            in.swiggy.android.accounts.utils.b.f29711g = extraData;
        }
        LayoutType layoutTypeO = qVar.o();
        LayoutType layoutType = LayoutType.INSTAMART;
        boolean z14 = layoutTypeO == layoutType && (qVar.u().equals("category-listing") || qVar.u().equals("campaign-collection"));
        ObservableInt observableInt2 = this.T3;
        if (aVar3 != 0 && qVar.w() && !z13) {
            in.swiggy.android.discovery.splitpage.i iVar4 = new in.swiggy.android.discovery.splitpage.i(aVar3.getTitle(), aVar3.e(), observableInt2.b, aVar3.getCta(), qVar.c(), aVar3.d(), z14, z4(), aVar3.c(), null, null, null, null, 127360);
            dagger.b bVar = this.X;
            if (bVar == null) {
                Intrinsics.l("splitCardHeaderViewModelMembersInjector");
                throw th;
            }
            bVar.injectMembers(iVar4);
            this.q2.f(iVar4);
        }
        s5(i2, apiSource, hVar, lVar);
        if (this.y2) {
            y0 y0Var3 = this.f42909e;
            if (y0Var3 != null) {
                ((in.swiggy.android.discovery.pageviewmodels.k) y0Var3).m5();
            }
            Pair pair = qVar.B() ? new Pair(Integer.valueOf(observableInt2.b), Integer.valueOf(observableInt2.b + 64)) : new Pair(Integer.MIN_VALUE, Integer.MIN_VALUE);
            int iIntValue = ((Number) pair.f87263a).intValue();
            int iIntValue2 = ((Number) pair.b).intValue();
            if (iIntValue != Integer.MIN_VALUE || iIntValue2 != Integer.MIN_VALUE) {
                in.swiggy.android.clusterwidget.usecase.a aVar4 = this.f42917m;
                aVar4.f31291a.f(iIntValue);
                aVar4.b.f(iIntValue2);
            }
        }
        ObservableBoolean observableBoolean = this.E2;
        observableBoolean.f(true);
        observableBoolean.b();
        k1 k1VarO5 = o4();
        ObservableArrayList observableArrayList2 = k1VarO5.f42864d;
        q qVar4 = k1VarO5.o;
        if (qVar4.o() != layoutType && k1VarO5.F && k1VarO5.N == 0) {
            if (observableArrayList2 == null || !observableArrayList2.isEmpty()) {
                Iterator it4 = observableArrayList2.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        if (((in.swiggy.android.mvvm.base.a) it4.next()) instanceof in.swiggy.android.widget.rxcards.kit.contracts.g) {
                        }
                    } else if (k1VarO5.V3()) {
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
                        }
                        if (qVar4.o() == LayoutType.DINEOUT || observableArrayList2.isEmpty()) {
                            kVar = k1VarO5.f42867g;
                            if (qVar4.o() == LayoutType.DINEOUT) {
                                in.swiggy.android.feature.landing.viewmodel.h hVar2 = new in.swiggy.android.feature.landing.viewmodel.h();
                                hVar2.Y3(new in.swiggy.android.commonsui.model.c(in.swiggy.android.commonapp.g.dineout_empty_state), kVar.getString(in.swiggy.android.commonapp.m.filter_empty_title), kVar.getString(in.swiggy.android.commonapp.m.filter_empty_description), null, null);
                                obj3 = hVar2;
                            } else {
                                in.swiggy.android.feature.landing.viewmodel.m0 m0Var = new in.swiggy.android.feature.landing.viewmodel.m0();
                                m0Var.Y3(new in.swiggy.android.commonsui.model.c(in.swiggy.android.foodcommons.d.sort_facets_no_results), kVar.getString(in.swiggy.android.commonapp.m.no_results_title), kVar.getString(in.swiggy.android.commonapp.m.no_results_description), null, null);
                                obj3 = m0Var;
                            }
                            observableArrayList2.add(obj3);
                        } else {
                            Iterator it5 = observableArrayList2.iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    kVar = k1VarO5.f42867g;
                                    if (qVar4.o() == LayoutType.DINEOUT) {
                                        in.swiggy.android.feature.landing.viewmodel.h hVar3 = new in.swiggy.android.feature.landing.viewmodel.h();
                                        hVar3.Y3(new in.swiggy.android.commonsui.model.c(in.swiggy.android.commonapp.g.dineout_empty_state), kVar.getString(in.swiggy.android.commonapp.m.filter_empty_title), kVar.getString(in.swiggy.android.commonapp.m.filter_empty_description), null, null);
                                        obj3 = hVar3;
                                    } else {
                                        in.swiggy.android.feature.landing.viewmodel.m0 m0Var2 = new in.swiggy.android.feature.landing.viewmodel.m0();
                                        m0Var2.Y3(new in.swiggy.android.commonsui.model.c(in.swiggy.android.foodcommons.d.sort_facets_no_results), kVar.getString(in.swiggy.android.commonapp.m.no_results_title), kVar.getString(in.swiggy.android.commonapp.m.no_results_description), null, null);
                                        obj3 = m0Var2;
                                    }
                                    observableArrayList2.add(obj3);
                                } else if (((in.swiggy.android.mvvm.base.a) it5.next()) instanceof in.swiggy.android.viewmodelfactoryutils.f) {
                                }
                            }
                        }
                        if (k1VarO5.q != FilterUiType.New) {
                            k1VarO5.C.f43033m.f(Integer.valueOf(i3));
                        }
                        k1VarO5.f42869i.invoke(Integer.valueOf(iNextIndex), 0);
                    }
                }
            } else if (k1VarO5.V3()) {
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
                }
                if (qVar4.o() == LayoutType.DINEOUT) {
                    kVar = k1VarO5.f42867g;
                    if (qVar4.o() == LayoutType.DINEOUT) {
                        in.swiggy.android.feature.landing.viewmodel.h hVar4 = new in.swiggy.android.feature.landing.viewmodel.h();
                        hVar4.Y3(new in.swiggy.android.commonsui.model.c(in.swiggy.android.commonapp.g.dineout_empty_state), kVar.getString(in.swiggy.android.commonapp.m.filter_empty_title), kVar.getString(in.swiggy.android.commonapp.m.filter_empty_description), null, null);
                        obj3 = hVar4;
                    } else {
                        in.swiggy.android.feature.landing.viewmodel.m0 m0Var3 = new in.swiggy.android.feature.landing.viewmodel.m0();
                        m0Var3.Y3(new in.swiggy.android.commonsui.model.c(in.swiggy.android.foodcommons.d.sort_facets_no_results), kVar.getString(in.swiggy.android.commonapp.m.no_results_title), kVar.getString(in.swiggy.android.commonapp.m.no_results_description), null, null);
                        obj3 = m0Var3;
                    }
                    observableArrayList2.add(obj3);
                } else {
                    kVar = k1VarO5.f42867g;
                    if (qVar4.o() == LayoutType.DINEOUT) {
                        in.swiggy.android.feature.landing.viewmodel.h hVar5 = new in.swiggy.android.feature.landing.viewmodel.h();
                        hVar5.Y3(new in.swiggy.android.commonsui.model.c(in.swiggy.android.commonapp.g.dineout_empty_state), kVar.getString(in.swiggy.android.commonapp.m.filter_empty_title), kVar.getString(in.swiggy.android.commonapp.m.filter_empty_description), null, null);
                        obj3 = hVar5;
                    } else {
                        in.swiggy.android.feature.landing.viewmodel.m0 m0Var4 = new in.swiggy.android.feature.landing.viewmodel.m0();
                        m0Var4.Y3(new in.swiggy.android.commonsui.model.c(in.swiggy.android.foodcommons.d.sort_facets_no_results), kVar.getString(in.swiggy.android.commonapp.m.no_results_title), kVar.getString(in.swiggy.android.commonapp.m.no_results_description), null, null);
                        obj3 = m0Var4;
                    }
                    observableArrayList2.add(obj3);
                }
                if (k1VarO5.q != FilterUiType.New) {
                    k1VarO5.C.f43033m.f(Integer.valueOf(i3));
                }
                k1VarO5.f42869i.invoke(Integer.valueOf(iNextIndex), 0);
            }
        }
        if (qVar.c() == BusinessLine.Instamart) {
            in.swiggy.android.discovery.backToTop.c cVar2 = this.f42912h;
            cVar2.getClass();
            z3 = false;
            cVar2.b(new in.swiggy.android.tejas.feature.home.model.b("Back to top", "back_to_top/ChevronUpStroke.png", th, 0));
        } else {
            z3 = false;
        }
        boolean z15 = apiSource == ApiSource.Filters ? true : z3;
        boolean z16 = (in.swiggy.android.dish.dishviewmodels.s.H(qVar) || in.swiggy.android.dish.dishviewmodels.s.J(qVar)) ? true : z3;
        boolean zA = o4().C.a();
        if (z15 && z16 && zA) {
            this.H4.invoke(Integer.valueOf(o4().C.f43032l), Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) this.f42910f).u().z().intValue() + y4().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_84dp) + y4().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_56dp)));
        }
    }

    public final dagger.a r4() {
        dagger.a aVar = this.W1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("locationContext");
        throw null;
    }

    public final void r5(List list) {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$populateStaticLayout$$inlined$uiScope$1(null, this, list), 2);
    }

    public final in.swiggy.android.analytics.interfaces.a s4() {
        in.swiggy.android.analytics.interfaces.a aVar = this.T1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:178:0x0357  */
    /* JADX WARN: Code duplicated, block: B:17:0x0055  */
    /* JADX WARN: Code duplicated, block: B:183:0x036b  */
    /* JADX WARN: Code duplicated, block: B:186:0x0375  */
    /* JADX WARN: Code duplicated, block: B:191:0x0399  */
    /* JADX WARN: Code duplicated, block: B:193:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:195:0x03af  */
    /* JADX WARN: Code duplicated, block: B:215:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:220:0x0506  */
    /* JADX WARN: Code duplicated, block: B:225:0x051b  */
    /* JADX WARN: Code duplicated, block: B:227:0x052b  */
    /* JADX WARN: Code duplicated, block: B:229:0x053a  */
    /* JADX WARN: Code duplicated, block: B:231:0x0561  */
    /* JADX WARN: Code duplicated, block: B:232:0x0564  */
    /* JADX WARN: Code duplicated, block: B:234:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:237:0x0606  */
    /* JADX WARN: Code duplicated, block: B:239:0x0629  */
    /* JADX WARN: Code duplicated, block: B:240:0x062d  */
    /* JADX WARN: Code duplicated, block: B:242:0x0638 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:244:0x063d  */
    /* JADX WARN: Code duplicated, block: B:246:0x0640  */
    /* JADX WARN: Code duplicated, block: B:255:0x0664  */
    /* JADX WARN: Code duplicated, block: B:259:0x066b  */
    /* JADX WARN: Code duplicated, block: B:261:0x066f  */
    /* JADX WARN: Code duplicated, block: B:263:0x0679  */
    /* JADX WARN: Code duplicated, block: B:266:0x0680  */
    /* JADX WARN: Code duplicated, block: B:268:0x0683  */
    /* JADX WARN: Code duplicated, block: B:274:0x0696  */
    /* JADX WARN: Code duplicated, block: B:276:0x069a  */
    /* JADX WARN: Code duplicated, block: B:278:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:282:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:283:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:285:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:290:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:292:0x0705  */
    /* JADX WARN: Code duplicated, block: B:297:0x0717  */
    /* JADX WARN: Code duplicated, block: B:299:0x071a  */
    /* JADX WARN: Code duplicated, block: B:302:0x0729  */
    /* JADX WARN: Code duplicated, block: B:305:0x075b  */
    /* JADX WARN: Code duplicated, block: B:307:0x0760  */
    /* JADX WARN: Code duplicated, block: B:310:0x076b  */
    /* JADX WARN: Code duplicated, block: B:312:0x0782  */
    /* JADX WARN: Code duplicated, block: B:313:0x0785  */
    /* JADX WARN: Code duplicated, block: B:316:0x078f  */
    /* JADX WARN: Code duplicated, block: B:317:0x0792  */
    /* JADX WARN: Code duplicated, block: B:319:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:322:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:323:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:326:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:328:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:330:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:331:0x07f5  */
    /* JADX WARN: Code duplicated, block: B:333:0x0810  */
    /* JADX WARN: Code duplicated, block: B:336:0x0823  */
    /* JADX WARN: Code duplicated, block: B:341:0x0833  */
    /* JADX WARN: Code duplicated, block: B:347:0x0844  */
    /* JADX WARN: Code duplicated, block: B:348:0x0848  */
    /* JADX WARN: Code duplicated, block: B:350:0x084b  */
    /* JADX WARN: Code duplicated, block: B:351:0x0860  */
    /* JADX WARN: Code duplicated, block: B:354:0x087c  */
    /* JADX WARN: Code duplicated, block: B:364:0x0897  */
    /* JADX WARN: Code duplicated, block: B:369:0x08aa  */
    /* JADX WARN: Code duplicated, block: B:371:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:372:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:375:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:377:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:379:0x08d0  */
    /* JADX WARN: Code duplicated, block: B:397:0x0925  */
    /* JADX WARN: Code duplicated, block: B:403:0x0938  */
    /* JADX WARN: Code duplicated, block: B:405:0x093e  */
    /* JADX WARN: Code duplicated, block: B:407:0x094d  */
    /* JADX WARN: Code duplicated, block: B:409:0x0962  */
    /* JADX WARN: Code duplicated, block: B:410:0x0964  */
    /* JADX WARN: Code duplicated, block: B:412:0x0967  */
    /* JADX WARN: Code duplicated, block: B:417:0x0975  */
    /* JADX WARN: Code duplicated, block: B:422:0x0989  */
    /* JADX WARN: Code duplicated, block: B:427:0x0996  */
    /* JADX WARN: Code duplicated, block: B:429:0x099f  */
    /* JADX WARN: Code duplicated, block: B:430:0x09ac  */
    /* JADX WARN: Code duplicated, block: B:432:0x09b4  */
    /* JADX WARN: Code duplicated, block: B:434:0x09b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:467:0x0a54 A[PHI: r15
  0x0a54: PHI (r15v24 int) = (r15v22 int), (r15v22 int), (r15v26 int) binds: [B:433:0x09b5, B:434:0x09b7, B:465:0x0a4c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:469:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:472:0x0a69  */
    /* JADX WARN: Code duplicated, block: B:474:0x0a7f  */
    /* JADX WARN: Code duplicated, block: B:478:0x0a9d  */
    /* JADX WARN: Code duplicated, block: B:480:0x0aa7  */
    /* JADX WARN: Code duplicated, block: B:484:0x0ab0  */
    /* JADX WARN: Code duplicated, block: B:488:0x0ac4  */
    /* JADX WARN: Code duplicated, block: B:491:0x0acf  */
    /* JADX WARN: Code duplicated, block: B:494:0x0ad9  */
    /* JADX WARN: Code duplicated, block: B:496:0x0ae3  */
    /* JADX WARN: Code duplicated, block: B:500:0x0aea  */
    /* JADX WARN: Code duplicated, block: B:504:0x0af0  */
    /* JADX WARN: Code duplicated, block: B:508:0x0b0c  */
    /* JADX WARN: Code duplicated, block: B:512:0x0b19 A[LOOP:10: B:506:0x0b06->B:512:0x0b19, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:515:0x0b20  */
    /* JADX WARN: Code duplicated, block: B:516:0x0b2e  */
    /* JADX WARN: Code duplicated, block: B:520:0x0b3d  */
    /* JADX WARN: Code duplicated, block: B:526:0x0b51  */
    /* JADX WARN: Code duplicated, block: B:529:0x0b6c  */
    /* JADX WARN: Code duplicated, block: B:532:0x0b86  */
    /* JADX WARN: Code duplicated, block: B:535:0x0ba2  */
    /* JADX WARN: Code duplicated, block: B:537:0x0bc5  */
    /* JADX WARN: Code duplicated, block: B:538:0x0bc7  */
    /* JADX WARN: Code duplicated, block: B:544:0x0bd7  */
    /* JADX WARN: Code duplicated, block: B:545:0x0bd9  */
    /* JADX WARN: Code duplicated, block: B:548:0x0be0  */
    /* JADX WARN: Code duplicated, block: B:552:0x0be9  */
    /* JADX WARN: Code duplicated, block: B:555:0x0bf0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:558:0x0bf6  */
    /* JADX WARN: Code duplicated, block: B:560:0x0bfa  */
    /* JADX WARN: Code duplicated, block: B:561:0x0bfd  */
    /* JADX WARN: Code duplicated, block: B:563:0x0c01  */
    /* JADX WARN: Code duplicated, block: B:565:0x0c0c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:566:0x0c0e  */
    /* JADX WARN: Code duplicated, block: B:567:0x0c17  */
    /* JADX WARN: Code duplicated, block: B:570:0x0c26  */
    /* JADX WARN: Code duplicated, block: B:574:0x0c34  */
    /* JADX WARN: Code duplicated, block: B:578:0x0c3d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:587:0x0c58  */
    /* JADX WARN: Code duplicated, block: B:589:0x0c5c  */
    /* JADX WARN: Code duplicated, block: B:594:0x0c6f  */
    /* JADX WARN: Code duplicated, block: B:599:0x0c81  */
    /* JADX WARN: Code duplicated, block: B:601:0x0c8e  */
    /* JADX WARN: Code duplicated, block: B:604:0x0c9b  */
    /* JADX WARN: Code duplicated, block: B:605:0x0ca4  */
    /* JADX WARN: Code duplicated, block: B:608:0x0cae  */
    /* JADX WARN: Code duplicated, block: B:609:0x0cb5  */
    /* JADX WARN: Code duplicated, block: B:612:0x0cba  */
    /* JADX WARN: Code duplicated, block: B:614:0x0cbe  */
    /* JADX WARN: Code duplicated, block: B:615:0x0cc0  */
    /* JADX WARN: Code duplicated, block: B:617:0x0cca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:618:0x0ccc  */
    /* JADX WARN: Code duplicated, block: B:620:0x0ccf  */
    /* JADX WARN: Code duplicated, block: B:622:0x0cd3  */
    /* JADX WARN: Code duplicated, block: B:623:0x0cd6  */
    /* JADX WARN: Code duplicated, block: B:624:0x0cd9  */
    /* JADX WARN: Code duplicated, block: B:626:0x0cdf  */
    /* JADX WARN: Code duplicated, block: B:629:0x0cf0  */
    /* JADX WARN: Code duplicated, block: B:631:0x0d09  */
    /* JADX WARN: Code duplicated, block: B:660:0x0a85 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:661:0x0a85 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:662:0x083f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:666:0x08a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:667:? A[LOOP:8: B:362:0x0891->B:667:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:669:0x0b1c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:670:0x0b16 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:671:0x0b4d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:672:0x0b47 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:673:? A[LOOP:11: B:518:0x0b37->B:673:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:675:0x0c77 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:677:0x0c69 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:0x0aed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:680:0x0acd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:683:? A[LOOP:13: B:492:0x0ad3->B:683:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:684:0x0353 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:685:0x0381 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:686:? A[LOOP:14: B:184:0x036f->B:686:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:692:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v122, types: [int] */
    /* JADX WARN: Type inference failed for: r0v148, types: [androidx.databinding.ObservableBoolean] */
    /* JADX WARN: Type inference failed for: r0v149, types: [androidx.databinding.ObservableBoolean] */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r22v18 */
    /* JADX WARN: Type inference failed for: r22v19 */
    /* JADX WARN: Type inference failed for: r22v7 */
    /* JADX WARN: Type inference failed for: r22v8 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2, types: [int] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r32v1 */
    /* JADX WARN: Type inference failed for: r32v2, types: [int] */
    /* JADX WARN: Type inference failed for: r32v3 */
    /* JADX WARN: Type inference failed for: r33v1 */
    /* JADX WARN: Type inference failed for: r33v2, types: [int] */
    /* JADX WARN: Type inference failed for: r33v3 */
    /* JADX WARN: Type inference failed for: r3v101 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v65, types: [int] */
    /* JADX WARN: Type inference failed for: r3v94, types: [int] */
    /* JADX WARN: Type inference failed for: r6v27, types: [int] */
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
    public final void s5(int i2, ApiSource apiSource, in.swiggy.android.tejas.h hVar, in.swiggy.android.tejas.feature.listing.l lVar) {
        String str;
        boolean z;
        boolean z2;
        List<ListingCardEntity> list;
        Iterator it;
        ArrayList arrayList;
        Ref$ObjectRef ref$ObjectRef;
        in.swiggy.android.clusterwidget.k kVar;
        GridEntity gridEntity;
        GridEntity gridEntity2;
        in.swiggy.android.clusterwidget.k kVar2;
        GridEntity gridEntityCopy$default;
        boolean z3;
        boolean z4;
        in.swiggy.android.clusterwidget.k kVar3;
        int i3;
        ?? r22;
        ObservableArrayList observableArrayList;
        q qVar;
        boolean z5;
        List listI;
        Iterator it2;
        ListingCardEntity listingCardEntity;
        boolean z6;
        boolean z7;
        Iterator it3;
        int i4;
        int i5;
        boolean z8;
        ListIterator listIterator;
        int iNextIndex;
        boolean z9;
        boolean z10;
        boolean z11;
        ?? r32;
        int iO;
        boolean z12;
        boolean z13;
        Integer numValueOf;
        boolean zC5;
        ?? C5;
        ?? r33;
        ThemeType themeType;
        int i6;
        int i7;
        ArrayList arrayList2;
        boolean Z;
        boolean z14;
        String str2;
        boolean z15;
        ListingCardEntity listingCardEntity2;
        boolean z16;
        Ref$ObjectRef ref$ObjectRef2;
        HashMap map;
        String strE;
        HashMap mapB4;
        int i8;
        ObservableArrayList observableArrayList2;
        ArrayList arrayList3;
        HashMap map2;
        in.swiggy.android.mvvm.base.a aVarC;
        ListingCardEntity listingCardEntity3;
        IScrollAnchor iScrollAnchor;
        in.swiggy.android.mvvm.base.a aVarB;
        HashMap map3;
        BusinessLine businessLineC;
        BusinessLine businessLine;
        String strF;
        Object obj;
        Object obj2;
        ArrayList arrayList4;
        ListingCardEntity listingCardEntity4;
        ?? r13;
        Ref$ObjectRef ref$ObjectRef3;
        Object obj3;
        ObservableArrayList observableArrayList3;
        boolean z17;
        in.swiggy.android.mvvm.base.a aVar;
        ArrayList arrayList5;
        ListingCardEntity listingCardEntity5;
        ?? r3;
        y0 y0Var;
        boolean zE;
        in.swiggy.android.discovery.pageviewmodels.k kVar4;
        o oVar;
        Boolean boolValueOf;
        in.swiggy.android.mxn.feature.habitforming.j jVar;
        GridEntity gridEntity3;
        GridWidgetItem widgetItem;
        in.swiggy.android.clusterwidget.k kVar5;
        in.swiggy.android.clusterwidget.k kVar6;
        Iterator it4;
        Iterator it5;
        Object next;
        in.swiggy.android.dodineoutwidgets.viewmodels.listing.a aVar2;
        in.swiggy.android.discovery.viewmodels.y yVar;
        String strC;
        ClusterCardContainerEntity clusterCardContainerEntity;
        RequestContextMetadata contextMetadata;
        boolean Z2;
        boolean z18;
        boolean z19;
        in.swiggy.android.mvvm.base.a aVar3;
        GridEntity gridEntity4;
        AutoscrollConfig autoscrollConfig;
        Object next2;
        boolean z20;
        y0 y0Var2;
        HomeConfig homeConfig;
        Object next3;
        String str3;
        HomeConfig homeConfig2;
        Object next4;
        String strE2;
        o0 o0Var = this;
        ObservableField observableField = o0Var.C2;
        IFeatureFlags iFeatureFlags = o0Var.f42911g;
        in.swiggy.android.discovery.helpers.c cVar = o0Var.q;
        ObservableField observableField2 = o0Var.s2;
        in.swiggy.android.commons.utils.contextservice.c cVar2 = o0Var.f42910f;
        HashMap map4 = o0Var.N2;
        ObservableArrayList observableArrayList4 = o0Var.f42916l;
        q qVar2 = o0Var.f42908d;
        List listF = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).f();
        if (listF != null) {
            ArrayList arrayList6 = new ArrayList();
            for (Object obj4 : listF) {
                if (obj4 instanceof in.swiggy.android.tejas.im.configs.i) {
                    arrayList6.add(obj4);
                }
            }
            in.swiggy.android.tejas.im.configs.i iVar = (in.swiggy.android.tejas.im.configs.i) CollectionsKt.firstOrNull(arrayList6);
            if (iVar == null || (strE2 = iVar.e()) == null || strE2.length() <= 0) {
                str = null;
            } else {
                str = strE2;
            }
        } else {
            str = null;
        }
        int i9 = 1;
        if (in.swiggy.android.dish.dishviewmodels.s.T(qVar2)) {
            if (in.swiggy.android.dish.dishviewmodels.s.C(qVar2)) {
                map4.put(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.splitcard.model.d.class), WidgetVariant.VARIANT_SPLIT_CARD_ITEM);
                str3 = "global_reorder";
            } else {
                str3 = "IM_reorder";
            }
            if (!in.swiggy.android.dish.dishviewmodels.s.P(qVar2)) {
                ArrayList arrayListQ = qVar2.q();
                if (arrayListQ == null) {
                    arrayListQ = new ArrayList();
                }
                HashMap map5 = new HashMap();
                map5.put("pageType", str3);
                map5.put("bl", "IM");
                arrayListQ.add(map5);
                qVar2.n = arrayListQ;
            }
            if (lVar.i().size() == 1 && (CollectionsKt.U(lVar.i()) instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.b)) {
                List listF2 = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).f();
                in.swiggy.android.mvvm.base.a aVarC2 = ((in.swiggy.android.viewmodelfactoryutils.l) o0Var.M4().get()).c(o0Var.v3, (ListingCardEntity) CollectionsKt.U(lVar.i()), new ArrayList(), map4, qVar2.c(), new f0(o0Var, i9), o0Var.w4().b4());
                if (aVarC2 != null) {
                    in.swiggy.android.discovery.splitpage.s sVar = (in.swiggy.android.discovery.splitpage.s) observableField2.b;
                    if (sVar != null) {
                        sVar.onCleared();
                    }
                    in.swiggy.android.discovery.splitpage.s sVar2 = (in.swiggy.android.discovery.splitpage.s) aVarC2;
                    observableField2.f(sVar2);
                    boolean z21 = observableField2.b != null;
                    boolean zM = in.swiggy.android.dish.dishviewmodels.s.M(qVar2);
                    o0Var.a4.f(z21 && !zM);
                    o0Var.b4.f(z21 && zM);
                    String strN = qVar2.n();
                    String strE3 = qVar2.e();
                    sVar2.f2 = strN;
                    sVar2.t2 = strE3;
                    ((in.swiggy.android.discovery.splitpage.b) sVar2.g2.getF87262a()).c(qVar2.w() && !in.swiggy.android.dish.dishviewmodels.s.P(qVar2));
                    k1 k1VarO4 = o0Var.o4();
                    if (in.swiggy.android.dish.dishviewmodels.s.P(qVar2)) {
                        in.swiggy.android.dish.dishviewmodels.s.M(qVar2);
                    }
                    sVar2.n4(k1VarO4);
                    n0 n0Var = (n0) o0Var.T2.getF87262a();
                    sVar2.d2 = n0Var != null ? new WeakReference(n0Var) : null;
                    boolean zM2 = in.swiggy.android.dish.dishviewmodels.s.M(qVar2);
                    String strR = qVar2.r("contextual_discovery.theme_id");
                    String strS = qVar2.s();
                    String strR2 = qVar2.r("contextual_discovery.widget_context");
                    if (strR2 == null) {
                        strR2 = "WIDGET_CONTEXT_YMAL";
                    }
                    boolean zW = qVar2.w();
                    sVar2.Q.f(zM2);
                    sVar2.U.f(strR);
                    if (!StringsKt.T(strR2) && strR2.equals("WIDGET_CONTEXT_YMAL")) {
                        sVar2.V.f(false);
                    }
                    sVar2.X = strS;
                    if (zM2) {
                        if (listF2 != null) {
                            Iterator it6 = listF2.iterator();
                            do {
                                if (!it6.hasNext()) {
                                    next4 = null;
                                    break;
                                }
                                next4 = it6.next();
                            } while (!(((HomeConfig) next4) instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.a));
                            homeConfig2 = (HomeConfig) next4;
                        } else {
                            homeConfig2 = null;
                        }
                        in.swiggy.android.tejas.feature.listing.splitcard.model.a aVar4 = homeConfig2 instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.a ? (in.swiggy.android.tejas.feature.listing.splitcard.model.a) homeConfig2 : null;
                        if (aVar4 != null && zW) {
                            sVar2.W = aVar4.getCta();
                        }
                    }
                    sVar2.e4();
                    sVar2.init();
                    return;
                }
                return;
            }
        }
        boolean z22 = true;
        if (o0Var.y2 && in.swiggy.android.dish.dishviewmodels.s.O(qVar2) && com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) o0Var.Z3().get())).a())) {
            dagger.a aVar5 = o0Var.l2;
            if (aVar5 == null) {
                Intrinsics.l("splashTimeInstrumenter");
                throw null;
            }
            Object obj5 = aVar5.get();
            obj5.getClass();
            in.swiggy.android.splashrevamped.b.a((in.swiggy.android.splashrevamped.b) obj5, SplashInstrumentationEvent.IMHomeItemVisibleTime);
        }
        if (in.swiggy.android.dish.dishviewmodels.s.R(qVar2) && (y0Var2 = o0Var.f42909e) != null) {
            List listF3 = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).f();
            in.swiggy.android.discovery.pageviewmodels.k kVar7 = (in.swiggy.android.discovery.pageviewmodels.k) y0Var2;
            if (in.swiggy.android.dish.dishviewmodels.s.R(kVar7.f42242d)) {
                if (listF3 != null) {
                    Iterator it7 = listF3.iterator();
                    do {
                        if (!it7.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it7.next();
                    } while (!(((HomeConfig) next3) instanceof in.swiggy.android.tejas.im.configs.i));
                    homeConfig = (HomeConfig) next3;
                } else {
                    homeConfig = null;
                }
                in.swiggy.android.tejas.im.configs.i iVar2 = homeConfig instanceof in.swiggy.android.tejas.im.configs.i ? (in.swiggy.android.tejas.im.configs.i) homeConfig : null;
                if (iVar2 != null) {
                    kVar7.x3 = String.valueOf(iVar2.d());
                }
            }
        }
        in.swiggy.android.clusterwidget.k kVarC = cVar.f(apiSource) ? cVar.c() : null;
        ArrayList arrayList7 = new ArrayList();
        for (Object obj6 : observableArrayList4) {
            if (obj6 instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) {
                arrayList7.add(obj6);
            }
        }
        Iterator it8 = arrayList7.iterator();
        while (it8.hasNext()) {
            ((in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) it8.next()).S3(false);
        }
        ArrayList arrayList8 = new ArrayList();
        in.swiggy.android.tejas.feature.listing.l lVar2 = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
        if (lVar2 != null) {
            Iterator it9 = lVar2.i().iterator();
            do {
                if (!it9.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it9.next();
            } while (!(((ListingCardEntity) next2) instanceof in.swiggy.android.tejas.feature.listing.facets.model.b));
            ListingCardEntity listingCardEntity6 = (ListingCardEntity) next2;
            if (listingCardEntity6 instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                o0Var.S2 = ((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity6).a().c();
                z20 = true;
            } else {
                z20 = false;
            }
            z = z20;
        } else {
            z = false;
        }
        List<ListingCardEntity> listI2 = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
        if (o0Var.f42908d.x() || o0Var.f42908d.y() || o0Var.f42908d.z()) {
            in.swiggy.android.commons.utils.contextservice.c cVar3 = o0Var.f42910f;
            cVar3.getClass();
            if (com.facebook.appevents.c.f15950a) {
                in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar3;
                float fT = bVar.t();
                if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    z3 = false;
                } else {
                    in.swiggy.android.commons.utils.j jVar2 = bVar.b;
                    z3 = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar2.d(), jVar2.c()) / fT));
                }
                z2 = z3 ? z22 : false;
                if (z2) {
                    listI2.getClass();
                    list = listI2;
                    if ((list instanceof Collection) || !list.isEmpty()) {
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (in.swiggy.android.dovoucher.utils.c.a((ListingCardEntity) it.next())) {
                                    arrayList = new ArrayList(listI2.size());
                                    ref$ObjectRef = new Ref$ObjectRef();
                                    for (ListingCardEntity listingCardEntity7 : list) {
                                        gridEntity2 = (GridEntity) ref$ObjectRef.f87429a;
                                        if ((listingCardEntity7 instanceof GridEntity) || !in.swiggy.android.dovoucher.utils.c.a(listingCardEntity7)) {
                                            kVar2 = kVarC;
                                            if (gridEntity2 != null) {
                                                arrayList.add(gridEntity2);
                                            }
                                            arrayList.add(listingCardEntity7);
                                            gridEntityCopy$default = null;
                                        } else {
                                            if (gridEntity2 != null) {
                                                GridEntity gridEntity5 = (GridEntity) listingCardEntity7;
                                                kVar2 = kVarC;
                                                if (Intrinsics.e(gridEntity2.getData().getId(), gridEntity5.getData().getId())) {
                                                    GridHeaderData header = gridEntity5.getData().getHeader();
                                                    String title = header != null ? header.getTitle() : null;
                                                    if (title == null || StringsKt.T(title)) {
                                                        GridWidgetItem widgetItem2 = gridEntity2.getData().getWidgetItem();
                                                        widgetItem2.getClass();
                                                        int size = ((GridSkuCollectionsSection) widgetItem2).getSkuDataList().size();
                                                        GridWidgetItem widgetItem3 = gridEntity5.getData().getWidgetItem();
                                                        widgetItem3.getClass();
                                                        if (((GridSkuCollectionsSection) widgetItem3).getSkuDataList().size() + size <= 4) {
                                                            GridWidgetItem widgetItem4 = gridEntity2.getData().getWidgetItem();
                                                            widgetItem4.getClass();
                                                            GridSkuCollectionsSection gridSkuCollectionsSection = (GridSkuCollectionsSection) widgetItem4;
                                                            GridWidgetItem widgetItem5 = gridEntity5.getData().getWidgetItem();
                                                            widgetItem5.getClass();
                                                            ArrayList arrayListJ0 = CollectionsKt.j0(((GridSkuCollectionsSection) widgetItem5).getSkuDataList(), gridSkuCollectionsSection.getSkuDataList());
                                                            CardGrid data = gridEntity2.getData();
                                                            gridEntityCopy$default = GridEntity.copy$default(gridEntity2, data.copy((16382 & 1) != 0 ? data.header : null, (16382 & 2) != 0 ? data.layout : GridLayout.copy$default(gridEntity2.getData().getLayout(), 0, arrayListJ0.size(), false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16777213, null), (16382 & 4) != 0 ? data.widgetItem : GridSkuCollectionsSection.copy$default(gridSkuCollectionsSection, arrayListJ0, null, null, 6, null), (16382 & 8) != 0 ? data.id : null, (16382 & 16) != 0 ? data.footer : null, (16382 & 32) != 0 ? data.type : null, (16382 & 64) != 0 ? data.isMenuVisitable : false, (16382 & 128) != 0 ? data.analytics : null, (16382 & 256) != 0 ? data.animationConfig : null, (16382 & 512) != 0 ? data.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data.entityType : null, (16382 & 4096) != 0 ? data.frequencyCapping : null, (16382 & 8192) != 0 ? data.entityId : null), null, null, null, null, false, null, null, null, 510, null);
                                                            gridEntityCopy$default.setAnalyticsData(gridEntity2.getAnalyticsData());
                                                            gridEntityCopy$default.setContextMetadata(gridEntity2.getContextMetadata());
                                                            gridEntityCopy$default.setMenuVisitable(gridEntity2.getIsMenuVisitable());
                                                            gridEntityCopy$default.setCurrentPageTab(gridEntity2.getCurrentPageTab());
                                                        }
                                                    }
                                                }
                                            } else {
                                                kVar2 = kVarC;
                                            }
                                            if (gridEntity2 != null) {
                                                arrayList.add(gridEntity2);
                                            }
                                            gridEntityCopy$default = (GridEntity) listingCardEntity7;
                                        }
                                        ref$ObjectRef.f87429a = gridEntityCopy$default;
                                        kVarC = kVar2;
                                    }
                                    kVar = kVarC;
                                    gridEntity = (GridEntity) ref$ObjectRef.f87429a;
                                    if (gridEntity != null) {
                                        arrayList.add(gridEntity);
                                    }
                                    listI2 = arrayList;
                                    z4 = z22;
                                    break;
                                }
                            }
                        }
                    }
                }
                kVar3 = kVar;
                i3 = -1;
                r22 = z4;
                for (ListingCardEntity listingCardEntity8 : listI2) {
                    o0Var.v3++;
                    if (listingCardEntity8 instanceof GridEntity) {
                        gridEntity4 = (GridEntity) listingCardEntity8;
                        if (gridEntity4.getData().getWidgetItem() instanceof in.swiggy.android.tejas.feature.menu.offer.model.a) {
                            RequestContextMetadata contextMetadata2 = gridEntity4.getContextMetadata();
                            int rows = gridEntity4.getData().getLayout().getRows();
                            int columns = gridEntity4.getData().getLayout().getColumns();
                            if (((in.swiggy.android.commons.utils.contextservice.b) cVar2).H()) {
                                autoscrollConfig = null;
                            } else {
                                autoscrollConfig = new AutoscrollConfig(true, 2, 2, null, 8, null);
                            }
                            GridLayout gridLayout = new GridLayout(rows, columns, true, true, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, gridEntity4.getData().getLayout().getWidgetPadding(), null, gridEntity4.getData().getLayout().getContainerStyle(), null, false, null, autoscrollConfig, gridEntity4.getData().getLayout().getBackgroundColor(), null, null, null, null, null, null, null, null, null, null, 16746624, null);
                            CardGrid data2 = gridEntity4.getData();
                            GridEntity gridEntity6 = new GridEntity(data2.copy((16382 & 1) != 0 ? data2.header : null, (16382 & 2) != 0 ? data2.layout : gridLayout, (16382 & 4) != 0 ? data2.widgetItem : null, (16382 & 8) != 0 ? data2.id : null, (16382 & 16) != 0 ? data2.footer : null, (16382 & 32) != 0 ? data2.type : null, (16382 & 64) != 0 ? data2.isMenuVisitable : false, (16382 & 128) != 0 ? data2.analytics : null, (16382 & 256) != 0 ? data2.animationConfig : null, (16382 & 512) != 0 ? data2.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data2.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data2.entityType : null, (16382 & 4096) != 0 ? data2.frequencyCapping : null, (16382 & 8192) != 0 ? data2.entityId : null), gridEntity4.getWidgetId(), null, null, null, false, null, null, null, 508, null);
                            gridEntity6.setContextMetadata(contextMetadata2);
                            listingCardEntity2 = gridEntity6;
                        } else {
                            listingCardEntity2 = listingCardEntity8;
                        }
                    } else {
                        listingCardEntity2 = listingCardEntity8;
                    }
                    if (in.swiggy.android.dish.dishviewmodels.s.I(qVar2)) {
                        boolean zR = ((in.swiggy.android.discovery.datamanager.c) o0Var.v4()).r();
                        Z2 = com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) o0Var.Z3().get())).a());
                        iFeatureFlags.getClass();
                        if (Z2) {
                            z19 = r22 == true ? 1 : 0;
                            z18 = false;
                        } else {
                            z18 = false;
                            if (com.facebook.appevents.j.O(iFeatureFlags.getValue("and_dineout_scenes_revamp_enabled_v2"), false) || !zR) {
                                z19 = false;
                            } else {
                                z19 = r22 == true ? 1 : 0;
                            }
                        }
                        if (!z19 && (aVar3 = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(observableArrayList4)) != null && (aVar3 instanceof in.swiggy.android.mxn.grid.nativemxn.u) && (listingCardEntity2 instanceof GridEntity) && Intrinsics.e(((GridEntity) listingCardEntity2).getWidgetId(), ((in.swiggy.android.mxn.grid.nativemxn.u) aVar3).P3)) {
                            z16 = z18;
                        }
                        if (listingCardEntity2 instanceof ClusterCardContainerEntity) {
                            if (str == null) {
                                strC = (String) o0Var.E3.get("metainfo");
                                if (strC != null || strC.length() <= 0) {
                                    strC = null;
                                }
                                if (strC == null && ((strC = o0Var.I4().c()) == null || strC.length() <= 0)) {
                                    strC = null;
                                }
                            } else {
                                strC = str;
                            }
                            if (strC != null) {
                                clusterCardContainerEntity = (ClusterCardContainerEntity) listingCardEntity2;
                                contextMetadata = clusterCardContainerEntity.getContextMetadata();
                                if (contextMetadata == null) {
                                    RequestContextMetadata requestContextMetadata = new RequestContextMetadata("", null, null, null, 12, null);
                                    clusterCardContainerEntity.setContextMetadata(requestContextMetadata);
                                    contextMetadata = requestContextMetadata;
                                }
                                contextMetadata.getMetaData().put("metainfo", strC);
                            }
                        }
                        ref$ObjectRef2 = new Ref$ObjectRef();
                        if (listingCardEntity2 instanceof ContainerWithElementsV2Entity) {
                            aVarB = o0Var.c4((ContainerWithElementsV2Entity) listingCardEntity2, o0Var.v3);
                            i8 = i3;
                            observableArrayList2 = observableArrayList4;
                            arrayList3 = arrayList8;
                            iScrollAnchor = listingCardEntity2;
                        } else {
                            map = new HashMap();
                            if ((listingCardEntity2 instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) && in.swiggy.android.dish.dishviewmodels.s.L(qVar2)) {
                                map.put("is_gifting_page", "true");
                            }
                            if (in.swiggy.android.dish.dishviewmodels.s.R(qVar2)) {
                                strF = o0Var.I4().f(StoreType.PRIMARY);
                                if (strF == null) {
                                    strF = "";
                                }
                                map.put("storeId", strF);
                            }
                            strE = qVar2.e();
                            if (StringsKt.T(strE)) {
                                strE = null;
                            }
                            if (strE != null) {
                                map.put("collection_id", strE);
                            }
                            mapB4 = o0Var.w4().b4();
                            if (mapB4 != null) {
                                map.putAll(mapB4);
                            }
                            in.swiggy.android.viewmodelfactoryutils.l lVar3 = (in.swiggy.android.viewmodelfactoryutils.l) o0Var.M4().get();
                            int i10 = o0Var.v3;
                            ObservableArrayList observableArrayList5 = o0Var.f42916l;
                            BusinessLine businessLineC2 = qVar2.c();
                            i8 = i3;
                            observableArrayList2 = observableArrayList4;
                            e0 e0Var = new e0(o0Var, 28);
                            arrayList3 = arrayList8;
                            if (map.isEmpty()) {
                                map2 = null;
                            } else {
                                map2 = map;
                            }
                            aVarC = lVar3.c(i10, listingCardEntity2, observableArrayList5, map4, businessLineC2, e0Var, map2);
                            listingCardEntity3 = listingCardEntity2;
                            if (aVarC == null) {
                                Object obj7 = o0Var.N4().get();
                                obj7.getClass();
                                in.swiggy.android.listingkit.widgets.c cVar4 = (in.swiggy.android.listingkit.widgets.c) obj7;
                                int i11 = o0Var.v3;
                                if (map.isEmpty()) {
                                    map3 = null;
                                } else {
                                    map3 = map;
                                }
                                businessLineC = qVar2.c();
                                if (businessLineC == BusinessLine.Dineout) {
                                    businessLine = businessLineC;
                                } else {
                                    businessLine = null;
                                }
                                aVarB = in.swiggy.android.listingkit.widgets.c.b(cVar4, i11, listingCardEntity3, map3, null, null, businessLine, 24);
                                iScrollAnchor = listingCardEntity3;
                            } else {
                                iScrollAnchor = listingCardEntity3;
                                aVarB = aVarC;
                            }
                        }
                        ref$ObjectRef2.f87429a = aVarB;
                        if (aVarB instanceof in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k) {
                            o0Var.D2.f(aVarB);
                            ((in.swiggy.android.mvvm.base.a) ref$ObjectRef2.f87429a).init();
                            obj = null;
                            ref$ObjectRef2.f87429a = null;
                        } else {
                            obj = null;
                        }
                        obj2 = ref$ObjectRef2.f87429a;
                        if (obj2 instanceof in.swiggy.android.discovery.viewmodels.y) {
                            if (observableField.b == null) {
                                observableField.f(obj2);
                                yVar = (in.swiggy.android.discovery.viewmodels.y) observableField.b;
                                if (yVar != null) {
                                    listingCardEntity4 = listingCardEntity8;
                                    arrayList4 = arrayList3;
                                    ref$ObjectRef3 = ref$ObjectRef2;
                                    yVar.i3 = new DiscoveryListingUseCase$populateViewModels$3$4$1(0, o0Var, o0.class, "onFacetClicked", "onFacetClicked()V", 0);
                                } else {
                                    arrayList4 = arrayList3;
                                    listingCardEntity4 = listingCardEntity8;
                                    ref$ObjectRef3 = ref$ObjectRef2;
                                }
                            } else {
                                arrayList4 = arrayList3;
                                listingCardEntity4 = listingCardEntity8;
                                ref$ObjectRef3 = ref$ObjectRef2;
                            }
                            o0Var.t3.f(r22);
                            o0Var.u3.f(r22);
                            ref$ObjectRef3.f87429a = null;
                            r13 = r22;
                        } else {
                            arrayList4 = arrayList3;
                            qVar2 = qVar2;
                            listingCardEntity4 = listingCardEntity8;
                            observableField = observableField;
                            r13 = r22 == true ? 1 : 0;
                            i8 = i8;
                            ref$ObjectRef3 = ref$ObjectRef2;
                        }
                        if ((ref$ObjectRef3.f87429a instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) && qVar2.y()) {
                            it5 = observableArrayList2.iterator();
                            do {
                                if (it5.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it5.next();
                            } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a));
                            if (next instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                                aVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) next;
                            } else {
                                aVar2 = null;
                            }
                            if (aVar2 != null) {
                                aVar2.f46811j = new DiscoveryListingUseCase$populateViewModels$3$5(2, o0Var, o0.class, "onCouponsTabSelected", "onCouponsTabSelected(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;I)V", 0);
                                ref$ObjectRef3.f87429a = null;
                                o0Var = this;
                            } else {
                                o0Var = this;
                                ((in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) ref$ObjectRef3.f87429a).f46811j = new DiscoveryListingUseCase$populateViewModels$3$6(2, o0Var, o0.class, "onCouponsTabSelected", "onCouponsTabSelected(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;I)V", 0);
                            }
                        }
                        if ((ref$ObjectRef3.f87429a instanceof in.swiggy.android.widget.item.label.kit.a) && qVar2.y() && apiSource == ApiSource.Filters && !observableArrayList2.isEmpty()) {
                            it4 = observableArrayList2.iterator();
                            while (it4.hasNext()) {
                                if (((in.swiggy.android.mvvm.base.a) it4.next()) instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                                    ref$ObjectRef3.f87429a = null;
                                    break;
                                }
                            }
                        }
                        obj3 = ref$ObjectRef3.f87429a;
                        if (obj3 instanceof in.swiggy.android.clusterwidget.k) {
                            kVar5 = (in.swiggy.android.clusterwidget.k) obj3;
                            if (kVar5.C != CardListType.MASTHEAD) {
                                kVar6 = null;
                            } else {
                                kVar6 = kVar3;
                            }
                            if (!o0Var.R4(kVar5, kVar6, (in.swiggy.android.tejas.feature.listing.l) hVar.c())) {
                                ref$ObjectRef3.f87429a = null;
                            }
                            kVar3 = kVar6;
                            z17 = z16;
                            observableArrayList3 = observableArrayList2;
                        } else if ((obj3 instanceof in.swiggy.android.discovery.viewmodels.e) || apiSource != ApiSource.Filters) {
                            observableArrayList3 = observableArrayList2;
                            z17 = z16;
                        } else {
                            FilterUiType filterUiType = o0Var.L;
                            if (filterUiType == null) {
                                Intrinsics.l("filterUiType");
                                throw null;
                            }
                            if ((filterUiType == FilterUiType.New ? r13 : 0) != 0) {
                                observableArrayList3 = observableArrayList2;
                                if (CollectionsKt.W(o0Var.o4().C.f43032l, observableArrayList3) instanceof in.swiggy.android.discovery.viewmodels.e) {
                                    Object obj8 = observableArrayList3.get(o0Var.o4().C.f43032l);
                                    in.swiggy.android.discovery.viewmodels.e eVar = obj8 instanceof in.swiggy.android.discovery.viewmodels.e ? (in.swiggy.android.discovery.viewmodels.e) obj8 : null;
                                    if (eVar != null) {
                                        ((in.swiggy.android.discovery.viewmodels.e) ref$ObjectRef3.f87429a).O(eVar);
                                    }
                                    observableArrayList3.set(o0Var.o4().C.f43032l, ref$ObjectRef3.f87429a);
                                    o0Var.w3 += r13;
                                    z17 = false;
                                }
                            } else {
                                observableArrayList3 = observableArrayList2;
                            }
                            z17 = z16;
                        }
                        aVar = (in.swiggy.android.mvvm.base.a) ref$ObjectRef3.f87429a;
                        if (aVar != null) {
                            listingCardEntity5 = listingCardEntity4;
                            if (listingCardEntity5 instanceof GridEntity) {
                                gridEntity3 = (GridEntity) listingCardEntity5;
                                if (gridEntity3.getData().getWidgetItem() instanceof GridImageSection) {
                                    widgetItem = gridEntity3.getData().getWidgetItem();
                                    widgetItem.getClass();
                                    if (((GridImageSection) widgetItem).getType() == ImageWidgetType.IMAGE_WITH_TEXT_AND_SELECTION) {
                                        r3 = r13;
                                    } else {
                                        r3 = 0;
                                    }
                                } else {
                                    r3 = 0;
                                }
                            } else {
                                r3 = 0;
                            }
                            if (r3 != 0 && o0Var.x3 == -1) {
                                o0Var.x3 = o0Var.w3 + r13;
                            }
                            if ((aVar instanceof in.swiggy.android.mxn.feature.container.f) && o0Var.w3 == 0) {
                                ((in.swiggy.android.mxn.feature.container.f) aVar).w = new e0(o0Var, 29);
                            }
                            if ((aVar instanceof in.swiggy.android.mxn.feature.habitforming.b) && (jVar = o0Var.v) != null) {
                                ((in.swiggy.android.mxn.feature.habitforming.b) aVar).J = jVar;
                            }
                            y0Var = o0Var.f42909e;
                            if (y0Var != null) {
                                kVar4 = (in.swiggy.android.discovery.pageviewmodels.k) y0Var;
                                listingCardEntity5.getClass();
                                oVar = kVar4.O3;
                                if (oVar != null) {
                                    boolValueOf = Boolean.valueOf(oVar.p4(kVar4.O4(), listingCardEntity5));
                                } else {
                                    boolValueOf = null;
                                }
                                zE = Intrinsics.e(boolValueOf, Boolean.FALSE);
                            } else {
                                zE = false;
                            }
                            if (zE && z17) {
                                o0Var.V4((in.swiggy.android.tejas.feature.listing.l) hVar.c());
                                if (aVar instanceof in.swiggy.android.feature.scenes.viewmodel.b) {
                                    in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m mVarV = com.facebook.appevents.iap.t.v(observableArrayList3);
                                    if (mVarV != null) {
                                        int iIndexOf = observableArrayList3.indexOf(mVarV);
                                        ((in.swiggy.android.feature.scenes.viewmodel.b) aVar).T3(mVarV);
                                        i8 = iIndexOf;
                                    }
                                    for (in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m mVar : ((in.swiggy.android.feature.scenes.viewmodel.b) aVar).V3()) {
                                        o0Var.w3 += r13;
                                        observableArrayList3.add(mVar);
                                    }
                                } else {
                                    if (in.swiggy.android.dish.dishviewmodels.s.G(qVar2) && (aVar instanceof in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a)) {
                                        o0Var.t4().c((in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) aVar);
                                    }
                                    o0Var.w3 += r13;
                                    observableArrayList3.add(aVar);
                                    if (in.swiggy.android.dish.dishviewmodels.s.G(qVar2) && !(aVar instanceof in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) && (iScrollAnchor instanceof IScrollAnchor)) {
                                        IScrollAnchor iScrollAnchor2 = iScrollAnchor;
                                        String scrollAnchorId = iScrollAnchor2.getScrollAnchorId();
                                        if (((scrollAnchorId == null || scrollAnchorId.length() == 0) ? r13 : 0) == 0) {
                                            o0Var.t4().a(kotlin.collections.a0.i(observableArrayList3), iScrollAnchor2);
                                        }
                                    }
                                }
                                if (o0Var.w4().Y3().e()) {
                                    arrayList5 = arrayList4;
                                    arrayList5.add(aVar);
                                } else {
                                    arrayList5 = arrayList4;
                                }
                            } else {
                                arrayList5 = arrayList4;
                            }
                            o0Var.o4().T3(listingCardEntity5);
                            com.google.android.gms.ads.y.S(o0Var, aVar);
                        } else {
                            arrayList5 = arrayList4;
                        }
                        if (ref$ObjectRef3.f87429a instanceof in.swiggy.android.widget.primaryfilters.b) {
                            ((u1) o0Var.E.getF87262a()).f42982e = r13;
                            o0Var.X3((in.swiggy.android.widget.primaryfilters.b) ref$ObjectRef3.f87429a);
                            if (o0Var.R3 == -1) {
                                o0Var.R3 = observableArrayList3.size();
                            }
                        }
                        arrayList8 = arrayList5;
                        r22 = r13;
                        observableField = observableField;
                        qVar2 = qVar2;
                        observableArrayList4 = observableArrayList3;
                        i3 = i8;
                    }
                    z16 = r22 == true ? 1 : 0;
                    if (listingCardEntity2 instanceof ClusterCardContainerEntity) {
                        if (str == null) {
                            strC = (String) o0Var.E3.get("metainfo");
                            if (strC != null) {
                                strC = null;
                            } else {
                                strC = null;
                            }
                            if (strC == null) {
                                strC = null;
                            }
                        } else {
                            strC = str;
                        }
                        if (strC != null) {
                            clusterCardContainerEntity = (ClusterCardContainerEntity) listingCardEntity2;
                            contextMetadata = clusterCardContainerEntity.getContextMetadata();
                            if (contextMetadata == null) {
                                RequestContextMetadata requestContextMetadata2 = new RequestContextMetadata("", null, null, null, 12, null);
                                clusterCardContainerEntity.setContextMetadata(requestContextMetadata2);
                                contextMetadata = requestContextMetadata2;
                            }
                            contextMetadata.getMetaData().put("metainfo", strC);
                        }
                    }
                    ref$ObjectRef2 = new Ref$ObjectRef();
                    if (listingCardEntity2 instanceof ContainerWithElementsV2Entity) {
                        aVarB = o0Var.c4((ContainerWithElementsV2Entity) listingCardEntity2, o0Var.v3);
                        i8 = i3;
                        observableArrayList2 = observableArrayList4;
                        arrayList3 = arrayList8;
                        iScrollAnchor = listingCardEntity2;
                    } else {
                        map = new HashMap();
                        if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) {
                            map.put("is_gifting_page", "true");
                        }
                        if (in.swiggy.android.dish.dishviewmodels.s.R(qVar2)) {
                            strF = o0Var.I4().f(StoreType.PRIMARY);
                            if (strF == null) {
                                strF = "";
                            }
                            map.put("storeId", strF);
                        }
                        strE = qVar2.e();
                        if (StringsKt.T(strE)) {
                            strE = null;
                        }
                        if (strE != null) {
                            map.put("collection_id", strE);
                        }
                        mapB4 = o0Var.w4().b4();
                        if (mapB4 != null) {
                            map.putAll(mapB4);
                        }
                        in.swiggy.android.viewmodelfactoryutils.l lVar4 = (in.swiggy.android.viewmodelfactoryutils.l) o0Var.M4().get();
                        int i12 = o0Var.v3;
                        ObservableArrayList observableArrayList6 = o0Var.f42916l;
                        BusinessLine businessLineC3 = qVar2.c();
                        i8 = i3;
                        observableArrayList2 = observableArrayList4;
                        e0 e0Var2 = new e0(o0Var, 28);
                        arrayList3 = arrayList8;
                        if (map.isEmpty()) {
                            map2 = map;
                        } else {
                            map2 = null;
                        }
                        aVarC = lVar4.c(i12, listingCardEntity2, observableArrayList6, map4, businessLineC3, e0Var2, map2);
                        listingCardEntity3 = listingCardEntity2;
                        if (aVarC == null) {
                            Object obj9 = o0Var.N4().get();
                            obj9.getClass();
                            in.swiggy.android.listingkit.widgets.c cVar5 = (in.swiggy.android.listingkit.widgets.c) obj9;
                            int i13 = o0Var.v3;
                            if (map.isEmpty()) {
                                map3 = map;
                            } else {
                                map3 = null;
                            }
                            businessLineC = qVar2.c();
                            if (businessLineC == BusinessLine.Dineout) {
                                businessLine = businessLineC;
                            } else {
                                businessLine = null;
                            }
                            aVarB = in.swiggy.android.listingkit.widgets.c.b(cVar5, i13, listingCardEntity3, map3, null, null, businessLine, 24);
                            iScrollAnchor = listingCardEntity3;
                        } else {
                            iScrollAnchor = listingCardEntity3;
                            aVarB = aVarC;
                        }
                    }
                    ref$ObjectRef2.f87429a = aVarB;
                    if (aVarB instanceof in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k) {
                        o0Var.D2.f(aVarB);
                        ((in.swiggy.android.mvvm.base.a) ref$ObjectRef2.f87429a).init();
                        obj = null;
                        ref$ObjectRef2.f87429a = null;
                    } else {
                        obj = null;
                    }
                    obj2 = ref$ObjectRef2.f87429a;
                    if (obj2 instanceof in.swiggy.android.discovery.viewmodels.y) {
                        if (observableField.b == null) {
                            observableField.f(obj2);
                            yVar = (in.swiggy.android.discovery.viewmodels.y) observableField.b;
                            if (yVar != null) {
                                listingCardEntity4 = listingCardEntity8;
                                arrayList4 = arrayList3;
                                ref$ObjectRef3 = ref$ObjectRef2;
                                yVar.i3 = new DiscoveryListingUseCase$populateViewModels$3$4$1(0, o0Var, o0.class, "onFacetClicked", "onFacetClicked()V", 0);
                            } else {
                                arrayList4 = arrayList3;
                                listingCardEntity4 = listingCardEntity8;
                                ref$ObjectRef3 = ref$ObjectRef2;
                            }
                        } else {
                            arrayList4 = arrayList3;
                            listingCardEntity4 = listingCardEntity8;
                            ref$ObjectRef3 = ref$ObjectRef2;
                        }
                        o0Var.t3.f(r22);
                        o0Var.u3.f(r22);
                        ref$ObjectRef3.f87429a = null;
                        r13 = r22;
                    } else {
                        arrayList4 = arrayList3;
                        qVar2 = qVar2;
                        listingCardEntity4 = listingCardEntity8;
                        observableField = observableField;
                        r13 = r22 == true ? 1 : 0;
                        i8 = i8;
                        ref$ObjectRef3 = ref$ObjectRef2;
                    }
                    if (ref$ObjectRef3.f87429a instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                        it5 = observableArrayList2.iterator();
                        do {
                            if (it5.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it5.next();
                        } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a));
                        if (next instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                            aVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) next;
                        } else {
                            aVar2 = null;
                        }
                        if (aVar2 != null) {
                            aVar2.f46811j = new DiscoveryListingUseCase$populateViewModels$3$5(2, o0Var, o0.class, "onCouponsTabSelected", "onCouponsTabSelected(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;I)V", 0);
                            ref$ObjectRef3.f87429a = null;
                            o0Var = this;
                        } else {
                            o0Var = this;
                            ((in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) ref$ObjectRef3.f87429a).f46811j = new DiscoveryListingUseCase$populateViewModels$3$6(2, o0Var, o0.class, "onCouponsTabSelected", "onCouponsTabSelected(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;I)V", 0);
                        }
                    }
                    if (ref$ObjectRef3.f87429a instanceof in.swiggy.android.widget.item.label.kit.a) {
                        it4 = observableArrayList2.iterator();
                        while (it4.hasNext()) {
                            if (((in.swiggy.android.mvvm.base.a) it4.next()) instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                                ref$ObjectRef3.f87429a = null;
                                break;
                            }
                        }
                    }
                    obj3 = ref$ObjectRef3.f87429a;
                    if (obj3 instanceof in.swiggy.android.clusterwidget.k) {
                        kVar5 = (in.swiggy.android.clusterwidget.k) obj3;
                        if (kVar5.C != CardListType.MASTHEAD) {
                            kVar6 = null;
                        } else {
                            kVar6 = kVar3;
                        }
                        if (!o0Var.R4(kVar5, kVar6, (in.swiggy.android.tejas.feature.listing.l) hVar.c())) {
                            ref$ObjectRef3.f87429a = null;
                        }
                        kVar3 = kVar6;
                        z17 = z16;
                        observableArrayList3 = observableArrayList2;
                    } else if (obj3 instanceof in.swiggy.android.discovery.viewmodels.e) {
                        observableArrayList3 = observableArrayList2;
                        z17 = z16;
                    } else {
                        observableArrayList3 = observableArrayList2;
                        z17 = z16;
                    }
                    aVar = (in.swiggy.android.mvvm.base.a) ref$ObjectRef3.f87429a;
                    if (aVar != null) {
                        listingCardEntity5 = listingCardEntity4;
                        if (listingCardEntity5 instanceof GridEntity) {
                            gridEntity3 = (GridEntity) listingCardEntity5;
                            if (gridEntity3.getData().getWidgetItem() instanceof GridImageSection) {
                                widgetItem = gridEntity3.getData().getWidgetItem();
                                widgetItem.getClass();
                                if (((GridImageSection) widgetItem).getType() == ImageWidgetType.IMAGE_WITH_TEXT_AND_SELECTION) {
                                    r3 = r13;
                                } else {
                                    r3 = 0;
                                }
                            } else {
                                r3 = 0;
                            }
                        } else {
                            r3 = 0;
                        }
                        if (r3 != 0) {
                            o0Var.x3 = o0Var.w3 + r13;
                        }
                        if (aVar instanceof in.swiggy.android.mxn.feature.container.f) {
                            ((in.swiggy.android.mxn.feature.container.f) aVar).w = new e0(o0Var, 29);
                        }
                        if (aVar instanceof in.swiggy.android.mxn.feature.habitforming.b) {
                            ((in.swiggy.android.mxn.feature.habitforming.b) aVar).J = jVar;
                        }
                        y0Var = o0Var.f42909e;
                        if (y0Var != null) {
                            kVar4 = (in.swiggy.android.discovery.pageviewmodels.k) y0Var;
                            listingCardEntity5.getClass();
                            oVar = kVar4.O3;
                            if (oVar != null) {
                                boolValueOf = Boolean.valueOf(oVar.p4(kVar4.O4(), listingCardEntity5));
                            } else {
                                boolValueOf = null;
                            }
                            zE = Intrinsics.e(boolValueOf, Boolean.FALSE);
                        } else {
                            zE = false;
                        }
                        if (zE) {
                            arrayList5 = arrayList4;
                        } else {
                            arrayList5 = arrayList4;
                        }
                        o0Var.o4().T3(listingCardEntity5);
                        com.google.android.gms.ads.y.S(o0Var, aVar);
                    } else {
                        arrayList5 = arrayList4;
                    }
                    if (ref$ObjectRef3.f87429a instanceof in.swiggy.android.widget.primaryfilters.b) {
                        ((u1) o0Var.E.getF87262a()).f42982e = r13;
                        o0Var.X3((in.swiggy.android.widget.primaryfilters.b) ref$ObjectRef3.f87429a);
                        if (o0Var.R3 == -1) {
                            o0Var.R3 = observableArrayList3.size();
                        }
                    }
                    arrayList8 = arrayList5;
                    r22 = r13;
                    observableField = observableField;
                    qVar2 = qVar2;
                    observableArrayList4 = observableArrayList3;
                    i3 = i8;
                }
                int i14 = i3;
                observableArrayList = observableArrayList4;
                qVar = qVar2;
                ArrayList arrayList9 = arrayList8;
                z5 = r22 == true ? 1 : 0;
                if (in.swiggy.android.dish.dishviewmodels.s.G(qVar)) {
                    m1 m1VarT4 = o0Var.t4();
                    str2 = o0Var.p4.f61615l;
                    if (str2 != null || StringsKt.T(str2)) {
                        z15 = z5 ? 1 : 0;
                    } else {
                        z15 = false;
                    }
                    m1VarT4.b(z15);
                }
                listI = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
                if (!(listI instanceof Collection) && listI.isEmpty()) {
                    z7 = false;
                    break;
                }
                it2 = listI.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z7 = false;
                        break;
                    }
                    listingCardEntity = (ListingCardEntity) it2.next();
                    if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) || (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b)) {
                        z6 = z5 ? 1 : 0;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        z7 = z5 ? 1 : 0;
                        break;
                    }
                }
                if (z7) {
                    ObservableBoolean observableBoolean = o0Var.H4().r;
                    observableBoolean.f(z5);
                    observableBoolean.b();
                }
                o0Var.G2.f(i14);
                it3 = observableArrayList.iterator();
                i4 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        i5 = -1;
                        break;
                    } else {
                        if (((in.swiggy.android.mvvm.base.a) it3.next()) instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) {
                            i5 = i4;
                            break;
                        }
                        i4++;
                    }
                }
                if (i5 != -1) {
                    Object obj10 = observableArrayList.get(i5);
                    obj10.getClass();
                    z8 = false;
                    ((in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) obj10).S3(false);
                } else {
                    z8 = false;
                }
                listIterator = observableArrayList.listIterator(observableArrayList.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (((in.swiggy.android.mvvm.base.a) listIterator.previous()) instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex = -1;
                        break;
                    }
                }
                if (iNextIndex != -1) {
                    Object obj11 = observableArrayList.get(iNextIndex);
                    obj11.getClass();
                    ((in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) obj11).S3(z5);
                }
                o0Var.w4().T3(i2, arrayList9);
                if (in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
                    o0Var.o5();
                }
                in.swiggy.android.searchresults.e.a(observableArrayList, o0Var.y4(), null, new in.swiggy.android.commonapp.navigator.d(15));
                if (qVar.k() == DiscoveryType.LANDING) {
                    o0Var.i4.f(((v0) o0Var.U3.getF87262a()).q);
                }
                o0Var.I3.f(o0Var.y2);
                if (in.swiggy.android.dish.dishviewmodels.s.I(qVar)) {
                    boolean zR2 = ((in.swiggy.android.discovery.datamanager.c) o0Var.v4()).r();
                    Z = com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) o0Var.Z3().get())).a());
                    iFeatureFlags.getClass();
                    if (Z && !(com.facebook.appevents.j.O(iFeatureFlags.getValue("and_dineout_scenes_revamp_enabled_v2"), z8) && zR2)) {
                        z14 = z8;
                    } else {
                        z14 = z5 ? 1 : 0;
                    }
                    if (z14) {
                        z9 = z5 ? 1 : 0;
                    } else {
                        z9 = z8;
                    }
                } else {
                    z9 = z8;
                }
                if (!qVar.G() || qVar.D()) {
                    z10 = z5 ? 1 : 0;
                } else {
                    z10 = z8;
                }
                if (!qVar.B() || z10) {
                    z11 = z5 ? 1 : 0;
                } else {
                    z11 = z8;
                }
                if (z9) {
                    r32 = z8;
                } else {
                    r32 = -1;
                }
                if (z10) {
                    iO = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).o(125.0f);
                } else if (z9) {
                    iO = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).o(48.0f);
                } else {
                    iO = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).o(100.0f);
                }
                int i15 = iO;
                if (in.swiggy.android.dish.dishviewmodels.s.T(qVar) || (observableField2.e() == null && !(CollectionsKt.firstOrNull(observableArrayList) instanceof in.swiggy.android.discovery.splitpage.f))) {
                    z12 = z5 ? 1 : 0;
                } else {
                    z12 = z8;
                }
                if (!in.swiggy.android.dish.dishviewmodels.s.I(qVar) || !z12 || qVar.B() || z10 || qVar.z() || o0Var.w4.e()) {
                    z13 = z8;
                } else {
                    z13 = z5 ? 1 : 0;
                }
                if (z9 && apiSource == ApiSource.Filters) {
                    arrayList2 = new ArrayList();
                    for (Object obj12 : observableArrayList) {
                        if (obj12 instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) {
                            arrayList2.add(obj12);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        o0Var.U4();
                        if (!observableArrayList.contains(o0Var.d4())) {
                            observableArrayList.add(o0Var.d4());
                        }
                    }
                }
                if (in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
                    numValueOf = Integer.valueOf(in.swiggy.android.pagination.e.ic_listing_im_footer);
                } else {
                    numValueOf = null;
                }
                zC5 = o0Var.c5();
                in.swiggy.android.pagination.d dVar = o0Var.p4;
                if (zC5) {
                    C5 = o0Var.C5();
                } else {
                    C5 = z8;
                }
                if (zC5) {
                    themeType = o0Var.s;
                    if (themeType == null) {
                        i6 = -1;
                    } else {
                        i6 = in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
                    }
                    if (i6 == z5) {
                        i7 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
                    } else if (i6 == 2) {
                        i7 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                    } else if (i6 != 3) {
                        i7 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
                    } else {
                        i7 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                    }
                    r33 = i7;
                } else {
                    r33 = z8;
                }
                in.swiggy.android.pagination.d.e(dVar, z13, null, C5, numValueOf, null, z11, i15, r32, r33, 18);
                if (o0Var.y2) {
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(o0Var), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$populateViewModels$$inlined$uiScope$1(null, o0Var, apiSource, lVar), 2);
                }
                if (z || o0Var.S2 > 2 || !qVar.z()) {
                    return;
                }
                o0Var.H4().j();
                return;
            }
            z22 = true;
            z22 = z22;
            if (z2) {
                break;
            }
            listI2.getClass();
            list = listI2;
            if (list instanceof Collection) {
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (in.swiggy.android.dovoucher.utils.c.a((ListingCardEntity) it.next())) {
                            arrayList = new ArrayList(listI2.size());
                            ref$ObjectRef = new Ref$ObjectRef();
                            while (r5.hasNext()) {
                                gridEntity2 = (GridEntity) ref$ObjectRef.f87429a;
                                if (listingCardEntity7 instanceof GridEntity) {
                                    kVar2 = kVarC;
                                    if (gridEntity2 != null) {
                                        arrayList.add(gridEntity2);
                                    }
                                    arrayList.add(listingCardEntity7);
                                    gridEntityCopy$default = null;
                                } else {
                                    kVar2 = kVarC;
                                    if (gridEntity2 != null) {
                                        arrayList.add(gridEntity2);
                                    }
                                    arrayList.add(listingCardEntity7);
                                    gridEntityCopy$default = null;
                                }
                                ref$ObjectRef.f87429a = gridEntityCopy$default;
                                kVarC = kVar2;
                            }
                            kVar = kVarC;
                            gridEntity = (GridEntity) ref$ObjectRef.f87429a;
                            if (gridEntity != null) {
                                arrayList.add(gridEntity);
                            }
                            listI2 = arrayList;
                            z4 = z22;
                            break;
                        }
                    }
                }
            } else {
                it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (in.swiggy.android.dovoucher.utils.c.a((ListingCardEntity) it.next())) {
                            arrayList = new ArrayList(listI2.size());
                            ref$ObjectRef = new Ref$ObjectRef();
                            while (r5.hasNext()) {
                                gridEntity2 = (GridEntity) ref$ObjectRef.f87429a;
                                if (listingCardEntity7 instanceof GridEntity) {
                                    kVar2 = kVarC;
                                    if (gridEntity2 != null) {
                                        arrayList.add(gridEntity2);
                                    }
                                    arrayList.add(listingCardEntity7);
                                    gridEntityCopy$default = null;
                                } else {
                                    kVar2 = kVarC;
                                    if (gridEntity2 != null) {
                                        arrayList.add(gridEntity2);
                                    }
                                    arrayList.add(listingCardEntity7);
                                    gridEntityCopy$default = null;
                                }
                                ref$ObjectRef.f87429a = gridEntityCopy$default;
                                kVarC = kVar2;
                            }
                            kVar = kVarC;
                            gridEntity = (GridEntity) ref$ObjectRef.f87429a;
                            if (gridEntity != null) {
                                arrayList.add(gridEntity);
                            }
                            listI2 = arrayList;
                            z4 = z22;
                            break;
                        }
                    }
                }
            }
            kVar3 = kVar;
            i3 = -1;
            r22 = z4;
            while (r24.hasNext()) {
                o0Var.v3++;
                if (listingCardEntity8 instanceof GridEntity) {
                    gridEntity4 = (GridEntity) listingCardEntity8;
                    if (gridEntity4.getData().getWidgetItem() instanceof in.swiggy.android.tejas.feature.menu.offer.model.a) {
                        RequestContextMetadata contextMetadata3 = gridEntity4.getContextMetadata();
                        int rows2 = gridEntity4.getData().getLayout().getRows();
                        int columns2 = gridEntity4.getData().getLayout().getColumns();
                        if (((in.swiggy.android.commons.utils.contextservice.b) cVar2).H()) {
                            autoscrollConfig = null;
                        } else {
                            autoscrollConfig = new AutoscrollConfig(true, 2, 2, null, 8, null);
                        }
                        GridLayout gridLayout2 = new GridLayout(rows2, columns2, true, true, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, gridEntity4.getData().getLayout().getWidgetPadding(), null, gridEntity4.getData().getLayout().getContainerStyle(), null, false, null, autoscrollConfig, gridEntity4.getData().getLayout().getBackgroundColor(), null, null, null, null, null, null, null, null, null, null, 16746624, null);
                        CardGrid data3 = gridEntity4.getData();
                        GridEntity gridEntity7 = new GridEntity(data3.copy((16382 & 1) != 0 ? data3.header : null, (16382 & 2) != 0 ? data3.layout : gridLayout2, (16382 & 4) != 0 ? data3.widgetItem : null, (16382 & 8) != 0 ? data3.id : null, (16382 & 16) != 0 ? data3.footer : null, (16382 & 32) != 0 ? data3.type : null, (16382 & 64) != 0 ? data3.isMenuVisitable : false, (16382 & 128) != 0 ? data3.analytics : null, (16382 & 256) != 0 ? data3.animationConfig : null, (16382 & 512) != 0 ? data3.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data3.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data3.entityType : null, (16382 & 4096) != 0 ? data3.frequencyCapping : null, (16382 & 8192) != 0 ? data3.entityId : null), gridEntity4.getWidgetId(), null, null, null, false, null, null, null, 508, null);
                        gridEntity7.setContextMetadata(contextMetadata3);
                        listingCardEntity2 = gridEntity7;
                    } else {
                        listingCardEntity2 = listingCardEntity8;
                    }
                } else {
                    listingCardEntity2 = listingCardEntity8;
                }
                if (in.swiggy.android.dish.dishviewmodels.s.I(qVar2)) {
                    boolean zR3 = ((in.swiggy.android.discovery.datamanager.c) o0Var.v4()).r();
                    Z2 = com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) o0Var.Z3().get())).a());
                    iFeatureFlags.getClass();
                    if (Z2) {
                        z19 = r22 == true ? 1 : 0;
                        z18 = false;
                    } else {
                        z18 = false;
                        if (com.facebook.appevents.j.O(iFeatureFlags.getValue("and_dineout_scenes_revamp_enabled_v2"), false)) {
                            z19 = false;
                        } else {
                            z19 = false;
                        }
                    }
                    if (!z19) {
                    }
                    if (listingCardEntity2 instanceof ClusterCardContainerEntity) {
                        if (str == null) {
                            strC = (String) o0Var.E3.get("metainfo");
                            if (strC != null) {
                                strC = null;
                            } else {
                                strC = null;
                            }
                            if (strC == null) {
                                strC = null;
                            }
                        } else {
                            strC = str;
                        }
                        if (strC != null) {
                            clusterCardContainerEntity = (ClusterCardContainerEntity) listingCardEntity2;
                            contextMetadata = clusterCardContainerEntity.getContextMetadata();
                            if (contextMetadata == null) {
                                RequestContextMetadata requestContextMetadata3 = new RequestContextMetadata("", null, null, null, 12, null);
                                clusterCardContainerEntity.setContextMetadata(requestContextMetadata3);
                                contextMetadata = requestContextMetadata3;
                            }
                            contextMetadata.getMetaData().put("metainfo", strC);
                        }
                    }
                    ref$ObjectRef2 = new Ref$ObjectRef();
                    if (listingCardEntity2 instanceof ContainerWithElementsV2Entity) {
                        aVarB = o0Var.c4((ContainerWithElementsV2Entity) listingCardEntity2, o0Var.v3);
                        i8 = i3;
                        observableArrayList2 = observableArrayList4;
                        arrayList3 = arrayList8;
                        iScrollAnchor = listingCardEntity2;
                    } else {
                        map = new HashMap();
                        if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) {
                            map.put("is_gifting_page", "true");
                        }
                        if (in.swiggy.android.dish.dishviewmodels.s.R(qVar2)) {
                            strF = o0Var.I4().f(StoreType.PRIMARY);
                            if (strF == null) {
                                strF = "";
                            }
                            map.put("storeId", strF);
                        }
                        strE = qVar2.e();
                        if (StringsKt.T(strE)) {
                            strE = null;
                        }
                        if (strE != null) {
                            map.put("collection_id", strE);
                        }
                        mapB4 = o0Var.w4().b4();
                        if (mapB4 != null) {
                            map.putAll(mapB4);
                        }
                        in.swiggy.android.viewmodelfactoryutils.l lVar5 = (in.swiggy.android.viewmodelfactoryutils.l) o0Var.M4().get();
                        int i16 = o0Var.v3;
                        ObservableArrayList observableArrayList7 = o0Var.f42916l;
                        BusinessLine businessLineC4 = qVar2.c();
                        i8 = i3;
                        observableArrayList2 = observableArrayList4;
                        e0 e0Var3 = new e0(o0Var, 28);
                        arrayList3 = arrayList8;
                        if (map.isEmpty()) {
                            map2 = map;
                        } else {
                            map2 = null;
                        }
                        aVarC = lVar5.c(i16, listingCardEntity2, observableArrayList7, map4, businessLineC4, e0Var3, map2);
                        listingCardEntity3 = listingCardEntity2;
                        if (aVarC == null) {
                            Object obj13 = o0Var.N4().get();
                            obj13.getClass();
                            in.swiggy.android.listingkit.widgets.c cVar6 = (in.swiggy.android.listingkit.widgets.c) obj13;
                            int i17 = o0Var.v3;
                            if (map.isEmpty()) {
                                map3 = map;
                            } else {
                                map3 = null;
                            }
                            businessLineC = qVar2.c();
                            if (businessLineC == BusinessLine.Dineout) {
                                businessLine = businessLineC;
                            } else {
                                businessLine = null;
                            }
                            aVarB = in.swiggy.android.listingkit.widgets.c.b(cVar6, i17, listingCardEntity3, map3, null, null, businessLine, 24);
                            iScrollAnchor = listingCardEntity3;
                        } else {
                            iScrollAnchor = listingCardEntity3;
                            aVarB = aVarC;
                        }
                    }
                    ref$ObjectRef2.f87429a = aVarB;
                    if (aVarB instanceof in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k) {
                        o0Var.D2.f(aVarB);
                        ((in.swiggy.android.mvvm.base.a) ref$ObjectRef2.f87429a).init();
                        obj = null;
                        ref$ObjectRef2.f87429a = null;
                    } else {
                        obj = null;
                    }
                    obj2 = ref$ObjectRef2.f87429a;
                    if (obj2 instanceof in.swiggy.android.discovery.viewmodels.y) {
                        if (observableField.b == null) {
                            observableField.f(obj2);
                            yVar = (in.swiggy.android.discovery.viewmodels.y) observableField.b;
                            if (yVar != null) {
                                listingCardEntity4 = listingCardEntity8;
                                arrayList4 = arrayList3;
                                ref$ObjectRef3 = ref$ObjectRef2;
                                yVar.i3 = new DiscoveryListingUseCase$populateViewModels$3$4$1(0, o0Var, o0.class, "onFacetClicked", "onFacetClicked()V", 0);
                            } else {
                                arrayList4 = arrayList3;
                                listingCardEntity4 = listingCardEntity8;
                                ref$ObjectRef3 = ref$ObjectRef2;
                            }
                        } else {
                            arrayList4 = arrayList3;
                            listingCardEntity4 = listingCardEntity8;
                            ref$ObjectRef3 = ref$ObjectRef2;
                        }
                        o0Var.t3.f(r22);
                        o0Var.u3.f(r22);
                        ref$ObjectRef3.f87429a = null;
                        r13 = r22;
                    } else {
                        arrayList4 = arrayList3;
                        qVar2 = qVar2;
                        listingCardEntity4 = listingCardEntity8;
                        observableField = observableField;
                        r13 = r22 == true ? 1 : 0;
                        i8 = i8;
                        ref$ObjectRef3 = ref$ObjectRef2;
                    }
                    if (ref$ObjectRef3.f87429a instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                        it5 = observableArrayList2.iterator();
                        do {
                            if (it5.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it5.next();
                        } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a));
                        if (next instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                            aVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) next;
                        } else {
                            aVar2 = null;
                        }
                        if (aVar2 != null) {
                            aVar2.f46811j = new DiscoveryListingUseCase$populateViewModels$3$5(2, o0Var, o0.class, "onCouponsTabSelected", "onCouponsTabSelected(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;I)V", 0);
                            ref$ObjectRef3.f87429a = null;
                            o0Var = this;
                        } else {
                            o0Var = this;
                            ((in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) ref$ObjectRef3.f87429a).f46811j = new DiscoveryListingUseCase$populateViewModels$3$6(2, o0Var, o0.class, "onCouponsTabSelected", "onCouponsTabSelected(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;I)V", 0);
                        }
                    }
                    if (ref$ObjectRef3.f87429a instanceof in.swiggy.android.widget.item.label.kit.a) {
                        it4 = observableArrayList2.iterator();
                        while (it4.hasNext()) {
                            if (((in.swiggy.android.mvvm.base.a) it4.next()) instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                                ref$ObjectRef3.f87429a = null;
                                break;
                            }
                        }
                    }
                    obj3 = ref$ObjectRef3.f87429a;
                    if (obj3 instanceof in.swiggy.android.clusterwidget.k) {
                        kVar5 = (in.swiggy.android.clusterwidget.k) obj3;
                        if (kVar5.C != CardListType.MASTHEAD) {
                            kVar6 = null;
                        } else {
                            kVar6 = kVar3;
                        }
                        if (!o0Var.R4(kVar5, kVar6, (in.swiggy.android.tejas.feature.listing.l) hVar.c())) {
                            ref$ObjectRef3.f87429a = null;
                        }
                        kVar3 = kVar6;
                        z17 = z16;
                        observableArrayList3 = observableArrayList2;
                    } else if (obj3 instanceof in.swiggy.android.discovery.viewmodels.e) {
                        observableArrayList3 = observableArrayList2;
                        z17 = z16;
                    } else {
                        observableArrayList3 = observableArrayList2;
                        z17 = z16;
                    }
                    aVar = (in.swiggy.android.mvvm.base.a) ref$ObjectRef3.f87429a;
                    if (aVar != null) {
                        listingCardEntity5 = listingCardEntity4;
                        if (listingCardEntity5 instanceof GridEntity) {
                            gridEntity3 = (GridEntity) listingCardEntity5;
                            if (gridEntity3.getData().getWidgetItem() instanceof GridImageSection) {
                                widgetItem = gridEntity3.getData().getWidgetItem();
                                widgetItem.getClass();
                                if (((GridImageSection) widgetItem).getType() == ImageWidgetType.IMAGE_WITH_TEXT_AND_SELECTION) {
                                    r3 = r13;
                                } else {
                                    r3 = 0;
                                }
                            } else {
                                r3 = 0;
                            }
                        } else {
                            r3 = 0;
                        }
                        if (r3 != 0) {
                            o0Var.x3 = o0Var.w3 + r13;
                        }
                        if (aVar instanceof in.swiggy.android.mxn.feature.container.f) {
                            ((in.swiggy.android.mxn.feature.container.f) aVar).w = new e0(o0Var, 29);
                        }
                        if (aVar instanceof in.swiggy.android.mxn.feature.habitforming.b) {
                            ((in.swiggy.android.mxn.feature.habitforming.b) aVar).J = jVar;
                        }
                        y0Var = o0Var.f42909e;
                        if (y0Var != null) {
                            kVar4 = (in.swiggy.android.discovery.pageviewmodels.k) y0Var;
                            listingCardEntity5.getClass();
                            oVar = kVar4.O3;
                            if (oVar != null) {
                                boolValueOf = Boolean.valueOf(oVar.p4(kVar4.O4(), listingCardEntity5));
                            } else {
                                boolValueOf = null;
                            }
                            zE = Intrinsics.e(boolValueOf, Boolean.FALSE);
                        } else {
                            zE = false;
                        }
                        if (zE) {
                            arrayList5 = arrayList4;
                        } else {
                            arrayList5 = arrayList4;
                        }
                        o0Var.o4().T3(listingCardEntity5);
                        com.google.android.gms.ads.y.S(o0Var, aVar);
                    } else {
                        arrayList5 = arrayList4;
                    }
                    if (ref$ObjectRef3.f87429a instanceof in.swiggy.android.widget.primaryfilters.b) {
                        ((u1) o0Var.E.getF87262a()).f42982e = r13;
                        o0Var.X3((in.swiggy.android.widget.primaryfilters.b) ref$ObjectRef3.f87429a);
                        if (o0Var.R3 == -1) {
                            o0Var.R3 = observableArrayList3.size();
                        }
                    }
                    arrayList8 = arrayList5;
                    r22 = r13;
                    observableField = observableField;
                    qVar2 = qVar2;
                    observableArrayList4 = observableArrayList3;
                    i3 = i8;
                }
                z16 = r22 == true ? 1 : 0;
                if (listingCardEntity2 instanceof ClusterCardContainerEntity) {
                    if (str == null) {
                        strC = (String) o0Var.E3.get("metainfo");
                        if (strC != null) {
                            strC = null;
                        } else {
                            strC = null;
                        }
                        if (strC == null) {
                            strC = null;
                        }
                    } else {
                        strC = str;
                    }
                    if (strC != null) {
                        clusterCardContainerEntity = (ClusterCardContainerEntity) listingCardEntity2;
                        contextMetadata = clusterCardContainerEntity.getContextMetadata();
                        if (contextMetadata == null) {
                            RequestContextMetadata requestContextMetadata4 = new RequestContextMetadata("", null, null, null, 12, null);
                            clusterCardContainerEntity.setContextMetadata(requestContextMetadata4);
                            contextMetadata = requestContextMetadata4;
                        }
                        contextMetadata.getMetaData().put("metainfo", strC);
                    }
                }
                ref$ObjectRef2 = new Ref$ObjectRef();
                if (listingCardEntity2 instanceof ContainerWithElementsV2Entity) {
                    aVarB = o0Var.c4((ContainerWithElementsV2Entity) listingCardEntity2, o0Var.v3);
                    i8 = i3;
                    observableArrayList2 = observableArrayList4;
                    arrayList3 = arrayList8;
                    iScrollAnchor = listingCardEntity2;
                } else {
                    map = new HashMap();
                    if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) {
                        map.put("is_gifting_page", "true");
                    }
                    if (in.swiggy.android.dish.dishviewmodels.s.R(qVar2)) {
                        strF = o0Var.I4().f(StoreType.PRIMARY);
                        if (strF == null) {
                            strF = "";
                        }
                        map.put("storeId", strF);
                    }
                    strE = qVar2.e();
                    if (StringsKt.T(strE)) {
                        strE = null;
                    }
                    if (strE != null) {
                        map.put("collection_id", strE);
                    }
                    mapB4 = o0Var.w4().b4();
                    if (mapB4 != null) {
                        map.putAll(mapB4);
                    }
                    in.swiggy.android.viewmodelfactoryutils.l lVar6 = (in.swiggy.android.viewmodelfactoryutils.l) o0Var.M4().get();
                    int i18 = o0Var.v3;
                    ObservableArrayList observableArrayList8 = o0Var.f42916l;
                    BusinessLine businessLineC5 = qVar2.c();
                    i8 = i3;
                    observableArrayList2 = observableArrayList4;
                    e0 e0Var4 = new e0(o0Var, 28);
                    arrayList3 = arrayList8;
                    if (map.isEmpty()) {
                        map2 = map;
                    } else {
                        map2 = null;
                    }
                    aVarC = lVar6.c(i18, listingCardEntity2, observableArrayList8, map4, businessLineC5, e0Var4, map2);
                    listingCardEntity3 = listingCardEntity2;
                    if (aVarC == null) {
                        Object obj14 = o0Var.N4().get();
                        obj14.getClass();
                        in.swiggy.android.listingkit.widgets.c cVar7 = (in.swiggy.android.listingkit.widgets.c) obj14;
                        int i19 = o0Var.v3;
                        if (map.isEmpty()) {
                            map3 = map;
                        } else {
                            map3 = null;
                        }
                        businessLineC = qVar2.c();
                        if (businessLineC == BusinessLine.Dineout) {
                            businessLine = businessLineC;
                        } else {
                            businessLine = null;
                        }
                        aVarB = in.swiggy.android.listingkit.widgets.c.b(cVar7, i19, listingCardEntity3, map3, null, null, businessLine, 24);
                        iScrollAnchor = listingCardEntity3;
                    } else {
                        iScrollAnchor = listingCardEntity3;
                        aVarB = aVarC;
                    }
                }
                ref$ObjectRef2.f87429a = aVarB;
                if (aVarB instanceof in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k) {
                    o0Var.D2.f(aVarB);
                    ((in.swiggy.android.mvvm.base.a) ref$ObjectRef2.f87429a).init();
                    obj = null;
                    ref$ObjectRef2.f87429a = null;
                } else {
                    obj = null;
                }
                obj2 = ref$ObjectRef2.f87429a;
                if (obj2 instanceof in.swiggy.android.discovery.viewmodels.y) {
                    if (observableField.b == null) {
                        observableField.f(obj2);
                        yVar = (in.swiggy.android.discovery.viewmodels.y) observableField.b;
                        if (yVar != null) {
                            listingCardEntity4 = listingCardEntity8;
                            arrayList4 = arrayList3;
                            ref$ObjectRef3 = ref$ObjectRef2;
                            yVar.i3 = new DiscoveryListingUseCase$populateViewModels$3$4$1(0, o0Var, o0.class, "onFacetClicked", "onFacetClicked()V", 0);
                        } else {
                            arrayList4 = arrayList3;
                            listingCardEntity4 = listingCardEntity8;
                            ref$ObjectRef3 = ref$ObjectRef2;
                        }
                    } else {
                        arrayList4 = arrayList3;
                        listingCardEntity4 = listingCardEntity8;
                        ref$ObjectRef3 = ref$ObjectRef2;
                    }
                    o0Var.t3.f(r22);
                    o0Var.u3.f(r22);
                    ref$ObjectRef3.f87429a = null;
                    r13 = r22;
                } else {
                    arrayList4 = arrayList3;
                    qVar2 = qVar2;
                    listingCardEntity4 = listingCardEntity8;
                    observableField = observableField;
                    r13 = r22 == true ? 1 : 0;
                    i8 = i8;
                    ref$ObjectRef3 = ref$ObjectRef2;
                }
                if (ref$ObjectRef3.f87429a instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                    it5 = observableArrayList2.iterator();
                    do {
                        if (it5.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it5.next();
                    } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a));
                    if (next instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                        aVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) next;
                    } else {
                        aVar2 = null;
                    }
                    if (aVar2 != null) {
                        aVar2.f46811j = new DiscoveryListingUseCase$populateViewModels$3$5(2, o0Var, o0.class, "onCouponsTabSelected", "onCouponsTabSelected(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;I)V", 0);
                        ref$ObjectRef3.f87429a = null;
                        o0Var = this;
                    } else {
                        o0Var = this;
                        ((in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) ref$ObjectRef3.f87429a).f46811j = new DiscoveryListingUseCase$populateViewModels$3$6(2, o0Var, o0.class, "onCouponsTabSelected", "onCouponsTabSelected(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;I)V", 0);
                    }
                }
                if (ref$ObjectRef3.f87429a instanceof in.swiggy.android.widget.item.label.kit.a) {
                    it4 = observableArrayList2.iterator();
                    while (it4.hasNext()) {
                        if (((in.swiggy.android.mvvm.base.a) it4.next()) instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                            ref$ObjectRef3.f87429a = null;
                            break;
                        }
                    }
                }
                obj3 = ref$ObjectRef3.f87429a;
                if (obj3 instanceof in.swiggy.android.clusterwidget.k) {
                    kVar5 = (in.swiggy.android.clusterwidget.k) obj3;
                    if (kVar5.C != CardListType.MASTHEAD) {
                        kVar6 = null;
                    } else {
                        kVar6 = kVar3;
                    }
                    if (!o0Var.R4(kVar5, kVar6, (in.swiggy.android.tejas.feature.listing.l) hVar.c())) {
                        ref$ObjectRef3.f87429a = null;
                    }
                    kVar3 = kVar6;
                    z17 = z16;
                    observableArrayList3 = observableArrayList2;
                } else if (obj3 instanceof in.swiggy.android.discovery.viewmodels.e) {
                    observableArrayList3 = observableArrayList2;
                    z17 = z16;
                } else {
                    observableArrayList3 = observableArrayList2;
                    z17 = z16;
                }
                aVar = (in.swiggy.android.mvvm.base.a) ref$ObjectRef3.f87429a;
                if (aVar != null) {
                    listingCardEntity5 = listingCardEntity4;
                    if (listingCardEntity5 instanceof GridEntity) {
                        gridEntity3 = (GridEntity) listingCardEntity5;
                        if (gridEntity3.getData().getWidgetItem() instanceof GridImageSection) {
                            widgetItem = gridEntity3.getData().getWidgetItem();
                            widgetItem.getClass();
                            if (((GridImageSection) widgetItem).getType() == ImageWidgetType.IMAGE_WITH_TEXT_AND_SELECTION) {
                                r3 = r13;
                            } else {
                                r3 = 0;
                            }
                        } else {
                            r3 = 0;
                        }
                    } else {
                        r3 = 0;
                    }
                    if (r3 != 0) {
                        o0Var.x3 = o0Var.w3 + r13;
                    }
                    if (aVar instanceof in.swiggy.android.mxn.feature.container.f) {
                        ((in.swiggy.android.mxn.feature.container.f) aVar).w = new e0(o0Var, 29);
                    }
                    if (aVar instanceof in.swiggy.android.mxn.feature.habitforming.b) {
                        ((in.swiggy.android.mxn.feature.habitforming.b) aVar).J = jVar;
                    }
                    y0Var = o0Var.f42909e;
                    if (y0Var != null) {
                        kVar4 = (in.swiggy.android.discovery.pageviewmodels.k) y0Var;
                        listingCardEntity5.getClass();
                        oVar = kVar4.O3;
                        if (oVar != null) {
                            boolValueOf = Boolean.valueOf(oVar.p4(kVar4.O4(), listingCardEntity5));
                        } else {
                            boolValueOf = null;
                        }
                        zE = Intrinsics.e(boolValueOf, Boolean.FALSE);
                    } else {
                        zE = false;
                    }
                    if (zE) {
                        arrayList5 = arrayList4;
                    } else {
                        arrayList5 = arrayList4;
                    }
                    o0Var.o4().T3(listingCardEntity5);
                    com.google.android.gms.ads.y.S(o0Var, aVar);
                } else {
                    arrayList5 = arrayList4;
                }
                if (ref$ObjectRef3.f87429a instanceof in.swiggy.android.widget.primaryfilters.b) {
                    ((u1) o0Var.E.getF87262a()).f42982e = r13;
                    o0Var.X3((in.swiggy.android.widget.primaryfilters.b) ref$ObjectRef3.f87429a);
                    if (o0Var.R3 == -1) {
                        o0Var.R3 = observableArrayList3.size();
                    }
                }
                arrayList8 = arrayList5;
                r22 = r13;
                observableField = observableField;
                qVar2 = qVar2;
                observableArrayList4 = observableArrayList3;
                i3 = i8;
            }
            int i110 = i3;
            observableArrayList = observableArrayList4;
            qVar = qVar2;
            ArrayList arrayList10 = arrayList8;
            z5 = r22 == true ? 1 : 0;
            if (in.swiggy.android.dish.dishviewmodels.s.G(qVar)) {
                m1 m1VarT5 = o0Var.t4();
                str2 = o0Var.p4.f61615l;
                if (str2 != null) {
                    z15 = z5 ? 1 : 0;
                } else {
                    z15 = z5 ? 1 : 0;
                }
                m1VarT5.b(z15);
            }
            listI = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
            if (!(listI instanceof Collection)) {
                it2 = listI.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z7 = false;
                        break;
                    }
                    listingCardEntity = (ListingCardEntity) it2.next();
                    if (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) {
                        z6 = z5 ? 1 : 0;
                    } else {
                        z6 = z5 ? 1 : 0;
                    }
                    if (z6) {
                        z7 = z5 ? 1 : 0;
                        break;
                    }
                }
            } else {
                it2 = listI.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z7 = false;
                        break;
                    }
                    listingCardEntity = (ListingCardEntity) it2.next();
                    if (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) {
                        z6 = z5 ? 1 : 0;
                    } else {
                        z6 = z5 ? 1 : 0;
                    }
                    if (z6) {
                        z7 = z5 ? 1 : 0;
                        break;
                    }
                }
            }
            if (z7) {
                ObservableBoolean observableBoolean2 = o0Var.H4().r;
                observableBoolean2.f(z5);
                observableBoolean2.b();
            }
            o0Var.G2.f(i110);
            it3 = observableArrayList.iterator();
            i4 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    i5 = -1;
                    break;
                } else {
                    if (((in.swiggy.android.mvvm.base.a) it3.next()) instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) {
                        i5 = i4;
                        break;
                    }
                    i4++;
                }
            }
            if (i5 != -1) {
                Object obj15 = observableArrayList.get(i5);
                obj15.getClass();
                z8 = false;
                ((in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) obj15).S3(false);
            } else {
                z8 = false;
            }
            listIterator = observableArrayList.listIterator(observableArrayList.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (((in.swiggy.android.mvvm.base.a) listIterator.previous()) instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                } else {
                    iNextIndex = -1;
                    break;
                }
            }
            if (iNextIndex != -1) {
                Object obj16 = observableArrayList.get(iNextIndex);
                obj16.getClass();
                ((in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) obj16).S3(z5);
            }
            o0Var.w4().T3(i2, arrayList10);
            if (in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
                o0Var.o5();
            }
            in.swiggy.android.searchresults.e.a(observableArrayList, o0Var.y4(), null, new in.swiggy.android.commonapp.navigator.d(15));
            if (qVar.k() == DiscoveryType.LANDING) {
                o0Var.i4.f(((v0) o0Var.U3.getF87262a()).q);
            }
            o0Var.I3.f(o0Var.y2);
            if (in.swiggy.android.dish.dishviewmodels.s.I(qVar)) {
                boolean zR4 = ((in.swiggy.android.discovery.datamanager.c) o0Var.v4()).r();
                Z = com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) o0Var.Z3().get())).a());
                iFeatureFlags.getClass();
                if (Z) {
                    z14 = z5 ? 1 : 0;
                } else {
                    z14 = z8;
                }
                if (z14) {
                    z9 = z5 ? 1 : 0;
                } else {
                    z9 = z8;
                }
            } else {
                z9 = z8;
            }
            if (qVar.G()) {
                z10 = z5 ? 1 : 0;
            } else {
                z10 = z5 ? 1 : 0;
            }
            if (qVar.B()) {
                z11 = z5 ? 1 : 0;
            } else {
                z11 = z5 ? 1 : 0;
            }
            if (z9) {
                r32 = z8;
            } else {
                r32 = -1;
            }
            if (z10) {
                iO = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).o(125.0f);
            } else if (z9) {
                iO = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).o(48.0f);
            } else {
                iO = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).o(100.0f);
            }
            int i111 = iO;
            if (in.swiggy.android.dish.dishviewmodels.s.T(qVar)) {
                z12 = z5 ? 1 : 0;
            } else {
                z12 = z5 ? 1 : 0;
            }
            if (in.swiggy.android.dish.dishviewmodels.s.I(qVar)) {
                z13 = z8;
            } else {
                z13 = z8;
            }
            if (z9) {
                arrayList2 = new ArrayList();
                while (r3.hasNext()) {
                    if (obj12 instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) {
                        arrayList2.add(obj12);
                    }
                }
                if (arrayList2.isEmpty()) {
                    o0Var.U4();
                    if (!observableArrayList.contains(o0Var.d4())) {
                        observableArrayList.add(o0Var.d4());
                    }
                }
            }
            if (in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
                numValueOf = Integer.valueOf(in.swiggy.android.pagination.e.ic_listing_im_footer);
            } else {
                numValueOf = null;
            }
            zC5 = o0Var.c5();
            in.swiggy.android.pagination.d dVar2 = o0Var.p4;
            if (zC5) {
                C5 = o0Var.C5();
            } else {
                C5 = z8;
            }
            if (zC5) {
                themeType = o0Var.s;
                if (themeType == null) {
                    i6 = -1;
                } else {
                    i6 = in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
                }
                if (i6 == z5) {
                    i7 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
                } else if (i6 == 2) {
                    i7 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                } else if (i6 != 3) {
                    i7 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
                } else {
                    i7 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                }
                r33 = i7;
            } else {
                r33 = z8;
            }
            in.swiggy.android.pagination.d.e(dVar2, z13, null, C5, numValueOf, null, z11, i111, r32, r33, 18);
            if (o0Var.y2) {
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(o0Var), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$populateViewModels$$inlined$uiScope$1(null, o0Var, apiSource, lVar), 2);
            }
            if (z) {
            }
        }
        z22 = true;
        kVar = kVarC;
        z4 = z22;
        kVar3 = kVar;
        i3 = -1;
        r22 = z4;
        while (r24.hasNext()) {
            o0Var.v3++;
            if (listingCardEntity8 instanceof GridEntity) {
                gridEntity4 = (GridEntity) listingCardEntity8;
                if (gridEntity4.getData().getWidgetItem() instanceof in.swiggy.android.tejas.feature.menu.offer.model.a) {
                    RequestContextMetadata contextMetadata4 = gridEntity4.getContextMetadata();
                    int rows3 = gridEntity4.getData().getLayout().getRows();
                    int columns3 = gridEntity4.getData().getLayout().getColumns();
                    if (((in.swiggy.android.commons.utils.contextservice.b) cVar2).H()) {
                        autoscrollConfig = null;
                    } else {
                        autoscrollConfig = new AutoscrollConfig(true, 2, 2, null, 8, null);
                    }
                    GridLayout gridLayout3 = new GridLayout(rows3, columns3, true, true, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, gridEntity4.getData().getLayout().getWidgetPadding(), null, gridEntity4.getData().getLayout().getContainerStyle(), null, false, null, autoscrollConfig, gridEntity4.getData().getLayout().getBackgroundColor(), null, null, null, null, null, null, null, null, null, null, 16746624, null);
                    CardGrid data4 = gridEntity4.getData();
                    GridEntity gridEntity8 = new GridEntity(data4.copy((16382 & 1) != 0 ? data4.header : null, (16382 & 2) != 0 ? data4.layout : gridLayout3, (16382 & 4) != 0 ? data4.widgetItem : null, (16382 & 8) != 0 ? data4.id : null, (16382 & 16) != 0 ? data4.footer : null, (16382 & 32) != 0 ? data4.type : null, (16382 & 64) != 0 ? data4.isMenuVisitable : false, (16382 & 128) != 0 ? data4.analytics : null, (16382 & 256) != 0 ? data4.animationConfig : null, (16382 & 512) != 0 ? data4.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data4.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data4.entityType : null, (16382 & 4096) != 0 ? data4.frequencyCapping : null, (16382 & 8192) != 0 ? data4.entityId : null), gridEntity4.getWidgetId(), null, null, null, false, null, null, null, 508, null);
                    gridEntity8.setContextMetadata(contextMetadata4);
                    listingCardEntity2 = gridEntity8;
                } else {
                    listingCardEntity2 = listingCardEntity8;
                }
            } else {
                listingCardEntity2 = listingCardEntity8;
            }
            if (in.swiggy.android.dish.dishviewmodels.s.I(qVar2)) {
                boolean zR5 = ((in.swiggy.android.discovery.datamanager.c) o0Var.v4()).r();
                Z2 = com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) o0Var.Z3().get())).a());
                iFeatureFlags.getClass();
                if (Z2) {
                    z19 = r22 == true ? 1 : 0;
                    z18 = false;
                } else {
                    z18 = false;
                    if (com.facebook.appevents.j.O(iFeatureFlags.getValue("and_dineout_scenes_revamp_enabled_v2"), false)) {
                        z19 = false;
                    } else {
                        z19 = false;
                    }
                }
                if (!z19) {
                }
                if (listingCardEntity2 instanceof ClusterCardContainerEntity) {
                    if (str == null) {
                        strC = (String) o0Var.E3.get("metainfo");
                        if (strC != null) {
                            strC = null;
                        } else {
                            strC = null;
                        }
                        if (strC == null) {
                            strC = null;
                        }
                    } else {
                        strC = str;
                    }
                    if (strC != null) {
                        clusterCardContainerEntity = (ClusterCardContainerEntity) listingCardEntity2;
                        contextMetadata = clusterCardContainerEntity.getContextMetadata();
                        if (contextMetadata == null) {
                            RequestContextMetadata requestContextMetadata5 = new RequestContextMetadata("", null, null, null, 12, null);
                            clusterCardContainerEntity.setContextMetadata(requestContextMetadata5);
                            contextMetadata = requestContextMetadata5;
                        }
                        contextMetadata.getMetaData().put("metainfo", strC);
                    }
                }
                ref$ObjectRef2 = new Ref$ObjectRef();
                if (listingCardEntity2 instanceof ContainerWithElementsV2Entity) {
                    aVarB = o0Var.c4((ContainerWithElementsV2Entity) listingCardEntity2, o0Var.v3);
                    i8 = i3;
                    observableArrayList2 = observableArrayList4;
                    arrayList3 = arrayList8;
                    iScrollAnchor = listingCardEntity2;
                } else {
                    map = new HashMap();
                    if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) {
                        map.put("is_gifting_page", "true");
                    }
                    if (in.swiggy.android.dish.dishviewmodels.s.R(qVar2)) {
                        strF = o0Var.I4().f(StoreType.PRIMARY);
                        if (strF == null) {
                            strF = "";
                        }
                        map.put("storeId", strF);
                    }
                    strE = qVar2.e();
                    if (StringsKt.T(strE)) {
                        strE = null;
                    }
                    if (strE != null) {
                        map.put("collection_id", strE);
                    }
                    mapB4 = o0Var.w4().b4();
                    if (mapB4 != null) {
                        map.putAll(mapB4);
                    }
                    in.swiggy.android.viewmodelfactoryutils.l lVar7 = (in.swiggy.android.viewmodelfactoryutils.l) o0Var.M4().get();
                    int i112 = o0Var.v3;
                    ObservableArrayList observableArrayList9 = o0Var.f42916l;
                    BusinessLine businessLineC6 = qVar2.c();
                    i8 = i3;
                    observableArrayList2 = observableArrayList4;
                    e0 e0Var5 = new e0(o0Var, 28);
                    arrayList3 = arrayList8;
                    if (map.isEmpty()) {
                        map2 = map;
                    } else {
                        map2 = null;
                    }
                    aVarC = lVar7.c(i112, listingCardEntity2, observableArrayList9, map4, businessLineC6, e0Var5, map2);
                    listingCardEntity3 = listingCardEntity2;
                    if (aVarC == null) {
                        Object obj17 = o0Var.N4().get();
                        obj17.getClass();
                        in.swiggy.android.listingkit.widgets.c cVar8 = (in.swiggy.android.listingkit.widgets.c) obj17;
                        int i113 = o0Var.v3;
                        if (map.isEmpty()) {
                            map3 = map;
                        } else {
                            map3 = null;
                        }
                        businessLineC = qVar2.c();
                        if (businessLineC == BusinessLine.Dineout) {
                            businessLine = businessLineC;
                        } else {
                            businessLine = null;
                        }
                        aVarB = in.swiggy.android.listingkit.widgets.c.b(cVar8, i113, listingCardEntity3, map3, null, null, businessLine, 24);
                        iScrollAnchor = listingCardEntity3;
                    } else {
                        iScrollAnchor = listingCardEntity3;
                        aVarB = aVarC;
                    }
                }
                ref$ObjectRef2.f87429a = aVarB;
                if (aVarB instanceof in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k) {
                    o0Var.D2.f(aVarB);
                    ((in.swiggy.android.mvvm.base.a) ref$ObjectRef2.f87429a).init();
                    obj = null;
                    ref$ObjectRef2.f87429a = null;
                } else {
                    obj = null;
                }
                obj2 = ref$ObjectRef2.f87429a;
                if (obj2 instanceof in.swiggy.android.discovery.viewmodels.y) {
                    if (observableField.b == null) {
                        observableField.f(obj2);
                        yVar = (in.swiggy.android.discovery.viewmodels.y) observableField.b;
                        if (yVar != null) {
                            listingCardEntity4 = listingCardEntity8;
                            arrayList4 = arrayList3;
                            ref$ObjectRef3 = ref$ObjectRef2;
                            yVar.i3 = new DiscoveryListingUseCase$populateViewModels$3$4$1(0, o0Var, o0.class, "onFacetClicked", "onFacetClicked()V", 0);
                        } else {
                            arrayList4 = arrayList3;
                            listingCardEntity4 = listingCardEntity8;
                            ref$ObjectRef3 = ref$ObjectRef2;
                        }
                    } else {
                        arrayList4 = arrayList3;
                        listingCardEntity4 = listingCardEntity8;
                        ref$ObjectRef3 = ref$ObjectRef2;
                    }
                    o0Var.t3.f(r22);
                    o0Var.u3.f(r22);
                    ref$ObjectRef3.f87429a = null;
                    r13 = r22;
                } else {
                    arrayList4 = arrayList3;
                    qVar2 = qVar2;
                    listingCardEntity4 = listingCardEntity8;
                    observableField = observableField;
                    r13 = r22 == true ? 1 : 0;
                    i8 = i8;
                    ref$ObjectRef3 = ref$ObjectRef2;
                }
                if (ref$ObjectRef3.f87429a instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                    it5 = observableArrayList2.iterator();
                    do {
                        if (it5.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it5.next();
                    } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a));
                    if (next instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                        aVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) next;
                    } else {
                        aVar2 = null;
                    }
                    if (aVar2 != null) {
                        aVar2.f46811j = new DiscoveryListingUseCase$populateViewModels$3$5(2, o0Var, o0.class, "onCouponsTabSelected", "onCouponsTabSelected(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;I)V", 0);
                        ref$ObjectRef3.f87429a = null;
                        o0Var = this;
                    } else {
                        o0Var = this;
                        ((in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) ref$ObjectRef3.f87429a).f46811j = new DiscoveryListingUseCase$populateViewModels$3$6(2, o0Var, o0.class, "onCouponsTabSelected", "onCouponsTabSelected(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;I)V", 0);
                    }
                }
                if (ref$ObjectRef3.f87429a instanceof in.swiggy.android.widget.item.label.kit.a) {
                    it4 = observableArrayList2.iterator();
                    while (it4.hasNext()) {
                        if (((in.swiggy.android.mvvm.base.a) it4.next()) instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                            ref$ObjectRef3.f87429a = null;
                            break;
                        }
                    }
                }
                obj3 = ref$ObjectRef3.f87429a;
                if (obj3 instanceof in.swiggy.android.clusterwidget.k) {
                    kVar5 = (in.swiggy.android.clusterwidget.k) obj3;
                    if (kVar5.C != CardListType.MASTHEAD) {
                        kVar6 = null;
                    } else {
                        kVar6 = kVar3;
                    }
                    if (!o0Var.R4(kVar5, kVar6, (in.swiggy.android.tejas.feature.listing.l) hVar.c())) {
                        ref$ObjectRef3.f87429a = null;
                    }
                    kVar3 = kVar6;
                    z17 = z16;
                    observableArrayList3 = observableArrayList2;
                } else if (obj3 instanceof in.swiggy.android.discovery.viewmodels.e) {
                    observableArrayList3 = observableArrayList2;
                    z17 = z16;
                } else {
                    observableArrayList3 = observableArrayList2;
                    z17 = z16;
                }
                aVar = (in.swiggy.android.mvvm.base.a) ref$ObjectRef3.f87429a;
                if (aVar != null) {
                    listingCardEntity5 = listingCardEntity4;
                    if (listingCardEntity5 instanceof GridEntity) {
                        gridEntity3 = (GridEntity) listingCardEntity5;
                        if (gridEntity3.getData().getWidgetItem() instanceof GridImageSection) {
                            widgetItem = gridEntity3.getData().getWidgetItem();
                            widgetItem.getClass();
                            if (((GridImageSection) widgetItem).getType() == ImageWidgetType.IMAGE_WITH_TEXT_AND_SELECTION) {
                                r3 = r13;
                            } else {
                                r3 = 0;
                            }
                        } else {
                            r3 = 0;
                        }
                    } else {
                        r3 = 0;
                    }
                    if (r3 != 0) {
                        o0Var.x3 = o0Var.w3 + r13;
                    }
                    if (aVar instanceof in.swiggy.android.mxn.feature.container.f) {
                        ((in.swiggy.android.mxn.feature.container.f) aVar).w = new e0(o0Var, 29);
                    }
                    if (aVar instanceof in.swiggy.android.mxn.feature.habitforming.b) {
                        ((in.swiggy.android.mxn.feature.habitforming.b) aVar).J = jVar;
                    }
                    y0Var = o0Var.f42909e;
                    if (y0Var != null) {
                        kVar4 = (in.swiggy.android.discovery.pageviewmodels.k) y0Var;
                        listingCardEntity5.getClass();
                        oVar = kVar4.O3;
                        if (oVar != null) {
                            boolValueOf = Boolean.valueOf(oVar.p4(kVar4.O4(), listingCardEntity5));
                        } else {
                            boolValueOf = null;
                        }
                        zE = Intrinsics.e(boolValueOf, Boolean.FALSE);
                    } else {
                        zE = false;
                    }
                    if (zE) {
                        arrayList5 = arrayList4;
                    } else {
                        arrayList5 = arrayList4;
                    }
                    o0Var.o4().T3(listingCardEntity5);
                    com.google.android.gms.ads.y.S(o0Var, aVar);
                } else {
                    arrayList5 = arrayList4;
                }
                if (ref$ObjectRef3.f87429a instanceof in.swiggy.android.widget.primaryfilters.b) {
                    ((u1) o0Var.E.getF87262a()).f42982e = r13;
                    o0Var.X3((in.swiggy.android.widget.primaryfilters.b) ref$ObjectRef3.f87429a);
                    if (o0Var.R3 == -1) {
                        o0Var.R3 = observableArrayList3.size();
                    }
                }
                arrayList8 = arrayList5;
                r22 = r13;
                observableField = observableField;
                qVar2 = qVar2;
                observableArrayList4 = observableArrayList3;
                i3 = i8;
            }
            z16 = r22 == true ? 1 : 0;
            if (listingCardEntity2 instanceof ClusterCardContainerEntity) {
                if (str == null) {
                    strC = (String) o0Var.E3.get("metainfo");
                    if (strC != null) {
                        strC = null;
                    } else {
                        strC = null;
                    }
                    if (strC == null) {
                        strC = null;
                    }
                } else {
                    strC = str;
                }
                if (strC != null) {
                    clusterCardContainerEntity = (ClusterCardContainerEntity) listingCardEntity2;
                    contextMetadata = clusterCardContainerEntity.getContextMetadata();
                    if (contextMetadata == null) {
                        RequestContextMetadata requestContextMetadata6 = new RequestContextMetadata("", null, null, null, 12, null);
                        clusterCardContainerEntity.setContextMetadata(requestContextMetadata6);
                        contextMetadata = requestContextMetadata6;
                    }
                    contextMetadata.getMetaData().put("metainfo", strC);
                }
            }
            ref$ObjectRef2 = new Ref$ObjectRef();
            if (listingCardEntity2 instanceof ContainerWithElementsV2Entity) {
                aVarB = o0Var.c4((ContainerWithElementsV2Entity) listingCardEntity2, o0Var.v3);
                i8 = i3;
                observableArrayList2 = observableArrayList4;
                arrayList3 = arrayList8;
                iScrollAnchor = listingCardEntity2;
            } else {
                map = new HashMap();
                if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) {
                    map.put("is_gifting_page", "true");
                }
                if (in.swiggy.android.dish.dishviewmodels.s.R(qVar2)) {
                    strF = o0Var.I4().f(StoreType.PRIMARY);
                    if (strF == null) {
                        strF = "";
                    }
                    map.put("storeId", strF);
                }
                strE = qVar2.e();
                if (StringsKt.T(strE)) {
                    strE = null;
                }
                if (strE != null) {
                    map.put("collection_id", strE);
                }
                mapB4 = o0Var.w4().b4();
                if (mapB4 != null) {
                    map.putAll(mapB4);
                }
                in.swiggy.android.viewmodelfactoryutils.l lVar8 = (in.swiggy.android.viewmodelfactoryutils.l) o0Var.M4().get();
                int i114 = o0Var.v3;
                ObservableArrayList observableArrayList10 = o0Var.f42916l;
                BusinessLine businessLineC7 = qVar2.c();
                i8 = i3;
                observableArrayList2 = observableArrayList4;
                e0 e0Var6 = new e0(o0Var, 28);
                arrayList3 = arrayList8;
                if (map.isEmpty()) {
                    map2 = map;
                } else {
                    map2 = null;
                }
                aVarC = lVar8.c(i114, listingCardEntity2, observableArrayList10, map4, businessLineC7, e0Var6, map2);
                listingCardEntity3 = listingCardEntity2;
                if (aVarC == null) {
                    Object obj18 = o0Var.N4().get();
                    obj18.getClass();
                    in.swiggy.android.listingkit.widgets.c cVar9 = (in.swiggy.android.listingkit.widgets.c) obj18;
                    int i115 = o0Var.v3;
                    if (map.isEmpty()) {
                        map3 = map;
                    } else {
                        map3 = null;
                    }
                    businessLineC = qVar2.c();
                    if (businessLineC == BusinessLine.Dineout) {
                        businessLine = businessLineC;
                    } else {
                        businessLine = null;
                    }
                    aVarB = in.swiggy.android.listingkit.widgets.c.b(cVar9, i115, listingCardEntity3, map3, null, null, businessLine, 24);
                    iScrollAnchor = listingCardEntity3;
                } else {
                    iScrollAnchor = listingCardEntity3;
                    aVarB = aVarC;
                }
            }
            ref$ObjectRef2.f87429a = aVarB;
            if (aVarB instanceof in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.k) {
                o0Var.D2.f(aVarB);
                ((in.swiggy.android.mvvm.base.a) ref$ObjectRef2.f87429a).init();
                obj = null;
                ref$ObjectRef2.f87429a = null;
            } else {
                obj = null;
            }
            obj2 = ref$ObjectRef2.f87429a;
            if (obj2 instanceof in.swiggy.android.discovery.viewmodels.y) {
                if (observableField.b == null) {
                    observableField.f(obj2);
                    yVar = (in.swiggy.android.discovery.viewmodels.y) observableField.b;
                    if (yVar != null) {
                        listingCardEntity4 = listingCardEntity8;
                        arrayList4 = arrayList3;
                        ref$ObjectRef3 = ref$ObjectRef2;
                        yVar.i3 = new DiscoveryListingUseCase$populateViewModels$3$4$1(0, o0Var, o0.class, "onFacetClicked", "onFacetClicked()V", 0);
                    } else {
                        arrayList4 = arrayList3;
                        listingCardEntity4 = listingCardEntity8;
                        ref$ObjectRef3 = ref$ObjectRef2;
                    }
                } else {
                    arrayList4 = arrayList3;
                    listingCardEntity4 = listingCardEntity8;
                    ref$ObjectRef3 = ref$ObjectRef2;
                }
                o0Var.t3.f(r22);
                o0Var.u3.f(r22);
                ref$ObjectRef3.f87429a = null;
                r13 = r22;
            } else {
                arrayList4 = arrayList3;
                qVar2 = qVar2;
                listingCardEntity4 = listingCardEntity8;
                observableField = observableField;
                r13 = r22 == true ? 1 : 0;
                i8 = i8;
                ref$ObjectRef3 = ref$ObjectRef2;
            }
            if (ref$ObjectRef3.f87429a instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                it5 = observableArrayList2.iterator();
                do {
                    if (it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a));
                if (next instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                    aVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) next;
                } else {
                    aVar2 = null;
                }
                if (aVar2 != null) {
                    aVar2.f46811j = new DiscoveryListingUseCase$populateViewModels$3$5(2, o0Var, o0.class, "onCouponsTabSelected", "onCouponsTabSelected(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;I)V", 0);
                    ref$ObjectRef3.f87429a = null;
                    o0Var = this;
                } else {
                    o0Var = this;
                    ((in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) ref$ObjectRef3.f87429a).f46811j = new DiscoveryListingUseCase$populateViewModels$3$6(2, o0Var, o0.class, "onCouponsTabSelected", "onCouponsTabSelected(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;I)V", 0);
                }
            }
            if (ref$ObjectRef3.f87429a instanceof in.swiggy.android.widget.item.label.kit.a) {
                it4 = observableArrayList2.iterator();
                while (it4.hasNext()) {
                    if (((in.swiggy.android.mvvm.base.a) it4.next()) instanceof in.swiggy.android.dodineoutwidgets.viewmodels.listing.a) {
                        ref$ObjectRef3.f87429a = null;
                        break;
                    }
                }
            }
            obj3 = ref$ObjectRef3.f87429a;
            if (obj3 instanceof in.swiggy.android.clusterwidget.k) {
                kVar5 = (in.swiggy.android.clusterwidget.k) obj3;
                if (kVar5.C != CardListType.MASTHEAD) {
                    kVar6 = null;
                } else {
                    kVar6 = kVar3;
                }
                if (!o0Var.R4(kVar5, kVar6, (in.swiggy.android.tejas.feature.listing.l) hVar.c())) {
                    ref$ObjectRef3.f87429a = null;
                }
                kVar3 = kVar6;
                z17 = z16;
                observableArrayList3 = observableArrayList2;
            } else if (obj3 instanceof in.swiggy.android.discovery.viewmodels.e) {
                observableArrayList3 = observableArrayList2;
                z17 = z16;
            } else {
                observableArrayList3 = observableArrayList2;
                z17 = z16;
            }
            aVar = (in.swiggy.android.mvvm.base.a) ref$ObjectRef3.f87429a;
            if (aVar != null) {
                listingCardEntity5 = listingCardEntity4;
                if (listingCardEntity5 instanceof GridEntity) {
                    gridEntity3 = (GridEntity) listingCardEntity5;
                    if (gridEntity3.getData().getWidgetItem() instanceof GridImageSection) {
                        widgetItem = gridEntity3.getData().getWidgetItem();
                        widgetItem.getClass();
                        if (((GridImageSection) widgetItem).getType() == ImageWidgetType.IMAGE_WITH_TEXT_AND_SELECTION) {
                            r3 = r13;
                        } else {
                            r3 = 0;
                        }
                    } else {
                        r3 = 0;
                    }
                } else {
                    r3 = 0;
                }
                if (r3 != 0) {
                    o0Var.x3 = o0Var.w3 + r13;
                }
                if (aVar instanceof in.swiggy.android.mxn.feature.container.f) {
                    ((in.swiggy.android.mxn.feature.container.f) aVar).w = new e0(o0Var, 29);
                }
                if (aVar instanceof in.swiggy.android.mxn.feature.habitforming.b) {
                    ((in.swiggy.android.mxn.feature.habitforming.b) aVar).J = jVar;
                }
                y0Var = o0Var.f42909e;
                if (y0Var != null) {
                    kVar4 = (in.swiggy.android.discovery.pageviewmodels.k) y0Var;
                    listingCardEntity5.getClass();
                    oVar = kVar4.O3;
                    if (oVar != null) {
                        boolValueOf = Boolean.valueOf(oVar.p4(kVar4.O4(), listingCardEntity5));
                    } else {
                        boolValueOf = null;
                    }
                    zE = Intrinsics.e(boolValueOf, Boolean.FALSE);
                } else {
                    zE = false;
                }
                if (zE) {
                    arrayList5 = arrayList4;
                } else {
                    arrayList5 = arrayList4;
                }
                o0Var.o4().T3(listingCardEntity5);
                com.google.android.gms.ads.y.S(o0Var, aVar);
            } else {
                arrayList5 = arrayList4;
            }
            if (ref$ObjectRef3.f87429a instanceof in.swiggy.android.widget.primaryfilters.b) {
                ((u1) o0Var.E.getF87262a()).f42982e = r13;
                o0Var.X3((in.swiggy.android.widget.primaryfilters.b) ref$ObjectRef3.f87429a);
                if (o0Var.R3 == -1) {
                    o0Var.R3 = observableArrayList3.size();
                }
            }
            arrayList8 = arrayList5;
            r22 = r13;
            observableField = observableField;
            qVar2 = qVar2;
            observableArrayList4 = observableArrayList3;
            i3 = i8;
        }
        int i116 = i3;
        observableArrayList = observableArrayList4;
        qVar = qVar2;
        ArrayList arrayList11 = arrayList8;
        z5 = r22 == true ? 1 : 0;
        if (in.swiggy.android.dish.dishviewmodels.s.G(qVar)) {
            m1 m1VarT6 = o0Var.t4();
            str2 = o0Var.p4.f61615l;
            if (str2 != null) {
                z15 = z5 ? 1 : 0;
            } else {
                z15 = z5 ? 1 : 0;
            }
            m1VarT6.b(z15);
        }
        listI = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
        if (!(listI instanceof Collection)) {
            it2 = listI.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z7 = false;
                    break;
                }
                listingCardEntity = (ListingCardEntity) it2.next();
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) {
                    z6 = z5 ? 1 : 0;
                } else {
                    z6 = z5 ? 1 : 0;
                }
                if (z6) {
                    z7 = z5 ? 1 : 0;
                    break;
                }
            }
        } else {
            it2 = listI.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z7 = false;
                    break;
                }
                listingCardEntity = (ListingCardEntity) it2.next();
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.d) {
                    z6 = z5 ? 1 : 0;
                } else {
                    z6 = z5 ? 1 : 0;
                }
                if (z6) {
                    z7 = z5 ? 1 : 0;
                    break;
                }
            }
        }
        if (z7) {
            ObservableBoolean observableBoolean3 = o0Var.H4().r;
            observableBoolean3.f(z5);
            observableBoolean3.b();
        }
        o0Var.G2.f(i116);
        it3 = observableArrayList.iterator();
        i4 = 0;
        while (true) {
            if (!it3.hasNext()) {
                i5 = -1;
                break;
            } else {
                if (((in.swiggy.android.mvvm.base.a) it3.next()) instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) {
                    i5 = i4;
                    break;
                }
                i4++;
            }
        }
        if (i5 != -1) {
            Object obj19 = observableArrayList.get(i5);
            obj19.getClass();
            z8 = false;
            ((in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) obj19).S3(false);
        } else {
            z8 = false;
        }
        listIterator = observableArrayList.listIterator(observableArrayList.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (((in.swiggy.android.mvvm.base.a) listIterator.previous()) instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            } else {
                iNextIndex = -1;
                break;
            }
        }
        if (iNextIndex != -1) {
            Object obj110 = observableArrayList.get(iNextIndex);
            obj110.getClass();
            ((in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) obj110).S3(z5);
        }
        o0Var.w4().T3(i2, arrayList11);
        if (in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
            o0Var.o5();
        }
        in.swiggy.android.searchresults.e.a(observableArrayList, o0Var.y4(), null, new in.swiggy.android.commonapp.navigator.d(15));
        if (qVar.k() == DiscoveryType.LANDING) {
            o0Var.i4.f(((v0) o0Var.U3.getF87262a()).q);
        }
        o0Var.I3.f(o0Var.y2);
        if (in.swiggy.android.dish.dishviewmodels.s.I(qVar)) {
            boolean zR6 = ((in.swiggy.android.discovery.datamanager.c) o0Var.v4()).r();
            Z = com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) o0Var.Z3().get())).a());
            iFeatureFlags.getClass();
            if (Z) {
                z14 = z5 ? 1 : 0;
            } else {
                z14 = z8;
            }
            if (z14) {
                z9 = z5 ? 1 : 0;
            } else {
                z9 = z8;
            }
        } else {
            z9 = z8;
        }
        if (qVar.G()) {
            z10 = z5 ? 1 : 0;
        } else {
            z10 = z5 ? 1 : 0;
        }
        if (qVar.B()) {
            z11 = z5 ? 1 : 0;
        } else {
            z11 = z5 ? 1 : 0;
        }
        if (z9) {
            r32 = z8;
        } else {
            r32 = -1;
        }
        if (z10) {
            iO = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).o(125.0f);
        } else if (z9) {
            iO = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).o(48.0f);
        } else {
            iO = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).o(100.0f);
        }
        int i117 = iO;
        if (in.swiggy.android.dish.dishviewmodels.s.T(qVar)) {
            z12 = z5 ? 1 : 0;
        } else {
            z12 = z5 ? 1 : 0;
        }
        if (in.swiggy.android.dish.dishviewmodels.s.I(qVar)) {
            z13 = z8;
        } else {
            z13 = z8;
        }
        if (z9) {
            arrayList2 = new ArrayList();
            while (r3.hasNext()) {
                if (obj12 instanceof in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m) {
                    arrayList2.add(obj12);
                }
            }
            if (arrayList2.isEmpty()) {
                o0Var.U4();
                if (!observableArrayList.contains(o0Var.d4())) {
                    observableArrayList.add(o0Var.d4());
                }
            }
        }
        if (in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
            numValueOf = Integer.valueOf(in.swiggy.android.pagination.e.ic_listing_im_footer);
        } else {
            numValueOf = null;
        }
        zC5 = o0Var.c5();
        in.swiggy.android.pagination.d dVar3 = o0Var.p4;
        if (zC5) {
            C5 = o0Var.C5();
        } else {
            C5 = z8;
        }
        if (zC5) {
            themeType = o0Var.s;
            if (themeType == null) {
                i6 = -1;
            } else {
                i6 = in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
            }
            if (i6 == z5) {
                i7 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
            } else if (i6 == 2) {
                i7 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
            } else if (i6 != 3) {
                i7 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
            } else {
                i7 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
            }
            r33 = i7;
        } else {
            r33 = z8;
        }
        in.swiggy.android.pagination.d.e(dVar3, z13, null, C5, numValueOf, null, z11, i117, r32, r33, 18);
        if (o0Var.y2) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(o0Var), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$populateViewModels$$inlined$uiScope$1(null, o0Var, apiSource, lVar), 2);
        }
        if (z) {
        }
    }

    public final m1 t4() {
        return (m1) this.L4.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0229  */
    /* JADX WARN: Code duplicated, block: B:71:0x0176  */
    /* JADX WARN: Code duplicated, block: B:73:0x017a  */
    public final void t5(ApiSource apiSource) {
        y0 y0Var;
        String value;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt;
        in.swiggy.android.mxn.instamart.pathways.g gVar;
        apiSource.getClass();
        kotlinx.coroutines.u1 u1Var = this.K2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.K2 = null;
        this.J2 = 0;
        in.swiggy.android.mxn.feature.habitforming.j jVar = this.v;
        if (jVar != null) {
            jVar.f58902g = true;
        }
        boolean z = apiSource == ApiSource.PullToRefresh;
        if (!this.x2 || z) {
            ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList = this.f42916l;
            for (in.swiggy.android.mvvm.base.a aVar : observableArrayList) {
                in.swiggy.android.mxn.grid.viewmodels.remotelottie.h hVar = aVar instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.h ? (in.swiggy.android.mxn.grid.viewmodels.remotelottie.h) aVar : null;
                if (hVar != null) {
                    hVar.r0();
                }
            }
            ((u1) this.E.getF87262a()).a();
            this.R2.clear();
            o4().K.clear();
            this.J4.f57184c = null;
            o4().D = null;
            o4().O = null;
            o4().E = null;
            in.swiggy.android.feature.scenes.viewmodel.b bVar = this.B2;
            if (bVar != null) {
                bVar.S3();
            }
            in.swiggy.android.discovery.viewmodels.y yVar = (in.swiggy.android.discovery.viewmodels.y) this.C2.b;
            if (yVar != null) {
                yVar.d3.clear();
                yVar.u2(false);
            }
            y0 y0Var2 = this.f42909e;
            if (y0Var2 != null) {
                ((in.swiggy.android.discovery.pageviewmodels.k) y0Var2).w5(apiSource);
            }
            this.O3.f(false);
            this.t3.f(false);
            in.swiggy.android.discovery.helpers.c cVar = this.q;
            boolean zH = cVar.h(apiSource);
            ObservableBoolean observableBoolean2 = this.s3;
            if (zH) {
                observableBoolean2.f(true);
            } else {
                observableBoolean2.f(false);
            }
            in.swiggy.android.mxn.grid.helpers.f fVar = this.l4;
            fVar.n = false;
            B5();
            Iterator<T> it = observableArrayList.iterator();
            while (it.hasNext()) {
                ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
            }
            if (cVar.g(apiSource)) {
                ObservableBoolean observableBoolean3 = this.q3;
                observableBoolean3.f(true);
                observableBoolean3.b();
            } else {
                x5();
            }
            q qVar = this.f42908d;
            qVar.f42944k = false;
            this.w3 = 0;
            this.r.i(0, 0, null);
            ObservableInt observableInt2 = this.D4;
            observableInt2.f(-1);
            observableInt2.b();
            ObservableInt observableInt3 = this.B4;
            observableInt3.f(0);
            observableInt3.b();
            o4().M = true;
            in.swiggy.android.mxn.utils.g.d(observableArrayList);
            this.H3 = qVar.e();
            if (z) {
                this.D3 = qVar.j();
            }
            ApiSource apiSource2 = ApiSource.PullToRefresh;
            boolean z2 = apiSource == apiSource2;
            this.p4.g();
            this.v3 = -1;
            this.y2 = true;
            if (z2 || apiSource == ApiSource.Others) {
                this.G3 = null;
            }
            if (!cVar.g(apiSource)) {
                observableArrayList.clear();
                m1 m1VarT4 = t4();
                m1VarT4.f42893g = false;
                m1VarT4.f42889c.f(null);
                m1VarT4.f42890d.f(false);
                m1VarT4.f42891e.f(-1);
            }
            if (apiSource == apiSource2 && in.swiggy.android.dish.dishviewmodels.s.I(qVar) && j5()) {
                observableArrayList.clear();
            }
            this.B3 = false;
            o4().L = false;
            this.j3.f(false);
            if (in.swiggy.android.menu.header.s.x(apiSource)) {
                in.swiggy.android.discovery.models.d dVar = cVar.f42004a;
                dVar.getClass();
                if (dVar instanceof in.swiggy.android.discovery.models.a) {
                    y0Var = this.f42909e;
                    if (y0Var != null) {
                        ((in.swiggy.android.discovery.pageviewmodels.k) y0Var).X3();
                    }
                }
            } else {
                y0Var = this.f42909e;
                if (y0Var != null) {
                    ((in.swiggy.android.discovery.pageviewmodels.k) y0Var).X3();
                }
            }
            fVar.g();
            cVar.a(apiSource);
            t1 t1VarW4 = w4();
            in.swiggy.android.discovery.models.d dVar2 = this.a2;
            if (dVar2 == null) {
                Intrinsics.l("pullToRefreshShimmerVariant");
                throw null;
            }
            ObservableArrayList observableArrayList2 = t1VarW4.f42969f;
            if (!z2 || (gVar = t1VarW4.x) == null) {
                t1VarW4.c4();
            } else {
                ObservableInt observableInt4 = gVar.f59919l;
                int i2 = observableInt4 != null ? observableInt4.b : 0;
                ArrayList arrayList = (ArrayList) t1VarW4.w.get(Integer.valueOf(i2));
                if (arrayList != null) {
                    arrayList.clear();
                }
                t1VarW4.y.remove(Integer.valueOf(i2));
            }
            if ((dVar2 instanceof in.swiggy.android.discovery.models.c) && z2 && t1VarW4.x != null) {
                observableArrayList2.clear();
                t1VarW4.R3();
                observableArrayList2.add((in.swiggy.android.mxn.instamart.pathways.e) t1VarW4.I.getF87262a());
            }
            ((v0) this.U3.getF87262a()).p = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            boolean zH2 = cVar.h(apiSource);
            MediatorLiveData mediatorLiveData = this.A;
            if (!zH2) {
                mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(a4.f57229a));
                this.A3.f(true);
            }
            if (this.y2) {
                in.swiggy.android.discovery.models.d dVar3 = this.a2;
                if (dVar3 == null) {
                    Intrinsics.l("pullToRefreshShimmerVariant");
                    throw r3;
                }
                boolean z3 = (dVar3 instanceof in.swiggy.android.discovery.models.c) & z;
                ObservableBoolean observableBoolean4 = this.g3;
                ObservableBoolean observableBoolean5 = this.i3;
                if (z3) {
                    observableBoolean5.f(true);
                    observableBoolean4.f(false);
                } else if (!z) {
                    observableBoolean4.f(true);
                    mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(t3.f57386a));
                    observableBoolean5.f(false);
                } else {
                    if (dVar3 == null) {
                        Intrinsics.l("pullToRefreshShimmerVariant");
                        throw 0;
                    }
                    if (dVar3 instanceof in.swiggy.android.discovery.models.b) {
                        observableBoolean5.f(true);
                        observableBoolean4.f(false);
                    } else {
                        observableBoolean4.f(true);
                        mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(t3.f57386a));
                        observableBoolean5.f(false);
                    }
                }
                this.W2.f(false);
                y0 y0Var3 = this.f42909e;
                if (y0Var3 != null) {
                    if (!z) {
                        apiSource2 = ApiSource.Others;
                    }
                    in.swiggy.android.discovery.pageviewmodels.k kVar = (in.swiggy.android.discovery.pageviewmodels.k) y0Var3;
                    apiSource2.getClass();
                    in.swiggy.android.discovery.helpers.c cVar2 = kVar.g2;
                    cVar2.getClass();
                    if (!cVar2.g(apiSource2)) {
                        o oVar = kVar.O3;
                        if (oVar != null && (observableInt = oVar.H) != null) {
                            observableInt.f(8);
                        }
                        o oVar2 = kVar.O3;
                        if (oVar2 != null && (observableBoolean = oVar2.I) != null) {
                            observableBoolean.f(false);
                        }
                        o oVar3 = kVar.O3;
                        if (oVar3 != null) {
                            oVar3.Z.f(true ^ oVar3.C);
                            oVar3.c0.f(oVar3.C);
                        }
                    }
                }
            }
            IFeatureFlags iFeatureFlags = this.f42911g;
            String str = "default";
            if (!com.facebook.appevents.j.O(iFeatureFlags.getValue("hide_overlay_kill_switch"), false) && (value = iFeatureFlags.getValue("hide_overlays")) != null) {
                str = value;
            }
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new t2(str)));
            if (in.swiggy.android.dish.dishviewmodels.s.P(qVar)) {
                qVar.H();
            }
            m5(apiSource);
        }
    }

    public final ObservableField u4() {
        return t4().f42889c;
    }

    public final in.swiggy.android.discovery.pageskeleton.datamanager.b v4() {
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.b2;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("pageSkeletonDataManager");
        throw null;
    }

    public final void v5() {
        MutableLiveData mutableLiveData;
        h0 h0Var = this.Q4;
        if (h0Var != null && (mutableLiveData = this.R4) != null) {
            mutableLiveData.removeObserver(h0Var);
        }
        this.Q4 = null;
        this.R4 = null;
    }

    public final t1 w4() {
        return (t1) this.U2.getF87262a();
    }

    public final void w5(Integer num) {
        int i2;
        int i3;
        int i4;
        ObservableField observableField;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        q qVar = this.f42908d;
        int i10 = l0.f42875a[qVar.o().ordinal()];
        Lazy lazy = this.Z3;
        ObservableField observableField2 = this.Y3;
        if (i10 != 1) {
            if (i10 != 2) {
                ObservableField observableField3 = (ObservableField) lazy.getF87262a();
                in.swiggy.android.mvvm.services.k kVarY4 = y4();
                int i11 = in.swiggy.android.dls.f.colorBackgroundPrimary;
                ThemeType themeType = ThemeType.LIGHT;
                i3 = themeType != null ? in.swiggy.android.dlsutils.g.b[themeType.ordinal()] : -1;
                if (i3 == 1) {
                    i9 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
                } else if (i3 != 2) {
                    i9 = i3 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                } else {
                    i9 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                }
                observableField3.f(Integer.valueOf(kVarY4.t(i11, i9)));
                return;
            }
            if (c5()) {
                ThemeType themeType2 = this.s;
                i3 = themeType2 != null ? in.swiggy.android.dlsutils.g.b[themeType2.ordinal()] : -1;
                if (i3 == 1) {
                    i8 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
                } else if (i3 != 2) {
                    i8 = i3 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                } else {
                    i8 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                }
                int iC5 = C5();
                if (!qVar.z() || in.swiggy.android.menu.header.s.w(themeType2)) {
                    observableField2.f(Integer.valueOf(iC5));
                } else {
                    observableField2.f(Integer.valueOf(y4().t(in.swiggy.android.dls.f.canvasSecondary, i8)));
                }
                ((ObservableField) lazy.getF87262a()).f(Integer.valueOf(iC5));
            } else if (qVar.z()) {
                in.swiggy.android.mvvm.services.k kVarY5 = y4();
                int i12 = in.swiggy.android.dls.f.colorBackgroundTertiary;
                ThemeType themeType3 = ThemeType.LIGHT;
                i3 = themeType3 != null ? in.swiggy.android.dlsutils.g.b[themeType3.ordinal()] : -1;
                if (i3 == 1) {
                    i7 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
                } else if (i3 != 2) {
                    i7 = i3 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                } else {
                    i7 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                }
                observableField2.f(Integer.valueOf(kVarY5.t(i12, i7)));
            }
            observableField2.b();
            return;
        }
        boolean zR = ((in.swiggy.android.discovery.datamanager.c) v4()).r();
        boolean Z = com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) Z3().get())).a());
        IFeatureFlags iFeatureFlags = this.f42911g;
        iFeatureFlags.getClass();
        if (Z || (com.facebook.appevents.j.O(iFeatureFlags.getValue("and_dineout_scenes_revamp_enabled_v2"), false) && zR)) {
            ObservableField observableField4 = (ObservableField) lazy.getF87262a();
            in.swiggy.android.mvvm.services.k kVarY6 = y4();
            int i13 = in.swiggy.android.dls.f.colorBackgroundPrimary;
            ThemeType themeType4 = ThemeType.DARK;
            int i14 = themeType4 == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType4.ordinal()];
            if (i14 == 1) {
                i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
            } else if (i14 != 2) {
                i2 = i14 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
            } else {
                i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
            }
            observableField4.f(Integer.valueOf(kVarY6.t(i13, i2)));
            in.swiggy.android.feature.scenes.viewmodel.b bVar = this.B2;
            Integer num2 = (bVar == null || (observableField = bVar.E) == null) ? null : (Integer) observableField.b;
            if (num2 != null && num2.intValue() != -1) {
                observableField2.f(num2);
            } else if (num.intValue() != -1) {
                observableField2.f(num);
            } else {
                in.swiggy.android.mvvm.services.k kVarY7 = y4();
                int i15 = in.swiggy.android.dls.f.colorBackgroundPrimary;
                i3 = themeType4 != null ? in.swiggy.android.dlsutils.g.b[themeType4.ordinal()] : -1;
                if (i3 == 1) {
                    i4 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
                } else if (i3 != 2) {
                    i4 = i3 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                } else {
                    i4 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                }
                observableField2.f(Integer.valueOf(kVarY7.t(i15, i4)));
            }
        } else {
            ObservableField observableField5 = (ObservableField) lazy.getF87262a();
            in.swiggy.android.mvvm.services.k kVarY8 = y4();
            int i16 = in.swiggy.android.dls.f.colorBackgroundPrimary;
            ThemeType themeType5 = ThemeType.LIGHT;
            int i17 = themeType5 == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType5.ordinal()];
            if (i17 == 1) {
                i5 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
            } else if (i17 != 2) {
                i5 = i17 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
            } else {
                i5 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
            }
            observableField5.f(Integer.valueOf(kVarY8.t(i16, i5)));
            in.swiggy.android.mvvm.services.k kVarY9 = y4();
            int i18 = in.swiggy.android.dls.f.colorBackgroundSecondary;
            i3 = themeType5 != null ? in.swiggy.android.dlsutils.g.b[themeType5.ordinal()] : -1;
            if (i3 == 1) {
                i6 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
            } else if (i3 != 2) {
                i6 = i3 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
            } else {
                i6 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
            }
            observableField2.f(Integer.valueOf(kVarY9.t(i18, i6)));
        }
        observableField2.b();
    }

    public final ObservableField x4() {
        return this.D2;
    }

    public final void x5() {
        ObservableBoolean observableBoolean = this.p3;
        observableBoolean.f(false);
        observableBoolean.b();
        ObservableBoolean observableBoolean2 = this.q3;
        observableBoolean2.f(false);
        observableBoolean2.b();
    }

    public final in.swiggy.android.mvvm.services.k y4() {
        in.swiggy.android.mvvm.services.k kVar = this.Y;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final void y5() {
        ObservableBoolean observableBoolean = this.r3;
        observableBoolean.f(true);
        observableBoolean.b();
        ObservableInt observableInt = this.B4;
        observableInt.f(0);
        observableInt.b();
        ObservableBoolean observableBoolean2 = this.j3;
        observableBoolean2.f(true);
        observableBoolean2.b();
        this.r.i(0, 0, null);
    }

    public final String z4() {
        return (String) this.M2.getF87262a();
    }

    public final void z5() {
        o oVar;
        int i2 = 0;
        this.h3 = false;
        this.g3.f(false);
        this.s3.f(true);
        y0 y0Var = this.f42909e;
        if (y0Var != null && (oVar = ((in.swiggy.android.discovery.pageviewmodels.k) y0Var).O3) != null) {
            oVar.c1.f(false);
        }
        this.A.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.l0(false)));
        this.A3.f(false);
        this.i3.f(true);
        int i3 = -1;
        w5(-1);
        in.swiggy.android.dineout.viewmodels.rdp.a aVar = this.A2;
        ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList = this.f42916l;
        observableArrayList.remove(aVar);
        for (in.swiggy.android.mvvm.base.a aVar2 : observableArrayList) {
            if ((aVar2 instanceof in.swiggy.android.feature.search.facets.u) || (aVar2 instanceof in.swiggy.android.mxn.instamart.pathways.e)) {
                i3 = i2;
                break;
            }
            i2++;
        }
        Integer numValueOf = Integer.valueOf(i3);
        if (i3 < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
        }
    }
}
