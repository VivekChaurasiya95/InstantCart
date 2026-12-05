package androidx.compose.foundation.lazy.layout;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends androidx.compose.ui.p {
    public androidx.compose.ui.spatial.d o;
    public final /* synthetic */ d p;

    public c(d dVar) {
        this.p = dVar;
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        d dVar = this.p;
        dVar.b = this;
        if (dVar.f3954c != null) {
            this.o = androidx.compose.ui.layout.i0.i(this, new androidx.activity.compose.i(15, this, dVar));
        }
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        d dVar = this.p;
        if (dVar.b == this) {
            dVar.b = null;
        }
        androidx.compose.ui.spatial.d dVar2 = this.o;
        if (dVar2 != null) {
            dVar2.b();
        }
        this.o = null;
    }
}
