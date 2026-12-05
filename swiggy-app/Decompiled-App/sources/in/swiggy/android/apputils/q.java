package in.swiggy.android.apputils;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30380a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30381c;

    public q(String str, int i2, int i3) {
        this.f30380a = str;
        this.b = i2;
        this.f30381c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f30380a.equals(qVar.f30380a) && this.b == qVar.b && this.f30381c == qVar.f30381c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f30381c) + androidx.camera.camera2.internal.l.b(this.b, this.f30380a.hashCode() * 31, 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(androidx.activity.a.r(this.b, "VideoDecoderSupportKey(mimeType=", this.f30380a, ", width=", ", height="), this.f30381c, ")");
    }
}
