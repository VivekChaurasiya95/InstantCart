package in.swiggy.android.imOverlay.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.google.android.gms.dynamic.d;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.discovery.usecases.a1;
import in.swiggy.android.imOverlay.databinding.e;
import in.swiggy.android.imOverlay.f;
import in.swiggy.android.imOverlay.viewmodels.MiniMxnFragmentViewModel;
import in.swiggy.android.listingkit.interfaces.h;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mndutils.navigation.w4;
import in.swiggy.android.mndutils.navigation.x4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0001\bB\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lin/swiggy/android/imOverlay/ui/MiniMxnFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/imOverlay/viewmodels/MiniMxnFragmentViewModel;", "Lin/swiggy/android/imOverlay/databinding/e;", "Lin/swiggy/android/listingkit/interfaces/h;", "", "<init>", "()V", "in/swiggy/android/feature/fingerprint/e", "instamart-overlay"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MiniMxnFragment extends BaseBottomSheetDialogFragment<MiniMxnFragmentViewModel, e> implements h {
    public static final /* synthetic */ int f2 = 0;
    public final /* synthetic */ d Z1;
    public dagger.a a2;
    public dagger.a b2;
    public dagger.a c2;
    public dagger.a d2;
    public final a1 e2;

    /* JADX INFO: renamed from: in.swiggy.android.imOverlay.ui.MiniMxnFragment$onViewCreated$3, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.ui.MiniMxnFragment$onViewCreated$3", f = "MiniMxnFragment.kt", l = {81}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52672a;

        /* JADX INFO: renamed from: in.swiggy.android.imOverlay.ui.MiniMxnFragment$onViewCreated$3$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.ui.MiniMxnFragment$onViewCreated$3$1", f = "MiniMxnFragment.kt", l = {82}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f52673a;
            public final /* synthetic */ MiniMxnFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(MiniMxnFragment miniMxnFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = miniMxnFragment;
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
                int i2 = this.f52673a;
                if (i2 == 0) {
                    l.b(obj);
                    MiniMxnFragment miniMxnFragment = this.b;
                    g gVar = (g) ((MiniMxnFragmentViewModel) miniMxnFragment.E1()).x.getF87262a();
                    FragmentManager childFragmentManager = miniMxnFragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    this.f52673a = 1;
                    if (miniMxnFragment.Z1.w(gVar, childFragmentManager, this) == coroutineSingletons) {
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

        public AnonymousClass3(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return MiniMxnFragment.this.new AnonymousClass3(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f52672a;
            if (i2 == 0) {
                l.b(obj);
                Lifecycle.State state = Lifecycle.State.RESUMED;
                MiniMxnFragment miniMxnFragment = MiniMxnFragment.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(miniMxnFragment, null);
                this.f52672a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(miniMxnFragment, state, anonymousClass1, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: in.swiggy.android.imOverlay.ui.MiniMxnFragment$onViewCreated$4, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.ui.MiniMxnFragment$onViewCreated$4", f = "MiniMxnFragment.kt", l = {89}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass4 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52674a;

        /* JADX INFO: renamed from: in.swiggy.android.imOverlay.ui.MiniMxnFragment$onViewCreated$4$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.ui.MiniMxnFragment$onViewCreated$4$1", f = "MiniMxnFragment.kt", l = {90}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f52675a;
            public final /* synthetic */ MiniMxnFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(MiniMxnFragment miniMxnFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = miniMxnFragment;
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
                int i2 = this.f52675a;
                if (i2 == 0) {
                    l.b(obj);
                    MiniMxnFragment miniMxnFragment = this.b;
                    g gVar = (g) ((MiniMxnFragmentViewModel) miniMxnFragment.E1()).z.getF87262a();
                    FragmentManager childFragmentManager = miniMxnFragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    this.f52675a = 1;
                    if (miniMxnFragment.Z1.y(gVar, childFragmentManager, this) == coroutineSingletons) {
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

        public AnonymousClass4(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return MiniMxnFragment.this.new AnonymousClass4(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f52674a;
            if (i2 == 0) {
                l.b(obj);
                MiniMxnFragment miniMxnFragment = MiniMxnFragment.this;
                LifecycleOwner viewLifecycleOwner = miniMxnFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                Lifecycle.State state = Lifecycle.State.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(miniMxnFragment, null);
                this.f52674a = 1;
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

    /* JADX INFO: renamed from: in.swiggy.android.imOverlay.ui.MiniMxnFragment$onViewCreated$5, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.ui.MiniMxnFragment$onViewCreated$5", f = "MiniMxnFragment.kt", l = {97}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass5 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52676a;

        /* JADX INFO: renamed from: in.swiggy.android.imOverlay.ui.MiniMxnFragment$onViewCreated$5$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imOverlay.ui.MiniMxnFragment$onViewCreated$5$1", f = "MiniMxnFragment.kt", l = {98}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f52677a;
            public final /* synthetic */ MiniMxnFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(MiniMxnFragment miniMxnFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = miniMxnFragment;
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
                int i2 = this.f52677a;
                if (i2 == 0) {
                    l.b(obj);
                    MiniMxnFragment miniMxnFragment = this.b;
                    g gVar = (g) ((MiniMxnFragmentViewModel) miniMxnFragment.E1()).y.getF87262a();
                    FragmentManager childFragmentManager = miniMxnFragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    this.f52677a = 1;
                    if (miniMxnFragment.Z1.x(gVar, childFragmentManager, this) == coroutineSingletons) {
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

        public AnonymousClass5(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return MiniMxnFragment.this.new AnonymousClass5(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f52676a;
            if (i2 == 0) {
                l.b(obj);
                MiniMxnFragment miniMxnFragment = MiniMxnFragment.this;
                LifecycleOwner viewLifecycleOwner = miniMxnFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                Lifecycle.State state = Lifecycle.State.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(miniMxnFragment, null);
                this.f52676a = 1;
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

    public MiniMxnFragment() {
        super(f.mini_mxn_fragment_layout, q.a(MiniMxnFragmentViewModel.class));
        this.Z1 = new d((byte) 0, 26);
        this.e2 = new a1(this, 1);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment
    public final void F1() {
        super.F1();
        in.swiggy.android.imCart.customisation.b.b();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        ((MiniMxnFragmentViewModel) E1()).f57508a = getArguments();
    }

    @Override // in.swiggy.android.listingkit.interfaces.h
    public final boolean onBackPress() {
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ((MiniMxnFragmentViewModel) E1()).S3().k().c(this.e2);
        super.onDestroyView();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        in.swiggy.android.imCart.customisation.b.a();
        super.onStop();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ((MiniMxnFragmentViewModel) E1()).S3().k().a(this.e2);
        ((MiniMxnFragmentViewModel) E1()).w.observe(this, new c(0, new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 11)));
        dagger.a aVar = this.a2;
        if (aVar == null) {
            Intrinsics.l("discoveryNavigatorService");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        x4 x4Var = (x4) obj;
        dagger.a aVar2 = this.b2;
        if (aVar2 == null) {
            Intrinsics.l("clickNavigatorService");
            throw null;
        }
        Object obj2 = aVar2.get();
        obj2.getClass();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        w4 w4Var = new w4(x4Var, (in.swiggy.android.discovery.services.a) obj2, viewLifecycleOwner, null);
        dagger.a aVar3 = this.c2;
        if (aVar3 == null) {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
        w4Var.d(((p) aVar3.get()).f());
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass3(null), 3);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new AnonymousClass4(null), 3);
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner3), null, null, new AnonymousClass5(null), 3);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final boolean y1() {
        return true;
    }
}
