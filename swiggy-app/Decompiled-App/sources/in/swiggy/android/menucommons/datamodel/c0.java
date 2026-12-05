package in.swiggy.android.menucommons.datamodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56047a;
    public final in.swiggy.android.menu.header.u b;

    public c0(String str, in.swiggy.android.menu.header.u uVar) {
        str.getClass();
        this.f56047a = str;
        this.b = uVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            return Intrinsics.e(this.f56047a, c0Var.f56047a) && this.b == c0Var.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f56047a.hashCode() * 31);
    }

    public final String toString() {
        return "LeaveGroupCart(groupCartId=" + this.f56047a + ", refreshMenu=" + this.b + ")";
    }
}
