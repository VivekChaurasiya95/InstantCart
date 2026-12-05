package coil.transition;

import android.graphics.drawable.Drawable;
import coil.request.l;
import coil.request.s;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f13409a;
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13410c;

    public b(g gVar, l lVar, int i2) {
        this.f13409a = gVar;
        this.b = lVar;
        this.f13410c = i2;
        if (i2 > 0) {
            return;
        }
        com.google.gson.internal.c.t("durationMillis must be > 0.");
        throw null;
    }

    @Override // coil.transition.f
    public final void a() {
        g gVar = this.f13409a;
        Drawable drawableU = gVar.u();
        l lVar = this.b;
        boolean z = lVar instanceof s;
        coil.drawable.a aVar = new coil.drawable.a(drawableU, lVar.a(), lVar.b().z, this.f13410c, (z && ((s) lVar).f13384g) ? false : true);
        if (z) {
            gVar.a(aVar);
        } else if (lVar instanceof coil.request.e) {
            gVar.q(aVar);
        }
    }
}
