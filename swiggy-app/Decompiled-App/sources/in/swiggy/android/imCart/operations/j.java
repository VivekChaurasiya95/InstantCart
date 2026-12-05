package in.swiggy.android.imCart.operations;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f52433a;
    public final boolean b;

    public j(i iVar, boolean z) {
        this.f52433a = iVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f52433a, jVar.f52433a) && this.b == jVar.b;
    }

    public final int hashCode() {
        i iVar = this.f52433a;
        return Boolean.hashCode(this.b) + ((iVar == null ? 0 : iVar.hashCode()) * 31);
    }

    public final String toString() {
        return "CartSyncUpdate(cartOps=" + this.f52433a + ", succeeded=" + this.b + ")";
    }
}
