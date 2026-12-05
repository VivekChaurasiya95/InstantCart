package in.swiggy.android.swiggylynx.utils;

import androidx.databinding.ObservableField;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f66067a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f66068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f66069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.base.a f66070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.koordinates.core.e f66071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f66072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.reactivex.processors.a f66073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final io.reactivex.processors.a f66074i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final io.reactivex.processors.a f66075j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.swiggylynx.model.a f66076k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.swiggylynx.model.a f66077l;

    public k(in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.repositories.interfaces.a aVar, d0 d0Var, in.swiggy.android.swiggylocation.base.a aVar2) {
        bVar.getClass();
        kVar.getClass();
        d0Var.getClass();
        aVar2.getClass();
        this.f66067a = bVar;
        this.b = kVar;
        this.f66068c = aVar;
        this.f66069d = d0Var;
        this.f66070e = aVar2;
        this.f66072g = new ObservableField();
        this.f66073h = new io.reactivex.processors.a();
        this.f66074i = new io.reactivex.processors.a();
        this.f66075j = new io.reactivex.processors.a();
    }

    public final void a() {
        this.f66072g.z(new in.swiggy.android.mvvm.viewmodels.j(this, 12));
        kotlinx.coroutines.n.w(this.f66069d, null, null, new LocationListenerUseCase$listenToLocationChanges$1(this, null), 3);
    }
}
