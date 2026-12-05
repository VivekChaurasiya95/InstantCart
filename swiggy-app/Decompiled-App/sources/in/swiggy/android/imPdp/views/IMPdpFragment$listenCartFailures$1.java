package in.swiggy.android.imPdp.views;

import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.imCart.n;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import in.swiggy.android.imPdp.viewmodels.u;
import in.swiggy.android.instamart_base.store.StoreType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.views.IMPdpFragment$listenCartFailures$1", f = "IMPdpFragment.kt", l = {317}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMPdpFragment$listenCartFailures$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52997a;
    public final /* synthetic */ IMPdpFragment b;

    /* JADX INFO: renamed from: in.swiggy.android.imPdp.views.IMPdpFragment$listenCartFailures$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.views.IMPdpFragment$listenCartFailures$1$1", f = "IMPdpFragment.kt", l = {318}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52998a;
        public final /* synthetic */ IMPdpFragment b;

        /* JADX INFO: renamed from: in.swiggy.android.imPdp.views.IMPdpFragment$listenCartFailures$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imPdp.views.IMPdpFragment$listenCartFailures$1$1$1", f = "IMPdpFragment.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/n;", "it", "", "<anonymous>", "(Lin/swiggy/android/imCart/n;)V"}, k = 3, mv = {2, 2, 0})
        final class C00841 extends SuspendLambda implements Function2<n, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f52999a;
            public final /* synthetic */ IMPdpFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00841(IMPdpFragment iMPdpFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = iMPdpFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                C00841 c00841 = new C00841(this.b, dVar);
                c00841.f52999a = obj;
                return c00841;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00841) create((n) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                FrameLayout frameLayout;
                FragmentManager supportFragmentManager;
                FragmentManager supportFragmentManager2;
                n nVar = (n) this.f52999a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                kotlin.l.b(obj);
                boolean zE = Intrinsics.e(nVar, in.swiggy.android.imCart.l.f52373a);
                IMPdpFragment iMPdpFragment = this.b;
                if (zE) {
                    in.swiggy.android.imPdp.viewmodels.h hVar = (in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1();
                    in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(hVar.f52872j, hVar.f52867e);
                    if (aVar != null && (aVar instanceof u)) {
                        u.F4((u) aVar, 6);
                    }
                } else {
                    boolean z = false;
                    if (Intrinsics.e(nVar, in.swiggy.android.imCart.j.f52371a)) {
                        in.swiggy.android.commonapp.navigator.a aVar2 = IMPdpFragment.g2;
                        in.swiggy.android.imPdp.viewmodels.h hVar2 = (in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1();
                        in.swiggy.android.analytics.interfaces.a aVarG4 = hVar2.g4();
                        aVarG4.a(aVarG4.f(9999, "store-item-view-instamart", "impression-clear-IM-cart", "-", hVar2.f4().f(StoreType.PRIMARY)));
                        FragmentActivity activity = iMPdpFragment.getActivity();
                        if (activity != null && (supportFragmentManager2 = activity.getSupportFragmentManager()) != null && supportFragmentManager2.findFragmentByTag("LocationChangeFragment") == null) {
                            dagger.a aVar3 = iMPdpFragment.c1;
                            if (aVar3 == null) {
                                Intrinsics.l("newRelic");
                                throw null;
                            }
                            Object obj2 = aVar3.get();
                            obj2.getClass();
                            in.swiggy.android.analytics.newrelic.b bVar = (in.swiggy.android.analytics.newrelic.b) obj2;
                            in.swiggy.android.analytics.interfaces.a aVarG5 = ((in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1()).g4();
                            AppType appType = AppType.Instamart;
                            dagger.a aVar4 = iMPdpFragment.e1;
                            if (aVar4 == null) {
                                Intrinsics.l("pageSkeletonDataManager");
                                throw null;
                            }
                            LocationChangeFragment locationChangeFragmentS = in.swiggy.android.commonapp.navigator.d.s(bVar, aVarG5, appType, null, "store-item-view-instamart", ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar4.get())).u(), true, 136);
                            locationChangeFragmentS.setStyle(0, in.swiggy.android.commonapp_kit.f.FullScreenDialogStyle);
                            locationChangeFragmentS.W = new h(iMPdpFragment, 3);
                            locationChangeFragmentS.V = new in.swiggy.android.fragments.scenesOnboarding.c(locationChangeFragmentS, 13);
                            in.swiggy.android.dodineoutwidgets.di.a.M(locationChangeFragmentS, supportFragmentManager2, "LocationChangeFragment", false);
                        }
                    } else if (Intrinsics.e(nVar, in.swiggy.android.imCart.k.f52372a)) {
                        in.swiggy.android.commonapp.navigator.a aVar5 = IMPdpFragment.g2;
                        FragmentActivity activity2 = iMPdpFragment.getActivity();
                        Fragment fragmentFindFragmentByTag = (activity2 == null || (supportFragmentManager = activity2.getSupportFragmentManager()) == null) ? null : supportFragmentManager.findFragmentByTag("LocationChangeFragment");
                        if (fragmentFindFragmentByTag != null) {
                            LocationChangeFragment locationChangeFragment = fragmentFindFragmentByTag instanceof LocationChangeFragment ? (LocationChangeFragment) fragmentFindFragmentByTag : null;
                            if (locationChangeFragment != null) {
                                locationChangeFragment.dismissAllowingStateLoss();
                            }
                        }
                    } else {
                        if (!(nVar instanceof in.swiggy.android.imCart.m)) {
                            p.j();
                            return null;
                        }
                        in.swiggy.android.commonapp_kit.databinding.b bVar2 = iMPdpFragment.V1;
                        if (bVar2 != null && (frameLayout = bVar2.z) != null && ((int) frameLayout.getTranslationY()) == 500) {
                            z = true;
                        }
                        if (((in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1()).S.b && z) {
                            ((in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1()).u0(((in.swiggy.android.imCart.m) nVar).f52390a);
                        }
                    }
                }
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(IMPdpFragment iMPdpFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = iMPdpFragment;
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
            int i2 = this.f52998a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                IMPdpFragment iMPdpFragment = this.b;
                j0 j0VarQ = ((in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1()).a4().q();
                C00841 c00841 = new C00841(iMPdpFragment, null);
                this.f52998a = 1;
                if (kotlinx.coroutines.flow.i.h(j0VarQ, c00841, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMPdpFragment$listenCartFailures$1(IMPdpFragment iMPdpFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iMPdpFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMPdpFragment$listenCartFailures$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMPdpFragment$listenCartFailures$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52997a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Lifecycle.State state = Lifecycle.State.RESUMED;
            IMPdpFragment iMPdpFragment = this.b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(iMPdpFragment, null);
            this.f52997a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(iMPdpFragment, state, anonymousClass1, this) == coroutineSingletons) {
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
