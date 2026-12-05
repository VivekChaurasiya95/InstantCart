package in.swiggy.android.imCart.customisation.ui;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.google.android.gms.dynamic.d;
import defpackage.e;
import in.swiggy.android.imCart.customisation.viewModel.i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/imCart/customisation/ui/InstamartVariantSelectionFragment;", "Lin/swiggy/android/imCart/customisation/ui/BaseIMVariantSelectionFragment;", "Lin/swiggy/android/imCart/customisation/viewModel/i;", "", "<init>", "()V", "in/swiggy/android/accounts/utils/b", "instamart-cart"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InstamartVariantSelectionFragment extends BaseIMVariantSelectionFragment<i> {
    public static final /* synthetic */ int c2 = 0;
    public final /* synthetic */ d b2;

    /* JADX INFO: renamed from: in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment$onViewCreated$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @c(c = "in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment$onViewCreated$1", f = "InstamartVariantSelectionFragment.kt", l = {57}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52161a;

        /* JADX INFO: renamed from: in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment$onViewCreated$1$1, reason: invalid class name and collision with other inner class name */
        @c(c = "in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment$onViewCreated$1$1", f = "InstamartVariantSelectionFragment.kt", l = {58}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C00781 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f52162a;
            public final /* synthetic */ InstamartVariantSelectionFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00781(InstamartVariantSelectionFragment instamartVariantSelectionFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = instamartVariantSelectionFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new C00781(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00781) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f52162a;
                if (i2 == 0) {
                    l.b(obj);
                    InstamartVariantSelectionFragment instamartVariantSelectionFragment = this.b;
                    g gVar = (g) ((i) instamartVariantSelectionFragment.E1()).z.getF87262a();
                    FragmentManager childFragmentManager = instamartVariantSelectionFragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    this.f52162a = 1;
                    if (instamartVariantSelectionFragment.b2.w(gVar, childFragmentManager, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                return Unit.f87273a;
            }
        }

        public AnonymousClass1(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return InstamartVariantSelectionFragment.this.new AnonymousClass1(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f52161a;
            if (i2 == 0) {
                l.b(obj);
                Lifecycle.State state = Lifecycle.State.RESUMED;
                InstamartVariantSelectionFragment instamartVariantSelectionFragment = InstamartVariantSelectionFragment.this;
                C00781 c00781 = new C00781(instamartVariantSelectionFragment, null);
                this.f52161a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(instamartVariantSelectionFragment, state, c00781, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment$onViewCreated$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @c(c = "in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment$onViewCreated$2", f = "InstamartVariantSelectionFragment.kt", l = {66}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52163a;

        /* JADX INFO: renamed from: in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment$onViewCreated$2$1, reason: invalid class name */
        @c(c = "in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment$onViewCreated$2$1", f = "InstamartVariantSelectionFragment.kt", l = {67}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f52164a;
            public final /* synthetic */ InstamartVariantSelectionFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(InstamartVariantSelectionFragment instamartVariantSelectionFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = instamartVariantSelectionFragment;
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
                int i2 = this.f52164a;
                if (i2 == 0) {
                    l.b(obj);
                    InstamartVariantSelectionFragment instamartVariantSelectionFragment = this.b;
                    g gVar = (g) ((i) instamartVariantSelectionFragment.E1()).B.getF87262a();
                    FragmentManager childFragmentManager = instamartVariantSelectionFragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    this.f52164a = 1;
                    if (instamartVariantSelectionFragment.b2.y(gVar, childFragmentManager, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                return Unit.f87273a;
            }
        }

        public AnonymousClass2(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return InstamartVariantSelectionFragment.this.new AnonymousClass2(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f52163a;
            if (i2 == 0) {
                l.b(obj);
                InstamartVariantSelectionFragment instamartVariantSelectionFragment = InstamartVariantSelectionFragment.this;
                LifecycleOwner viewLifecycleOwner = instamartVariantSelectionFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                Lifecycle.State state = Lifecycle.State.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(instamartVariantSelectionFragment, null);
                this.f52163a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(viewLifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment$onViewCreated$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @c(c = "in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment$onViewCreated$3", f = "InstamartVariantSelectionFragment.kt", l = {75}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52165a;

        /* JADX INFO: renamed from: in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment$onViewCreated$3$1, reason: invalid class name */
        @c(c = "in.swiggy.android.imCart.customisation.ui.InstamartVariantSelectionFragment$onViewCreated$3$1", f = "InstamartVariantSelectionFragment.kt", l = {76}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f52166a;
            public final /* synthetic */ InstamartVariantSelectionFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(InstamartVariantSelectionFragment instamartVariantSelectionFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = instamartVariantSelectionFragment;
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
                int i2 = this.f52166a;
                if (i2 == 0) {
                    l.b(obj);
                    InstamartVariantSelectionFragment instamartVariantSelectionFragment = this.b;
                    g gVar = (g) ((i) instamartVariantSelectionFragment.E1()).A.getF87262a();
                    FragmentManager childFragmentManager = instamartVariantSelectionFragment.getChildFragmentManager();
                    childFragmentManager.getClass();
                    this.f52166a = 1;
                    if (instamartVariantSelectionFragment.b2.x(gVar, childFragmentManager, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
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
            return InstamartVariantSelectionFragment.this.new AnonymousClass3(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f52165a;
            if (i2 == 0) {
                l.b(obj);
                InstamartVariantSelectionFragment instamartVariantSelectionFragment = InstamartVariantSelectionFragment.this;
                LifecycleOwner viewLifecycleOwner = instamartVariantSelectionFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                Lifecycle.State state = Lifecycle.State.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(instamartVariantSelectionFragment, null);
                this.f52165a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(viewLifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    public InstamartVariantSelectionFragment() {
        super(q.a(i.class));
        this.b2 = new d(0);
    }

    @Override // in.swiggy.android.imCart.customisation.ui.BaseIMVariantSelectionFragment, in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new AnonymousClass2(null), 3);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new AnonymousClass3(null), 3);
    }
}
