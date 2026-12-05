package in.swiggy.android.utils.launcher;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68042a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f68043c;

    public b(String str, boolean z, String str2) {
        str2.getClass();
        this.f68042a = str;
        this.b = z;
        this.f68043c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f68042a.equals(bVar.f68042a) && this.b == bVar.b && Intrinsics.e(this.f68043c, bVar.f68043c);
    }

    public final int hashCode() {
        return this.f68043c.hashCode() + w.c(w.b((((-963199909) * 31) + 1057930332) * 31, 31, this.f68042a), 31, this.b);
    }

    public final String toString() {
        return l.v(com.airbnb.lottie.compose.a.r("LauncherSessionData(screenName=im_launcher, isLaunchedFrom=im_launched_from, mapSecondParam=", this.f68042a, ", isFromPinnedShortcut=", this.b, ", launcherType="), this.f68043c, ")");
    }
}
