package in.swiggy.android.searchcommons.tabs;

import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Color;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.pager.h0;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.work.impl.model.p;
import com.google.android.gms.measurement.internal.v;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.r1;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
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
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class n implements in.swiggy.android.apputils.interfaces.f {
    public final ObservableBoolean A;
    public final ObservableBoolean B;
    public final ObservableInt C;
    public final ObservableInt D;
    public in.swiggy.android.tejas.feature.listing.navigation.model.d E;
    public k F;
    public final ObservableArrayList G;
    public final ObservableBoolean H;
    public final Lazy I;
    public final ObservableBoolean J;
    public final ObservableBoolean K;
    public final ObservableField L;
    public final ObservableBoolean M;
    public final ObservableField N;
    public in.swiggy.android.listingkit.f O;
    public in.swiggy.android.listingkit.c P;
    public final ObservableBoolean Q;
    public final ObservableField R;
    public in.swiggy.android.searchkit.l S;
    public String T;
    public String U;
    public final v V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f63564a;
    public final io.reactivex.disposables.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SearchEntryPoint f63565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.searchkit.tabs.a f63566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f63567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.analytics.impl.a f63568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SharedPreferences f63569g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f63570h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f63571i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f63572j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.b f63573k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.b f63574l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.b f63575m;
    public io.reactivex.processors.c n;
    public in.swiggy.android.commons.utils.a o;
    public IFeatureFlags p;
    public ValueAnimator q;
    public float r;
    public final LinkedHashMap s;
    public final Lazy t;
    public final Lazy u;
    public Tab v;
    public Integer w;
    public Integer x;
    public final ObservableInt y;
    public final ObservableField z;

    public n(Function2 function2, io.reactivex.disposables.a aVar, SearchEntryPoint searchEntryPoint, in.swiggy.android.searchkit.tabs.a aVar2, Function0 function0) {
        aVar.getClass();
        searchEntryPoint.getClass();
        aVar2.getClass();
        this.f63564a = function2;
        this.b = aVar;
        this.f63565c = searchEntryPoint;
        this.f63566d = aVar2;
        this.f63567e = function0;
        this.r = 1.0f;
        this.s = new LinkedHashMap();
        final int i2 = 0;
        this.t = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.l
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z;
                int i3 = i2;
                n nVar = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.commons.utils.a aVar3 = nVar.o;
                        if (aVar3 != null) {
                            return r1.b((in.swiggy.android.dependencyconfig.d) aVar3);
                        }
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    case 1:
                        return Integer.valueOf(nVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_80dp));
                    default:
                        boolean z2 = false;
                        if (nVar.f()) {
                            in.swiggy.android.commons.utils.contextservice.c cVar = nVar.f63572j;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                            float fT = bVar.t();
                            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                z = false;
                            } else {
                                in.swiggy.android.commons.utils.j jVar = bVar.b;
                                z = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
                            }
                            if (z) {
                                IFeatureFlags iFeatureFlags = nVar.p;
                                if (iFeatureFlags == null) {
                                    Intrinsics.l("featureFlags");
                                    throw null;
                                }
                                if (com.facebook.appevents.j.O(iFeatureFlags.getValue("android_im_large_screen_revamp"), true)) {
                                    z2 = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z2);
                }
            }
        });
        final int i3 = 1;
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.l
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z;
                int i4 = i3;
                n nVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commons.utils.a aVar3 = nVar.o;
                        if (aVar3 != null) {
                            return r1.b((in.swiggy.android.dependencyconfig.d) aVar3);
                        }
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    case 1:
                        return Integer.valueOf(nVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_80dp));
                    default:
                        boolean z2 = false;
                        if (nVar.f()) {
                            in.swiggy.android.commons.utils.contextservice.c cVar = nVar.f63572j;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                            float fT = bVar.t();
                            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                z = false;
                            } else {
                                in.swiggy.android.commons.utils.j jVar = bVar.b;
                                z = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
                            }
                            if (z) {
                                IFeatureFlags iFeatureFlags = nVar.p;
                                if (iFeatureFlags == null) {
                                    Intrinsics.l("featureFlags");
                                    throw null;
                                }
                                if (com.facebook.appevents.j.O(iFeatureFlags.getValue("android_im_large_screen_revamp"), true)) {
                                    z2 = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z2);
                }
            }
        });
        this.w = 0;
        this.x = 0;
        this.y = new ObservableInt(0);
        Color.parseColor("#0050FF");
        this.z = new ObservableField();
        this.A = new ObservableBoolean(false);
        this.B = new ObservableBoolean(false);
        this.C = new ObservableInt(0);
        this.D = new ObservableInt(0);
        this.G = new ObservableArrayList();
        this.H = new ObservableBoolean(false);
        final int i4 = 2;
        this.I = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.searchcommons.tabs.l
            public final /* synthetic */ n b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z;
                int i5 = i4;
                n nVar = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.commons.utils.a aVar3 = nVar.o;
                        if (aVar3 != null) {
                            return r1.b((in.swiggy.android.dependencyconfig.d) aVar3);
                        }
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    case 1:
                        return Integer.valueOf(nVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_80dp));
                    default:
                        boolean z2 = false;
                        if (nVar.f()) {
                            in.swiggy.android.commons.utils.contextservice.c cVar = nVar.f63572j;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
                            float fT = bVar.t();
                            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                z = false;
                            } else {
                                in.swiggy.android.commons.utils.j jVar = bVar.b;
                                z = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
                            }
                            if (z) {
                                IFeatureFlags iFeatureFlags = nVar.p;
                                if (iFeatureFlags == null) {
                                    Intrinsics.l("featureFlags");
                                    throw null;
                                }
                                if (com.facebook.appevents.j.O(iFeatureFlags.getValue("android_im_large_screen_revamp"), true)) {
                                    z2 = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z2);
                }
            }
        });
        this.J = new ObservableBoolean(false);
        this.K = new ObservableBoolean(false);
        this.L = new ObservableField();
        this.M = new ObservableBoolean(false);
        this.N = new ObservableField(0L);
        this.Q = new ObservableBoolean();
        this.R = new ObservableField();
        this.S = in.swiggy.android.searchkit.j.f63590c;
        this.T = "";
        this.U = "";
        this.V = new v(28);
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final void A2(Pair pair, int i2) {
        this.z.f(new Pair(pair.f87263a, pair.b));
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final int H2() {
        Integer num = this.x;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final void a() {
        if (this.H.b) {
            j(false);
            this.M.f(false);
            this.N.f(0L);
            this.G.clear();
            this.L.f(null);
        }
        this.w = 0;
        this.x = 0;
        this.v = null;
        this.F = null;
        this.S = in.swiggy.android.searchkit.j.f63590c;
    }

    public final in.swiggy.android.analytics.interfaces.a b() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f63570h;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final ObservableBoolean c() {
        return this.M;
    }

    public final in.swiggy.android.mvvm.services.k d() {
        in.swiggy.android.mvvm.services.k kVar = this.f63571i;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final void e() {
        this.O = new in.swiggy.android.listingkit.f((List) this.G, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 510);
        this.P = new in.swiggy.android.listingkit.c();
        io.reactivex.processors.c cVar = this.n;
        if (cVar == null) {
            Intrinsics.l("searchStateProcessor");
            throw null;
        }
        this.b.b(cVar.i(io.reactivex.android.schedulers.b.a()).k(new in.swiggy.android.payment.services.eligibility.a(new in.swiggy.android.nux.login.b(this, 18), 28)));
        m(this.r);
        int i2 = m.f63563a[this.f63565c.ordinal()];
        ObservableInt observableInt = this.D;
        ObservableInt observableInt2 = this.C;
        if (i2 == 1) {
            observableInt2.f(d().a(in.swiggy.android.commonsui.ui.f.transparent));
            observableInt.f(0);
        } else {
            observableInt2.f(d().a(in.swiggy.android.commonsui.ui.f.white));
            observableInt.f(d().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
        }
    }

    public final boolean f() {
        return this.f63565c == SearchEntryPoint.INSTAMART;
    }

    public final boolean g() {
        return ((Boolean) this.I.getF87262a()).booleanValue();
    }

    public final void h(String str, boolean z, List list, List list2, List list3, in.swiggy.android.tejas.feature.listing.navigation.model.d dVar, boolean z2, String str2, boolean z3, String str3) throws JSONException {
        Object next;
        String id;
        Tab data;
        n nVar;
        String id2;
        boolean z4;
        n nVar2;
        k kVar;
        g iVar;
        Tab data2;
        TabEntity tabEntity;
        Tab data3;
        n nVar3 = this;
        str.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        str2.getClass();
        str3.getClass();
        if ((dVar != null ? dVar.b() : null) == null || dVar.b().e().isEmpty() || dVar.b().e().size() <= 1) {
            return;
        }
        nVar3.E = dVar;
        ArrayList arrayList = new ArrayList();
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB = dVar.b();
        List listE = cVarB.e();
        if ((listE instanceof Collection) && listE.isEmpty()) {
            tabEntity = (TabEntity) CollectionsKt.firstOrNull(cVarB.e());
            if (tabEntity != null) {
                data3.setSelected(true);
            }
        } else {
            Iterator it = listE.iterator();
            while (true) {
                if (!it.hasNext()) {
                    tabEntity = (TabEntity) CollectionsKt.firstOrNull(cVarB.e());
                    if (tabEntity != null && (data3 = tabEntity.getData()) != null) {
                        data3.setSelected(true);
                    }
                } else if (((TabEntity) it.next()).getData().isSelected()) {
                }
            }
        }
        RequestContextMetadata contextMetadata = dVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        Iterator it2 = dVar.b().e().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((TabEntity) next).getData().isSelected());
        TabEntity tabEntity2 = (TabEntity) next;
        String str4 = "";
        if (tabEntity2 == null || (data2 = tabEntity2.getData()) == null || (id = data2.getId()) == null) {
            TabEntity tabEntity3 = (TabEntity) CollectionsKt.firstOrNull(dVar.b().e());
            id = (tabEntity3 == null || (data = tabEntity3.getData()) == null) ? null : data.getId();
            if (id == null) {
                id = "";
            }
        }
        JSONObject jSONObjectP = com.appsflyer.internal.k.p("query", str);
        if (requestId != null) {
            jSONObjectP.put("grid", requestId);
        }
        jSONObjectP.put("currentTab", id);
        nVar3.T = a1.o(jSONObjectP, jSONObjectP, "queryUniqueId", str3);
        RequestContextMetadata contextMetadata2 = dVar.getContextMetadata();
        String requestId2 = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
        JSONObject jSONObjectP2 = com.appsflyer.internal.k.p("query", str);
        if (requestId2 != null) {
            jSONObjectP2.put("grid", requestId2);
        }
        jSONObjectP2.put("tid", str2);
        SearchEntryPoint searchEntryPoint = nVar3.f63565c;
        jSONObjectP2.put("categoryPage", searchEntryPoint.getEntryPointName());
        String string = JSONObjectInstrumentation.toString(jSONObjectP2);
        string.getClass();
        nVar3.U = string;
        boolean z5 = false;
        int i2 = 0;
        for (Object obj : cVarB.e()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            TabEntity tabEntity4 = (TabEntity) obj;
            AnalyticsData analyticsData = tabEntity4.getAnalyticsData();
            if (analyticsData != null) {
                analyticsData.setPosition(Integer.valueOf(i3));
            }
            boolean z6 = i2 == cVarB.e().size() - 1 ? true : z5;
            if (m.f63563a[searchEntryPoint.ordinal()] != 1) {
                int i4 = i2;
                z4 = z5;
                Tab data4 = tabEntity4.getData();
                String title = tabEntity4.getData().getTitle();
                boolean zIsSelected = tabEntity4.getData().isSelected();
                SearchTabViewModel$createDefaultTabVm$tabVM$1 searchTabViewModel$createDefaultTabVm$tabVM$1 = new SearchTabViewModel$createDefaultTabVm$tabVM$1(2, nVar3, n.class, "tabItemClickHandler", "tabItemClickHandler(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;Lin/swiggy/android/searchcommons/tabs/SearchTabItemViewModelUX4;)V", 0);
                nVar2 = nVar3;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata3 = tabEntity4.getContextMetadata();
                String requestId3 = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
                String widgetId = tabEntity4.getWidgetId();
                aVar.getClass();
                kVar = new k(data4, title, zIsSelected, i4, analyticsData, searchTabViewModel$createDefaultTabVm$tabVM$1, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId3, widgetId), nVar2.S);
                dagger.b bVar = nVar2.f63573k;
                if (bVar == null) {
                    Intrinsics.l("searchTabItemViewModelMembersInjector");
                    throw null;
                }
                bVar.injectMembers(kVar);
            } else {
                if (!z2) {
                    return;
                }
                IFeatureFlags iFeatureFlags = nVar3.p;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                String value = iFeatureFlags.getValue("enable_im_search_browsable");
                if (value == null || !com.facebook.appevents.j.O(value, com.facebook.appevents.j.O("true", z5))) {
                    return;
                }
                int i5 = m.b[cVarB.d().ordinal()];
                if (i5 == 1) {
                    z4 = z5;
                    iVar = new i(tabEntity4.getData(), tabEntity4.getData().getImageUrl(), new SearchTabViewModel$createInstamartTabVm$tabVM$1(2, nVar3, n.class, "tabItemClickHandler", "tabItemClickHandler(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;Lin/swiggy/android/searchcommons/tabs/SearchTabItemViewModelUX4;)V", 0), i2, analyticsData, com.facebook.appevents.internal.e.Q(tabEntity4.getData().getSliderColors(), Color.parseColor("#0050FF")), z6, nVar3.g());
                    dagger.b bVar2 = nVar3.f63575m;
                    if (bVar2 == null) {
                        Intrinsics.l("instamartSearchTabItemVMV2MembersInjector");
                        throw null;
                    }
                    bVar2.injectMembers(iVar);
                    iVar.o();
                } else if (i5 == 2) {
                    z4 = z5;
                    iVar = new g(tabEntity4.getData(), tabEntity4.getData().getImageUrl(), new SearchTabViewModel$createInstamartTabVm$tabVM$2(2, nVar3, n.class, "tabItemClickHandler", "tabItemClickHandler(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;Lin/swiggy/android/searchcommons/tabs/SearchTabItemViewModelUX4;)V", 0), i2, analyticsData, com.facebook.appevents.internal.e.Q(tabEntity4.getData().getSliderColors(), Color.parseColor("#0050FF")), z6, nVar3.g());
                    dagger.b bVar3 = nVar3.f63574l;
                    if (bVar3 == null) {
                        Intrinsics.l("instamartSearchTabItemViewModelMembersInjector");
                        throw null;
                    }
                    bVar3.injectMembers(iVar);
                    iVar.o();
                } else {
                    if (i5 != 3) {
                        p.j();
                        return;
                    }
                    z4 = z5;
                    iVar = new g(tabEntity4.getData(), tabEntity4.getData().getImageUrl(), new SearchTabViewModel$createInstamartTabVm$tabVM$3(2, nVar3, n.class, "tabItemClickHandler", "tabItemClickHandler(Lin/swiggy/android/tejas/commons/listing/navigation/model/Tab;Lin/swiggy/android/searchcommons/tabs/SearchTabItemViewModelUX4;)V", 0), i2, analyticsData, com.facebook.appevents.internal.e.Q(tabEntity4.getData().getSliderColors(), Color.parseColor("#0050FF")), z6, nVar3.g());
                    dagger.b bVar4 = nVar3.f63574l;
                    if (bVar4 == null) {
                        Intrinsics.l("instamartSearchTabItemViewModelMembersInjector");
                        throw null;
                    }
                    bVar4.injectMembers(iVar);
                    iVar.o();
                }
                nVar2 = nVar3;
                kVar = iVar;
            }
            arrayList.add(kVar);
            if (tabEntity4.getData().isSelected()) {
                nVar2.l(tabEntity4.getData(), kVar);
            }
            nVar3 = nVar2;
            z5 = z4;
            i2 = i3;
        }
        boolean z7 = z5;
        n nVar4 = nVar3;
        SharedPreferences sharedPreferences = nVar4.f63569g;
        if (sharedPreferences == null) {
            Intrinsics.l("mSharedPreferences");
            throw null;
        }
        String string2 = sharedPreferences.getString("SEARCH_TYPE", "NULL");
        Tab tab = nVar4.v;
        if (Intrinsics.e(tab != null ? tab.getId() : null, in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID)) {
            in.swiggy.android.analytics.impl.a aVar2 = nVar4.f63568f;
            if (aVar2 == null) {
                Intrinsics.l("mSwiggyEventLogger");
                throw null;
            }
            nVar = nVar4;
            aVar2.o(str, z, string2, "Resto", list, null, null);
        } else {
            nVar = nVar4;
            Tab tab2 = nVar.v;
            if (Intrinsics.e(tab2 != null ? tab2.getId() : null, in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID)) {
                in.swiggy.android.analytics.impl.a aVar3 = nVar.f63568f;
                if (aVar3 == null) {
                    Intrinsics.l("mSwiggyEventLogger");
                    throw null;
                }
                aVar3.o(str, z, string2, "Dish", null, list2, list3);
            }
        }
        ObservableArrayList observableArrayList = nVar.G;
        observableArrayList.clear();
        observableArrayList.addAll(arrayList);
        ObservableBoolean observableBoolean = nVar.M;
        if (z3) {
            nVar.j(true);
            if (m.f63563a[searchEntryPoint.ordinal()] == 1) {
                observableBoolean.f(!nVar.g());
            }
        } else {
            nVar.j(z7);
            observableBoolean.f(z7);
        }
        if (z2) {
            if (!nVar.f()) {
                in.swiggy.android.listingkit.f fVar = nVar.O;
                if (fVar == null) {
                    Intrinsics.l("analyticsImpressionHandler");
                    throw null;
                }
                nVar.R.f(fVar);
            }
            ObservableBoolean observableBoolean2 = nVar.Q;
            observableBoolean2.f(true);
            observableBoolean2.b();
        }
        if (Intrinsics.e(nVar.S, in.swiggy.android.searchkit.i.b)) {
            if (z2) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                RequestContextMetadata contextMetadata4 = dVar.getContextMetadata();
                String requestId4 = contextMetadata4 != null ? contextMetadata4.getRequestId() : null;
                String widgetId2 = dVar.getWidgetId();
                aVar4.getClass();
                HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId4, widgetId2);
                String strB0 = CollectionsKt.b0(cVarB.e(), "~", null, null, new in.swiggy.android.referral.c(11), 30);
                String str5 = nVar.U;
                Tab tab3 = nVar.v;
                if (tab3 != null && (id2 = tab3.getId()) != null) {
                    str4 = id2;
                }
                str5.getClass();
                try {
                    JSONObject jSONObject = new JSONObject(str5);
                    jSONObject.put("asTab", str4);
                    String string3 = JSONObjectInstrumentation.toString(jSONObject);
                    string3.getClass();
                    str5 = string3;
                } catch (JSONException e2) {
                    w.l("SearchUtils", e2);
                }
                nVar.b().a(nVar.b().s("presearch", "as-tab-impression", strB0, 9999, str5, mapC));
            }
        } else if (!nVar.f() && Intrinsics.e(nVar.S, in.swiggy.android.searchkit.k.b)) {
            String str6 = nVar.T;
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata5 = dVar.getContextMetadata();
            String requestId5 = contextMetadata5 != null ? contextMetadata5.getRequestId() : null;
            String widgetId3 = dVar.getWidgetId();
            aVar5.getClass();
            in.swiggy.android.analytics.gtm.c cVarS = nVar.b().s("explore", "search-tab-impression", str, 9999, str6, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId5, widgetId3));
            nVar.b().a(cVarS);
            if (((Boolean) nVar.f63567e.invoke()).booleanValue()) {
                in.swiggy.android.analytics.interfaces.a aVarB = nVar.b();
                cVarS.getClass();
                Tab tab4 = nVar.v;
                HighPriorityMetaData highPriorityMetaData = (HighPriorityMetaData) nVar.s.get(tab4 != null ? tab4.getId() : null);
                nVar.V.getClass();
                aVarB.r(v.n(cVarS, highPriorityMetaData, null));
            }
        }
        int size = arrayList.size();
        in.swiggy.android.searchkit.l lVar = nVar.S;
        in.swiggy.android.searchkit.tabs.a aVar6 = nVar.f63566d;
        if (aVar6.j(lVar)) {
            aVar6.a();
            if (searchEntryPoint == SearchEntryPoint.INSTAMART) {
                aVar6.e(true, z7);
                aVar6.c(size);
            } else {
                aVar6.e(z7, z7);
                in.swiggy.android.commons.utils.p.h(100L, new h0(nVar, size, 15));
            }
        }
    }

    public final void i() {
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.q;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
        }
        this.q = null;
    }

    public final void j(boolean z) {
        this.H.f(z);
        boolean z2 = false;
        this.J.f(z && !g());
        if (z && g()) {
            z2 = true;
        }
        this.K.f(z2);
    }

    public final void k(Tab tab, k kVar) {
        String str;
        tab.getClass();
        kVar.getClass();
        Tab tab2 = this.v;
        k kVar2 = this.F;
        if (Intrinsics.e(tab2 != null ? tab2.getId() : null, tab.getId())) {
            return;
        }
        l(tab, kVar);
        kVar.b(true);
        if (kVar2 != null) {
            kVar2.b(false);
        }
        if (tab2 != null) {
            this.f63564a.invoke(tab2, tab);
        }
        Map map = kVar.f63555g;
        String id = tab2 != null ? tab2.getId() : null;
        if (!Intrinsics.e(this.S, in.swiggy.android.searchkit.i.b)) {
            if (!f() && Intrinsics.e(this.S, in.swiggy.android.searchkit.k.b)) {
                b().d(b().s("explore", "search-tab-click", tab.getId(), 9999, this.T, map));
                return;
            }
            return;
        }
        String str2 = this.U;
        if (id == null) {
            id = "";
        }
        str2.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            jSONObject.put("asTab", id);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str = string;
        } catch (JSONException e2) {
            w.l("SearchUtils", e2);
            str = str2;
        }
        b().d(b().s("presearch", "as-tab-click", tab.getId(), 9999, str, map));
    }

    public final void l(Tab tab, k kVar) {
        in.swiggy.android.tejas.feature.listing.navigation.model.c cVarB;
        List listE;
        this.v = tab;
        tab.getId().getClass();
        this.F = kVar;
        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar = this.E;
        if (dVar == null || (cVarB = dVar.b()) == null || (listE = cVarB.e()) == null) {
            return;
        }
        int i2 = 0;
        for (Object obj : listE) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            if (Intrinsics.e(((TabEntity) obj).getData().getId(), tab.getId())) {
                this.w = Integer.valueOf(i2);
            }
            i2 = i3;
        }
    }

    public final void m(float f2) {
        for (in.swiggy.android.mvvm.base.a aVar : this.G) {
            if (aVar instanceof g) {
                g gVar = (g) aVar;
                float fC = r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                float fI = gVar.i() * fC;
                gVar.g().f((int) fI);
                gVar.f().f((int) (gVar.h() * fC));
                ObservableField observableField = gVar.N;
                d dVar = (d) observableField.b;
                if (dVar != null) {
                    observableField.f(new d(dVar.f63534a, (int) (fI * 0.32f), dVar.f63535c, dVar.f63536d));
                }
            }
        }
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final void v1() {
        ObservableBoolean observableBoolean;
        try {
            this.B.f(false);
            k kVar = this.F;
            g gVar = kVar instanceof g ? (g) kVar : null;
            if (gVar != null && (observableBoolean = gVar.L) != null) {
                observableBoolean.f(true);
            }
            ObservableBoolean observableBoolean2 = this.A;
            if (f()) {
                observableBoolean2.f(false);
                observableBoolean2.f(true);
            }
        } catch (Exception unused) {
        }
    }
}
