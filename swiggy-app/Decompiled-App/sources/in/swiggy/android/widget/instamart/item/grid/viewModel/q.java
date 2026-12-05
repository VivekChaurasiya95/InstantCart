package in.swiggy.android.widget.instamart.item.grid.viewModel;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeMediaCardItem;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeMetaInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q extends in.swiggy.android.widget.commons.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CompositeMediaCardItem f74269a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f74270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f74272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CornerRadius f74273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f74274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.b f74275h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f74276i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.dependencies.a f74277j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f74278k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f74279l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f74280m;

    public q(CompositeMediaCardItem compositeMediaCardItem, String str, Function1 function1, in.swiggy.android.analytics.interfaces.a aVar, String str2, CornerRadius cornerRadius, Map map, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.widget.instamart.item.dependencies.a aVar2) {
        str.getClass();
        aVar.getClass();
        str2.getClass();
        this.f74269a = compositeMediaCardItem;
        this.b = str;
        this.f74270c = function1;
        this.f74271d = aVar;
        this.f74272e = str2;
        this.f74273f = cornerRadius;
        this.f74274g = map;
        this.f74275h = bVar;
        this.f74276i = function0;
        this.f74277j = aVar2;
        this.f74278k = new ObservableBoolean(false);
        this.f74279l = compositeMediaCardItem.getId();
        this.f74280m = LazyKt.lazy(new f(this, 1));
    }

    public final float F0(Float f2) {
        return com.google.android.play.core.appupdate.b.Q(f2.floatValue(), ((in.swiggy.android.commons.utils.contextservice.b) this.f74277j.b).f31949a);
    }

    public final void I0() {
        LinkedHashMap linkedHashMapK0 = K0(EventType.CLICK);
        if (this.f74278k.b || this.f74269a.getToggledState() == null) {
            BusinessLine businessLine = BusinessLine.Instamart;
            Function0 function0 = this.f74276i;
            ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
            businessLine.getClass();
            HashMap map = new HashMap();
            map.putAll(linkedHashMapK0);
            String str = this.f74272e;
            if (str != null) {
                map.put("screenName", str);
            }
            ArrayList arrayList2 = new ArrayList();
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
            }
            in.swiggy.android.dagger.n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map);
            map.remove("storeId");
            arrayList2.add(map);
            this.f74270c.invoke(arrayList2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x007f A[PHI: r4
  0x007f: PHI (r4v4 java.lang.String) = (r4v3 java.lang.String), (r4v7 java.lang.String) binds: [B:18:0x0085, B:14:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    public final LinkedHashMap K0(EventType eventType) {
        String impressionObjectName;
        eventType.getClass();
        CompositeMediaCardItem compositeMediaCardItem = this.f74269a;
        AnalyticsData analytics = compositeMediaCardItem.getAnalytics();
        if (analytics == null) {
            analytics = new AnalyticsData(this.f74272e, null, null, "impression-notifyme-sale-banner", "click-notifyme-sale-banner", null, null, kotlin.collections.p0.g(new Pair("itemId", compositeMediaCardItem.getId()), new Pair("widgetId", this.b)), 102, null);
        }
        LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t("bl", "IM");
        Map<String, String> extraData = analytics.getExtraData();
        if (extraData != null) {
            linkedHashMapT.putAll(extraData);
        }
        BusinessLine businessLine = BusinessLine.Instamart;
        in.swiggy.android.widget.instamart.item.kit.b bVar = this.f74275h;
        int i2 = bVar.f74366c;
        int i3 = bVar.f74365a;
        int i4 = bVar.b;
        GridItemOrdering gridItemOrdering = bVar.f74368e;
        businessLine.getClass();
        gridItemOrdering.getClass();
        in.swiggy.android.dovoucher.di.a.C(linkedHashMapT, this.f74274g, businessLine, i2, i3, i4, gridItemOrdering, this.f74276i);
        int[] iArr = p.f74254a;
        int i5 = iArr[eventType.ordinal()];
        String objName = "-";
        if (i5 == 1) {
            impressionObjectName = analytics.getImpressionObjectName();
            if (impressionObjectName != null) {
                objName = impressionObjectName;
            }
        } else if (i5 != 2) {
            objName = eventType.getObjName();
        } else {
            impressionObjectName = analytics.getClickObjectName();
            if (impressionObjectName != null) {
                objName = impressionObjectName;
            }
        }
        in.swiggy.android.analytics.gtm.c cVarI = this.f74271d.i(this.f74272e, objName, analytics.getValue(), linkedHashMapT.containsKey("vposw") ? (String) linkedHashMapT.get("vposw") : String.valueOf(bVar.f74366c), analytics.getContext(), linkedHashMapT);
        int i6 = iArr[eventType.ordinal()];
        in.swiggy.android.analytics.interfaces.a aVar = this.f74271d;
        if (i6 == 1) {
            aVar.a(cVarI);
            return linkedHashMapT;
        }
        aVar.d(cVarI);
        return linkedHashMapT;
    }

    public final void M0() {
        String campaignId;
        String campaignId2;
        in.swiggy.android.analytics.impl.a aVar = this.f74277j.n;
        CompositeMediaCardItem compositeMediaCardItem = this.f74269a;
        CompositeMetaInfo metaInfo = compositeMediaCardItem.getMetaInfo();
        String str = "";
        if (metaInfo == null || (campaignId = metaInfo.getCampaignId()) == null) {
            campaignId = "";
        }
        aVar.getClass();
        try {
            ((in.swiggy.android.analytics.thirdparty.a) aVar.b()).getClass();
            ((in.swiggy.android.analytics.thirdparty.a) aVar.b()).q(campaignId);
        } catch (Throwable th) {
            in.swiggy.android.analytics.impl.a.i(th);
        }
        CompositeMetaInfo metaInfo2 = compositeMediaCardItem.getMetaInfo();
        if (metaInfo2 != null && (campaignId2 = metaInfo2.getCampaignId()) != null) {
            str = campaignId2;
        }
        if (str.length() > 0) {
            kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
            kotlinx.coroutines.n.w(kotlinx.coroutines.n.a(kotlinx.coroutines.scheduling.d.f88225a), null, null, new CompositeItemViewModel$updateUserPreferences$1(str, this, null), 3);
        }
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public void init() {
        super.init();
        K0(EventType.IMPRESSION);
    }
}
