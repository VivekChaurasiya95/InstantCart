package in.swiggy.android.searchresults.categories;

import androidx.databinding.ObservableArrayList;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.searchcommons.f;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f63960a;
    public final SearchEntryPoint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f63961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2 f63962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f63963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.b f63964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f f63965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.feature.search.modular.provider.a f63966h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AnalyticsData f63967i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableArrayList f63968j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f63969k;

    public a(List list, SearchEntryPoint searchEntryPoint, Function0 function0, Function2 function2) {
        list.getClass();
        searchEntryPoint.getClass();
        this.f63960a = list;
        this.b = searchEntryPoint;
        this.f63961c = function0;
        this.f63962d = function2;
        this.f63968j = new ObservableArrayList();
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata = ((in.swiggy.android.tejas.feature.listing.navigation.model.b) list.get(0)).getContextMetadata();
        this.f63969k = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(aVar, contextMetadata != null ? contextMetadata.getRequestId() : null, null, 2);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        Object next;
        Object next2;
        String context;
        String context2;
        String context3;
        List<in.swiggy.android.tejas.feature.listing.navigation.model.b> list = this.f63960a;
        List list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((in.swiggy.android.tejas.feature.listing.navigation.model.b) it.next()).a());
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((in.swiggy.android.tejas.feature.listing.navigation.model.a) next).e());
        in.swiggy.android.tejas.feature.listing.navigation.model.a aVar = (in.swiggy.android.tejas.feature.listing.navigation.model.a) next;
        Iterator it3 = list2.iterator();
        int i2 = 0;
        while (true) {
            boolean zHasNext = it3.hasNext();
            SearchEntryPoint searchEntryPoint = this.b;
            if (!zHasNext) {
                Iterator it4 = list2.iterator();
                do {
                    if (!it4.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it4.next();
                } while (!((in.swiggy.android.tejas.feature.listing.navigation.model.b) next2).a().e());
                in.swiggy.android.tejas.feature.listing.navigation.model.b bVar = (in.swiggy.android.tejas.feature.listing.navigation.model.b) next2;
                AnalyticsData analyticsData = bVar != null ? bVar.getAnalyticsData() : null;
                this.f63967i = analyticsData;
                if (analyticsData == null || (context2 = analyticsData.getContext()) == null || StringsKt.K(context2, "categoryPage", false)) {
                    AnalyticsData analyticsData2 = this.f63967i;
                    context = analyticsData2 != null ? analyticsData2.getContext() : null;
                } else {
                    AnalyticsData analyticsData3 = this.f63967i;
                    context = (analyticsData3 == null || (context3 = analyticsData3.getContext()) == null) ? "{}" : context3;
                    String strO = o6.o(searchEntryPoint.name());
                    try {
                        JSONObject jSONObject = new JSONObject(context);
                        jSONObject.remove("categoryPage");
                        jSONObject.put("categoryPage", strO);
                        String string = JSONObjectInstrumentation.toString(jSONObject);
                        string.getClass();
                        context = string;
                    } catch (JSONException e2) {
                        w.l("SearchUtils", e2);
                    }
                }
                if (this.f63966h == null) {
                    Intrinsics.l("modularSearchDataProvider");
                    throw null;
                }
                String strG = in.swiggy.android.searchutils.c.g(null, context);
                String str = "{}";
                for (in.swiggy.android.tejas.feature.listing.navigation.model.b bVar2 : list) {
                    String strG2 = bVar2.a().g();
                    String strC = bVar2.a().c();
                    strG2.getClass();
                    strC.getClass();
                    try {
                        JSONObject jSONObject2 = new JSONObject(str);
                        jSONObject2.put(strG2, strC);
                        String string2 = JSONObjectInstrumentation.toString(jSONObject2);
                        string2.getClass();
                        str = string2;
                    } catch (JSONException e3) {
                        w.l("SearchUtils", e3);
                    }
                }
                in.swiggy.android.analytics.interfaces.a aVar2 = this.f63963e;
                if (aVar2 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                f fVar = this.f63965g;
                if (fVar == null) {
                    Intrinsics.l("screenNameProvider");
                    throw null;
                }
                in.swiggy.android.analytics.gtm.c cVarS = aVar2.s(fVar.j(), "impression-category-selector-pop-up", str, 9999, strG, this.f63969k);
                in.swiggy.android.analytics.interfaces.a aVar3 = this.f63963e;
                if (aVar3 != null) {
                    aVar3.a(cVarS);
                    return;
                } else {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
            }
            Object next3 = it3.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            d dVar = new d((in.swiggy.android.tejas.feature.listing.navigation.model.b) next3, searchEntryPoint, i2 == list.size() - 1, new in.swiggy.android.orderdetails.viewmodel.account.c(13, aVar, this));
            dagger.b bVar3 = this.f63964f;
            if (bVar3 == null) {
                Intrinsics.l("searchCategoryItemViewModelMembersInjector");
                throw null;
            }
            bVar3.injectMembers(dVar);
            dVar.init();
            this.f63968j.add(dVar);
            i2 = i3;
        }
    }
}
