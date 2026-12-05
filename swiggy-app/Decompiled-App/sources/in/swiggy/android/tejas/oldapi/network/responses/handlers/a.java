package in.swiggy.android.tejas.oldapi.network.responses.handlers;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends in.swiggy.android.tejas.b {
    @Override // in.swiggy.android.tejas.b
    public final void a(Object obj) {
        in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) obj;
        aVar.getClass();
        Integer statusCode = aVar.getStatusCode();
        if (statusCode == null || statusCode.intValue() != 0) {
            b();
        } else {
            in.swiggy.android.tejas.oldapi.models.refund.a aVar2 = (in.swiggy.android.tejas.oldapi.models.refund.a) aVar.getData();
            c(aVar2 != null ? aVar2.getDisplayText() : null);
        }
    }

    public abstract void b();

    public abstract void c(String str);
}
