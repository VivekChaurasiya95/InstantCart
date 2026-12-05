package in.swiggy.android.tejas.apiServices;

import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.tejas.oldapi.network.requests.u;
import io.reactivex.internal.operators.flowable.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public abstract a a();

    public abstract io.reactivex.disposables.a b();

    public abstract b c();

    public abstract c d();

    public final io.reactivex.subscribers.b e(String str, long j2, in.swiggy.android.tejas.oldapi.c cVar, io.reactivex.functions.b bVar) {
        io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e>> dVarA = VoucherItemKt.DINEOUT.equals(str) ? d().a(str, 10, j2) : c().a(str, 10, j2);
        io.reactivex.d<in.swiggy.android.tejas.commons.api.models.a<in.swiggy.android.tejas.oldapi.network.responses.orderhistory.e>> dVarI = k() ? dVarA : null;
        if (!k()) {
            dVarI = dVarA.p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
        }
        io.reactivex.d dVarJ = j(dVarI);
        in.swiggy.android.networkutils.e eVarI = i(cVar, bVar, null);
        dVarJ.a(eVarI);
        b().b(eVarI);
        return eVarI;
    }

    public abstract g f();

    public abstract h g();

    public final io.reactivex.subscribers.b h(u uVar, String str, in.swiggy.android.tejas.oldapi.c cVar, io.reactivex.functions.b bVar, io.reactivex.functions.a aVar, in.swiggy.android.tejas.feature.settings.repository.a aVar2, Boolean bool) {
        io.reactivex.d dVarI;
        int i2 = 16;
        if (k()) {
            dVarI = bool.booleanValue() ? new z(aVar2.b(uVar, str), new in.swiggy.android.perfkit.perfprofiling.network.a(i2)) : g().getSettingsResponse(uVar, true, str);
        } else {
            dVarI = null;
        }
        if (!k()) {
            dVarI = (bool.booleanValue() ? new z(aVar2.b(uVar, str), new in.swiggy.android.perfkit.perfprofiling.network.a(i2)) : g().getSettingsResponse(uVar, true, str)).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
        }
        io.reactivex.d dVarJ = j(dVarI);
        in.swiggy.android.networkutils.e eVarI = i(cVar, bVar, aVar);
        dVarJ.a(eVarI);
        b().b(eVarI);
        return eVarI;
    }

    public abstract in.swiggy.android.networkutils.e i(in.swiggy.android.tejas.b bVar, io.reactivex.functions.b bVar2, io.reactivex.functions.a aVar);

    public abstract io.reactivex.d j(io.reactivex.d dVar);

    public abstract boolean k();

    public abstract void l();
}
