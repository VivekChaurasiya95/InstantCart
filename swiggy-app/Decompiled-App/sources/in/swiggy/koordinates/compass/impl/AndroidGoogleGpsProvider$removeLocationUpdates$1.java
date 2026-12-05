package in.swiggy.koordinates.compass.impl;

import defpackage.e;
import in.swiggy.koordinates.compass.core.dataModels.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.koordinates.compass.impl.AndroidGoogleGpsProvider$removeLocationUpdates$1", f = "AndroidGoogleGpsProvider.kt", l = {258}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AndroidGoogleGpsProvider$removeLocationUpdates$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84992a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f84993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f84994d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidGoogleGpsProvider$removeLocationUpdates$1(b bVar, f fVar, a aVar, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f84993c = fVar;
        this.f84994d = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new AndroidGoogleGpsProvider$removeLocationUpdates$1(this.b, this.f84993c, this.f84994d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AndroidGoogleGpsProvider$removeLocationUpdates$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f84992a;
        if (i2 == 0) {
            l.b(obj);
            this.f84992a = 1;
            if (b.c(this.b, this.f84993c, this.f84994d, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
