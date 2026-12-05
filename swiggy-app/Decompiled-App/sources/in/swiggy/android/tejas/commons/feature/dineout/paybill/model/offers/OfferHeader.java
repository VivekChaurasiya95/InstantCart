package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.offers;

import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/offers/OfferHeader;", "", "default", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "expired", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;)V", "getDefault", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getExpired", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class OfferHeader {
    private final TextInfoV2 default;
    private final TextInfoV2 expired;

    public OfferHeader(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3) {
        this.default = textInfoV2;
        this.expired = textInfoV3;
    }

    public static /* synthetic */ OfferHeader copy$default(OfferHeader offerHeader, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = offerHeader.default;
        }
        if ((i2 & 2) != 0) {
            textInfoV3 = offerHeader.expired;
        }
        return offerHeader.copy(textInfoV2, textInfoV3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getDefault() {
        return this.default;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getExpired() {
        return this.expired;
    }

    @NotNull
    public final OfferHeader copy(TextInfoV2 textInfoV2, TextInfoV2 expired) {
        return new OfferHeader(textInfoV2, expired);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferHeader)) {
            return false;
        }
        OfferHeader offerHeader = (OfferHeader) other;
        return Intrinsics.e(this.default, offerHeader.default) && Intrinsics.e(this.expired, offerHeader.expired);
    }

    public final TextInfoV2 getDefault() {
        return this.default;
    }

    public final TextInfoV2 getExpired() {
        return this.expired;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.default;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        TextInfoV2 textInfoV3 = this.expired;
        return iHashCode + (textInfoV3 != null ? textInfoV3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OfferHeader(default=" + this.default + ", expired=" + this.expired + ")";
    }
}
