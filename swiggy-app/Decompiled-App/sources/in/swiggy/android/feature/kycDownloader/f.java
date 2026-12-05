package in.swiggy.android.feature.kycDownloader;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49222a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f49223c;

    public f(String str, float f2, String str2) {
        str.getClass();
        str2.getClass();
        this.f49222a = str;
        this.b = str2;
        this.f49223c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f49222a, fVar.f49222a) && Intrinsics.e(this.b, fVar.b) && Float.compare(this.f49223c, fVar.f49223c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f49223c) + w.b(this.f49222a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.activity.a.h(this.f49223c, ")", w.w("InstallState(title=", this.f49222a, ", subtitle=", this.b, ", downloadProgress="));
    }
}
