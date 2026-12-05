package in.swiggy.android.tejas.im.feature.model.cartdata;

import com.google.gson.annotations.SerializedName;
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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002-,B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010%\u0012\u0004\b'\u0010(\u001a\u0004\b&\u0010\u0017R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010)\u0012\u0004\b+\u0010(\u001a\u0004\b*\u0010\u0019¨\u0006."}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/BillItem;", "", "Lin/swiggy/android/tejas/im/feature/model/cartdata/BillItemDetails;", "item", "Lin/swiggy/android/tejas/im/feature/model/cartdata/BillDetails;", "bill", "<init>", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/BillItemDetails;Lin/swiggy/android/tejas/im/feature/model/cartdata/BillDetails;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILin/swiggy/android/tejas/im/feature/model/cartdata/BillItemDetails;Lin/swiggy/android/tejas/im/feature/model/cartdata/BillDetails;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/BillItem;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/BillItemDetails;", "component2", "()Lin/swiggy/android/tejas/im/feature/model/cartdata/BillDetails;", "copy", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/BillItemDetails;Lin/swiggy/android/tejas/im/feature/model/cartdata/BillDetails;)Lin/swiggy/android/tejas/im/feature/model/cartdata/BillItem;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/tejas/im/feature/model/cartdata/BillItemDetails;", "getItem", "getItem$annotations", "()V", "Lin/swiggy/android/tejas/im/feature/model/cartdata/BillDetails;", "getBill", "getBill$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class BillItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("bill")
    @NotNull
    private final BillDetails bill;

    @SerializedName("item")
    @NotNull
    private final BillItemDetails item;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/BillItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/BillItem;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return BillItem$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ BillItem(int i2, BillItemDetails billItemDetails, BillDetails billDetails, u1 u1Var) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, BillItem$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.item = billItemDetails;
        this.bill = billDetails;
    }

    public static /* synthetic */ BillItem copy$default(BillItem billItem, BillItemDetails billItemDetails, BillDetails billDetails, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            billItemDetails = billItem.item;
        }
        if ((i2 & 2) != 0) {
            billDetails = billItem.bill;
        }
        return billItem.copy(billItemDetails, billDetails);
    }

    public static /* synthetic */ void getBill$annotations() {
    }

    public static /* synthetic */ void getItem$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(BillItem self, b output, SerialDescriptor serialDesc) {
        output.C(serialDesc, 0, BillItemDetails$$serializer.INSTANCE, self.item);
        output.C(serialDesc, 1, BillDetails$$serializer.INSTANCE, self.bill);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BillItemDetails getItem() {
        return this.item;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BillDetails getBill() {
        return this.bill;
    }

    @NotNull
    public final BillItem copy(@NotNull BillItemDetails item, @NotNull BillDetails bill) {
        item.getClass();
        bill.getClass();
        return new BillItem(item, bill);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillItem)) {
            return false;
        }
        BillItem billItem = (BillItem) other;
        return Intrinsics.e(this.item, billItem.item) && Intrinsics.e(this.bill, billItem.bill);
    }

    @NotNull
    public final BillDetails getBill() {
        return this.bill;
    }

    @NotNull
    public final BillItemDetails getItem() {
        return this.item;
    }

    public int hashCode() {
        return this.bill.hashCode() + (this.item.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "BillItem(item=" + this.item + ", bill=" + this.bill + ")";
    }

    public BillItem(@NotNull BillItemDetails billItemDetails, @NotNull BillDetails billDetails) {
        billItemDetails.getClass();
        billDetails.getClass();
        this.item = billItemDetails;
        this.bill = billDetails;
    }
}
