package in.swiggy.android.menucommons.datamodel;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f56039a;

    public a(int i2) {
        this.f56039a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f56039a == ((a) obj).f56039a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f56039a) + 1215356747;
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f56039a, "ChangeBrandPagesState(tag=MenuFragmentViewModel, state=", ")");
    }
}
