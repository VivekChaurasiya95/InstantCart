package in.swiggy.android.discovery.splitpage;

import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.discovery.instamart.InstamartL2PageType;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.usecases.k1;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.searchresults.ListingDecoratorEngineSource;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.MediaConfig;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.splitcard.model.TabType;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.u1;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.apputils.interfaces.f, in.swiggy.android.discovery.interfaces.g {
    public dagger.b A;
    public final in.swiggy.android.dinersone.viewmodel.scenes.h A0;
    public final ObservableArrayList A1;
    public final ObservableField A2;
    public in.swiggy.android.repositories.interfaces.a B;
    public final Lazy B2;
    public d0 C;
    public final Lazy C0;
    public final in.swiggy.android.pagination.d C1;
    public final ObservableField C2;
    public in.swiggy.android.discovery.services.a D;
    public final String D2;
    public in.swiggy.android.widget.instamart.item.kit.dependencies.a E;
    public final Lazy E2;
    public in.swiggy.android.commons.utils.contextservice.c F;
    public final ObservableBoolean F2;
    public dagger.a G;
    public final ObservableField G2;
    public in.swiggy.android.analytics.interfaces.a H;
    public final ObservableField H2;
    public in.swiggy.android.listingkit.utils.k I;
    public final ObservableField I2;
    public in.swiggy.android.listingkit.utils.f J;
    public final ObservableField J2;
    public in.swiggy.android.commonsui.lifecycle.a K;
    public final ObservableBoolean K2;
    public io.reactivex.disposables.a L;
    public final ObservableBoolean L2;
    public boolean M;
    public final ObservableBoolean M2;
    public final ObservableInt N;
    public final ObservableField N2;
    public k1 O;
    public final ObservableField O2;
    public final ObservableBoolean P;
    public final ObservableBoolean P2;
    public final ObservableBoolean Q;
    public final ObservableBoolean Q2;
    public final boolean R;
    public final ObservableField R2;
    public final ObservableBoolean S;
    public final ObservableField S2;
    public boolean T;
    public final ObservableInt T1;
    public final Lazy T2;
    public final ObservableField U;
    public final ObservableBoolean U1;
    public final ObservableInt U2;
    public final ObservableBoolean V;
    public int V1;
    public final Lazy V2;
    public CTA W;
    public final ObservableField W1;
    public String X;
    public final ObservableBoolean X1;
    public final Lazy Y;
    public final ObservableBoolean Y1;
    public final Lazy Z;
    public final HashMap Z1;
    public final HashMap a2;
    public boolean b2;
    public final Lazy c0;
    public final Lazy c1;
    public boolean c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.splitcard.model.b f42590d;
    public WeakReference d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsData f42591e;
    public final ObservableBoolean e1;
    public final WidgetVariant e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f42592f;
    public String f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BusinessLine f42593g;
    public final boolean g1;
    public final Lazy g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f42594h;
    public final ObservableField h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f42595i;
    public final ObservableBoolean i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IFeatureFlags f42596j;
    public boolean j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f42597k;
    public int k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f42598l;
    public u1 l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f42599m;
    public u1 m2;
    public dagger.a n;
    public u1 n2;
    public dagger.a o;
    public boolean o2;
    public dagger.a p;
    public final Lazy p0;
    public final ObservableInt p1;
    public boolean p2;
    public dagger.b q;
    public int q2;
    public in.swiggy.android.mvvm.services.k r;
    public HashMap r2;
    public FilterUiType s;
    public Pair s2;
    public dagger.a t;
    public String t2;
    public dagger.a u;
    public String u2;
    public dagger.a v;
    public final ObservableField v2;
    public in.swiggy.android.repositories.listing.d w;
    public final in.swiggy.android.mxn.grid.helpers.f w2;
    public dagger.a x;
    public final ObservableBoolean x1;
    public final ObservableBoolean x2;
    public in.swiggy.android.discovery.instamart.b y;
    public final ObservableArrayList y1;
    public final ObservableInt y2;
    public dagger.a z;
    public final ObservableInt z2;

    public s(in.swiggy.android.tejas.feature.listing.splitcard.model.b bVar, AnalyticsData analyticsData, HashMap map, BusinessLine businessLine, Function0 function0, HashMap map2, IFeatureFlags iFeatureFlags) {
        String name;
        bVar.getClass();
        businessLine.getClass();
        this.f42590d = bVar;
        this.f42591e = analyticsData;
        this.f42592f = map;
        this.f42593g = businessLine;
        this.f42594h = function0;
        this.f42595i = map2;
        this.f42596j = iFeatureFlags;
        this.N = new ObservableInt();
        int i2 = 0;
        this.P = new ObservableBoolean(false);
        this.Q = new ObservableBoolean(false);
        boolean z = bVar.e() == TabType.TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_TRAPEZIUM;
        this.R = z;
        this.S = new ObservableBoolean(false);
        this.U = new ObservableField();
        this.V = new ObservableBoolean(true);
        String str = "";
        this.X = "";
        this.Y = LazyKt.lazy(new q(this, 9));
        this.Z = LazyKt.lazy(new q(this, 13));
        this.c0 = LazyKt.lazy(new q(this, 14));
        this.p0 = LazyKt.lazy(new q(this, i2));
        this.A0 = new in.swiggy.android.dinersone.viewmodel.scenes.h(1);
        this.C0 = LazyKt.lazy(new q(this, 15));
        this.c1 = LazyKt.lazy(new in.swiggy.android.discovery.fragment.c(20));
        this.e1 = new ObservableBoolean(false);
        this.g1 = !Intrinsics.e(map2 != null ? (String) map2.get("page_type") : null, "contextual_discovery");
        this.p1 = new ObservableInt();
        this.x1 = new ObservableBoolean(false);
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.y1 = observableArrayList;
        this.A1 = new ObservableArrayList();
        this.C1 = new in.swiggy.android.pagination.d(observableArrayList, businessLine, new q(this, 2), new q(this, 3), null);
        this.T1 = new ObservableInt(0);
        this.U1 = new ObservableBoolean(false);
        this.W1 = new ObservableField();
        this.X1 = new ObservableBoolean(false);
        this.Y1 = new ObservableBoolean(!z || bVar.a().a().size() > 1);
        this.Z1 = new HashMap();
        this.a2 = new HashMap();
        this.e2 = map != null ? (WidgetVariant) map.get(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.splitcard.model.f.class)) : null;
        this.g2 = LazyKt.lazy(new q(this, 4));
        this.h2 = new ObservableField();
        this.i2 = new ObservableBoolean(false);
        this.o2 = true;
        this.p2 = true;
        this.q2 = -1;
        this.t2 = "";
        this.v2 = new ObservableField(new Pair(null, -1));
        this.w2 = new in.swiggy.android.mxn.grid.helpers.f(observableArrayList, null, null, null, 30);
        this.x2 = new ObservableBoolean();
        this.y2 = new ObservableInt(-1);
        this.z2 = new ObservableInt(0);
        this.A2 = new ObservableField();
        this.B2 = LazyKt.lazy(new q(this, 5));
        this.C2 = new ObservableField();
        try {
            String context = analyticsData != null ? analyticsData.getContext() : null;
            String strOptString = new JSONObject(context == null ? "" : context).optString("campaignName", "");
            strOptString.getClass();
            str = strOptString;
        } catch (Exception e2) {
            if (s.class.isAnonymousClass()) {
                name = s.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = s.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
        }
        this.D2 = str;
        this.E2 = LazyKt.lazy(new q(this, 10));
        this.F2 = new ObservableBoolean(false);
        this.G2 = new ObservableField();
        this.H2 = new ObservableField();
        this.I2 = new ObservableField();
        this.J2 = new ObservableField();
        this.K2 = new ObservableBoolean(false);
        this.L2 = new ObservableBoolean(false);
        this.M2 = new ObservableBoolean(false);
        this.N2 = new ObservableField(TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM);
        this.O2 = new ObservableField(TextStyleV2.OVERLINE_NEUTRAL_MEDIUM);
        this.P2 = new ObservableBoolean(false);
        this.Q2 = new ObservableBoolean(false);
        this.R2 = new ObservableField();
        this.S2 = new ObservableField();
        this.T2 = LazyKt.lazy(new q(this, 11));
        this.U2 = new ObservableInt(0);
        this.V2 = LazyKt.lazy(new q(this, 12));
    }

    public static int V3(ObservableArrayList observableArrayList) {
        observableArrayList.getClass();
        Iterator<T> it = observableArrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (!(((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.pagination.viewmodels.a)) {
                i2++;
            }
        }
        return i2;
    }

    public static String j4(String str) {
        String name;
        try {
            return Uri.parse(str).getQueryParameter("contextual_discovery.theme_id");
        } catch (Exception e2) {
            if (s.class.isAnonymousClass()) {
                name = s.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = s.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
            return null;
        }
    }

    public static String k4(Uri uri, String str) {
        if (uri != null) {
            try {
                String queryParameter = uri.getQueryParameter(str);
                if (queryParameter != null) {
                    return queryParameter;
                }
            } catch (Exception unused) {
            }
        }
        return "";
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final void A2(Pair pair, int i2) {
        Object obj = pair.b;
        Object obj2 = pair.f87263a;
        ObservableBoolean observableBoolean = this.Q;
        boolean z = observableBoolean.b;
        ObservableBoolean observableBoolean2 = this.X1;
        ObservableInt observableInt = this.T1;
        if (z && this.R) {
            observableBoolean2.f(false);
            this.V1 = observableInt.b;
            v1();
            return;
        }
        if (z) {
            observableBoolean2.f(true);
            for (in.swiggy.android.mvvm.base.a aVar : this.A1) {
                j jVar = aVar instanceof j ? (j) aVar : null;
                if (jVar != null) {
                    jVar.q.f(false);
                }
            }
        }
        this.V1 = observableInt.b;
        int iN = Y3().n(in.swiggy.android.commonsui.ui.g.dimen_24dp);
        boolean z2 = observableBoolean.b;
        ObservableField observableField = this.W1;
        if (!z2) {
            float f2 = iN;
            observableField.f(new Pair(Float.valueOf(((Number) obj2).floatValue() + f2), Float.valueOf(((Number) obj).floatValue() + f2)));
        } else if (observableInt.b == 0) {
            observableField.f(new Pair(obj2, Float.valueOf(((Number) obj).floatValue() + Y3().n(in.swiggy.android.commonsui.ui.g.dimen_40dp))));
        } else {
            float fN = Y3().n(in.swiggy.android.commonsui.ui.g.dimen_32dp);
            observableField.f(new Pair(Float.valueOf(((Number) obj2).floatValue() + fN), Float.valueOf(((Number) obj).floatValue() + fN)));
        }
    }

    @Override // in.swiggy.android.discovery.interfaces.g
    public final void F3(in.swiggy.android.imCart.q qVar, String str) {
        qVar.getClass();
        if (this.Q.b) {
            return;
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SplitCardViewModel$handleCrossSellOps$1(this, qVar, str, null), 3);
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final int H2() {
        return this.V1;
    }

    @Override // in.swiggy.android.discovery.interfaces.g
    public final void R1() {
        u1 u1Var = this.l2;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        this.l2 = null;
        u1 u1Var2 = this.m2;
        if (u1Var2 != null) {
            in.swiggy.android.commons.utils.p.c(u1Var2);
        }
        this.m2 = null;
        u1 u1Var3 = this.n2;
        if (u1Var3 != null) {
            in.swiggy.android.commons.utils.p.c(u1Var3);
        }
        this.n2 = null;
        kotlinx.coroutines.n.j(ViewModelKt.getViewModelScope(this).getCoroutineContext());
        io.reactivex.disposables.a aVar = this.L;
        if (aVar != null) {
            aVar.dispose();
        }
        this.d2 = null;
        ObservableField observableField = this.h2;
        in.swiggy.android.discovery.viewmodels.e eVar = (in.swiggy.android.discovery.viewmodels.e) observableField.b;
        if (eVar != null) {
            eVar.r2 = null;
        }
        observableField.f(null);
        ((in.swiggy.android.viewmodelfactoryutils.error.j) this.p0.getF87262a()).a();
        ((in.swiggy.android.widget.multisizemxn.item.d) this.T2.getF87262a()).a();
        this.Z1.clear();
        this.a2.clear();
        this.y1.clear();
    }

    public final void R3() {
        if (this.b2 || this.Q.b || this.c2) {
            return;
        }
        in.swiggy.android.searchresults.e.a(this.y1, Y3(), ListingDecoratorEngineSource.DIVIDER, new in.swiggy.android.commonapp.navigator.d(false));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0041  */
    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void S3(ApiSource apiSource) {
        ArrayList arrayList;
        apiSource.getClass();
        ObservableInt observableInt = this.T1;
        int i2 = observableInt.b;
        if (i2 >= 0) {
            ObservableArrayList observableArrayList = this.A1;
            if (i2 < observableArrayList.size()) {
                T t = observableArrayList.get(observableInt.b);
                t.getClass();
                in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar = ((a) t).f42508d;
                fVar.b().o(fVar.b().getFilterEndPoint());
                if (apiSource != ApiSource.Filters) {
                    this.y1.clear();
                    this.h2.f(null);
                    arrayList = (ArrayList) this.Z1.get(Integer.valueOf(i2));
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    this.e1.f(true);
                } else {
                    FilterUiType filterUiType = this.s;
                    if (filterUiType == null) {
                        Intrinsics.l("filterUiType");
                        throw null;
                    }
                    if (filterUiType != FilterUiType.New) {
                        this.y1.clear();
                        this.h2.f(null);
                        arrayList = (ArrayList) this.Z1.get(Integer.valueOf(i2));
                        if (arrayList != null) {
                            arrayList.clear();
                        }
                        this.e1.f(true);
                    }
                }
                f4(apiSource);
            }
        }
    }

    public final in.swiggy.android.commons.utils.contextservice.c T3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.F;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final dagger.a U3() {
        dagger.a aVar = this.x;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("crossSellItemHandler");
        throw null;
    }

    public final ArrayList W3() {
        return new ArrayList((List) this.E2.getF87262a());
    }

    public final HashMap X3() {
        in.swiggy.android.tejas.feature.listing.splitcard.model.g gVarB;
        String name;
        in.swiggy.android.tejas.feature.listing.splitcard.model.g gVarB2;
        in.swiggy.android.tejas.feature.listing.splitcard.model.g gVarB3;
        in.swiggy.android.tejas.feature.listing.splitcard.model.g gVarB4;
        int i2 = this.T1.b;
        in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar = (in.swiggy.android.tejas.feature.listing.splitcard.model.f) CollectionsKt.W(i2, this.f42590d.a().a());
        String str = "";
        String filterEndPoint = null;
        if (!this.Q.b) {
            Pair pair = new Pair("l2NodePos", String.valueOf(i2 + 1));
            if (fVar != null && (gVarB = fVar.b()) != null && (name = gVarB.getName()) != null) {
                str = name;
            }
            Pair pair2 = new Pair("l2NodeVal", str);
            dagger.a aVar = this.z;
            if (aVar == null) {
                Intrinsics.l("storeIdRepository");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            return p0.e(pair, pair2, new Pair("storeId", String.valueOf(((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY))));
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ObservableField observableField = this.U;
        ref$ObjectRef.f87429a = observableField.b;
        String apiEndPoint = (fVar == null || (gVarB4 = fVar.b()) == null) ? null : gVarB4.getApiEndPoint();
        if (apiEndPoint != null && !StringsKt.T(apiEndPoint)) {
            String strJ4 = j4(apiEndPoint);
            if (strJ4 == null) {
                strJ4 = (String) observableField.b;
            }
            ref$ObjectRef.f87429a = strJ4;
        }
        String apiEndPoint2 = (fVar == null || (gVarB3 = fVar.b()) == null) ? null : gVarB3.getApiEndPoint();
        if (apiEndPoint2 == null || apiEndPoint2.length() == 0) {
            if (fVar != null && (gVarB2 = fVar.b()) != null) {
                filterEndPoint = gVarB2.getFilterEndPoint();
            }
            if (filterEndPoint != null && !StringsKt.T(filterEndPoint)) {
                String strJ5 = j4(filterEndPoint);
                if (strJ5 == null) {
                    strJ5 = (String) observableField.b;
                }
                ref$ObjectRef.f87429a = strJ5;
            }
        }
        Pair pair3 = new Pair("tabPos", String.valueOf(i2 + 1));
        String str2 = (String) ref$ObjectRef.f87429a;
        return p0.e(pair3, new Pair("tabVal", str2 != null ? str2 : ""));
    }

    @Override // in.swiggy.android.discovery.interfaces.g
    public final void Y0(boolean z) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.y1) {
            if (obj instanceof in.swiggy.android.imCart.listeners.n) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.imCart.listeners.n) it.next()).f(z);
        }
    }

    public final in.swiggy.android.mvvm.services.k Y3() {
        in.swiggy.android.mvvm.services.k kVar = this.r;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final List Z3(Map map, Pair pair) {
        if (map != null || pair != null) {
            ArrayList arrayList = new ArrayList();
            if (map != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (!((Collection) entry.getValue()).isEmpty()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = ((Iterable) entry2.getValue()).iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new in.swiggy.android.tejas.feature.search.request.srp.c(((Facet) it.next()).getValue()));
                    }
                    arrayList.add(new in.swiggy.android.tejas.feature.search.request.srp.b((String) entry2.getKey(), arrayList2, null));
                }
            }
            if (pair != null) {
                arrayList.add(new in.swiggy.android.tejas.feature.search.request.srp.b((String) pair.f87263a, null, (in.swiggy.android.tejas.feature.search.request.srp.f) pair.b));
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }

    public final in.swiggy.android.repositories.listing.d a4() {
        in.swiggy.android.repositories.listing.d dVar = this.w;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("sortFilterContext");
        throw null;
    }

    public final AnalyticsData b4(int i2, String str) {
        String strC;
        String context;
        String screenName;
        Map<String, String> extraData;
        String str2;
        int i3;
        Object failure;
        Map<String, String> extraData2;
        str.getClass();
        dagger.a aVar = this.v;
        String str3 = null;
        str3 = null;
        str3 = null;
        str3 = null;
        if (aVar == null) {
            Intrinsics.l("imCart");
            throw null;
        }
        in.swiggy.android.instamart_base.store.m mVarG = ((y) aVar.get()).G();
        if (mVarG == null || (strC = mVarG.c(StoreType.PRIMARY)) == null) {
            strC = "";
        }
        LinkedHashMap linkedHashMapI = p0.i(new Pair("tabVal", str), new Pair("bl", "IM"), new Pair("storeId", strC));
        ObservableBoolean observableBoolean = this.Q;
        if (observableBoolean.b) {
        }
        ArrayList arrayListW3 = W3();
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
        AnalyticsData analyticsData = this.f42591e;
        if (analyticsData != null && (extraData2 = analyticsData.getExtraData()) != null) {
            linkedHashMapI.putAll(extraData2);
        }
        if (observableBoolean.b) {
            if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null && (str2 = extraData.get("tabMetadata")) != null && (i3 = i2 - 1) >= 0) {
                try {
                    kotlin.k kVar = Result.b;
                    String strOptString = new JSONArray(str2).optString(i3);
                    strOptString.getClass();
                    boolean zT = StringsKt.T(strOptString);
                    failure = strOptString;
                    if (zT) {
                        failure = null;
                    }
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                str3 = (String) (failure instanceof Result.Failure ? null : failure);
            }
            if (str3 != null) {
                linkedHashMapI.put("offer_price", str3);
            }
        }
        return new AnalyticsData((analyticsData == null || (screenName = analyticsData.getScreenName()) == null) ? "-" : screenName, str, (analyticsData == null || (context = analyticsData.getContext()) == null) ? "-" : context, "impression-tab", "click-tab", Integer.valueOf(i2), null, linkedHashMapI, 64, null);
    }

    @Override // in.swiggy.android.discovery.interfaces.g
    public final ObservableArrayList c3() {
        return this.y1;
    }

    public final in.swiggy.android.repositories.interfaces.a c4() {
        in.swiggy.android.repositories.interfaces.a aVar = this.B;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l(LogSubCategory.Action.USER);
        throw null;
    }

    public final void d4(in.swiggy.android.tejas.g gVar, int i2, ApiSource apiSource) {
        String screenName;
        boolean zO;
        gVar.getClass();
        apiSource.getClass();
        boolean z = this.o2;
        if (z || apiSource == ApiSource.Filters) {
            if (apiSource == ApiSource.Filters) {
                ArrayList arrayList = (ArrayList) this.Z1.get(Integer.valueOf(i2));
                if (arrayList != null) {
                    arrayList.clear();
                }
                this.y1.clear();
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(i2, this.A1);
            if (aVar != null) {
                ((a) aVar).f42508d.a().clear();
            }
            this.P.f(true);
            in.swiggy.android.viewmodelfactoryutils.error.j jVar = (in.swiggy.android.viewmodelfactoryutils.error.j) this.p0.getF87262a();
            in.swiggy.android.tejas.commons.error.s sVarA = gVar.a();
            AnalyticsData analyticsData = this.f42591e;
            if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                screenName = "";
            }
            jVar.d(sVarA, new in.swiggy.android.logging.error.a(screenName, "mReferrer", null), gVar.c());
            a4().f62801a.onNext(new in.swiggy.android.repositories.listing.a(gVar.a()));
            return;
        }
        if (z) {
            return;
        }
        try {
            kotlin.k kVar = Result.b;
            in.swiggy.android.tejas.commons.error.s sVarA2 = gVar.a();
            in.swiggy.android.tejas.commons.error.c cVar = sVarA2 instanceof in.swiggy.android.tejas.commons.error.c ? (in.swiggy.android.tejas.commons.error.c) sVarA2 : null;
            in.swiggy.android.pagination.d dVar = this.C1;
            if (cVar == null || cVar.a() != 91) {
                dVar.c();
                return;
            }
            ArrayList arrayList2 = dVar.f61605a;
            if (dVar.b != BusinessLine.Instamart) {
                zO = false;
            } else {
                IFeatureFlags iFeatureFlags = dVar.f61612i;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_im_stop_auto_pagination_on_error"), false);
            }
            if (zO) {
                dVar.f61614k = false;
                dVar.f61613j = 0;
            }
            arrayList2.remove((in.swiggy.android.pagination.viewmodels.g) dVar.p.getF87262a());
            arrayList2.remove((in.swiggy.android.pagination.viewmodels.f) dVar.q.getF87262a());
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r10v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v2 ??, new type: int[]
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
    /* JADX WARN: Failed to calculate best type for var: r28v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r28v3 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r28v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r28v4 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r28v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r28v5 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r4v64 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v64 ??, new type: boolean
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
    /* JADX WARN: Failed to calculate best type for var: r6v51 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v51 ??, new type: boolean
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
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r19v2 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public final void e4() {
        /*
            Method dump skipped, instruction units count: 2153
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.discovery.splitpage.s.e4():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f4(ApiSource apiSource) {
        ObservableInt observableInt = this.T1;
        int i2 = observableInt.b;
        if (i2 >= 0) {
            ObservableArrayList observableArrayList = this.A1;
            if (i2 < observableArrayList.size()) {
                T t = observableArrayList.get(observableInt.b);
                t.getClass();
                i4(i2, ((a) t).f42508d, apiSource);
            }
        }
    }

    @Override // in.swiggy.android.discovery.interfaces.g
    public final ObservableInt g() {
        return this.z2;
    }

    @Override // in.swiggy.android.discovery.interfaces.g
    public final void g0(in.swiggy.android.imCart.operations.i iVar) {
        Object next;
        iVar.getClass();
        Collection<ArrayList> collectionValues = this.Z1.values();
        collectionValues.getClass();
        for (ArrayList<in.swiggy.android.mvvm.base.a> arrayList : collectionValues) {
            arrayList.getClass();
            for (in.swiggy.android.mvvm.base.a aVar : arrayList) {
                if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                    ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
                }
            }
        }
        Iterator<T> it = this.y1.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.instamart_widgets_kit.crossitems.a));
        in.swiggy.android.imCart.listeners.b bVar = next instanceof in.swiggy.android.imCart.listeners.b ? (in.swiggy.android.imCart.listeners.b) next : null;
        if (bVar != null) {
            bVar.n1(iVar);
        }
        ObservableInt observableInt = this.T1;
        int i2 = observableInt.b;
        in.swiggy.android.tejas.feature.listing.splitcard.model.b bVar2 = this.f42590d;
        if (this.Q.b) {
            return;
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SplitCardViewModel$handleCartUpdate$2(this, (in.swiggy.android.tejas.feature.listing.splitcard.model.f) CollectionsKt.W(observableInt.b, bVar2.a().a()), iVar, this.S.b ? "VIEW_CONTEXT_HALF_CARD" : null, null), 3);
    }

    public final void g4(String str, String str2) {
        Map mapG = p0.g(new Pair("Category Name", str), new Pair("Filter", str2), new Pair("swuid", ((in.swiggy.android.repositories.saveablecontexts.f) c4()).J()));
        Map mapG2 = p0.g(new Pair("category_name", str), new Pair("categoryfilter_name", str2), new Pair("sid", ((in.swiggy.android.repositories.saveablecontexts.f) c4()).G()), new Pair("tid", ((in.swiggy.android.repositories.saveablecontexts.f) c4()).K()), new Pair("swuid", ((in.swiggy.android.repositories.saveablecontexts.f) c4()).J()));
        in.swiggy.android.discovery.instamart.b bVar = this.y;
        if (bVar != null) {
            bVar.a(InstamartL2PageType.CATEGORY, mapG, mapG2);
        } else {
            Intrinsics.l("instamartHomePageEventLogger");
            throw null;
        }
    }

    public final void h4(int i2, String str, String str2) {
        String name;
        String name2;
        String screenName;
        String queryParameter;
        in.swiggy.android.tejas.feature.listing.splitcard.model.g gVarB;
        String filterEndPoint;
        Uri uri;
        in.swiggy.android.tejas.feature.listing.splitcard.model.g gVarB2;
        in.swiggy.android.tejas.feature.listing.splitcard.model.b bVar = this.f42590d;
        str.getClass();
        try {
            in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar = (in.swiggy.android.tejas.feature.listing.splitcard.model.f) CollectionsKt.W(i2, bVar.a().a());
            String str3 = "";
            if (fVar == null || (gVarB2 = fVar.b()) == null || (name2 = gVarB2.getName()) == null) {
                name2 = "";
            }
            AnalyticsData analyticsData = this.f42591e;
            if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                screenName = "-";
            }
            Object objZ3 = Z3(this.r2, this.s2);
            if (objZ3 == null) {
                objZ3 = "";
            }
            in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar2 = (in.swiggy.android.tejas.feature.listing.splitcard.model.f) CollectionsKt.W(i2, bVar.a().a());
            if (fVar2 == null || (gVarB = fVar2.b()) == null || (filterEndPoint = gVarB.getFilterEndPoint()) == null || (uri = Uri.parse(filterEndPoint)) == null || (queryParameter = uri.getQueryParameter("collection.id")) == null) {
                queryParameter = this.t2;
            }
            Pair pair = new Pair("category_name", str);
            Pair pair2 = new Pair("screen_name", screenName);
            Pair pair3 = new Pair("error_type", str2);
            Pair pair4 = new Pair("categoryfilter_name", name2);
            Pair pair5 = new Pair("list_of_filters", objZ3);
            String str4 = this.f2;
            if (str4 != null) {
                str3 = str4;
            }
            Map mapG = p0.g(pair, pair2, pair3, pair4, pair5, new Pair("layout_id", str3), new Pair("collection_id", queryParameter));
            in.swiggy.android.discovery.instamart.b bVar2 = this.y;
            if (bVar2 == null) {
                Intrinsics.l("instamartHomePageEventLogger");
                throw null;
            }
            InstamartL2PageType instamartL2PageType = InstamartL2PageType.CATEGORY;
            instamartL2PageType.getClass();
            if (in.swiggy.android.discovery.instamart.a.f42006a[instamartL2PageType.ordinal()] == 1) {
                bVar2.b.a("instamart_category_page_error", mapG);
            }
        } catch (Exception e2) {
            if (s.class.isAnonymousClass()) {
                name = s.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = s.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.e(name, e2.getMessage());
        }
    }

    public final void i4(int i2, in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar, ApiSource apiSource) {
        if (this.j2 && this.k2 == i2) {
            return;
        }
        u1 u1Var = this.l2;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        String apiEndPoint = fVar.b().getApiEndPoint();
        if (apiEndPoint == null) {
            return;
        }
        dagger.a aVar = this.t;
        if (aVar == null) {
            Intrinsics.l("enrichedUrlHelper");
            throw null;
        }
        String strA = ((in.swiggy.android.instamart.repository.b) aVar.get()).a(apiEndPoint);
        this.o2 = true;
        ArrayList arrayListA = fVar.a();
        arrayListA.getClass();
        if (arrayListA.isEmpty()) {
            this.e1.f(true);
        } else {
            this.o2 = false;
        }
        this.j2 = true;
        this.k2 = i2;
        this.l2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new SplitCardViewModel$makeApiCall$$inlined$ioScope$1(null, this, strA, i2, fVar, apiSource), 2);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        GradientDrawable.Orientation orientation;
        List colors;
        String imageId;
        HeaderStyling headerStyling;
        String creativeId;
        String imageId2;
        HeaderStyling headerStyling2;
        LabelFont subtitleTypography;
        HeaderStyling headerStyling3;
        LabelFont titleTypography;
        String subtitle;
        String leadingText;
        String imageId3;
        ((b) this.g2.getF87262a()).a(ViewModelKt.getViewModelScope(this));
        ObservableBoolean observableBoolean = this.Q;
        if (observableBoolean.b) {
            Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) T3()).u().z();
            numZ.getClass();
            this.N.f(numZ.intValue());
            if (observableBoolean.b) {
                in.swiggy.android.tejas.feature.listing.splitcard.model.b bVar = this.f42590d;
                GridHeaderData gridHeaderDataC = bVar.c();
                this.F2.f(gridHeaderDataC != null);
                GradientStyle gradientStyle = null;
                String title = gridHeaderDataC != null ? gridHeaderDataC.getTitle() : null;
                if (title == null) {
                    title = "";
                }
                this.G2.f(title);
                String leadingText2 = gridHeaderDataC != null ? gridHeaderDataC.getLeadingText() : null;
                if (leadingText2 == null) {
                    leadingText2 = "";
                }
                this.H2.f(leadingText2);
                String subtitle2 = gridHeaderDataC != null ? gridHeaderDataC.getSubtitle() : null;
                if (subtitle2 == null) {
                    subtitle2 = "";
                }
                this.I2.f(subtitle2);
                String imageId4 = gridHeaderDataC != null ? gridHeaderDataC.getImageId() : null;
                if (imageId4 == null) {
                    imageId4 = "";
                }
                this.J2.f(imageId4);
                this.K2.f((gridHeaderDataC == null || (imageId3 = gridHeaderDataC.getImageId()) == null || imageId3.length() <= 0) ? false : true);
                this.L2.f((gridHeaderDataC == null || (leadingText = gridHeaderDataC.getLeadingText()) == null || leadingText.length() <= 0) ? false : true);
                this.M2.f((gridHeaderDataC == null || (subtitle = gridHeaderDataC.getSubtitle()) == null || subtitle.length() <= 0) ? false : true);
                if (gridHeaderDataC != null && (headerStyling3 = gridHeaderDataC.getHeaderStyling()) != null && (titleTypography = headerStyling3.getTitleTypography()) != null) {
                    this.N2.f(androidx.camera.core.impl.utils.executor.i.l0(in.swiggy.android.instamart_widgets.di.b.b0(LabelFont.valueOf(titleTypography.toString()), null)));
                }
                if (gridHeaderDataC != null && (headerStyling2 = gridHeaderDataC.getHeaderStyling()) != null && (subtitleTypography = headerStyling2.getSubtitleTypography()) != null) {
                    this.O2.f(androidx.camera.core.impl.utils.executor.i.l0(in.swiggy.android.instamart_widgets.di.b.b0(LabelFont.valueOf(subtitleTypography.toString()), null)));
                }
                Lazy lazy = this.B2;
                ObservableField observableField = this.C2;
                if (gridHeaderDataC != null && (imageId2 = gridHeaderDataC.getImageId()) != null) {
                    observableField.f(in.swiggy.android.commons.utils.contextservice.c.l(T3(), ((Number) lazy.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), imageId2, BusinessLine.Instamart, 48));
                }
                MediaConfig mediaConfig = gridHeaderDataC != null ? gridHeaderDataC.getMediaConfig() : null;
                ObservableBoolean observableBoolean2 = this.Q2;
                ObservableBoolean observableBoolean3 = this.P2;
                if (mediaConfig == null || (creativeId = mediaConfig.getCreativeId()) == null || StringsKt.T(creativeId)) {
                    observableBoolean3.f(false);
                    observableBoolean2.f(false);
                } else {
                    String creativeId2 = mediaConfig.getCreativeId();
                    String strA = creativeId2 != null ? creativeId2 : "";
                    boolean z = x.x(strA, "http://", false) || x.x(strA, "https://", false);
                    if (mediaConfig.isLottie()) {
                        if (!z) {
                            in.swiggy.android.commons.utils.contextservice.c cVarT3 = T3();
                            strA = ((in.swiggy.android.commons.utils.contextservice.b) cVarT3).A(((in.swiggy.android.commons.utils.contextservice.b) cVarT3).r(), strA);
                        }
                        observableBoolean3.f(true);
                        observableBoolean2.f(false);
                        this.R2.f(strA);
                    } else if (mediaConfig.isImage()) {
                        if (!z) {
                            in.swiggy.android.commons.utils.contextservice.c cVarT4 = T3();
                            strA = ((in.swiggy.android.commons.utils.contextservice.b) cVarT4).A(((in.swiggy.android.commons.utils.contextservice.b) cVarT4).r(), strA);
                        }
                        observableBoolean3.f(false);
                        observableBoolean2.f(true);
                        this.S2.f(strA);
                    } else {
                        observableBoolean3.f(false);
                        observableBoolean2.f(false);
                    }
                }
                ArrayList arrayList = new ArrayList();
                GridHeaderData gridHeaderDataC2 = bVar.c();
                if (gridHeaderDataC2 != null && (headerStyling = gridHeaderDataC2.getHeaderStyling()) != null) {
                    gradientStyle = headerStyling.getGradientStyle();
                }
                if (gridHeaderDataC2 != null && (imageId = gridHeaderDataC2.getImageId()) != null) {
                    observableField.f(in.swiggy.android.commons.utils.contextservice.c.l(T3(), ((Number) lazy.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), imageId, BusinessLine.Instamart, 48));
                }
                if (gradientStyle != null && (colors = gradientStyle.getColors()) != null) {
                    Iterator it = colors.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(in.swiggy.android.foodcartcommons.services.c.N((String) it.next(), 0)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                if (arrayList.size() == 1) {
                    arrayList.add(arrayList.get(0));
                }
                int angle = (((gradientStyle != null ? gradientStyle.getAngle() : 270) % 360) + 360) % 360;
                if (angle == 0) {
                    orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                } else if (angle == 45) {
                    orientation = GradientDrawable.Orientation.BL_TR;
                } else if (angle == 90) {
                    orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                } else if (angle == 135) {
                    orientation = GradientDrawable.Orientation.BR_TL;
                } else if (angle == 180) {
                    orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                } else if (angle == 225) {
                    orientation = GradientDrawable.Orientation.TR_BL;
                } else if (angle != 270) {
                    orientation = angle != 315 ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.TL_BR;
                } else {
                    orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                }
                GradientDrawable gradientDrawable = new GradientDrawable(orientation, CollectionsKt.D0(arrayList));
                gradientDrawable.setShape(0);
                this.A2.f(new LayerDrawable(new GradientDrawable[]{gradientDrawable}));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l4() {
        int i2 = this.T1.b;
        if (i2 >= 0) {
            ObservableArrayList observableArrayList = this.A1;
            if (i2 >= observableArrayList.size()) {
                return;
            }
            T t = observableArrayList.get(i2);
            a aVar = t instanceof a ? (a) t : null;
            in.swiggy.android.tejas.feature.listing.splitcard.model.f fVar = aVar != null ? aVar.f42508d : null;
            if (fVar != null) {
                i4(i2, fVar, ApiSource.Others);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:32:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x006f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:38:0x0084  */
    /* JADX WARN: Code duplicated, block: B:40:0x0088  */
    public final void m4(List list) {
        String screenName;
        String str;
        HashMap map;
        Map<String, String> extraData;
        in.swiggy.android.analytics.interfaces.a aVar;
        String impressionObjectName;
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (((ListingCardEntity) it.next()) instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.d) {
                AnalyticsData analyticsData = this.f42591e;
                if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                    return;
                }
                String context = analyticsData.getContext();
                if (context != null && !StringsKt.T(context)) {
                    try {
                        JSONObject jSONObject = new JSONObject(context);
                        jSONObject.put("state", "No item found");
                        String string = JSONObjectInstrumentation.toString(jSONObject);
                        string.getClass();
                        str = string;
                    } catch (Exception unused) {
                        str = context;
                    }
                    map = new HashMap();
                    extraData = analyticsData.getExtraData();
                    if (extraData != null) {
                        map.putAll(extraData);
                    }
                    aVar = this.H;
                    if (aVar != null) {
                        Intrinsics.l("swiggyEventHandler");
                        throw null;
                    }
                    if (aVar != null) {
                        Intrinsics.l("swiggyEventHandler");
                        throw null;
                    }
                    impressionObjectName = analyticsData.getImpressionObjectName();
                    if (impressionObjectName == null) {
                        impressionObjectName = "-";
                    }
                    aVar.a(aVar.i(screenName, impressionObjectName, "-", "-", str, map));
                    return;
                }
                context = "{\"state\":\"No item found\"}";
                str = context;
                map = new HashMap();
                extraData = analyticsData.getExtraData();
                if (extraData != null) {
                    map.putAll(extraData);
                }
                aVar = this.H;
                if (aVar != null) {
                    Intrinsics.l("swiggyEventHandler");
                    throw null;
                }
                if (aVar != null) {
                    Intrinsics.l("swiggyEventHandler");
                    throw null;
                }
                impressionObjectName = analyticsData.getImpressionObjectName();
                if (impressionObjectName == null) {
                    impressionObjectName = "-";
                }
                aVar.a(aVar.i(screenName, impressionObjectName, "-", "-", str, map));
                return;
            }
        }
    }

    public final void n4(k1 k1Var) {
        k1Var.getClass();
        this.O = k1Var;
        HashMap map = this.Z1;
        map.getClass();
        k1Var.t = map;
        ObservableInt observableInt = this.T1;
        observableInt.getClass();
        k1Var.x = observableInt;
        ObservableArrayList observableArrayList = this.y1;
        observableArrayList.getClass();
        k1Var.u = observableArrayList;
        ObservableInt observableInt2 = this.y2;
        observableInt2.getClass();
        k1Var.v = observableInt2;
        ObservableInt observableInt3 = this.z2;
        observableInt3.getClass();
        k1Var.w = observableInt3;
        ObservableBoolean observableBoolean = this.i2;
        observableBoolean.getClass();
        k1Var.y = observableBoolean;
        k1Var.z = false;
    }

    public final void o4() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.y1) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj;
            if ((aVar instanceof u) && (((u) aVar).G.getWidgetItem() instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a)) {
                arrayList.add(obj);
            }
        }
        int i2 = 0;
        for (Object obj2 : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) obj2;
            if (aVar2 instanceof u) {
                GridWidgetItem widgetItem = ((u) aVar2).G.getWidgetItem();
                in.swiggy.android.tejas.commons.instamart.grid.models.a aVar3 = widgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem : null;
                if (aVar3 != null) {
                    aVar3.l(Integer.valueOf(i3));
                }
            }
            i2 = i3;
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        R1();
        kotlinx.coroutines.n.h(ViewModelKt.getViewModelScope(this), null);
        super.onCleared();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        this.w2.l();
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        R1();
    }

    @Override // in.swiggy.android.discovery.interfaces.g
    public final ObservableInt p1() {
        return this.y2;
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final void v1() {
        if (this.Q.b) {
            for (in.swiggy.android.mvvm.base.a aVar : this.A1) {
                j jVar = aVar instanceof j ? (j) aVar : null;
                if (jVar != null) {
                    jVar.q.f(jVar.o.b);
                }
            }
            this.X1.f(false);
        }
        if (this.p2) {
            this.p2 = false;
            this.U1.f(true);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SplitCardViewModel$onCompletePositionAnimation$2(this, null), 3);
        }
    }

    @Override // in.swiggy.android.discovery.interfaces.g
    public final ObservableInt w3() {
        return this.U2;
    }
}
