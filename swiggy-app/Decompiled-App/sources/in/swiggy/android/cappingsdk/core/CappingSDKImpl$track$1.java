package in.swiggy.android.cappingsdk.core;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.cappingsdk.core.CappingSDKImpl$track$1", f = "CappingSDKImpl.kt", l = {66, 69}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CappingSDKImpl$track$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30847a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.cappingsdk.data.models.a f30848c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CappingSDKImpl$track$1(b bVar, in.swiggy.android.cappingsdk.data.models.a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f30848c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CappingSDKImpl$track$1(this.b, this.f30848c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CappingSDKImpl$track$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005f, code lost:
    
        if (r7.a(r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f30847a;
        b bVar = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        d dVarA = bVar.a();
        StringBuilder sb = new StringBuilder("tracking:");
        in.swiggy.android.cappingsdk.data.models.a aVar = this.f30848c;
        sb.append(aVar);
        dVarA.a(sb.toString());
        in.swiggy.android.cappingsdk.integration.b bVar2 = (in.swiggy.android.cappingsdk.integration.b) bVar.f30855a.getF87262a();
        this.f30847a = 1;
        if (bVar2.a(aVar, this) != coroutineSingletons) {
        }
        return coroutineSingletons;
        bVar.a().a("sync unsynced widgets");
        in.swiggy.android.cappingsdk.integration.a aVar2 = (in.swiggy.android.cappingsdk.integration.a) bVar.b.getF87262a();
        this.f30847a = 2;
    }
}
