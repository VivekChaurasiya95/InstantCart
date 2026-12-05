package in.swiggy.android.widget.rig.compose.factory;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g0 f77503h = new g0(null, null, null, null, null, new in.swiggy.android.widget.restaurant.commons.i(4), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.a f77504a;
    public final n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f77505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonapp.search.compose.result.c0 f77506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f77507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f77508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f77509g;

    public g0(Map map, Map map2, in.swiggy.android.analytics.attribution.b bVar, in.swiggy.android.commonapp.search.compose.result.o oVar, n nVar, Function0 function0, in.swiggy.android.commonapp.search.compose.result.c0 c0Var) {
        Map mapUnmodifiableMap;
        Map mapUnmodifiableMap2;
        this.f77504a = oVar;
        this.b = nVar;
        this.f77505c = function0;
        this.f77506d = c0Var;
        in.swiggy.android.analytics.attribution.b bVarA = null;
        Map mapUnmodifiableMap3 = null;
        in.swiggy.android.analytics.attribution.a aVar = null;
        if (map != null) {
            mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
            mapUnmodifiableMap.getClass();
        } else {
            mapUnmodifiableMap = null;
        }
        this.f77507e = mapUnmodifiableMap;
        if (map2 != null) {
            mapUnmodifiableMap2 = Collections.unmodifiableMap(new LinkedHashMap(map2));
            mapUnmodifiableMap2.getClass();
        } else {
            mapUnmodifiableMap2 = null;
        }
        this.f77508f = mapUnmodifiableMap2;
        if (bVar != null) {
            in.swiggy.android.analytics.attribution.a additionalEventDetails = bVar.getAdditionalEventDetails();
            if (additionalEventDetails != null) {
                Boolean filter = additionalEventDetails.getFilter();
                String sort = additionalEventDetails.getSort();
                Integer vPos = additionalEventDetails.getVPos();
                Integer hPos = additionalEventDetails.getHPos();
                String adType = additionalEventDetails.getAdType();
                String extras = additionalEventDetails.getExtras();
                String extraContext = additionalEventDetails.getExtraContext();
                String parentSrw = additionalEventDetails.getParentSrw();
                String extras2 = additionalEventDetails.getExtras2();
                String widgetId = additionalEventDetails.getWidgetId();
                String requestId = additionalEventDetails.getRequestId();
                String adsCid = additionalEventDetails.getAdsCid();
                String subSection = additionalEventDetails.getSubSection();
                Map widgetAttributes = additionalEventDetails.getWidgetAttributes();
                if (widgetAttributes != null) {
                    mapUnmodifiableMap3 = Collections.unmodifiableMap(new LinkedHashMap(widgetAttributes));
                    mapUnmodifiableMap3.getClass();
                }
                aVar = new in.swiggy.android.analytics.attribution.a(filter, sort, vPos, hPos, adType, extras, extraContext, parentSrw, extras2, widgetId, requestId, adsCid, subSection, mapUnmodifiableMap3);
            }
            bVarA = in.swiggy.android.analytics.attribution.b.a(bVar, aVar, 47);
        }
        this.f77509g = bVarA;
    }
}
