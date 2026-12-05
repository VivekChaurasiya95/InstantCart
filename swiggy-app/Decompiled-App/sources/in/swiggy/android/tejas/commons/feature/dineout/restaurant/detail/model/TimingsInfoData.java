package in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jc\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/TimingsInfoData;", "", "status", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "message", "outletTiming", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/OutLetTimingData;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "subText", "iconUrl", "", "additionalInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/AdditionalInfoData;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/OutLetTimingData;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/AdditionalInfoData;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getStatus", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getMessage", "getOutletTiming", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/OutLetTimingData;", "getText", "getSubText", "getIconUrl", "()Ljava/lang/String;", "getAdditionalInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/AdditionalInfoData;", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TimingsInfoData {
    private final AdditionalInfoData additionalInfo;
    private final AnalyticsData analytics;
    private final String iconUrl;

    @NotNull
    private final TextInfoV2 message;

    @NotNull
    private final OutLetTimingData outletTiming;

    @NotNull
    private final TextInfoV2 status;
    private final TextInfoV2 subText;
    private final TextInfoV2 text;

    public TimingsInfoData(@NotNull TextInfoV2 textInfoV2, @NotNull TextInfoV2 textInfoV3, @NotNull OutLetTimingData outLetTimingData, TextInfoV2 textInfoV4, TextInfoV2 textInfoV5, String str, AdditionalInfoData additionalInfoData, AnalyticsData analyticsData) {
        textInfoV2.getClass();
        textInfoV3.getClass();
        outLetTimingData.getClass();
        this.status = textInfoV2;
        this.message = textInfoV3;
        this.outletTiming = outLetTimingData;
        this.text = textInfoV4;
        this.subText = textInfoV5;
        this.iconUrl = str;
        this.additionalInfo = additionalInfoData;
        this.analytics = analyticsData;
    }

    public static /* synthetic */ TimingsInfoData copy$default(TimingsInfoData timingsInfoData, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, OutLetTimingData outLetTimingData, TextInfoV2 textInfoV4, TextInfoV2 textInfoV5, String str, AdditionalInfoData additionalInfoData, AnalyticsData analyticsData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = timingsInfoData.status;
        }
        if ((i2 & 2) != 0) {
            textInfoV3 = timingsInfoData.message;
        }
        if ((i2 & 4) != 0) {
            outLetTimingData = timingsInfoData.outletTiming;
        }
        if ((i2 & 8) != 0) {
            textInfoV4 = timingsInfoData.text;
        }
        if ((i2 & 16) != 0) {
            textInfoV5 = timingsInfoData.subText;
        }
        if ((i2 & 32) != 0) {
            str = timingsInfoData.iconUrl;
        }
        if ((i2 & 64) != 0) {
            additionalInfoData = timingsInfoData.additionalInfo;
        }
        if ((i2 & 128) != 0) {
            analyticsData = timingsInfoData.analytics;
        }
        AdditionalInfoData additionalInfoData2 = additionalInfoData;
        AnalyticsData analyticsData2 = analyticsData;
        TextInfoV2 textInfoV6 = textInfoV5;
        String str2 = str;
        return timingsInfoData.copy(textInfoV2, textInfoV3, outLetTimingData, textInfoV4, textInfoV6, str2, additionalInfoData2, analyticsData2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getMessage() {
        return this.message;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OutLetTimingData getOutletTiming() {
        return this.outletTiming;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextInfoV2 getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextInfoV2 getSubText() {
        return this.subText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final AdditionalInfoData getAdditionalInfo() {
        return this.additionalInfo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final TimingsInfoData copy(@NotNull TextInfoV2 status, @NotNull TextInfoV2 message, @NotNull OutLetTimingData outletTiming, TextInfoV2 text, TextInfoV2 subText, String iconUrl, AdditionalInfoData additionalInfo, AnalyticsData analytics) {
        status.getClass();
        message.getClass();
        outletTiming.getClass();
        return new TimingsInfoData(status, message, outletTiming, text, subText, iconUrl, additionalInfo, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimingsInfoData)) {
            return false;
        }
        TimingsInfoData timingsInfoData = (TimingsInfoData) other;
        return Intrinsics.e(this.status, timingsInfoData.status) && Intrinsics.e(this.message, timingsInfoData.message) && Intrinsics.e(this.outletTiming, timingsInfoData.outletTiming) && Intrinsics.e(this.text, timingsInfoData.text) && Intrinsics.e(this.subText, timingsInfoData.subText) && Intrinsics.e(this.iconUrl, timingsInfoData.iconUrl) && Intrinsics.e(this.additionalInfo, timingsInfoData.additionalInfo) && Intrinsics.e(this.analytics, timingsInfoData.analytics);
    }

    public final AdditionalInfoData getAdditionalInfo() {
        return this.additionalInfo;
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    @NotNull
    public final TextInfoV2 getMessage() {
        return this.message;
    }

    @NotNull
    public final OutLetTimingData getOutletTiming() {
        return this.outletTiming;
    }

    @NotNull
    public final TextInfoV2 getStatus() {
        return this.status;
    }

    public final TextInfoV2 getSubText() {
        return this.subText;
    }

    public final TextInfoV2 getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = (this.outletTiming.hashCode() + ((this.message.hashCode() + (this.status.hashCode() * 31)) * 31)) * 31;
        TextInfoV2 textInfoV2 = this.text;
        int iHashCode2 = (iHashCode + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        TextInfoV2 textInfoV3 = this.subText;
        int iHashCode3 = (iHashCode2 + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        String str = this.iconUrl;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        AdditionalInfoData additionalInfoData = this.additionalInfo;
        int iHashCode5 = (iHashCode4 + (additionalInfoData == null ? 0 : additionalInfoData.hashCode())) * 31;
        AnalyticsData analyticsData = this.analytics;
        return iHashCode5 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TimingsInfoData(status=" + this.status + ", message=" + this.message + ", outletTiming=" + this.outletTiming + ", text=" + this.text + ", subText=" + this.subText + ", iconUrl=" + this.iconUrl + ", additionalInfo=" + this.additionalInfo + ", analytics=" + this.analytics + ")";
    }
}
