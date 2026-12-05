package in.swiggy.android.swiggylynx.plugin.dinersCart.cartData;

import androidx.camera.camera2.internal.l;
import defpackage.w;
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
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0087\b\u0018\u0000 D2\u00020\u0001:\u0002EDBW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010Bk\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000f\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0016Jf\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0016J\u0010\u0010#\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b#\u0010\u001cJ\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'J'\u00100\u001a\u00020-2\u0006\u0010(\u001a\u00020\u00002\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0001¢\u0006\u0004\b.\u0010/R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u00101\u0012\u0004\b3\u00104\u001a\u0004\b2\u0010\u0016R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u00101\u0012\u0004\b6\u00104\u001a\u0004\b5\u0010\u0016R&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u00107\u0012\u0004\b9\u00104\u001a\u0004\b8\u0010\u0019R&\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00107\u0012\u0004\b;\u00104\u001a\u0004\b:\u0010\u0019R \u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010<\u0012\u0004\b>\u00104\u001a\u0004\b=\u0010\u001cR\"\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010?\u0012\u0004\bA\u00104\u001a\u0004\b@\u0010\u001eR\"\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u00101\u0012\u0004\bC\u00104\u001a\u0004\bB\u0010\u0016¨\u0006F"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DigitalMenuCartItem;", "", "", "menuItemId", "menuItemUuid", "", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DigitalMenuAddon;", "addons", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DigitalMenuVariant;", "variants", "", "quantity", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/Instructions;", "instructions", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/Instructions;Ljava/lang/String;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/Instructions;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "component5", "()I", "component6", "()Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/Instructions;", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/Instructions;Ljava/lang/String;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DigitalMenuCartItem;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DigitalMenuCartItem;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getMenuItemId", "getMenuItemId$annotations", "()V", "getMenuItemUuid", "getMenuItemUuid$annotations", "Ljava/util/List;", "getAddons", "getAddons$annotations", "getVariants", "getVariants$annotations", "I", "getQuantity", "getQuantity$annotations", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/Instructions;", "getInstructions", "getInstructions$annotations", "getName", "getName$annotations", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class DigitalMenuCartItem {

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final List<DigitalMenuAddon> addons;
    private final Instructions instructions;

    @NotNull
    private final String menuItemId;

    @NotNull
    private final String menuItemUuid;
    private final String name;
    private final int quantity;

    @NotNull
    private final List<DigitalMenuVariant> variants;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DigitalMenuCartItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DigitalMenuCartItem;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return DigitalMenuCartItem$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.swiggylynx.plugin.cart.getcart.response.a(25)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.android.swiggylynx.plugin.cart.getcart.response.a(26)), null, null, null};
    }

    public DigitalMenuCartItem(int i2, String str, String str2, List list, List list2, int i3, Instructions instructions, String str3, u1 u1Var) {
        if (19 != (i2 & 19)) {
            a2.b(i2, 19, DigitalMenuCartItem$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.menuItemId = str;
        this.menuItemUuid = str2;
        if ((i2 & 4) == 0) {
            this.addons = EmptyList.f87280a;
        } else {
            this.addons = list;
        }
        if ((i2 & 8) == 0) {
            this.variants = EmptyList.f87280a;
        } else {
            this.variants = list2;
        }
        this.quantity = i3;
        if ((i2 & 32) == 0) {
            this.instructions = null;
        } else {
            this.instructions = instructions;
        }
        if ((i2 & 64) == 0) {
            this.name = null;
        } else {
            this.name = str3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return new e(DigitalMenuAddon$$serializer.INSTANCE, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
        return new e(DigitalMenuVariant$$serializer.INSTANCE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DigitalMenuCartItem copy$default(DigitalMenuCartItem digitalMenuCartItem, String str, String str2, List list, List list2, int i2, Instructions instructions, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = digitalMenuCartItem.menuItemId;
        }
        if ((i3 & 2) != 0) {
            str2 = digitalMenuCartItem.menuItemUuid;
        }
        if ((i3 & 4) != 0) {
            list = digitalMenuCartItem.addons;
        }
        if ((i3 & 8) != 0) {
            list2 = digitalMenuCartItem.variants;
        }
        if ((i3 & 16) != 0) {
            i2 = digitalMenuCartItem.quantity;
        }
        if ((i3 & 32) != 0) {
            instructions = digitalMenuCartItem.instructions;
        }
        if ((i3 & 64) != 0) {
            str3 = digitalMenuCartItem.name;
        }
        Instructions instructions2 = instructions;
        String str4 = str3;
        int i4 = i2;
        List list3 = list;
        return digitalMenuCartItem.copy(str, str2, list3, list2, i4, instructions2, str4);
    }

    public static /* synthetic */ void getAddons$annotations() {
    }

    public static /* synthetic */ void getInstructions$annotations() {
    }

    public static /* synthetic */ void getMenuItemId$annotations() {
    }

    public static /* synthetic */ void getMenuItemUuid$annotations() {
    }

    public static /* synthetic */ void getName$annotations() {
    }

    public static /* synthetic */ void getQuantity$annotations() {
    }

    public static /* synthetic */ void getVariants$annotations() {
    }

    public static final void write$Self$swiggylynx(DigitalMenuCartItem self, b output, SerialDescriptor serialDesc) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        output.z(serialDesc, 0, self.menuItemId);
        output.z(serialDesc, 1, self.menuItemUuid);
        if (output.o(serialDesc) || !Intrinsics.e(self.addons, EmptyList.f87280a)) {
            output.C(serialDesc, 2, lazyArr[2].getF87262a(), self.addons);
        }
        if (output.o(serialDesc) || !Intrinsics.e(self.variants, EmptyList.f87280a)) {
            output.C(serialDesc, 3, lazyArr[3].getF87262a(), self.variants);
        }
        output.u(4, self.quantity, serialDesc);
        if (output.o(serialDesc) || self.instructions != null) {
            output.i(serialDesc, 5, Instructions$$serializer.INSTANCE, self.instructions);
        }
        if (!output.o(serialDesc) && self.name == null) {
            return;
        }
        output.i(serialDesc, 6, z1.f88597a, self.name);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMenuItemId() {
        return this.menuItemId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMenuItemUuid() {
        return this.menuItemUuid;
    }

    @NotNull
    public final List<DigitalMenuAddon> component3() {
        return this.addons;
    }

    @NotNull
    public final List<DigitalMenuVariant> component4() {
        return this.variants;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Instructions getInstructions() {
        return this.instructions;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final DigitalMenuCartItem copy(@NotNull String menuItemId, @NotNull String menuItemUuid, @NotNull List<DigitalMenuAddon> addons, @NotNull List<DigitalMenuVariant> variants, int quantity, Instructions instructions, String name) {
        menuItemId.getClass();
        menuItemUuid.getClass();
        addons.getClass();
        variants.getClass();
        return new DigitalMenuCartItem(menuItemId, menuItemUuid, addons, variants, quantity, instructions, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigitalMenuCartItem)) {
            return false;
        }
        DigitalMenuCartItem digitalMenuCartItem = (DigitalMenuCartItem) other;
        return Intrinsics.e(this.menuItemId, digitalMenuCartItem.menuItemId) && Intrinsics.e(this.menuItemUuid, digitalMenuCartItem.menuItemUuid) && Intrinsics.e(this.addons, digitalMenuCartItem.addons) && Intrinsics.e(this.variants, digitalMenuCartItem.variants) && this.quantity == digitalMenuCartItem.quantity && Intrinsics.e(this.instructions, digitalMenuCartItem.instructions) && Intrinsics.e(this.name, digitalMenuCartItem.name);
    }

    @NotNull
    public final List<DigitalMenuAddon> getAddons() {
        return this.addons;
    }

    public final Instructions getInstructions() {
        return this.instructions;
    }

    @NotNull
    public final String getMenuItemId() {
        return this.menuItemId;
    }

    @NotNull
    public final String getMenuItemUuid() {
        return this.menuItemUuid;
    }

    public final String getName() {
        return this.name;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    @NotNull
    public final List<DigitalMenuVariant> getVariants() {
        return this.variants;
    }

    public int hashCode() {
        int iB = l.b(this.quantity, l.d(l.d(w.b(this.menuItemId.hashCode() * 31, 31, this.menuItemUuid), 31, this.addons), 31, this.variants), 31);
        Instructions instructions = this.instructions;
        int iHashCode = (iB + (instructions == null ? 0 : instructions.hashCode())) * 31;
        String str = this.name;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.menuItemId;
        String str2 = this.menuItemUuid;
        List<DigitalMenuAddon> list = this.addons;
        List<DigitalMenuVariant> list2 = this.variants;
        int i2 = this.quantity;
        Instructions instructions = this.instructions;
        String str3 = this.name;
        StringBuilder sbW = w.w("DigitalMenuCartItem(menuItemId=", str, ", menuItemUuid=", str2, ", addons=");
        com.google.android.gms.internal.ads.a.y(sbW, list, ", variants=", list2, ", quantity=");
        sbW.append(i2);
        sbW.append(", instructions=");
        sbW.append(instructions);
        sbW.append(", name=");
        return l.v(sbW, str3, ")");
    }

    public DigitalMenuCartItem(@NotNull String str, @NotNull String str2, @NotNull List<DigitalMenuAddon> list, @NotNull List<DigitalMenuVariant> list2, int i2, Instructions instructions, String str3) {
        str.getClass();
        str2.getClass();
        list.getClass();
        list2.getClass();
        this.menuItemId = str;
        this.menuItemUuid = str2;
        this.addons = list;
        this.variants = list2;
        this.quantity = i2;
        this.instructions = instructions;
        this.name = str3;
    }

    public DigitalMenuCartItem(String str, String str2, List list, List list2, int i2, Instructions instructions, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i3 & 4) != 0 ? EmptyList.f87280a : list, (i3 & 8) != 0 ? EmptyList.f87280a : list2, i2, (i3 & 32) != 0 ? null : instructions, (i3 & 64) != 0 ? null : str3);
    }
}
