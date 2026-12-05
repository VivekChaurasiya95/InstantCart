package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/m;", "", "", "type", "Ljava/lang/String;", "h", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "g", "ctaTxt", "b", "imageId", "c", "subTitle", "f", "lottieId", "e", "Lin/swiggy/android/tejas/oldapi/network/responses/u;", "lottieConfig", "Lin/swiggy/android/tejas/oldapi/network/responses/u;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/oldapi/network/responses/u;", "ctaLink", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class m {

    @SerializedName("cta_link")
    private final String ctaLink;

    @SerializedName("cta_text")
    @NotNull
    private final String ctaTxt;

    @SerializedName("image_id")
    @NotNull
    private final String imageId;

    @SerializedName("lottie_config")
    private final u lottieConfig;

    @SerializedName("lottie_id")
    private final String lottieId;

    @SerializedName("subtitle")
    @NotNull
    private final String subTitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    @SerializedName("type")
    @NotNull
    private final String type;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCtaLink() {
        return this.ctaLink;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCtaTxt() {
        return this.ctaTxt;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final u getLottieConfig() {
        return this.lottieConfig;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLottieId() {
        return this.lottieId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.type, mVar.type) && Intrinsics.e(this.title, mVar.title) && Intrinsics.e(this.ctaTxt, mVar.ctaTxt) && Intrinsics.e(this.imageId, mVar.imageId) && Intrinsics.e(this.subTitle, mVar.subTitle) && Intrinsics.e(this.lottieId, mVar.lottieId) && Intrinsics.e(this.lottieConfig, mVar.lottieConfig) && Intrinsics.e(this.ctaLink, mVar.ctaLink);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(this.type.hashCode() * 31, 31, this.title), 31, this.ctaTxt), 31, this.imageId), 31, this.subTitle);
        String str = this.lottieId;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        u uVar = this.lottieConfig;
        int iHashCode2 = (iHashCode + (uVar == null ? 0 : uVar.hashCode())) * 31;
        String str2 = this.ctaLink;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.type;
        String str2 = this.title;
        String str3 = this.ctaTxt;
        String str4 = this.imageId;
        String str5 = this.subTitle;
        String str6 = this.lottieId;
        u uVar = this.lottieConfig;
        String str7 = this.ctaLink;
        StringBuilder sbW = defpackage.w.w("GiftRevealErrorData(type=", str, ", title=", str2, ", ctaTxt=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", imageId=", str4, ", subTitle=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", lottieId=", str6, ", lottieConfig=");
        sbW.append(uVar);
        sbW.append(", ctaLink=");
        sbW.append(str7);
        sbW.append(")");
        return sbW.toString();
    }
}
