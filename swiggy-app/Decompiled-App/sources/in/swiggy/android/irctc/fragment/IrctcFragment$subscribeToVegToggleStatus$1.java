package in.swiggy.android.irctc.fragment;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import in.swiggy.android.vegmode.e;
import in.swiggy.android.vegmode.f;
import in.swiggy.android.vegmode.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.irctc.fragment.IrctcFragment$subscribeToVegToggleStatus$1", f = "IrctcFragment.kt", l = {167}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IrctcFragment$subscribeToVegToggleStatus$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55265a;
    public final /* synthetic */ IrctcFragment b;

    /* JADX INFO: renamed from: in.swiggy.android.irctc.fragment.IrctcFragment$subscribeToVegToggleStatus$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.irctc.fragment.IrctcFragment$subscribeToVegToggleStatus$1$1", f = "IrctcFragment.kt", l = {179}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55266a;
        public final /* synthetic */ IrctcFragment b;

        /* JADX INFO: renamed from: in.swiggy.android.irctc.fragment.IrctcFragment$subscribeToVegToggleStatus$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.irctc.fragment.IrctcFragment$subscribeToVegToggleStatus$1$1$1", f = "IrctcFragment.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/vegmode/g;", "state", "", "<anonymous>", "(Lin/swiggy/android/vegmode/g;)V"}, k = 3, mv = {2, 2, 0})
        final class C00911 extends SuspendLambda implements Function2<g, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f55267a;
            public final /* synthetic */ IrctcFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00911(IrctcFragment irctcFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = irctcFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                C00911 c00911 = new C00911(this.b, dVar);
                c00911.f55267a = obj;
                return c00911;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00911) create((g) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                g gVar = (g) this.f55267a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                l.b(obj);
                if (Intrinsics.e(gVar, f.f68137a)) {
                    d dVar = (d) this.b.u1();
                    if (dVar.S7) {
                        dVar.S7 = false;
                    } else {
                        dVar.g6();
                        in.swiggy.android.feature.landing.viewmodel.f.A4(dVar, null, 3);
                    }
                    q0 q0Var = e.f68133a;
                    e.d(in.swiggy.android.vegmode.d.f68132a);
                }
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(IrctcFragment irctcFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = irctcFragment;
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
            int i2 = this.f55266a;
            if (i2 == 0) {
                l.b(obj);
                e0 e0Var = e.f68135d;
                C00911 c00911 = new C00911(this.b, null);
                e0Var.getClass();
                this.f55266a = 1;
                if (i.h(e0Var, c00911, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            defpackage.e.f("SharedFlow never completes, this call should never return.");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IrctcFragment$subscribeToVegToggleStatus$1(IrctcFragment irctcFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = irctcFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IrctcFragment$subscribeToVegToggleStatus$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IrctcFragment$subscribeToVegToggleStatus$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55265a;
        if (i2 == 0) {
            l.b(obj);
            IrctcFragment irctcFragment = this.b;
            LifecycleOwner viewLifecycleOwner = irctcFragment.getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            Lifecycle.State state = Lifecycle.State.RESUMED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(irctcFragment, null);
            this.f55265a = 1;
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
