package in.swiggy.android.widget.instamart.item.grid.viewModel;

import com.swiggy.im.v1.ItemCollectionCard;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCategoryCollectionItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends in.swiggy.android.widget.commons.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GridCategoryCollectionItem f74227a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.grid.dish.first.compose.e0 f74228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f74230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f74231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.b f74232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f74233h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ItemCollectionCard.ViewType f74234i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.dependencies.a f74235j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j0 f74236k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f74237l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f74238m;
    public final Lazy n;

    public k(GridCategoryCollectionItem gridCategoryCollectionItem, String str, in.swiggy.android.widget.grid.dish.first.compose.e0 e0Var, in.swiggy.android.analytics.interfaces.a aVar, String str2, Map map, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, ItemCollectionCard.ViewType viewType, in.swiggy.android.widget.instamart.item.dependencies.a aVar2) {
        gridCategoryCollectionItem.getClass();
        str.getClass();
        aVar.getClass();
        str2.getClass();
        viewType.getClass();
        this.f74227a = gridCategoryCollectionItem;
        this.b = str;
        this.f74228c = e0Var;
        this.f74229d = aVar;
        this.f74230e = str2;
        this.f74231f = map;
        this.f74232g = bVar;
        this.f74233h = function0;
        this.f74234i = viewType;
        this.f74235j = aVar2;
        this.f74236k = new j0();
        this.f74237l = LazyKt.lazy(new i(this, 1));
        this.f74238m = LazyKt.lazy(new i(this, 2));
        this.n = LazyKt.lazy(new i(this, 3));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x007c A[PHI: r4
  0x007c: PHI (r4v4 java.lang.String) = (r4v3 java.lang.String), (r4v6 java.lang.String) binds: [B:18:0x0082, B:14:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    public final LinkedHashMap F0(EventType eventType) {
        String impressionObjectName;
        GridCategoryCollectionItem gridCategoryCollectionItem = this.f74227a;
        AnalyticsData analytics = gridCategoryCollectionItem.getAnalytics();
        if (analytics == null) {
            analytics = new AnalyticsData("store-menu-instamart", null, null, "impression-banner", "click-banner", null, null, kotlin.collections.p0.g(new Pair("collectionId", gridCategoryCollectionItem.getId()), new Pair("widgetId", this.b)), 102, null);
        }
        LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t("bl", "IM");
        Map<String, String> extraData = analytics.getExtraData();
        if (extraData != null) {
            linkedHashMapT.putAll(extraData);
        }
        BusinessLine businessLine = BusinessLine.Instamart;
        in.swiggy.android.widget.instamart.item.kit.b bVar = this.f74232g;
        int i2 = bVar.f74366c;
        int i3 = bVar.b;
        int i4 = bVar.f74365a;
        GridItemOrdering gridItemOrdering = bVar.f74368e;
        businessLine.getClass();
        gridItemOrdering.getClass();
        in.swiggy.android.dovoucher.di.a.C(linkedHashMapT, this.f74231f, businessLine, i2, i3, i4, gridItemOrdering, this.f74233h);
        int[] iArr = j.f74224a;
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
        String strValueOf = String.valueOf(bVar.f74366c);
        in.swiggy.android.analytics.gtm.c cVarI = this.f74229d.i(this.f74230e, objName, analytics.getValue(), strValueOf, analytics.getContext(), linkedHashMapT);
        int i6 = iArr[eventType.ordinal()];
        in.swiggy.android.analytics.interfaces.a aVar = this.f74229d;
        if (i6 == 1) {
            aVar.a(cVarI);
            return linkedHashMapT;
        }
        aVar.d(cVarI);
        return linkedHashMapT;
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        F0(EventType.IMPRESSION);
    }
}
