package in.swiggy.android.nux.login;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import com.google.android.exoplayer2.ui.m0;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.nux.databinding.n;
import in.swiggy.android.nux.services.LoginSignupServices;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.login.LoginFragmentViewModel$showLoginHalfCard$1", f = "LoginFragmentViewModel.kt", l = {264}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LoginFragmentViewModel$showLoginHalfCard$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60600a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: in.swiggy.android.nux.login.LoginFragmentViewModel$showLoginHalfCard$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.login.LoginFragmentViewModel$showLoginHalfCard$1$1", f = "LoginFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f60601a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(f fVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f60601a = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f60601a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Type inference failed for: r5v1, types: [in.swiggy.android.nux.services.d] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            f fVar = this.f60601a;
            final LoginSignupServices loginSignupServices = fVar.I;
            String str = fVar.Y;
            loginSignupServices.getClass();
            str.getClass();
            in.swiggy.android.base.services.uicomponent.a aVar = loginSignupServices.f60999l;
            aVar.f(101);
            final n nVar = loginSignupServices.t;
            if (nVar != null) {
                View view = nVar.y;
                CardView cardView = nVar.I;
                loginSignupServices.q = BottomSheetBehavior.y(cardView);
                int iN = (int) (((double) loginSignupServices.N()) / loginSignupServices.M());
                BottomSheetBehavior bottomSheetBehavior = loginSignupServices.q;
                final int i2 = 0;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.I(iN);
                    bottomSheetBehavior.E = false;
                    bottomSheetBehavior.L(4);
                    bottomSheetBehavior.s(new in.swiggy.android.nux.services.e(loginSignupServices, bottomSheetBehavior, nVar));
                }
                loginSignupServices.w = new io.reactivex.functions.a() { // from class: in.swiggy.android.nux.services.d
                    @Override // io.reactivex.functions.a
                    public final void run() {
                        int i3 = i2;
                        n nVar2 = nVar;
                        LoginSignupServices loginSignupServices2 = loginSignupServices;
                        switch (i3) {
                            case 0:
                                com.facebook.appevents.internal.e.E(loginSignupServices2.p, nVar2.J);
                                loginSignupServices2.P();
                                break;
                            default:
                                if (!loginSignupServices2.u) {
                                    loginSignupServices2.P();
                                } else {
                                    com.facebook.appevents.internal.e.E(loginSignupServices2.p, nVar2.J);
                                }
                                break;
                        }
                    }
                };
                nVar.f10142e.post(new in.swiggy.android.imPdp.views.g(25, nVar, loginSignupServices));
                cardView.setTranslationY(iN);
                cardView.animate().alpha(1.0f).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(360L).setInterpolator(new DecelerateInterpolator()).start();
                view.animate().alpha(1.0f).setDuration(360L).setInterpolator(new DecelerateInterpolator()).start();
                view.setOnClickListener(new m0(2, loginSignupServices, nVar, str));
                cardView.setOnClickListener(new in.swiggy.android.dogallery.ui.a(loginSignupServices, 24));
                final int i3 = 1;
                nVar.J.setOnBackKeyListener(new io.reactivex.functions.a() { // from class: in.swiggy.android.nux.services.d
                    @Override // io.reactivex.functions.a
                    public final void run() {
                        int i4 = i3;
                        n nVar2 = nVar;
                        LoginSignupServices loginSignupServices2 = loginSignupServices;
                        switch (i4) {
                            case 0:
                                com.facebook.appevents.internal.e.E(loginSignupServices2.p, nVar2.J);
                                loginSignupServices2.P();
                                break;
                            default:
                                if (!loginSignupServices2.u) {
                                    loginSignupServices2.P();
                                } else {
                                    com.facebook.appevents.internal.e.E(loginSignupServices2.p, nVar2.J);
                                }
                                break;
                        }
                    }
                });
                if ((aVar instanceof Fragment) && (aVar instanceof in.swiggy.android.nux.onboarding.utility.a)) {
                    loginSignupServices.R(300L, new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(26, aVar, loginSignupServices));
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginFragmentViewModel$showLoginHalfCard$1(f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LoginFragmentViewModel$showLoginHalfCard$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LoginFragmentViewModel$showLoginHalfCard$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60600a;
        if (i2 == 0) {
            l.b(obj);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = m.f88127a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, null);
            this.f60600a = 1;
            if (kotlinx.coroutines.n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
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
