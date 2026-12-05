package in.swiggy.android.menucommons.datamodel;

/* JADX INFO: loaded from: classes6.dex */
public final class d1 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56051a;

    public d1(String str) {
        this.f56051a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d1) && this.f56051a.equals(((d1) obj).f56051a);
    }

    public final int hashCode() {
        return this.f56051a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("UpdateCartInitialisationSource(source=", this.f56051a, ")");
    }
}
