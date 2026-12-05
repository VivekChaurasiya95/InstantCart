package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import androidx.compose.ui.unit.a;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0018\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0002CBBY\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eB_\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJb\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b!\u0010\u0018J\u0010\u0010\"\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&J'\u0010/\u001a\u00020,2\u0006\u0010'\u001a\u00020\u00002\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*H\u0001¢\u0006\u0004\b-\u0010.R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u00100\u0012\u0004\b2\u00103\u001a\u0004\b1\u0010\u0015R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u00100\u0012\u0004\b5\u00103\u001a\u0004\b4\u0010\u0015R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u00106\u0012\u0004\b8\u00103\u001a\u0004\b7\u0010\u0018R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00100\u0012\u0004\b:\u00103\u001a\u0004\b9\u0010\u0015R\"\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00106\u0012\u0004\b<\u00103\u001a\u0004\b;\u0010\u0018R \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010=\u0012\u0004\b>\u00103\u001a\u0004\b\n\u0010\u001cR\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010?\u0012\u0004\bA\u00103\u001a\u0004\b@\u0010\u001e¨\u0006D"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemPrice;", "", "", "mrp", "storePrice", "", FirebaseAnalytics.Param.CURRENCY, "offerPrice", "unitLevelPrice", "", "isVmPrice", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartFlashSalePriceDetails;", "flashSalePriceDetails", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;ZLin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartFlashSalePriceDetails;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;ZLin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartFlashSalePriceDetails;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/Double;", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "()Z", "component7", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartFlashSalePriceDetails;", "copy", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;ZLin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartFlashSalePriceDetails;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemPrice;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemPrice;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/Double;", "getMrp", "getMrp$annotations", "()V", "getStorePrice", "getStorePrice$annotations", "Ljava/lang/String;", "getCurrency", "getCurrency$annotations", "getOfferPrice", "getOfferPrice$annotations", "getUnitLevelPrice", "getUnitLevelPrice$annotations", "Z", "isVmPrice$annotations", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartFlashSalePriceDetails;", "getFlashSalePriceDetails", "getFlashSalePriceDetails$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstamartItemPrice {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName(FirebaseAnalytics.Param.CURRENCY)
    private final String currency;

    @SerializedName("flash_sale_price_details")
    private final InstamartFlashSalePriceDetails flashSalePriceDetails;

    @SerializedName("is_vm_price")
    private final boolean isVmPrice;

    @SerializedName("mrp")
    private final Double mrp;

    @SerializedName("offer_price")
    private final Double offerPrice;

    @SerializedName("store_price")
    private final Double storePrice;

    @SerializedName("unit_level_price")
    private final String unitLevelPrice;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemPrice$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemPrice;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return InstamartItemPrice$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ InstamartItemPrice(int i2, Double d2, Double d3, String str, Double d4, String str2, boolean z, InstamartFlashSalePriceDetails instamartFlashSalePriceDetails, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.mrp = null;
        } else {
            this.mrp = d2;
        }
        if ((i2 & 2) == 0) {
            this.storePrice = null;
        } else {
            this.storePrice = d3;
        }
        if ((i2 & 4) == 0) {
            this.currency = null;
        } else {
            this.currency = str;
        }
        if ((i2 & 8) == 0) {
            this.offerPrice = null;
        } else {
            this.offerPrice = d4;
        }
        if ((i2 & 16) == 0) {
            this.unitLevelPrice = null;
        } else {
            this.unitLevelPrice = str2;
        }
        if ((i2 & 32) == 0) {
            this.isVmPrice = false;
        } else {
            this.isVmPrice = z;
        }
        if ((i2 & 64) == 0) {
            this.flashSalePriceDetails = null;
        } else {
            this.flashSalePriceDetails = instamartFlashSalePriceDetails;
        }
    }

    public static /* synthetic */ InstamartItemPrice copy$default(InstamartItemPrice instamartItemPrice, Double d2, Double d3, String str, Double d4, String str2, boolean z, InstamartFlashSalePriceDetails instamartFlashSalePriceDetails, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = instamartItemPrice.mrp;
        }
        if ((i2 & 2) != 0) {
            d3 = instamartItemPrice.storePrice;
        }
        if ((i2 & 4) != 0) {
            str = instamartItemPrice.currency;
        }
        if ((i2 & 8) != 0) {
            d4 = instamartItemPrice.offerPrice;
        }
        if ((i2 & 16) != 0) {
            str2 = instamartItemPrice.unitLevelPrice;
        }
        if ((i2 & 32) != 0) {
            z = instamartItemPrice.isVmPrice;
        }
        if ((i2 & 64) != 0) {
            instamartFlashSalePriceDetails = instamartItemPrice.flashSalePriceDetails;
        }
        boolean z2 = z;
        InstamartFlashSalePriceDetails instamartFlashSalePriceDetails2 = instamartFlashSalePriceDetails;
        String str3 = str2;
        String str4 = str;
        return instamartItemPrice.copy(d2, d3, str4, d4, str3, z2, instamartFlashSalePriceDetails2);
    }

    public static /* synthetic */ void getCurrency$annotations() {
    }

    public static /* synthetic */ void getFlashSalePriceDetails$annotations() {
    }

    public static /* synthetic */ void getMrp$annotations() {
    }

    public static /* synthetic */ void getOfferPrice$annotations() {
    }

    public static /* synthetic */ void getStorePrice$annotations() {
    }

    public static /* synthetic */ void getUnitLevelPrice$annotations() {
    }

    public static /* synthetic */ void isVmPrice$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(InstamartItemPrice self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.mrp != null) {
            output.i(serialDesc, 0, x.f88583a, self.mrp);
        }
        if (output.o(serialDesc) || self.storePrice != null) {
            output.i(serialDesc, 1, x.f88583a, self.storePrice);
        }
        if (output.o(serialDesc) || self.currency != null) {
            output.i(serialDesc, 2, z1.f88597a, self.currency);
        }
        if (output.o(serialDesc) || self.offerPrice != null) {
            output.i(serialDesc, 3, x.f88583a, self.offerPrice);
        }
        if (output.o(serialDesc) || self.unitLevelPrice != null) {
            output.i(serialDesc, 4, z1.f88597a, self.unitLevelPrice);
        }
        if (output.o(serialDesc) || self.isVmPrice) {
            output.y(serialDesc, 5, self.isVmPrice);
        }
        if (!output.o(serialDesc) && self.flashSalePriceDetails == null) {
            return;
        }
        output.i(serialDesc, 6, InstamartFlashSalePriceDetails$$serializer.INSTANCE, self.flashSalePriceDetails);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getMrp() {
        return this.mrp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getStorePrice() {
        return this.storePrice;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getOfferPrice() {
        return this.offerPrice;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUnitLevelPrice() {
        return this.unitLevelPrice;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsVmPrice() {
        return this.isVmPrice;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final InstamartFlashSalePriceDetails getFlashSalePriceDetails() {
        return this.flashSalePriceDetails;
    }

    @NotNull
    public final InstamartItemPrice copy(Double mrp, Double storePrice, String currency, Double offerPrice, String unitLevelPrice, boolean isVmPrice, InstamartFlashSalePriceDetails flashSalePriceDetails) {
        return new InstamartItemPrice(mrp, storePrice, currency, offerPrice, unitLevelPrice, isVmPrice, flashSalePriceDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstamartItemPrice)) {
            return false;
        }
        InstamartItemPrice instamartItemPrice = (InstamartItemPrice) other;
        return Intrinsics.e(this.mrp, instamartItemPrice.mrp) && Intrinsics.e(this.storePrice, instamartItemPrice.storePrice) && Intrinsics.e(this.currency, instamartItemPrice.currency) && Intrinsics.e(this.offerPrice, instamartItemPrice.offerPrice) && Intrinsics.e(this.unitLevelPrice, instamartItemPrice.unitLevelPrice) && this.isVmPrice == instamartItemPrice.isVmPrice && Intrinsics.e(this.flashSalePriceDetails, instamartItemPrice.flashSalePriceDetails);
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final InstamartFlashSalePriceDetails getFlashSalePriceDetails() {
        return this.flashSalePriceDetails;
    }

    public final Double getMrp() {
        return this.mrp;
    }

    public final Double getOfferPrice() {
        return this.offerPrice;
    }

    public final Double getStorePrice() {
        return this.storePrice;
    }

    public final String getUnitLevelPrice() {
        return this.unitLevelPrice;
    }

    public int hashCode() {
        Double d2 = this.mrp;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        Double d3 = this.storePrice;
        int iHashCode2 = (iHashCode + (d3 == null ? 0 : d3.hashCode())) * 31;
        String str = this.currency;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Double d4 = this.offerPrice;
        int iHashCode4 = (iHashCode3 + (d4 == null ? 0 : d4.hashCode())) * 31;
        String str2 = this.unitLevelPrice;
        int iC = w.c((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.isVmPrice);
        InstamartFlashSalePriceDetails instamartFlashSalePriceDetails = this.flashSalePriceDetails;
        return iC + (instamartFlashSalePriceDetails != null ? instamartFlashSalePriceDetails.hashCode() : 0);
    }

    public final boolean isVmPrice() {
        return this.isVmPrice;
    }

    @NotNull
    public String toString() {
        Double d2 = this.mrp;
        Double d3 = this.storePrice;
        String str = this.currency;
        Double d4 = this.offerPrice;
        String str2 = this.unitLevelPrice;
        boolean z = this.isVmPrice;
        InstamartFlashSalePriceDetails instamartFlashSalePriceDetails = this.flashSalePriceDetails;
        StringBuilder sb = new StringBuilder("InstamartItemPrice(mrp=");
        sb.append(d2);
        sb.append(", storePrice=");
        sb.append(d3);
        sb.append(", currency=");
        sb.append(str);
        sb.append(", offerPrice=");
        sb.append(d4);
        sb.append(", unitLevelPrice=");
        a.A(sb, str2, ", isVmPrice=", z, ", flashSalePriceDetails=");
        sb.append(instamartFlashSalePriceDetails);
        sb.append(")");
        return sb.toString();
    }

    public InstamartItemPrice() {
        this((Double) null, (Double) null, (String) null, (Double) null, (String) null, false, (InstamartFlashSalePriceDetails) null, 127, (DefaultConstructorMarker) null);
    }

    public InstamartItemPrice(Double d2, Double d3, String str, Double d4, String str2, boolean z, InstamartFlashSalePriceDetails instamartFlashSalePriceDetails) {
        this.mrp = d2;
        this.storePrice = d3;
        this.currency = str;
        this.offerPrice = d4;
        this.unitLevelPrice = str2;
        this.isVmPrice = z;
        this.flashSalePriceDetails = instamartFlashSalePriceDetails;
    }

    public /* synthetic */ InstamartItemPrice(Double d2, Double d3, String str, Double d4, String str2, boolean z, InstamartFlashSalePriceDetails instamartFlashSalePriceDetails, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : d2, (i2 & 2) != 0 ? null : d3, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : d4, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? null : instamartFlashSalePriceDetails);
    }
}
