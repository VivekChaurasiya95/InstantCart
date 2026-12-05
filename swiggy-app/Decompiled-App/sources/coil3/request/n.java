package coil3.request;

import coil3.decode.DataSource;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final coil3.j f13839a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DataSource f13840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final coil3.memory.a f13841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f13842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f13843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f13844g;

    public n(coil3.j jVar, f fVar, DataSource dataSource, coil3.memory.a aVar, String str, boolean z, boolean z2) {
        this.f13839a = jVar;
        this.b = fVar;
        this.f13840c = dataSource;
        this.f13841d = aVar;
        this.f13842e = str;
        this.f13843f = z;
        this.f13844g = z2;
    }

    @Override // coil3.request.i
    public final f a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f13839a, nVar.f13839a) && Intrinsics.e(this.b, nVar.b) && this.f13840c == nVar.f13840c && Intrinsics.e(this.f13841d, nVar.f13841d) && Intrinsics.e(this.f13842e, nVar.f13842e) && this.f13843f == nVar.f13843f && this.f13844g == nVar.f13844g;
    }

    @Override // coil3.request.i
    public final coil3.j getImage() {
        return this.f13839a;
    }

    public final int hashCode() {
        int iHashCode = (this.f13840c.hashCode() + ((this.b.hashCode() + (this.f13839a.hashCode() * 31)) * 31)) * 31;
        coil3.memory.a aVar = this.f13841d;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str = this.f13842e;
        return Boolean.hashCode(this.f13844g) + w.c((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f13843f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SuccessResult(image=");
        sb.append(this.f13839a);
        sb.append(", request=");
        sb.append(this.b);
        sb.append(", dataSource=");
        sb.append(this.f13840c);
        sb.append(", memoryCacheKey=");
        sb.append(this.f13841d);
        sb.append(", diskCacheKey=");
        androidx.compose.ui.unit.a.A(sb, this.f13842e, ", isSampled=", this.f13843f, ", isPlaceholderCached=");
        return w.q(sb, this.f13844g, ")");
    }
}
