package in.swiggy.android.track.v4.navigation;

/* JADX INFO: loaded from: classes7.dex */
public final class f1 extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f66865a;

    public f1(float f2) {
        this.f66865a = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f1) && Float.compare(this.f66865a, ((f1) obj).f66865a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f66865a);
    }

    public final String toString() {
        return androidx.appcompat.widget.a1.j("UpdateMapBottomPaddingWithHalfCardOffset(slideOffset=", this.f66865a, ")");
    }
}
