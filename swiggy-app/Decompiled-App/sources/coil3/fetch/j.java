package coil3.fetch;

import coil3.decode.DataSource;
import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final coil3.j f13602a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DataSource f13603c;

    public j(coil3.j jVar, boolean z, DataSource dataSource) {
        this.f13602a = jVar;
        this.b = z;
        this.f13603c = dataSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f13602a.equals(jVar.f13602a) && this.b == jVar.b && this.f13603c == jVar.f13603c;
    }

    public final int hashCode() {
        return this.f13603c.hashCode() + w.c(this.f13602a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "ImageFetchResult(image=" + this.f13602a + ", isSampled=" + this.b + ", dataSource=" + this.f13603c + ")";
    }
}
