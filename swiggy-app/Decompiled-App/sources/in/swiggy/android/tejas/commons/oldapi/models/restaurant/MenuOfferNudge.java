package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u001c\u0010#\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0010\u001a\u0004\b$\u0010\u0012R\u0017\u0010%\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010\u000b\u001a\u0004\b&\u0010\rR\u0017\u0010'\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b'\u0010\u000b\u001a\u0004\b(\u0010\rR\u0019\u0010)\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b)\u0010\u0010\u001a\u0004\b*\u0010\u0012R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010-\u001a\u0004\b3\u0010/\"\u0004\b4\u00101R\"\u00105\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010-\u001a\u0004\b6\u0010/\"\u0004\b7\u00101R\u0019\u00109\u001a\u0004\u0018\u0001088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010=\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010B\u001a\u00020A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E¨\u0006F"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MenuOfferNudge;", "Ljava/io/Serializable;", "", "minValue", "D", "k", "()D", "maxValue", "i", "", HexAttribute.HEX_ATTR_THREAD_PRI, "I", "getPriority", "()I", "", "couponCode", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "lockedMessage", "e", "unlockedMessage", "r", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MenuNudgeTagInfo;", "nudgeTagInfo", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MenuNudgeTagInfo;", "n", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MenuNudgeTagInfo;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MenuNudgeBannerStyling;", "nudgeBannerStyling", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MenuNudgeBannerStyling;", "m", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MenuNudgeBannerStyling;", "unLockednudgeBannerStyling", "q", "logo", "f", "minItemCount", "j", "maxItemCount", "h", "type", "o", "", "lottieShown", "Z", "g", "()Z", "t", "(Z)V", "unLockedImpressionRecorded", "p", "u", "lockedImpressionRecorded", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "s", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/DiscountInfo;", "discountInfo", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/DiscountInfo;", "c", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/DiscountInfo;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.BADGE_TYPE, "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MovComputationType;", "movComputationType", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MovComputationType;", "l", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MovComputationType;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuOfferNudge implements Serializable {
    private final Integer badgeType;

    @SerializedName("couponCode")
    private final String couponCode;
    private final DiscountInfo discountInfo;
    private boolean lockedImpressionRecorded;

    @SerializedName("lockedMessage")
    private final String lockedMessage;

    @SerializedName("logo")
    private final String logo;
    private boolean lottieShown;
    private final int maxItemCount;

    @SerializedName("maxValue")
    private final double maxValue;
    private final int minItemCount;

    @SerializedName("minValue")
    private final double minValue;

    @NotNull
    private final MovComputationType movComputationType;

    @SerializedName("styling")
    private final MenuNudgeBannerStyling nudgeBannerStyling;

    @SerializedName("nudgeTagInfo")
    private final MenuNudgeTagInfo nudgeTagInfo;

    @SerializedName(HexAttribute.HEX_ATTR_THREAD_PRI)
    private final int priority;
    private final String type;
    private boolean unLockedImpressionRecorded;

    @SerializedName("unlockedStyling")
    private final MenuNudgeBannerStyling unLockednudgeBannerStyling;

    @SerializedName("unlockedMessage")
    private final String unlockedMessage;

    public MenuOfferNudge(double d2, double d3, int i2, String str, String str2, String str3, MenuNudgeTagInfo menuNudgeTagInfo, MenuNudgeBannerStyling menuNudgeBannerStyling, MenuNudgeBannerStyling menuNudgeBannerStyling2, String str4, int i3, int i4, String str5, DiscountInfo discountInfo, Integer num, MovComputationType movComputationType) {
        movComputationType.getClass();
        this.minValue = d2;
        this.maxValue = d3;
        this.priority = i2;
        this.couponCode = str;
        this.lockedMessage = str2;
        this.unlockedMessage = str3;
        this.nudgeTagInfo = menuNudgeTagInfo;
        this.nudgeBannerStyling = menuNudgeBannerStyling;
        this.unLockednudgeBannerStyling = menuNudgeBannerStyling2;
        this.logo = str4;
        this.minItemCount = i3;
        this.maxItemCount = i4;
        this.type = str5;
        this.lottieShown = false;
        this.unLockedImpressionRecorded = false;
        this.lockedImpressionRecorded = false;
        this.discountInfo = discountInfo;
        this.badgeType = num;
        this.movComputationType = movComputationType;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getBadgeType() {
        return this.badgeType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCouponCode() {
        return this.couponCode;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DiscountInfo getDiscountInfo() {
        return this.discountInfo;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getLockedImpressionRecorded() {
        return this.lockedImpressionRecorded;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLockedMessage() {
        return this.lockedMessage;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getLottieShown() {
        return this.lottieShown;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getMaxItemCount() {
        return this.maxItemCount;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final double getMaxValue() {
        return this.maxValue;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getMinItemCount() {
        return this.minItemCount;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final double getMinValue() {
        return this.minValue;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final MovComputationType getMovComputationType() {
        return this.movComputationType;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final MenuNudgeBannerStyling getNudgeBannerStyling() {
        return this.nudgeBannerStyling;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final MenuNudgeTagInfo getNudgeTagInfo() {
        return this.nudgeTagInfo;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getUnLockedImpressionRecorded() {
        return this.unLockedImpressionRecorded;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final MenuNudgeBannerStyling getUnLockednudgeBannerStyling() {
        return this.unLockednudgeBannerStyling;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getUnlockedMessage() {
        return this.unlockedMessage;
    }

    public final void s() {
        this.lockedImpressionRecorded = true;
    }

    public final void t() {
        this.lottieShown = true;
    }

    public final void u() {
        this.unLockedImpressionRecorded = true;
    }
}
