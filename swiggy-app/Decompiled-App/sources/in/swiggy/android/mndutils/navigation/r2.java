package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class r2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mndutils.model.g f57369a;

    public r2(in.swiggy.android.mndutils.model.g gVar) {
        this.f57369a = gVar;
    }

    public final in.swiggy.android.mndutils.model.g a() {
        return this.f57369a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r2) && this.f57369a.equals(((r2) obj).f57369a);
    }

    public final int hashCode() {
        return this.f57369a.hashCode();
    }

    public final String toString() {
        return "SetHeaderDetails(headerConfig=" + this.f57369a + ")";
    }
}
