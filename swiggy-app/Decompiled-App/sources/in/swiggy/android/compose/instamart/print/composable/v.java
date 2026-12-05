package in.swiggy.android.compose.instamart.print.composable;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33585a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33586c;

    public v(String str, boolean z, String str2) {
        str.getClass();
        this.f33585a = str;
        this.b = z;
        this.f33586c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.e(this.f33585a, vVar.f33585a) && this.b == vVar.b && Intrinsics.e(this.f33586c, vVar.f33586c);
    }

    public final int hashCode() {
        int iC = w.c(this.f33585a.hashCode() * 31, 31, this.b);
        String str = this.f33586c;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(com.airbnb.lottie.compose.a.r("UploadStatusSummaryItem(fileName=", this.f33585a, ", isSuccess=", this.b, ", errorMessage="), this.f33586c, ")");
    }
}
