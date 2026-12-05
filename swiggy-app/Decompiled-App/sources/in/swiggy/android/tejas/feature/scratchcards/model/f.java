package in.swiggy.android.tejas.feature.scratchcards.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e(0);

    @NotNull
    private final u logoImage;

    @NotNull
    private final String logoText;

    @NotNull
    private final String title;

    public /* synthetic */ f(int i2, String str, u uVar, String str2) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, d.INSTANCE.getDescriptor());
            throw null;
        }
        this.logoText = str;
        this.logoImage = uVar;
        this.title = str2;
    }

    public static final /* synthetic */ void a(f fVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.z(serialDescriptor, 0, fVar.logoText);
        bVar.C(serialDescriptor, 1, s.INSTANCE, fVar.logoImage);
        bVar.z(serialDescriptor, 2, fVar.title);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.logoText, fVar.logoText) && Intrinsics.e(this.logoImage, fVar.logoImage) && Intrinsics.e(this.title, fVar.title);
    }

    public final int hashCode() {
        return this.title.hashCode() + ((this.logoImage.hashCode() + (this.logoText.hashCode() * 31)) * 31);
    }

    public final String toString() {
        String str = this.logoText;
        u uVar = this.logoImage;
        String str2 = this.title;
        StringBuilder sb = new StringBuilder("Callout(logoText=");
        sb.append(str);
        sb.append(", logoImage=");
        sb.append(uVar);
        sb.append(", title=");
        return androidx.camera.camera2.internal.l.v(sb, str2, ")");
    }

    public f(String str, u uVar, String str2) {
        this.logoText = str;
        this.logoImage = uVar;
        this.title = str2;
    }
}
