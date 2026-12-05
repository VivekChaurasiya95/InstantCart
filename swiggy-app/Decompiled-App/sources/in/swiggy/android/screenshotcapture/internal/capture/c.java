package in.swiggy.android.screenshotcapture.internal.capture;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f63033a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f63034c;

    public c(Bitmap bitmap, int i2, int i3) {
        bitmap.getClass();
        this.f63033a = bitmap;
        this.b = i2;
        this.f63034c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f63033a, cVar.f63033a) && this.b == cVar.b && this.f63034c == cVar.f63034c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f63034c) + androidx.camera.camera2.internal.l.b(this.b, this.f63033a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Grabbed(bitmap=");
        sb.append(this.f63033a);
        sb.append(", sourceWidthPx=");
        sb.append(this.b);
        sb.append(", sourceHeightPx=");
        return androidx.camera.camera2.internal.l.r(sb, this.f63034c, ")");
    }
}
