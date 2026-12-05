package in.swiggy.android.widget.cart.crouton.compose;

import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.cart.crouton.compose.InstamartCartCroutonKt$CartCroutonPill$4$1", f = "InstamartCartCrouton.kt", l = {375}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartCartCroutonKt$CartCroutonPill$4$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69088a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f69089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.cart.crouton.compose.kit.k f69090d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartCroutonKt$CartCroutonPill$4$1(boolean z, f fVar, in.swiggy.android.widget.cart.crouton.compose.kit.k kVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f69089c = fVar;
        this.f69090d = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartCartCroutonKt$CartCroutonPill$4$1(this.b, this.f69089c, this.f69090d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCartCroutonKt$CartCroutonPill$4$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f69088a;
        boolean z = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (z) {
                return Unit.f87273a;
            }
            this.f69088a = 1;
            if (kotlinx.coroutines.n.l(800L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        if (z) {
            return Unit.f87273a;
        }
        f fVar = this.f69089c;
        if (fVar.c()) {
            ((w2) fVar.f69143d).setValue(Boolean.FALSE);
            ((w2) fVar.f69144e).setValue(null);
            in.swiggy.android.widget.cart.crouton.compose.kit.k kVar = this.f69090d;
            fVar.d(kVar.f69194e);
            if (!kVar.f69192c) {
                fVar.e(false);
            }
        }
        return Unit.f87273a;
    }
}
