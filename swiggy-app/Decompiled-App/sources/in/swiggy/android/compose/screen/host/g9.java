package in.swiggy.android.compose.screen.host;

import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class g9 implements k9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34971a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f34973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f34974e;

    public g9(String str, String str2, int i2, TextColor textColor, TextColor textColor2) {
        textColor.getClass();
        textColor2.getClass();
        this.f34971a = str;
        this.b = str2;
        this.f34972c = i2;
        this.f34973d = textColor;
        this.f34974e = textColor2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g9)) {
            return false;
        }
        g9 g9Var = (g9) obj;
        return this.f34971a.equals(g9Var.f34971a) && Intrinsics.e(this.b, g9Var.b) && this.f34972c == g9Var.f34972c && this.f34973d == g9Var.f34973d && this.f34974e == g9Var.f34974e;
    }

    public final int hashCode() {
        int iHashCode = this.f34971a.hashCode() * 31;
        String str = this.b;
        return this.f34974e.hashCode() + com.swiggy.assure.v1.x0.c(this.f34973d, androidx.camera.camera2.internal.l.b(this.f34972c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("CartReject(primaryMessage=", this.f34971a, ", secondaryMessage=", this.b, ", shakeRequestKey=");
        sbW.append(this.f34972c);
        sbW.append(", primaryTextColor=");
        sbW.append(this.f34973d);
        sbW.append(", secondaryTextColor=");
        return o6.p(sbW, this.f34974e, ")");
    }
}
