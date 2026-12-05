package in.swiggy.android.tejas.feature.listing.facets.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class o {
    private final int frequency;

    @NotNull
    private final String text;

    public o(String str, int i2) {
        this.text = str;
        this.frequency = i2;
    }

    public final int a() {
        return this.frequency;
    }

    public final String b() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.text, oVar.text) && this.frequency == oVar.frequency;
    }

    public final int hashCode() {
        return Integer.hashCode(this.frequency) + (this.text.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.j(this.frequency, "ToolTip(text=", this.text, ", frequency=", ")");
    }
}
