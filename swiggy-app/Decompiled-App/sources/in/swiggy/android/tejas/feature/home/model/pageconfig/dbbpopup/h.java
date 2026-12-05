package in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h {

    @NotNull
    private final String textColor;

    public h(String str) {
        str.getClass();
        this.textColor = str;
    }

    public final String a() {
        return this.textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.e(this.textColor, ((h) obj).textColor);
    }

    public final int hashCode() {
        return this.textColor.hashCode();
    }

    public final String toString() {
        return w.D("TextStyle(textColor=", this.textColor, ")");
    }
}
