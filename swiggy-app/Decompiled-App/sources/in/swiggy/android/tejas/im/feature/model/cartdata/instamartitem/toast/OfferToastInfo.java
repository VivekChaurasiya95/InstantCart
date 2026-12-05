package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast;

import androidx.activity.a;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.OfferToastCta;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\b\u0086\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\rHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001dJ\t\u00102\u001a\u00020\nHÆ\u0003J\u008c\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0012\u001a\u00020\nHÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u00020\r2\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u00020\nHÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0016R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b%\u0010\u001dR\u0011\u0010\u0012\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u00069"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/toast/OfferToastInfo;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "type", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/toast/OfferToastType;", "icon", "cta", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/OfferToastCta;", "timeout", "", "offerId", "maxSaverUnlocked", "", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "lottieUrl", "mov", "UID", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/toast/OfferToastType;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/OfferToastCta;Ljava/lang/Integer;Ljava/lang/String;ZLin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;Ljava/lang/Integer;I)V", "getText", "()Ljava/lang/String;", "getType", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/toast/OfferToastType;", "getIcon", "getCta", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/OfferToastCta;", "getTimeout", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOfferId", "getMaxSaverUnlocked", "()Z", "getAnalyticsData", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getLottieUrl", "getMov", "getUID", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/toast/OfferToastType;Ljava/lang/String;Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/OfferToastCta;Ljava/lang/Integer;Ljava/lang/String;ZLin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;Ljava/lang/Integer;I)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/toast/OfferToastInfo;", "equals", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OfferToastInfo {
    private final int UID;
    private final AnalyticsData analyticsData;
    private final OfferToastCta cta;
    private final String icon;
    private final String lottieUrl;
    private final boolean maxSaverUnlocked;
    private final Integer mov;
    private final String offerId;
    private final String text;
    private final Integer timeout;

    @NotNull
    private final OfferToastType type;

    /* JADX WARN: Illegal instructions before constructor call */
    public OfferToastInfo(String str, OfferToastType offerToastType, String str2, OfferToastCta offerToastCta, Integer num, String str3, boolean z, AnalyticsData analyticsData, String str4, Integer num2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i3 & 1) != 0 ? null : str;
        offerToastType = (i3 & 2) != 0 ? OfferToastType.INVALID : offerToastType;
        str2 = (i3 & 4) != 0 ? null : str2;
        offerToastCta = (i3 & 8) != 0 ? null : offerToastCta;
        num = (i3 & 16) != 0 ? null : num;
        str3 = (i3 & 32) != 0 ? null : str3;
        z = (i3 & 64) != 0 ? false : z;
        analyticsData = (i3 & 128) != 0 ? null : analyticsData;
        str4 = (i3 & 256) != 0 ? null : str4;
        num2 = (i3 & 512) != 0 ? null : num2;
        if ((i3 & 1024) != 0) {
            Random.f87473a.getClass();
            i2 = Random.b.b();
        }
        this(str, offerToastType, str2, offerToastCta, num, str3, z, analyticsData, str4, num2, i2);
    }

    public static /* synthetic */ OfferToastInfo copy$default(OfferToastInfo offerToastInfo, String str, OfferToastType offerToastType, String str2, OfferToastCta offerToastCta, Integer num, String str3, boolean z, AnalyticsData analyticsData, String str4, Integer num2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = offerToastInfo.text;
        }
        if ((i3 & 2) != 0) {
            offerToastType = offerToastInfo.type;
        }
        if ((i3 & 4) != 0) {
            str2 = offerToastInfo.icon;
        }
        if ((i3 & 8) != 0) {
            offerToastCta = offerToastInfo.cta;
        }
        if ((i3 & 16) != 0) {
            num = offerToastInfo.timeout;
        }
        if ((i3 & 32) != 0) {
            str3 = offerToastInfo.offerId;
        }
        if ((i3 & 64) != 0) {
            z = offerToastInfo.maxSaverUnlocked;
        }
        if ((i3 & 128) != 0) {
            analyticsData = offerToastInfo.analyticsData;
        }
        if ((i3 & 256) != 0) {
            str4 = offerToastInfo.lottieUrl;
        }
        if ((i3 & 512) != 0) {
            num2 = offerToastInfo.mov;
        }
        if ((i3 & 1024) != 0) {
            i2 = offerToastInfo.UID;
        }
        Integer num3 = num2;
        int i4 = i2;
        AnalyticsData analyticsData2 = analyticsData;
        String str5 = str4;
        String str6 = str3;
        boolean z2 = z;
        Integer num4 = num;
        String str7 = str2;
        return offerToastInfo.copy(str, offerToastType, str7, offerToastCta, num4, str6, z2, analyticsData2, str5, num3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getMov() {
        return this.mov;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getUID() {
        return this.UID;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OfferToastType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OfferToastCta getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getTimeout() {
        return this.timeout;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getMaxSaverUnlocked() {
        return this.maxSaverUnlocked;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    @NotNull
    public final OfferToastInfo copy(String text, @NotNull OfferToastType type, String icon, OfferToastCta cta, Integer timeout, String offerId, boolean maxSaverUnlocked, AnalyticsData analyticsData, String lottieUrl, Integer mov, int UID) {
        type.getClass();
        return new OfferToastInfo(text, type, icon, cta, timeout, offerId, maxSaverUnlocked, analyticsData, lottieUrl, mov, UID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferToastInfo)) {
            return false;
        }
        OfferToastInfo offerToastInfo = (OfferToastInfo) other;
        return Intrinsics.e(this.text, offerToastInfo.text) && this.type == offerToastInfo.type && Intrinsics.e(this.icon, offerToastInfo.icon) && Intrinsics.e(this.cta, offerToastInfo.cta) && Intrinsics.e(this.timeout, offerToastInfo.timeout) && Intrinsics.e(this.offerId, offerToastInfo.offerId) && this.maxSaverUnlocked == offerToastInfo.maxSaverUnlocked && Intrinsics.e(this.analyticsData, offerToastInfo.analyticsData) && Intrinsics.e(this.lottieUrl, offerToastInfo.lottieUrl) && Intrinsics.e(this.mov, offerToastInfo.mov) && this.UID == offerToastInfo.UID;
    }

    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    public final OfferToastCta getCta() {
        return this.cta;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    public final boolean getMaxSaverUnlocked() {
        return this.maxSaverUnlocked;
    }

    public final Integer getMov() {
        return this.mov;
    }

    public final String getOfferId() {
        return this.offerId;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getTimeout() {
        return this.timeout;
    }

    @NotNull
    public final OfferToastType getType() {
        return this.type;
    }

    public final int getUID() {
        return this.UID;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (this.type.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        String str2 = this.icon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        OfferToastCta offerToastCta = this.cta;
        int iHashCode3 = (iHashCode2 + (offerToastCta == null ? 0 : offerToastCta.hashCode())) * 31;
        Integer num = this.timeout;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.offerId;
        int iC = w.c((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.maxSaverUnlocked);
        AnalyticsData analyticsData = this.analyticsData;
        int iHashCode5 = (iC + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str4 = this.lottieUrl;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.mov;
        return Integer.hashCode(this.UID) + ((iHashCode6 + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.text;
        OfferToastType offerToastType = this.type;
        String str2 = this.icon;
        OfferToastCta offerToastCta = this.cta;
        Integer num = this.timeout;
        String str3 = this.offerId;
        boolean z = this.maxSaverUnlocked;
        AnalyticsData analyticsData = this.analyticsData;
        String str4 = this.lottieUrl;
        Integer num2 = this.mov;
        int i2 = this.UID;
        StringBuilder sb = new StringBuilder("OfferToastInfo(text=");
        sb.append(str);
        sb.append(", type=");
        sb.append(offerToastType);
        sb.append(", icon=");
        sb.append(str2);
        sb.append(", cta=");
        sb.append(offerToastCta);
        sb.append(", timeout=");
        a1.y(num, ", offerId=", str3, ", maxSaverUnlocked=", sb);
        sb.append(z);
        sb.append(", analyticsData=");
        sb.append(analyticsData);
        sb.append(", lottieUrl=");
        a.y(num2, str4, ", mov=", ", UID=", sb);
        return l.r(sb, i2, ")");
    }

    public OfferToastInfo(String str, @NotNull OfferToastType offerToastType, String str2, OfferToastCta offerToastCta, Integer num, String str3, boolean z, AnalyticsData analyticsData, String str4, Integer num2, int i2) {
        offerToastType.getClass();
        this.text = str;
        this.type = offerToastType;
        this.icon = str2;
        this.cta = offerToastCta;
        this.timeout = num;
        this.offerId = str3;
        this.maxSaverUnlocked = z;
        this.analyticsData = analyticsData;
        this.lottieUrl = str4;
        this.mov = num2;
        this.UID = i2;
    }

    public OfferToastInfo() {
        this(null, null, null, null, null, null, false, null, null, null, 0, 2047, null);
    }
}
