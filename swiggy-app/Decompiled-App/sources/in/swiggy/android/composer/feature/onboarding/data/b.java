package in.swiggy.android.composer.feature.onboarding.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38107a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38108c;

    public b(String str, String str2, String str3) {
        this.f38107a = str;
        this.b = str2;
        this.f38108c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f38107a, bVar.f38107a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f38108c, bVar.f38108c);
    }

    public final int hashCode() {
        String str = this.f38107a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f38108c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return l.v(w.w("CTA(link=", this.f38107a, ", type=", this.b, ", text="), this.f38108c, ")");
    }
}
