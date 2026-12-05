package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Size f1324a;
    public final Rect b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1325c;

    public g(int i2, Rect rect, Size size) {
        this.f1324a = size;
        this.b = rect;
        this.f1325c = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f1324a.equals(gVar.f1324a) && this.b.equals(gVar.b) && this.f1325c == gVar.f1325c;
    }

    public final int hashCode() {
        return this.f1325c ^ ((((this.f1324a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResolutionInfoInternal{resolution=");
        sb.append(this.f1324a);
        sb.append(", cropRect=");
        sb.append(this.b);
        sb.append(", rotationDegrees=");
        return androidx.camera.camera2.internal.l.r(sb, this.f1325c, "}");
    }
}
