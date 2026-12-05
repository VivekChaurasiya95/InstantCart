package coil3.fetch;

import coil3.decode.DataSource;
import coil3.decode.n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f13604a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DataSource f13605c;

    public k(n nVar, String str, DataSource dataSource) {
        this.f13604a = nVar;
        this.b = str;
        this.f13605c = dataSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f13604a, kVar.f13604a) && Intrinsics.e(this.b, kVar.b) && this.f13605c == kVar.f13605c;
    }

    public final int hashCode() {
        int iHashCode = this.f13604a.hashCode() * 31;
        String str = this.b;
        return this.f13605c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "SourceFetchResult(source=" + this.f13604a + ", mimeType=" + this.b + ", dataSource=" + this.f13605c + ")";
    }
}
