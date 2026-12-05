package coil3.network;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13760a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f13761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f13762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final coil3.network.ktor3.internal.c f13763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f13764f;

    public m(int i2, long j2, long j3, k kVar, coil3.network.ktor3.internal.c cVar, Object obj) {
        this.f13760a = i2;
        this.b = j2;
        this.f13761c = j3;
        this.f13762d = kVar;
        this.f13763e = cVar;
        this.f13764f = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f13760a == mVar.f13760a && this.b == mVar.b && this.f13761c == mVar.f13761c && Intrinsics.e(this.f13762d, mVar.f13762d) && Intrinsics.e(this.f13763e, mVar.f13763e) && Intrinsics.e(this.f13764f, mVar.f13764f);
    }

    public final int hashCode() {
        int iD = androidx.activity.a.d(this.f13762d.f13737a, androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(this.f13760a * 31, 31, this.b), 31, this.f13761c), 31);
        coil3.network.ktor3.internal.c cVar = this.f13763e;
        int iHashCode = (iD + (cVar == null ? 0 : cVar.f13756a.hashCode())) * 31;
        Object obj = this.f13764f;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkResponse(code=");
        sb.append(this.f13760a);
        sb.append(", requestMillis=");
        sb.append(this.b);
        androidx.camera.camera2.internal.l.C(this.f13761c, ", responseMillis=", ", headers=", sb);
        sb.append(this.f13762d);
        sb.append(", body=");
        sb.append(this.f13763e);
        sb.append(", delegate=");
        return androidx.activity.a.o(sb, this.f13764f, ")");
    }
}
