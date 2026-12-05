package in.swiggy.android.exoplayer;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47603a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47604c;

    public a(int i2, String str, String str2) {
        this.f47603a = i2;
        this.b = str;
        this.f47604c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f47603a == aVar.f47603a && this.b.equals(aVar.b) && this.f47604c.equals(aVar.f47604c);
    }

    public final int hashCode() {
        return this.f47604c.hashCode() + w.b(Integer.hashCode(this.f47603a) * 31, 31, this.b);
    }

    public final String toString() {
        return l.v(androidx.compose.ui.unit.a.n(this.f47603a, "ReportedVideoError(code=", ", name=", this.b, ", message="), this.f47604c, ")");
    }
}
