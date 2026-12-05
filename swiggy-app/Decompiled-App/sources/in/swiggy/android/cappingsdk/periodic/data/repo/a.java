package in.swiggy.android.cappingsdk.periodic.data.repo;

import in.swiggy.android.accounts.components.ui.header.c;
import in.swiggy.android.cappingsdk.core.d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.periodic.data.a f30991a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f30992c;

    public a(in.swiggy.android.cappingsdk.periodic.data.a aVar, d dVar) {
        aVar.getClass();
        dVar.getClass();
        this.f30991a = aVar;
        this.b = dVar;
        this.f30992c = LazyKt.lazy(new c(this, 11));
    }

    public static Object b(a aVar, String str, ContinuationImpl continuationImpl) {
        aVar.getClass();
        e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new PeriodicCappingRepositoryImpl$getCappingDetail$2(null, aVar, str, null), continuationImpl);
    }

    public final Object a(in.swiggy.android.cappingsdk.periodic.data.models.d dVar, Function1 function1, ContinuationImpl continuationImpl) {
        e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new PeriodicCappingRepositoryImpl$addOrUpdateCappingDetail$2(this, dVar, function1, null), continuationImpl);
    }
}
