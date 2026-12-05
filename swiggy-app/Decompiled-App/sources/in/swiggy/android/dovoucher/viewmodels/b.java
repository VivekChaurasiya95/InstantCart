package in.swiggy.android.dovoucher.viewmodels;

import androidx.concurrent.futures.q;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b extends in.swiggy.android.widget.commons.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SkuData f47511a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f47512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.dovoucher.usecase.f f47513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.dovoucher.usecase.d f47514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f47515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f47516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f47517h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f47518i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f47519j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f47520k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f47521l;

    public b(SkuData skuData, String str) {
        str.getClass();
        this.f47511a = skuData;
        this.b = str;
        w1 w1VarD = kotlinx.coroutines.n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f47515f = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a));
        this.f47516g = new ObservableInt(0);
        this.f47517h = new ObservableField();
        this.f47518i = new ObservableField();
        this.f47519j = new ObservableField();
        this.f47520k = new ObservableInt();
    }

    public final void F0() {
        if (this.f47516g.b > 0) {
            this.f47519j.f(I0().getString(in.swiggy.android.dovoucher.d.soldout_voucher));
            kotlinx.coroutines.n.w(this.f47515f, null, null, new BaseVoucherCardViewModel$clearCartItemOnExpiry$1(this, null), 3);
        }
    }

    public final in.swiggy.android.mvvm.services.k I0() {
        in.swiggy.android.mvvm.services.k kVar = this.f47512c;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final in.swiggy.android.dovoucher.usecase.d K0() {
        in.swiggy.android.dovoucher.usecase.d dVar = this.f47514e;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("voucherCartSyncManager");
        throw null;
    }

    public abstract void M0(String str);
}
