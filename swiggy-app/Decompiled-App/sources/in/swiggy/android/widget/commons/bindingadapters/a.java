package in.swiggy.android.widget.commons.bindingadapters;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f69519a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f69520c;

    public a(boolean z, int i2, int i3) {
        this.f69519a = z;
        this.b = i2;
        this.f69520c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f69519a == aVar.f69519a && this.b == aVar.b && this.f69520c == aVar.f69520c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f69520c) + l.b(this.b, Boolean.hashCode(this.f69519a) * 31, 31);
    }

    public final String toString() {
        return l.r(com.google.android.gms.internal.ads.a.i("ByteState(shouldPlay=", ", position=", this.b, ", totalSize=", this.f69519a), this.f69520c, ")");
    }
}
