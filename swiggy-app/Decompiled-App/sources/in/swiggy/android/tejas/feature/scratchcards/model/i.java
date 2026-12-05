package in.swiggy.android.tejas.feature.scratchcards.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class i {

    @NotNull
    public static final h Companion = new h(0);
    private final int ctaType;

    @NotNull
    private final String link;

    @NotNull
    private final String text;

    public /* synthetic */ i(int i2, int i3, String str, String str2) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, g.INSTANCE.getDescriptor());
            throw null;
        }
        this.ctaType = i3;
        this.link = str;
        this.text = str2;
    }

    public static final /* synthetic */ void a(i iVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.u(0, iVar.ctaType, serialDescriptor);
        bVar.z(serialDescriptor, 1, iVar.link);
        bVar.z(serialDescriptor, 2, iVar.text);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.ctaType == iVar.ctaType && Intrinsics.e(this.link, iVar.link) && Intrinsics.e(this.text, iVar.text);
    }

    public final int hashCode() {
        return this.text.hashCode() + defpackage.w.b(Integer.hashCode(this.ctaType) * 31, 31, this.link);
    }

    public final String toString() {
        int i2 = this.ctaType;
        String str = this.link;
        return androidx.camera.camera2.internal.l.v(androidx.compose.ui.unit.a.n(i2, "Cta(ctaType=", ", link=", str, ", text="), this.text, ")");
    }

    public i(int i2, String str, String str2) {
        this.ctaType = i2;
        this.link = str;
        this.text = str2;
    }
}
