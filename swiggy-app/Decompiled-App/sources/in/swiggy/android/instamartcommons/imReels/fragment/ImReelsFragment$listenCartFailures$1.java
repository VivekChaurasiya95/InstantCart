package in.swiggy.android.instamartcommons.imReels.fragment;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.imCart.m;
import in.swiggy.android.imCart.n;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.store.StoreType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$listenCartFailures$1", f = "ImReelsFragment.kt", l = {493}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ImReelsFragment$listenCartFailures$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55138a;
    public final /* synthetic */ ImReelsFragment b;

    /* JADX INFO: renamed from: in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$listenCartFailures$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$listenCartFailures$1$1", f = "ImReelsFragment.kt", l = {494}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f55139a;
        public final /* synthetic */ ImReelsFragment b;

        /* JADX INFO: renamed from: in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$listenCartFailures$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment$listenCartFailures$1$1$1", f = "ImReelsFragment.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/n;", "it", "", "<anonymous>", "(Lin/swiggy/android/imCart/n;)V"}, k = 3, mv = {2, 2, 0})
        final class C00861 extends SuspendLambda implements Function2<n, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f55140a;
            public final /* synthetic */ ImReelsFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00861(ImReelsFragment imReelsFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = imReelsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                C00861 c00861 = new C00861(this.b, dVar);
                c00861.f55140a = obj;
                return c00861;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00861) create((n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                FragmentManager supportFragmentManager;
                FragmentManager supportFragmentManager2;
                n nVar = (n) this.f55140a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                l.b(obj);
                boolean zE = Intrinsics.e(nVar, in.swiggy.android.imCart.l.f52373a);
                ImReelsFragment imReelsFragment = this.b;
                if (zE) {
                    k kVar = (k) imReelsFragment.u1();
                    if (!kVar.O) {
                        kVar.B.clear();
                        kVar.M = null;
                        kVar.N = true;
                        kVar.I.f(0);
                        kVar.L.f(false);
                        kVar.w.clear();
                        kVar.Q.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.instamartcommons.imReels.model.d.f55183a));
                        kVar.Z3();
                    }
                } else if (Intrinsics.e(nVar, in.swiggy.android.imCart.j.f52371a)) {
                    f fVar = ImReelsFragment.b2;
                    k kVar2 = (k) imReelsFragment.u1();
                    in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) kVar2.W3().get();
                    Object obj2 = kVar2.Y3().get();
                    obj2.getClass();
                    aVar.a(aVar.f(9999, "instamart-reels", "impression-clear-IM-cart", "-", ((in.swiggy.android.instamart.repository.k) obj2).f(StoreType.PRIMARY)));
                    FragmentActivity activity = imReelsFragment.getActivity();
                    if (activity != null && (supportFragmentManager2 = activity.getSupportFragmentManager()) != null && supportFragmentManager2.findFragmentByTag("LocationChangeFragment") == null) {
                        dagger.a aVar2 = imReelsFragment.p1;
                        if (aVar2 == null) {
                            Intrinsics.l("newRelic");
                            throw null;
                        }
                        Object obj3 = aVar2.get();
                        obj3.getClass();
                        in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) obj3;
                        Object obj4 = ((k) imReelsFragment.u1()).W3().get();
                        obj4.getClass();
                        in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) obj4;
                        AppType appType = AppType.Instamart;
                        dagger.a aVar4 = imReelsFragment.A1;
                        if (aVar4 == null) {
                            Intrinsics.l("pageSkeletonDataManager");
                            throw null;
                        }
                        LocationChangeFragment locationChangeFragmentS = in.swiggy.android.commonapp.navigator.d.s(bVar, aVar3, appType, null, "instamart-reels", ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar4.get())).u(), true, 136);
                        locationChangeFragmentS.setStyle(0, in.swiggy.android.commonapp_kit.f.FullScreenDialogStyle);
                        locationChangeFragmentS.W = new b(imReelsFragment, 2);
                        locationChangeFragmentS.V = new i(locationChangeFragmentS, 4);
                        in.swiggy.android.dodineoutwidgets.di.a.M(locationChangeFragmentS, supportFragmentManager2, "LocationChangeFragment", false);
                    }
                } else if (Intrinsics.e(nVar, in.swiggy.android.imCart.k.f52372a)) {
                    f fVar2 = ImReelsFragment.b2;
                    FragmentActivity activity2 = imReelsFragment.getActivity();
                    Fragment fragmentFindFragmentByTag = (activity2 == null || (supportFragmentManager = activity2.getSupportFragmentManager()) == null) ? null : supportFragmentManager.findFragmentByTag("LocationChangeFragment");
                    if (fragmentFindFragmentByTag != null) {
                        LocationChangeFragment locationChangeFragment = fragmentFindFragmentByTag instanceof LocationChangeFragment ? (LocationChangeFragment) fragmentFindFragmentByTag : null;
                        if (locationChangeFragment != null) {
                            locationChangeFragment.dismissAllowingStateLoss();
                        }
                    }
                } else {
                    if (!(nVar instanceof m)) {
                        p.j();
                        return null;
                    }
                    if (((int) ((in.swiggy.android.instamartcommons.databinding.d) imReelsFragment.t1()).A.z.getTranslationY()) == 500) {
                        ((k) imReelsFragment.u1()).u0(((m) nVar).f52390a);
                    }
                }
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ImReelsFragment imReelsFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = imReelsFragment;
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
            int i2 = this.f55139a;
            if (i2 == 0) {
                l.b(obj);
                ImReelsFragment imReelsFragment = this.b;
                j0 j0VarQ = ((y) ((k) imReelsFragment.u1()).X3().get()).q();
                C00861 c00861 = new C00861(imReelsFragment, null);
                this.f55139a = 1;
                if (kotlinx.coroutines.flow.i.h(j0VarQ, c00861, this) == coroutineSingletons) {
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
    public ImReelsFragment$listenCartFailures$1(ImReelsFragment imReelsFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = imReelsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ImReelsFragment$listenCartFailures$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ImReelsFragment$listenCartFailures$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55138a;
        if (i2 == 0) {
            l.b(obj);
            Lifecycle.State state = Lifecycle.State.RESUMED;
            ImReelsFragment imReelsFragment = this.b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(imReelsFragment, null);
            this.f55138a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(imReelsFragment, state, anonymousClass1, this) == coroutineSingletons) {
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
