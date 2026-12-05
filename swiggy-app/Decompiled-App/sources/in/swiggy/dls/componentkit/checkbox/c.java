package in.swiggy.dls.componentkit.checkbox;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.graphics.a0;
import defpackage.w;
import kotlin.u;
import kotlin.v;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f80253a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f80254c;

    public c(long j2, long j3, long j4) {
        this.f80253a = j2;
        this.b = j3;
        this.f80254c = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return a0.d(this.f80253a, cVar.f80253a) && a0.d(this.b, cVar.b) && a0.d(this.f80254c, cVar.f80254c);
    }

    public final int hashCode() {
        int i2 = a0.f7016l;
        u uVar = v.b;
        return Long.hashCode(this.f80254c) + l.c(Long.hashCode(this.f80253a) * 31, 31, this.b);
    }

    public final String toString() {
        String strJ = a0.j(this.f80253a);
        String strJ2 = a0.j(this.b);
        return l.v(w.w("DlsCheckboxColors(checked=", strJ, ", unchecked=", strJ2, ", disabled="), a0.j(this.f80254c), ")");
    }
}
