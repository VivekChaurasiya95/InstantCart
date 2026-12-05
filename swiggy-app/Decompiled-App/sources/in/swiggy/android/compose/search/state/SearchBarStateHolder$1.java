package in.swiggy.android.compose.search.state;

import androidx.compose.material.k0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.p0;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.state.SearchBarStateHolder$1", f = "SearchBarStateHolder.kt", l = {JPAKEParticipant.STATE_ROUND_3_VALIDATED}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchBarStateHolder$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37461a;
    public final /* synthetic */ p0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f37462c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchBarStateHolder$1(p0 p0Var, h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = p0Var;
        this.f37462c = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchBarStateHolder$1(this.b, this.f37462c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchBarStateHolder$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f37461a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.g gVarI = kotlinx.coroutines.flow.i.i(new coil.compose.h(this.b, 3));
            k0 k0Var = new k0(this.f37462c, 17);
            this.f37461a = 1;
            if (gVarI.collect(k0Var, this) == coroutineSingletons) {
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
