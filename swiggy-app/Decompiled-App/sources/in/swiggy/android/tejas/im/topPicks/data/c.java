package in.swiggy.android.tejas.im.topPicks.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final String finalPriceColor;
    private final String initialPriceColor;
    private final String titleColor;

    public c(String str, String str2, String str3) {
        this.titleColor = str;
        this.finalPriceColor = str2;
        this.initialPriceColor = str3;
    }

    public final String a() {
        return this.finalPriceColor;
    }

    public final String b() {
        return this.initialPriceColor;
    }

    public final String c() {
        return this.titleColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.titleColor, cVar.titleColor) && Intrinsics.e(this.finalPriceColor, cVar.finalPriceColor) && Intrinsics.e(this.initialPriceColor, cVar.initialPriceColor);
    }

    public final int hashCode() {
        String str = this.titleColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.finalPriceColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.initialPriceColor;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.titleColor;
        String str2 = this.finalPriceColor;
        return l.v(w.w("TopPicksThemeConfig(titleColor=", str, ", finalPriceColor=", str2, ", initialPriceColor="), this.initialPriceColor, ")");
    }
}
