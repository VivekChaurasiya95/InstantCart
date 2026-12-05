package in.swiggy.android.widget.stackedDiscovery.viewmodels;

import androidx.databinding.ObservableBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.stackedDiscovery.viewmodels.StackedDiscoveryViewModel$handleFailedResponse$2", f = "StackedDiscoveryViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class StackedDiscoveryViewModel$handleFailedResponse$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f78603a;

    /* JADX INFO: renamed from: in.swiggy.android.widget.stackedDiscovery.viewmodels.StackedDiscoveryViewModel$handleFailedResponse$2$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((l) this.receiver).l1();
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedDiscoveryViewModel$handleFailedResponse$2(l lVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f78603a = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new StackedDiscoveryViewModel$handleFailedResponse$2(this.f78603a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StackedDiscoveryViewModel$handleFailedResponse$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        l lVar = this.f78603a;
        lVar.Y.clear();
        lVar.Y.add(new c(new AnonymousClass1(0, this.f78603a, l.class, "setupData", "setupData()V", 0)));
        ObservableBoolean observableBoolean = lVar.c0;
        observableBoolean.f(true);
        observableBoolean.b();
        b bVar = (b) lVar.Z.b;
        if (bVar == null) {
            return null;
        }
        bVar.o.f(false);
        bVar.n.f(false);
        return Unit.f87273a;
    }
}
