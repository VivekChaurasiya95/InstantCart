package in.swiggy.android.widget.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.compose.filterchip.dropdown.k f69985a;
    public androidx.compose.ui.geometry.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.compose.ui.geometry.c f69986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.ui.geometry.c f69987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public w f69988e;

    public x(in.swiggy.android.dls.compose.filterchip.dropdown.k kVar) {
        this.f69985a = kVar;
    }

    public final void a() {
        androidx.compose.ui.geometry.c cVar;
        androidx.compose.ui.geometry.c cVar2 = this.b;
        if (cVar2 == null) {
            cVar = this.f69986c;
            if (cVar == null && (cVar = this.f69987d) == null) {
                return;
            }
        } else {
            cVar = cVar2;
        }
        androidx.compose.ui.geometry.c cVar3 = this.f69986c;
        if (cVar2 == null) {
            cVar3 = null;
        }
        w wVar = new w(cVar, cVar3, this.f69987d);
        if (wVar.equals(this.f69988e)) {
            return;
        }
        this.f69988e = wVar;
        this.f69985a.invoke(wVar);
    }
}
