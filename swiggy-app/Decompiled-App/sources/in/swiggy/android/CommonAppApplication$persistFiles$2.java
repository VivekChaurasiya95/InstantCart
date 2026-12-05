package in.swiggy.android;

import in.swiggy.android.utils.OFOUtil$saveNudgesCountMap$$inlined$ioWith$1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.CommonAppApplication$persistFiles$2", f = "CommonAppApplication.kt", l = {714}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CommonAppApplication$persistFiles$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29239a;
    public final /* synthetic */ CommonAppApplication b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonAppApplication$persistFiles$2(CommonAppApplication commonAppApplication, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = commonAppApplication;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CommonAppApplication$persistFiles$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CommonAppApplication$persistFiles$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29239a;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                dagger.a aVar = this.b.B;
                if (aVar == null) {
                    Intrinsics.l("ofoUtil");
                    throw null;
                }
                in.swiggy.android.utils.w wVar = (in.swiggy.android.utils.w) aVar.get();
                this.f29239a = 1;
                wVar.getClass();
                Object objD = kotlinx.coroutines.n.D(in.swiggy.android.commons.utils.f.c().plus(in.swiggy.android.commons.utils.f.b().R0()), new OFOUtil$saveNudgesCountMap$$inlined$ioWith$1(null, wVar), this);
                if (objD != obj2) {
                    objD = Unit.f87273a;
                }
                if (objD == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
        } catch (Exception e2) {
            String str = CommonAppApplication.c0;
            in.swiggy.android.commons.utils.w.l("CommonAppApplication", e2);
        }
        return Unit.f87273a;
    }
}
