package in.swiggy.android.tejas.feature.home.model.stackedwidget;

import androidx.appcompat.widget.a1;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private final String color;

    @NotNull
    private final CornerRadius cornerRadius;
    private final float height;

    public d(String str, float f2, CornerRadius cornerRadius) {
        str.getClass();
        this.color = str;
        this.height = f2;
        this.cornerRadius = cornerRadius;
    }

    public final String a() {
        return this.color;
    }

    public final CornerRadius b() {
        return this.cornerRadius;
    }

    public final float c() {
        return this.height;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.color, dVar.color) && Float.compare(this.height, dVar.height) == 0 && Intrinsics.e(this.cornerRadius, dVar.cornerRadius);
    }

    public final int hashCode() {
        return this.cornerRadius.hashCode() + a1.c(this.height, this.color.hashCode() * 31, 31);
    }

    public final String toString() {
        String str = this.color;
        float f2 = this.height;
        CornerRadius cornerRadius = this.cornerRadius;
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("SelectionIndicatorBar(color=", str, ", height=", f2, ", cornerRadius=");
        sbJ.append(cornerRadius);
        sbJ.append(")");
        return sbJ.toString();
    }
}
