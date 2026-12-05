package coil3.transition;

import coil3.compose.j;
import coil3.decode.DataSource;
import coil3.request.i;
import coil3.request.n;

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

    @Override // coil3.transition.e
    public final f a(j jVar, i iVar) {
        if (iVar instanceof n) {
            return ((n) iVar).f13840c == DataSource.MEMORY_CACHE ? new d(jVar, iVar) : new b(jVar, iVar, this.b);
        }
        return new d(jVar, iVar);
    }
}
