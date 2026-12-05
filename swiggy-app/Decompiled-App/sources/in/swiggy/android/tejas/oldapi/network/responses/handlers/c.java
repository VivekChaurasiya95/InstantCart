package in.swiggy.android.tejas.oldapi.network.responses.handlers;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c extends in.swiggy.android.tejas.b {
    @Override // in.swiggy.android.tejas.b
    public final void a(Object obj) {
        in.swiggy.android.tejas.commons.api.models.b bVar = (in.swiggy.android.tejas.commons.api.models.b) obj;
        if (bVar.h()) {
            b(bVar);
            return;
        }
        int iIntValue = bVar.getStatusCode().intValue();
        if (iIntValue == 4) {
            c(bVar);
            return;
        }
        if (iIntValue == 5) {
            f(bVar);
        } else if (iIntValue != 9) {
            d(bVar);
        } else {
            e(bVar);
        }
    }

    public abstract void b(in.swiggy.android.tejas.commons.api.models.b bVar);

    public abstract void c(in.swiggy.android.tejas.commons.api.models.b bVar);

    public abstract void d(in.swiggy.android.tejas.commons.api.models.b bVar);

    public abstract void e(in.swiggy.android.tejas.commons.api.models.b bVar);

    public abstract void f(in.swiggy.android.tejas.commons.api.models.b bVar);
}
