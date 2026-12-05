package in.swiggy.android.tejas.im.feature.model.localinstamartitem;

import androidx.appcompat.widget.a1;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuPrice;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemPrice;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000254B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\b\u0010\fB\u0013\b\u0016\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eB=\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\b\u0010\u0013J'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001eJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\"J:\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b0\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b1\u0010\u001eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b3\u0010\"¨\u00066"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartPrice;", "", "", "mrp", "storePrice", "offerPrice", "Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartOfferApplied;", "offerApplied", "<init>", "(DDDLin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartOfferApplied;)V", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuPrice;", "price", "(Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuPrice;)V", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemPrice;", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemPrice;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IDDDLin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartOfferApplied;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartPrice;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()D", "component2", "component3", "component4", "()Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartOfferApplied;", "copy", "(DDDLin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartOfferApplied;)Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartPrice;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "getMrp", "getStorePrice", "getOfferPrice", "Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartOfferApplied;", "getOfferApplied", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class LocalInstamartPrice {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("mrp")
    private final double mrp;

    @SerializedName(PaymentConstants.OFFER_APPLIED)
    private final LocalInstamartOfferApplied offerApplied;

    @SerializedName("offer_price")
    private final double offerPrice;

    @SerializedName("store_price")
    private final double storePrice;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartPrice$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/localinstamartitem/LocalInstamartPrice;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return LocalInstamartPrice$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LocalInstamartPrice(InstamartItemPrice instamartItemPrice) {
        Double offerPrice;
        Double storePrice;
        Double mrp;
        double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double dDoubleValue2 = (instamartItemPrice == null || (mrp = instamartItemPrice.getMrp()) == null) ? 0.0d : mrp.doubleValue();
        double dDoubleValue3 = (instamartItemPrice == null || (storePrice = instamartItemPrice.getStorePrice()) == null) ? 0.0d : storePrice.doubleValue();
        if (instamartItemPrice != null && (offerPrice = instamartItemPrice.getOfferPrice()) != null) {
            dDoubleValue = offerPrice.doubleValue();
        }
        this(dDoubleValue2, dDoubleValue3, dDoubleValue, null);
    }

    public static /* synthetic */ LocalInstamartPrice copy$default(LocalInstamartPrice localInstamartPrice, double d2, double d3, double d4, LocalInstamartOfferApplied localInstamartOfferApplied, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = localInstamartPrice.mrp;
        }
        double d5 = d2;
        if ((i2 & 2) != 0) {
            d3 = localInstamartPrice.storePrice;
        }
        double d6 = d3;
        if ((i2 & 4) != 0) {
            d4 = localInstamartPrice.offerPrice;
        }
        double d7 = d4;
        if ((i2 & 8) != 0) {
            localInstamartOfferApplied = localInstamartPrice.offerApplied;
        }
        return localInstamartPrice.copy(d5, d6, d7, localInstamartOfferApplied);
    }

    public static final /* synthetic */ void write$Self$tejas(LocalInstamartPrice self, b output, SerialDescriptor serialDesc) {
        output.E(serialDesc, 0, self.mrp);
        output.E(serialDesc, 1, self.storePrice);
        output.E(serialDesc, 2, self.offerPrice);
        output.i(serialDesc, 3, LocalInstamartOfferApplied$$serializer.INSTANCE, self.offerApplied);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getMrp() {
        return this.mrp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getStorePrice() {
        return this.storePrice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getOfferPrice() {
        return this.offerPrice;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final LocalInstamartOfferApplied getOfferApplied() {
        return this.offerApplied;
    }

    @NotNull
    public final LocalInstamartPrice copy(double mrp, double storePrice, double offerPrice, LocalInstamartOfferApplied offerApplied) {
        return new LocalInstamartPrice(mrp, storePrice, offerPrice, offerApplied);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalInstamartPrice)) {
            return false;
        }
        LocalInstamartPrice localInstamartPrice = (LocalInstamartPrice) other;
        return Double.compare(this.mrp, localInstamartPrice.mrp) == 0 && Double.compare(this.storePrice, localInstamartPrice.storePrice) == 0 && Double.compare(this.offerPrice, localInstamartPrice.offerPrice) == 0 && Intrinsics.e(this.offerApplied, localInstamartPrice.offerApplied);
    }

    public final double getMrp() {
        return this.mrp;
    }

    public final LocalInstamartOfferApplied getOfferApplied() {
        return this.offerApplied;
    }

    public final double getOfferPrice() {
        return this.offerPrice;
    }

    public final double getStorePrice() {
        return this.storePrice;
    }

    public int hashCode() {
        int iB = a1.b(this.offerPrice, a1.b(this.storePrice, Double.hashCode(this.mrp) * 31, 31), 31);
        LocalInstamartOfferApplied localInstamartOfferApplied = this.offerApplied;
        return iB + (localInstamartOfferApplied == null ? 0 : localInstamartOfferApplied.hashCode());
    }

    @NotNull
    public String toString() {
        double d2 = this.mrp;
        double d3 = this.storePrice;
        double d4 = this.offerPrice;
        LocalInstamartOfferApplied localInstamartOfferApplied = this.offerApplied;
        StringBuilder sbP = a1.p("LocalInstamartPrice(mrp=", ", storePrice=", d2);
        sbP.append(d3);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbP, ", offerPrice=", d4, ", offerApplied=");
        sbP.append(localInstamartOfferApplied);
        sbP.append(")");
        return sbP.toString();
    }

    public /* synthetic */ LocalInstamartPrice(int i2, double d2, double d3, double d4, LocalInstamartOfferApplied localInstamartOfferApplied, u1 u1Var) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, LocalInstamartPrice$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.mrp = d2;
        this.storePrice = d3;
        this.offerPrice = d4;
        this.offerApplied = localInstamartOfferApplied;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocalInstamartPrice(@NotNull MartMenuPrice martMenuPrice) {
        this(martMenuPrice.getMrp(), martMenuPrice.getStorePrice(), martMenuPrice.getOfferPrice(), new LocalInstamartOfferApplied(martMenuPrice.getOfferApplied()));
        martMenuPrice.getClass();
    }

    public LocalInstamartPrice(double d2, double d3, double d4, LocalInstamartOfferApplied localInstamartOfferApplied) {
        this.mrp = d2;
        this.storePrice = d3;
        this.offerPrice = d4;
        this.offerApplied = localInstamartOfferApplied;
    }
}
