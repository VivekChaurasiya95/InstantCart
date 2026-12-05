package in.swiggy.koordinates.compass.core.dataModels;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.core.e f84847a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f84848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f84849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f84850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f84851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f84852g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f84853h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f84854i;

    public a(in.swiggy.koordinates.core.e eVar, double d2, long j2, long j3, int i2, long j4, long j5, float f2, boolean z) {
        this.f84847a = eVar;
        this.b = d2;
        this.f84848c = j2;
        this.f84849d = j3;
        this.f84850e = i2;
        this.f84851f = j4;
        this.f84852g = j5;
        this.f84853h = f2;
        this.f84854i = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f84847a.equals(aVar.f84847a) && Double.compare(this.b, aVar.b) == 0 && this.f84848c == aVar.f84848c && this.f84849d == aVar.f84849d && this.f84850e == aVar.f84850e && this.f84851f == aVar.f84851f && this.f84852g == aVar.f84852g && Float.compare(this.f84853h, aVar.f84853h) == 0 && this.f84854i == aVar.f84854i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f84854i) + a1.c(this.f84853h, androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.b(this.f84850e, androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(a1.b(this.b, this.f84847a.hashCode() * 31, 31), 31, this.f84848c), 31, this.f84849d), 31), 31, this.f84851f), 31, this.f84852g), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GpsLocation(latLng=");
        sb.append(this.f84847a);
        sb.append(", accuracy=");
        sb.append(this.b);
        sb.append(", time=");
        sb.append(this.f84848c);
        sb.append(", timeSinceBootInNs=");
        sb.append(this.f84849d);
        sb.append(", attempt=");
        sb.append(this.f84850e);
        sb.append(", timeToFetch=");
        sb.append(this.f84851f);
        sb.append(", staleness=");
        sb.append(this.f84852g);
        sb.append(", speed=");
        sb.append(this.f84853h);
        sb.append(", isMock=");
        return androidx.camera.camera2.internal.l.x(sb, this.f84854i, ')');
    }
}
