package in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0011HÆ\u0003Jm\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0011HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00062"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/AdditionalInfoData;", "", EntityTileTextContainer.TITLE, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "subTitle", "contentBlock", "", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ContentBlockV2;", "displayType", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/DisplayType;", CollectionLinkProcessor.THEME, "Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeInfo;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "type", "", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/util/List;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/DisplayType;Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeInfo;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Ljava/lang/String;)V", "getTitle", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSubTitle", "getContentBlock", "()Ljava/util/List;", "getDisplayType", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/DisplayType;", "getTheme", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeInfo;", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getType", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AdditionalInfoData {
    private final AnalyticsData analytics;

    @NotNull
    private final List<ContentBlockV2> contentBlock;
    private final CTA cta;
    private final DisplayType displayType;
    private final TextInfoV2 subTitle;
    private final ThemeInfo theme;
    private final TextInfoV2 title;
    private final String type;

    public /* synthetic */ AdditionalInfoData(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, List list, DisplayType displayType, ThemeInfo themeInfo, AnalyticsData analyticsData, CTA cta, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(textInfoV2, textInfoV3, list, displayType, themeInfo, analyticsData, cta, (i2 & 128) != 0 ? null : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdditionalInfoData copy$default(AdditionalInfoData additionalInfoData, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, List list, DisplayType displayType, ThemeInfo themeInfo, AnalyticsData analyticsData, CTA cta, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = additionalInfoData.title;
        }
        if ((i2 & 2) != 0) {
            textInfoV3 = additionalInfoData.subTitle;
        }
        if ((i2 & 4) != 0) {
            list = additionalInfoData.contentBlock;
        }
        if ((i2 & 8) != 0) {
            displayType = additionalInfoData.displayType;
        }
        if ((i2 & 16) != 0) {
            themeInfo = additionalInfoData.theme;
        }
        if ((i2 & 32) != 0) {
            analyticsData = additionalInfoData.analytics;
        }
        if ((i2 & 64) != 0) {
            cta = additionalInfoData.cta;
        }
        if ((i2 & 128) != 0) {
            str = additionalInfoData.type;
        }
        CTA cta2 = cta;
        String str2 = str;
        ThemeInfo themeInfo2 = themeInfo;
        AnalyticsData analyticsData2 = analyticsData;
        return additionalInfoData.copy(textInfoV2, textInfoV3, list, displayType, themeInfo2, analyticsData2, cta2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public final List<ContentBlockV2> component3() {
        return this.contentBlock;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final DisplayType getDisplayType() {
        return this.displayType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ThemeInfo getTheme() {
        return this.theme;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final AdditionalInfoData copy(TextInfoV2 title, TextInfoV2 subTitle, @NotNull List<ContentBlockV2> contentBlock, DisplayType displayType, ThemeInfo theme, AnalyticsData analytics, CTA cta, String type) {
        contentBlock.getClass();
        return new AdditionalInfoData(title, subTitle, contentBlock, displayType, theme, analytics, cta, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdditionalInfoData)) {
            return false;
        }
        AdditionalInfoData additionalInfoData = (AdditionalInfoData) other;
        return Intrinsics.e(this.title, additionalInfoData.title) && Intrinsics.e(this.subTitle, additionalInfoData.subTitle) && Intrinsics.e(this.contentBlock, additionalInfoData.contentBlock) && this.displayType == additionalInfoData.displayType && Intrinsics.e(this.theme, additionalInfoData.theme) && Intrinsics.e(this.analytics, additionalInfoData.analytics) && Intrinsics.e(this.cta, additionalInfoData.cta) && Intrinsics.e(this.type, additionalInfoData.type);
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<ContentBlockV2> getContentBlock() {
        return this.contentBlock;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final DisplayType getDisplayType() {
        return this.displayType;
    }

    public final TextInfoV2 getSubTitle() {
        return this.subTitle;
    }

    public final ThemeInfo getTheme() {
        return this.theme;
    }

    public final TextInfoV2 getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.title;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        TextInfoV2 textInfoV3 = this.subTitle;
        int iD = l.d((iHashCode + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31, 31, this.contentBlock);
        DisplayType displayType = this.displayType;
        int iHashCode2 = (iD + (displayType == null ? 0 : displayType.hashCode())) * 31;
        ThemeInfo themeInfo = this.theme;
        int iHashCode3 = (iHashCode2 + (themeInfo == null ? 0 : themeInfo.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode4 = (iHashCode3 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode5 = (iHashCode4 + (cta == null ? 0 : cta.hashCode())) * 31;
        String str = this.type;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AdditionalInfoData(title=" + this.title + ", subTitle=" + this.subTitle + ", contentBlock=" + this.contentBlock + ", displayType=" + this.displayType + ", theme=" + this.theme + ", analytics=" + this.analytics + ", cta=" + this.cta + ", type=" + this.type + ")";
    }

    public AdditionalInfoData(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, @NotNull List<ContentBlockV2> list, DisplayType displayType, ThemeInfo themeInfo, AnalyticsData analyticsData, CTA cta, String str) {
        list.getClass();
        this.title = textInfoV2;
        this.subTitle = textInfoV3;
        this.contentBlock = list;
        this.displayType = displayType;
        this.theme = themeInfo;
        this.analytics = analyticsData;
        this.cta = cta;
        this.type = str;
    }
}
