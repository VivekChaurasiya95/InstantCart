package androidx.compose.material;

import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.material.SnackbarHostKt$SnackbarHost$1$1", f = "SnackbarHost.kt", l = {166}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class SnackbarHostKt$SnackbarHost$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5399a;
    public final /* synthetic */ p3 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.platform.g f5400c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnackbarHostKt$SnackbarHost$1$1(p3 p3Var, androidx.compose.ui.platform.g gVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = p3Var;
        this.f5400c = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SnackbarHostKt$SnackbarHost$1$1(this.b, this.f5400c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SnackbarHostKt$SnackbarHost$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f5399a;
        p3 p3Var = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (p3Var != null) {
                SnackbarDuration snackbarDuration = p3Var.f5817c;
                boolean z = p3Var.b != null;
                int i3 = o3.f5802a[snackbarDuration.ordinal()];
                long j3 = Long.MAX_VALUE;
                if (i3 == 1) {
                    j2 = Long.MAX_VALUE;
                } else if (i3 == 2) {
                    j2 = 10000;
                } else {
                    if (i3 != 3) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    j2 = 4000;
                }
                androidx.compose.ui.platform.g gVar = this.f5400c;
                if (gVar == null) {
                    j3 = j2;
                } else {
                    AccessibilityManager accessibilityManager = ((androidx.compose.ui.platform.h) gVar).f8054a;
                    if (j2 < 2147483647L) {
                        int i4 = z ? 7 : 3;
                        if (Build.VERSION.SDK_INT >= 29) {
                            int iC = androidx.compose.ui.platform.u0.c(accessibilityManager, (int) j2, i4);
                            if (iC != Integer.MAX_VALUE) {
                                j3 = iC;
                            }
                        } else if (!z || !accessibilityManager.isTouchExplorationEnabled()) {
                            j3 = j2;
                        }
                    } else {
                        j3 = j2;
                    }
                }
                this.f5399a = 1;
                if (kotlinx.coroutines.n.l(j3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        kotlinx.coroutines.m mVar = p3Var.f5818d;
        if (mVar.x()) {
            kotlin.k kVar = Result.b;
            mVar.resumeWith(SnackbarResult.Dismissed);
        }
        return Unit.f87273a;
    }
}
