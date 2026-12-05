package coil3.transition;

import androidx.work.impl.model.p;
import coil3.compose.j;
import coil3.request.i;
import coil3.request.n;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f13876a;
    public final i b;

    public d(j jVar, i iVar) {
        this.f13876a = jVar;
        this.b = iVar;
    }

    @Override // coil3.transition.f
    public final void a() {
        i iVar = this.b;
        boolean z = iVar instanceof n;
        j jVar = this.f13876a;
        if (z) {
            jVar.getClass();
        } else if (iVar instanceof coil3.request.b) {
            jVar.getClass();
        } else {
            p.j();
        }
    }
}
