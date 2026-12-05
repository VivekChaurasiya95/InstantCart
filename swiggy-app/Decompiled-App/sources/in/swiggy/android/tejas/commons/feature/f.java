package in.swiggy.android.tejas.commons.feature;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.SalePrice;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/f;", "", "Lin/swiggy/android/tejas/commons/feature/b;", "discountValue", "Lin/swiggy/android/tejas/commons/feature/b;", "getDiscountValue", "()Lin/swiggy/android/tejas/commons/feature/b;", "Lin/swiggy/android/instamart_base/product/FlashSalePrice;", "flashSalePriceDetails", "Lin/swiggy/android/instamart_base/product/FlashSalePrice;", "a", "()Lin/swiggy/android/instamart_base/product/FlashSalePrice;", "Lin/swiggy/android/instamart_base/product/MaxSaverPrice;", "maxSaverPrice", "Lin/swiggy/android/instamart_base/product/MaxSaverPrice;", "b", "()Lin/swiggy/android/instamart_base/product/MaxSaverPrice;", "mrp", "c", "Lin/swiggy/android/tejas/commons/feature/d;", "offerApplied", "Lin/swiggy/android/tejas/commons/feature/d;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/commons/feature/d;", "offerPrice", "e", "Lin/swiggy/android/instamart_base/product/SalePrice;", "salePrice", "Lin/swiggy/android/instamart_base/product/SalePrice;", "f", "()Lin/swiggy/android/instamart_base/product/SalePrice;", "", "unitLevelPrice", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    @SerializedName("discountValue")
    private final b discountValue;

    @SerializedName("flashSalePriceDetails")
    private final FlashSalePrice flashSalePriceDetails;

    @SerializedName("maxSaverPrice")
    private final MaxSaverPrice maxSaverPrice;

    @SerializedName("mrp")
    private final b mrp;

    @SerializedName("offerApplied")
    private final d offerApplied;

    @SerializedName("offerPrice")
    private final b offerPrice;

    @SerializedName("salePrice")
    private final SalePrice salePrice;

    @SerializedName("unitLevelPrice")
    private final String unitLevelPrice;

    public f(b bVar, FlashSalePrice flashSalePrice, MaxSaverPrice maxSaverPrice, b bVar2, d dVar, b bVar3, SalePrice salePrice, String str) {
        this.discountValue = bVar;
        this.flashSalePriceDetails = flashSalePrice;
        this.maxSaverPrice = maxSaverPrice;
        this.mrp = bVar2;
        this.offerApplied = dVar;
        this.offerPrice = bVar3;
        this.salePrice = salePrice;
        this.unitLevelPrice = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final FlashSalePrice getFlashSalePriceDetails() {
        return this.flashSalePriceDetails;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final MaxSaverPrice getMaxSaverPrice() {
        return this.maxSaverPrice;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final b getMrp() {
        return this.mrp;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final d getOfferApplied() {
        return this.offerApplied;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final b getOfferPrice() {
        return this.offerPrice;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.discountValue, fVar.discountValue) && Intrinsics.e(this.flashSalePriceDetails, fVar.flashSalePriceDetails) && Intrinsics.e(this.maxSaverPrice, fVar.maxSaverPrice) && Intrinsics.e(this.mrp, fVar.mrp) && Intrinsics.e(this.offerApplied, fVar.offerApplied) && Intrinsics.e(this.offerPrice, fVar.offerPrice) && Intrinsics.e(this.salePrice, fVar.salePrice) && Intrinsics.e(this.unitLevelPrice, fVar.unitLevelPrice);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final SalePrice getSalePrice() {
        return this.salePrice;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getUnitLevelPrice() {
        return this.unitLevelPrice;
    }

    public final int hashCode() {
        b bVar = this.discountValue;
        int iHashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        FlashSalePrice flashSalePrice = this.flashSalePriceDetails;
        int iHashCode2 = (iHashCode + (flashSalePrice == null ? 0 : flashSalePrice.hashCode())) * 31;
        MaxSaverPrice maxSaverPrice = this.maxSaverPrice;
        int iHashCode3 = (iHashCode2 + (maxSaverPrice == null ? 0 : maxSaverPrice.hashCode())) * 31;
        b bVar2 = this.mrp;
        int iHashCode4 = (iHashCode3 + (bVar2 == null ? 0 : bVar2.hashCode())) * 31;
        d dVar = this.offerApplied;
        int iHashCode5 = (iHashCode4 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        b bVar3 = this.offerPrice;
        int iHashCode6 = (iHashCode5 + (bVar3 == null ? 0 : bVar3.hashCode())) * 31;
        SalePrice salePrice = this.salePrice;
        int iHashCode7 = (iHashCode6 + (salePrice == null ? 0 : salePrice.hashCode())) * 31;
        String str = this.unitLevelPrice;
        return iHashCode7 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "PriceInfo(discountValue=" + this.discountValue + ", flashSalePriceDetails=" + this.flashSalePriceDetails + ", maxSaverPrice=" + this.maxSaverPrice + ", mrp=" + this.mrp + ", offerApplied=" + this.offerApplied + ", offerPrice=" + this.offerPrice + ", salePrice=" + this.salePrice + ", unitLevelPrice=" + this.unitLevelPrice + ")";
    }

    public f() {
        this(null, null, null, null, null, null, null, null);
    }
}
