package in.swiggy.android.tejas.im.inlinebanner.data;

import androidx.appcompat.widget.a1;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010 \u001a\u00020\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010%\u001a\u0004\u0018\u00010$8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010*\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010/\u001a\u0004\u0018\u00010.8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\"\u00103\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u0010\u0012\u001a\u0004\b4\u0010\u0014¨\u00065"}, d2 = {"Lin/swiggy/android/tejas/im/inlinebanner/data/a;", "", "", "collectionId", "Ljava/lang/String;", "getCollectionId", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "j", "logoId", "i", "backgroundImageId", "c", "adTag", "a", "", "Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;", FirebaseAnalytics.Param.ITEMS, "Ljava/util/List;", "g", "()Ljava/util/List;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "b", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "Lin/swiggy/android/instamart_base/items/ItemWidgetType;", "viewType", "Lin/swiggy/android/instamart_base/items/ItemWidgetType;", "k", "()Lin/swiggy/android/instamart_base/items/ItemWidgetType;", "Lin/swiggy/android/tejas/im/inlinebanner/data/InlineBannerWidgetType;", "widgetType", "Lin/swiggy/android/tejas/im/inlinebanner/data/InlineBannerWidgetType;", "l", "()Lin/swiggy/android/tejas/im/inlinebanner/data/InlineBannerWidgetType;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "layout", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "h", "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridLayout;", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "itemStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "f", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;", "header", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;", "headerItems", "e", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("adTag")
    private final String adTag;

    @SerializedName("analytics")
    private final AnalyticsData analyticsData;

    @SerializedName("creativeAssetId")
    private final String backgroundImageId;

    @SerializedName("collectionId")
    private final String collectionId;

    @SerializedName("header")
    private final GridHeaderData header;

    @SerializedName("headerItems")
    private final List<IMProductWithAnalytics> headerItems;

    @SerializedName("itemStyle")
    private final ItemStyle itemStyle;

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    private final List<IMProductWithAnalytics> items;

    @SerializedName("layout")
    private final GridLayout layout;

    @SerializedName("logoId")
    private final String logoId;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("viewType")
    @NotNull
    private final ItemWidgetType viewType;

    @SerializedName("widgetType")
    @NotNull
    private final InlineBannerWidgetType widgetType;

    public a(String str, String str2, String str3, String str4, String str5, ArrayList arrayList, AnalyticsData analyticsData, ItemWidgetType itemWidgetType, InlineBannerWidgetType inlineBannerWidgetType, GridLayout gridLayout, ItemStyle itemStyle, GridHeaderData gridHeaderData, ArrayList arrayList2) {
        itemWidgetType.getClass();
        inlineBannerWidgetType.getClass();
        this.collectionId = str;
        this.title = str2;
        this.logoId = str3;
        this.backgroundImageId = str4;
        this.adTag = str5;
        this.items = arrayList;
        this.analyticsData = analyticsData;
        this.viewType = itemWidgetType;
        this.widgetType = inlineBannerWidgetType;
        this.layout = gridLayout;
        this.itemStyle = itemStyle;
        this.header = gridHeaderData;
        this.headerItems = arrayList2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAdTag() {
        return this.adTag;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBackgroundImageId() {
        return this.backgroundImageId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final GridHeaderData getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getHeaderItems() {
        return this.headerItems;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.collectionId, aVar.collectionId) && Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.logoId, aVar.logoId) && Intrinsics.e(this.backgroundImageId, aVar.backgroundImageId) && Intrinsics.e(this.adTag, aVar.adTag) && Intrinsics.e(this.items, aVar.items) && Intrinsics.e(this.analyticsData, aVar.analyticsData) && this.viewType == aVar.viewType && this.widgetType == aVar.widgetType && Intrinsics.e(this.layout, aVar.layout) && Intrinsics.e(this.itemStyle, aVar.itemStyle) && Intrinsics.e(this.header, aVar.header) && Intrinsics.e(this.headerItems, aVar.headerItems);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final ItemStyle getItemStyle() {
        return this.itemStyle;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final List getItems() {
        return this.items;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final GridLayout getLayout() {
        return this.layout;
    }

    public final int hashCode() {
        String str = this.collectionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.logoId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.backgroundImageId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.adTag;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<IMProductWithAnalytics> list = this.items;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode7 = (this.widgetType.hashCode() + ((this.viewType.hashCode() + ((iHashCode6 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31)) * 31)) * 31;
        GridLayout gridLayout = this.layout;
        int iHashCode8 = (iHashCode7 + (gridLayout == null ? 0 : gridLayout.hashCode())) * 31;
        ItemStyle itemStyle = this.itemStyle;
        int iHashCode9 = (iHashCode8 + (itemStyle == null ? 0 : itemStyle.hashCode())) * 31;
        GridHeaderData gridHeaderData = this.header;
        int iHashCode10 = (iHashCode9 + (gridHeaderData == null ? 0 : gridHeaderData.hashCode())) * 31;
        List<IMProductWithAnalytics> list2 = this.headerItems;
        return iHashCode10 + (list2 != null ? list2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getLogoId() {
        return this.logoId;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final ItemWidgetType getViewType() {
        return this.viewType;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final InlineBannerWidgetType getWidgetType() {
        return this.widgetType;
    }

    public final String toString() {
        String str = this.collectionId;
        String str2 = this.title;
        String str3 = this.logoId;
        String str4 = this.backgroundImageId;
        String str5 = this.adTag;
        List<IMProductWithAnalytics> list = this.items;
        AnalyticsData analyticsData = this.analyticsData;
        ItemWidgetType itemWidgetType = this.viewType;
        InlineBannerWidgetType inlineBannerWidgetType = this.widgetType;
        GridLayout gridLayout = this.layout;
        ItemStyle itemStyle = this.itemStyle;
        GridHeaderData gridHeaderData = this.header;
        List<IMProductWithAnalytics> list2 = this.headerItems;
        StringBuilder sbW = w.w("InlineBanner(collectionId=", str, ", title=", str2, ", logoId=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", backgroundImageId=", str4, ", adTag=");
        androidx.activity.a.A(sbW, str5, ", items=", list, ", analyticsData=");
        sbW.append(analyticsData);
        sbW.append(", viewType=");
        sbW.append(itemWidgetType);
        sbW.append(", widgetType=");
        sbW.append(inlineBannerWidgetType);
        sbW.append(", layout=");
        sbW.append(gridLayout);
        sbW.append(", itemStyle=");
        sbW.append(itemStyle);
        sbW.append(", header=");
        sbW.append(gridHeaderData);
        sbW.append(", headerItems=");
        return a1.m(sbW, list2, ")");
    }
}
