package coil.transition;

import coil.decode.DataSource;
import coil.request.l;
import coil.request.s;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements e {
    public final int b;

    public a(int i2) {
        this.b = i2;
        if (i2 > 0) {
            return;
        }
        com.google.gson.internal.c.t("durationMillis must be > 0.");
        throw null;
    }

    @Override // coil.transition.e
    public final f a(g gVar, l lVar) {
        if (lVar instanceof s) {
            return ((s) lVar).f13380c == DataSource.MEMORY_CACHE ? new d(gVar, lVar) : new b(gVar, lVar, this.b);
        }
        return new d(gVar, lVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.b == ((a) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.b * 31);
    }
}
