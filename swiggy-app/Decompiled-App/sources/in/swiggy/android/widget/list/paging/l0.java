package in.swiggy.android.widget.list.paging;

/* JADX INFO: loaded from: classes8.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f74695a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f74696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f74697d;

    public l0(int i2, int i3, int i4, boolean z) {
        this.f74695a = i2;
        this.b = i3;
        this.f74696c = i4;
        this.f74697d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return this.f74695a == l0Var.f74695a && this.b == l0Var.b && this.f74696c == l0Var.f74696c && this.f74697d == l0Var.f74697d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f74697d) + androidx.camera.camera2.internal.l.b(this.f74696c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f74695a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = defpackage.w.u("WidgetViewportHint(lastVisibleIndex=", ", totalItemCount=", this.f74695a, this.b, ", contentItemCount=");
        sbU.append(this.f74696c);
        sbU.append(", isRefreshing=");
        sbU.append(this.f74697d);
        sbU.append(")");
        return sbU.toString();
    }
}
