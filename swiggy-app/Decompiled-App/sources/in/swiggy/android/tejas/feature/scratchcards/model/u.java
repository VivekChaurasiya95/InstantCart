package in.swiggy.android.tejas.feature.scratchcards.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class u {

    @NotNull
    public static final t Companion = new t(0);

    @NotNull
    private final String link;
    private final int linkType;

    public /* synthetic */ u(int i2, int i3, String str) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, s.INSTANCE.getDescriptor());
            throw null;
        }
        this.linkType = i3;
        this.link = str;
    }

    public static final /* synthetic */ void a(u uVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.u(0, uVar.linkType, serialDescriptor);
        bVar.z(serialDescriptor, 1, uVar.link);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.linkType == uVar.linkType && Intrinsics.e(this.link, uVar.link);
    }

    public final int hashCode() {
        return this.link.hashCode() + (Integer.hashCode(this.linkType) * 31);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.k(this.linkType, "ImageLink(linkType=", ", link=", this.link, ")");
    }

    public u(int i2, String str) {
        this.linkType = i2;
        this.link = str;
    }
}
