package in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuInventory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b!\b\u0087\b\u0018\u0000 62\u00020\u0001:\u000276B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rBC\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\t\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b \u0010!J@\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b$\u0010!J\u0010\u0010%\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010(\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010*\u0012\u0004\b,\u0010-\u001a\u0004\b+\u0010\u001cR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010.\u0012\u0004\b0\u0010-\u001a\u0004\b/\u0010\u001eR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010.\u0012\u0004\b2\u0010-\u001a\u0004\b1\u0010\u001eR\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00103\u0012\u0004\b5\u0010-\u001a\u0004\b4\u0010!¨\u00068"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemInventory;", "", "", "inStock", "", "total", "remaining", "", "message", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuInventory;", "inventory", "(Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuInventory;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemInventory;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "()Ljava/lang/String;", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemInventory;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getInStock", "getInStock$annotations", "()V", "Ljava/lang/Integer;", "getTotal", "getTotal$annotations", "getRemaining", "getRemaining$annotations", "Ljava/lang/String;", "getMessage", "getMessage$annotations", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class InstamartItemInventory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("in_stock")
    private final Boolean inStock;

    @SerializedName("message")
    private final String message;

    @SerializedName("remaining")
    private final Integer remaining;

    @SerializedName("total")
    private final Integer total;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemInventory$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/instamartitem/InstamartItemInventory;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return InstamartItemInventory$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ InstamartItemInventory(int i2, Boolean bool, Integer num, Integer num2, String str, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.inStock = null;
        } else {
            this.inStock = bool;
        }
        if ((i2 & 2) == 0) {
            this.total = null;
        } else {
            this.total = num;
        }
        if ((i2 & 4) == 0) {
            this.remaining = null;
        } else {
            this.remaining = num2;
        }
        if ((i2 & 8) == 0) {
            this.message = null;
        } else {
            this.message = str;
        }
    }

    public static /* synthetic */ InstamartItemInventory copy$default(InstamartItemInventory instamartItemInventory, Boolean bool, Integer num, Integer num2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bool = instamartItemInventory.inStock;
        }
        if ((i2 & 2) != 0) {
            num = instamartItemInventory.total;
        }
        if ((i2 & 4) != 0) {
            num2 = instamartItemInventory.remaining;
        }
        if ((i2 & 8) != 0) {
            str = instamartItemInventory.message;
        }
        return instamartItemInventory.copy(bool, num, num2, str);
    }

    public static /* synthetic */ void getInStock$annotations() {
    }

    public static /* synthetic */ void getMessage$annotations() {
    }

    public static /* synthetic */ void getRemaining$annotations() {
    }

    public static /* synthetic */ void getTotal$annotations() {
    }

    public static final /* synthetic */ void write$Self$tejas(InstamartItemInventory self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.inStock != null) {
            output.i(serialDesc, 0, h.f88527a, self.inStock);
        }
        if (output.o(serialDesc) || self.total != null) {
            output.i(serialDesc, 1, o0.f88561a, self.total);
        }
        if (output.o(serialDesc) || self.remaining != null) {
            output.i(serialDesc, 2, o0.f88561a, self.remaining);
        }
        if (!output.o(serialDesc) && self.message == null) {
            return;
        }
        output.i(serialDesc, 3, z1.f88597a, self.message);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getInStock() {
        return this.inStock;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getTotal() {
        return this.total;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getRemaining() {
        return this.remaining;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final InstamartItemInventory copy(Boolean inStock, Integer total, Integer remaining, String message) {
        return new InstamartItemInventory(inStock, total, remaining, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstamartItemInventory)) {
            return false;
        }
        InstamartItemInventory instamartItemInventory = (InstamartItemInventory) other;
        return Intrinsics.e(this.inStock, instamartItemInventory.inStock) && Intrinsics.e(this.total, instamartItemInventory.total) && Intrinsics.e(this.remaining, instamartItemInventory.remaining) && Intrinsics.e(this.message, instamartItemInventory.message);
    }

    public final Boolean getInStock() {
        return this.inStock;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Integer getRemaining() {
        return this.remaining;
    }

    public final Integer getTotal() {
        return this.total;
    }

    public int hashCode() {
        Boolean bool = this.inStock;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.total;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.remaining;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.message;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InstamartItemInventory(inStock=" + this.inStock + ", total=" + this.total + ", remaining=" + this.remaining + ", message=" + this.message + ")";
    }

    public InstamartItemInventory() {
        this((Boolean) null, (Integer) null, (Integer) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public InstamartItemInventory(Boolean bool, Integer num, Integer num2, String str) {
        this.inStock = bool;
        this.total = num;
        this.remaining = num2;
        this.message = str;
    }

    public /* synthetic */ InstamartItemInventory(Boolean bool, Integer num, Integer num2, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : bool, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : num2, (i2 & 8) != 0 ? null : str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InstamartItemInventory(@NotNull MartMenuInventory martMenuInventory) {
        this(Boolean.valueOf(martMenuInventory.getInStock()), Integer.valueOf(martMenuInventory.getTotal()), Integer.valueOf(martMenuInventory.getRemaining()), martMenuInventory.getMessage());
        martMenuInventory.getClass();
    }
}
