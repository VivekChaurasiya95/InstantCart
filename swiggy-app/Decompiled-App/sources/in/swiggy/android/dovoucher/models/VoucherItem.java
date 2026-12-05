package in.swiggy.android.dovoucher.models;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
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

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u0002;:BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eB]\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\r\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJ\u0010\u0010 \u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u001dJ\u0012\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b%\u0010&J\\\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u001dJ\u0010\u0010*\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b*\u0010!J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010/\u001a\u0004\b1\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b2\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00103\u001a\u0004\b4\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00105\u001a\u0004\b6\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b7\u0010\u001dR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00108\u001a\u0004\b9\u0010&¨\u0006<"}, d2 = {"Lin/swiggy/android/dovoucher/models/VoucherItem;", "", "", "voucherId", "itemId", "name", "", "quantity", "", "saving", "serviceLine", "Lin/swiggy/android/dovoucher/models/VoucherCartMetaData;", "meta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IDLjava/lang/String;Lin/swiggy/android/dovoucher/models/VoucherCartMetaData;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IDLjava/lang/String;Lin/swiggy/android/dovoucher/models/VoucherCartMetaData;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$swiggylynx", "(Lin/swiggy/android/dovoucher/models/VoucherItem;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "()D", "component6", "component7", "()Lin/swiggy/android/dovoucher/models/VoucherCartMetaData;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IDLjava/lang/String;Lin/swiggy/android/dovoucher/models/VoucherCartMetaData;)Lin/swiggy/android/dovoucher/models/VoucherItem;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getVoucherId", "getItemId", "getName", "I", "getQuantity", "D", "getSaving", "getServiceLine", "Lin/swiggy/android/dovoucher/models/VoucherCartMetaData;", "getMeta", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class VoucherItem {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String itemId;
    private final VoucherCartMetaData meta;
    private final String name;
    private final int quantity;
    private final double saving;
    private final String serviceLine;

    @NotNull
    private final String voucherId;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/dovoucher/models/VoucherItem$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/dovoucher/models/VoucherItem;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return VoucherItem$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ VoucherItem(int i2, String str, String str2, String str3, int i3, double d2, String str4, VoucherCartMetaData voucherCartMetaData, u1 u1Var) {
        if (27 != (i2 & 27)) {
            a2.b(i2, 27, VoucherItem$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.voucherId = str;
        this.itemId = str2;
        if ((i2 & 4) == 0) {
            this.name = null;
        } else {
            this.name = str3;
        }
        this.quantity = i3;
        this.saving = d2;
        if ((i2 & 32) == 0) {
            this.serviceLine = null;
        } else {
            this.serviceLine = str4;
        }
        if ((i2 & 64) == 0) {
            this.meta = null;
        } else {
            this.meta = voucherCartMetaData;
        }
    }

    public static /* synthetic */ VoucherItem copy$default(VoucherItem voucherItem, String str, String str2, String str3, int i2, double d2, String str4, VoucherCartMetaData voucherCartMetaData, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = voucherItem.voucherId;
        }
        if ((i3 & 2) != 0) {
            str2 = voucherItem.itemId;
        }
        if ((i3 & 4) != 0) {
            str3 = voucherItem.name;
        }
        if ((i3 & 8) != 0) {
            i2 = voucherItem.quantity;
        }
        if ((i3 & 16) != 0) {
            d2 = voucherItem.saving;
        }
        if ((i3 & 32) != 0) {
            str4 = voucherItem.serviceLine;
        }
        if ((i3 & 64) != 0) {
            voucherCartMetaData = voucherItem.meta;
        }
        double d3 = d2;
        String str5 = str3;
        int i4 = i2;
        return voucherItem.copy(str, str2, str5, i4, d3, str4, voucherCartMetaData);
    }

    public static final /* synthetic */ void write$Self$swiggylynx(VoucherItem self, b output, SerialDescriptor serialDesc) {
        output.z(serialDesc, 0, self.voucherId);
        output.z(serialDesc, 1, self.itemId);
        if (output.o(serialDesc) || self.name != null) {
            output.i(serialDesc, 2, z1.f88597a, self.name);
        }
        output.u(3, self.quantity, serialDesc);
        output.E(serialDesc, 4, self.saving);
        if (output.o(serialDesc) || self.serviceLine != null) {
            output.i(serialDesc, 5, z1.f88597a, self.serviceLine);
        }
        if (!output.o(serialDesc) && self.meta == null) {
            return;
        }
        output.i(serialDesc, 6, VoucherCartMetaData$$serializer.INSTANCE, self.meta);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVoucherId() {
        return this.voucherId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getSaving() {
        return this.saving;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getServiceLine() {
        return this.serviceLine;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final VoucherCartMetaData getMeta() {
        return this.meta;
    }

    @NotNull
    public final VoucherItem copy(@NotNull String voucherId, @NotNull String itemId, String name, int quantity, double saving, String serviceLine, VoucherCartMetaData meta) {
        voucherId.getClass();
        itemId.getClass();
        return new VoucherItem(voucherId, itemId, name, quantity, saving, serviceLine, meta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoucherItem)) {
            return false;
        }
        VoucherItem voucherItem = (VoucherItem) other;
        return Intrinsics.e(this.voucherId, voucherItem.voucherId) && Intrinsics.e(this.itemId, voucherItem.itemId) && Intrinsics.e(this.name, voucherItem.name) && this.quantity == voucherItem.quantity && Double.compare(this.saving, voucherItem.saving) == 0 && Intrinsics.e(this.serviceLine, voucherItem.serviceLine) && Intrinsics.e(this.meta, voucherItem.meta);
    }

    @NotNull
    public final String getItemId() {
        return this.itemId;
    }

    public final VoucherCartMetaData getMeta() {
        return this.meta;
    }

    public final String getName() {
        return this.name;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final double getSaving() {
        return this.saving;
    }

    public final String getServiceLine() {
        return this.serviceLine;
    }

    @NotNull
    public final String getVoucherId() {
        return this.voucherId;
    }

    public int hashCode() {
        int iB = w.b(this.voucherId.hashCode() * 31, 31, this.itemId);
        String str = this.name;
        int iB2 = a1.b(this.saving, l.b(this.quantity, (iB + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.serviceLine;
        int iHashCode = (iB2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        VoucherCartMetaData voucherCartMetaData = this.meta;
        return iHashCode + (voucherCartMetaData != null ? voucherCartMetaData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.voucherId;
        String str2 = this.itemId;
        String str3 = this.name;
        int i2 = this.quantity;
        double d2 = this.saving;
        String str4 = this.serviceLine;
        VoucherCartMetaData voucherCartMetaData = this.meta;
        StringBuilder sbW = w.w("VoucherItem(voucherId=", str, ", itemId=", str2, ", name=");
        a.y(sbW, str3, ", quantity=", i2, ", saving=");
        sbW.append(d2);
        sbW.append(", serviceLine=");
        sbW.append(str4);
        sbW.append(", meta=");
        sbW.append(voucherCartMetaData);
        sbW.append(")");
        return sbW.toString();
    }

    public VoucherItem(@NotNull String str, @NotNull String str2, String str3, int i2, double d2, String str4, VoucherCartMetaData voucherCartMetaData) {
        str.getClass();
        str2.getClass();
        this.voucherId = str;
        this.itemId = str2;
        this.name = str3;
        this.quantity = i2;
        this.saving = d2;
        this.serviceLine = str4;
        this.meta = voucherCartMetaData;
    }

    public /* synthetic */ VoucherItem(String str, String str2, String str3, int i2, double d2, String str4, VoucherCartMetaData voucherCartMetaData, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i3 & 4) != 0 ? null : str3, i2, d2, (i3 & 32) != 0 ? null : str4, (i3 & 64) != 0 ? null : voucherCartMetaData);
    }
}
