package in.swiggy.android.orderdetails.viewmodel;

import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.oldapi.models.order.r;
import in.swiggy.android.tejas.oldapi.models.order.t;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ObservableInt f61216a = new ObservableInt();
    public t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f61217c;

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        r meta;
        in.swiggy.android.mvvm.services.k kVar = this.f61217c;
        int iN = kVar != null ? kVar.n(in.swiggy.android.orderdetails.d.activity_horizontal_margin) : 0;
        t tVar = this.b;
        this.f61216a.f(Intrinsics.e((tVar == null || (meta = tVar.getMeta()) == null) ? null : meta.getFullBleed(), Boolean.TRUE) ? 0 : iN);
    }
}
