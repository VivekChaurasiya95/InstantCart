package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003JJ\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0002\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015¨\u0006#"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Timer;", "", "isTimerEnabled", "", "endTimeStamp", "", "format", "", "defaultText", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/OfferTimerContent;", "expiredText", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/OfferTimerContent;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/OfferTimerContent;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEndTimeStamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFormat", "()Ljava/lang/String;", "getDefaultText", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/OfferTimerContent;", "getExpiredText", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/OfferTimerContent;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/OfferTimerContent;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Timer;", "equals", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Timer {
    private final OfferTimerContent defaultText;
    private final Long endTimeStamp;
    private final OfferTimerContent expiredText;
    private final String format;
    private final Boolean isTimerEnabled;

    public Timer(Boolean bool, Long l2, String str, OfferTimerContent offerTimerContent, OfferTimerContent offerTimerContent2) {
        this.isTimerEnabled = bool;
        this.endTimeStamp = l2;
        this.format = str;
        this.defaultText = offerTimerContent;
        this.expiredText = offerTimerContent2;
    }

    public static /* synthetic */ Timer copy$default(Timer timer, Boolean bool, Long l2, String str, OfferTimerContent offerTimerContent, OfferTimerContent offerTimerContent2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bool = timer.isTimerEnabled;
        }
        if ((i2 & 2) != 0) {
            l2 = timer.endTimeStamp;
        }
        if ((i2 & 4) != 0) {
            str = timer.format;
        }
        if ((i2 & 8) != 0) {
            offerTimerContent = timer.defaultText;
        }
        if ((i2 & 16) != 0) {
            offerTimerContent2 = timer.expiredText;
        }
        OfferTimerContent offerTimerContent3 = offerTimerContent2;
        String str2 = str;
        return timer.copy(bool, l2, str2, offerTimerContent, offerTimerContent3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsTimerEnabled() {
        return this.isTimerEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getEndTimeStamp() {
        return this.endTimeStamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFormat() {
        return this.format;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OfferTimerContent getDefaultText() {
        return this.defaultText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OfferTimerContent getExpiredText() {
        return this.expiredText;
    }

    @NotNull
    public final Timer copy(Boolean isTimerEnabled, Long endTimeStamp, String format, OfferTimerContent defaultText, OfferTimerContent expiredText) {
        return new Timer(isTimerEnabled, endTimeStamp, format, defaultText, expiredText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Timer)) {
            return false;
        }
        Timer timer = (Timer) other;
        return Intrinsics.e(this.isTimerEnabled, timer.isTimerEnabled) && Intrinsics.e(this.endTimeStamp, timer.endTimeStamp) && Intrinsics.e(this.format, timer.format) && Intrinsics.e(this.defaultText, timer.defaultText) && Intrinsics.e(this.expiredText, timer.expiredText);
    }

    public final OfferTimerContent getDefaultText() {
        return this.defaultText;
    }

    public final Long getEndTimeStamp() {
        return this.endTimeStamp;
    }

    public final OfferTimerContent getExpiredText() {
        return this.expiredText;
    }

    public final String getFormat() {
        return this.format;
    }

    public int hashCode() {
        Boolean bool = this.isTimerEnabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l2 = this.endTimeStamp;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.format;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        OfferTimerContent offerTimerContent = this.defaultText;
        int iHashCode4 = (iHashCode3 + (offerTimerContent == null ? 0 : offerTimerContent.hashCode())) * 31;
        OfferTimerContent offerTimerContent2 = this.expiredText;
        return iHashCode4 + (offerTimerContent2 != null ? offerTimerContent2.hashCode() : 0);
    }

    public final Boolean isTimerEnabled() {
        return this.isTimerEnabled;
    }

    @NotNull
    public String toString() {
        return "Timer(isTimerEnabled=" + this.isTimerEnabled + ", endTimeStamp=" + this.endTimeStamp + ", format=" + this.format + ", defaultText=" + this.defaultText + ", expiredText=" + this.expiredText + ")";
    }
}
