package in.swiggy.android.imPdp.giftcard;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.work.impl.model.p;
import in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.giftcard.GiftCardCustomizationHybridFragment$observeImage$1", f = "GiftCardCustomizationHybridFragment.kt", l = {189}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GiftCardCustomizationHybridFragment$observeImage$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52750a;
    public final /* synthetic */ GiftCardCustomizationHybridFragment b;

    /* JADX INFO: renamed from: in.swiggy.android.imPdp.giftcard.GiftCardCustomizationHybridFragment$observeImage$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.giftcard.GiftCardCustomizationHybridFragment$observeImage$1$1", f = "GiftCardCustomizationHybridFragment.kt", l = {190}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52751a;
        public final /* synthetic */ GiftCardCustomizationHybridFragment b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = giftCardCustomizationHybridFragment;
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
            int i2 = this.f52751a;
            if (i2 == 0) {
                l.b(obj);
                GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment = this.b;
                e0 e0Var = ((j) giftCardCustomizationHybridFragment.u1()).n;
                h hVar = new h(giftCardCustomizationHybridFragment, 0);
                this.f52751a = 1;
                if (e0Var.f87960a.collect(hVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            p.e();
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftCardCustomizationHybridFragment$observeImage$1(GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = giftCardCustomizationHybridFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GiftCardCustomizationHybridFragment$observeImage$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftCardCustomizationHybridFragment$observeImage$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52750a;
        if (i2 == 0) {
            l.b(obj);
            GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment = this.b;
            LifecycleOwner viewLifecycleOwner = giftCardCustomizationHybridFragment.getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(giftCardCustomizationHybridFragment, null);
            this.f52750a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(viewLifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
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
