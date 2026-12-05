package in.swiggy.android.accounts.servicelines;

import android.content.SharedPreferences;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends s {
    public final in.swiggy.android.accounts.servicelines.responsehandler.a p;
    public long q;
    public Integer r;
    public boolean s;
    public final in.swiggy.android.tejas.feature.order.e t;
    public final in.swiggy.android.tejas.feature.orderdetails.c u;
    public final boolean v;
    public final boolean w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Function1 function1, SharedPreferences sharedPreferences, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.tejas.apiServices.f fVar, in.swiggy.android.accounts.fragmentservices.interfaces.a aVar, in.swiggy.android.accounts.servicelines.responsehandler.a aVar2) {
        super(function1, kVar, fVar, aVar);
        fVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.p = aVar2;
        this.q = System.currentTimeMillis();
        this.s = true;
        in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
        cVarT.getClass();
        this.t = new in.swiggy.android.tejas.feature.order.e(new in.swiggy.android.tejas.feature.order.d(cVarT));
        this.u = new in.swiggy.android.tejas.feature.orderdetails.c();
        this.v = "true".equals(sharedPreferences.getString("enable_handpicked_android_v2", "true"));
        this.w = "true".equals(sharedPreferences.getString("disable_handpicked_area", "true"));
        in.swiggy.android.utils.toolargetool.d.r(sharedPreferences);
        in.swiggy.android.utils.toolargetool.d.q(sharedPreferences);
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final String i() {
        return this.f29666a.d(in.swiggy.android.accounts.h.fetch_order_retry_text, "Store");
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final String j() {
        return this.f29666a.getString(in.swiggy.android.accounts.h.instamart);
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final Boolean k() {
        Integer num = this.r;
        if (num != null) {
            return Boolean.valueOf(num.intValue() - (this.f29676l.size() + this.f29675k.size()) > 0 && this.s);
        }
        return null;
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final io.reactivex.disposables.b n(r rVar) {
        rVar.getClass();
        return this.b.e(this.v ? "DASH,HANDPICKED" : "DASH", this.q, new in.swiggy.android.tejas.oldapi.c(new b(this, rVar), new b(rVar, this, 1)), new b(rVar, this, 2));
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final void o() {
        this.q = System.currentTimeMillis();
    }
}
