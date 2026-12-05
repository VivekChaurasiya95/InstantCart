package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class n0 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mndutils.model.h f57336a;

    public n0(in.swiggy.android.mndutils.model.h hVar) {
        this.f57336a = hVar;
    }

    public final in.swiggy.android.mndutils.model.h a() {
        return this.f57336a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n0) && this.f57336a.equals(((n0) obj).f57336a);
    }

    public final int hashCode() {
        return this.f57336a.hashCode();
    }

    public final String toString() {
        return "ItemPassConfigAvailable(config=" + this.f57336a + ")";
    }
}
