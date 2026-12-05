package in.swiggy.android.perfkit.perfkit;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f61949a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f61950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f61951d;

    public e(dagger.a aVar, dagger.a aVar2) {
        aVar.getClass();
        aVar2.getClass();
        this.f61949a = aVar;
        this.b = aVar2;
        this.f61950c = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 23));
        this.f61951d = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(9));
    }

    public final void a(in.swiggy.android.perfkit.d dVar) {
        dVar.getClass();
        d0 d0VarA = in.swiggy.android.commons.utils.f.a();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        n.w(d0VarA, kotlinx.coroutines.scheduling.d.f88225a, null, new StartupMetricsHandler$onAppLaunchCallback$1(this, dVar, null), 2);
    }
}
