package androidx.compose.ui.text.android;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8316a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8317c;

    public f(int i2, int i3, boolean z) {
        this.f8316a = i2;
        this.b = i3;
        this.f8317c = z;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.f8316a;
    }

    public final boolean c() {
        return this.f8317c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f8316a == fVar.f8316a && this.b == fVar.b && this.f8317c == fVar.f8317c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8317c) + androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f8316a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BidiRun(start=");
        sb.append(this.f8316a);
        sb.append(", end=");
        sb.append(this.b);
        sb.append(", isRtl=");
        return androidx.camera.camera2.internal.l.x(sb, this.f8317c, ')');
    }
}
