package in.swiggy.android.widget.menu.header.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75521a;
    public final String b;

    public f1(String str, String str2) {
        str.getClass();
        this.f75521a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        return Intrinsics.e(this.f75521a, f1Var.f75521a) && this.b.equals(f1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f75521a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("MenuHeaderOfferDetailsUiData(text=", this.f75521a, ", accessibilityText=", this.b, ")");
    }
}
