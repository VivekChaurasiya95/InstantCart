package in.swiggy.android.widget.faq.compose;

import in.swiggy.android.widget.compose.kit.u;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f71430a;

    public h(int i2) {
        this.f71430a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f71430a == ((h) obj).f71430a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f71430a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f71430a, "FaqItemImpression(position=", ")");
    }
}
