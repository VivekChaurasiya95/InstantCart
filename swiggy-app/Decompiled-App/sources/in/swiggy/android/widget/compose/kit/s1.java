package in.swiggy.android.widget.compose.kit;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class s1 extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69961a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f69963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f69964e;

    public s1(int i2, String str, String str2, String str3, List list) {
        str.getClass();
        list.getClass();
        str2.getClass();
        str3.getClass();
        this.f69961a = str;
        this.b = list;
        this.f69962c = str2;
        this.f69963d = str3;
        this.f69964e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s1)) {
            return false;
        }
        s1 s1Var = (s1) obj;
        return Intrinsics.e(this.f69961a, s1Var.f69961a) && Intrinsics.e(this.b, s1Var.b) && Intrinsics.e(this.f69962c, s1Var.f69962c) && Intrinsics.e(this.f69963d, s1Var.f69963d) && this.f69964e == s1Var.f69964e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f69964e) + defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d(this.f69961a.hashCode() * 31, 31, this.b), 31, this.f69962c), 31, this.f69963d);
    }

    public final String toString() {
        StringBuilder sbQ = androidx.appcompat.widget.a1.q("ShowRestaurantHideFtue(title=", this.f69961a, ", items=", this.b, ", actionLabel=");
        androidx.compose.ui.unit.a.z(sbQ, this.f69962c, ", screenName=", this.f69963d, ", position=");
        return androidx.camera.camera2.internal.l.r(sbQ, this.f69964e, ")");
    }
}
