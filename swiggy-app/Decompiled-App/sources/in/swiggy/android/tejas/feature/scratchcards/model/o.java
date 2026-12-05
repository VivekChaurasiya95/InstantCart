package in.swiggy.android.tejas.feature.scratchcards.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class o {

    @NotNull
    public static final n Companion = new n(0);

    @NotNull
    private final h0 scratchCard;

    public /* synthetic */ o(int i2, h0 h0Var) {
        if (1 == (i2 & 1)) {
            this.scratchCard = h0Var;
        } else {
            a2.b(i2, 1, m.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && Intrinsics.e(this.scratchCard, ((o) obj).scratchCard);
    }

    public final int hashCode() {
        return this.scratchCard.hashCode();
    }

    public final String toString() {
        return "DiscoveryMediumWrapper(scratchCard=" + this.scratchCard + ")";
    }

    public o(h0 h0Var) {
        this.scratchCard = h0Var;
    }
}
