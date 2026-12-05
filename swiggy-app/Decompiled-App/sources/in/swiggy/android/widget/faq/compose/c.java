package in.swiggy.android.widget.faq.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f71421a;

    public c(int i2) {
        this.f71421a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f71421a == ((c) obj).f71421a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f71421a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f71421a, "FaqHyperLinkClickAction(position=", ")");
    }
}
