package in.swiggy.android.widget.menu.header.compose.kit;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75549a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f75552e;

    public j0(String str, String str2, String str3, List list, String str4) {
        str.getClass();
        list.getClass();
        this.f75549a = str;
        this.b = str2;
        this.f75550c = str3;
        this.f75551d = str4;
        this.f75552e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return Intrinsics.e(this.f75549a, j0Var.f75549a) && this.b.equals(j0Var.b) && this.f75550c.equals(j0Var.f75550c) && this.f75551d.equals(j0Var.f75551d) && Intrinsics.e(this.f75552e, j0Var.f75552e);
    }

    public final int hashCode() {
        return this.f75552e.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f75549a.hashCode() * 31, 31, this.b), 31, this.f75550c), 31, this.f75551d);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("MenuHeaderHelpUiData(title=", this.f75549a, ", subtitle=", this.b, ", imageId=");
        androidx.compose.ui.unit.a.z(sbW, this.f75550c, ", callImageId=", this.f75551d, ", phoneNumbers=");
        return androidx.appcompat.widget.a1.m(sbW, this.f75552e, ")");
    }
}
