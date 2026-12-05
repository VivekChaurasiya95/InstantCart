package in.swiggy.android.composer.common;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37637a;
    public final in.swiggy.android.dls.icon.compose.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.icon.compose.b f37638c;

    public a0(String str, in.swiggy.android.dls.icon.compose.b bVar, in.swiggy.android.dls.icon.compose.b bVar2) {
        str.getClass();
        this.f37637a = str;
        this.b = bVar;
        this.f37638c = bVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Intrinsics.e(this.f37637a, a0Var.f37637a) && Intrinsics.e(this.b, a0Var.b) && Intrinsics.e(this.f37638c, a0Var.f37638c);
    }

    public final int hashCode() {
        int iHashCode = this.f37637a.hashCode() * 31;
        in.swiggy.android.dls.icon.compose.b bVar = this.b;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        in.swiggy.android.dls.icon.compose.b bVar2 = this.f37638c;
        return iHashCode2 + (bVar2 != null ? bVar2.hashCode() : 0);
    }

    public final String toString() {
        return "TabBarItem(title=" + this.f37637a + ", selectedIcon=" + this.b + ", unselectedIcon=" + this.f37638c + ")";
    }
}
