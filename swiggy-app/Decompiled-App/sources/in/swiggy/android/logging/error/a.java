package in.swiggy.android.logging.error;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55572a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f55573c;

    public a(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.f55572a = str;
        this.b = str2;
        this.f55573c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f55572a, aVar.f55572a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f55573c, aVar.f55573c);
    }

    public final int hashCode() {
        int iB = w.b(this.f55572a.hashCode() * 31, 31, this.b);
        String str = this.f55573c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return l.v(w.w("ErrorScreenAnalyticsData(hostScreen=", this.f55572a, ", hostScreenLaunchSource=", this.b, ", objectValue="), this.f55573c, ")");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(String str, String str2) {
        this(str, str2, null);
        str.getClass();
        str2.getClass();
    }
}
