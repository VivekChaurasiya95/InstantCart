package in.swiggy.android.searchresults;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f63995a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f63996c;

    public /* synthetic */ d(int i2, int i3, int i4, int i5) {
        this(i2, (i4 & 2) != 0 ? in.swiggy.android.commonsui.ui.g.dimen_8dp : i3, in.swiggy.android.commonsui.ui.f.pale_grey_two);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f63995a == dVar.f63995a && this.b == dVar.b && this.f63996c == dVar.f63996c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f63996c) + androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f63995a) * 31, 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(defpackage.w.u("DividerData(index=", ", padding=", this.f63995a, this.b, ", color="), this.f63996c, ")");
    }

    public d(int i2, int i3, int i4) {
        this.f63995a = i2;
        this.b = i3;
        this.f63996c = i4;
    }
}
