package in.swiggy.android.feature.rating.sampling.repository;

import java.util.List;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f49929a;

    public b(a aVar) {
        this.f49929a = aVar;
    }

    public final Object a(d dVar) {
        e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new RatingSampleRepositoryImpl$fetchSamples$2(this, null), dVar);
    }

    public final Object b(List list, SuspendLambda suspendLambda) {
        e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new RatingSampleRepositoryImpl$submitRatings$2(this, list, null), suspendLambda);
    }
}
