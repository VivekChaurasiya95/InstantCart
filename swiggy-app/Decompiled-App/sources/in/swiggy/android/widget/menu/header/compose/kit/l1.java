package in.swiggy.android.widget.menu.header.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75567a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75568c;

    public l1(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f75567a = str;
        this.b = str2;
        this.f75568c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        return Intrinsics.e(this.f75567a, l1Var.f75567a) && Intrinsics.e(this.b, l1Var.b) && Intrinsics.e(this.f75568c, l1Var.f75568c);
    }

    public final int hashCode() {
        return this.f75568c.hashCode() + defpackage.w.b(this.f75567a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("MenuHeaderTrainDeliveryUiData(iconId=", this.f75567a, ", title=", this.b, ", subtitle="), this.f75568c, ")");
    }
}
