package in.swiggy.android.cappingsdk.core;

import androidx.work.impl.q;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.cappingsdk.core.CappingSDKImpl$init$1$1", f = "CappingSDKImpl.kt", l = {39}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CappingSDKImpl$init$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30846a;
    public final /* synthetic */ b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CappingSDKImpl$init$1$1(b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CappingSDKImpl$init$1$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CappingSDKImpl$init$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f30846a;
        if (i2 == 0) {
            l.b(obj);
            b bVar = this.b;
            Lazy lazy = bVar.f30857d;
            this.f30846a = 1;
            in.swiggy.android.cappingsdk.module.b bVar2 = in.swiggy.android.cappingsdk.module.b.f30960a;
            if (!in.swiggy.android.cappingsdk.module.b.a()) {
                objA = Unit.f87273a;
            } else if (in.swiggy.android.cappingsdk.module.a.a().f30844e) {
                bVar.a().a("CappingSDK is initialized!");
                bVar.a().a("Capping config:".concat(in.swiggy.android.cappingsdk.module.a.a().f30842c));
                objA = ((e) lazy.getF87262a()).a(this);
                if (objA != coroutineSingletons) {
                    objA = Unit.f87273a;
                }
            } else {
                bVar.a().a("CappingSDK feature is disabled now");
                e eVar = (e) lazy.getF87262a();
                eVar.f30864d.a("cancelling background workers SyncCappingWorker & CappingCleanupWorker");
                q qVar = (q) eVar.f30862a;
                qVar.getClass();
                androidx.work.impl.utils.d.e(qVar, "SyncCappingWorker");
                androidx.work.impl.utils.d.e(qVar, "CappingCleanupWorker");
                objA = Unit.f87273a;
            }
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
