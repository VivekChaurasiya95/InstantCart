package in.swiggy.android.commonapp.search.compose.result;

import android.graphics.Color;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class q0 implements in.swiggy.android.compose.search.result.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.filters.b f31684a;
    public final FilterUiType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f31685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.veg.b f31686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f31687e;

    public q0(in.swiggy.android.commonapp.search.compose.result.filters.b bVar, FilterUiType filterUiType, boolean z, in.swiggy.android.commonapp.search.compose.result.veg.b bVar2, Function1 function1) {
        bVar.getClass();
        bVar2.getClass();
        this.f31684a = bVar;
        this.b = filterUiType;
        this.f31685c = z;
        this.f31686d = bVar2;
        this.f31687e = function1;
    }

    public static in.swiggy.android.tejas.feature.listing.facets.model.b a(in.swiggy.android.tejas.feature.listing.facets.model.b bVar, String str) {
        RequestContextMetadata requestContextMetadata;
        AnalyticsData analyticsDataCopyWithExtraParams;
        Object obj;
        String strI;
        String requestId;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA = bVar.a();
        List listD = bVar.a().d();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(listD, 10));
        Iterator it = listD.iterator();
        while (true) {
            requestContextMetadata = null;
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            in.swiggy.android.tejas.feature.listing.facets.model.e eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) it.next();
            List<in.swiggy.android.tejas.feature.listing.facets.model.d> listE = eVar.e();
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(listE, 10));
            for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar : listE) {
                in.swiggy.android.tejas.feature.listing.facets.model.d dVar2 = new in.swiggy.android.tejas.feature.listing.facets.model.d(dVar.a(), dVar.getAnalyticsData(), dVar.getWidgetId());
                dVar2.setContextMetadata(dVar.getContextMetadata());
                arrayList2.add(dVar2);
            }
            arrayList.add(in.swiggy.android.tejas.feature.listing.facets.model.e.a(eVar, arrayList2, null, 4194301));
        }
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = new in.swiggy.android.tejas.feature.listing.facets.model.b(in.swiggy.android.tejas.feature.listing.facets.model.a.a(aVarA, arrayList, null, null, 262142), bVar.getWidgetId());
        AnalyticsData analyticsData = bVar.getAnalyticsData();
        if (analyticsData != null) {
            RequestContextMetadata contextMetadata = bVar.getContextMetadata();
            if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                requestId = "null";
            }
            analyticsDataCopyWithExtraParams = analyticsData.copyWithExtraParams(kotlin.collections.p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, bVar.getWidgetId()), new Pair("veg_mode_state", ((VegModeSelectType) in.swiggy.android.vegmode.e.b.f87960a.getValue()).name())));
        } else {
            analyticsDataCopyWithExtraParams = null;
        }
        bVar2.setAnalyticsData(analyticsDataCopyWithExtraParams);
        RequestContextMetadata contextMetadata2 = bVar.getContextMetadata();
        if (contextMetadata2 != null) {
            String requestId2 = contextMetadata2.getRequestId();
            String requestSource = contextMetadata2.getRequestSource();
            LinkedHashMap linkedHashMapS = kotlin.collections.p0.s(contextMetadata2.getMetaData());
            LinkedHashMap linkedHashMapS2 = kotlin.collections.p0.s(contextMetadata2.getHighPriorityMetaData().getContext());
            LinkedHashMap linkedHashMapS3 = kotlin.collections.p0.s(contextMetadata2.getHighPriorityMetaData().getExtraParams());
            List listL = bVar.a().l();
            if (listL != null) {
                for (Object obj2 : listL) {
                    if (((in.swiggy.android.tejas.feature.listing.facets.model.n) obj2).h()) {
                        obj = obj2;
                        break;
                    }
                }
                in.swiggy.android.tejas.feature.listing.facets.model.n nVar = (in.swiggy.android.tejas.feature.listing.facets.model.n) obj;
                if (nVar != null && (strI = nVar.i()) != null) {
                }
            }
            linkedHashMapS3.put("facet_enabled", str);
            requestContextMetadata = new RequestContextMetadata(requestId2, requestSource, linkedHashMapS, new HighPriorityMetaData(linkedHashMapS2, linkedHashMapS3));
        }
        bVar2.setContextMetadata(requestContextMetadata);
        return bVar2;
    }

    public static TextColor b(Tab tab, boolean z) {
        try {
            Color.parseColor(tab.getSelectedTextColor());
            return z ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        } catch (Exception unused) {
            return in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(z ? tab.getSelectedTextColor() : tab.getUnselectedTextColor(), "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        }
    }
}
