package in.swiggy.android.dodigitalmenu.model.response;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f46017a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f46019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f46020e;

    public b(a aVar, int i2, String str, String str2, String str3) {
        this.f46017a = aVar;
        this.b = i2;
        this.f46018c = str;
        this.f46019d = str2;
        this.f46020e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f46017a, bVar.f46017a) && this.b == bVar.b && Intrinsics.e(this.f46018c, bVar.f46018c) && Intrinsics.e(this.f46019d, bVar.f46019d) && Intrinsics.e(this.f46020e, bVar.f46020e);
    }

    public final int hashCode() {
        a aVar = this.f46017a;
        int iB = l.b(this.b, (aVar == null ? 0 : aVar.hashCode()) * 31, 31);
        String str = this.f46018c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f46019d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f46020e;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuickActionResponse(data=");
        sb.append(this.f46017a);
        sb.append(", statusCode=");
        sb.append(this.b);
        sb.append(", statusMessage=");
        androidx.compose.ui.unit.a.z(sb, this.f46018c, ", statusTitle=", this.f46019d, ", ctaText=");
        return l.v(sb, this.f46020e, ")");
    }
}
