package in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad;

import androidx.activity.a;
import androidx.camera.camera2.internal.l;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000287BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bBM\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\n\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001aJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b \u0010\u001eJL\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b#\u0010\u001eJ\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010*\u0012\u0004\b,\u0010-\u001a\u0004\b+\u0010\u001aR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010.\u0012\u0004\b0\u0010-\u001a\u0004\b/\u0010\u001cR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00101\u0012\u0004\b3\u0010-\u001a\u0004\b2\u0010\u001eR\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010*\u0012\u0004\b4\u0010-\u001a\u0004\b\b\u0010\u001aR\"\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00101\u0012\u0004\b6\u0010-\u001a\u0004\b5\u0010\u001e¨\u00069"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItemMeta;", "", "", "variantId", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Slot;", "slot", "", "name", "isVeg", "childItemId", "<init>", "(Ljava/lang/Integer;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Slot;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/Integer;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Slot;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItemMeta;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/Integer;", "component2", "()Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Slot;", "component3", "()Ljava/lang/String;", "component4", "component5", "copy", "(Ljava/lang/Integer;Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Slot;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItemMeta;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getVariantId", "getVariantId$annotations", "()V", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/Slot;", "getSlot", "getSlot$annotations", "Ljava/lang/String;", "getName", "getName$annotations", "isVeg$annotations", "getChildItemId", "getChildItemId$annotations", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class CartItemMeta {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final String childItemId;
    private final Integer isVeg;
    private final String name;
    private final Slot slot;
    private final Integer variantId;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItemMeta$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/payLoad/CartItemMeta;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return CartItemMeta$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ CartItemMeta(int i2, Integer num, Slot slot, String str, Integer num2, String str2, u1 u1Var) {
        if ((i2 & 1) == 0) {
            this.variantId = null;
        } else {
            this.variantId = num;
        }
        if ((i2 & 2) == 0) {
            this.slot = null;
        } else {
            this.slot = slot;
        }
        if ((i2 & 4) == 0) {
            this.name = null;
        } else {
            this.name = str;
        }
        if ((i2 & 8) == 0) {
            this.isVeg = null;
        } else {
            this.isVeg = num2;
        }
        if ((i2 & 16) == 0) {
            this.childItemId = null;
        } else {
            this.childItemId = str2;
        }
    }

    public static /* synthetic */ CartItemMeta copy$default(CartItemMeta cartItemMeta, Integer num, Slot slot, String str, Integer num2, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = cartItemMeta.variantId;
        }
        if ((i2 & 2) != 0) {
            slot = cartItemMeta.slot;
        }
        if ((i2 & 4) != 0) {
            str = cartItemMeta.name;
        }
        if ((i2 & 8) != 0) {
            num2 = cartItemMeta.isVeg;
        }
        if ((i2 & 16) != 0) {
            str2 = cartItemMeta.childItemId;
        }
        String str3 = str2;
        String str4 = str;
        return cartItemMeta.copy(num, slot, str4, num2, str3);
    }

    public static /* synthetic */ void getChildItemId$annotations() {
    }

    public static /* synthetic */ void getName$annotations() {
    }

    public static /* synthetic */ void getSlot$annotations() {
    }

    public static /* synthetic */ void getVariantId$annotations() {
    }

    public static /* synthetic */ void isVeg$annotations() {
    }

    public static final /* synthetic */ void write$Self$swiggylynx(CartItemMeta self, b output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc) || self.variantId != null) {
            output.i(serialDesc, 0, o0.f88561a, self.variantId);
        }
        if (output.o(serialDesc) || self.slot != null) {
            output.i(serialDesc, 1, Slot$$serializer.INSTANCE, self.slot);
        }
        if (output.o(serialDesc) || self.name != null) {
            output.i(serialDesc, 2, z1.f88597a, self.name);
        }
        if (output.o(serialDesc) || self.isVeg != null) {
            output.i(serialDesc, 3, o0.f88561a, self.isVeg);
        }
        if (!output.o(serialDesc) && self.childItemId == null) {
            return;
        }
        output.i(serialDesc, 4, z1.f88597a, self.childItemId);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getVariantId() {
        return this.variantId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Slot getSlot() {
        return this.slot;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getIsVeg() {
        return this.isVeg;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getChildItemId() {
        return this.childItemId;
    }

    @NotNull
    public final CartItemMeta copy(Integer variantId, Slot slot, String name, Integer isVeg, String childItemId) {
        return new CartItemMeta(variantId, slot, name, isVeg, childItemId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartItemMeta)) {
            return false;
        }
        CartItemMeta cartItemMeta = (CartItemMeta) other;
        return Intrinsics.e(this.variantId, cartItemMeta.variantId) && Intrinsics.e(this.slot, cartItemMeta.slot) && Intrinsics.e(this.name, cartItemMeta.name) && Intrinsics.e(this.isVeg, cartItemMeta.isVeg) && Intrinsics.e(this.childItemId, cartItemMeta.childItemId);
    }

    public final String getChildItemId() {
        return this.childItemId;
    }

    public final String getName() {
        return this.name;
    }

    public final Slot getSlot() {
        return this.slot;
    }

    public final Integer getVariantId() {
        return this.variantId;
    }

    public int hashCode() {
        Integer num = this.variantId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Slot slot = this.slot;
        int iHashCode2 = (iHashCode + (slot == null ? 0 : slot.hashCode())) * 31;
        String str = this.name;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.isVeg;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.childItemId;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final Integer isVeg() {
        return this.isVeg;
    }

    @NotNull
    public String toString() {
        Integer num = this.variantId;
        Slot slot = this.slot;
        String str = this.name;
        Integer num2 = this.isVeg;
        String str2 = this.childItemId;
        StringBuilder sb = new StringBuilder("CartItemMeta(variantId=");
        sb.append(num);
        sb.append(", slot=");
        sb.append(slot);
        sb.append(", name=");
        a.y(num2, str, ", isVeg=", ", childItemId=", sb);
        return l.v(sb, str2, ")");
    }

    public CartItemMeta() {
        this((Integer) null, (Slot) null, (String) null, (Integer) null, (String) null, 31, (DefaultConstructorMarker) null);
    }

    public CartItemMeta(Integer num, Slot slot, String str, Integer num2, String str2) {
        this.variantId = num;
        this.slot = slot;
        this.name = str;
        this.isVeg = num2;
        this.childItemId = str2;
    }

    public /* synthetic */ CartItemMeta(Integer num, Slot slot, String str, Integer num2, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : slot, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : num2, (i2 & 16) != 0 ? null : str2);
    }
}
