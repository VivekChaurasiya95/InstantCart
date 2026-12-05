package in.swiggy.android.tejas.payment.model.banner;

import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/payment/model/banner/PaymentBanner;", "Ljava/io/Serializable;", "", "id", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "getTitle", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "getDescription", "backgroundImage", "getBackgroundImage", "backgroundColor", "getBackgroundColor", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "Lin/swiggy/android/tejas/payment/model/banner/BannerType;", "bannerType", "Lin/swiggy/android/tejas/payment/model/banner/BannerType;", "getBannerType", "()Lin/swiggy/android/tejas/payment/model/banner/BannerType;", "", "aspectRatio", "D", "getAspectRatio", "()D", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PaymentBanner implements Serializable {

    @SerializedName("aspectRatio")
    private final double aspectRatio;

    @SerializedName("backgroundColor")
    private final String backgroundColor;

    @SerializedName("backgroundImage")
    private final String backgroundImage;

    @SerializedName("bannerType")
    private final BannerType bannerType;

    @SerializedName("cta")
    private final CTA cta;

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    private final String description;

    @SerializedName("id")
    private final String id;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final String title;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentBanner)) {
            return false;
        }
        PaymentBanner paymentBanner = (PaymentBanner) obj;
        return Intrinsics.e(this.id, paymentBanner.id) && Intrinsics.e(this.title, paymentBanner.title) && Intrinsics.e(this.description, paymentBanner.description) && Intrinsics.e(this.backgroundImage, paymentBanner.backgroundImage) && Intrinsics.e(this.backgroundColor, paymentBanner.backgroundColor) && Intrinsics.e(this.cta, paymentBanner.cta) && this.bannerType == paymentBanner.bannerType && Double.compare(this.aspectRatio, paymentBanner.aspectRatio) == 0;
    }

    public final int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.backgroundImage;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.backgroundColor;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        CTA cta = this.cta;
        int iHashCode6 = (iHashCode5 + (cta == null ? 0 : cta.hashCode())) * 31;
        BannerType bannerType = this.bannerType;
        return Double.hashCode(this.aspectRatio) + ((iHashCode6 + (bannerType != null ? bannerType.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.title;
        String str3 = this.description;
        String str4 = this.backgroundImage;
        String str5 = this.backgroundColor;
        CTA cta = this.cta;
        BannerType bannerType = this.bannerType;
        double d2 = this.aspectRatio;
        StringBuilder sbW = w.w("PaymentBanner(id=", str, ", title=", str2, ", description=");
        a.z(sbW, str3, ", backgroundImage=", str4, ", backgroundColor=");
        sbW.append(str5);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", bannerType=");
        sbW.append(bannerType);
        sbW.append(", aspectRatio=");
        sbW.append(d2);
        sbW.append(")");
        return sbW.toString();
    }
}
