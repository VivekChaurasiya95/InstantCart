package in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model;

import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CategoryItemBorderStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.TextStyle;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jm\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00063"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/parentcategory/model/ParentCategoryItem;", "Ljava/io/Serializable;", EntityTileTextContainer.TITLE, "", "id", "imageId", "action", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "altText", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "borderStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/CategoryItemBorderStyle;", "textStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/TextStyle;", "itemStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/listing/grid/model/CategoryItemBorderStyle;Lin/swiggy/android/tejas/commons/listing/grid/model/TextStyle;Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;)V", "getTitle", "()Ljava/lang/String;", "getId", "getImageId", "getAction", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getAltText", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getBorderStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CategoryItemBorderStyle;", "getTextStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/TextStyle;", "getItemStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ParentCategoryItem implements Serializable {

    @NotNull
    private final CTA action;
    private final String altText;
    private final AnalyticsData analytics;
    private final CategoryItemBorderStyle borderStyle;

    @NotNull
    private final String id;

    @NotNull
    private final String imageId;
    private final ItemStyle itemStyle;
    private final TextStyle textStyle;

    @NotNull
    private final String title;

    public ParentCategoryItem(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull CTA cta, String str4, AnalyticsData analyticsData, CategoryItemBorderStyle categoryItemBorderStyle, TextStyle textStyle, ItemStyle itemStyle) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        cta.getClass();
        this.title = str;
        this.id = str2;
        this.imageId = str3;
        this.action = cta;
        this.altText = str4;
        this.analytics = analyticsData;
        this.borderStyle = categoryItemBorderStyle;
        this.textStyle = textStyle;
        this.itemStyle = itemStyle;
    }

    public static /* synthetic */ ParentCategoryItem copy$default(ParentCategoryItem parentCategoryItem, String str, String str2, String str3, CTA cta, String str4, AnalyticsData analyticsData, CategoryItemBorderStyle categoryItemBorderStyle, TextStyle textStyle, ItemStyle itemStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = parentCategoryItem.title;
        }
        if ((i2 & 2) != 0) {
            str2 = parentCategoryItem.id;
        }
        if ((i2 & 4) != 0) {
            str3 = parentCategoryItem.imageId;
        }
        if ((i2 & 8) != 0) {
            cta = parentCategoryItem.action;
        }
        if ((i2 & 16) != 0) {
            str4 = parentCategoryItem.altText;
        }
        if ((i2 & 32) != 0) {
            analyticsData = parentCategoryItem.analytics;
        }
        if ((i2 & 64) != 0) {
            categoryItemBorderStyle = parentCategoryItem.borderStyle;
        }
        if ((i2 & 128) != 0) {
            textStyle = parentCategoryItem.textStyle;
        }
        if ((i2 & 256) != 0) {
            itemStyle = parentCategoryItem.itemStyle;
        }
        TextStyle textStyle2 = textStyle;
        ItemStyle itemStyle2 = itemStyle;
        AnalyticsData analyticsData2 = analyticsData;
        CategoryItemBorderStyle categoryItemBorderStyle2 = categoryItemBorderStyle;
        String str5 = str4;
        String str6 = str3;
        return parentCategoryItem.copy(str, str2, str6, cta, str5, analyticsData2, categoryItemBorderStyle2, textStyle2, itemStyle2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CTA getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAltText() {
        return this.altText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CategoryItemBorderStyle getBorderStyle() {
        return this.borderStyle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TextStyle getTextStyle() {
        return this.textStyle;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final ItemStyle getItemStyle() {
        return this.itemStyle;
    }

    @NotNull
    public final ParentCategoryItem copy(@NotNull String title, @NotNull String id, @NotNull String imageId, @NotNull CTA action, String altText, AnalyticsData analytics, CategoryItemBorderStyle borderStyle, TextStyle textStyle, ItemStyle itemStyle) {
        title.getClass();
        id.getClass();
        imageId.getClass();
        action.getClass();
        return new ParentCategoryItem(title, id, imageId, action, altText, analytics, borderStyle, textStyle, itemStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParentCategoryItem)) {
            return false;
        }
        ParentCategoryItem parentCategoryItem = (ParentCategoryItem) other;
        return Intrinsics.e(this.title, parentCategoryItem.title) && Intrinsics.e(this.id, parentCategoryItem.id) && Intrinsics.e(this.imageId, parentCategoryItem.imageId) && Intrinsics.e(this.action, parentCategoryItem.action) && Intrinsics.e(this.altText, parentCategoryItem.altText) && Intrinsics.e(this.analytics, parentCategoryItem.analytics) && Intrinsics.e(this.borderStyle, parentCategoryItem.borderStyle) && Intrinsics.e(this.textStyle, parentCategoryItem.textStyle) && Intrinsics.e(this.itemStyle, parentCategoryItem.itemStyle);
    }

    @NotNull
    public final CTA getAction() {
        return this.action;
    }

    public final String getAltText() {
        return this.altText;
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final CategoryItemBorderStyle getBorderStyle() {
        return this.borderStyle;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImageId() {
        return this.imageId;
    }

    public final ItemStyle getItemStyle() {
        return this.itemStyle;
    }

    public final TextStyle getTextStyle() {
        return this.textStyle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = (this.action.hashCode() + w.b(w.b(this.title.hashCode() * 31, 31, this.id), 31, this.imageId)) * 31;
        String str = this.altText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode3 = (iHashCode2 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        CategoryItemBorderStyle categoryItemBorderStyle = this.borderStyle;
        int iHashCode4 = (iHashCode3 + (categoryItemBorderStyle == null ? 0 : categoryItemBorderStyle.hashCode())) * 31;
        TextStyle textStyle = this.textStyle;
        int iHashCode5 = (iHashCode4 + (textStyle == null ? 0 : textStyle.hashCode())) * 31;
        ItemStyle itemStyle = this.itemStyle;
        return iHashCode5 + (itemStyle != null ? itemStyle.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.id;
        String str3 = this.imageId;
        CTA cta = this.action;
        String str4 = this.altText;
        AnalyticsData analyticsData = this.analytics;
        CategoryItemBorderStyle categoryItemBorderStyle = this.borderStyle;
        TextStyle textStyle = this.textStyle;
        ItemStyle itemStyle = this.itemStyle;
        StringBuilder sbW = w.w("ParentCategoryItem(title=", str, ", id=", str2, ", imageId=");
        sbW.append(str3);
        sbW.append(", action=");
        sbW.append(cta);
        sbW.append(", altText=");
        sbW.append(str4);
        sbW.append(", analytics=");
        sbW.append(analyticsData);
        sbW.append(", borderStyle=");
        sbW.append(categoryItemBorderStyle);
        sbW.append(", textStyle=");
        sbW.append(textStyle);
        sbW.append(", itemStyle=");
        sbW.append(itemStyle);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ ParentCategoryItem(String str, String str2, String str3, CTA cta, String str4, AnalyticsData analyticsData, CategoryItemBorderStyle categoryItemBorderStyle, TextStyle textStyle, ItemStyle itemStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, cta, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : analyticsData, (i2 & 64) != 0 ? null : categoryItemBorderStyle, (i2 & 128) != 0 ? null : textStyle, itemStyle);
    }
}
