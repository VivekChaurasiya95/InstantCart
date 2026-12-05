package in.swiggy.android.utils.deviceinfo;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68016a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f68017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f68018d;

    public a(String str, String str2, int i2, long j2) {
        this.f68016a = str;
        this.b = str2;
        this.f68017c = i2;
        this.f68018d = j2;
    }

    public final int a() {
        return this.f68017c;
    }

    public final String b() {
        return this.f68016a;
    }

    public final String c() {
        return this.b;
    }

    public final long d() {
        return this.f68018d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f68016a, aVar.f68016a) && Intrinsics.e(this.b, aVar.b) && this.f68017c == aVar.f68017c && this.f68018d == aVar.f68018d;
    }

    public final int hashCode() {
        String str = this.f68016a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return Long.hashCode(this.f68018d) + l.b(this.f68017c, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DeviceInfo(socManufacturer=", this.f68016a, ", socModel=", this.b, ", processorCount=");
        sbW.append(this.f68017c);
        sbW.append(", totalMemoryInBytes=");
        sbW.append(this.f68018d);
        sbW.append(")");
        return sbW.toString();
    }
}
