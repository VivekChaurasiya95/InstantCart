package in.swiggy.android.tejas.commons.feature.menu.swiggyone;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/menu/swiggyone/SwiggyOneInfo;", "Ljava/io/Serializable;", "", "freeDelMessage", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "exclusiveOfferMessage", "b", "offerSubText", "f", "", a.BADGE_TYPE, "Ljava/lang/Integer;", "a", "()Ljava/lang/Integer;", "Lin/swiggy/android/tejas/commons/feature/menu/swiggyone/SwiggyOneLogo;", "logoCtx", "Lin/swiggy/android/tejas/commons/feature/menu/swiggyone/SwiggyOneLogo;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/commons/feature/menu/swiggyone/SwiggyOneLogo;", "nonSwiggyOneFreedelMessage", "e", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SwiggyOneInfo implements Serializable {

    @SerializedName(a.BADGE_TYPE)
    private final Integer badgeType;

    @SerializedName("exclusiveOfferMessage")
    private final String exclusiveOfferMessage;

    @SerializedName("freedelMessage")
    private final String freeDelMessage;

    @SerializedName("logoCtx")
    private final SwiggyOneLogo logoCtx;

    @SerializedName("nonSwiggyOneFreedelMessage")
    private final String nonSwiggyOneFreedelMessage;

    @SerializedName("offerSubText")
    private final String offerSubText;

    public SwiggyOneInfo(String str, String str2, String str3, Integer num, SwiggyOneLogo swiggyOneLogo, String str4) {
        this.freeDelMessage = str;
        this.exclusiveOfferMessage = str2;
        this.offerSubText = str3;
        this.badgeType = num;
        this.logoCtx = swiggyOneLogo;
        this.nonSwiggyOneFreedelMessage = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getBadgeType() {
        return this.badgeType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getExclusiveOfferMessage() {
        return this.exclusiveOfferMessage;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFreeDelMessage() {
        return this.freeDelMessage;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final SwiggyOneLogo getLogoCtx() {
        return this.logoCtx;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getNonSwiggyOneFreedelMessage() {
        return this.nonSwiggyOneFreedelMessage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SwiggyOneInfo)) {
            return false;
        }
        SwiggyOneInfo swiggyOneInfo = (SwiggyOneInfo) obj;
        return Intrinsics.e(this.freeDelMessage, swiggyOneInfo.freeDelMessage) && Intrinsics.e(this.exclusiveOfferMessage, swiggyOneInfo.exclusiveOfferMessage) && Intrinsics.e(this.offerSubText, swiggyOneInfo.offerSubText) && Intrinsics.e(this.badgeType, swiggyOneInfo.badgeType) && Intrinsics.e(this.logoCtx, swiggyOneInfo.logoCtx) && Intrinsics.e(this.nonSwiggyOneFreedelMessage, swiggyOneInfo.nonSwiggyOneFreedelMessage);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getOfferSubText() {
        return this.offerSubText;
    }

    public final int hashCode() {
        String str = this.freeDelMessage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.exclusiveOfferMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.offerSubText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.badgeType;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        SwiggyOneLogo swiggyOneLogo = this.logoCtx;
        int iHashCode5 = (iHashCode4 + (swiggyOneLogo == null ? 0 : swiggyOneLogo.hashCode())) * 31;
        String str4 = this.nonSwiggyOneFreedelMessage;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        String str = this.freeDelMessage;
        String str2 = this.exclusiveOfferMessage;
        String str3 = this.offerSubText;
        Integer num = this.badgeType;
        SwiggyOneLogo swiggyOneLogo = this.logoCtx;
        String str4 = this.nonSwiggyOneFreedelMessage;
        StringBuilder sbW = w.w("SwiggyOneInfo(freeDelMessage=", str, ", exclusiveOfferMessage=", str2, ", offerSubText=");
        androidx.activity.a.y(num, str3, ", badgeType=", ", logoCtx=", sbW);
        sbW.append(swiggyOneLogo);
        sbW.append(", nonSwiggyOneFreedelMessage=");
        sbW.append(str4);
        sbW.append(")");
        return sbW.toString();
    }
}
