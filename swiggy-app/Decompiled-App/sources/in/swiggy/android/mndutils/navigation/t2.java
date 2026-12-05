package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class t2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57385a;

    public t2(String str) {
        this.f57385a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t2) && this.f57385a.equals(((t2) obj).f57385a);
    }

    public final int hashCode() {
        return this.f57385a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("SetHideOverlayXpVariant(variant=", this.f57385a, ")");
    }
}
