package in.swiggy.android.food.pageviewmodels;

import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.discovery.models.ApiSource;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements in.swiggy.android.apputils.interfaces.a, androidx.swiperefreshlayout.widget.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f50952a;

    public /* synthetic */ q(y yVar) {
        this.f50952a = yVar;
    }

    @Override // androidx.swiperefreshlayout.widget.l
    public void a() {
        y yVar = this.f50952a;
        in.swiggy.android.overlay.handler.b bVarW4 = yVar.W4();
        String str = in.swiggy.android.overlay.handler.b.f61314k;
        bVarW4.a(in.swiggy.android.overlay.data.f.f61264a, false);
        yVar.H6("manual");
        yVar.i4(ApiSource.PullToRefresh, RequestMode.REQUEST_MODE_MANUAL_REFRESH.INSTANCE);
        yVar.b6();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    @Override // in.swiggy.android.apputils.interfaces.a
    public void b(int i2) {
        boolean z;
        y yVar = this.f50952a;
        if (yVar.L4()) {
            dagger.a aVar = yVar.N;
            if (aVar == null) {
                Intrinsics.l("prefetchUtils");
                throw null;
            }
            if (((in.swiggy.android.discovery.utils.cache.n) aVar.get()).a().a()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if ((i2 == yVar.t3.size() - 1 || z) && yVar.X3 != null) {
            yVar.w4().f43197a.f(i2, z);
        }
    }
}
