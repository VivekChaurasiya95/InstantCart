package in.swiggy.android.tejas.feature.scratchcards.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class l {

    @NotNull
    public static final k Companion = new k(0);

    @NotNull
    private final o discoveryMedium;
    private final int discoveryMediumType;

    public /* synthetic */ l(int i2, int i3, o oVar) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, j.INSTANCE.getDescriptor());
            throw null;
        }
        this.discoveryMediumType = i3;
        this.discoveryMedium = oVar;
    }

    public static final /* synthetic */ void a(l lVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.u(0, lVar.discoveryMediumType, serialDescriptor);
        bVar.C(serialDescriptor, 1, m.INSTANCE, lVar.discoveryMedium);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.discoveryMediumType == lVar.discoveryMediumType && Intrinsics.e(this.discoveryMedium, lVar.discoveryMedium);
    }

    public final int hashCode() {
        return this.discoveryMedium.hashCode() + (Integer.hashCode(this.discoveryMediumType) * 31);
    }

    public final String toString() {
        return "DiscoveryMedium(discoveryMediumType=" + this.discoveryMediumType + ", discoveryMedium=" + this.discoveryMedium + ")";
    }

    public l(int i2, o oVar) {
        this.discoveryMediumType = i2;
        this.discoveryMedium = oVar;
    }
}
