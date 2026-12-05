package in.swiggy.android.compose.screen.host;

import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class l9 implements r9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35206a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f35208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f35209e;

    public l9(String str, String str2, int i2, TextColor textColor, TextColor textColor2) {
        textColor.getClass();
        textColor2.getClass();
        this.f35206a = str;
        this.b = str2;
        this.f35207c = i2;
        this.f35208d = textColor;
        this.f35209e = textColor2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l9)) {
            return false;
        }
        l9 l9Var = (l9) obj;
        return this.f35206a.equals(l9Var.f35206a) && Intrinsics.e(this.b, l9Var.b) && this.f35207c == l9Var.f35207c && this.f35208d == l9Var.f35208d && this.f35209e == l9Var.f35209e;
    }

    public final int hashCode() {
        int iHashCode = this.f35206a.hashCode() * 31;
        String str = this.b;
        return this.f35209e.hashCode() + com.swiggy.assure.v1.x0.c(this.f35208d, androidx.camera.camera2.internal.l.b(this.f35207c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("CartReject(primaryMessage=", this.f35206a, ", secondaryMessage=", this.b, ", shakeRequestKey=");
        sbW.append(this.f35207c);
        sbW.append(", primaryTextColor=");
        sbW.append(this.f35208d);
        sbW.append(", secondaryTextColor=");
        return o6.p(sbW, this.f35209e, ")");
    }
}
