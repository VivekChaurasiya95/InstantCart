package in.swiggy.android.tejas.im.featuredproducts;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final String icon;

    @NotNull
    private final String subText;
    private final String subTextColor;

    @NotNull
    private final String text;
    private final String textColor;

    public b(String str, String str2, String str3, String str4, String str5) {
        this.icon = str;
        this.text = str2;
        this.subText = str3;
        this.textColor = str4;
        this.subTextColor = str5;
    }

    public final String a() {
        return this.text;
    }

    public final String b() {
        return this.textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.icon, bVar.icon) && Intrinsics.e(this.text, bVar.text) && Intrinsics.e(this.subText, bVar.subText) && Intrinsics.e(this.textColor, bVar.textColor) && Intrinsics.e(this.subTextColor, bVar.subTextColor);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.icon.hashCode() * 31, 31, this.text), 31, this.subText);
        String str = this.textColor;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.subTextColor;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.icon;
        String str2 = this.text;
        String str3 = this.subText;
        String str4 = this.textColor;
        String str5 = this.subTextColor;
        StringBuilder sbW = w.w("FeaturedProductsHeader(icon=", str, ", text=", str2, ", subText=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", textColor=", str4, ", subTextColor=");
        return l.v(sbW, str5, ")");
    }
}
