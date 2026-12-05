package in.swiggy.kmm.asseturlbuilder.v2.transformer.provider;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.ImageFormat;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.ImageQuality;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.ScaleType;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f84756a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageFormat f84757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageQuality f84758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ScaleType f84759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f84760f;

    public c(int i2, int i3, ImageFormat imageFormat, ImageQuality imageQuality, ScaleType scaleType, boolean z) {
        imageFormat.getClass();
        imageQuality.getClass();
        scaleType.getClass();
        this.f84756a = i2;
        this.b = i3;
        this.f84757c = imageFormat;
        this.f84758d = imageQuality;
        this.f84759e = scaleType;
        this.f84760f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f84756a == cVar.f84756a && this.b == cVar.b && this.f84757c == cVar.f84757c && this.f84758d == cVar.f84758d && this.f84759e == cVar.f84759e && this.f84760f == cVar.f84760f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v9, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final int hashCode() {
        int iHashCode = (this.f84759e.hashCode() + ((this.f84758d.hashCode() + ((this.f84757c.hashCode() + l.b(this.b, Integer.hashCode(this.f84756a) * 31, 31)) * 31)) * 31)) * 31;
        boolean z = this.f84760f;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        return ((iHashCode + r3) * 961) + 1;
    }

    public final String toString() {
        StringBuilder sbU = w.u("ImageTransformationParams(width=", ", height=", this.f84756a, this.b, ", format=");
        sbU.append(this.f84757c);
        sbU.append(", quality=");
        sbU.append(this.f84758d);
        sbU.append(", scaleType=");
        sbU.append(this.f84759e);
        sbU.append(", isGrayScale=");
        sbU.append(this.f84760f);
        sbU.append(", isCircular=false, isLossy=true)");
        return sbU.toString();
    }
}
