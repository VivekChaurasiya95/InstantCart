package in.swiggy.android.widget.instamart.item.grid.viewModel.reels.analytics;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.analytics.gtm.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.k;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74287a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f74288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.b f74289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f74290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.grid.viewModel.reels.a f74291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f74292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f74293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f74294i;

    public b(in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.widget.instamart.item.grid.viewModel.reels.a aVar2) {
        aVar.getClass();
        str.getClass();
        bVar.getClass();
        this.f74287a = aVar;
        this.b = str;
        this.f74288c = map;
        this.f74289d = bVar;
        this.f74290e = function0;
        this.f74291f = aVar2;
    }

    public final void a(long j2, String str) {
        JSONObject jSONObject;
        in.swiggy.android.widget.instamart.item.kit.b bVar = this.f74289d;
        try {
            k kVar = Result.b;
            AnalyticsData analyticsDataB = this.f74291f.b.f74298a.b();
            if (analyticsDataB == null) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("bl", "IM");
            Map<String, String> extraData = analyticsDataB.getExtraData();
            if (extraData != null) {
                linkedHashMap.putAll(extraData);
            }
            try {
                String context = analyticsDataB.getContext();
                jSONObject = context != null ? new JSONObject(context) : new JSONObject();
            } catch (Exception unused) {
                jSONObject = new JSONObject();
            }
            JSONObject jSONObject2 = jSONObject;
            if (j2 > 0) {
                jSONObject2.put("total_duration", String.valueOf(j2));
            }
            Map map = this.f74288c;
            BusinessLine businessLine = BusinessLine.Instamart;
            int i2 = bVar.f74366c;
            int i3 = bVar.b;
            int i4 = bVar.f74365a;
            GridItemOrdering gridItemOrdering = bVar.f74368e;
            Function0 function0 = this.f74290e;
            businessLine.getClass();
            gridItemOrdering.getClass();
            in.swiggy.android.dovoucher.di.a.C(linkedHashMap, map, businessLine, i2, i3, i4, gridItemOrdering, function0);
            this.f74287a.a(this.f74287a.i(this.b, str, analyticsDataB.getValue(), String.valueOf(bVar.f74366c), JSONObjectInstrumentation.toString(jSONObject2), linkedHashMap));
        } catch (Throwable th) {
            k kVar2 = Result.b;
            new Result.Failure(th);
        }
        k kVar3 = Result.b;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0054 A[PHI: r4
  0x0054: PHI (r4v4 java.lang.String) = (r4v3 java.lang.String), (r4v6 java.lang.String) binds: [B:19:0x005a, B:15:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    public final LinkedHashMap b(EventType eventType) {
        String impressionObjectName;
        AnalyticsData analyticsDataB = this.f74291f.b.f74298a.b();
        if (analyticsDataB == null) {
            return null;
        }
        LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t("bl", "IM");
        Map<String, String> extraData = analyticsDataB.getExtraData();
        if (extraData != null) {
            linkedHashMapT.putAll(extraData);
        }
        BusinessLine businessLine = BusinessLine.Instamart;
        in.swiggy.android.widget.instamart.item.kit.b bVar = this.f74289d;
        int i2 = bVar.f74366c;
        int i3 = bVar.b;
        int i4 = bVar.f74365a;
        GridItemOrdering gridItemOrdering = bVar.f74368e;
        businessLine.getClass();
        gridItemOrdering.getClass();
        in.swiggy.android.dovoucher.di.a.C(linkedHashMapT, this.f74288c, businessLine, i2, i3, i4, gridItemOrdering, this.f74290e);
        int[] iArr = a.f74286a;
        int i5 = iArr[eventType.ordinal()];
        String objName = "-";
        if (i5 == 1) {
            impressionObjectName = analyticsDataB.getImpressionObjectName();
            if (impressionObjectName != null) {
                objName = impressionObjectName;
            }
        } else if (i5 != 2) {
            objName = eventType.getObjName();
        } else {
            impressionObjectName = analyticsDataB.getClickObjectName();
            if (impressionObjectName != null) {
                objName = impressionObjectName;
            }
        }
        c cVarI = this.f74287a.i(this.b, objName, analyticsDataB.getValue(), String.valueOf(bVar.f74366c), analyticsDataB.getContext(), linkedHashMapT);
        int i6 = iArr[eventType.ordinal()];
        in.swiggy.android.analytics.interfaces.a aVar = this.f74287a;
        if (i6 == 1) {
            aVar.a(cVarI);
            return linkedHashMapT;
        }
        aVar.d(cVarI);
        return linkedHashMapT;
    }
}
