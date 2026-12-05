package in.swiggy.android.instamartcommons.blockingloader;

import in.swiggy.android.mvvm.services.k;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f55059d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f55060e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f55061f;

    public c(in.swiggy.android.analytics.interfaces.a aVar, k kVar) {
        aVar.getClass();
        kVar.getClass();
        this.f55059d = aVar;
        this.f55060e = kVar;
        this.f55061f = LazyKt.lazy(new b(this, 1));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.f55059d.h("item-pass-loader");
    }
}
