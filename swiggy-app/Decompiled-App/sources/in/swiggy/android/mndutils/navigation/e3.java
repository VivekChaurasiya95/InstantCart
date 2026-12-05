package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class e3 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57257a;

    public e3(String str) {
        this.f57257a = str;
    }

    public final String a() {
        return this.f57257a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e3) && this.f57257a.equals(((e3) obj).f57257a);
    }

    public final int hashCode() {
        return this.f57257a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ShowCustomSnackBar(message=", this.f57257a, ")");
    }
}
