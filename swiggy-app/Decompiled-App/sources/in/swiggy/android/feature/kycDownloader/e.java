package in.swiggy.android.feature.kycDownloader;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49221a;
    public final String b;

    public e(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f49221a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f49221a, eVar.f49221a) && Intrinsics.e(this.b, eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f49221a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("ErrorState(title=", this.f49221a, ", subtitle=", this.b, ")");
    }
}
