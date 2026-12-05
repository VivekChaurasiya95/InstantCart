package in.swiggy.android.commonapp_kit.feature.header;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f31831a;
    public final Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f31833d;

    public /* synthetic */ a(Boolean bool, String str, String str2, int i2) {
        this(false, (i2 & 2) != 0 ? null : bool, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f31831a == aVar.f31831a && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f31832c, aVar.f31832c) && Intrinsics.e(this.f31833d, aVar.f31833d);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f31831a) * 31;
        Boolean bool = this.b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.f31832c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f31833d;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HeaderSlaData(isLoading=");
        sb.append(this.f31831a);
        sb.append(", isServiceable=");
        sb.append(this.b);
        sb.append(", slaValue=");
        return l.w(sb, this.f31832c, ", slaUnit=", this.f31833d, ")");
    }

    public a(boolean z, Boolean bool, String str, String str2) {
        this.f31831a = z;
        this.b = bool;
        this.f31832c = str;
        this.f31833d = str2;
    }
}
