package in.swiggy.android.dinersone.viewmodel.scenes;

import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.v0;
import com.facebook.appevents.iap.t;
import com.google.android.exoplayer2.util.r;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.apputils.scenes.ScenesState;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.databinding.e0;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesFragment;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.overlay.OverlayState;
import in.swiggy.android.discovery.pageviewmodels.f0;
import in.swiggy.android.discovery.services.o;
import in.swiggy.android.discovery.usecases.q;
import in.swiggy.android.discovery.viewmodels.y;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mndutils.interfaces.s;
import in.swiggy.android.mndutils.navigation.q2;
import in.swiggy.android.mndutils.navigation.w2;
import in.swiggy.android.mvvm.home.viewmodel.c0;
import in.swiggy.android.mxn.feature.dineout.entityTile.viewModel.m;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.events.grid.model.ContainerWithElementsV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.widgets.model.NudgeListingCardEntity;
import in.swiggy.android.tejas.feature.listing.facets.model.CardFacetType;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.handlers.c {
    public static final /* synthetic */ int r3 = 0;
    public in.swiggy.android.feature.scenes.viewmodel.b A;
    public in.swiggy.android.cappingsdk.b A0;
    public in.swiggy.android.differentialapps.b A1;
    public boolean A2;
    public final ObservableInt B;
    public u1 B2;
    public final MutableLiveData C;
    public SharedPreferences C0;
    public in.swiggy.android.commons.utils.contextservice.c C1;
    public final in.swiggy.android.listingkit.f C2;
    public final ObservableBoolean D;
    public final String D2;
    public final ObservableBoolean E;
    public final ObservableBoolean E2;
    public final ObservableBoolean F;
    public final ObservableBoolean F2;
    public final ObservableInt G;
    public final ObservableInt G2;
    public boolean H;
    public final ObservableInt H2;
    public final ObservableField I;
    public final ObservableInt I2;
    public final ObservableField J;
    public final ObservableField J2;
    public dagger.a K;
    public s K2;
    public in.swiggy.android.food.helpers.a L;
    public final ObservableBoolean L2;
    public in.swiggy.android.discovery.pageskeleton.datamanager.b M;
    public final ObservableBoolean M2;
    public io.reactivex.processors.b N;
    public final io.reactivex.s N2;
    public dagger.b O;
    public final io.reactivex.android.schedulers.e O2;
    public dagger.b P;
    public boolean P2;
    public dagger.b Q;
    public boolean Q2;
    public dagger.a R;
    public int R2;
    public k S;
    public String S2;
    public in.swiggy.android.commons.utils.contextservice.c T;
    public in.swiggy.android.apputils.relevance.a T1;
    public final ObservableBoolean T2;
    public in.swiggy.android.mvvm.services.k U;
    public in.swiggy.android.feature.header.e U1;
    public final String U2;
    public in.swiggy.android.analytics.newrelic.b V;
    public dagger.a V1;
    public Boolean V2;
    public in.swiggy.android.doutils.viewmodels.a W;
    public dagger.b W1;
    public boolean W2;
    public in.swiggy.android.splashcommon.b X;
    public dagger.b X1;
    public final Lazy X2;
    public dagger.a Y;
    public in.swiggy.android.deeplink.interfaces.b Y1;
    public final ObservableField Y2;
    public in.swiggy.android.fragments.p004dynamicwidget.k Z;
    public dagger.a Z1;
    public final ObservableBoolean Z2;
    public dagger.a a2;
    public final Lazy a3;
    public r b2;
    public final Lazy b3;
    public in.swiggy.android.repositories.interfaces.a c0;
    public dagger.a c1;
    public dagger.a c2;
    public final in.swiggy.android.commonsui.utils.a c3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f41619d;
    public in.swiggy.android.swiggylocation.base.a d2;
    public final h d3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f41620e;
    public in.swiggy.android.commons.utils.gson.c e1;
    public in.swiggy.android.analytics.impl.a e2;
    public final in.swiggy.android.discovery.helpers.c e3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f41621f;
    public final in.swiggy.android.dineout.viewmodels.rdp.a f2;
    public final Lazy f3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f0 f41622g;
    public in.swiggy.android.swiggylocation.reverseGeocode.a g1;
    public final ObservableField g2;
    public final Lazy g3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f41623h;
    public final io.reactivex.disposables.a h2;
    public final Lazy h3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f41624i;
    public final Lazy i2;
    public final Lazy i3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.discovery.models.d f41625j;
    public final Lazy j2;
    public final in.swiggy.android.mxn.grid.helpers.f j3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final IFeatureFlags f41626k;
    public final Lazy k2;
    public in.swiggy.koordinates.core.e k3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f41627l;
    public final Lazy l2;
    public final Lazy l3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.a f41628m;
    public final Lazy m2;
    public int m3;
    public final in.swiggy.android.discovery.dynamicbottombar.d n;
    public final ObservableInt n2;
    public OverlayState n3;
    public boolean o;
    public final HashMap o2;
    public ScenesState o3;
    public boolean p;
    public dagger.a p0;
    public p p1;
    public final LinkedHashMap p2;
    public boolean p3;
    public boolean q;
    public boolean q2;
    public boolean q3;
    public in.swiggy.android.doutils.factories.a r;
    public boolean r2;
    public final ObservableField s;
    public final ObservableBoolean s2;
    public final ObservableField t;
    public final ObservableBoolean t2;
    public int u;
    public final ObservableBoolean u2;
    public final String v;
    public final ObservableBoolean v2;
    public final MutableLiveData w;
    public final ObservableBoolean w2;
    public final MutableLiveData x;
    public in.swiggy.android.discovery.services.a x1;
    public final ObservableArrayList x2;
    public final MediatorLiveData y;
    public io.reactivex.internal.disposables.a y1;
    public final ObservableInt y2;
    public final MediatorLiveData z;
    public final in.swiggy.android.pagination.d z2;

    public i(String str, a aVar, q qVar, f0 f0Var, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.android.discovery.models.d dVar, IFeatureFlags iFeatureFlags, Map map, dagger.a aVar3, in.swiggy.android.discovery.dynamicbottombar.d dVar2) {
        str.getClass();
        qVar.getClass();
        f0Var.getClass();
        bVar.getClass();
        aVar2.getClass();
        dVar.getClass();
        iFeatureFlags.getClass();
        map.getClass();
        aVar3.getClass();
        dVar2.getClass();
        this.f41619d = str;
        this.f41620e = aVar;
        this.f41621f = qVar;
        this.f41622g = f0Var;
        this.f41623h = bVar;
        this.f41624i = aVar2;
        this.f41625j = dVar;
        this.f41626k = iFeatureFlags;
        this.f41627l = map;
        this.f41628m = aVar3;
        this.n = dVar2;
        this.s = new ObservableField();
        this.t = new ObservableField();
        this.u = 240;
        this.v = androidx.compose.ui.unit.a.g();
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.w = mutableLiveData;
        this.x = mutableLiveData;
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this.y = mediatorLiveData;
        this.z = mediatorLiveData;
        int i2 = 0;
        this.B = new ObservableInt(in.swiggy.android.foodcartcommons.services.c.N(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_TEXT_COLOR, 0));
        this.C = new MutableLiveData();
        this.D = new ObservableBoolean(false);
        this.E = new ObservableBoolean(true);
        this.F = new ObservableBoolean(f0Var.c());
        this.G = new ObservableInt(-1);
        this.I = new ObservableField();
        this.J = new ObservableField();
        this.f2 = new in.swiggy.android.dineout.viewmodels.rdp.a();
        this.g2 = new ObservableField();
        this.h2 = new io.reactivex.disposables.a();
        this.i2 = LazyKt.lazy(new g(this, 1));
        this.j2 = LazyKt.lazy(new g(this, 15));
        this.k2 = LazyKt.lazy(new g(this, 16));
        this.l2 = LazyKt.lazy(new g(this, 17));
        this.m2 = LazyKt.lazy(new g(this, 18));
        this.n2 = new ObservableInt(0);
        this.o2 = new HashMap();
        Map mapP = qVar.p();
        this.p2 = mapP != null ? new LinkedHashMap(mapP) : new LinkedHashMap();
        this.r2 = true;
        new LinkedHashMap();
        this.s2 = new ObservableBoolean(false);
        this.t2 = new ObservableBoolean(false);
        this.u2 = new ObservableBoolean(false);
        this.v2 = new ObservableBoolean(false);
        this.w2 = new ObservableBoolean(false);
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.x2 = observableArrayList;
        this.y2 = new ObservableInt(-1);
        this.z2 = new in.swiggy.android.pagination.d(observableArrayList, BusinessLine.Events, new DineoutScenesViewModel$paginationDelegate$1(0, this, i.class, "loadMore", "loadMore()V", 0), new DineoutScenesViewModel$paginationDelegate$2(0, this, i.class, "makeApiCall", "makeApiCall$app(Lin/swiggy/android/discovery/models/ApiSource;)V", 0), null);
        this.C2 = new in.swiggy.android.listingkit.f((List) observableArrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 510);
        this.D2 = "";
        this.E2 = new ObservableBoolean(false);
        this.F2 = new ObservableBoolean();
        this.G2 = new ObservableInt(-1);
        this.H2 = new ObservableInt(AnalyticsEvent.EVENT_TYPE_LIMIT);
        this.I2 = new ObservableInt(-1);
        this.J2 = new ObservableField("");
        this.L2 = new ObservableBoolean(false);
        this.M2 = new ObservableBoolean(false);
        new HashMap();
        io.reactivex.s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        this.N2 = sVar;
        this.O2 = io.reactivex.android.schedulers.b.a();
        this.T2 = new ObservableBoolean(false);
        this.U2 = "https://dineout-media-assets.swiggy.com/Scenes/loader_scenes_upd.lottie";
        this.X2 = LazyKt.lazy(new g(this, 2));
        this.Y2 = new ObservableField(Integer.valueOf(in.swiggy.android.foodcommons.b.bottom_bar_selected_color));
        this.Z2 = new ObservableBoolean(false);
        this.a3 = LazyKt.lazy(new g(this, 3));
        this.b3 = LazyKt.lazy(new g(this, 4));
        this.c3 = new in.swiggy.android.commonsui.utils.a(new kotlin.jvm.functions.c() { // from class: in.swiggy.android.dinersone.viewmodel.scenes.b
            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                RecyclerView recyclerView = (RecyclerView) obj;
                ((Integer) obj2).getClass();
                ((Integer) obj3).getClass();
                recyclerView.getClass();
                d1 layoutManager = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager == null) {
                    return Unit.f87273a;
                }
                int iD1 = linearLayoutManager.d1();
                v0 adapter = recyclerView.getAdapter();
                if (adapter == null) {
                    return Unit.f87273a;
                }
                if (iD1 == adapter.e() - 1) {
                    this.f41611a.z2.f(iD1, false);
                }
                return Unit.f87273a;
            }
        });
        this.d3 = new h(0);
        this.e3 = new in.swiggy.android.discovery.helpers.c(dVar, observableArrayList);
        this.f3 = LazyKt.lazy(new in.swiggy.android.dash.timeline.list.viewModel.f(25));
        this.g3 = LazyKt.lazy(new g(this, 10));
        this.h3 = LazyKt.lazy(new g(this, 13));
        this.i3 = LazyKt.lazy(new g(this, 14));
        this.j3 = new in.swiggy.android.mxn.grid.helpers.f(observableArrayList, str, null, null, 28);
        this.l3 = LazyKt.lazy(new g(this, i2));
        this.m3 = -1;
        this.n3 = OverlayState.VISIBLE;
        this.o3 = ScenesState.INVALID;
        this.q3 = true;
    }

    public static void J4(i iVar, ScenesState scenesState, boolean z, int i2, int i3) {
        boolean z2 = (i3 & 4) == 0;
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        iVar.y.setValue(new l(new q2(scenesState, z, z2, i2)));
    }

    public final void A4() {
        if (this.q2) {
            return;
        }
        I4();
        this.s2.f(false);
        this.t2.f(false);
        this.v2.f(false);
        in.swiggy.android.discovery.b.x(this.M2, false);
        this.x2.clear();
        this.f41622g.i(0, 0, null);
        in.swiggy.android.discovery.viewmodels.r rVar = (in.swiggy.android.discovery.viewmodels.r) this.t.b;
        if (rVar != null) {
            rVar.h3.clear();
        }
        y yVar = (y) this.J.b;
        if (yVar != null) {
            yVar.d3.clear();
            yVar.u2(false);
        }
        r rVarC4 = c4();
        ObservableBoolean observableBoolean = (ObservableBoolean) rVarC4.f19747c;
        observableBoolean.f(false);
        observableBoolean.b();
        ObservableBoolean observableBoolean2 = (ObservableBoolean) rVarC4.f19748d;
        observableBoolean2.f(false);
        observableBoolean2.b();
        c4();
        this.I.f(null);
        this.r2 = true;
        this.z2.g();
        B4();
        this.R2 = 0;
        this.S2 = null;
        this.T2.f(false);
        c4().f19746a = -1;
        w4(ApiSource.PullToRefresh);
    }

    public final void B4() {
        s sVar = this.K2;
        if (sVar != null) {
            LifecycleOwner lifecycleOwner = ((o) sVar).f42409a;
            in.swiggy.android.discovery.interfaces.b bVar = lifecycleOwner instanceof in.swiggy.android.discovery.interfaces.b ? (in.swiggy.android.discovery.interfaces.b) lifecycleOwner : null;
            if (bVar != null) {
                ((e0) ((DineoutScenesFragment) bVar).t1()).L.u0(0);
            }
        }
        s sVar2 = this.K2;
        if (sVar2 != null) {
            LifecycleOwner lifecycleOwner2 = ((o) sVar2).f42409a;
            in.swiggy.android.discovery.interfaces.b bVar2 = lifecycleOwner2 instanceof in.swiggy.android.discovery.interfaces.b ? (in.swiggy.android.discovery.interfaces.b) lifecycleOwner2 : null;
            if (bVar2 != null && ((DineoutScenesFragment) bVar2).c0 == null) {
                Intrinsics.l("toolbarService");
                throw null;
            }
        }
        J4(this, ScenesState.COLLAPSED, true, 0, 8);
    }

    public final void C4() {
        String str;
        List listP = ((in.swiggy.android.repositories.saveablecontexts.f) this.f41624i).p();
        listP.getClass();
        in.swiggy.android.swiggylocation.base.a aVar = this.d2;
        if (aVar == null) {
            Intrinsics.l("addressPresentation");
            throw null;
        }
        in.swiggy.koordinates.compass.core.b bVar = this.f41623h;
        in.swiggy.android.swiggylocation.helpers.a aVarM = in.swiggy.android.utils.toolargetool.d.m(bVar, listP, aVar);
        if (aVarM != null && (str = aVarM.f64732a) != null && str.length() != 0) {
            F4(aVarM);
        } else {
            F4(null);
            n.w(ViewModelKt.getViewModelScope(this), null, null, new DineoutScenesViewModel$getGpsLocationDetails$1(this, ((j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a, new f(this, 3), null), 3);
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void D2() {
        x4();
        this.p3 = true;
    }

    public final void D4(s sVar) {
        this.K2 = sVar;
    }

    public final void E4(boolean z) {
        this.q = z;
    }

    public final void F4(in.swiggy.android.swiggylocation.helpers.a aVar) {
        boolean zIsEmpty = TextUtils.isEmpty(aVar != null ? aVar.f64733c : null);
        ObservableField observableField = this.J2;
        if (zIsEmpty) {
            if (TextUtils.isEmpty(aVar != null ? aVar.f64735e : null)) {
                if (!TextUtils.isEmpty(aVar != null ? aVar.f64732a : null)) {
                    observableField.f(in.swiggy.android.dodineoutwidgets.di.a.k(aVar != null ? aVar.f64732a : null));
                }
            } else {
                observableField.f(in.swiggy.android.dodineoutwidgets.di.a.k(aVar != null ? aVar.f64735e : null));
            }
        } else {
            observableField.f(in.swiggy.android.dodineoutwidgets.di.a.k(aVar != null ? aVar.f64733c : null));
        }
        if (this.q3) {
            return;
        }
        this.p = true;
    }

    public final void G4() {
        this.Q2 = true;
    }

    public final void H4() {
        this.y.setValue(new l(new w2(false)));
    }

    public final void I4() {
        u uVarX0;
        for (in.swiggy.android.mvvm.base.a aVar : this.x2) {
            if (aVar != null && (aVar instanceof in.swiggy.android.mxn.grid.helpers.g) && (uVarX0 = ((in.swiggy.android.clusterwidget.k) ((in.swiggy.android.mxn.grid.helpers.g) aVar)).X0()) != null) {
                in.swiggy.android.mxn.utils.g.c(uVarX0);
            }
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        this.o = false;
        this.w2.f(false);
        this.q2 = false;
        u1 u1Var = this.B2;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        S3();
        this.j3.m();
        io.reactivex.processors.b bVar = this.N;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.FALSE);
        i4().r(null, false);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        this.o = true;
        this.j3.n();
        String str = this.f41619d;
        in.swiggy.android.analytics.gtm.b.d(str);
        ((in.swiggy.android.analytics.interfaces.a) h4().get()).h(str);
        io.reactivex.processors.b bVar = this.N;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.TRUE);
        in.swiggy.android.mndutils.theming.f.a(e4());
        boolean z = this.p;
        ObservableArrayList observableArrayList = this.x2;
        if (z && !this.q2) {
            this.p = false;
            A4();
        } else if (observableArrayList.isEmpty() && !this.q2) {
            A4();
        }
        if (!this.W2 && !observableArrayList.isEmpty()) {
            this.W2 = true;
            String strT = ((in.swiggy.android.repositories.saveablecontexts.f) r4()).t();
            if (strT == null) {
                strT = "";
            }
            Pair pair = new Pair("userid", strT);
            String strB = ((in.swiggy.android.repositories.saveablecontexts.f) r4()).B();
            HashMap mapE = p0.e(pair, new Pair("user_name", strB != null ? strB : ""));
            in.swiggy.android.analytics.impl.a aVar = this.e2;
            if (aVar == null) {
                Intrinsics.l("swiggyEventLogger");
                throw null;
            }
            aVar.k("s_homepage_view", mapE);
        }
        H4();
        if (this.q3) {
            this.q3 = false;
        }
        q4();
        i4().r(null, true);
    }

    public final void R3() {
        in.swiggy.android.discovery.viewmodels.i iVarT3 = T3();
        if (iVarT3 != null) {
            dagger.b bVar = this.Q;
            if (bVar == null) {
                Intrinsics.l("discoveryPageHeaderVmMembersInjector");
                throw null;
            }
            bVar.injectMembers(iVarT3);
            this.s.f(iVarT3);
            iVarT3.k();
        }
    }

    public final void S3() {
        ObservableBoolean observableBoolean;
        y yVar = (y) this.J.b;
        if (yVar == null || (observableBoolean = yVar.h3) == null) {
            return;
        }
        in.swiggy.android.discovery.b.x(observableBoolean, true);
    }

    public final in.swiggy.android.discovery.viewmodels.i T3() {
        c0 c0Var = (c0) this.i2.getF87262a();
        q qVar = this.f41621f;
        return c0Var.R3(qVar.i(), qVar.E());
    }

    public final void U3(Bundle bundle) {
        if (bundle != null) {
            String strValueOf = String.valueOf(bundle.getString("deeplink"));
            try {
                this.P2 = Uri.parse(strValueOf).getBooleanQueryParameter("showLoader", false);
                in.swiggy.android.discovery.b.x(this.E, bundle.getBoolean("SCENES_SHOW_BACK_BUTTON", false));
            } catch (Exception e2) {
                w.l("i", e2);
                in.swiggy.android.analytics.newrelic.b bVar = this.V;
                if (bVar != null) {
                    bVar.a("dineout_scenes_arg_exception", p0.i(new Pair("dineout_scenes_arg_exception", e2), new Pair("deeplink", strValueOf)));
                } else {
                    Intrinsics.l("newrelicPerformanceUtils");
                    throw null;
                }
            }
        }
    }

    public final boolean V3() {
        return this.q2;
    }

    public final p W3() {
        p pVar = this.p1;
        if (pVar != null) {
            return pVar;
        }
        Intrinsics.l("clickActionNavigationService");
        throw null;
    }

    public final in.swiggy.android.discovery.services.a X3() {
        in.swiggy.android.discovery.services.a aVar = this.x1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("clickNavigatorService");
        throw null;
    }

    public final in.swiggy.android.commons.utils.contextservice.c Y3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.C1;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.doutils.viewmodels.a Z3() {
        in.swiggy.android.doutils.viewmodels.a aVar = this.W;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("dineoutErrorViewModel");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final boolean a3(String str) {
        if (str == null) {
            return false;
        }
        if (!Intrinsics.e(Uri.parse(str).getHost(), "events_home")) {
            str = null;
        }
        if (str == null) {
            return false;
        }
        String str2 = "";
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("id");
            if (queryParameter != null) {
                str2 = queryParameter;
            }
        } catch (Exception e2) {
            w.l("DineoutRestaurantDetailViewModel", e2);
        }
        this.S2 = StringsKt.T(str2) ? null : str2;
        u4();
        return true;
    }

    public final q a4() {
        return this.f41621f;
    }

    public final LiveData b4() {
        return this.z;
    }

    public final r c4() {
        r rVar = this.b2;
        if (rVar != null) {
            return rVar;
        }
        Intrinsics.l("floatingWidgetScrollUseCase");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void d1() {
        for (in.swiggy.android.mvvm.base.a aVar : this.x2) {
            if (aVar instanceof in.swiggy.android.clusterwidget.k) {
                in.swiggy.android.clusterwidget.k kVar = (in.swiggy.android.clusterwidget.k) aVar;
                if (kVar.h1()) {
                    kVar.a();
                }
            }
            if (aVar instanceof u) {
                u uVar = (u) aVar;
                if (uVar.r == BusinessLine.Events && uVar.E2) {
                    uVar.a();
                }
            }
        }
    }

    public final in.swiggy.android.feature.header.e d4() {
        in.swiggy.android.feature.header.e eVar = this.U1;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.l("headerWidgetUseCase");
        throw null;
    }

    public final in.swiggy.android.mndutils.theming.f e4() {
        return (in.swiggy.android.mndutils.theming.f) this.k2.getF87262a();
    }

    public final ObservableArrayList f4() {
        return this.x2;
    }

    public final MutableLiveData g4() {
        return this.x;
    }

    public final dagger.a h4() {
        dagger.a aVar = this.p0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final in.swiggy.android.clusterwidget.masthead.i i4() {
        return (in.swiggy.android.clusterwidget.masthead.i) this.h3.getF87262a();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        io.reactivex.processors.a aVar;
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.facets.model.b.class);
        WidgetVariant widgetVariant = WidgetVariant.VARIANT_DO_SCENES_CATEGORY_FILTERS;
        HashMap map = this.o2;
        map.put(fVarA, widgetVariant);
        map.put(kotlin.jvm.internal.q.a(NudgeListingCardEntity.class), WidgetVariant.VARIANT_DO_NUDGE_CALLOUT_V2);
        dagger.b bVar = this.W1;
        if (bVar == null) {
            Intrinsics.l("paginationDelegateMembersInjector");
            throw null;
        }
        bVar.injectMembers(this.z2);
        dagger.b bVar2 = this.X1;
        if (bVar2 == null) {
            Intrinsics.l("discoverySearchVmMembersInjector");
            throw null;
        }
        Lazy lazy = this.l3;
        bVar2.injectMembers((in.swiggy.android.discovery.viewmodels.n) lazy.getF87262a());
        MutableLiveData mutableLiveData = i4().D;
        MediatorLiveData mediatorLiveData = this.y;
        in.swiggy.android.utils.toolargetool.d.h(mutableLiveData, mediatorLiveData);
        in.swiggy.android.utils.toolargetool.d.h(this.f41622g.f42218m, mediatorLiveData);
        ObservableField observableField = this.s;
        in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
        if (iVar != null) {
            in.swiggy.android.utils.toolargetool.d.h(iVar.B, mediatorLiveData);
        }
        in.swiggy.android.doutils.viewmodels.a aVarZ3 = Z3();
        g gVar = new g(this, 5);
        String str = this.f41619d;
        in.swiggy.android.doutils.factories.a aVar2 = new in.swiggy.android.doutils.factories.a(aVarZ3, gVar, str);
        this.r = aVar2;
        dagger.b bVar3 = this.O;
        if (bVar3 == null) {
            Intrinsics.l("dineoutScenesErrorViewModelFactoryMembersInjector");
            throw null;
        }
        bVar3.injectMembers(aVar2);
        in.swiggy.android.perfmetrics.b bVar4 = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g("-", str));
        w4(null);
        C4();
        in.swiggy.koordinates.core.e eVar = this.k3;
        if (eVar == null) {
            eVar = ((j) ((in.swiggy.koordinates.compass.impl.c) this.f41623h).f85010f.getValue()).f84864a;
            eVar.getClass();
            if (eVar.f85061a == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && eVar.b == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                eVar = null;
            }
        }
        this.k3 = eVar;
        in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) observableField.b;
        boolean z = false;
        io.reactivex.disposables.a aVar3 = this.h2;
        if (iVar2 != null && (aVar = iVar2.N) != null) {
            aVar3.d(aVar.p(this.N2).i(this.O2).l(new d(new f(this, 1), 3), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(21), 19)));
        }
        io.reactivex.processors.c cVar = ((in.swiggy.android.discovery.datamanager.c) k4()).D;
        cVar.getClass();
        aVar3.d(new io.reactivex.internal.operators.flowable.e0(cVar, 1).k(new d(new f(this, 2), 4)));
        t4(new in.swiggy.android.discovery.pageskeleton.datamanager.c(((in.swiggy.android.discovery.datamanager.c) k4()).j()));
        in.swiggy.android.discovery.viewmodels.n nVar = (in.swiggy.android.discovery.viewmodels.n) lazy.getF87262a();
        nVar.getClass();
        nVar.E = str;
        this.u = com.google.android.play.core.appupdate.b.Q(80.0f, ((in.swiggy.android.commons.utils.contextservice.b) Y3()).f31949a);
        io.reactivex.disposables.b bVarL = ((in.swiggy.android.repositories.saveablecontexts.f) r4()).O.p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).l(new d(new f(this, 0), 1), new d(new in.swiggy.android.dagger.generated.c(20), 2));
        io.reactivex.internal.disposables.a aVar4 = this.y1;
        if (aVar4 == null) {
            Intrinsics.l("disposableContainer");
            throw null;
        }
        aVar4.b(bVarL);
        if (((in.swiggy.android.repositories.saveablecontexts.f) r4()).X().booleanValue() && ((in.swiggy.android.repositories.saveablecontexts.f) r4()).P().booleanValue()) {
            z = true;
        }
        ((in.swiggy.android.analytics.interfaces.a) h4().get()).a(((in.swiggy.android.analytics.interfaces.a) h4().get()).f(0, this.f41619d, "do_scenes_view", "dineout-scenes-view", JSONObjectInstrumentation.toString(new JSONObject(p0.g(new Pair("isLoggedIn", Boolean.valueOf(((in.swiggy.android.repositories.saveablecontexts.f) r4()).T())), new Pair("one_status", Boolean.valueOf(z)))))));
        H4();
    }

    public final String j() {
        return this.f41619d;
    }

    public final Boolean j4() {
        return this.V2;
    }

    public final in.swiggy.android.discovery.pageskeleton.datamanager.b k4() {
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.M;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("pageSkeletonDataManager");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k l4() {
        in.swiggy.android.mvvm.services.k kVar = this.U;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final ObservableBoolean m4() {
        return this.u2;
    }

    public final SharedPreferences n4() {
        SharedPreferences sharedPreferences = this.C0;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    public final boolean o4() {
        return this.P2;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.h2.dispose();
        S3();
        I4();
        io.reactivex.processors.b bVar = this.N;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.FALSE);
        io.reactivex.internal.disposables.a aVar = this.y1;
        if (aVar == null) {
            Intrinsics.l("disposableContainer");
            throw null;
        }
        io.reactivex.disposables.a aVar2 = aVar instanceof io.reactivex.disposables.a ? (io.reactivex.disposables.a) aVar : null;
        if (aVar2 != null) {
            aVar2.dispose();
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        S3();
        io.reactivex.processors.b bVar = this.N;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.FALSE);
        this.j3.l();
        Iterator<T> it = this.x2.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
        }
    }

    public final in.swiggy.android.splashcommon.b p4() {
        in.swiggy.android.splashcommon.b bVar = this.X;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("splashRevampUseCase");
        throw null;
    }

    public final void q4() {
        int iB;
        int iIntValue;
        f0 f0Var = this.f41622g;
        this.F.f(f0Var.c());
        boolean zU = ((in.swiggy.android.discovery.datamanager.c) f0Var.f42207a).u();
        Lazy lazy = this.j2;
        if (!zU || this.E.b) {
            dagger.a aVar = this.V1;
            if (aVar == null) {
                Intrinsics.l("lazyAppBarLayoutConfig");
                throw null;
            }
            iB = ((in.swiggy.android.clusterwidget.masthead.b) aVar.get()).b();
            iIntValue = ((Number) lazy.getF87262a()).intValue();
        } else {
            iB = f0Var.f();
            iIntValue = ((Number) lazy.getF87262a()).intValue();
        }
        this.G.f(iIntValue + iB);
    }

    public final in.swiggy.android.repositories.interfaces.a r4() {
        in.swiggy.android.repositories.interfaces.a aVar = this.c0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l(LogSubCategory.Action.USER);
        throw null;
    }

    public final void s4(in.swiggy.android.tejas.commons.error.s sVar, LinkedHashMap linkedHashMap) {
        in.swiggy.android.logging.error.a aVar = new in.swiggy.android.logging.error.a(this.f41619d, "mReferrer");
        Z3().p.f(true);
        in.swiggy.android.doutils.factories.a aVar2 = this.r;
        if (aVar2 != null) {
            aVar2.b(sVar, aVar);
        }
        this.s2.f(true);
        d4().f(BusinessLine.Events);
        this.t2.f(false);
        this.v2.f(false);
        in.swiggy.android.discovery.b.x(this.M2, false);
        this.w2.f(false);
        in.swiggy.android.analytics.newrelic.b bVar = this.V;
        if (bVar != null) {
            bVar.a("do_scenes_page_load_error", linkedHashMap);
        } else {
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
    }

    public final void t4(in.swiggy.android.discovery.pageskeleton.datamanager.e eVar) {
        BottomBarInfo data;
        BottomBarItemThemeConfig lightThemeConfigs = null;
        BottomBarEntity bottomBarEntityD = this.f41622g.d(this.n, null);
        if (!(eVar instanceof in.swiggy.android.discovery.pageskeleton.datamanager.c)) {
            in.swiggy.android.mndutils.theming.f fVarE4 = e4();
            fVarE4.f57454c[4] = null;
            fVarE4.g(fVarE4.b(), false, true);
        } else {
            in.swiggy.android.mndutils.theming.f fVarE5 = e4();
            if (bottomBarEntityD != null && (data = bottomBarEntityD.getData()) != null) {
                lightThemeConfigs = data.getLightThemeConfigs();
            }
            fVarE5.f(lightThemeConfigs, ThemeType.THEME_TYPE_DARK);
        }
    }

    public final void u4() {
        int i2 = c4().f19746a;
        ObservableBoolean observableBoolean = this.T2;
        if (i2 != -1) {
            observableBoolean.f(false);
            x4();
            String str = this.S2;
            if (str != null) {
                new Handler(Looper.getMainLooper()).post(new e(this, str, 0));
            }
            this.S2 = null;
            return;
        }
        ((ObservableBoolean) c4().f19748d).f(false);
        observableBoolean.f(true);
        this.r2 = false;
        if (this.q2 || this.R2 >= 4) {
            observableBoolean.f(false);
        } else {
            w4(null);
        }
    }

    public final boolean v4() {
        IFeatureFlags iFeatureFlags = this.f41626k;
        return com.bumptech.glide.e.J(iFeatureFlags.getValue("screenshot_capture_kill_switch"), iFeatureFlags.getValue("screenshot_capture_config"));
    }

    public final void w4(ApiSource apiSource) {
        this.q2 = true;
        ApiSource apiSource2 = ApiSource.Filters;
        if (apiSource != apiSource2 && this.r2) {
            this.w2.f(true);
        }
        if (apiSource == apiSource2) {
            in.swiggy.android.feature.scenes.viewmodel.b bVar = this.A;
            if (bVar != null) {
                bVar.S3();
            }
            ObservableArrayList observableArrayList = this.x2;
            Iterator<T> it = observableArrayList.iterator();
            it.getClass();
            while (it.hasNext()) {
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
                if ((aVar instanceof m) || (aVar instanceof in.swiggy.android.pagination.viewmodels.f)) {
                    it.remove();
                }
            }
            if (observableArrayList.contains(Z3())) {
                observableArrayList.remove(Z3());
            }
            in.swiggy.android.dineout.viewmodels.rdp.a aVar2 = this.f2;
            if (!observableArrayList.contains(aVar2)) {
                observableArrayList.add(aVar2);
            }
        }
        u1 u1Var = this.B2;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        this.B2 = n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new DineoutScenesViewModel$makeApiCall$$inlined$ioScope$1(null, this, apiSource), 2);
    }

    public final void x4() {
        int i2 = c4().f19746a;
        ObservableInt observableInt = this.G2;
        observableInt.f(i2);
        observableInt.b();
        ObservableInt observableInt2 = this.H2;
        observableInt2.f(180);
        observableInt2.b();
    }

    /* JADX WARN: Code duplicated, block: B:141:0x0326  */
    /* JADX WARN: Type inference failed for: r35v0, types: [kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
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
    public final void y4(in.swiggy.android.tejas.feature.listing.l lVar, in.swiggy.android.tejas.h hVar, ApiSource apiSource) throws Throwable {
        int i2;
        int iNextIndex;
        Throwable th;
        HashMap map;
        ListingCardEntity listingCardEntity;
        Object objB;
        q qVar;
        int i3;
        Object obj;
        Object obj2;
        ObservableField observableField;
        ObservableField observableField2;
        String strA;
        in.swiggy.android.clusterwidget.masthead.i iVarI4 = i4();
        in.swiggy.android.discovery.helpers.c cVar = this.e3;
        boolean z = true;
        iVarI4.w(lVar, false, cVar.i(apiSource, lVar) || cVar.c() == null);
        boolean z2 = i4().w.b;
        ObservableArrayList observableArrayList = this.x2;
        if (!z2 && apiSource != ApiSource.Filters && observableArrayList.isEmpty()) {
            observableArrayList.add(new in.swiggy.android.discovery.viewmodels.p(com.google.android.play.core.appupdate.b.Q(200.0f, ((in.swiggy.android.commons.utils.contextservice.b) Y3()).f31949a), 0));
        }
        if (this.r2 && (this.f41625j instanceof in.swiggy.android.discovery.models.c)) {
            i4().d(true);
        }
        if (cVar.i(apiSource, lVar)) {
            ((in.swiggy.android.clusterwidget.themedCluster.b) this.g3.getF87262a()).d(lVar);
        }
        List listI = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : listI) {
            if (!(((ListingCardEntity) obj3) instanceof in.swiggy.android.tejas.feature.listing.facets.model.b)) {
                arrayList.add(obj3);
            }
        }
        in.swiggy.android.tejas.feature.home.model.m mVarG = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).g();
        q qVar2 = this.f41621f;
        Throwable th2 = null;
        if (mVarG != null) {
            this.z2.d(mVarG, arrayList, !cVar.g(apiSource));
            in.swiggy.android.tejas.feature.listing.pagination.model.a aVarD = mVarG.d();
            String nextOffset = aVarD != null ? aVarD.getNextOffset() : null;
            if ((nextOffset == null || nextOffset.length() == 0) && (strA = mVarG.a()) != null) {
                qVar2.f42946m = strA;
            }
        }
        in.swiggy.android.clusterwidget.k kVarC = cVar.g(apiSource) ? cVar.c() : null;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj4 : observableArrayList) {
            if (obj4 instanceof m) {
                arrayList2.add(obj4);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((m) it.next()).S3(false);
        }
        List listF = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).f();
        if (listF != null && !listF.isEmpty()) {
            String strH = lVar.h();
            in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) this.s.b;
            if (iVar != null) {
                if (strH == null) {
                    strH = "null";
                }
                iVar.s0 = strH;
            }
            if (iVar != null) {
                iVar.p(listF);
            }
            n.w(ViewModelKt.getViewModelScope(this), null, null, new DineoutScenesViewModel$initDynamicWidgetPopUp$1(this, listF, null), 3);
            d4().j(false);
            n.w(ViewModelKt.getViewModelScope(this), null, null, new DineoutScenesViewModel$populateViewModels$2$1(this, listF, null), 3);
        }
        Iterator it2 = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i().iterator();
        int i4 = 0;
        int iC = 0;
        int iIndexOf = -1;
        while (true) {
            if (!it2.hasNext()) {
                ?? r35 = th2;
                boolean z3 = z;
                this.y2.f(iIndexOf);
                Iterator it3 = observableArrayList.iterator();
                int i5 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        i2 = -1;
                        break;
                    } else {
                        if (((in.swiggy.android.mvvm.base.a) it3.next()) instanceof m) {
                            i2 = i5;
                            break;
                        }
                        i5++;
                    }
                }
                if (i2 != -1) {
                    Object obj5 = observableArrayList.get(i2);
                    obj5.getClass();
                    ((m) obj5).S3(false);
                }
                ListIterator listIterator = observableArrayList.listIterator(observableArrayList.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (((in.swiggy.android.mvvm.base.a) listIterator.previous()) instanceof m) {
                            iNextIndex = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        iNextIndex = -1;
                        break;
                    }
                }
                if (iNextIndex != -1) {
                    Object obj6 = observableArrayList.get(iNextIndex);
                    obj6.getClass();
                    ((m) obj6).S3(z3);
                }
                if (apiSource == ApiSource.Filters) {
                    if (iC == 0) {
                        Z3().q.f("");
                        Z3().f47373h.f(in.swiggy.dls.componentkit.d.dls_ck_shimmer_bg_color);
                        Z3().p.f(false);
                        Z3().n.f(com.google.android.play.core.appupdate.b.Q(100.0f, ((in.swiggy.android.commons.utils.contextservice.b) Y3()).f31949a));
                        Z3().f47374i.f(Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) Y3()).b.c()));
                        Z3().f47375j.f(l4().getString(in.swiggy.android.commonapp.m.no_scenes_found_title));
                        Z3().f47377l.f(l4().getString(in.swiggy.android.commonapp.m.no_scenes_found_desc));
                        Z3().o.f(in.swiggy.android.dodineoutwidgets.c.scene_table_error);
                        if (!observableArrayList.contains(Z3())) {
                            observableArrayList.add(Z3());
                        }
                        if (!this.L2.b) {
                            x4();
                        }
                    } else {
                        in.swiggy.android.discovery.b.z(this.H2, com.google.android.play.core.appupdate.b.Q(80.0f, ((in.swiggy.android.commons.utils.contextservice.b) Y3()).f31949a));
                        in.swiggy.android.discovery.b.z(this.G2, c4().f19746a);
                    }
                }
                this.H = true;
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: in.swiggy.android.dinersone.viewmodel.scenes.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f41612a.H = false;
                    }
                }, 500L);
                this.t2.f(true);
                this.v2.f(true);
                q4();
                this.F2.f(this.r2);
                if (this.r2) {
                    n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), r35, new DineoutScenesViewModel$populateViewModels$$inlined$uiScope$1(r35, this, lVar), 2);
                }
                in.swiggy.android.pagination.d.e(this.z2, false, null, 0, null, null, false, 0, 0, 0, 510);
                ObservableBoolean observableBoolean = this.T2;
                if (observableBoolean.b) {
                    if (c4().f19746a != -1) {
                        x4();
                        String str = this.S2;
                        if (str != null) {
                            new Handler(Looper.getMainLooper()).post(new e(this, str, 1));
                        }
                        this.S2 = null;
                    } else {
                        int i6 = this.R2;
                        if (i6 < 4) {
                            this.R2 = i6 + 1;
                            observableBoolean.f(true);
                            if (!this.q2) {
                                w4(null);
                            }
                        } else {
                            observableBoolean.f(false);
                            this.w2.f(false);
                            this.S2 = null;
                        }
                    }
                }
                if (this.r2 || apiSource == ApiSource.PullToRefresh) {
                    d1();
                }
                ObservableBoolean observableBoolean2 = this.E2;
                observableBoolean2.f(true);
                observableBoolean2.b();
                this.p = false;
                return;
            }
            Object next = it2.next();
            int i7 = i4 + 1;
            if (i4 < 0) {
                Throwable th3 = th2;
                a0.p();
                throw th3;
            }
            ListingCardEntity listingCardEntity2 = (ListingCardEntity) next;
            if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.scenefloatingwidget.model.b) {
                this.I.f(((in.swiggy.android.tejas.feature.scenefloatingwidget.model.b) listingCardEntity2).a());
                qVar = qVar2;
                th = th2;
                z = z;
            } else {
                boolean z4 = listingCardEntity2 instanceof ContainerWithElementsV2Entity;
                HashMap map2 = this.o2;
                if (z4) {
                    ContainerWithElementsV2Entity containerWithElementsV2Entity = (ContainerWithElementsV2Entity) listingCardEntity2;
                    in.swiggy.android.feature.scenes.viewmodel.b bVar = this.A;
                    if (bVar == null) {
                        dagger.a aVar = this.c1;
                        if (aVar == null) {
                            Throwable th4 = th2;
                            Intrinsics.l("viewModelFactory");
                            throw th4;
                        }
                        Object obj7 = aVar.get();
                        obj7.getClass();
                        th = th2;
                        objB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj7, i4, containerWithElementsV2Entity, observableArrayList, map2, qVar2.c(), new g(this, 8), null, 64);
                        map = map2;
                        if (objB == null) {
                            dagger.a aVar2 = this.Y;
                            if (aVar2 == null) {
                                Intrinsics.l("widgetRegistry");
                                throw th;
                            }
                            Object obj8 = aVar2.get();
                            obj8.getClass();
                            objB = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj8, i4, containerWithElementsV2Entity, null, new g(this, 9), map, qVar2.c(), 4);
                        }
                        if (objB instanceof in.swiggy.android.feature.scenes.viewmodel.b) {
                            dagger.b bVar2 = this.P;
                            if (bVar2 == null) {
                                Intrinsics.l("containerWithElementsV2ViewmodelMemberInjector");
                                throw th;
                            }
                            bVar2.injectMembers(objB);
                            in.swiggy.android.feature.scenes.viewmodel.b bVar3 = (in.swiggy.android.feature.scenes.viewmodel.b) objB;
                            this.A = bVar3;
                            bVar3.R3(containerWithElementsV2Entity.getData());
                        }
                    } else {
                        th = th2;
                        map = map2;
                        bVar.R3(containerWithElementsV2Entity.getData());
                        objB = this.A;
                    }
                    listingCardEntity = listingCardEntity2;
                } else {
                    th = th2;
                    map = map2;
                    dagger.a aVar3 = this.c1;
                    if (aVar3 == null) {
                        Intrinsics.l("viewModelFactory");
                        throw th;
                    }
                    Object obj9 = aVar3.get();
                    obj9.getClass();
                    listingCardEntity = listingCardEntity2;
                    objB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj9, i4, listingCardEntity, observableArrayList, map, qVar2.c(), new g(this, 6), null, 64);
                    if (objB == null) {
                        dagger.a aVar4 = this.Y;
                        if (aVar4 == null) {
                            Intrinsics.l("widgetRegistry");
                            throw th;
                        }
                        Object obj10 = aVar4.get();
                        obj10.getClass();
                        objB = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj10, i4, listingCardEntity, null, new g(this, 7), map, qVar2.c(), 4);
                    }
                }
                if (objB instanceof in.swiggy.android.clusterwidget.k) {
                    in.swiggy.android.clusterwidget.k kVar = (in.swiggy.android.clusterwidget.k) objB;
                    if (kVarC == null) {
                        dagger.a aVar5 = this.Y;
                        if (aVar5 == null) {
                            Intrinsics.l("widgetRegistry");
                            throw th;
                        }
                        Object obj11 = aVar5.get();
                        obj11.getClass();
                        in.swiggy.android.listingkit.widgets.c cVar2 = (in.swiggy.android.listingkit.widgets.c) obj11;
                        dagger.a aVar6 = this.c1;
                        if (aVar6 == null) {
                            Intrinsics.l("viewModelFactory");
                            throw th;
                        }
                        Object obj12 = aVar6.get();
                        obj12.getClass();
                        in.swiggy.android.viewmodelfactoryutils.l lVar2 = (in.swiggy.android.viewmodelfactoryutils.l) obj12;
                        HashMap map3 = (HashMap) this.X2.getF87262a();
                        k kVar2 = this.S;
                        if (kVar2 == null) {
                            Intrinsics.l("storeIdRepository");
                            throw th;
                        }
                        String strF = kVar2.f(StoreType.PRIMARY);
                        in.swiggy.android.clusterwidget.k.I0(kVar, cVar2, lVar2, map, map3, strF != null ? strF : "", 64);
                        if (kVar.S != null) {
                            kVar.init();
                        }
                    } else {
                        cVar.k(kVar);
                    }
                    objB = th;
                }
                if (objB instanceof y) {
                    ObservableField observableField3 = this.J;
                    if (observableField3.b == null) {
                        observableField3.f(objB);
                        y yVar = (y) observableField3.b;
                        if (yVar != null) {
                            i3 = iIndexOf;
                            qVar = qVar2;
                            yVar.i3 = new DineoutScenesViewModel$populateViewModels$3$1$1(0, this, i.class, "onFacetClicked", "onFacetClicked()V", 0);
                        } else {
                            qVar = qVar2;
                            i3 = iIndexOf;
                        }
                    } else {
                        qVar = qVar2;
                        i3 = iIndexOf;
                    }
                    obj = th;
                } else {
                    qVar = qVar2;
                    z = z;
                    th = th;
                    i3 = iIndexOf;
                    obj = objB;
                }
                ObservableField observableField4 = this.t;
                Object obj13 = (observableField4.b == null || apiSource != ApiSource.Filters || (obj instanceof in.swiggy.android.feature.scenes.viewmodel.b)) ? obj : th;
                if (obj13 instanceof in.swiggy.android.discovery.viewmodels.r) {
                    observableField4.f(obj13);
                    in.swiggy.android.discovery.viewmodels.r rVar = (in.swiggy.android.discovery.viewmodels.r) observableField4.b;
                    if (rVar != null) {
                        rVar.b2();
                        rVar.init();
                        obj2 = obj13;
                        rVar.e3 = new DineoutScenesViewModel$populateViewModels$3$2$1(0, this, i.class, "onFacetClicked", "onFacetClicked()V", 0);
                    } else {
                        obj2 = obj13;
                    }
                    c4().f19746a = observableArrayList.size() + 1;
                } else {
                    th = th;
                    obj2 = obj13;
                }
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
                    in.swiggy.android.tejas.feature.listing.facets.model.b bVar4 = (in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity;
                    if (bVar4.a().b() == CardFacetType.FACET_WIDGET_TYPE_DEFAULT) {
                        iC = bVar4.a().c();
                        String strValueOf = String.valueOf(iC);
                        in.swiggy.android.discovery.viewmodels.r rVar2 = (in.swiggy.android.discovery.viewmodels.r) observableField4.b;
                        if (rVar2 != null && (observableField2 = rVar2.n3) != null) {
                            observableField2.f(strValueOf);
                        }
                        in.swiggy.android.discovery.viewmodels.r rVar3 = (in.swiggy.android.discovery.viewmodels.r) observableField4.b;
                        if (rVar3 != null && (observableField = rVar3.n3) != null) {
                            observableField.b();
                        }
                    }
                }
                if (obj2 == null) {
                    iIndexOf = i3;
                } else if (obj2 instanceof in.swiggy.android.feature.scenes.viewmodel.b) {
                    m mVarV = t.v(observableArrayList);
                    if (mVarV != null) {
                        iIndexOf = observableArrayList.indexOf(mVarV);
                        ((in.swiggy.android.feature.scenes.viewmodel.b) obj2).T3(mVarV);
                    } else {
                        iIndexOf = i3;
                    }
                    Iterator it4 = ((in.swiggy.android.feature.scenes.viewmodel.b) obj2).V3().iterator();
                    while (it4.hasNext()) {
                        observableArrayList.add((m) it4.next());
                    }
                } else {
                    observableArrayList.add(obj2);
                    iIndexOf = i3;
                }
            }
            z = z;
            qVar2 = qVar;
            i4 = i7;
            th2 = th;
        }
    }

    public final void z4(boolean z) {
        if (this.Q2) {
            return;
        }
        Boolean bool = this.V2;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.e(bool, bool2)) {
            return;
        }
        if (z) {
            n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new DineoutScenesViewModel$prefetchOnboardingStatusForOnboardingDialog$$inlined$ioScope$1(null, this), 2);
        } else {
            this.V2 = bool2;
        }
    }
}
