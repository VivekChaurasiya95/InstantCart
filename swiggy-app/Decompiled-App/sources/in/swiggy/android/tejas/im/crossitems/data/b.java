package in.swiggy.android.tejas.im.crossitems.data;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0004\u001a\u0004\b \u0010\u0006¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/im/crossitems/data/b;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "f", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "a", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "", "Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;", FirebaseAnalytics.Param.ITEMS, "Ljava/util/List;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/util/List;", "Lin/swiggy/android/tejas/im/crossitems/data/a;", g.CATEGORIES_XP_KEY, "b", "Lin/swiggy/android/instamart_base/items/ItemWidgetType;", "viewType", "Lin/swiggy/android/instamart_base/items/ItemWidgetType;", "g", "()Lin/swiggy/android/instamart_base/items/ItemWidgetType;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "layout", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "e", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "collectionId", "c", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("analytics")
    private final AnalyticsData analytics;

    @SerializedName(g.CATEGORIES_XP_KEY)
    private final List<a> categories;

    @SerializedName("collectionId")
    private final String collectionId;

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    private final List<IMProductWithAnalytics> items;

    @SerializedName("layout")
    private final GridLayout layout;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("itemType")
    @NotNull
    private final ItemWidgetType viewType;

    public b(String str, AnalyticsData analyticsData, ArrayList arrayList, ArrayList arrayList2, ItemWidgetType itemWidgetType, GridLayout gridLayout, String str2) {
        itemWidgetType.getClass();
        this.title = str;
        this.analytics = analyticsData;
        this.items = arrayList;
        this.categories = arrayList2;
        this.viewType = itemWidgetType;
        this.layout = gridLayout;
        this.collectionId = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getCategories() {
        return this.categories;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getItems() {
        return this.items;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final GridLayout getLayout() {
        return this.layout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.title, bVar.title) && Intrinsics.e(this.analytics, bVar.analytics) && Intrinsics.e(this.items, bVar.items) && Intrinsics.e(this.categories, bVar.categories) && this.viewType == bVar.viewType && Intrinsics.e(this.layout, bVar.layout) && Intrinsics.e(this.collectionId, bVar.collectionId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final ItemWidgetType getViewType() {
        return this.viewType;
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        List<IMProductWithAnalytics> list = this.items;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<a> list2 = this.categories;
        int iHashCode4 = (this.viewType.hashCode() + ((iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31)) * 31;
        GridLayout gridLayout = this.layout;
        int iHashCode5 = (iHashCode4 + (gridLayout == null ? 0 : gridLayout.hashCode())) * 31;
        String str2 = this.collectionId;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        AnalyticsData analyticsData = this.analytics;
        List<IMProductWithAnalytics> list = this.items;
        List<a> list2 = this.categories;
        ItemWidgetType itemWidgetType = this.viewType;
        GridLayout gridLayout = this.layout;
        String str2 = this.collectionId;
        StringBuilder sb = new StringBuilder("CrossSellItems(title=");
        sb.append(str);
        sb.append(", analytics=");
        sb.append(analyticsData);
        sb.append(", items=");
        com.google.android.gms.internal.ads.a.y(sb, list, ", categories=", list2, ", viewType=");
        sb.append(itemWidgetType);
        sb.append(", layout=");
        sb.append(gridLayout);
        sb.append(", collectionId=");
        return l.v(sb, str2, ")");
    }
}
