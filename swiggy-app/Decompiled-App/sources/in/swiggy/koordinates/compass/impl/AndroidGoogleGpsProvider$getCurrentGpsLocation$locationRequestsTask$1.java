package in.swiggy.koordinates.compass.impl;

import android.os.Looper;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.koordinates.compass.impl.AndroidGoogleGpsProvider$getCurrentGpsLocation$locationRequestsTask$1", f = "AndroidGoogleGpsProvider.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0015\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0001¢\u0006\u0002\b\u0004*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/d0;", "Lcom/google/android/gms/tasks/Task;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lcom/google/android/gms/tasks/Task;"}, k = 3, mv = {2, 2, 0})
final class AndroidGoogleGpsProvider$getCurrentGpsLocation$locationRequestsTask$1 extends SuspendLambda implements Function2<d0, d<? super Task<Void>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f84988a;
    public final /* synthetic */ LocationRequest b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f84989c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidGoogleGpsProvider$getCurrentGpsLocation$locationRequestsTask$1(b bVar, LocationRequest locationRequest, a aVar, d dVar) {
        super(2, dVar);
        this.f84988a = bVar;
        this.b = locationRequest;
        this.f84989c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new AndroidGoogleGpsProvider$getCurrentGpsLocation$locationRequestsTask$1(this.f84988a, this.b, this.f84989c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AndroidGoogleGpsProvider$getCurrentGpsLocation$locationRequestsTask$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        return this.f84988a.f85002a.requestLocationUpdates(this.b, this.f84989c, (Looper) null);
    }
}
