package in.swiggy.android.widget.staggered.grid.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78721a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f78722c;

    public j(String str, String str2, int i2) {
        str.getClass();
        this.f78721a = str;
        this.b = str2;
        this.f78722c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f78721a, jVar.f78721a) && Intrinsics.e(this.b, jVar.b) && this.f78722c == jVar.f78722c;
    }

    public final int hashCode() {
        int iHashCode = this.f78721a.hashCode() * 31;
        String str = this.b;
        return Integer.hashCode(this.f78722c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(w.w("Lottie(lottieUrl=", this.f78721a, ", thumbnailImageId=", this.b, ", repeatCount="), this.f78722c, ")");
    }
}
