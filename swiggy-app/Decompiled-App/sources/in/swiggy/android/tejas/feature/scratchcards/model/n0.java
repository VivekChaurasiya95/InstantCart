package in.swiggy.android.tejas.feature.scratchcards.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class n0 {

    @NotNull
    public static final m0 Companion = new m0(0);

    @NotNull
    private final k0 endTime;

    @NotNull
    private final k0 startTime;

    public /* synthetic */ n0(int i2, k0 k0Var, k0 k0Var2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, l0.INSTANCE.getDescriptor());
            throw null;
        }
        this.startTime = k0Var;
        this.endTime = k0Var2;
    }

    public static final /* synthetic */ void a(n0 n0Var, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        i0 i0Var = i0.INSTANCE;
        bVar.C(serialDescriptor, 0, i0Var, n0Var.startTime);
        bVar.C(serialDescriptor, 1, i0Var, n0Var.endTime);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return Intrinsics.e(this.startTime, n0Var.startTime) && Intrinsics.e(this.endTime, n0Var.endTime);
    }

    public final int hashCode() {
        return this.endTime.hashCode() + (this.startTime.hashCode() * 31);
    }

    public final String toString() {
        return "Validity(startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
    }

    public n0(k0 k0Var, k0 k0Var2) {
        this.startTime = k0Var;
        this.endTime = k0Var2;
    }
}
