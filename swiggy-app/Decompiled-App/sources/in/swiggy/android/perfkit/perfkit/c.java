package in.swiggy.android.perfkit.perfkit;

import java.util.Map;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f61947a;
    public final boolean b;

    public c(dagger.a aVar, boolean z) {
        aVar.getClass();
        this.f61947a = aVar;
        this.b = z;
    }

    public final void a(Map map) {
        map.getClass();
        if (this.b) {
            d0 d0VarA = in.swiggy.android.commons.utils.f.a();
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            n.w(d0VarA, kotlinx.coroutines.scheduling.d.f88225a, null, new MemoryAnomalyMetricsHandler$onMemoryAnomaly$1(map, this, null), 2);
        }
    }
}
