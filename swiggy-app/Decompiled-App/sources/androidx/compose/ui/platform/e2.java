package androidx.compose.ui.platform;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.semantics.n f8035a;
    public final androidx.collection.c0 b;

    public e2(androidx.compose.ui.semantics.t tVar, androidx.collection.p pVar) {
        this.f8035a = tVar.f8248d;
        List listJ = androidx.compose.ui.semantics.t.j(4, tVar);
        this.b = new androidx.collection.c0(listJ.size());
        int size = listJ.size();
        for (int i2 = 0; i2 < size; i2++) {
            androidx.compose.ui.semantics.t tVar2 = (androidx.compose.ui.semantics.t) listJ.get(i2);
            if (pVar.a(tVar2.f8250f)) {
                this.b.a(tVar2.f8250f);
            }
        }
    }
}
