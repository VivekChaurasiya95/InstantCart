package in.swiggy.android.services.precache;

import android.content.Context;
import com.google.android.material.snackbar.e;
import in.swiggy.android.apputils.services.interfaces.b;
import in.swiggy.android.services.precache.model.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.services.precache.NetworkAssetPreCacheWorker$doWork$2", f = "NetworkAssetPreCacheWorker.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class NetworkAssetPreCacheWorker$doWork$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f64427a;
    public final /* synthetic */ NetworkAssetPreCacheWorker b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkAssetPreCacheWorker$doWork$2(a aVar, NetworkAssetPreCacheWorker networkAssetPreCacheWorker, d dVar) {
        super(2, dVar);
        this.f64427a = aVar;
        this.b = networkAssetPreCacheWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new NetworkAssetPreCacheWorker$doWork$2(this.f64427a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NetworkAssetPreCacheWorker$doWork$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        for (in.swiggy.android.apputils.services.model.a aVar : this.f64427a.f64430a) {
            NetworkAssetPreCacheWorker networkAssetPreCacheWorker = this.b;
            b bVar = networkAssetPreCacheWorker.f64424h;
            Context applicationContext = networkAssetPreCacheWorker.getApplicationContext();
            applicationContext.getClass();
            ((e) bVar).r(applicationContext, aVar);
        }
        return Unit.f87273a;
    }
}
