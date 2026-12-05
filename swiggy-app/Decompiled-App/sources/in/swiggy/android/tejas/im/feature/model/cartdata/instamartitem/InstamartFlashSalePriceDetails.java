package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import androidx.appcompat.widget.a1;
import com.google.android.gms.internal.mlkit_genai_prompt.a;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000287B=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bBG\b\u0010\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\n\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0010\u0010\u001f\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 JF\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010\u001cJ\u0010\u0010$\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b$\u0010 J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010)\u0012\u0004\b+\u0010,\u001a\u0004\b*\u0010\u001aR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010-\u0012\u0004\b/\u0010,\u001a\u0004\b.\u0010\u001cR \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010)\u0012\u0004\b1\u0010,\u001a\u0004\b0\u0010\u001aR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010-\u0012\u0004\b3\u0010,\u001a\u0004\b2\u0010\u001cR \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00104\u0012\u0004\b6\u0010,\u001a\u0004\b5\u0010 ¨\u00069"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartFlashSalePriceDetails;", "", "", "flashSalePrice", "", "itemSubText", "nonFlashSalePrice", "redemptionLimitExceededMessage", "", "redemptionUnits", "<init>", "(DLjava/lang/String;DLjava/lang/String;I)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IDLjava/lang/String;DLjava/lang/String;ILkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartFlashSalePriceDetails;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()D", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()I", "copy", "(DLjava/lang/String;DLjava/lang/String;I)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartFlashSalePriceDetails;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "getFlashSalePrice", "getFlashSalePrice$annotations", "()V", "Ljava/lang/String;", "getItemSubText", "getItemSubText$annotations", "getNonFlashSalePrice", "getNonFlashSalePrice$annotations", "getRedemptionLimitExceededMessage", "getRedemptionLimitExceededMessage$annotations", "I", "getRedemptionUnits", "getRedemptionUnits$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstamartFlashSalePriceDetails {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("flash_sale_price")
    private final double flashSalePrice;

    @SerializedName("item_sub_text")
    private final String itemSubText;

    @SerializedName("non_flash_sale_price")
    private final double nonFlashSalePrice;

    @SerializedName("redemption_limit_exceeded_message")
    private final String redemptionLimitExceededMessage;

    @SerializedName("redemption_units")
    private final int redemptionUnits;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartFlashSalePriceDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartFlashSalePriceDetails;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return InstamartFlashSalePriceDetails$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ InstamartFlashSalePriceDetails(int i2, double d2, String str, double d3, String str2, int i3, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.flashSalePrice = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            this.flashSalePrice = d2;
        }
        if ((i2 & 2) == 0) {
            this.itemSubText = null;
        } else {
            this.itemSubText = str;
        }
        if ((i2 & 4) == 0) {
            this.nonFlashSalePrice = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            this.nonFlashSalePrice = d3;
        }
        if ((i2 & 8) == 0) {
            this.redemptionLimitExceededMessage = null;
        } else {
            this.redemptionLimitExceededMessage = str2;
        }
        if ((i2 & 16) == 0) {
            this.redemptionUnits = 0;
        } else {
            this.redemptionUnits = i3;
        }
    }

    public static /* synthetic */ InstamartFlashSalePriceDetails copy$default(InstamartFlashSalePriceDetails instamartFlashSalePriceDetails, double d2, String str, double d3, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            d2 = instamartFlashSalePriceDetails.flashSalePrice;
        }
        double d4 = d2;
        if ((i3 & 2) != 0) {
            str = instamartFlashSalePriceDetails.itemSubText;
        }
        String str3 = str;
        if ((i3 & 4) != 0) {
            d3 = instamartFlashSalePriceDetails.nonFlashSalePrice;
        }
        double d5 = d3;
        if ((i3 & 8) != 0) {
            str2 = instamartFlashSalePriceDetails.redemptionLimitExceededMessage;
        }
        String str4 = str2;
        if ((i3 & 16) != 0) {
            i2 = instamartFlashSalePriceDetails.redemptionUnits;
        }
        return instamartFlashSalePriceDetails.copy(d4, str3, d5, str4, i2);
    }

    public static /* synthetic */ void getFlashSalePrice$annotations() {
    }

    public static /* synthetic */ void getItemSubText$annotations() {
    }

    public static /* synthetic */ void getNonFlashSalePrice$annotations() {
    }

    public static /* synthetic */ void getRedemptionLimitExceededMessage$annotations() {
    }

    public static /* synthetic */ void getRedemptionUnits$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(InstamartFlashSalePriceDetails self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || Double.compare(self.flashSalePrice, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) != 0) {
            output.E(serialDesc, 0, self.flashSalePrice);
        }
        if (output.o(serialDesc) || self.itemSubText != null) {
            output.i(serialDesc, 1, z1.f88597a, self.itemSubText);
        }
        if (output.o(serialDesc) || Double.compare(self.nonFlashSalePrice, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) != 0) {
            output.E(serialDesc, 2, self.nonFlashSalePrice);
        }
        if (output.o(serialDesc) || self.redemptionLimitExceededMessage != null) {
            output.i(serialDesc, 3, z1.f88597a, self.redemptionLimitExceededMessage);
        }
        if (!output.o(serialDesc) && self.redemptionUnits == 0) {
            return;
        }
        output.u(4, self.redemptionUnits, serialDesc);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getFlashSalePrice() {
        return this.flashSalePrice;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemSubText() {
        return this.itemSubText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getNonFlashSalePrice() {
        return this.nonFlashSalePrice;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRedemptionLimitExceededMessage() {
        return this.redemptionLimitExceededMessage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRedemptionUnits() {
        return this.redemptionUnits;
    }

    @NotNull
    public final InstamartFlashSalePriceDetails copy(double flashSalePrice, String itemSubText, double nonFlashSalePrice, String redemptionLimitExceededMessage, int redemptionUnits) {
        return new InstamartFlashSalePriceDetails(flashSalePrice, itemSubText, nonFlashSalePrice, redemptionLimitExceededMessage, redemptionUnits);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstamartFlashSalePriceDetails)) {
            return false;
        }
        InstamartFlashSalePriceDetails instamartFlashSalePriceDetails = (InstamartFlashSalePriceDetails) other;
        return Double.compare(this.flashSalePrice, instamartFlashSalePriceDetails.flashSalePrice) == 0 && Intrinsics.e(this.itemSubText, instamartFlashSalePriceDetails.itemSubText) && Double.compare(this.nonFlashSalePrice, instamartFlashSalePriceDetails.nonFlashSalePrice) == 0 && Intrinsics.e(this.redemptionLimitExceededMessage, instamartFlashSalePriceDetails.redemptionLimitExceededMessage) && this.redemptionUnits == instamartFlashSalePriceDetails.redemptionUnits;
    }

    public final double getFlashSalePrice() {
        return this.flashSalePrice;
    }

    public final String getItemSubText() {
        return this.itemSubText;
    }

    public final double getNonFlashSalePrice() {
        return this.nonFlashSalePrice;
    }

    public final String getRedemptionLimitExceededMessage() {
        return this.redemptionLimitExceededMessage;
    }

    public final int getRedemptionUnits() {
        return this.redemptionUnits;
    }

    public int hashCode() {
        int iHashCode = Double.hashCode(this.flashSalePrice) * 31;
        String str = this.itemSubText;
        int iB = a1.b(this.nonFlashSalePrice, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
        String str2 = this.redemptionLimitExceededMessage;
        return Integer.hashCode(this.redemptionUnits) + ((iB + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        double d2 = this.flashSalePrice;
        String str = this.itemSubText;
        double d3 = this.nonFlashSalePrice;
        String str2 = this.redemptionLimitExceededMessage;
        int i2 = this.redemptionUnits;
        StringBuilder sb = new StringBuilder("InstamartFlashSalePriceDetails(flashSalePrice=");
        sb.append(d2);
        sb.append(", itemSubText=");
        sb.append(str);
        a.p(sb, ", nonFlashSalePrice=", d3, ", redemptionLimitExceededMessage=");
        sb.append(str2);
        sb.append(", redemptionUnits=");
        sb.append(i2);
        sb.append(")");
        return sb.toString();
    }

    public InstamartFlashSalePriceDetails(double d2, String str, double d3, String str2, int i2) {
        this.flashSalePrice = d2;
        this.itemSubText = str;
        this.nonFlashSalePrice = d3;
        this.redemptionLimitExceededMessage = str2;
        this.redemptionUnits = i2;
    }

    public InstamartFlashSalePriceDetails() {
        this(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, (String) null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, (String) null, 0, 31, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ InstamartFlashSalePriceDetails(double d2, String str, double d3, String str2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0.0d : d2, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? 0.0d : d3, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? 0 : i2);
    }
}
