package androidx.compose.ui.input.pointer;

import androidx.appcompat.widget.a1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7568a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f7571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f7572f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7573g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7574h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f7575i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f7576j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f7577k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f7578l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f7579m;

    public s(long j2, long j3, long j4, long j5, boolean z, float f2, int i2, boolean z2, ArrayList arrayList, long j6, float f3, long j7, long j8) {
        this.f7568a = j2;
        this.b = j3;
        this.f7569c = j4;
        this.f7570d = j5;
        this.f7571e = z;
        this.f7572f = f2;
        this.f7573g = i2;
        this.f7574h = z2;
        this.f7575i = arrayList;
        this.f7576j = j6;
        this.f7577k = f3;
        this.f7578l = j7;
        this.f7579m = j8;
    }

    public final boolean a() {
        return this.f7571e;
    }

    public final List b() {
        return this.f7575i;
    }

    public final long c() {
        return this.f7568a;
    }

    public final long d() {
        return this.f7579m;
    }

    public final long e() {
        return this.f7578l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return in.swiggy.android.listingkit.e.x(this.f7568a, sVar.f7568a) && this.b == sVar.b && androidx.compose.ui.geometry.b.b(this.f7569c, sVar.f7569c) && androidx.compose.ui.geometry.b.b(this.f7570d, sVar.f7570d) && this.f7571e == sVar.f7571e && Float.compare(this.f7572f, sVar.f7572f) == 0 && this.f7573g == sVar.f7573g && this.f7574h == sVar.f7574h && this.f7575i.equals(sVar.f7575i) && androidx.compose.ui.geometry.b.b(this.f7576j, sVar.f7576j) && Float.compare(this.f7577k, sVar.f7577k) == 0 && androidx.compose.ui.geometry.b.b(this.f7578l, sVar.f7578l) && androidx.compose.ui.geometry.b.b(this.f7579m, sVar.f7579m);
    }

    public final long f() {
        return this.f7570d;
    }

    public final long g() {
        return this.f7569c;
    }

    public final float h() {
        return this.f7572f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7579m) + androidx.camera.camera2.internal.l.c(a1.c(this.f7577k, androidx.camera.camera2.internal.l.c(androidx.activity.a.c(this.f7575i, defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f7573g, a1.c(this.f7572f, defpackage.w.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(Long.hashCode(this.f7568a) * 31, 31, this.b), 31, this.f7569c), 31, this.f7570d), 31, this.f7571e), 31), 31), 31, this.f7574h), 31), 31, this.f7576j), 31), 31, this.f7578l);
    }

    public final float i() {
        return this.f7577k;
    }

    public final long j() {
        return this.f7576j;
    }

    public final int k() {
        return this.f7573g;
    }

    public final long l() {
        return this.b;
    }

    public final String toString() {
        return "PointerInputEventData(id=" + ((Object) in.swiggy.android.listingkit.e.Q(this.f7568a)) + ", uptime=" + this.b + ", positionOnScreen=" + ((Object) androidx.compose.ui.geometry.b.i(this.f7569c)) + ", position=" + ((Object) androidx.compose.ui.geometry.b.i(this.f7570d)) + ", down=" + this.f7571e + ", pressure=" + this.f7572f + ", type=" + ((Object) a0.c(this.f7573g)) + ", activeHover=" + this.f7574h + ", historical=" + this.f7575i + ", scrollDelta=" + ((Object) androidx.compose.ui.geometry.b.i(this.f7576j)) + ", scaleGestureFactor=" + this.f7577k + ", panGestureOffset=" + ((Object) androidx.compose.ui.geometry.b.i(this.f7578l)) + ", originalEventPosition=" + ((Object) androidx.compose.ui.geometry.b.i(this.f7579m)) + ')';
    }
}
