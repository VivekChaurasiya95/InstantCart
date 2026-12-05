package androidx.camera.camera2.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f939a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f941d;

    public c(int i2, int i3, boolean z, boolean z2) {
        this.f939a = i2;
        this.b = i3;
        this.f940c = z;
        this.f941d = z2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f939a == cVar.f939a && this.b == cVar.b && this.f940c == cVar.f940c && this.f941d == cVar.f941d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f939a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ (this.f940c ? 1231 : 1237)) * 1000003) ^ (this.f941d ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FeatureSettings{cameraMode=");
        sb.append(this.f939a);
        sb.append(", requiredMaxBitDepth=");
        sb.append(this.b);
        sb.append(", previewStabilizationOn=");
        sb.append(this.f940c);
        sb.append(", ultraHdrOn=");
        return defpackage.w.q(sb, this.f941d, "}");
    }
}
