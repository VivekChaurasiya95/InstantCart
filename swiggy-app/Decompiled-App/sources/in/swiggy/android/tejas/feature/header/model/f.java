package in.swiggy.android.tejas.feature.header.model;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    private final String dark;

    @NotNull
    private final String light;

    public f(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.dark = str;
        this.light = str2;
    }

    public final String a() {
        return this.dark;
    }

    public final String b() {
        return this.light;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.dark, fVar.dark) && Intrinsics.e(this.light, fVar.light);
    }

    public final int hashCode() {
        return this.light.hashCode() + (this.dark.hashCode() * 31);
    }

    public final String toString() {
        return l.q("SurgeLottieData(dark=", this.dark, ", light=", this.light, ")");
    }
}
