package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.lifecycle.MutableLiveData;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuViewModel$onScreenResumed$1", f = "DoDigitalMenuViewModel.kt", l = {3195, 3200}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DoDigitalMenuViewModel$onScreenResumed$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46347a;
    public final /* synthetic */ e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g1 f46348c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuViewModel$onScreenResumed$1(e0 e0Var, g1 g1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = e0Var;
        this.f46348c = g1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DoDigitalMenuViewModel$onScreenResumed$1(this.b, this.f46348c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoDigitalMenuViewModel$onScreenResumed$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
    
        if (in.swiggy.android.dodigitalmenu.viewmodel.e0.S3(r0, r9, r8) == r2) goto L32;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        e0 e0Var = this.b;
        MutableLiveData mutableLiveData = e0Var.T2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46347a;
        g1 g1Var = this.f46348c;
        try {
            try {
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    mutableLiveData.setValue(Boolean.TRUE);
                    this.f46347a = 1;
                    if (g1Var.M(this) == coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (i2 == 1) {
                    kotlin.l.b(obj);
                } else {
                    if (i2 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                if (Intrinsics.e(e0Var.d2, g1Var)) {
                    e0Var.d2 = null;
                }
                mutableLiveData.setValue(Boolean.FALSE);
                return Unit.f87273a;
                if (!Intrinsics.e(e0Var.d2, g1Var)) {
                    Unit unit = Unit.f87273a;
                    if (Intrinsics.e(e0Var.d2, g1Var)) {
                        e0Var.d2 = null;
                    }
                    mutableLiveData.setValue(Boolean.FALSE);
                    return unit;
                }
                in.swiggy.android.tejas.feature.listing.l lVar = e0Var.e2;
                e0Var.e2 = null;
                if (lVar != null) {
                    this.f46347a = 2;
                }
                if (Intrinsics.e(e0Var.d2, g1Var)) {
                    e0Var.d2 = null;
                }
                mutableLiveData.setValue(Boolean.FALSE);
                return Unit.f87273a;
            } catch (Exception e2) {
                if (e2 instanceof CancellationException) {
                    throw e2;
                }
                if (Intrinsics.e(e0Var.d2, g1Var)) {
                }
            }
        } catch (Throwable th) {
            if (Intrinsics.e(e0Var.d2, g1Var)) {
                e0Var.d2 = null;
            }
            mutableLiveData.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
