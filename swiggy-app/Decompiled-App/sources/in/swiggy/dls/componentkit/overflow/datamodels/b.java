package in.swiggy.dls.componentkit.overflow.datamodels;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f81455a;
    public final boolean b;

    public b(Drawable drawable, boolean z) {
        this.f81455a = drawable;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f81455a.equals(bVar.f81455a) && this.b == bVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f81455a.hashCode() * 31);
    }

    public final String toString() {
        return "RHSIcon(drawable=" + this.f81455a + ", useDynamicSize=" + this.b + ")";
    }
}
