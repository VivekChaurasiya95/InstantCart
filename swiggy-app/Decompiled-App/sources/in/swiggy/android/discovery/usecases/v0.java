package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class v0 extends in.swiggy.android.viewutils.k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f42986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.discovery.backToTop.c f42987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f42988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o0 f42989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final IFeatureFlags f42990i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.discovery.pageviewmodels.f0 f42991j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.habitforming.j f42992k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.clusterwidget.masthead.i f42993l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f42994m;
    public final MutableLiveData n;
    public final MutableLiveData o;
    public float p;
    public final t0 q;
    public Boolean r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(q qVar, in.swiggy.android.discovery.backToTop.c cVar, in.swiggy.android.commons.utils.contextservice.c cVar2, o0 o0Var, IFeatureFlags iFeatureFlags, in.swiggy.android.discovery.pageviewmodels.f0 f0Var, in.swiggy.android.mxn.feature.habitforming.j jVar, in.swiggy.android.clusterwidget.masthead.i iVar) {
        super(101, 101);
        qVar.getClass();
        cVar.getClass();
        cVar2.getClass();
        iFeatureFlags.getClass();
        f0Var.getClass();
        iVar.getClass();
        this.f42986e = qVar;
        this.f42987f = cVar;
        this.f42988g = cVar2;
        this.f42989h = o0Var;
        this.f42990i = iFeatureFlags;
        this.f42991j = f0Var;
        this.f42992k = jVar;
        this.f42993l = iVar;
        this.f42994m = LazyKt.lazy(new r0(this, 1));
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.n = mutableLiveData;
        this.o = mutableLiveData;
        this.q = new t0(this, 0);
    }

    @Override // in.swiggy.android.viewutils.k
    public final void a(int i2) {
        o0 o0Var = this.f42989h;
        if (o0Var.i3.b && this.f42986e.k() == DiscoveryType.LANDING) {
            ObservableBoolean observableBoolean = o0Var.O3;
            if (i2 != 0) {
                observableBoolean.f(true);
            } else {
                observableBoolean.f(false);
            }
        }
    }

    @Override // in.swiggy.android.viewutils.k
    public final void c(int i2) {
    }
}
