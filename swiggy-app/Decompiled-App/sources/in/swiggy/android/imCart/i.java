package in.swiggy.android.imCart;

/* JADX INFO: loaded from: classes6.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f52369a;
    public final boolean b;

    public i(boolean z, boolean z2) {
        this.f52369a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f52369a == iVar.f52369a && this.b == iVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + defpackage.w.c(Boolean.hashCode(this.f52369a) * 31, 31, this.b);
    }

    public final String toString() {
        return "BxGyFreebieSelectionOverride(selected=" + this.f52369a + ", previousSelection=" + this.b + ", isPending=true)";
    }
}
