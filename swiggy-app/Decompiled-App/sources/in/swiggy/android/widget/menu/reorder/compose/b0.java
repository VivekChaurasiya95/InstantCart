package in.swiggy.android.widget.menu.reorder.compose;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75723a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f75724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f75725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f75726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f75727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f75728g;

    public b0(String str, String str2, boolean z, TextColor textColor, int i2, int i3, boolean z2) {
        str.getClass();
        str2.getClass();
        textColor.getClass();
        this.f75723a = str;
        this.b = str2;
        this.f75724c = z;
        this.f75725d = textColor;
        this.f75726e = i2;
        this.f75727f = i3;
        this.f75728g = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Intrinsics.e(this.f75723a, b0Var.f75723a) && Intrinsics.e(this.b, b0Var.b) && this.f75724c == b0Var.f75724c && this.f75725d == b0Var.f75725d && this.f75726e == b0Var.f75726e && this.f75727f == b0Var.f75727f && this.f75728g == b0Var.f75728g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f75728g) + androidx.camera.camera2.internal.l.b(this.f75727f, androidx.camera.camera2.internal.l.b(this.f75726e, x0.c(this.f75725d, defpackage.w.c(defpackage.w.b(this.f75723a.hashCode() * 31, 31, this.b), 31, this.f75724c), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("MenuReorderValueOfferUi(amount=", this.f75723a, ", message=", this.b, ", isUnlocked=");
        sbW.append(this.f75724c);
        sbW.append(", textColor=");
        sbW.append(this.f75725d);
        sbW.append(", gradientStartColorArgb=");
        androidx.camera.camera2.internal.l.B(this.f75726e, this.f75727f, ", gradientEndColorArgb=", ", isBlackUser=", sbW);
        return defpackage.w.q(sbW, this.f75728g, ")");
    }
}
