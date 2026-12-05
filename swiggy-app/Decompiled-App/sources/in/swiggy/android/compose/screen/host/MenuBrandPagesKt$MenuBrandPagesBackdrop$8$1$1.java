package in.swiggy.android.compose.screen.host;

import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuBrandPagesKt$MenuBrandPagesBackdrop$8$1$1", f = "MenuBrandPages.kt", l = {MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuBrandPagesKt$MenuBrandPagesBackdrop$8$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34115a;
    public final /* synthetic */ m8 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.pager.f0 f34116c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuBrandPagesKt$MenuBrandPagesBackdrop$8$1$1(m8 m8Var, androidx.compose.foundation.pager.f0 f0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = m8Var;
        this.f34116c = f0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuBrandPagesKt$MenuBrandPagesBackdrop$8$1$1(this.b, this.f34116c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuBrandPagesKt$MenuBrandPagesBackdrop$8$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34115a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            int i3 = this.b.b;
            androidx.compose.foundation.pager.f0 f0Var = this.f34116c;
            if (f0Var.q() == i3) {
                return Unit.f87273a;
            }
            this.f34115a = 1;
            if (androidx.compose.foundation.pager.f0.u(f0Var, i3, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
