package in.swiggy.android.tejas.commons.oldapi.models.offers.carddata;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\u0011R$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\u0011R$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\u0011¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/offers/carddata/d;", "Lin/swiggy/android/tejas/commons/oldapi/models/offers/carddata/a;", "<init>", "()V", "", "couponCode", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/commons/oldapi/models/offers/carddata/c;", "benefitsInfo", "Lin/swiggy/android/tejas/commons/oldapi/models/offers/carddata/c;", "e", "()Lin/swiggy/android/tejas/commons/oldapi/models/offers/carddata/c;", "validTill", "i", "setValidTill", "(Ljava/lang/String;)V", "validityDate", "getValidityDate", "setValidityDate", "offerTag", "g", "setOfferTag", "offerTagColor", "h", "setOfferTagColor", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class d extends a {

    @SerializedName("benefitsInfo")
    private final c benefitsInfo;

    @SerializedName("couponCode")
    private final String couponCode;

    @SerializedName("offerTag")
    private String offerTag;

    @SerializedName("offerTagColor")
    private String offerTagColor;

    @SerializedName("validTill")
    private String validTill;

    @SerializedName("validityDate")
    private String validityDate;

    /* JADX INFO: renamed from: e, reason: from getter */
    public final c getBenefitsInfo() {
        return this.benefitsInfo;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getCouponCode() {
        return this.couponCode;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getOfferTag() {
        return this.offerTag;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getOfferTagColor() {
        return this.offerTagColor;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getValidTill() {
        return this.validTill;
    }
}
