package in.swiggy.android.menucommons.datamodel;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56052a;
    public final in.swiggy.android.menu.header.u b;

    public e(String str, in.swiggy.android.menu.header.u uVar) {
        str.getClass();
        this.f56052a = str;
        this.b = uVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            return Intrinsics.e(this.f56052a, eVar.f56052a) && this.b == eVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f56052a.hashCode() * 31);
    }

    public final String toString() {
        return "DeleteGroupCart(groupCartId=" + this.f56052a + ", refreshMenu=" + this.b + ")";
    }
}
