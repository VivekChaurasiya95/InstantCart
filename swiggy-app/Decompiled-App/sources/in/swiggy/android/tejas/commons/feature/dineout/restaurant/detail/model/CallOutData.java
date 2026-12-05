package in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model;

import in.swiggy.android.tejas.commons.container.model.AnimationType;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/CallOutData;", "", "badge", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/BadgeData;", "callOutText", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "callOutBackgroundColor", "", "calloutTextAnimationType", "Lin/swiggy/android/tejas/commons/container/model/AnimationType;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/BadgeData;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Lin/swiggy/android/tejas/commons/container/model/AnimationType;)V", "getBadge", "()Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/BadgeData;", "getCallOutText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getCallOutBackgroundColor", "()Ljava/lang/String;", "getCalloutTextAnimationType", "()Lin/swiggy/android/tejas/commons/container/model/AnimationType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CallOutData {
    private final BadgeData badge;
    private final String callOutBackgroundColor;
    private final TextInfoV2 callOutText;
    private final AnimationType calloutTextAnimationType;

    public CallOutData(BadgeData badgeData, TextInfoV2 textInfoV2, String str, AnimationType animationType) {
        this.badge = badgeData;
        this.callOutText = textInfoV2;
        this.callOutBackgroundColor = str;
        this.calloutTextAnimationType = animationType;
    }

    public static /* synthetic */ CallOutData copy$default(CallOutData callOutData, BadgeData badgeData, TextInfoV2 textInfoV2, String str, AnimationType animationType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            badgeData = callOutData.badge;
        }
        if ((i2 & 2) != 0) {
            textInfoV2 = callOutData.callOutText;
        }
        if ((i2 & 4) != 0) {
            str = callOutData.callOutBackgroundColor;
        }
        if ((i2 & 8) != 0) {
            animationType = callOutData.calloutTextAnimationType;
        }
        return callOutData.copy(badgeData, textInfoV2, str, animationType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BadgeData getBadge() {
        return this.badge;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getCallOutText() {
        return this.callOutText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCallOutBackgroundColor() {
        return this.callOutBackgroundColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AnimationType getCalloutTextAnimationType() {
        return this.calloutTextAnimationType;
    }

    @NotNull
    public final CallOutData copy(BadgeData badge, TextInfoV2 callOutText, String callOutBackgroundColor, AnimationType calloutTextAnimationType) {
        return new CallOutData(badge, callOutText, callOutBackgroundColor, calloutTextAnimationType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallOutData)) {
            return false;
        }
        CallOutData callOutData = (CallOutData) other;
        return Intrinsics.e(this.badge, callOutData.badge) && Intrinsics.e(this.callOutText, callOutData.callOutText) && Intrinsics.e(this.callOutBackgroundColor, callOutData.callOutBackgroundColor) && this.calloutTextAnimationType == callOutData.calloutTextAnimationType;
    }

    public final BadgeData getBadge() {
        return this.badge;
    }

    public final String getCallOutBackgroundColor() {
        return this.callOutBackgroundColor;
    }

    public final TextInfoV2 getCallOutText() {
        return this.callOutText;
    }

    public final AnimationType getCalloutTextAnimationType() {
        return this.calloutTextAnimationType;
    }

    public int hashCode() {
        BadgeData badgeData = this.badge;
        int iHashCode = (badgeData == null ? 0 : badgeData.hashCode()) * 31;
        TextInfoV2 textInfoV2 = this.callOutText;
        int iHashCode2 = (iHashCode + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31;
        String str = this.callOutBackgroundColor;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        AnimationType animationType = this.calloutTextAnimationType;
        return iHashCode3 + (animationType != null ? animationType.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CallOutData(badge=" + this.badge + ", callOutText=" + this.callOutText + ", callOutBackgroundColor=" + this.callOutBackgroundColor + ", calloutTextAnimationType=" + this.calloutTextAnimationType + ")";
    }
}
