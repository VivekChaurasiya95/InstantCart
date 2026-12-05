package coil3.intercept;

import coil3.decode.DataSource;
import coil3.j;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f13663a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DataSource f13664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f13665d;

    public a(j jVar, boolean z, DataSource dataSource, String str) {
        this.f13663a = jVar;
        this.b = z;
        this.f13664c = dataSource;
        this.f13665d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f13663a, aVar.f13663a) && this.b == aVar.b && this.f13664c == aVar.f13664c && Intrinsics.e(this.f13665d, aVar.f13665d);
    }

    public final int hashCode() {
        int iHashCode = (this.f13664c.hashCode() + w.c(this.f13663a.hashCode() * 31, 31, this.b)) * 31;
        String str = this.f13665d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ExecuteResult(image=" + this.f13663a + ", isSampled=" + this.b + ", dataSource=" + this.f13664c + ", diskCacheKey=" + this.f13665d + ")";
    }
}
