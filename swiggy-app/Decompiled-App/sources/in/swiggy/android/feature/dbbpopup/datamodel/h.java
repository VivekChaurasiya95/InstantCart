package in.swiggy.android.feature.dbbpopup.datamodel;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f48330a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f48331c;

    public h(int i2, int i3, String str) {
        str.getClass();
        this.f48330a = i2;
        this.b = i3;
        this.f48331c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f48330a == hVar.f48330a && this.b == hVar.b && Intrinsics.e(this.f48331c, hVar.f48331c);
    }

    public final int hashCode() {
        return this.f48331c.hashCode() + l.b(this.b, Integer.hashCode(this.f48330a) * 31, 31);
    }

    public final String toString() {
        return l.v(w.u("ImageInfo(width=", ", height=", this.f48330a, this.b, ", id="), this.f48331c, ")");
    }
}
