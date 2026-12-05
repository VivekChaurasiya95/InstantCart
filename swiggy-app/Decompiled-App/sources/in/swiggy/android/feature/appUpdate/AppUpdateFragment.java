package in.swiggy.android.feature.appUpdate;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.work.impl.model.p;
import dagger.android.support.DaggerDialogFragment;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.feature.appUpdate.data.AppUpdateCtaType;
import in.swiggy.android.overlay.data.OverlayRemovalState;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.overlay.data.g;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/feature/appUpdate/AppUpdateFragment;", "Ldagger/android/support/DaggerDialogFragment;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/e", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AppUpdateFragment extends DaggerDialogFragment {
    public dagger.internal.e O;
    public final Lazy P;
    public dagger.a Q;
    public in.swiggy.android.overlay.handler.b R;
    public in.swiggy.android.commons.utils.a S;
    public boolean T;
    public boolean U;
    public boolean V;
    public u1 W;
    public u1 X;

    /* JADX INFO: renamed from: in.swiggy.android.feature.appUpdate.AppUpdateFragment$onResume$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.appUpdate.AppUpdateFragment$onResume$1", f = "AppUpdateFragment.kt", l = {214}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47727a;

        public AnonymousClass1(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return AppUpdateFragment.this.new AnonymousClass1(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f47727a;
            int i3 = 1;
            if (i2 == 0) {
                l.b(obj);
                AppUpdateFragment appUpdateFragment = AppUpdateFragment.this;
                kotlinx.coroutines.flow.d0 d0Var = ((in.swiggy.android.apputils.appUpdate.e) appUpdateFragment.v1().get()).f30286d;
                d dVar = new d(appUpdateFragment, i3);
                this.f47727a = 1;
                if (d0Var.f87958a.collect(dVar, this) == coroutineSingletons) {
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

    static {
        new in.swiggy.android.commonapp.navigator.e(11);
    }

    public AppUpdateFragment() {
        e eVar = new e(this, q.a(f.class), this);
        Lazy lazy = in.swiggy.android.commons.utils.p.f32020a;
        this.P = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) eVar);
        this.U = true;
    }

    public static Unit u1(AppUpdateFragment appUpdateFragment) {
        super.onStart();
        return Unit.f87273a;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismiss() {
        LayoutInflater.Factory activity = getActivity();
        in.swiggy.android.feature.appUpdate.interfaces.a aVar = activity instanceof in.swiggy.android.feature.appUpdate.interfaces.a ? (in.swiggy.android.feature.appUpdate.interfaces.a) activity : null;
        if (aVar != null) {
            AppUpdatePopupState appUpdatePopupState = AppUpdatePopupState.DISMISSED;
            appUpdatePopupState.getClass();
            ((HomeActivity) aVar).v1().e1.setValue(appUpdatePopupState);
        }
        in.swiggy.android.overlay.handler.b bVar = this.R;
        if (bVar == null) {
            Intrinsics.l("overlayUseCase");
            throw null;
        }
        if (bVar.e() && this.U) {
            in.swiggy.android.overlay.handler.b bVar2 = this.R;
            if (bVar2 == null) {
                Intrinsics.l("overlayUseCase");
                throw null;
            }
            bVar2.a(new g(OverlayType.IN_APP_UPDATE_FORCE_OVERLAY, OverlayRemovalState.ALL_SCREENS), false);
        }
        super.dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        AppUpdateCtaType appUpdateCtaTypeValueOf;
        String string;
        layoutInflater.getClass();
        Bundle arguments = getArguments();
        in.swiggy.android.composer.feature.appUpdate.data.a aVarL3 = null;
        Boolean boolValueOf = arguments != null ? Boolean.valueOf(arguments.getBoolean("is_optional_app_update")) : null;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("app_update_cta_type") : null;
        if (string2 == null || (appUpdateCtaTypeValueOf = AppUpdateCtaType.valueOf(string2)) == null) {
            appUpdateCtaTypeValueOf = AppUpdateCtaType.LAUNCH_PLAY_STORE;
        }
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string = arguments3.getString("app_update_screen_name")) == null) {
            string = "";
        }
        this.T = boolValueOf != null ? boolValueOf.booleanValue() : false;
        if (string.equals("force_update")) {
            f fVarW1 = w1();
            String string3 = requireContext().getString(in.swiggy.android.composer.d.update_available);
            String string4 = requireContext().getString(in.swiggy.android.composer.d.urgently_update);
            boolean zBooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : false;
            w1().J3();
            aVarL3 = f.L3(fVarW1, "", string3, string4, zBooleanValue);
        } else {
            w1().M3(boolValueOf);
        }
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(new androidx.compose.runtime.internal.f(new a(this, aVarL3, appUpdateCtaTypeValueOf), true, 2052379034));
        return composeView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        u1 u1Var = this.W;
        if (u1Var != null) {
            u1Var.e(null);
        }
        u1 u1Var2 = this.X;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.V) {
            u1 u1Var = this.X;
            if (u1Var != null) {
                u1Var.e(null);
            }
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            this.X = n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new AnonymousClass1(null), 3);
            ((in.swiggy.android.apputils.appUpdate.e) v1().get()).b();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        in.swiggy.android.dodineoutwidgets.di.a.r(this, new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 9));
    }

    public final dagger.a v1() {
        dagger.a aVar = this.Q;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyAppUpdateManager");
        throw null;
    }

    public final f w1() {
        return (f) this.P.getF87262a();
    }
}
