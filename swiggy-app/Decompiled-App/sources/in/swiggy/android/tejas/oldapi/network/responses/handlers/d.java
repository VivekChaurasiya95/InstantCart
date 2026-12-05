package in.swiggy.android.tejas.oldapi.network.responses.handlers;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends in.swiggy.android.tejas.b {
    @Override // in.swiggy.android.tejas.b
    public final void a(Object obj) {
        in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) obj;
        if (aVar == null || !aVar.h()) {
            return;
        }
        b(aVar);
    }

    public abstract void b(in.swiggy.android.tejas.commons.api.models.a aVar);
}
