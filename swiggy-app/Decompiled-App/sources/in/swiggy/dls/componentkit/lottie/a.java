package in.swiggy.dls.componentkit.lottie;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80911a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f80912c;

    public a(String str, int i2, int i3) {
        str.getClass();
        this.f80911a = str;
        this.b = i2;
        this.f80912c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f80911a, aVar.f80911a) && this.b == aVar.b && this.f80912c == aVar.f80912c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f80912c) + l.b(this.b, this.f80911a.hashCode() * 31, 31);
    }

    public final String toString() {
        return l.r(androidx.activity.a.r(this.b, "LottieDataModel(lottieUrl=", this.f80911a, ", lottieRepeatMode=", ", lottieRepeatCount="), this.f80912c, ")");
    }
}
