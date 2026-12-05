package in.swiggy.android.widget.cart.crouton.compose;

import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.cart.crouton.compose.InstamartCartCroutonKt$CartCroutonPill$8$2$3$1$1", f = "InstamartCartCrouton.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InstamartCartCroutonKt$CartCroutonPill$8$2$3$1$1 extends SuspendLambda implements Function1<kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f69100a;
    public final /* synthetic */ in.swiggy.android.widget.cart.crouton.compose.kit.k b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartCroutonKt$CartCroutonPill$8$2$3$1$1(f fVar, in.swiggy.android.widget.cart.crouton.compose.kit.k kVar, kotlin.coroutines.d dVar) {
        super(1, dVar);
        this.f69100a = fVar;
        this.b = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d dVar) {
        return new InstamartCartCroutonKt$CartCroutonPill$8$2$3$1$1(this.f69100a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((InstamartCartCroutonKt$CartCroutonPill$8$2$3$1$1) create((kotlin.coroutines.d) obj)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        f fVar = this.f69100a;
        ((w2) fVar.f69143d).setValue(Boolean.FALSE);
        ((w2) fVar.f69144e).setValue(null);
        fVar.d(this.b.f69194e);
        return Unit.f87273a;
    }
}
