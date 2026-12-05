package in.swiggy.android.tejas.feature.home.model.staggeredgrid;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final String color;
    private final float height;

    public a(String str, float f2) {
        str.getClass();
        this.color = str;
        this.height = f2;
    }

    public final String a() {
        return this.color;
    }

    public final float b() {
        return this.height;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.color, aVar.color) && Float.compare(this.height, aVar.height) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.height) + (this.color.hashCode() * 31);
    }

    public final String toString() {
        return "BorderStyle(color=" + this.color + ", height=" + this.height + ")";
    }
}
