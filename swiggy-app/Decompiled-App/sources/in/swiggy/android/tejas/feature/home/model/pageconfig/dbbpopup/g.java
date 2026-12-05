package in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    @NotNull
    private final String text;

    @NotNull
    private final h textStyle;

    public g(String str, h hVar) {
        str.getClass();
        this.text = str;
        this.textStyle = hVar;
    }

    public final String a() {
        return this.text;
    }

    public final h b() {
        return this.textStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.text, gVar.text) && Intrinsics.e(this.textStyle, gVar.textStyle);
    }

    public final int hashCode() {
        return this.textStyle.hashCode() + (this.text.hashCode() * 31);
    }

    public final String toString() {
        return "TextLine(text=" + this.text + ", textStyle=" + this.textStyle + ")";
    }
}
