package in.swiggy.dls.im.componentkit.addbutton.compose;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.graphics.a0;
import defpackage.w;
import kotlin.u;
import kotlin.v;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f83422a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f83423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f83424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f83425e;

    public a(long j2, long j3, long j4, long j5, long j6) {
        this.f83422a = j2;
        this.b = j3;
        this.f83423c = j4;
        this.f83424d = j5;
        this.f83425e = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return a0.d(this.f83422a, aVar.f83422a) && a0.d(this.b, aVar.b) && a0.d(this.f83423c, aVar.f83423c) && a0.d(this.f83424d, aVar.f83424d) && a0.d(this.f83425e, aVar.f83425e);
    }

    public final int hashCode() {
        int i2 = a0.f7016l;
        u uVar = v.b;
        return Long.hashCode(this.f83425e) + l.c(l.c(l.c(Long.hashCode(this.f83422a) * 31, 31, this.b), 31, this.f83423c), 31, this.f83424d);
    }

    public final String toString() {
        String strJ = a0.j(this.f83422a);
        String strJ2 = a0.j(this.b);
        String strJ3 = a0.j(this.f83423c);
        String strJ4 = a0.j(this.f83424d);
        String strJ5 = a0.j(this.f83425e);
        StringBuilder sbW = w.w("ImAddButtonColors(buttonBackground=", strJ, ", gradient=", strJ2, ", gradientBorder=");
        androidx.compose.ui.unit.a.z(sbW, strJ3, ", pressedOverlay=", strJ4, ", icon=");
        return l.v(sbW, strJ5, ")");
    }
}
