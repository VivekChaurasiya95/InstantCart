package in.swiggy.dls.im.componentkit.stackedWidget;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f84278a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f84279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f84280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f84281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f84282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f84283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f84284h;

    public a(long j2, int i2, int i3, int i4, float f2, float f3, float f4, float f5) {
        this.f84278a = j2;
        this.b = i2;
        this.f84279c = i3;
        this.f84280d = i4;
        this.f84281e = f2;
        this.f84282f = f3;
        this.f84283g = f4;
        this.f84284h = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f84278a == aVar.f84278a && this.b == aVar.b && this.f84279c == aVar.f84279c && this.f84280d == aVar.f84280d && Float.compare(this.f84281e, aVar.f84281e) == 0 && Float.compare(this.f84282f, aVar.f84282f) == 0 && Float.compare(this.f84283g, aVar.f84283g) == 0 && Float.compare(this.f84284h, aVar.f84284h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f84284h) + a1.c(this.f84283g, a1.c(this.f84282f, a1.c(this.f84281e, androidx.camera.camera2.internal.l.b(this.f84280d, androidx.camera.camera2.internal.l.b(this.f84279c, androidx.camera.camera2.internal.l.b(this.b, Long.hashCode(this.f84278a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarStyleConfig(durationMs=");
        sb.append(this.f84278a);
        sb.append(", heightDp=");
        sb.append(this.b);
        androidx.compose.ui.unit.a.r(this.f84279c, this.f84280d, ", barColor=", ", trackColor=", sb);
        sb.append(", topLeft=");
        sb.append(this.f84281e);
        sb.append(", topRight=");
        sb.append(this.f84282f);
        sb.append(", bottomLeft=");
        sb.append(this.f84283g);
        sb.append(", bottomRight=");
        sb.append(this.f84284h);
        sb.append(")");
        return sb.toString();
    }
}
