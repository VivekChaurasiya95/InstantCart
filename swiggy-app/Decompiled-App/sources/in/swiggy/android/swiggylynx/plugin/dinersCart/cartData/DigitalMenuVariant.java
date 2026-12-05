package in.swiggy.android.swiggylynx.plugin.dinersCart.cartData;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J0\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010#\u0012\u0004\b%\u0010&\u001a\u0004\b$\u0010\u0017R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010#\u0012\u0004\b(\u0010&\u001a\u0004\b'\u0010\u0017R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010#\u0012\u0004\b*\u0010&\u001a\u0004\b)\u0010\u0017¨\u0006-"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DigitalMenuVariant;", "", "", "groupId", "variationId", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DigitalMenuVariant;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DigitalMenuVariant;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getGroupId", "getGroupId$annotations", "()V", "getVariationId", "getVariationId$annotations", "getName", "getName$annotations", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class DigitalMenuVariant {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String groupId;
    private final String name;

    @NotNull
    private final String variationId;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DigitalMenuVariant$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/dinersCart/cartData/DigitalMenuVariant;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return DigitalMenuVariant$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ DigitalMenuVariant(int i2, String str, String str2, String str3, u1 u1Var) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, DigitalMenuVariant$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.groupId = str;
        this.variationId = str2;
        if ((i2 & 4) == 0) {
            this.name = null;
        } else {
            this.name = str3;
        }
    }

    public static /* synthetic */ DigitalMenuVariant copy$default(DigitalMenuVariant digitalMenuVariant, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = digitalMenuVariant.groupId;
        }
        if ((i2 & 2) != 0) {
            str2 = digitalMenuVariant.variationId;
        }
        if ((i2 & 4) != 0) {
            str3 = digitalMenuVariant.name;
        }
        return digitalMenuVariant.copy(str, str2, str3);
    }

    public static /* synthetic */ void getGroupId$annotations() {
    }

    public static /* synthetic */ void getName$annotations() {
    }

    public static /* synthetic */ void getVariationId$annotations() {
    }

    public static final /* synthetic */ void write$Self$swiggylynx(DigitalMenuVariant self, b output, SerialDescriptor serialDesc) {
        output.z(serialDesc, 0, self.groupId);
        output.z(serialDesc, 1, self.variationId);
        if (!output.o(serialDesc) && self.name == null) {
            return;
        }
        output.i(serialDesc, 2, z1.f88597a, self.name);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGroupId() {
        return this.groupId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVariationId() {
        return this.variationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final DigitalMenuVariant copy(@NotNull String groupId, @NotNull String variationId, String name) {
        groupId.getClass();
        variationId.getClass();
        return new DigitalMenuVariant(groupId, variationId, name);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigitalMenuVariant)) {
            return false;
        }
        DigitalMenuVariant digitalMenuVariant = (DigitalMenuVariant) other;
        return Intrinsics.e(this.groupId, digitalMenuVariant.groupId) && Intrinsics.e(this.variationId, digitalMenuVariant.variationId) && Intrinsics.e(this.name, digitalMenuVariant.name);
    }

    @NotNull
    public final String getGroupId() {
        return this.groupId;
    }

    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getVariationId() {
        return this.variationId;
    }

    public int hashCode() {
        int iB = w.b(this.groupId.hashCode() * 31, 31, this.variationId);
        String str = this.name;
        return iB + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.groupId;
        String str2 = this.variationId;
        return l.v(w.w("DigitalMenuVariant(groupId=", str, ", variationId=", str2, ", name="), this.name, ")");
    }

    public DigitalMenuVariant(@NotNull String str, @NotNull String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.groupId = str;
        this.variationId = str2;
        this.name = str3;
    }

    public /* synthetic */ DigitalMenuVariant(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3);
    }
}
