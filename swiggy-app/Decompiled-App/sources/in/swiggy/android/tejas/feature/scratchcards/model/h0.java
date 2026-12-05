package in.swiggy.android.tejas.feature.scratchcards.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class h0 {

    @NotNull
    public static final g0 Companion = new g0(0);

    @NotNull
    private final f callout;

    @NotNull
    private final i cta;

    public /* synthetic */ h0(int i2, f fVar, i iVar) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, f0.INSTANCE.getDescriptor());
            throw null;
        }
        this.callout = fVar;
        this.cta = iVar;
    }

    public static final /* synthetic */ void a(h0 h0Var, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.C(serialDescriptor, 0, d.INSTANCE, h0Var.callout);
        bVar.C(serialDescriptor, 1, g.INSTANCE, h0Var.cta);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Intrinsics.e(this.callout, h0Var.callout) && Intrinsics.e(this.cta, h0Var.cta);
    }

    public final int hashCode() {
        return this.cta.hashCode() + (this.callout.hashCode() * 31);
    }

    public final String toString() {
        return "ScratchCard(callout=" + this.callout + ", cta=" + this.cta + ")";
    }

    public h0(f fVar, i iVar) {
        this.callout = fVar;
        this.cta = iVar;
    }
}
