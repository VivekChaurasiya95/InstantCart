package in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.imCart.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2FragmentViewModel$startMaxSaverUpdates$1", f = "ShoppingListV2FragmentViewModel.kt", l = {641}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ShoppingListV2FragmentViewModel$startMaxSaverUpdates$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53119a;
    public final /* synthetic */ ShoppingListV2FragmentViewModel b;

    /* JADX INFO: renamed from: in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2FragmentViewModel$startMaxSaverUpdates$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2FragmentViewModel$startMaxSaverUpdates$1$1", f = "ShoppingListV2FragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f53120a;
        public final /* synthetic */ ShoppingListV2FragmentViewModel b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = shoppingListV2FragmentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f53120a = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass1) create(bool, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.f53120a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel = this.b;
            dagger.a aVar = shoppingListV2FragmentViewModel.f53099g;
            if (aVar == null) {
                Intrinsics.l("maxSaverStateUpdateHandler");
                throw null;
            }
            in.swiggy.android.imCart.listeners.l lVar = (in.swiggy.android.imCart.listeners.l) aVar.get();
            ObservableArrayList observableArrayList = shoppingListV2FragmentViewModel.H;
            lVar.getClass();
            in.swiggy.android.imCart.listeners.l.a(observableArrayList, z);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListV2FragmentViewModel$startMaxSaverUpdates$1(ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = shoppingListV2FragmentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ShoppingListV2FragmentViewModel$startMaxSaverUpdates$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListV2FragmentViewModel$startMaxSaverUpdates$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53119a;
        if (i2 == 0) {
            l.b(obj);
            ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel = this.b;
            q0 q0VarH = ((y) shoppingListV2FragmentViewModel.R3().get()).h();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(shoppingListV2FragmentViewModel, null);
            this.f53119a = 1;
            if (i.h(q0VarH, anonymousClass1, this) == coroutineSingletons) {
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
