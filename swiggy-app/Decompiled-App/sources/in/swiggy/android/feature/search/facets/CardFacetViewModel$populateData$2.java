package in.swiggy.android.feature.search.facets;

import android.view.View;
import androidx.compose.runtime.s0;
import androidx.compose.ui.input.pointer.b0;
import androidx.databinding.ObservableInt;
import in.swiggy.android.instamart_tooltip_kit.x0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.search.facets.CardFacetViewModel$populateData$2", f = "CardFacetViewModel.kt", l = {479}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CardFacetViewModel$populateData$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50271a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f50272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f50273d;

    /* JADX INFO: renamed from: in.swiggy.android.feature.search.facets.CardFacetViewModel$populateData$2$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<Integer, kotlin.coroutines.d<? super View>, Object> {
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            int iIntValue = ((Number) obj).intValue();
            kotlin.coroutines.d dVar = (kotlin.coroutines.d) obj2;
            f fVar = (f) this.receiver;
            ObservableInt observableInt = fVar.M;
            if (iIntValue < 0) {
                return null;
            }
            kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(dVar));
            mVar.t();
            fVar.N = new s0(mVar, fVar, 15);
            observableInt.f(iIntValue);
            observableInt.b();
            mVar.v(new b0(fVar, 6));
            Object objS = mVar.s();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return objS;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardFacetViewModel$populateData$2(f fVar, List list, int i2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
        this.f50272c = list;
        this.f50273d = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CardFacetViewModel$populateData$2(this.b, this.f50272c, this.f50273d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CardFacetViewModel$populateData$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50271a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            f fVar = this.b;
            v vVar = (v) fVar.T.getF87262a();
            x0 x0Var = (x0) fVar.S.getF87262a();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, fVar, f.class, "scrollToIndexAndAwaitSettle", "scrollToIndexAndAwaitSettle(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            this.f50271a = 1;
            if (vVar.a(this.f50272c, this.f50273d, x0Var, anonymousClass1, this) == coroutineSingletons) {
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
