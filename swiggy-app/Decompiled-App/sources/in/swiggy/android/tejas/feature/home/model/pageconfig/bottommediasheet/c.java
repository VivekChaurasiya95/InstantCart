package in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {
    private final String icon;
    private final String text;
    private final String text_color;

    public c(String str, String str2, String str3) {
        this.text = str;
        this.text_color = str2;
        this.icon = str3;
    }

    public final String a() {
        return this.icon;
    }

    public final String b() {
        return this.text;
    }

    public final String c() {
        return this.text_color;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.text, cVar.text) && Intrinsics.e(this.text_color, cVar.text_color) && Intrinsics.e(this.icon, cVar.icon);
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text_color;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.icon;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.text;
        String str2 = this.text_color;
        return l.v(w.w("OfferTimerText(text=", str, ", text_color=", str2, ", icon="), this.icon, ")");
    }

    public c() {
        this(null, null, null);
    }
}
