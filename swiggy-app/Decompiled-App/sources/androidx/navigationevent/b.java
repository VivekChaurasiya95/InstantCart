package androidx.navigationevent;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11214a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f11215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f11216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f11217e;

    public b(float f2, float f3, float f4, int i2, long j2) {
        this.f11214a = i2;
        this.b = f2;
        this.f11215c = f3;
        this.f11216d = f4;
        this.f11217e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            return this.f11215c == bVar.f11215c && this.f11216d == bVar.f11216d && this.b == bVar.b && this.f11214a == bVar.f11214a && this.f11217e == bVar.f11217e;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f11217e) + androidx.camera.camera2.internal.l.b(this.f11214a, a1.c(this.b, a1.c(this.f11216d, Float.hashCode(this.f11215c) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigationEvent(touchX=");
        sb.append(this.f11215c);
        sb.append(", touchY=");
        sb.append(this.f11216d);
        sb.append(", progress=");
        sb.append(this.b);
        sb.append(", swipeEdge=");
        sb.append(this.f11214a);
        sb.append(", frameTimeMillis=");
        return androidx.activity.a.n(sb, this.f11217e, ')');
    }
}
