package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class sd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35582a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f35584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f35585e;

    public sd(String str, int i2, int i3, List list, long j2) {
        list.getClass();
        this.f35582a = str;
        this.b = i2;
        this.f35583c = i3;
        this.f35584d = list;
        this.f35585e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sd)) {
            return false;
        }
        sd sdVar = (sd) obj;
        return this.f35582a.equals(sdVar.f35582a) && this.b == sdVar.b && this.f35583c == sdVar.f35583c && Intrinsics.e(this.f35584d, sdVar.f35584d) && this.f35585e == sdVar.f35585e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f35585e) + androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.f35583c, androidx.camera.camera2.internal.l.b(this.b, this.f35582a.hashCode() * 31, 31), 31), 31, this.f35584d);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "Lottie(url=", this.f35582a, ", assetRes=", ", repeatCount=");
        sbR.append(this.f35583c);
        sbR.append(", quotes=");
        sbR.append(this.f35584d);
        sbR.append(", quoteRefreshIntervalMillis=");
        return defpackage.w.i(this.f35585e, ")", sbR);
    }
}
