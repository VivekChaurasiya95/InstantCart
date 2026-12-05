package in.swiggy.android.feature.search.facets;

import android.content.SharedPreferences;
import androidx.compose.runtime.s0;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionType;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetViewType;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f extends in.swiggy.android.mvvm.lifecycle.a implements in.swiggy.android.listingkit.interfaces.i, in.swiggy.android.interfaces.c {
    public Long A0;
    public final ObservableBoolean A1;
    public final in.swiggy.android.feature.rating.sampling.ui.c B;
    public Long C0;
    public final ObservableBoolean C1;
    public String D;
    public final ObservableArrayList K;
    public final ObservableBoolean L;
    public final ObservableInt M;
    public s0 N;
    public final ObservableBoolean O;
    public final ObservableBoolean P;
    public int Q;
    public int R;
    public final Lazy S;
    public final Lazy T;
    public final u T1;
    public final ObservableArrayList U;
    public final ObservableInt U1;
    public final Lazy V;
    public final ObservableInt V1;
    public final Lazy W;
    public final ObservableInt W1;
    public boolean X;
    public final ObservableInt X1;
    public boolean Y;
    public int Y1;
    public final HashMap Z;
    public int Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnalyticsData f50292a;
    public int a2;
    public dagger.b b;
    public int b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dagger.b f50293c;
    public final HashMap c0;
    public IFeatureFlags c1;
    public boolean c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.b f50294d;
    public in.swiggy.android.facets.a d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.b f50295e;
    public String e1;
    public final ObservableField e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.b f50296f;
    public int f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.b f50297g;
    public in.swiggy.android.tejas.feature.listing.facets.model.n g1;
    public final Lazy g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.b f50298h;
    public final Lazy h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.b f50299i;
    public final Lazy i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f50300j;
    public final e j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public SharedPreferences f50301k;
    public final e k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f50302l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.j f50303m;
    public in.swiggy.android.commonsui.utils.dls.i n;
    public in.swiggy.android.smart_filters.j o;
    public in.swiggy.android.smart_filters.f p;
    public Pair p0;
    public final in.swiggy.android.listingkit.f p1;
    public in.swiggy.android.smart_filters.g q;
    public in.swiggy.android.food.pageviewmodels.d r;
    public c0 s;
    public in.swiggy.android.listingkit.handlers.c t;
    public in.swiggy.android.smart_filters.localsearch.c w;
    public final in.swiggy.android.listingkit.f x1;
    public final in.swiggy.android.listingkit.c y1;
    public final ArrayList u = new ArrayList();
    public final ArrayList v = new ArrayList();
    public final ObservableBoolean x = new ObservableBoolean(false);
    public final ObservableBoolean y = new ObservableBoolean(false);
    public final ObservableField z = new ObservableField();
    public final ObservableField A = new ObservableField();
    public final ObservableBoolean C = new ObservableBoolean(false);
    public final ObservableInt E = new ObservableInt(0);
    public boolean F = true;
    public final ObservableInt G = new ObservableInt();
    public final Lazy H = LazyKt.lazy(new d(this, 4));
    public final Lazy I = LazyKt.lazy(new d(this, 7));
    public final ObservableField J = new ObservableField("");

    /* JADX WARN: Multi-variable type inference failed */
    public f(AnalyticsData analyticsData) {
        this.f50292a = analyticsData;
        int i2 = 0;
        int i3 = 13;
        this.B = new in.swiggy.android.feature.rating.sampling.ui.c(i3);
        new ObservableArrayList();
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.K = observableArrayList;
        this.L = new ObservableBoolean(false);
        this.M = new ObservableInt(-1);
        this.O = new ObservableBoolean(true);
        this.P = new ObservableBoolean(false);
        this.S = LazyKt.lazy(new d(this, i2));
        this.T = LazyKt.lazy(new d(this, 8));
        ObservableArrayList observableArrayList2 = new ObservableArrayList();
        this.U = observableArrayList2;
        this.V = LazyKt.lazy(new d(this, 9));
        this.W = LazyKt.lazy(new d(this, 10));
        this.X = true;
        this.Z = new HashMap();
        this.c0 = new HashMap();
        new HashMap();
        this.p1 = new in.swiggy.android.listingkit.f((List) observableArrayList2, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 510);
        this.x1 = new in.swiggy.android.listingkit.f((List) observableArrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) (null == true ? 1 : 0), (Integer) (null == true ? 1 : 0), (BusinessLine) (null == true ? 1 : 0), (in.swiggy.android.commonsui.lifecycle.a) (null == true ? 1 : 0), false, 510);
        this.y1 = new in.swiggy.android.listingkit.c();
        this.A1 = new ObservableBoolean();
        this.C1 = new ObservableBoolean(false);
        this.T1 = new u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, true, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 56);
        this.U1 = new ObservableInt(0);
        this.V1 = new ObservableInt(0);
        this.W1 = new ObservableInt(0);
        this.X1 = new ObservableInt(0);
        this.Z1 = -1;
        this.a2 = -1;
        this.e2 = new ObservableField(new Pair(-1, ""));
        this.f2 = -1;
        this.g2 = LazyKt.lazy(new d(this, 11));
        this.h2 = LazyKt.lazy(new d(this, 12));
        this.i2 = LazyKt.lazy(new d(this, i3));
        this.j2 = new e(this, i2);
        this.k2 = new e(this, 1);
    }

    public static boolean x1(in.swiggy.android.tejas.feature.listing.facets.model.e eVar) {
        in.swiggy.android.tejas.feature.listing.facets.model.l lVarN = eVar.n();
        if (lVarN != null) {
            return (Intrinsics.e(lVarN.getSelectedMin(), lVarN.getMin()) && Intrinsics.e(lVarN.getSelectedMax(), lVarN.getMax())) ? false : true;
        }
        return false;
    }

    public void A1(boolean z) {
        this.P.f(z);
    }

    public void B1(boolean z) {
        this.O.f(z);
    }

    public void D1(in.swiggy.android.listingkit.handlers.c cVar) {
        this.t = cVar;
    }

    public final void E1(boolean z) {
        this.F = z;
        if (z) {
            this.D = null;
        }
    }

    public void F0(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, int i2) {
        AnalyticsData analyticsData;
        AnalyticsData analyticsData2;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        boolean z = false;
        for (Object obj : eVar.e()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.tejas.feature.listing.facets.model.d dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) obj;
            arrayList.add(dVar.a());
            if (dVar.a().getSelected()) {
                I0(eVar, dVar.a());
                z = true;
            }
            i3 = i4;
        }
        AnalyticsData analyticsDataL = l();
        if (analyticsDataL != null) {
            AnalyticsData analyticsData3 = new AnalyticsData(analyticsDataL.getScreenName(), null, "widget=one-benefit", "impression-filter-widget", null, null, null, null, 242, null);
            analyticsData2 = new AnalyticsData(analyticsDataL.getScreenName(), eVar.j(), String.valueOf(z), "impression-filter-widget-item", "click-filter-widget-item", null, null, null, 224, null);
            analyticsData = analyticsData3;
        } else {
            analyticsData = null;
            analyticsData2 = null;
        }
        s sVar = new s(eVar, i2 + 1, z, eVar.k(), analyticsData, analyticsData2, new in.swiggy.android.customisationsheets.sheets.viewmodels.h(15, this, eVar));
        dagger.b bVar = this.f50294d;
        if (bVar == null) {
            Intrinsics.l("itemOverlayFacetViewMOdelMembersInjector");
            throw null;
        }
        bVar.injectMembers(sVar);
        this.U.add(sVar);
    }

    public final void F1(boolean z) {
        in.swiggy.android.smart_filters.j jVar;
        this.Y = z;
        if (z && (jVar = this.o) != null && jVar.n) {
            p1().f(0);
        } else {
            p1().f(h1().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.i
    public final void H(boolean z) {
        this.C1.f(z);
    }

    public final void I0(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, Facet facet) {
        facet.getClass();
        String strJ = eVar.j();
        HashMap map = this.c0;
        List arrayList = map.containsKey(strJ) ? (List) map.get(eVar.j()) : new ArrayList();
        if (arrayList != null) {
            arrayList.add(facet);
        }
        if (arrayList != null) {
            map.put(eVar.j(), arrayList);
            if (this.Y) {
                in.swiggy.android.smart_filters.f fVar = this.p;
                if (fVar != null) {
                    fVar.f64441a.put(eVar.j(), arrayList);
                } else {
                    Intrinsics.l("smartFiltersManager");
                    throw null;
                }
            }
        }
    }

    public void J1() {
    }

    public final void K0() {
        ObservableBoolean observableBoolean = this.x;
        if (observableBoolean.b) {
            observableBoolean.f(false);
            this.U.clear();
            this.c0.clear();
            this.Z.clear();
            this.g1 = null;
            this.e1 = null;
            this.p0 = null;
        }
        this.u.clear();
        this.v.clear();
        in.swiggy.android.smart_filters.localsearch.c cVar = this.w;
        if (cVar != null) {
            cVar.f64489h.f(false);
        }
        in.swiggy.android.smart_filters.f fVar = this.p;
        if (fVar == null) {
            Intrinsics.l("smartFiltersManager");
            throw null;
        }
        if (this.Y) {
            fVar.f64441a.clear();
        }
        in.swiggy.android.smart_filters.j jVar = this.o;
        if (jVar != null) {
            u1 u1Var = jVar.f64469f;
            if (u1Var != null) {
                u1Var.e(null);
            }
            jVar.f64469f = null;
            jVar.i();
        }
        F1(false);
    }

    public abstract boolean K1();

    public final in.swiggy.android.viewmodels.j M0(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, in.swiggy.android.tejas.feature.listing.facets.model.d dVar, int i2, AnalyticsData analyticsData, UIType uIType, Function0 function0) {
        dVar.getClass();
        in.swiggy.android.viewmodels.j jVar = new in.swiggy.android.viewmodels.j(eVar, new in.swiggy.android.tejas.feature.listing.facets.model.d(Facet.b(dVar.a(), true, 2015), dVar.getAnalyticsData(), dVar.getWidgetId()), i2, analyticsData, ((Boolean) this.i2.getF87262a()).booleanValue(), function0, uIType, new a(this, 1));
        dagger.b bVar = this.b;
        if (bVar != null) {
            bVar.injectMembers(jVar);
            return jVar;
        }
        Intrinsics.l("itemSuggestionViewModelMembersInjector");
        throw null;
    }

    public void O(in.swiggy.android.interfaces.c cVar) {
        cVar.getClass();
    }

    public final ObservableInt P0() {
        return (ObservableInt) this.W.getF87262a();
    }

    public final in.swiggy.android.commonsui.utils.dls.j Q0() {
        in.swiggy.android.commonsui.utils.dls.j jVar = this.f50303m;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.l("dlsImageUrlBuilder");
        throw null;
    }

    public IFeatureFlags R0() {
        IFeatureFlags iFeatureFlags = this.c1;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public abstract FilterUiType T0();

    public in.swiggy.android.mvvm.base.a U0(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, in.swiggy.android.tejas.feature.listing.facets.model.d dVar, int i2, AnalyticsData analyticsData, UIType uIType, c cVar) {
        m mVar = new m(dVar, i2, analyticsData, cVar);
        dagger.b bVar = this.f50295e;
        if (bVar != null) {
            bVar.injectMembers(mVar);
            return mVar;
        }
        Intrinsics.l("itemFacetViewModelMembersInjector");
        throw null;
    }

    public final p V0(in.swiggy.android.tejas.feature.listing.facets.model.k kVar, UIType uIType) {
        in.swiggy.android.commonsui.utils.dls.i iVar = this.n;
        if (iVar == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.j jVarQ0 = Q0();
        int i2 = 2;
        a aVar = new a(this, i2);
        in.swiggy.android.feature.home.b bVar = new in.swiggy.android.feature.home.b(11, this, kVar);
        d dVar = new d(this, 1);
        d dVar2 = new d(this, i2);
        int i3 = 3;
        return new p(kVar, aVar, bVar, dVar, dVar2, new d(this, i3), new d(this, 5), new a(this, i3), uIType, iVar, jVarQ0);
    }

    public in.swiggy.android.mvvm.base.a X0(List list, AnalyticsData analyticsData, int i2, Map map) {
        t tVar = new t(list, analyticsData, map, new b(this));
        dagger.b bVar = this.f50298h;
        if (bVar == null) {
            Intrinsics.l("itemSortViewModelMembersInjector");
            throw null;
        }
        bVar.injectMembers(tVar);
        tVar.init();
        if (i2 == 0) {
            tVar.f50371h.f(false);
        }
        return tVar;
    }

    public Function0 Y0() {
        return this.B;
    }

    public ObservableInt a1() {
        return (ObservableInt) this.H.getF87262a();
    }

    public final ObservableInt d1() {
        return this.E;
    }

    public in.swiggy.android.listingkit.handlers.c f1() {
        return this.t;
    }

    public final in.swiggy.android.mvvm.services.k h1() {
        in.swiggy.android.mvvm.services.k kVar = this.f50300j;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final SharedPreferences i1() {
        SharedPreferences sharedPreferences = this.f50301k;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public void init() {
    }

    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f50302l;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public ObservableBoolean k1() {
        return this.y;
    }

    public AnalyticsData l() {
        return this.f50292a;
    }

    public ObservableField l1() {
        return this.z;
    }

    public ObservableField m1() {
        return this.A;
    }

    public final ObservableInt p1() {
        return (ObservableInt) this.V.getF87262a();
    }

    public final void q1() {
        this.x.f(false);
    }

    public boolean s1() {
        return true;
    }

    public boolean u1() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:116:0x0209  */
    /* JADX WARN: Code duplicated, block: B:130:0x0235  */
    /* JADX WARN: Code duplicated, block: B:133:0x0250  */
    /* JADX WARN: Code duplicated, block: B:135:0x025c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0261  */
    /* JADX WARN: Code duplicated, block: B:142:0x0278  */
    /* JADX WARN: Code duplicated, block: B:148:0x029e A[LOOP:6: B:146:0x0298->B:148:0x029e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:155:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:160:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:165:0x030e  */
    /* JADX WARN: Code duplicated, block: B:170:0x031d  */
    /* JADX WARN: Code duplicated, block: B:172:0x0320  */
    /* JADX WARN: Code duplicated, block: B:174:0x0327  */
    /* JADX WARN: Code duplicated, block: B:178:0x0340  */
    /* JADX WARN: Code duplicated, block: B:180:0x0348  */
    /* JADX WARN: Code duplicated, block: B:182:0x0358  */
    /* JADX WARN: Code duplicated, block: B:185:0x0375  */
    /* JADX WARN: Code duplicated, block: B:187:0x037d  */
    /* JADX WARN: Code duplicated, block: B:189:0x0390  */
    /* JADX WARN: Code duplicated, block: B:195:0x03af  */
    /* JADX WARN: Code duplicated, block: B:199:0x03cb A[LOOP:9: B:197:0x03c5->B:199:0x03cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:202:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:203:0x0418  */
    /* JADX WARN: Code duplicated, block: B:205:0x041b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:206:0x041d  */
    /* JADX WARN: Code duplicated, block: B:207:0x0422  */
    /* JADX WARN: Code duplicated, block: B:209:0x0426  */
    /* JADX WARN: Code duplicated, block: B:212:0x0440  */
    /* JADX WARN: Code duplicated, block: B:215:0x0450  */
    /* JADX WARN: Code duplicated, block: B:217:0x0459  */
    /* JADX WARN: Code duplicated, block: B:220:0x046b  */
    /* JADX WARN: Code duplicated, block: B:291:0x0617  */
    /* JADX WARN: Code duplicated, block: B:301:0x0642  */
    /* JADX WARN: Code duplicated, block: B:309:0x0672  */
    /* JADX WARN: Code duplicated, block: B:312:0x0683  */
    /* JADX WARN: Code duplicated, block: B:317:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:320:0x06a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:321:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:322:0x06ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:323:0x06af  */
    /* JADX WARN: Code duplicated, block: B:326:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:328:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:332:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:334:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:336:0x06da  */
    /* JADX WARN: Code duplicated, block: B:337:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:340:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:354:0x0232 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x0265 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:0x024a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x0285 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x0272 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x063c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x0636 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x03a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x0448 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:0x03a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:381:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v11, types: [kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    public final void y1(in.swiggy.android.tejas.feature.listing.facets.model.b bVar, Integer num) throws JSONException {
        int size;
        String str;
        Map<String, String> mapC;
        RequestContextMetadata contextMetadata;
        Map<String, String> map;
        List listD;
        Lazy lazy;
        Iterator it;
        int i2;
        List arrayList;
        HighPriorityMetaData highPriorityMetaData;
        in.swiggy.android.tejas.feature.listing.facets.model.k kVarG;
        UIType uITypeO;
        int iD;
        Iterator it2;
        int i3;
        int i4;
        boolean z;
        boolean zHasNext;
        ArrayList arrayList2;
        ArrayList arrayList3;
        in.swiggy.android.smart_filters.j jVar;
        int iN;
        boolean z2;
        in.swiggy.android.smart_filters.j jVar2;
        RemoteLottieEntity remoteLottieEntityJ;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        in.swiggy.android.tejas.feature.listing.facets.model.m mVarH;
        in.swiggy.android.smart_filters.j jVar3;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA2;
        Object next;
        int i5;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar;
        int i6;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar2;
        Map<String, String> map2;
        String str2;
        Iterator it3;
        ArrayList arrayList4;
        Map<String, String> map3;
        Iterator it4;
        ArrayList arrayList5;
        Map<String, String> map4;
        String str3;
        ArrayList arrayList6;
        AnalyticsData analyticsDataL;
        String string;
        AnalyticsData analyticsDataCopyWithModifiedValue;
        int i7;
        HighPriorityMetaData highPriorityMetaData2;
        HighPriorityMetaData highPriorityMetaData3;
        String strK;
        ArrayList arrayList7;
        int i8;
        int i9;
        boolean z3;
        JSONArray jSONArray;
        Iterator it5;
        String string2;
        AnalyticsData analyticsDataL2;
        AnalyticsData analyticsData;
        AnalyticsData analyticsData2;
        o oVar;
        dagger.b bVar2;
        AnalyticsData analyticsDataCopyWithModifiedValue2;
        int i10;
        in.swiggy.android.tejas.feature.listing.facets.model.d dVar;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA3;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA4;
        RequestContextMetadata contextMetadata2;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA5;
        v vVar;
        ArrayList arrayList8;
        Iterator it6;
        ArrayList arrayList9;
        ArrayList arrayList10;
        Iterator it7;
        in.swiggy.android.tejas.feature.listing.facets.model.g gVarG;
        String strC;
        in.swiggy.android.tejas.feature.listing.facets.model.g gVarG2;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA6;
        AnalyticsData analyticsData3;
        AnalyticsData analyticsData4;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA7;
        List listL;
        Object next2;
        AnalyticsData analyticsDataK;
        Map<String, String> extraParams;
        HighPriorityMetaData highPriorityMetaData4;
        String strI;
        String string3;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA8;
        List listD2;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA9;
        f fVar = this;
        fVar.C.f(false);
        fVar.c0.clear();
        fVar.Z.clear();
        ObservableArrayList observableArrayList = fVar.U;
        observableArrayList.clear();
        in.swiggy.android.instamart_tooltip_kit.u.f54446f = false;
        fVar.c2 = (bVar == null || (aVarA9 = bVar.a()) == null) ? false : aVarA9.p();
        if (bVar == null || (aVarA8 = bVar.a()) == null || (listD2 = aVarA8.d()) == null) {
            size = 0;
        } else {
            ArrayList arrayList11 = new ArrayList();
            Iterator it8 = listD2.iterator();
            while (it8.hasNext()) {
                f0.u(((in.swiggy.android.tejas.feature.listing.facets.model.e) it8.next()).e(), arrayList11);
            }
            size = arrayList11.size();
        }
        String str4 = "facetValue";
        if (bVar == null || (aVarA7 = bVar.a()) == null || (listL = aVarA7.l()) == null || listL.isEmpty()) {
            str = null;
        } else {
            Iterator it9 = listL.iterator();
            do {
                if (!it9.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it9.next();
            } while (!((in.swiggy.android.tejas.feature.listing.facets.model.n) next2).h());
            in.swiggy.android.tejas.feature.listing.facets.model.n nVar = (in.swiggy.android.tejas.feature.listing.facets.model.n) next2;
            fVar.g1 = nVar;
            fVar.e1 = nVar != null ? nVar.e() : null;
            AnalyticsData analyticsDataL3 = fVar.l();
            if (analyticsDataL3 != null) {
                in.swiggy.android.tejas.feature.listing.facets.model.n nVar2 = fVar.g1;
                if (nVar2 == null || (strI = nVar2.i()) == null) {
                    strI = "-";
                }
                try {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("facetName", "Sort");
                    jsonObject.addProperty("facetValue", strI);
                    string3 = jsonObject.toString();
                    string3.getClass();
                } catch (JSONException e2) {
                    w.g(e2.getMessage());
                    string3 = "-";
                }
                analyticsDataK = analyticsDataL3.copyWithModifiedValue(string3);
            } else {
                analyticsDataK = null;
            }
            if (analyticsDataK == null || analyticsDataK.getContext() == null) {
                analyticsDataK = bVar.a().k();
            }
            for (in.swiggy.android.tejas.feature.listing.facets.model.n nVar3 : arrow.core.extensions.list.functorFilter.a.a(listL, new in.swiggy.android.feature.menuv2.viewmodel.c(7))) {
                boolean zH = nVar3.h();
                AnalyticsData analyticsDataB = nVar3.b();
                in.swiggy.android.analytics.interfaces.a aVarK = fVar.k();
                in.swiggy.android.commonsui.utils.dls.i iVar = fVar.n;
                if (iVar == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                in.swiggy.android.commonsui.utils.dls.j jVarQ0 = fVar.Q0();
                BusinessLine businessLine = BusinessLine.Food;
                AnalyticsData analyticsDataL4 = fVar.l();
                observableArrayList.add(new in.swiggy.android.viewmodels.f(nVar3, zH, analyticsDataB, aVarK, iVar, jVarQ0, businessLine, analyticsDataL4 != null ? analyticsDataL4.copyWithModifiedValue(in.swiggy.android.utils.c.d(12, nVar3.i(), String.valueOf(nVar3.h()))) : null, new in.swiggy.android.feature.home.b(10, fVar, nVar3), bVar.a().o()));
            }
            str = null;
            AnalyticsData analyticsData5 = bVar.getAnalyticsData();
            if (analyticsData5 == null || (extraParams = analyticsData5.getExtraData()) == null) {
                RequestContextMetadata contextMetadata3 = bVar.getContextMetadata();
                extraParams = (contextMetadata3 == null || (highPriorityMetaData4 = contextMetadata3.getHighPriorityMetaData()) == null) ? null : highPriorityMetaData4.getExtraParams();
            }
            observableArrayList.add(fVar.X0(listL, analyticsDataK, size, extraParams));
        }
        Map<String, String> extraData = (bVar == null || (analyticsData4 = bVar.getAnalyticsData()) == null) ? str : analyticsData4.getExtraData();
        if (extraData == null || extraData.isEmpty()) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            String requestId = (bVar == null || (contextMetadata = bVar.getContextMetadata()) == null) ? str : contextMetadata.getRequestId();
            String widgetId = bVar != null ? bVar.getWidgetId() : str;
            aVar.getClass();
            mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
        } else {
            if (bVar == null || (analyticsData3 = bVar.getAnalyticsData()) == null) {
                map = str;
            } else {
                mapC = analyticsData3.getExtraData();
            }
            if (bVar != null || (aVarA6 = bVar.a()) == null) {
                listD = str;
            } else {
                listD = aVarA6.d();
            }
            if (listD == null) {
                listD = EmptyList.f87280a;
            }
            lazy = fVar.T;
            ((v) lazy.getF87262a()).getClass();
            listD.getClass();
            it = listD.iterator();
            i2 = 0;
            while (true) {
                if (it.hasNext()) {
                    i2 = -1;
                    break;
                }
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar3 = (in.swiggy.android.tejas.feature.listing.facets.model.e) it.next();
                gVarG2 = eVar3.g();
                if (gVarG2 == null && gVarG2.a()) {
                    in.swiggy.android.tejas.feature.listing.facets.model.g gVarG3 = eVar3.g();
                    if (com.google.android.play.core.appupdate.b.v0(gVarG3 != null ? gVarG3.c() : str)) {
                        break;
                    }
                }
                i2++;
            }
            if (i2 != -1) {
                vVar = (v) lazy.getF87262a();
                vVar.getClass();
                arrayList8 = new ArrayList();
                it6 = listD.iterator();
                while (it6.hasNext()) {
                    gVarG = ((in.swiggy.android.tejas.feature.listing.facets.model.e) it6.next()).g();
                    if (gVarG != null) {
                        strC = gVarG.c();
                    } else {
                        strC = str;
                    }
                    if (strC != null) {
                        arrayList8.add(strC);
                    }
                }
                arrayList9 = new ArrayList();
                for (Object obj : arrayList8) {
                    if (!StringsKt.T((String) obj)) {
                        arrayList9.add(obj);
                    }
                }
                arrayList10 = new ArrayList(b0.q(arrayList9, 10));
                it7 = arrayList9.iterator();
                while (it7.hasNext()) {
                    arrayList10.add(in.swiggy.android.commonsui.utils.dls.j.b(vVar.f50383c, false, null, null, false, false, 511).b(0, 0, (String) it7.next()));
                }
                Set<String> setI0 = CollectionsKt.I0(arrayList10);
                SharedPreferences.Editor editorEdit = vVar.f50382a.edit();
                editorEdit.putStringSet("search_filter_tooltip_asset_ids", setI0);
                editorEdit.apply();
                ?? r6 = str;
                kotlinx.coroutines.n.w(kotlinx.coroutines.n.c(), r6, r6, new CardFacetViewModel$populateData$2(fVar, listD, i2, r6), 3);
            }
            if (bVar != null || (aVarA5 = bVar.a()) == null || (arrayList = aVarA5.d()) == null) {
                arrayList = new ArrayList();
            }
            if (bVar != null || (contextMetadata2 = bVar.getContextMetadata()) == null) {
                highPriorityMetaData = null;
            } else {
                highPriorityMetaData = contextMetadata2.getHighPriorityMetaData();
            }
            if (bVar != null || (aVarA4 = bVar.a()) == null) {
                kVarG = null;
            } else {
                kVarG = aVarA4.g();
            }
            if (bVar != null || (aVarA3 = bVar.a()) == null) {
                uITypeO = null;
            } else {
                uITypeO = aVarA3.o();
            }
            if (kVarG != null) {
                iD = (int) kVarG.d();
            } else {
                iD = Integer.MAX_VALUE;
            }
            int i11 = iD;
            it2 = arrayList.iterator();
            i3 = 0;
            i4 = 0;
            z = false;
            while (true) {
                zHasNext = it2.hasNext();
                arrayList2 = fVar.v;
                arrayList3 = fVar.u;
                if (zHasNext) {
                    if (kVarG != null) {
                        arrayList3.addAll(arrayList2);
                    }
                    ObservableBoolean observableBoolean = fVar.A1;
                    observableBoolean.f(true);
                    observableBoolean.b();
                    ObservableInt observableInt = fVar.U1;
                    observableInt.f(0);
                    observableInt.b();
                    ObservableInt observableIntP0 = fVar.P0();
                    jVar = fVar.o;
                    if (jVar == null && jVar.o && !fVar.Y) {
                        iN = fVar.h1().n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
                    } else {
                        iN = fVar.h1().n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                    }
                    observableIntP0.f(iN);
                    if (fVar.Y) {
                        fVar.P0().f(fVar.h1().n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                        if (bVar != null || (aVarA2 = bVar.a()) == null) {
                            mVarH = null;
                        } else {
                            mVarH = aVarA2.h();
                        }
                        jVar3 = fVar.o;
                        if (mVarH != null) {
                            if (jVar3 != null) {
                                jVar3.j(mVarH);
                            }
                        } else if (jVar3 != null) {
                            jVar3.b();
                        }
                    }
                    if (fVar.Y) {
                        jVar2 = fVar.o;
                        if (jVar2 != null) {
                            if (bVar != null || (aVarA = bVar.a()) == null) {
                                remoteLottieEntityJ = null;
                            } else {
                                remoteLottieEntityJ = aVarA.j();
                            }
                            jVar2.h(remoteLottieEntityJ, new a(fVar, 0));
                        }
                    } else {
                        if (observableArrayList.size() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        fVar.x.f(z2);
                    }
                    if (num != null) {
                        fVar.P0().f(num.intValue());
                        return;
                    }
                    return;
                }
                next = it2.next();
                i5 = i3 + 1;
                if (i3 >= 0) {
                    a0.p();
                    throw null;
                }
                eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) next;
                i6 = i4;
                boolean z4 = z;
                if (eVar.w() == FacetViewType.VIEW_TYPE_HALF_CARD) {
                    strK = eVar.k();
                    arrayList7 = new ArrayList();
                    i8 = 0;
                    i9 = 0;
                    z3 = false;
                    for (Object obj2 : eVar.e()) {
                        i10 = i9 + 1;
                        if (i9 >= 0) {
                            a0.p();
                            throw null;
                        }
                        dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) obj2;
                        arrayList7.add(dVar.a());
                        if (dVar.a().getSelected()) {
                            i8++;
                            strK = dVar.a().getTitle();
                            fVar.I0(eVar, dVar.a());
                            z3 = true;
                        }
                        i9 = i10;
                    }
                    if (i8 > 1) {
                        strK = eVar.k();
                    }
                    String str5 = strK;
                    String strK2 = eVar.k();
                    strK2.getClass();
                    jSONArray = new JSONArray();
                    it5 = arrayList7.iterator();
                    while (it5.hasNext()) {
                        jSONArray.put(((Facet) it5.next()).getTitle());
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("facetName", strK2);
                    jSONObject.put("facetValues", jSONArray);
                    string2 = JSONObjectInstrumentation.toString(jSONObject);
                    analyticsDataL2 = fVar.l();
                    if (analyticsDataL2 != null) {
                        analyticsData = new AnalyticsData(analyticsDataL2.getScreenName(), analyticsDataL2.getValue(), analyticsDataL2.getContext(), "impression-facet-half-card", analyticsDataL2.getClickObjectName(), analyticsDataL2.getPosition(), analyticsDataL2.getAttributionContext(), null, 128, null);
                    } else {
                        analyticsData = null;
                    }
                    if (string2 != null) {
                        if (analyticsData != null) {
                            analyticsDataCopyWithModifiedValue2 = analyticsData.copyWithModifiedValue(string2);
                        } else {
                            analyticsDataCopyWithModifiedValue2 = null;
                        }
                        analyticsData2 = analyticsDataCopyWithModifiedValue2;
                    } else {
                        analyticsData2 = null;
                    }
                    oVar = new o(eVar, i5, z3, i8, str5, analyticsData2, new in.swiggy.android.feature.collection.compose.b(8, fVar, eVar, map));
                    bVar2 = fVar.f50293c;
                    if (bVar2 != null) {
                        Intrinsics.l("itemHalfCardFacetViewModelMemberInjector");
                        throw null;
                    }
                    bVar2.injectMembers(oVar);
                    observableArrayList.add(oVar);
                } else {
                    eVar2 = eVar;
                    if (eVar2.w() == FacetViewType.VIEW_TYPE_FLATTENED) {
                        it3 = eVar2.e().iterator();
                        int i12 = i6;
                        while (it3.hasNext()) {
                            arrayList4 = arrayList3;
                            in.swiggy.android.tejas.feature.listing.facets.model.d dVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.d) it3.next();
                            map3 = map;
                            Facet facetA = dVar2.a();
                            if ((fVar.c2 || !(facetA.getOpenFilter() || facetA.getSelected())) && fVar.c2 && !fVar.Y) {
                                it4 = it3;
                                arrayList5 = arrayList4;
                                map4 = map3;
                                str3 = str4;
                                arrayList6 = arrayList2;
                            } else {
                                if (i12 == i11 && kVarG != null && !z4) {
                                    fVar.f2 = observableArrayList.size();
                                    observableArrayList.add(fVar.V0(kVarG, uITypeO));
                                    z4 = true;
                                }
                                if (facetA.getSelected()) {
                                    fVar.I0(eVar2, facetA);
                                }
                                if (fVar.Y || (analyticsDataL = l()) == null) {
                                    analyticsDataCopyWithModifiedValue = null;
                                } else {
                                    String strK3 = eVar2.k();
                                    String title = facetA.getTitle();
                                    strK3.getClass();
                                    title.getClass();
                                    try {
                                        JsonObject jsonObject2 = new JsonObject();
                                        jsonObject2.addProperty("facetName", strK3);
                                        jsonObject2.addProperty(str4, title);
                                        string = jsonObject2.toString();
                                        string.getClass();
                                    } catch (JSONException e3) {
                                        w.g(e3.getMessage());
                                        string = "-";
                                    }
                                    analyticsDataCopyWithModifiedValue = analyticsDataL.copyWithModifiedValue(string);
                                }
                                if (dVar2.getContextMetadata() == null) {
                                    dVar2.setContextMetadata(new RequestContextMetadata("", "", null, null, 12, null));
                                }
                                RequestContextMetadata contextMetadata4 = dVar2.getContextMetadata();
                                Map<String, String> extraParams2 = (contextMetadata4 == null || (highPriorityMetaData3 = contextMetadata4.getHighPriorityMetaData()) == null) ? null : highPriorityMetaData3.getExtraParams();
                                if (highPriorityMetaData != null && extraParams2 != null) {
                                    extraParams2.putAll(highPriorityMetaData.getExtraParams());
                                }
                                if (extraParams2 != null) {
                                    extraParams2.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.DISCOUNT_TAGS);
                                }
                                if (extraParams2 != null) {
                                    extraParams2.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.SLA_VALUES);
                                }
                                if (extraParams2 != null) {
                                    extraParams2.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.LM);
                                }
                                RequestContextMetadata contextMetadata5 = dVar2.getContextMetadata();
                                Map<String, String> context = (contextMetadata5 == null || (highPriorityMetaData2 = contextMetadata5.getHighPriorityMetaData()) == null) ? null : highPriorityMetaData2.getContext();
                                if (highPriorityMetaData != null && context != null) {
                                    context.putAll(highPriorityMetaData.getContext());
                                }
                                if (i12 < i11 || kVarG == null) {
                                    it4 = it3;
                                    arrayList5 = arrayList4;
                                    map4 = map3;
                                    AnalyticsData analyticsData6 = analyticsDataCopyWithModifiedValue;
                                    eVar2 = eVar2;
                                    str3 = str4;
                                    arrayList6 = arrayList2;
                                    observableArrayList.add(U0(eVar2, dVar2, i5, analyticsData6, uITypeO, new c(this, eVar2, facetA, map4, 1)));
                                    i7 = i12 + 1;
                                    if (kVarG == null || facetA.getSelected()) {
                                        fVar = this;
                                    } else {
                                        fVar = this;
                                        arrayList6.add(fVar.M0(eVar2, dVar2, i5, analyticsData6, uITypeO, new c(fVar, eVar2, facetA, map4, 2)));
                                    }
                                } else {
                                    i7 = i12;
                                    eVar2 = eVar2;
                                    it4 = it3;
                                    arrayList5 = arrayList4;
                                    fVar = this;
                                    AnalyticsData analyticsData7 = analyticsDataCopyWithModifiedValue;
                                    map4 = map3;
                                    str3 = str4;
                                    arrayList6 = arrayList2;
                                    arrayList5.add(fVar.M0(eVar2, dVar2, i5, analyticsData7, uITypeO, new c(fVar, eVar2, facetA, map3, 0)));
                                }
                                i12 = i7;
                            }
                            arrayList3 = arrayList5;
                            arrayList2 = arrayList6;
                            map = map4;
                            it3 = it4;
                            str4 = str3;
                        }
                        i6 = i12;
                    } else {
                        map2 = map;
                        str2 = str4;
                        if (eVar2.w() == FacetViewType.VIEW_TYPE_OVERLAY && fVar.K1()) {
                            fVar.F0(eVar2, i3);
                        }
                    }
                    i4 = i6;
                    z = z4;
                    map = map2;
                    str4 = str2;
                    i3 = i5;
                }
                map2 = map;
                str2 = str4;
                i4 = i6;
                z = z4;
                map = map2;
                str4 = str2;
                i3 = i5;
            }
        }
        map = mapC;
        if (bVar != null) {
            listD = str;
        } else {
            listD = str;
        }
        if (listD == null) {
            listD = EmptyList.f87280a;
        }
        lazy = fVar.T;
        ((v) lazy.getF87262a()).getClass();
        listD.getClass();
        it = listD.iterator();
        i2 = 0;
        while (true) {
            if (it.hasNext()) {
                i2 = -1;
                break;
            }
            in.swiggy.android.tejas.feature.listing.facets.model.e eVar4 = (in.swiggy.android.tejas.feature.listing.facets.model.e) it.next();
            gVarG2 = eVar4.g();
            if (gVarG2 == null) {
            }
            i2++;
        }
        if (i2 != -1) {
            vVar = (v) lazy.getF87262a();
            vVar.getClass();
            arrayList8 = new ArrayList();
            it6 = listD.iterator();
            while (it6.hasNext()) {
                gVarG = ((in.swiggy.android.tejas.feature.listing.facets.model.e) it6.next()).g();
                if (gVarG != null) {
                    strC = gVarG.c();
                } else {
                    strC = str;
                }
                if (strC != null) {
                    arrayList8.add(strC);
                }
            }
            arrayList9 = new ArrayList();
            while (r6.hasNext()) {
                if (!StringsKt.T((String) obj)) {
                    arrayList9.add(obj);
                }
            }
            arrayList10 = new ArrayList(b0.q(arrayList9, 10));
            it7 = arrayList9.iterator();
            while (it7.hasNext()) {
                arrayList10.add(in.swiggy.android.commonsui.utils.dls.j.b(vVar.f50383c, false, null, null, false, false, 511).b(0, 0, (String) it7.next()));
            }
            Set<String> setI1 = CollectionsKt.I0(arrayList10);
            SharedPreferences.Editor editorEdit2 = vVar.f50382a.edit();
            editorEdit2.putStringSet("search_filter_tooltip_asset_ids", setI1);
            editorEdit2.apply();
            ?? r7 = str;
            kotlinx.coroutines.n.w(kotlinx.coroutines.n.c(), r7, r7, new CardFacetViewModel$populateData$2(fVar, listD, i2, r7), 3);
        }
        if (bVar != null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList();
        }
        if (bVar != null) {
            highPriorityMetaData = null;
        } else {
            highPriorityMetaData = null;
        }
        if (bVar != null) {
            kVarG = null;
        } else {
            kVarG = null;
        }
        if (bVar != null) {
            uITypeO = null;
        } else {
            uITypeO = null;
        }
        if (kVarG != null) {
            iD = (int) kVarG.d();
        } else {
            iD = Integer.MAX_VALUE;
        }
        int i13 = iD;
        it2 = arrayList.iterator();
        i3 = 0;
        i4 = 0;
        z = false;
        while (true) {
            zHasNext = it2.hasNext();
            arrayList2 = fVar.v;
            arrayList3 = fVar.u;
            if (zHasNext) {
                if (kVarG != null) {
                    arrayList3.addAll(arrayList2);
                }
                ObservableBoolean observableBoolean2 = fVar.A1;
                observableBoolean2.f(true);
                observableBoolean2.b();
                ObservableInt observableInt2 = fVar.U1;
                observableInt2.f(0);
                observableInt2.b();
                ObservableInt observableIntP1 = fVar.P0();
                jVar = fVar.o;
                if (jVar == null) {
                    iN = fVar.h1().n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                } else {
                    iN = fVar.h1().n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                }
                observableIntP1.f(iN);
                if (fVar.Y) {
                    fVar.P0().f(fVar.h1().n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                    if (bVar != null) {
                        mVarH = null;
                    } else {
                        mVarH = null;
                    }
                    jVar3 = fVar.o;
                    if (mVarH != null) {
                        if (jVar3 != null) {
                            jVar3.j(mVarH);
                        }
                    } else if (jVar3 != null) {
                        jVar3.b();
                    }
                }
                if (fVar.Y) {
                    jVar2 = fVar.o;
                    if (jVar2 != null) {
                        if (bVar != null) {
                            remoteLottieEntityJ = null;
                        } else {
                            remoteLottieEntityJ = null;
                        }
                        jVar2.h(remoteLottieEntityJ, new a(fVar, 0));
                    }
                } else {
                    if (observableArrayList.size() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    fVar.x.f(z2);
                }
                if (num != null) {
                    fVar.P0().f(num.intValue());
                    return;
                }
                return;
            }
            next = it2.next();
            i5 = i3 + 1;
            if (i3 >= 0) {
                a0.p();
                throw null;
            }
            eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) next;
            i6 = i4;
            boolean z5 = z;
            if (eVar.w() == FacetViewType.VIEW_TYPE_HALF_CARD) {
                strK = eVar.k();
                arrayList7 = new ArrayList();
                i8 = 0;
                i9 = 0;
                z3 = false;
                while (r3.hasNext()) {
                    i10 = i9 + 1;
                    if (i9 >= 0) {
                        a0.p();
                        throw null;
                    }
                    dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) obj2;
                    arrayList7.add(dVar.a());
                    if (dVar.a().getSelected()) {
                        i8++;
                        strK = dVar.a().getTitle();
                        fVar.I0(eVar, dVar.a());
                        z3 = true;
                    }
                    i9 = i10;
                }
                if (i8 > 1) {
                    strK = eVar.k();
                }
                String str6 = strK;
                String strK4 = eVar.k();
                strK4.getClass();
                jSONArray = new JSONArray();
                it5 = arrayList7.iterator();
                while (it5.hasNext()) {
                    jSONArray.put(((Facet) it5.next()).getTitle());
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("facetName", strK4);
                jSONObject2.put("facetValues", jSONArray);
                string2 = JSONObjectInstrumentation.toString(jSONObject2);
                analyticsDataL2 = fVar.l();
                if (analyticsDataL2 != null) {
                    analyticsData = new AnalyticsData(analyticsDataL2.getScreenName(), analyticsDataL2.getValue(), analyticsDataL2.getContext(), "impression-facet-half-card", analyticsDataL2.getClickObjectName(), analyticsDataL2.getPosition(), analyticsDataL2.getAttributionContext(), null, 128, null);
                } else {
                    analyticsData = null;
                }
                if (string2 != null) {
                    if (analyticsData != null) {
                        analyticsDataCopyWithModifiedValue2 = analyticsData.copyWithModifiedValue(string2);
                    } else {
                        analyticsDataCopyWithModifiedValue2 = null;
                    }
                    analyticsData2 = analyticsDataCopyWithModifiedValue2;
                } else {
                    analyticsData2 = null;
                }
                oVar = new o(eVar, i5, z3, i8, str6, analyticsData2, new in.swiggy.android.feature.collection.compose.b(8, fVar, eVar, map));
                bVar2 = fVar.f50293c;
                if (bVar2 != null) {
                    Intrinsics.l("itemHalfCardFacetViewModelMemberInjector");
                    throw null;
                }
                bVar2.injectMembers(oVar);
                observableArrayList.add(oVar);
            } else {
                eVar2 = eVar;
                if (eVar2.w() == FacetViewType.VIEW_TYPE_FLATTENED) {
                    it3 = eVar2.e().iterator();
                    int i14 = i6;
                    while (it3.hasNext()) {
                        arrayList4 = arrayList3;
                        in.swiggy.android.tejas.feature.listing.facets.model.d dVar3 = (in.swiggy.android.tejas.feature.listing.facets.model.d) it3.next();
                        map3 = map;
                        Facet facetA2 = dVar3.a();
                        if (fVar.c2) {
                            it4 = it3;
                            arrayList5 = arrayList4;
                            map4 = map3;
                            str3 = str4;
                            arrayList6 = arrayList2;
                        } else {
                            it4 = it3;
                            arrayList5 = arrayList4;
                            map4 = map3;
                            str3 = str4;
                            arrayList6 = arrayList2;
                        }
                        arrayList3 = arrayList5;
                        arrayList2 = arrayList6;
                        map = map4;
                        it3 = it4;
                        str4 = str3;
                    }
                    i6 = i14;
                } else {
                    map2 = map;
                    str2 = str4;
                    if (eVar2.w() == FacetViewType.VIEW_TYPE_OVERLAY) {
                        fVar.F0(eVar2, i3);
                    }
                }
                i4 = i6;
                z = z5;
                map = map2;
                str4 = str2;
                i3 = i5;
            }
            map2 = map;
            str2 = str4;
            i4 = i6;
            z = z5;
            map = map2;
            str4 = str2;
            i3 = i5;
        }
    }

    public void z1(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, Facet facet, Map map) {
        eVar.getClass();
        facet.getClass();
        in.swiggy.android.smart_filters.j jVar = this.o;
        if (jVar != null) {
            jVar.f64476m.a();
        }
        FacetViewType facetViewTypeW = eVar.w();
        FacetViewType facetViewType = FacetViewType.VIEW_TYPE_HALF_CARD;
        HashMap map2 = this.c0;
        if (facetViewTypeW == facetViewType) {
            this.D = Facet.b(facet, false, 2015).toString();
            in.swiggy.android.facets.a aVar = this.d2;
            if (aVar != null) {
                aVar.B2(eVar, map2, this.e1, map);
                return;
            }
            return;
        }
        if (map2.containsKey(eVar.j())) {
            List list = (List) map2.get(eVar.j());
            if (list == null || !list.contains(facet)) {
                if (eVar.r() == FacetSelectionType.SINGLE_SELECT && list != null) {
                    list.clear();
                }
                if (list != null) {
                    list.add(facet);
                }
            } else {
                ArrayList arrayList = new ArrayList(list);
                list.remove(facet);
                if (list.size() == 0) {
                    map2.remove(eVar.j());
                    if (!this.Y) {
                        this.Z.put(eVar.j(), arrayList);
                    }
                }
            }
        } else {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(facet);
            map2.put(eVar.j(), arrayList2);
        }
        this.D = Facet.b(facet, false, 2015).toString();
        boolean z = this.Y;
        in.swiggy.android.facets.a aVar2 = this.d2;
        if (z) {
            if (aVar2 != null) {
                aVar2.R(map2, this.e1, null, true);
            }
        } else if (aVar2 != null) {
            aVar2.V0(map2, this.e1, null, true, this.c2);
        }
    }
}
