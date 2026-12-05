package in.swiggy.android.imshoppinglist.fragments;

import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import in.swiggy.android.imshoppinglist.viewmodels.i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.fragments.ShoppingListResultsFragment$listenInstarushItemLimitHalfCard$1", f = "ShoppingListResultsFragment.kt", l = {238}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ShoppingListResultsFragment$listenInstarushItemLimitHalfCard$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53053a;
    public final /* synthetic */ ShoppingListResultsFragment b;

    /* JADX INFO: renamed from: in.swiggy.android.imshoppinglist.fragments.ShoppingListResultsFragment$listenInstarushItemLimitHalfCard$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.fragments.ShoppingListResultsFragment$listenInstarushItemLimitHalfCard$1$1", f = "ShoppingListResultsFragment.kt", l = {239}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f53054a;
        public final /* synthetic */ ShoppingListResultsFragment b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ShoppingListResultsFragment shoppingListResultsFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = shoppingListResultsFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f53054a;
            if (i2 == 0) {
                l.b(obj);
                ShoppingListResultsFragment shoppingListResultsFragment = this.b;
                kotlinx.coroutines.flow.g gVar = (kotlinx.coroutines.flow.g) ((i) shoppingListResultsFragment.u1()).K.getF87262a();
                FragmentManager childFragmentManager = shoppingListResultsFragment.getChildFragmentManager();
                childFragmentManager.getClass();
                this.f53054a = 1;
                if (shoppingListResultsFragment.c0.w(gVar, childFragmentManager, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListResultsFragment$listenInstarushItemLimitHalfCard$1(ShoppingListResultsFragment shoppingListResultsFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = shoppingListResultsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ShoppingListResultsFragment$listenInstarushItemLimitHalfCard$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListResultsFragment$listenInstarushItemLimitHalfCard$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53053a;
        if (i2 == 0) {
            l.b(obj);
            Lifecycle.State state = Lifecycle.State.RESUMED;
            ShoppingListResultsFragment shoppingListResultsFragment = this.b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(shoppingListResultsFragment, null);
            this.f53053a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(shoppingListResultsFragment, state, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
