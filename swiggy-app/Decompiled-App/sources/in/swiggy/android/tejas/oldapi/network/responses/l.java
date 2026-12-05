package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/l;", "", "", FirebaseAnalytics.Param.COUPON, "Ljava/lang/String;", "getCoupon", "()Ljava/lang/String;", "ctaTxt", "getCtaTxt", "ctaLink", "a", "imageId", "getImageId", "lottieId", "c", "", "Lin/swiggy/android/tejas/oldapi/network/responses/i0;", "subTitle", "Ljava/util/List;", "getSubTitle", "()Ljava/util/List;", EntityTileTextContainer.TITLE, PayUAnalyticsConstant.PA_CT_DATA_PARAM, "type", "e", "Lin/swiggy/android/tejas/oldapi/network/responses/a;", "attributeTxt", "Lin/swiggy/android/tejas/oldapi/network/responses/a;", "getAttributeTxt", "()Lin/swiggy/android/tejas/oldapi/network/responses/a;", "Lin/swiggy/android/tejas/oldapi/network/responses/u;", "lottieConfig", "Lin/swiggy/android/tejas/oldapi/network/responses/u;", "b", "()Lin/swiggy/android/tejas/oldapi/network/responses/u;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class l {

    @SerializedName("attributed_text")
    private final a attributeTxt;

    @SerializedName(FirebaseAnalytics.Param.COUPON)
    private final String coupon;

    @SerializedName("cta_link")
    private final String ctaLink;

    @SerializedName("cta_text")
    @NotNull
    private final String ctaTxt;

    @SerializedName("image_id")
    private final String imageId;

    @SerializedName("lottie_config")
    private final u lottieConfig;

    @SerializedName("lottie_id")
    private final String lottieId;

    @SerializedName("subtitle")
    private final List<i0> subTitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    @SerializedName("type")
    private final String type;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCtaLink() {
        return this.ctaLink;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final u getLottieConfig() {
        return this.lottieConfig;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLottieId() {
        return this.lottieId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.coupon, lVar.coupon) && Intrinsics.e(this.ctaTxt, lVar.ctaTxt) && Intrinsics.e(this.ctaLink, lVar.ctaLink) && Intrinsics.e(this.imageId, lVar.imageId) && Intrinsics.e(this.lottieId, lVar.lottieId) && Intrinsics.e(this.subTitle, lVar.subTitle) && Intrinsics.e(this.title, lVar.title) && Intrinsics.e(this.type, lVar.type) && Intrinsics.e(this.attributeTxt, lVar.attributeTxt) && Intrinsics.e(this.lottieConfig, lVar.lottieConfig);
    }

    public final int hashCode() {
        String str = this.coupon;
        int iB = defpackage.w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.ctaTxt);
        String str2 = this.ctaLink;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageId;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.lottieId;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<i0> list = this.subTitle;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.type;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        a aVar = this.attributeTxt;
        int iHashCode7 = (iHashCode6 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        u uVar = this.lottieConfig;
        return iHashCode7 + (uVar != null ? uVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.coupon;
        String str2 = this.ctaTxt;
        String str3 = this.ctaLink;
        String str4 = this.imageId;
        String str5 = this.lottieId;
        List<i0> list = this.subTitle;
        String str6 = this.title;
        String str7 = this.type;
        a aVar = this.attributeTxt;
        u uVar = this.lottieConfig;
        StringBuilder sbW = defpackage.w.w("GiftRevealData(coupon=", str, ", ctaTxt=", str2, ", ctaLink=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", imageId=", str4, ", lottieId=");
        androidx.activity.a.A(sbW, str5, ", subTitle=", list, ", title=");
        androidx.compose.ui.unit.a.z(sbW, str6, ", type=", str7, ", attributeTxt=");
        sbW.append(aVar);
        sbW.append(", lottieConfig=");
        sbW.append(uVar);
        sbW.append(")");
        return sbW.toString();
    }
}
