package in.swiggy.android.orderdetails.controllerservices.impl;

import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mvvm.services.j;
import in.swiggy.android.mvvm.services.m;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.dash.orderdetails.refund.a, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f61174a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f61175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f61176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f61177e;

    public b(m mVar, IFeatureFlags iFeatureFlags) {
        mVar.getClass();
        this.f61174a = mVar;
        this.b = iFeatureFlags;
        this.f61177e = LazyKt.lazy(new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 2));
    }

    @Override // in.swiggy.android.dash.orderdetails.refund.a
    public final void a(String str) {
        ((in.swiggy.android.dash.orderdetails.b) this.f61177e.getF87262a()).a(str);
    }

    @Override // in.swiggy.android.dash.orderdetails.refund.a
    public final void b(in.swiggy.android.tejas.feature.order.refund.api.a aVar) {
        ((in.swiggy.android.dash.orderdetails.b) this.f61177e.getF87262a()).c(aVar);
    }

    @Override // in.swiggy.android.dash.orderdetails.refund.a
    public final void d() {
        ((in.swiggy.android.dash.orderdetails.b) this.f61177e.getF87262a()).d();
    }

    @Override // in.swiggy.android.dash.orderdetails.refund.a
    public final void e(String str) {
        ((in.swiggy.android.dash.orderdetails.b) this.f61177e.getF87262a()).b(str);
    }
}
