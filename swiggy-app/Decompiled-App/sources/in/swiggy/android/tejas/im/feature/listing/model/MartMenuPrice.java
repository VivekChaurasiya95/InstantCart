package in.swiggy.android.tejas.im.feature.listing.model;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.Serializable;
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
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB=\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ8\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010*\u001a\u0004\b,\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b-\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u001d¨\u00062"}, d2 = {"Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuPrice;", "Ljava/io/Serializable;", "", "mrp", "storePrice", "offerPrice", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuOfferApplied;", "offerApplied", "<init>", "(DDDLin/swiggy/android/tejas/im/feature/listing/model/MartMenuOfferApplied;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IDDDLin/swiggy/android/tejas/im/feature/listing/model/MartMenuOfferApplied;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuPrice;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()D", "component2", "component3", "component4", "()Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuOfferApplied;", "copy", "(DDDLin/swiggy/android/tejas/im/feature/listing/model/MartMenuOfferApplied;)Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuPrice;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "getMrp", "getStorePrice", "getOfferPrice", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuOfferApplied;", "getOfferApplied", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class MartMenuPrice implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("mrp_double")
    private final double mrp;

    @SerializedName(PaymentConstants.OFFER_APPLIED)
    @NotNull
    private final MartMenuOfferApplied offerApplied;

    @SerializedName("offer_price_double")
    private final double offerPrice;

    @SerializedName("store_price_double")
    private final double storePrice;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuPrice$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuPrice;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return MartMenuPrice$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ MartMenuPrice(int i2, double d2, double d3, double d4, MartMenuOfferApplied martMenuOfferApplied, u1 u1Var) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, MartMenuPrice$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.mrp = d2;
        this.storePrice = d3;
        this.offerPrice = d4;
        this.offerApplied = martMenuOfferApplied;
    }

    public static /* synthetic */ MartMenuPrice copy$default(MartMenuPrice martMenuPrice, double d2, double d3, double d4, MartMenuOfferApplied martMenuOfferApplied, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = martMenuPrice.mrp;
        }
        double d5 = d2;
        if ((i2 & 2) != 0) {
            d3 = martMenuPrice.storePrice;
        }
        double d6 = d3;
        if ((i2 & 4) != 0) {
            d4 = martMenuPrice.offerPrice;
        }
        double d7 = d4;
        if ((i2 & 8) != 0) {
            martMenuOfferApplied = martMenuPrice.offerApplied;
        }
        return martMenuPrice.copy(d5, d6, d7, martMenuOfferApplied);
    }

    public static final /* synthetic */ void write$Self$tejas(MartMenuPrice self, b output, SerialDescriptor serialDesc) {
        output.E(serialDesc, 0, self.mrp);
        output.E(serialDesc, 1, self.storePrice);
        output.E(serialDesc, 2, self.offerPrice);
        output.C(serialDesc, 3, MartMenuOfferApplied$$serializer.INSTANCE, self.offerApplied);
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

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MartMenuOfferApplied getOfferApplied() {
        return this.offerApplied;
    }

    @NotNull
    public final MartMenuPrice copy(double mrp, double storePrice, double offerPrice, @NotNull MartMenuOfferApplied offerApplied) {
        offerApplied.getClass();
        return new MartMenuPrice(mrp, storePrice, offerPrice, offerApplied);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MartMenuPrice)) {
            return false;
        }
        MartMenuPrice martMenuPrice = (MartMenuPrice) other;
        return Double.compare(this.mrp, martMenuPrice.mrp) == 0 && Double.compare(this.storePrice, martMenuPrice.storePrice) == 0 && Double.compare(this.offerPrice, martMenuPrice.offerPrice) == 0 && Intrinsics.e(this.offerApplied, martMenuPrice.offerApplied);
    }

    public final double getMrp() {
        return this.mrp;
    }

    @NotNull
    public final MartMenuOfferApplied getOfferApplied() {
        return this.offerApplied;
    }

    public final double getOfferPrice() {
        return this.offerPrice;
    }

    public final double getStorePrice() {
        return this.storePrice;
    }

    public int hashCode() {
        return this.offerApplied.hashCode() + a1.b(this.offerPrice, a1.b(this.storePrice, Double.hashCode(this.mrp) * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        double d2 = this.mrp;
        double d3 = this.storePrice;
        double d4 = this.offerPrice;
        MartMenuOfferApplied martMenuOfferApplied = this.offerApplied;
        StringBuilder sbP = a1.p("MartMenuPrice(mrp=", ", storePrice=", d2);
        sbP.append(d3);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sbP, ", offerPrice=", d4, ", offerApplied=");
        sbP.append(martMenuOfferApplied);
        sbP.append(")");
        return sbP.toString();
    }

    public MartMenuPrice(double d2, double d3, double d4, @NotNull MartMenuOfferApplied martMenuOfferApplied) {
        martMenuOfferApplied.getClass();
        this.mrp = d2;
        this.storePrice = d3;
        this.offerPrice = d4;
        this.offerApplied = martMenuOfferApplied;
    }
}
