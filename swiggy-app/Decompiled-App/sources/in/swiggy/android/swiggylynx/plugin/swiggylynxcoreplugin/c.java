package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f65722a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65724d;

    public c(String str, String str2, String str3, boolean z) {
        this.f65722a = str;
        this.b = z;
        this.f65723c = str2;
        this.f65724d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f65722a.equals(cVar.f65722a) && this.b == cVar.b && Intrinsics.e(this.f65723c, cVar.f65723c) && Intrinsics.e(this.f65724d, cVar.f65724d);
    }

    public final int hashCode() {
        int iC = w.c(this.f65722a.hashCode() * 31, 31, this.b);
        String str = this.f65723c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f65724d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.w(com.airbnb.lottie.compose.a.r("LaunchMenuFromRestIdPayload(restId=", this.f65722a, ", refreshPage=", this.b, ", query="), this.f65723c, ", source=", this.f65724d, ")");
    }
}
