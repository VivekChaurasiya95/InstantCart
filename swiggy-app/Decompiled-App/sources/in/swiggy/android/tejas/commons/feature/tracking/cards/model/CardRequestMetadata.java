package in.swiggy.android.tejas.commons.feature.tracking.cards.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/CardRequestMetadata;", "", "shownCount", "", "ctaClickCount", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getShownCount", "()Ljava/lang/Integer;", "setShownCount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCtaClickCount", "setCtaClickCount", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/CardRequestMetadata;", "equals", "", "other", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CardRequestMetadata {

    @SerializedName("cta_count")
    private Integer ctaClickCount;

    @SerializedName("seen_count")
    private Integer shownCount;

    public /* synthetic */ CardRequestMetadata(Integer num, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : num, (i2 & 2) != 0 ? 0 : num2);
    }

    public static /* synthetic */ CardRequestMetadata copy$default(CardRequestMetadata cardRequestMetadata, Integer num, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = cardRequestMetadata.shownCount;
        }
        if ((i2 & 2) != 0) {
            num2 = cardRequestMetadata.ctaClickCount;
        }
        return cardRequestMetadata.copy(num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getShownCount() {
        return this.shownCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getCtaClickCount() {
        return this.ctaClickCount;
    }

    @NotNull
    public final CardRequestMetadata copy(Integer shownCount, Integer ctaClickCount) {
        return new CardRequestMetadata(shownCount, ctaClickCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardRequestMetadata)) {
            return false;
        }
        CardRequestMetadata cardRequestMetadata = (CardRequestMetadata) other;
        return Intrinsics.e(this.shownCount, cardRequestMetadata.shownCount) && Intrinsics.e(this.ctaClickCount, cardRequestMetadata.ctaClickCount);
    }

    public final Integer getCtaClickCount() {
        return this.ctaClickCount;
    }

    public final Integer getShownCount() {
        return this.shownCount;
    }

    public int hashCode() {
        Integer num = this.shownCount;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.ctaClickCount;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final void setCtaClickCount(Integer num) {
        this.ctaClickCount = num;
    }

    public final void setShownCount(Integer num) {
        this.shownCount = num;
    }

    @NotNull
    public String toString() {
        return "CardRequestMetadata(shownCount=" + this.shownCount + ", ctaClickCount=" + this.ctaClickCount + ")";
    }

    public CardRequestMetadata(Integer num, Integer num2) {
        this.shownCount = num;
        this.ctaClickCount = num2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CardRequestMetadata() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
