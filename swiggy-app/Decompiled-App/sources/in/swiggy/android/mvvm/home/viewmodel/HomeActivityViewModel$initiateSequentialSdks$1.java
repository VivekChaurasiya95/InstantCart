package in.swiggy.android.mvvm.home.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$initiateSequentialSdks$1", f = "HomeActivityViewModel.kt", l = {4207, 4213, 4218}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModel$initiateSequentialSdks$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57762a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w f57763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.payment.utility.placeorder.f f57764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f57765e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$initiateSequentialSdks$1(boolean z, w wVar, in.swiggy.android.payment.utility.placeorder.f fVar, Function1 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f57763c = wVar;
        this.f57764d = fVar;
        this.f57765e = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityViewModel$initiateSequentialSdks$1(this.b, this.f57763c, this.f57764d, this.f57765e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$initiateSequentialSdks$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003b, code lost:
    
        if (in.swiggy.android.mvvm.home.viewmodel.w.X3(r2, r8, r7) == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        if (in.swiggy.android.mvvm.home.viewmodel.w.Y3(r2, r7) == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0055, code lost:
    
        if (r8.invoke(r7) == r0) goto L33;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57762a;
        w wVar = this.f57763c;
        try {
            try {
                try {
                    if (i2 == 0) {
                        kotlin.l.b(obj);
                        if (this.b) {
                            in.swiggy.android.payment.utility.placeorder.f fVar = this.f57764d;
                            this.f57762a = 1;
                        } else {
                            this.f57762a = 2;
                        }
                        return coroutineSingletons;
                    }
                    if (i2 == 1) {
                        kotlin.l.b(obj);
                    } else if (i2 == 2) {
                        kotlin.l.b(obj);
                        Function1 function1 = this.f57765e;
                        this.f57762a = 3;
                    } else {
                        if (i2 != 3) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kotlin.l.b(obj);
                    }
                    return Unit.f87273a;
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("HomeActivityViewModel", e2);
                }
                this.f57762a = 2;
            } catch (Exception e3) {
                in.swiggy.android.commons.utils.w.l("HomeActivityViewModel", e3);
            }
        } catch (Exception e4) {
            in.swiggy.android.commons.utils.w.l("HomeActivityViewModel", e4);
        }
    }
}
