package in.swiggy.android.tejas.im.oos.data;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/im/oos/data/a;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "f", "()Ljava/lang/String;", "actionText", "a", "backgroundImage", "c", "Lin/swiggy/android/tejas/commons/instamart/grid/models/a;", FirebaseAnalytics.Param.ITEMS, "Lin/swiggy/android/tejas/commons/instamart/grid/models/a;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/commons/instamart/grid/models/a;", "", "noOfItems", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "b", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "Lin/swiggy/android/instamart_base/items/ItemWidgetType;", "viewType", "Lin/swiggy/android/instamart_base/items/ItemWidgetType;", "g", "()Lin/swiggy/android/instamart_base/items/ItemWidgetType;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("actionText")
    private final String actionText;

    @SerializedName("analytics")
    private final AnalyticsData analytics;

    @SerializedName("backgroundImage")
    private final String backgroundImage;

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    private final in.swiggy.android.tejas.commons.instamart.grid.models.a items;

    @SerializedName("scrollableItemCount")
    private final Integer noOfItems;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("viewType")
    private final ItemWidgetType viewType;

    public a(String str, String str2, String str3, in.swiggy.android.tejas.commons.instamart.grid.models.a aVar, Integer num, AnalyticsData analyticsData, ItemWidgetType itemWidgetType) {
        this.title = str;
        this.actionText = str2;
        this.backgroundImage = str3;
        this.items = aVar;
        this.noOfItems = num;
        this.analytics = analyticsData;
        this.viewType = itemWidgetType;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getActionText() {
        return this.actionText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBackgroundImage() {
        return this.backgroundImage;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final in.swiggy.android.tejas.commons.instamart.grid.models.a getItems() {
        return this.items;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Integer getNoOfItems() {
        return this.noOfItems;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.actionText, aVar.actionText) && Intrinsics.e(this.backgroundImage, aVar.backgroundImage) && Intrinsics.e(this.items, aVar.items) && Intrinsics.e(this.noOfItems, aVar.noOfItems) && Intrinsics.e(this.analytics, aVar.analytics) && this.viewType == aVar.viewType;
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
        String str2 = this.actionText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundImage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = this.items;
        int iHashCode4 = (iHashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        Integer num = this.noOfItems;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode6 = (iHashCode5 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        ItemWidgetType itemWidgetType = this.viewType;
        return iHashCode6 + (itemWidgetType != null ? itemWidgetType.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.actionText;
        String str3 = this.backgroundImage;
        in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = this.items;
        Integer num = this.noOfItems;
        AnalyticsData analyticsData = this.analytics;
        ItemWidgetType itemWidgetType = this.viewType;
        StringBuilder sbW = w.w("OutOfStock(title=", str, ", actionText=", str2, ", backgroundImage=");
        sbW.append(str3);
        sbW.append(", items=");
        sbW.append(aVar);
        sbW.append(", noOfItems=");
        sbW.append(num);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(", viewType=");
        sbW.append(itemWidgetType);
        sbW.append(")");
        return sbW.toString();
    }

    public a() {
        this(null, null, null, null, null, null, null);
    }
}
