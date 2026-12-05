package in.swiggy.android.rive;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import app.rive.runtime.kotlin.core.Loop;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remoterive.RiveEventAction;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b implements in.swiggy.android.listingkit.interfaces.g {
    public io.reactivex.d A;
    public final in.swiggy.android.mvvm.utils.b A0;
    public final Lazy A1;
    public q B;
    public in.swiggy.android.analytics.newrelic.b C;
    public final ObservableBoolean C0;
    public final LinkedHashSet C1;
    public in.swiggy.android.commonsui.utils.p D;
    public IFeatureFlags E;
    public final Lazy F;
    public final Lazy G;
    public final String H;
    public final String I;
    public final String J;
    public final String K;
    public final Lazy L;
    public final q0 M;
    public final ObservableField N;
    public final HashMap O;
    public final ObservableBoolean P;
    public final ObservableField Q;
    public final ObservableBoolean R;
    public final String S;
    public final Loop T;
    public final Lazy T1;
    public final String U;
    public final String V;
    public final int W;
    public final String X;
    public u1 Y;
    public u1 Z;
    public boolean c0;
    public final ObservableBoolean c1;
    public final q0 e1;
    public final q0 g1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.grid.model.remoterive.a f62916k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f62917l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f62918m;
    public final kotlin.jvm.functions.d n;
    public final String o;
    public final String p;
    public LambdaSubscriber p0;
    public final q0 p1;
    public final String q;
    public final in.swiggy.android.commons.utils.contextservice.c r;
    public final BusinessLine s;
    public final int t;
    public final int u;
    public final Map v;
    public final GridItemOrdering w;
    public final Function0 x;
    public final in.swiggy.android.dls.titleBar.delegate.f x1;
    public final AnalyticsData y;
    public final Lazy y1;
    public dagger.a z;

    /* JADX WARN: Code duplicated, block: B:50:0x0180  */
    /* JADX WARN: Illegal instructions before constructor call */
    public e(in.swiggy.android.tejas.feature.home.grid.model.remoterive.a aVar, int i2, int i3, kotlin.jvm.functions.d dVar, String str, String str2, int i4, String str3, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.mvvm.services.k kVar, String str4, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, BusinessLine businessLine, int i5, int i6, Map map, GridItemOrdering gridItemOrdering, Function0 function0, AnalyticsData analyticsData) {
        Loop loop;
        String value;
        String context;
        String value2;
        String impressionObjectName;
        dVar.getClass();
        str.getClass();
        str3.getClass();
        aVar2.getClass();
        kVar.getClass();
        str4.getClass();
        bVar.getClass();
        cVar.getClass();
        businessLine.getClass();
        super(aVar2, (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) ? "impression-image-card-item" : impressionObjectName, (analyticsData == null || (value2 = analyticsData.getValue()) == null) ? aVar.a().getId() : value2, (analyticsData == null || (context = analyticsData.getContext()) == null) ? str2 : context, "click-image-card-item", (analyticsData == null || (value = analyticsData.getValue()) == null) ? aVar.a().getId() : value, str2, i4);
        this.f62916k = aVar;
        this.f62917l = i2;
        this.f62918m = i3;
        this.n = dVar;
        this.o = str;
        this.p = str3;
        this.q = str4;
        this.r = cVar;
        this.s = businessLine;
        this.t = i5;
        this.u = i6;
        this.v = map;
        this.w = gridItemOrdering;
        this.x = function0;
        this.y = analyticsData;
        this.F = LazyKt.lazy(new in.swiggy.android.payment.utility.placeorder.e(6, kVar, this));
        final int i7 = 0;
        this.G = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.rive.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                boolean z = false;
                e eVar = this.b;
                switch (i8) {
                    case 0:
                        IFeatureFlags iFeatureFlags = eVar.E;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value3 = iFeatureFlags.getValue("grid_item_rive_use_swiggy_file_v2");
                        if (value3 == null) {
                            value3 = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value3, true));
                    case 1:
                        try {
                            z = Boolean.parseBoolean(eVar.f62916k.a().c());
                            break;
                        } catch (Exception unused) {
                        }
                        return Boolean.valueOf(z);
                    case 2:
                        return ((j) eVar.A1.getF87262a()).f62925e;
                    case 3:
                        if (eVar.Q0() && ((Boolean) eVar.G.getF87262a()).booleanValue()) {
                            z = true;
                        }
                        return new j(z, eVar.f62916k.a().getRiveEventActions(), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(eVar, 6));
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String str5 = eVar.q;
                        String str6 = eVar.o;
                        AnalyticsData analyticsData2 = eVar.f62916k.getAnalyticsData();
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str5, str6, extraData);
                }
            }
        });
        this.H = aVar.a().e();
        this.I = aVar.a().a();
        this.J = aVar.a().f();
        this.K = aVar.a().b();
        final int i8 = 1;
        this.L = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.rive.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                boolean z = false;
                e eVar = this.b;
                switch (i9) {
                    case 0:
                        IFeatureFlags iFeatureFlags = eVar.E;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value3 = iFeatureFlags.getValue("grid_item_rive_use_swiggy_file_v2");
                        if (value3 == null) {
                            value3 = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value3, true));
                    case 1:
                        try {
                            z = Boolean.parseBoolean(eVar.f62916k.a().c());
                            break;
                        } catch (Exception unused) {
                        }
                        return Boolean.valueOf(z);
                    case 2:
                        return ((j) eVar.A1.getF87262a()).f62925e;
                    case 3:
                        if (eVar.Q0() && ((Boolean) eVar.G.getF87262a()).booleanValue()) {
                            z = true;
                        }
                        return new j(z, eVar.f62916k.a().getRiveEventActions(), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(eVar, 6));
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String str5 = eVar.q;
                        String str6 = eVar.o;
                        AnalyticsData analyticsData2 = eVar.f62916k.getAnalyticsData();
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str5, str6, extraData);
                }
            }
        });
        this.M = kotlinx.coroutines.flow.i.a(null);
        this.N = new ObservableField();
        this.O = p0.e(new Pair("widgetId", str), new Pair("bannerId", aVar.a().getId()));
        this.P = new ObservableBoolean(false);
        this.Q = new ObservableField();
        this.R = new ObservableBoolean(false);
        AccessibilityData accessibility = aVar.a().getAccessibility();
        this.S = accessibility != null ? accessibility.getAltText() : null;
        String strD = aVar.a().d();
        if (strD == null) {
            loop = Loop.AUTO;
        } else {
            int iHashCode = strD.hashCode();
            if (iHashCode != -1321248128) {
                if (iHashCode != -428309366) {
                    if (iHashCode == 3327652 && strD.equals("loop")) {
                        loop = Loop.LOOP;
                    } else {
                        loop = Loop.AUTO;
                    }
                } else if (strD.equals("pingPong")) {
                    loop = Loop.PINGPONG;
                } else {
                    loop = Loop.AUTO;
                }
            } else if (strD.equals("oneShot")) {
                loop = Loop.ONESHOT;
            } else {
                loop = Loop.AUTO;
            }
        }
        this.T = loop;
        this.U = "image_card";
        this.V = aVar.a().getId();
        this.W = i4;
        this.X = "collection";
        final int i9 = 2;
        this.A0 = new in.swiggy.android.mvvm.utils.b(this, i9);
        this.C0 = new ObservableBoolean(false);
        this.c1 = new ObservableBoolean(false);
        this.e1 = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        this.g1 = kotlinx.coroutines.flow.i.a(0);
        this.p1 = kotlinx.coroutines.flow.i.a(Boolean.TRUE);
        this.x1 = new in.swiggy.android.dls.titleBar.delegate.f(this, 16);
        this.y1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.rive.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i10 = i9;
                boolean z = false;
                e eVar = this.b;
                switch (i10) {
                    case 0:
                        IFeatureFlags iFeatureFlags = eVar.E;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value3 = iFeatureFlags.getValue("grid_item_rive_use_swiggy_file_v2");
                        if (value3 == null) {
                            value3 = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value3, true));
                    case 1:
                        try {
                            z = Boolean.parseBoolean(eVar.f62916k.a().c());
                            break;
                        } catch (Exception unused) {
                        }
                        return Boolean.valueOf(z);
                    case 2:
                        return ((j) eVar.A1.getF87262a()).f62925e;
                    case 3:
                        if (eVar.Q0() && ((Boolean) eVar.G.getF87262a()).booleanValue()) {
                            z = true;
                        }
                        return new j(z, eVar.f62916k.a().getRiveEventActions(), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(eVar, 6));
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String str5 = eVar.q;
                        String str6 = eVar.o;
                        AnalyticsData analyticsData2 = eVar.f62916k.getAnalyticsData();
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str5, str6, extraData);
                }
            }
        });
        final int i10 = 3;
        this.A1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.rive.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11 = i10;
                boolean z = false;
                e eVar = this.b;
                switch (i11) {
                    case 0:
                        IFeatureFlags iFeatureFlags = eVar.E;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value3 = iFeatureFlags.getValue("grid_item_rive_use_swiggy_file_v2");
                        if (value3 == null) {
                            value3 = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value3, true));
                    case 1:
                        try {
                            z = Boolean.parseBoolean(eVar.f62916k.a().c());
                            break;
                        } catch (Exception unused) {
                        }
                        return Boolean.valueOf(z);
                    case 2:
                        return ((j) eVar.A1.getF87262a()).f62925e;
                    case 3:
                        if (eVar.Q0() && ((Boolean) eVar.G.getF87262a()).booleanValue()) {
                            z = true;
                        }
                        return new j(z, eVar.f62916k.a().getRiveEventActions(), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(eVar, 6));
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String str5 = eVar.q;
                        String str6 = eVar.o;
                        AnalyticsData analyticsData2 = eVar.f62916k.getAnalyticsData();
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str5, str6, extraData);
                }
            }
        });
        this.C1 = new LinkedHashSet();
        final int i11 = 4;
        this.T1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.rive.b
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i12 = i11;
                boolean z = false;
                e eVar = this.b;
                switch (i12) {
                    case 0:
                        IFeatureFlags iFeatureFlags = eVar.E;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value3 = iFeatureFlags.getValue("grid_item_rive_use_swiggy_file_v2");
                        if (value3 == null) {
                            value3 = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value3, true));
                    case 1:
                        try {
                            z = Boolean.parseBoolean(eVar.f62916k.a().c());
                            break;
                        } catch (Exception unused) {
                        }
                        return Boolean.valueOf(z);
                    case 2:
                        return ((j) eVar.A1.getF87262a()).f62925e;
                    case 3:
                        if (eVar.Q0() && ((Boolean) eVar.G.getF87262a()).booleanValue()) {
                            z = true;
                        }
                        return new j(z, eVar.f62916k.a().getRiveEventActions(), new in.swiggy.android.mxn.feature.dineout.entityTile.ui.g(eVar, 6));
                    default:
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String str5 = eVar.q;
                        String str6 = eVar.o;
                        AnalyticsData analyticsData2 = eVar.f62916k.getAnalyticsData();
                        Map<String, String> extraData = analyticsData2 != null ? analyticsData2.getExtraData() : null;
                        aVar3.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(str5, str6, extraData);
                }
            }
        });
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.U;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    public final void M0() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        u1 u1Var = this.Z;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.Z = null;
        u1 u1Var2 = this.Y;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.Y = null;
        ((j) this.A1.getF87262a()).b();
        LambdaSubscriber lambdaSubscriber = this.p0;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        this.p0 = null;
        q qVar = this.B;
        if (qVar != null) {
            qVar.release();
        }
        this.B = null;
        WeakReference<LifecycleOwner> lifecycleOwner2 = getLifecycleOwner();
        if (lifecycleOwner2 == null || (lifecycleOwner = lifecycleOwner2.get()) == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
            return;
        }
        lifecycle.removeObserver(this.A0);
    }

    public final ArrayList P0(Map map) {
        ArrayList arrayList;
        BusinessLine businessLine = this.s;
        BusinessLine businessLine2 = BusinessLine.Instamart;
        Function0 function0 = this.x;
        if (businessLine != businessLine2) {
            if (function0 != null) {
                return (ArrayList) function0.invoke();
            }
            return null;
        }
        HashMap map2 = new HashMap(map);
        map2.put("screenName", this.p);
        map2.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID);
        map2.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
        map2.remove("requestId");
        map2.remove("bl");
        map2.remove("storeId");
        ArrayList arrayList2 = new ArrayList();
        if (function0 != null && (arrayList = (ArrayList) function0.invoke()) != null) {
            arrayList2.addAll(arrayList);
        }
        arrayList2.add(map2);
        return arrayList2;
    }

    public final boolean Q0() {
        return ((Boolean) this.L.getF87262a()).booleanValue();
    }

    public final Map R0() {
        return (Map) this.T1.getF87262a();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.X;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return Integer.valueOf(this.W);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        q0 q0Var = this.g1;
        q0Var.getClass();
        q0Var.l(null, numValueOf);
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        LifecycleOwner lifecycleOwner2;
        LifecycleOwner lifecycleOwner3;
        LifecycleCoroutineScope lifecycleScope2;
        super.init();
        M0();
        ObservableBoolean observableBoolean = this.P;
        observableBoolean.f(false);
        observableBoolean.f(!((Boolean) this.e1.getValue()).booleanValue());
        in.swiggy.android.commonsui.utils.p pVar = this.D;
        u1 u1VarW = null;
        if (pVar == null) {
            Intrinsics.l("lottieThumbnailUtils");
            throw null;
        }
        in.swiggy.android.tejas.feature.home.grid.model.remoterive.a aVar = this.f62916k;
        this.Q.f(in.swiggy.android.commonsui.utils.p.b(pVar, aVar.a().getThumbnail(), this.f62918m, this.f62917l, aVar.a().getShouldShowThumbnail(), 112));
        u1 u1Var = this.Y;
        if (u1Var != null) {
            u1Var.e(null);
        }
        WeakReference<LifecycleOwner> lifecycleOwner4 = getLifecycleOwner();
        this.Y = (lifecycleOwner4 == null || (lifecycleOwner3 = lifecycleOwner4.get()) == null || (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner3)) == null) ? null : kotlinx.coroutines.n.w(lifecycleScope2, null, null, new GridItemRemoteRiveViewModel$initRiveRemoteConfig$1(this, null), 3);
        io.reactivex.d dVar = this.A;
        if (dVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        this.p0 = (LambdaSubscriber) dVar.k(new in.swiggy.android.payment.services.eligibility.a(new c(this, 0), 23));
        WeakReference<LifecycleOwner> lifecycleOwner5 = getLifecycleOwner();
        if (lifecycleOwner5 != null && (lifecycleOwner2 = lifecycleOwner5.get()) != null) {
            Lifecycle lifecycle = lifecycleOwner2.getLifecycle();
            in.swiggy.android.mvvm.utils.b bVar = this.A0;
            lifecycle.removeObserver(bVar);
            lifecycleOwner2.getLifecycle().addObserver(bVar);
        }
        u1 u1Var2 = this.Z;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        WeakReference<LifecycleOwner> lifecycleOwner6 = getLifecycleOwner();
        if (lifecycleOwner6 != null && (lifecycleOwner = lifecycleOwner6.get()) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
            u1VarW = kotlinx.coroutines.n.w(lifecycleScope, null, null, new GridItemRemoteRiveViewModel$setupStateFlowObservers$1(this, null), 3);
        }
        this.Z = u1VarW;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.p;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void m(Map map) {
        String impressionObjectName;
        if (this.f69577i) {
            return;
        }
        Map mapR0 = R0();
        if (map != null) {
            mapR0.putAll(map);
        }
        if (this.c0) {
            mapR0.put("motion_sensor_enabled", "true");
        }
        GridItemOrdering gridItemOrdering = this.w;
        in.swiggy.android.dovoucher.di.a.C(mapR0, this.v, this.s, this.f69576h, this.t, this.u, gridItemOrdering == null ? GridItemOrdering.COLUMN_WISE : gridItemOrdering, this.x);
        String str = this.f69571c;
        String str2 = str == null ? "-" : str;
        int i2 = this.f69576h;
        in.swiggy.android.analytics.gtm.c cVarS = this.f69570a.s(this.p, this.b, str2, i2 + 1, this.f69572d, mapR0);
        in.swiggy.android.analytics.interfaces.a aVar = this.f69570a;
        aVar.a(cVarS);
        for (RiveEventAction riveEventAction : this.f62916k.a().getRiveEventActions()) {
            AnalyticsData analytics = riveEventAction.getAnalytics();
            if (analytics != null && (impressionObjectName = analytics.getImpressionObjectName()) != null && !StringsKt.T(impressionObjectName) && this.C1.add(riveEventAction.getKey())) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(mapR0);
                Map<String, String> extraData = analytics.getExtraData();
                if (extraData == null) {
                    extraData = p0.c();
                }
                linkedHashMap.putAll(extraData);
                if (this.c0) {
                    linkedHashMap.put("motionSensorEnabled", "true");
                }
                in.swiggy.android.dovoucher.di.a.C(linkedHashMap, this.v, this.s, this.f69576h, this.t, this.u, gridItemOrdering == null ? GridItemOrdering.COLUMN_WISE : gridItemOrdering, this.x);
                String screenName = analytics.getScreenName();
                if (screenName == null) {
                    screenName = this.p;
                }
                String str3 = screenName;
                String value = analytics.getValue();
                if (value == null) {
                    value = str == null ? "-" : str;
                }
                Integer position = analytics.getPosition();
                aVar.a(this.f69570a.s(str3, impressionObjectName, value, position != null ? position.intValue() : i2, this.f69572d, linkedHashMap));
            }
            gridItemOrdering = gridItemOrdering;
        }
        this.f69577i = true;
    }

    public final void onClick() {
        String type;
        String strN;
        AnalyticsData analyticsDataCopyWithExtraParams;
        Map<String, String> extraData;
        in.swiggy.android.tejas.feature.home.grid.model.remoterive.a aVar = this.f62916k;
        CTA ctaAction = aVar.a().getCtaAction();
        AnalyticsData analyticsData = this.y;
        Map mapR0 = (analyticsData == null || (analyticsDataCopyWithExtraParams = analyticsData.copyWithExtraParams(R0())) == null || (extraData = analyticsDataCopyWithExtraParams.getExtraData()) == null) ? R0() : new LinkedHashMap(extraData);
        GridItemOrdering gridItemOrdering = this.w;
        if (gridItemOrdering == null) {
            gridItemOrdering = GridItemOrdering.COLUMN_WISE;
        }
        in.swiggy.android.dovoucher.di.a.C(mapR0, this.v, this.s, this.f69576h, this.t, this.u, gridItemOrdering, this.x);
        Z0(mapR0);
        if (ctaAction == null || (type = ctaAction.getType()) == null) {
            return;
        }
        CTA ctaAction2 = aVar.a().getCtaAction();
        if (ctaAction2 == null || (strN = ctaAction2.getLink()) == null) {
            strN = "";
        }
        if (StringsKt.K(strN, "SWIGGY_ONE", false)) {
            strN = com.airbnb.lottie.compose.a.n(strN.concat(StringsKt.K(strN, "?", false) ? "&" : "?"), "source_widget_type=", this.o, "&source_banner_id=", aVar.a().getId());
        }
        this.n.invoke(type, strN, null, P0(mapR0));
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.V;
    }
}
