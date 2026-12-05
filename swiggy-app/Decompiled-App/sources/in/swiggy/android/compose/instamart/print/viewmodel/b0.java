package in.swiggy.android.compose.instamart.print.viewmodel;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f33663a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f33664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f33666e;

    public b0(List list, List list2, boolean z, boolean z2, boolean z3) {
        this.f33663a = list;
        this.b = list2;
        this.f33664c = z;
        this.f33665d = z2;
        this.f33666e = z3;
    }

    public static b0 a(b0 b0Var, ArrayList arrayList, ArrayList arrayList2, boolean z, boolean z2, boolean z3, int i2) {
        List list = arrayList;
        if ((i2 & 1) != 0) {
            list = b0Var.f33663a;
        }
        List list2 = list;
        List list3 = arrayList2;
        if ((i2 & 2) != 0) {
            list3 = b0Var.b;
        }
        List list4 = list3;
        if ((i2 & 4) != 0) {
            z = b0Var.f33664c;
        }
        boolean z4 = z;
        if ((i2 & 8) != 0) {
            z2 = b0Var.f33665d;
        }
        boolean z5 = z2;
        if ((i2 & 16) != 0) {
            z3 = b0Var.f33666e;
        }
        return new b0(list2, list4, z4, z5, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f33663a.equals(b0Var.f33663a) && this.b.equals(b0Var.b) && this.f33664c == b0Var.f33664c && this.f33665d == b0Var.f33665d && this.f33666e == b0Var.f33666e;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + defpackage.w.c(defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.d(this.f33663a.hashCode() * 31, 31, this.b), 31, this.f33664c), 31, this.f33665d), 31, this.f33666e);
    }

    public final String toString() {
        StringBuilder sbN = com.appsflyer.internal.k.n(this.f33663a, this.b, "Content(documents=", ", controllers=", ", applyToAllVisible=");
        com.airbnb.lottie.compose.a.A(sbN, this.f33664c, ", applyToAllChecked=", this.f33665d, ", applyToAllEnabled=");
        return defpackage.w.q(sbN, this.f33666e, ", isAddDocumentsVisible=true)");
    }
}
