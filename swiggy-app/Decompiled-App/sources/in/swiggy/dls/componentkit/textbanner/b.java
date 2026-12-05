package in.swiggy.dls.componentkit.textbanner;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.dls.imageloading.e;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f82174a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f82175c;

    public b(int i2, int i3, e eVar) {
        this.f82174a = i2;
        this.b = i3;
        this.f82175c = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f82174a == bVar.f82174a && this.b == bVar.b && this.f82175c.equals(bVar.f82175c);
    }

    public final int hashCode() {
        return this.f82175c.hashCode() + l.b(this.b, Integer.hashCode(this.f82174a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("ImageConfig(width=", ", height=", this.f82174a, this.b, ", imageData=");
        sbU.append(this.f82175c);
        sbU.append(")");
        return sbU.toString();
    }
}
