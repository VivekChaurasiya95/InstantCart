package coil3.disk;

import java.io.IOException;
import okio.e0;
import okio.n0;
import okio.p;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends p {
    @Override // okio.p, okio.o
    public final n0 sink(e0 e0Var, boolean z) throws IOException {
        e0 e0VarC = e0Var.c();
        if (e0VarC != null) {
            createDirectories(e0VarC);
        }
        return super.sink(e0Var, z);
    }
}
