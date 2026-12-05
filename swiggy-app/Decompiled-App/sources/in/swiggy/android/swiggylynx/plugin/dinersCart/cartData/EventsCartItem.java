package in.swiggy.android.swiggylynx.plugin.dinersCart.cartData;

import defpackage.w;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.Slot;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.Slot$$serializer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\"\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000287BM\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rBU\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\f\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001cJ\u0010\u0010\u001f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b#\u0010$JV\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b'\u0010$J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010+\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b/\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b0\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00101\u001a\u0004\b2\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00103\u001a\u0004\b4\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b6\u0010$¨\u00069"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/EventsCartItem;", "", "", "quantity", "min", "max", "", "outOfStock", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Slot;", "slot", "", "itemId", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ZLin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Slot;Ljava/lang/String;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ZLin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Slot;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/EventsCartItem;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/Integer;", "component2", "component3", "component4", "()Z", "component5", "()Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Slot;", "component6", "()Ljava/lang/String;", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;ZLin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Slot;Ljava/lang/String;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/EventsCartItem;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getQuantity", "getMin", "getMax", "Z", "getOutOfStock", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Slot;", "getSlot", "Ljava/lang/String;", "getItemId", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class EventsCartItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String itemId;
    private final Integer max;
    private final Integer min;
    private final boolean outOfStock;
    private final Integer quantity;
    private final Slot slot;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/EventsCartItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/EventsCartItem;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return EventsCartItem$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ EventsCartItem(int i2, Integer num, Integer num2, Integer num3, boolean z, Slot slot, String str, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.quantity = null;
        } else {
            this.quantity = num;
        }
        if ((i2 & 2) == 0) {
            this.min = null;
        } else {
            this.min = num2;
        }
        if ((i2 & 4) == 0) {
            this.max = null;
        } else {
            this.max = num3;
        }
        if ((i2 & 8) == 0) {
            this.outOfStock = false;
        } else {
            this.outOfStock = z;
        }
        if ((i2 & 16) == 0) {
            this.slot = null;
        } else {
            this.slot = slot;
        }
        if ((i2 & 32) == 0) {
            this.itemId = null;
        } else {
            this.itemId = str;
        }
    }

    public static /* synthetic */ EventsCartItem copy$default(EventsCartItem eventsCartItem, Integer num, Integer num2, Integer num3, boolean z, Slot slot, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = eventsCartItem.quantity;
        }
        if ((i2 & 2) != 0) {
            num2 = eventsCartItem.min;
        }
        if ((i2 & 4) != 0) {
            num3 = eventsCartItem.max;
        }
        if ((i2 & 8) != 0) {
            z = eventsCartItem.outOfStock;
        }
        if ((i2 & 16) != 0) {
            slot = eventsCartItem.slot;
        }
        if ((i2 & 32) != 0) {
            str = eventsCartItem.itemId;
        }
        Slot slot2 = slot;
        String str2 = str;
        return eventsCartItem.copy(num, num2, num3, z, slot2, str2);
    }

    public static final /* synthetic */ void write$Self$swiggylynx(EventsCartItem self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.quantity != null) {
            output.i(serialDesc, 0, o0.f88561a, self.quantity);
        }
        if (output.o(serialDesc) || self.min != null) {
            output.i(serialDesc, 1, o0.f88561a, self.min);
        }
        if (output.o(serialDesc) || self.max != null) {
            output.i(serialDesc, 2, o0.f88561a, self.max);
        }
        if (output.o(serialDesc) || self.outOfStock) {
            output.y(serialDesc, 3, self.outOfStock);
        }
        if (output.o(serialDesc) || self.slot != null) {
            output.i(serialDesc, 4, Slot$$serializer.INSTANCE, self.slot);
        }
        if (!output.o(serialDesc) && self.itemId == null) {
            return;
        }
        output.i(serialDesc, 5, z1.f88597a, self.itemId);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMin() {
        return this.min;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMax() {
        return this.max;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getOutOfStock() {
        return this.outOfStock;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Slot getSlot() {
        return this.slot;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    public final EventsCartItem copy(Integer quantity, Integer min, Integer max, boolean outOfStock, Slot slot, String itemId) {
        return new EventsCartItem(quantity, min, max, outOfStock, slot, itemId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventsCartItem)) {
            return false;
        }
        EventsCartItem eventsCartItem = (EventsCartItem) other;
        return Intrinsics.e(this.quantity, eventsCartItem.quantity) && Intrinsics.e(this.min, eventsCartItem.min) && Intrinsics.e(this.max, eventsCartItem.max) && this.outOfStock == eventsCartItem.outOfStock && Intrinsics.e(this.slot, eventsCartItem.slot) && Intrinsics.e(this.itemId, eventsCartItem.itemId);
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final Integer getMax() {
        return this.max;
    }

    public final Integer getMin() {
        return this.min;
    }

    public final boolean getOutOfStock() {
        return this.outOfStock;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public final Slot getSlot() {
        return this.slot;
    }

    public int hashCode() {
        Integer num = this.quantity;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.min;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.max;
        int iC = w.c((iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31, 31, this.outOfStock);
        Slot slot = this.slot;
        int iHashCode3 = (iC + (slot == null ? 0 : slot.hashCode())) * 31;
        String str = this.itemId;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EventsCartItem(quantity=" + this.quantity + ", min=" + this.min + ", max=" + this.max + ", outOfStock=" + this.outOfStock + ", slot=" + this.slot + ", itemId=" + this.itemId + ")";
    }

    public EventsCartItem() {
        this((Integer) null, (Integer) null, (Integer) null, false, (Slot) null, (String) null, 63, (DefaultConstructorMarker) null);
    }

    public EventsCartItem(Integer num, Integer num2, Integer num3, boolean z, Slot slot, String str) {
        this.quantity = num;
        this.min = num2;
        this.max = num3;
        this.outOfStock = z;
        this.slot = slot;
        this.itemId = str;
    }

    public /* synthetic */ EventsCartItem(Integer num, Integer num2, Integer num3, boolean z, Slot slot, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : num2, (i2 & 4) != 0 ? null : num3, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? null : slot, (i2 & 32) != 0 ? null : str);
    }
}
