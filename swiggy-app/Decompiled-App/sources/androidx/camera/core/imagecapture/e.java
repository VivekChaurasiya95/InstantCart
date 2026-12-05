package androidx.camera.core.imagecapture;

import androidx.camera.core.ImageCaptureException;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1351a;
    public final ImageCaptureException b;

    public e(int i2, ImageCaptureException imageCaptureException) {
        this.f1351a = i2;
        this.b = imageCaptureException;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f1351a == eVar.f1351a && this.b.equals(eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.f1351a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "CaptureError{requestId=" + this.f1351a + ", imageCaptureException=" + this.b + "}";
    }
}
