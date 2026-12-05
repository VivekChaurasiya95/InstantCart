package in.swiggy.android.accounts.servicelines;

import in.swiggy.android.dovoucher.models.VoucherItemKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends s {
    public final in.swiggy.android.accounts.servicelines.responsehandler.a p;
    public long q;
    public Integer r;
    public final in.swiggy.android.tejas.feature.order.e s;
    public final in.swiggy.android.tejas.feature.orderdetails.c t;
    public final String u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Function1 function1, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.tejas.apiServices.f fVar, in.swiggy.android.accounts.fragmentservices.interfaces.a aVar, in.swiggy.android.accounts.servicelines.responsehandler.a aVar2) {
        super(function1, kVar, fVar, aVar);
        fVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.p = aVar2;
        this.q = System.currentTimeMillis();
        in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
        cVarT.getClass();
        this.s = new in.swiggy.android.tejas.feature.order.e(new in.swiggy.android.tejas.feature.order.d(cVarT));
        this.t = new in.swiggy.android.tejas.feature.orderdetails.c();
        this.u = kVar.getString(in.swiggy.android.accounts.h.dineout);
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final String i() {
        return this.f29666a.d(in.swiggy.android.accounts.h.fetch_order_retry_text, this.u);
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final String j() {
        return this.f29666a.getString(in.swiggy.android.accounts.h.dineout);
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final Boolean k() {
        Integer num = this.r;
        if (num != null) {
            return Boolean.valueOf(num.intValue() - (this.f29676l.size() + this.f29675k.size()) > 0);
        }
        return null;
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final io.reactivex.disposables.b n(r rVar) {
        rVar.getClass();
        return this.b.e(VoucherItemKt.DINEOUT, this.q, new in.swiggy.android.tejas.oldapi.c(new d(this, rVar), new d(rVar, this, 1)), new d(rVar, this, 2));
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final void o() {
        this.q = System.currentTimeMillis();
    }
}
