package in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    private final String color;
    private final int repeatCount;

    public f(String str, int i2) {
        str.getClass();
        this.color = str;
        this.repeatCount = i2;
    }

    public final String a() {
        return this.color;
    }

    public final int b() {
        return this.repeatCount;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.color, fVar.color) && this.repeatCount == fVar.repeatCount;
    }

    public final int hashCode() {
        return Integer.hashCode(this.repeatCount) + (this.color.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.j(this.repeatCount, "Shimmer(color=", this.color, ", repeatCount=", ")");
    }
}
