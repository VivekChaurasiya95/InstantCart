package in.swiggy.android.commonsui.glide.preload.monitor;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32267a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f32268c;

    public a(int i2, String str, long j2, long j3) {
        j2 = (i2 & 2) != 0 ? 0L : j2;
        j3 = (i2 & 4) != 0 ? 0L : j3;
        str.getClass();
        this.f32267a = str;
        this.b = j2;
        this.f32268c = j3;
    }

    public final long a() {
        return this.b - this.f32268c;
    }

    public final long b() {
        return this.b;
    }

    public final boolean c() {
        return (this.b == 0 || this.f32268c == 0 || a() <= 0) ? false : true;
    }

    public final void d(long j2) {
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f32267a, aVar.f32267a) && this.b == aVar.b && this.f32268c == aVar.f32268c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f32268c) + l.c(this.f32267a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.k(this.f32268c, ", imageInViewPortTime=", ")", androidx.compose.ui.unit.a.o(this.b, "ImagePreloadPerfData(imageUrl=", this.f32267a, ", resReadyTime="));
    }
}
