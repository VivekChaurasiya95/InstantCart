package in.swiggy.android.tejas.print.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final String superText;

    @NotNull
    private final String title;

    public a(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.title = str;
        this.superText = str2;
    }

    public final String a() {
        return this.superText;
    }

    public final String b() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.superText, aVar.superText);
    }

    public final int hashCode() {
        return this.superText.hashCode() + (this.title.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("AddToCartCard(title=", this.title, ", superText=", this.superText, ")");
    }
}
