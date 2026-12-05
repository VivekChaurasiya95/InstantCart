package in.swiggy.android.notificationkit.models;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60377a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f60380e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f60381f;

    public b(int i2, String str, String str2, String str3, String str4, String str5) {
        str2 = (i2 & 2) != 0 ? "" : str2;
        str3 = (i2 & 4) != 0 ? null : str3;
        str5 = (i2 & 16) != 0 ? null : str5;
        boolean z = (i2 & 32) == 0;
        this.f60377a = str;
        this.b = str2;
        this.f60378c = str3;
        this.f60379d = str4;
        this.f60380e = str5;
        this.f60381f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f60377a.equals(bVar.f60377a) && this.b.equals(bVar.b) && Intrinsics.e(this.f60378c, bVar.f60378c) && this.f60379d.equals(bVar.f60379d) && Intrinsics.e(this.f60380e, bVar.f60380e) && this.f60381f == bVar.f60381f;
    }

    public final int hashCode() {
        int iB = w.b(this.f60377a.hashCode() * 31, 31, this.b);
        String str = this.f60378c;
        int iB2 = w.b((iB + (str == null ? 0 : str.hashCode())) * 31, 31, this.f60379d);
        String str2 = this.f60380e;
        return Boolean.hashCode(this.f60381f) + ((iB2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("LiveUpdateAction(title=", this.f60377a, ", deeplink=", this.b, ", icon=");
        androidx.compose.ui.unit.a.z(sbW, this.f60378c, ", actionKey=", this.f60379d, ", landingActivity=");
        return x0.n(sbW, this.f60380e, ", routeWithPnClick=", this.f60381f, ")");
    }
}
