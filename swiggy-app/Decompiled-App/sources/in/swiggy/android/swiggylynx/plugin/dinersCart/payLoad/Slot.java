package in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad;

import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.a;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0002A@B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eBc\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\r\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u001e\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0014J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0018Jd\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0018J\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%J'\u0010.\u001a\u00020+2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0001¢\u0006\u0004\b,\u0010-R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010/\u0012\u0004\b1\u00102\u001a\u0004\b0\u0010\u0014R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u00103\u0012\u0004\b5\u00102\u001a\u0004\b4\u0010\u0016R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00106\u0012\u0004\b8\u00102\u001a\u0004\b7\u0010\u0018R.\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u00109\u0012\u0004\b;\u00102\u001a\u0004\b:\u0010\u001aR\"\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010/\u0012\u0004\b=\u00102\u001a\u0004\b<\u0010\u0014R\"\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u00106\u0012\u0004\b?\u00102\u001a\u0004\b>\u0010\u0018¨\u0006B"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Slot;", "", "", "id", "", "reservationTime", "", "slotGroupName", "", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Ticket;", "ticketIdCtx", "availableInventoryCount", "slotDisplayTime", "<init>", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/String;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/Long;", "component3", "()Ljava/lang/String;", "component4", "()Ljava/util/Map;", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/String;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Slot;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Slot;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/Integer;", "getId", "getId$annotations", "()V", "Ljava/lang/Long;", "getReservationTime", "getReservationTime$annotations", "Ljava/lang/String;", "getSlotGroupName", "getSlotGroupName$annotations", "Ljava/util/Map;", "getTicketIdCtx", "getTicketIdCtx$annotations", "getAvailableInventoryCount", "getAvailableInventoryCount$annotations", "getSlotDisplayTime", "getSlotDisplayTime$annotations", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class Slot {
    private final Integer availableInventoryCount;
    private final Integer id;
    private final Long reservationTime;
    private final String slotDisplayTime;
    private final String slotGroupName;
    private final Map<String, Ticket> ticketIdCtx;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a(12)), null, null};

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Slot$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Slot;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return Slot$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ Slot(int i2, Integer num, Long l2, String str, Map map, Integer num2, String str2, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.id = null;
        } else {
            this.id = num;
        }
        if ((i2 & 2) == 0) {
            this.reservationTime = null;
        } else {
            this.reservationTime = l2;
        }
        if ((i2 & 4) == 0) {
            this.slotGroupName = null;
        } else {
            this.slotGroupName = str;
        }
        if ((i2 & 8) == 0) {
            this.ticketIdCtx = null;
        } else {
            this.ticketIdCtx = map;
        }
        if ((i2 & 16) == 0) {
            this.availableInventoryCount = null;
        } else {
            this.availableInventoryCount = num2;
        }
        if ((i2 & 32) == 0) {
            this.slotDisplayTime = null;
        } else {
            this.slotDisplayTime = str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new r0(z1.f88597a, Ticket$$serializer.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Slot copy$default(Slot slot, Integer num, Long l2, String str, Map map, Integer num2, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = slot.id;
        }
        if ((i2 & 2) != 0) {
            l2 = slot.reservationTime;
        }
        if ((i2 & 4) != 0) {
            str = slot.slotGroupName;
        }
        if ((i2 & 8) != 0) {
            map = slot.ticketIdCtx;
        }
        if ((i2 & 16) != 0) {
            num2 = slot.availableInventoryCount;
        }
        if ((i2 & 32) != 0) {
            str2 = slot.slotDisplayTime;
        }
        Integer num3 = num2;
        String str3 = str2;
        return slot.copy(num, l2, str, map, num3, str3);
    }

    public static /* synthetic */ void getAvailableInventoryCount$annotations() {
    }

    public static /* synthetic */ void getId$annotations() {
    }

    public static /* synthetic */ void getReservationTime$annotations() {
    }

    public static /* synthetic */ void getSlotDisplayTime$annotations() {
    }

    public static /* synthetic */ void getSlotGroupName$annotations() {
    }

    public static /* synthetic */ void getTicketIdCtx$annotations() {
    }

    public static final /* synthetic */ void write$Self$swiggylynx(Slot self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        if (output.o(serialDesc) || self.id != null) {
            output.i(serialDesc, 0, o0.f88561a, self.id);
        }
        if (output.o(serialDesc) || self.reservationTime != null) {
            output.i(serialDesc, 1, v0.f88578a, self.reservationTime);
        }
        if (output.o(serialDesc) || self.slotGroupName != null) {
            output.i(serialDesc, 2, z1.f88597a, self.slotGroupName);
        }
        if (output.o(serialDesc) || self.ticketIdCtx != null) {
            output.i(serialDesc, 3, lazyArr[3].getF87262a(), self.ticketIdCtx);
        }
        if (output.o(serialDesc) || self.availableInventoryCount != null) {
            output.i(serialDesc, 4, o0.f88561a, self.availableInventoryCount);
        }
        if (!output.o(serialDesc) && self.slotDisplayTime == null) {
            return;
        }
        output.i(serialDesc, 5, z1.f88597a, self.slotDisplayTime);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getReservationTime() {
        return this.reservationTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSlotGroupName() {
        return this.slotGroupName;
    }

    public final Map<String, Ticket> component4() {
        return this.ticketIdCtx;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getAvailableInventoryCount() {
        return this.availableInventoryCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSlotDisplayTime() {
        return this.slotDisplayTime;
    }

    @NotNull
    public final Slot copy(Integer id, Long reservationTime, String slotGroupName, Map<String, Ticket> ticketIdCtx, Integer availableInventoryCount, String slotDisplayTime) {
        return new Slot(id, reservationTime, slotGroupName, ticketIdCtx, availableInventoryCount, slotDisplayTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Slot)) {
            return false;
        }
        Slot slot = (Slot) other;
        return Intrinsics.e(this.id, slot.id) && Intrinsics.e(this.reservationTime, slot.reservationTime) && Intrinsics.e(this.slotGroupName, slot.slotGroupName) && Intrinsics.e(this.ticketIdCtx, slot.ticketIdCtx) && Intrinsics.e(this.availableInventoryCount, slot.availableInventoryCount) && Intrinsics.e(this.slotDisplayTime, slot.slotDisplayTime);
    }

    public final Integer getAvailableInventoryCount() {
        return this.availableInventoryCount;
    }

    public final Integer getId() {
        return this.id;
    }

    public final Long getReservationTime() {
        return this.reservationTime;
    }

    public final String getSlotDisplayTime() {
        return this.slotDisplayTime;
    }

    public final String getSlotGroupName() {
        return this.slotGroupName;
    }

    public final Map<String, Ticket> getTicketIdCtx() {
        return this.ticketIdCtx;
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l2 = this.reservationTime;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.slotGroupName;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, Ticket> map = this.ticketIdCtx;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        Integer num2 = this.availableInventoryCount;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.slotDisplayTime;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Slot(id=" + this.id + ", reservationTime=" + this.reservationTime + ", slotGroupName=" + this.slotGroupName + ", ticketIdCtx=" + this.ticketIdCtx + ", availableInventoryCount=" + this.availableInventoryCount + ", slotDisplayTime=" + this.slotDisplayTime + ")";
    }

    public Slot() {
        this((Integer) null, (Long) null, (String) null, (Map) null, (Integer) null, (String) null, 63, (DefaultConstructorMarker) null);
    }

    public Slot(Integer num, Long l2, String str, Map<String, Ticket> map, Integer num2, String str2) {
        this.id = num;
        this.reservationTime = l2;
        this.slotGroupName = str;
        this.ticketIdCtx = map;
        this.availableInventoryCount = num2;
        this.slotDisplayTime = str2;
    }

    public /* synthetic */ Slot(Integer num, Long l2, String str, Map map, Integer num2, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : l2, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : map, (i2 & 16) != 0 ? null : num2, (i2 & 32) != 0 ? null : str2);
    }
}
