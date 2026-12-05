package in.swiggy.android.feature.collection;

import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.collection.CollectionViewPagerViewModel$listenForCartUpdates$1", f = "CollectionViewPagerViewModel.kt", l = {MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CollectionViewPagerViewModel$listenForCartUpdates$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f48001a;
    public final /* synthetic */ s0 b;

    /* JADX INFO: renamed from: in.swiggy.android.feature.collection.CollectionViewPagerViewModel$listenForCartUpdates$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.collection.CollectionViewPagerViewModel$listenForCartUpdates$1$1", f = "CollectionViewPagerViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/operations/i;", "it", "", "<anonymous>", "(Lin/swiggy/android/imCart/operations/i;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.android.imCart.operations.i, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ s0 f48002a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(s0 s0Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f48002a = s0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f48002a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.android.imCart.operations.i) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            s0 s0Var = this.f48002a;
            in.swiggy.android.imCart.y yVar = (in.swiggy.android.imCart.y) s0Var.U3().get();
            in.swiggy.android.imCart.e0 cart = yVar != null ? yVar.getCart() : null;
            if (cart instanceof in.swiggy.android.imCart.c0) {
                boolean z = true;
                if (!s0Var.S3().V3() && ((in.swiggy.android.imCart.c0) cart).f52017a.b.isEmpty()) {
                    z = false;
                }
                s0Var.r.f(z);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionViewPagerViewModel$listenForCartUpdates$1(s0 s0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = s0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CollectionViewPagerViewModel$listenForCartUpdates$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CollectionViewPagerViewModel$listenForCartUpdates$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.flow.j0 j0VarX;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f48001a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            s0 s0Var = this.b;
            in.swiggy.android.imCart.y yVar = (in.swiggy.android.imCart.y) s0Var.U3().get();
            if (yVar != null && (j0VarX = yVar.x()) != null) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(s0Var, null);
                this.f48001a = 1;
                if (kotlinx.coroutines.flow.i.h(j0VarX, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
