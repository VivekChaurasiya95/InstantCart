package in.swiggy.android.discovery.usecases;

import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.discovery.models.ApiSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c0 implements in.swiggy.android.apputils.interfaces.a, androidx.swiperefreshlayout.widget.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f42795a;

    public /* synthetic */ c0(o0 o0Var) {
        this.f42795a = o0Var;
    }

    @Override // androidx.swiperefreshlayout.widget.l
    public void a() {
        o0 o0Var = this.f42795a;
        o0Var.I4().a();
        in.swiggy.android.instamart.repository.a aVar = o0Var.c0;
        if (aVar == null) {
            Intrinsics.l("discountInfoRepository");
            throw null;
        }
        aVar.f54063a = null;
        ApiSource apiSource = ApiSource.PullToRefresh;
        apiSource.getClass();
        o0Var.t5(apiSource);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    @Override // in.swiggy.android.apputils.interfaces.a
    public void b(int i2) {
        boolean z;
        o0 o0Var = this.f42795a;
        if (o0Var.y2) {
            in.swiggy.android.discovery.utils.cache.f fVar = o0Var.G;
            if (fVar == null) {
                Intrinsics.l("foodDiscoveryCacheUtils");
                throw null;
            }
            if (fVar.a()) {
                q qVar = o0Var.f42908d;
                qVar.getClass();
                if (qVar.k() == DiscoveryType.LANDING && qVar.o() == LayoutType.FOOD) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (i2 == o0Var.f42916l.size() - 1 || z) {
            o0Var.p4.f(i2, z);
        }
    }
}
