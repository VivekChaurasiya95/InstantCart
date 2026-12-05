package in.swiggy.android.accounts.servicelines;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends s {
    public long p;
    public Integer q;
    public boolean r;
    public final in.swiggy.android.tejas.feature.order.e s;
    public final in.swiggy.android.tejas.feature.orderdetails.c t;
    public final String u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Function1 function1, SharedPreferences sharedPreferences, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.tejas.apiServices.f fVar, in.swiggy.android.accounts.fragmentservices.interfaces.a aVar) {
        super(function1, kVar, fVar, aVar);
        fVar.getClass();
        aVar.getClass();
        this.p = System.currentTimeMillis();
        this.r = true;
        in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
        cVarT.getClass();
        this.s = new in.swiggy.android.tejas.feature.order.e(new in.swiggy.android.tejas.feature.order.d(cVarT));
        this.t = new in.swiggy.android.tejas.feature.orderdetails.c();
        String string = sharedPreferences.getString("swiggy_go_name", "Go");
        this.u = string == null ? "" : string;
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final String i() {
        return this.f29666a.d(in.swiggy.android.accounts.h.fetch_order_retry_text, this.u);
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final String j() {
        IFeatureFlags iFeatureFlags = this.f29673i;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        String value = iFeatureFlags.getValue("android_enable_genie_rebranding");
        if (value == null) {
            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        return com.facebook.appevents.j.O(value, false) ? this.f29666a.getString(in.swiggy.android.accounts.h.courier) : this.u;
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final Boolean k() {
        Integer num = this.q;
        if (num != null) {
            return Boolean.valueOf(num.intValue() - (this.f29676l.size() + this.f29675k.size()) > 0 && this.r);
        }
        return null;
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final io.reactivex.disposables.b n(r rVar) {
        rVar.getClass();
        return this.b.e("DASH_PUDO", this.p, new in.swiggy.android.tejas.oldapi.c(new m(this, rVar), new m(rVar, this, 1)), new m(rVar, this, 2));
    }

    @Override // in.swiggy.android.accounts.servicelines.s
    public final void o() {
        this.p = System.currentTimeMillis();
    }
}
