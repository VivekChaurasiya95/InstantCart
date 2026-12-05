package in.swiggy.android.activities;

import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.QuickOverlayActivity$observeHalfCardEvent$1", f = "QuickOverlayActivity.kt", l = {197}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class QuickOverlayActivity$observeHalfCardEvent$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29809a;
    public final /* synthetic */ QuickOverlayActivity b;

    /* JADX INFO: renamed from: in.swiggy.android.activities.QuickOverlayActivity$observeHalfCardEvent$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.QuickOverlayActivity$observeHalfCardEvent$1$1", f = "QuickOverlayActivity.kt", l = {561}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f29810a;
        public final /* synthetic */ QuickOverlayActivity b;

        /* JADX INFO: renamed from: in.swiggy.android.activities.QuickOverlayActivity$observeHalfCardEvent$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.QuickOverlayActivity$observeHalfCardEvent$1$1$1", f = "QuickOverlayActivity.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/e;", "data", "", "<anonymous>", "(Lin/swiggy/android/tejas/commons/feature/e;)V"}, k = 3, mv = {2, 2, 0})
        final class C00581 extends SuspendLambda implements Function2<in.swiggy.android.tejas.commons.feature.e, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f29811a;
            public final /* synthetic */ QuickOverlayActivity b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00581(QuickOverlayActivity quickOverlayActivity, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = quickOverlayActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                C00581 c00581 = new C00581(this.b, dVar);
                c00581.f29811a = obj;
                return c00581;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00581) create((in.swiggy.android.tejas.commons.feature.e) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                in.swiggy.android.tejas.commons.feature.e eVar = (in.swiggy.android.tejas.commons.feature.e) this.f29811a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                kotlin.l.b(obj);
                eVar.getClass();
                in.swiggy.android.tejas.commons.feature.a cta = eVar.getCta();
                if (cta != null) {
                    QuickOverlayActivity quickOverlayActivity = this.b;
                    if (quickOverlayActivity.B == null) {
                        Intrinsics.l("multiVariantImageHalfCardNavigator");
                        throw null;
                    }
                    FragmentManager supportFragmentManager = quickOverlayActivity.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    in.swiggy.android.imOverlay.multivariant.a.a(supportFragmentManager, cta.getUri(), cta.getText());
                }
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(QuickOverlayActivity quickOverlayActivity, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = quickOverlayActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f29810a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                int i3 = QuickOverlayActivity.L;
                QuickOverlayActivity quickOverlayActivity = this.b;
                kotlinx.coroutines.flow.j0 j0Var = ((in.swiggy.android.fragments.quickoverlay.v) quickOverlayActivity.D0()).j4;
                C00581 c00581 = new C00581(quickOverlayActivity, null);
                j0Var.getClass();
                this.f29810a = 1;
                if (kotlinx.coroutines.flow.i.h(j0Var, c00581, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            defpackage.e.f("SharedFlow never completes, this call should never return.");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickOverlayActivity$observeHalfCardEvent$1(QuickOverlayActivity quickOverlayActivity, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = quickOverlayActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new QuickOverlayActivity$observeHalfCardEvent$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QuickOverlayActivity$observeHalfCardEvent$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29809a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Lifecycle.State state = Lifecycle.State.RESUMED;
            QuickOverlayActivity quickOverlayActivity = this.b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(quickOverlayActivity, null);
            this.f29809a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(quickOverlayActivity, state, anonymousClass1, this) == coroutineSingletons) {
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
