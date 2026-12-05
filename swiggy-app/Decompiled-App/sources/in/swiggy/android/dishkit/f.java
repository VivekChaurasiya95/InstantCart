package in.swiggy.android.dishkit;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43870a;
    public final androidx.compose.foundation.i b;

    public f(String str, androidx.compose.foundation.i iVar) {
        this.f43870a = str;
        this.b = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            return this.f43870a.equals(fVar.f43870a) && this.b == fVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f43870a.hashCode() * 31);
    }

    public final String toString() {
        return "SubscribeMenuItemChanged(menuId=" + this.f43870a + ", disposable=" + this.b + ")";
    }
}
