package in.swiggy.android.discovery.fragment;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.z;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.swiggy.android.commonapp.databinding.p5;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/discovery/fragment/HabitFormationOnboardingFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class HabitFormationOnboardingFragment extends DialogFragment implements TraceFieldInterface {
    public final ViewModelLazy N;
    public in.swiggy.android.mxn.feature.habitforming.c O;
    public p5 P;

    public HabitFormationOnboardingFragment() {
        final HabitFormationOnboardingFragment$special$$inlined$viewModels$default$1 habitFormationOnboardingFragment$special$$inlined$viewModels$default$1 = new HabitFormationOnboardingFragment$special$$inlined$viewModels$default$1(this);
        final Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ViewModelStoreOwner>() { // from class: in.swiggy.android.discovery.fragment.HabitFormationOnboardingFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return (ViewModelStoreOwner) habitFormationOnboardingFragment$special$$inlined$viewModels$default$1.invoke();
            }
        });
        this.N = new ViewModelLazy(kotlin.jvm.internal.q.a(in.swiggy.android.discovery.viewmodels.x.class), new Function0<ViewModelStore>() { // from class: in.swiggy.android.discovery.fragment.HabitFormationOnboardingFragment$special$$inlined$viewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ((ViewModelStoreOwner) lazy.getF87262a()).getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.swiggy.android.discovery.fragment.HabitFormationOnboardingFragment$special$$inlined$viewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory;
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) lazy.getF87262a();
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwner instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwner : null;
                return (hasDefaultViewModelProviderFactory == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? this.b.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            }
        }, new Function0<CreationExtras>() { // from class: in.swiggy.android.discovery.fragment.HabitFormationOnboardingFragment$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) lazy.getF87262a();
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwner instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwner : null;
                return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            }
        });
    }

    public static final void u1(HabitFormationOnboardingFragment habitFormationOnboardingFragment, float f2) {
        in.swiggy.android.mxn.feature.habitforming.b bVar;
        in.swiggy.android.mxn.feature.habitforming.c cVar = habitFormationOnboardingFragment.O;
        if (cVar != null && (bVar = cVar.b) != null) {
            HashMap mapP = androidx.compose.ui.unit.a.p("bl", "IM");
            AnalyticsData analyticsData = bVar.f58882f;
            if (analyticsData != null) {
                in.swiggy.android.analytics.interfaces.a aVarT3 = bVar.T3();
                String screenName = analyticsData.getScreenName();
                Integer position = analyticsData.getPosition();
                bVar.T3().d(aVarT3.v(position != null ? position.intValue() : 9999, screenName, "click-close-habit-formation-onboarding", "", mapP));
            }
        }
        p5 p5Var = habitFormationOnboardingFragment.P;
        p5Var.getClass();
        DLSLottieAnimationView dLSLottieAnimationView = p5Var.x;
        dLSLottieAnimationView.getClass();
        dLSLottieAnimationView.setVisibility(8);
        AppCompatImageView appCompatImageView = p5Var.w;
        appCompatImageView.getClass();
        appCompatImageView.setVisibility(8);
        p5Var.y.animate().alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(400L).start();
        p5Var.z.animate().translationY(f2).setDuration(400L).setInterpolator(new androidx.interpolator.view.animation.b()).withEndAction(new e(habitFormationOnboardingFragment, 1)).start();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("HabitFormationOnboardingFragment");
        try {
            TraceMachine.enterMethod(null, "HabitFormationOnboardingFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "HabitFormationOnboardingFragment#onCreate", null);
        }
        super.onCreate(bundle);
        setStyle(0, in.swiggy.android.commonsui.ui.o.Theme_AppCompat_Light_NoActionBar_FullScreen_Transparent);
        TraceMachine.exitMethod();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(null, "HabitFormationOnboardingFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "HabitFormationOnboardingFragment#onCreateView", null);
        }
        layoutInflater.getClass();
        int i2 = p5.B;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        p5 p5Var = (p5) z.s(layoutInflater, in.swiggy.android.commonapp.i.onboarding_hf, viewGroup, false, null);
        this.P = p5Var;
        p5Var.getClass();
        ViewModelLazy viewModelLazy = this.N;
        p5Var.Z((in.swiggy.android.discovery.viewmodels.x) viewModelLazy.getF87262a());
        ((in.swiggy.android.discovery.viewmodels.x) viewModelLazy.getF87262a()).f43321d.f(this.O);
        p5 p5Var2 = this.P;
        p5Var2.getClass();
        View view = p5Var2.f10142e;
        view.getClass();
        TraceMachine.exitMethod();
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        in.swiggy.android.mxn.feature.habitforming.b bVar;
        super.onDestroyView();
        in.swiggy.android.mxn.feature.habitforming.c cVar = this.O;
        if (cVar != null && (bVar = cVar.b) != null) {
            in.swiggy.android.mxn.feature.habitforming.b.Z3(bVar);
        }
        this.P = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Window window;
        try {
            super.onStart();
            Dialog dialog = getDialog();
            if (dialog == null || (window = dialog.getWindow()) == null) {
                return;
            }
            window.setLayout(-1, -1);
        } catch (WindowManager.BadTokenException unused) {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
        } catch (IllegalStateException unused2) {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Float f2;
        view.getClass();
        super.onViewCreated(view, bundle);
        in.swiggy.android.mxn.feature.habitforming.c cVar = this.O;
        if (cVar == null || cVar.f58890a == null || (f2 = cVar.f58891c) == null || Intrinsics.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
            dismissAllowingStateLoss();
            return;
        }
        p5 p5Var = this.P;
        p5Var.getClass();
        ImageView imageView = p5Var.z;
        try {
            p5Var.j();
            View view2 = p5Var.f10142e;
            view2.getClass();
            view2.setVisibility(0);
            in.swiggy.android.mxn.feature.habitforming.c cVar2 = this.O;
            imageView.setImageBitmap(cVar2 != null ? cVar2.f58890a : null);
            imageView.setVisibility(0);
            DLSLottieAnimationView dLSLottieAnimationView = p5Var.x;
            dLSLottieAnimationView.getClass();
            dLSLottieAnimationView.setVisibility(8);
            AppCompatImageView appCompatImageView = p5Var.w;
            appCompatImageView.getClass();
            appCompatImageView.setVisibility(8);
            p5 p5Var2 = this.P;
            p5Var2.getClass();
            View view3 = p5Var2.f10142e;
            view3.getClass();
            androidx.core.view.z.a(view3, new in.swiggy.android.commonsui.utils.itemanimators.c(view3, this, false, 1));
        } catch (Exception unused) {
            dismissAllowingStateLoss();
        }
    }
}
