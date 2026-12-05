package coil.transition;

import coil.request.l;
import coil.request.s;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f13411a;
    public final l b;

    public d(g gVar, l lVar) {
        this.f13411a = gVar;
        this.b = lVar;
    }

    @Override // coil.transition.f
    public final void a() {
        l lVar = this.b;
        boolean z = lVar instanceof s;
        g gVar = this.f13411a;
        if (z) {
            gVar.a(((s) lVar).f13379a);
        } else if (lVar instanceof coil.request.e) {
            gVar.q(((coil.request.e) lVar).f13335a);
        }
    }
}
