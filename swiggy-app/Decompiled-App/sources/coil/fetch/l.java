package coil.fetch;

import coil.decode.DataSource;
import coil.decode.m;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f13205a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DataSource f13206c;

    public l(m mVar, String str, DataSource dataSource) {
        this.f13205a = mVar;
        this.b = str;
        this.f13206c = dataSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f13205a.equals(lVar.f13205a) && Intrinsics.e(this.b, lVar.b) && this.f13206c == lVar.f13206c;
    }

    public final int hashCode() {
        int iHashCode = this.f13205a.hashCode() * 31;
        String str = this.b;
        return this.f13206c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }
}
