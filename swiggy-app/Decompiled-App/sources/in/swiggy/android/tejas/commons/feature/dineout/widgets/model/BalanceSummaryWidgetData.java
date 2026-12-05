package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ContentBlockV2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CollapseConfig;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003JQ\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006&"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BalanceSummaryWidgetData;", "", "headerText", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "contentBlock", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ContentBlockV2;", "collapseConfig", "Lin/swiggy/android/tejas/commons/listing/grid/model/CollapseConfig;", "info", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "footer", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ContentBlockV2;Lin/swiggy/android/tejas/commons/listing/grid/model/CollapseConfig;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ContentBlockV2;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ContentBlockV2;)V", "getHeaderText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getContentBlock", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ContentBlockV2;", "getCollapseConfig", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CollapseConfig;", "getInfo", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getFooter", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BalanceSummaryWidgetData {
    private final AnalyticsData analytics;
    private final CollapseConfig collapseConfig;
    private final ContentBlockV2 contentBlock;
    private final ContentBlockV2 footer;
    private final TextInfoV2 headerText;
    private final ContentBlockV2 info;

    public BalanceSummaryWidgetData(TextInfoV2 textInfoV2, ContentBlockV2 contentBlockV2, CollapseConfig collapseConfig, ContentBlockV2 contentBlockV3, AnalyticsData analyticsData, ContentBlockV2 contentBlockV4) {
        this.headerText = textInfoV2;
        this.contentBlock = contentBlockV2;
        this.collapseConfig = collapseConfig;
        this.info = contentBlockV3;
        this.analytics = analyticsData;
        this.footer = contentBlockV4;
    }

    public static /* synthetic */ BalanceSummaryWidgetData copy$default(BalanceSummaryWidgetData balanceSummaryWidgetData, TextInfoV2 textInfoV2, ContentBlockV2 contentBlockV2, CollapseConfig collapseConfig, ContentBlockV2 contentBlockV3, AnalyticsData analyticsData, ContentBlockV2 contentBlockV4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = balanceSummaryWidgetData.headerText;
        }
        if ((i2 & 2) != 0) {
            contentBlockV2 = balanceSummaryWidgetData.contentBlock;
        }
        if ((i2 & 4) != 0) {
            collapseConfig = balanceSummaryWidgetData.collapseConfig;
        }
        if ((i2 & 8) != 0) {
            contentBlockV3 = balanceSummaryWidgetData.info;
        }
        if ((i2 & 16) != 0) {
            analyticsData = balanceSummaryWidgetData.analytics;
        }
        if ((i2 & 32) != 0) {
            contentBlockV4 = balanceSummaryWidgetData.footer;
        }
        AnalyticsData analyticsData2 = analyticsData;
        ContentBlockV2 contentBlockV5 = contentBlockV4;
        return balanceSummaryWidgetData.copy(textInfoV2, contentBlockV2, collapseConfig, contentBlockV3, analyticsData2, contentBlockV5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getHeaderText() {
        return this.headerText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContentBlockV2 getContentBlock() {
        return this.contentBlock;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CollapseConfig getCollapseConfig() {
        return this.collapseConfig;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ContentBlockV2 getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ContentBlockV2 getFooter() {
        return this.footer;
    }

    @NotNull
    public final BalanceSummaryWidgetData copy(TextInfoV2 headerText, ContentBlockV2 contentBlock, CollapseConfig collapseConfig, ContentBlockV2 info, AnalyticsData analytics, ContentBlockV2 footer) {
        return new BalanceSummaryWidgetData(headerText, contentBlock, collapseConfig, info, analytics, footer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BalanceSummaryWidgetData)) {
            return false;
        }
        BalanceSummaryWidgetData balanceSummaryWidgetData = (BalanceSummaryWidgetData) other;
        return Intrinsics.e(this.headerText, balanceSummaryWidgetData.headerText) && Intrinsics.e(this.contentBlock, balanceSummaryWidgetData.contentBlock) && Intrinsics.e(this.collapseConfig, balanceSummaryWidgetData.collapseConfig) && Intrinsics.e(this.info, balanceSummaryWidgetData.info) && Intrinsics.e(this.analytics, balanceSummaryWidgetData.analytics) && Intrinsics.e(this.footer, balanceSummaryWidgetData.footer);
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final CollapseConfig getCollapseConfig() {
        return this.collapseConfig;
    }

    public final ContentBlockV2 getContentBlock() {
        return this.contentBlock;
    }

    public final ContentBlockV2 getFooter() {
        return this.footer;
    }

    public final TextInfoV2 getHeaderText() {
        return this.headerText;
    }

    public final ContentBlockV2 getInfo() {
        return this.info;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.headerText;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        ContentBlockV2 contentBlockV2 = this.contentBlock;
        int iHashCode2 = (iHashCode + (contentBlockV2 == null ? 0 : contentBlockV2.hashCode())) * 31;
        CollapseConfig collapseConfig = this.collapseConfig;
        int iHashCode3 = (iHashCode2 + (collapseConfig == null ? 0 : collapseConfig.hashCode())) * 31;
        ContentBlockV2 contentBlockV3 = this.info;
        int iHashCode4 = (iHashCode3 + (contentBlockV3 == null ? 0 : contentBlockV3.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        int iHashCode5 = (iHashCode4 + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        ContentBlockV2 contentBlockV4 = this.footer;
        return iHashCode5 + (contentBlockV4 != null ? contentBlockV4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BalanceSummaryWidgetData(headerText=" + this.headerText + ", contentBlock=" + this.contentBlock + ", collapseConfig=" + this.collapseConfig + ", info=" + this.info + ", analytics=" + this.analytics + ", footer=" + this.footer + ")";
    }
}
