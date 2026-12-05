package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferInfoV3;", "", "vendorOffer", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferPresentationV2;", "couponOffer", "paymentOffer", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferPresentationV2;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferPresentationV2;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferPresentationV2;)V", "getVendorOffer", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferPresentationV2;", "getCouponOffer", "getPaymentOffer", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class LocalOfferInfoV3 {
    private final LocalOfferPresentationV2 couponOffer;
    private final LocalOfferPresentationV2 paymentOffer;
    private final LocalOfferPresentationV2 vendorOffer;

    public /* synthetic */ LocalOfferInfoV3(LocalOfferPresentationV2 localOfferPresentationV2, LocalOfferPresentationV2 localOfferPresentationV3, LocalOfferPresentationV2 localOfferPresentationV4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : localOfferPresentationV2, (i2 & 2) != 0 ? null : localOfferPresentationV3, (i2 & 4) != 0 ? null : localOfferPresentationV4);
    }

    public static /* synthetic */ LocalOfferInfoV3 copy$default(LocalOfferInfoV3 localOfferInfoV3, LocalOfferPresentationV2 localOfferPresentationV2, LocalOfferPresentationV2 localOfferPresentationV3, LocalOfferPresentationV2 localOfferPresentationV4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            localOfferPresentationV2 = localOfferInfoV3.vendorOffer;
        }
        if ((i2 & 2) != 0) {
            localOfferPresentationV3 = localOfferInfoV3.couponOffer;
        }
        if ((i2 & 4) != 0) {
            localOfferPresentationV4 = localOfferInfoV3.paymentOffer;
        }
        return localOfferInfoV3.copy(localOfferPresentationV2, localOfferPresentationV3, localOfferPresentationV4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalOfferPresentationV2 getVendorOffer() {
        return this.vendorOffer;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalOfferPresentationV2 getCouponOffer() {
        return this.couponOffer;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalOfferPresentationV2 getPaymentOffer() {
        return this.paymentOffer;
    }

    @NotNull
    public final LocalOfferInfoV3 copy(LocalOfferPresentationV2 vendorOffer, LocalOfferPresentationV2 couponOffer, LocalOfferPresentationV2 paymentOffer) {
        return new LocalOfferInfoV3(vendorOffer, couponOffer, paymentOffer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalOfferInfoV3)) {
            return false;
        }
        LocalOfferInfoV3 localOfferInfoV3 = (LocalOfferInfoV3) other;
        return Intrinsics.e(this.vendorOffer, localOfferInfoV3.vendorOffer) && Intrinsics.e(this.couponOffer, localOfferInfoV3.couponOffer) && Intrinsics.e(this.paymentOffer, localOfferInfoV3.paymentOffer);
    }

    public final LocalOfferPresentationV2 getCouponOffer() {
        return this.couponOffer;
    }

    public final LocalOfferPresentationV2 getPaymentOffer() {
        return this.paymentOffer;
    }

    public final LocalOfferPresentationV2 getVendorOffer() {
        return this.vendorOffer;
    }

    public int hashCode() {
        LocalOfferPresentationV2 localOfferPresentationV2 = this.vendorOffer;
        int iHashCode = (localOfferPresentationV2 == null ? 0 : localOfferPresentationV2.hashCode()) * 31;
        LocalOfferPresentationV2 localOfferPresentationV3 = this.couponOffer;
        int iHashCode2 = (iHashCode + (localOfferPresentationV3 == null ? 0 : localOfferPresentationV3.hashCode())) * 31;
        LocalOfferPresentationV2 localOfferPresentationV4 = this.paymentOffer;
        return iHashCode2 + (localOfferPresentationV4 != null ? localOfferPresentationV4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LocalOfferInfoV3(vendorOffer=" + this.vendorOffer + ", couponOffer=" + this.couponOffer + ", paymentOffer=" + this.paymentOffer + ")";
    }

    public LocalOfferInfoV3(LocalOfferPresentationV2 localOfferPresentationV2, LocalOfferPresentationV2 localOfferPresentationV3, LocalOfferPresentationV2 localOfferPresentationV4) {
        this.vendorOffer = localOfferPresentationV2;
        this.couponOffer = localOfferPresentationV3;
        this.paymentOffer = localOfferPresentationV4;
    }

    public LocalOfferInfoV3() {
        this(null, null, null, 7, null);
    }
}
