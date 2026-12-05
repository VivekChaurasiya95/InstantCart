package in.swiggy.android.tejas.oldapi;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends in.swiggy.android.tejas.b {
    private d apiResponseNotOkHandler;
    private d apiResponseOkHandler;

    public c(d dVar, d dVar2) {
        this.apiResponseOkHandler = dVar;
        this.apiResponseNotOkHandler = dVar2;
    }

    @Override // in.swiggy.android.tejas.b
    public final void a(Object obj) {
        d dVar;
        in.swiggy.android.tejas.commons.api.models.b bVar = (in.swiggy.android.tejas.commons.api.models.b) obj;
        if (bVar.h() && (dVar = this.apiResponseOkHandler) != null) {
            dVar.g(bVar);
            return;
        }
        d dVar2 = this.apiResponseNotOkHandler;
        if (dVar2 != null) {
            dVar2.g(bVar);
        }
    }
}
