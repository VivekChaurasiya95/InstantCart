package in.swiggy.android.searchlandingkit.repository;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.searchlandingkit.db.a f63814a;
    public final in.swiggy.android.tejas.feature.landing.a b;

    public a(in.swiggy.android.searchlandingkit.db.a aVar, in.swiggy.android.tejas.feature.landing.a aVar2) {
        aVar.getClass();
        this.f63814a = aVar;
        this.b = aVar2;
    }

    public final Object a(String str, d dVar) throws Throwable {
        e eVar = o0.f88175a;
        Object objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new RecentSearchRepository$clearAllRecentItems$2(this, str, null), dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    public final Object b(String str, SuspendLambda suspendLambda) {
        e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new RecentSearchRepository$getAllRecentItems$2(this, str, null), suspendLambda);
    }

    public final Object c(String str, String str2, String str3, String str4, String str5, SuspendLambda suspendLambda) throws Throwable {
        e eVar = o0.f88175a;
        Object objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new RecentSearchRepository$insert$2(str, str2, str3, str4, str5, this, null), suspendLambda);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }
}
