package in.swiggy.android.composer.dls;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.graphics.a0;
import defpackage.w;
import kotlin.u;
import kotlin.v;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37769a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f37770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f37771d;

    public a(int i2, int i3, long j2, long j3) {
        this.f37769a = i2;
        this.b = i3;
        this.f37770c = j2;
        this.f37771d = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f37769a == aVar.f37769a && this.b == aVar.b && a0.d(this.f37770c, aVar.f37770c) && a0.d(this.f37771d, aVar.f37771d);
    }

    public final int hashCode() {
        int iB = l.b(this.b, Integer.hashCode(this.f37769a) * 31, 31);
        int i2 = a0.f7016l;
        u uVar = v.b;
        return Long.hashCode(this.f37771d) + l.c(iB, 31, this.f37770c);
    }

    public final String toString() {
        return l.w(w.u("ClippedCircularProgressBarState(progressBarSize=", ", strokeWidth=", this.f37769a, this.b, ", color="), a0.j(this.f37770c), ", backgroundColor=", a0.j(this.f37771d), ")");
    }
}
