package in.swiggy.android.widget.animated.carousel.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f68901a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f68902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f68903d;

    public h(int i2, String str, String str2, String str3) {
        str3.getClass();
        this.f68901a = i2;
        this.b = str;
        this.f68902c = str2;
        this.f68903d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f68901a == hVar.f68901a && this.b.equals(hVar.b) && this.f68902c.equals(hVar.f68902c) && Intrinsics.e(this.f68903d, hVar.f68903d);
    }

    public final int hashCode() {
        return this.f68903d.hashCode() + w.b(w.b(Integer.hashCode(this.f68901a) * 31, 31, this.b), 31, this.f68902c);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(androidx.compose.ui.unit.a.n(this.f68901a, "PlaybackError(errorCode=", ", errorCodeName=", this.b, ", message="), this.f68902c, ", videoUrl=", this.f68903d, ")");
    }
}
