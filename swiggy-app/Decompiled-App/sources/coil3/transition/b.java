package coil3.transition;

import androidx.work.impl.model.p;
import coil3.compose.j;
import coil3.request.i;
import coil3.request.n;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f13874a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13875c;

    public b(j jVar, i iVar, int i2) {
        this.f13874a = jVar;
        this.b = iVar;
        this.f13875c = i2;
        if (i2 > 0) {
            return;
        }
        com.google.gson.internal.c.t("durationMillis must be > 0.");
        throw null;
    }

    @Override // coil3.transition.f
    public final void a() {
        this.f13874a.getClass();
        i iVar = this.b;
        if (iVar.getImage() != null) {
            p.k();
            return;
        }
        boolean z = iVar instanceof n;
        coil.drawable.a aVar = new coil.drawable.a(iVar.a().q, this.f13875c, (z && ((n) iVar).f13844g) ? false : true);
        if (z) {
            in.swiggy.android.listingkit.e.n(aVar);
        } else if (iVar instanceof coil3.request.b) {
            in.swiggy.android.listingkit.e.n(aVar);
        } else {
            p.j();
        }
    }
}
