package in.swiggy.android.tejas.im.topPicks.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final String bgColor;
    private final String borderColor;
    private final String text;
    private final String textColor;
    private final String textStyle;

    public b(String str, String str2, String str3, String str4, String str5) {
        this.text = str;
        this.textColor = str2;
        this.textStyle = str3;
        this.bgColor = str4;
        this.borderColor = str5;
    }

    public final String a() {
        return this.bgColor;
    }

    public final String b() {
        return this.borderColor;
    }

    public final String c() {
        return this.text;
    }

    public final String d() {
        return this.textColor;
    }

    public final String e() {
        return this.textStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.text, bVar.text) && Intrinsics.e(this.textColor, bVar.textColor) && Intrinsics.e(this.textStyle, bVar.textStyle) && Intrinsics.e(this.bgColor, bVar.bgColor) && Intrinsics.e(this.borderColor, bVar.borderColor);
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textStyle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bgColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.borderColor;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        String str = this.text;
        String str2 = this.textColor;
        String str3 = this.textStyle;
        String str4 = this.bgColor;
        String str5 = this.borderColor;
        StringBuilder sbW = w.w("TopPicksTag(text=", str, ", textColor=", str2, ", textStyle=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", bgColor=", str4, ", borderColor=");
        return l.v(sbW, str5, ")");
    }
}
