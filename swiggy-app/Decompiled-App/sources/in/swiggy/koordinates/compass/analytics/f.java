package in.swiggy.koordinates.compass.analytics;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f84827a;
    public String b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f84828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f84829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f84830e;

    public f(String str, String str2, String str3, c cVar) {
        this.f84827a = str;
        this.f84828c = str2;
        this.f84829d = str3;
        this.f84830e = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f84827a, fVar.f84827a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f84828c, fVar.f84828c) && Intrinsics.e(this.f84829d, fVar.f84829d) && Intrinsics.e(this.f84830e, fVar.f84830e);
    }

    public final int hashCode() {
        String str = this.f84827a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f84828c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f84829d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        c cVar = this.f84830e;
        return iHashCode4 + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        return "GpsOffLocationAttributes(lastOrderId=" + this.f84827a + ", xpFlag=" + this.b + ", lastOrderInstanceId=" + this.f84828c + ", lastDeliveredAddress=" + this.f84829d + ", lastOrderFinalAddressInfo=" + this.f84830e + ')';
    }
}
