package in.swiggy.android.tejas.im.feature.model.cartdata;

import androidx.camera.camera2.internal.l;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.im.feature.listing.model.a;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000221B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tB;\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J4\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010(\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010\u0019R&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010,\u0012\u0004\b.\u0010+\u001a\u0004\b-\u0010\u001bR \u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010(\u0012\u0004\b0\u0010+\u001a\u0004\b/\u0010\u0019¨\u00063"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/BillDetails;", "", "", "price", "", "Lin/swiggy/android/tejas/im/feature/model/cartdata/ImCartItemDiscount;", "discounts", "totalCost", "<init>", "(DLjava/util/List;D)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IDLjava/util/List;DLkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/BillDetails;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()D", "component2", "()Ljava/util/List;", "component3", "copy", "(DLjava/util/List;D)Lin/swiggy/android/tejas/im/feature/model/cartdata/BillDetails;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "getPrice", "getPrice$annotations", "()V", "Ljava/util/List;", "getDiscounts", "getDiscounts$annotations", "getTotalCost", "getTotalCost$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class BillDetails {

    @SerializedName("discounts")
    @NotNull
    private final List<ImCartItemDiscount> discounts;

    @SerializedName("itemPrice")
    private final double price;

    @SerializedName("totalCost")
    private final double totalCost;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a(1)), null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/BillDetails$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/BillDetails;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return BillDetails$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public BillDetails(int i2, double d2, List list, double d3, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.price = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            this.price = d2;
        }
        if ((i2 & 2) == 0) {
            this.discounts = EmptyList.f87280a;
        } else {
            this.discounts = list;
        }
        if ((i2 & 4) == 0) {
            this.totalCost = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        } else {
            this.totalCost = d3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(ImCartItemDiscount$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BillDetails copy$default(BillDetails billDetails, double d2, List list, double d3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = billDetails.price;
        }
        double d4 = d2;
        if ((i2 & 2) != 0) {
            list = billDetails.discounts;
        }
        List list2 = list;
        if ((i2 & 4) != 0) {
            d3 = billDetails.totalCost;
        }
        return billDetails.copy(d4, list2, d3);
    }

    public static /* synthetic */ void getDiscounts$annotations() {
    }

    public static /* synthetic */ void getPrice$annotations() {
    }

    public static /* synthetic */ void getTotalCost$annotations() {
    }

    public static final void write$Self$tejas(BillDetails self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (output.o(serialDesc) || Double.compare(self.price, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) != 0) {
            output.E(serialDesc, 0, self.price);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.discounts, EmptyList.f87280a)) {
            output.C(serialDesc, 1, lazyArr[1].getF87262a(), self.discounts);
        }
        if (!output.o(serialDesc) && Double.compare(self.totalCost, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) == 0) {
            return;
        }
        output.E(serialDesc, 2, self.totalCost);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    @NotNull
    public final List<ImCartItemDiscount> component2() {
        return this.discounts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getTotalCost() {
        return this.totalCost;
    }

    @NotNull
    public final BillDetails copy(double price, @NotNull List<ImCartItemDiscount> discounts, double totalCost) {
        discounts.getClass();
        return new BillDetails(price, discounts, totalCost);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillDetails)) {
            return false;
        }
        BillDetails billDetails = (BillDetails) other;
        return Double.compare(this.price, billDetails.price) == 0 && Intrinsics.e(this.discounts, billDetails.discounts) && Double.compare(this.totalCost, billDetails.totalCost) == 0;
    }

    @NotNull
    public final List<ImCartItemDiscount> getDiscounts() {
        return this.discounts;
    }

    public final double getPrice() {
        return this.price;
    }

    public final double getTotalCost() {
        return this.totalCost;
    }

    public int hashCode() {
        return Double.hashCode(this.totalCost) + l.d(Double.hashCode(this.price) * 31, 31, this.discounts);
    }

    @NotNull
    public String toString() {
        return "BillDetails(price=" + this.price + ", discounts=" + this.discounts + ", totalCost=" + this.totalCost + ")";
    }

    public BillDetails(double d2, @NotNull List<ImCartItemDiscount> list, double d3) {
        list.getClass();
        this.price = d2;
        this.discounts = list;
        this.totalCost = d3;
    }

    public BillDetails() {
        this(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, (List) null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 7, (DefaultConstructorMarker) null);
    }

    public BillDetails(double d2, List list, double d3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0d : d2, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? 0.0d : d3);
    }
}
