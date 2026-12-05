package in.swiggy.android.feature.offerPopup;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.i0;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.z1;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.gms.dynamite.f;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.feature.menuv2.viewmodel.g;
import in.swiggy.android.feature.menuv2.viewmodel.i;
import in.swiggy.android.foodcommons.j;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/feature/offerPopup/OfferInfoPopupFragment;", "Landroidx/fragment/app/DialogFragment;", "Lin/swiggy/android/mvvm/injection/a;", "<init>", "()V", "foodcommons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class OfferInfoPopupFragment extends DialogFragment implements in.swiggy.android.mvvm.injection.a, TraceFieldInterface {
    public j9 N;
    public javax.inject.a O;
    public final Lazy P;
    public final ViewModelLazy Q;

    public OfferInfoPopupFragment() {
        d dVar = new d(this, q.a(g.class), this);
        Lazy lazy = p.f32020a;
        this.P = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) dVar);
        this.Q = z1.a(this, q.a(i.class), new Function0<ViewModelStore>() { // from class: in.swiggy.android.feature.offerPopup.OfferInfoPopupFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().get$viewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: in.swiggy.android.feature.offerPopup.OfferInfoPopupFragment$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.swiggy.android.feature.offerPopup.OfferInfoPopupFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
    }

    public static Unit u1(OfferInfoPopupFragment offerInfoPopupFragment) {
        Window window;
        super.onStart();
        Dialog dialog = offerInfoPopupFragment.getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
        return Unit.f87273a;
    }

    @Override // in.swiggy.android.mvvm.injection.a
    /* JADX INFO: renamed from: c0, reason: from getter */
    public final j9 getN() {
        return this.N;
    }

    @Override // in.swiggy.android.mvvm.injection.a
    public final void f1(j9 j9Var) {
        this.N = j9Var;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        j9 j9Var = this.N;
        if (j9Var == null || !j9Var.a(this)) {
            f.t0(this);
        }
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("OfferInfoPopupFragment");
        try {
            TraceMachine.enterMethod(null, "OfferInfoPopupFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "OfferInfoPopupFragment#onCreate", null);
        }
        super.onCreate(bundle);
        setStyle(0, j.BottomSheetDialogStyle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            v1().L3((OfferPopup) arguments.getParcelable("offer_popup_data"));
        }
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(null, "OfferInfoPopupFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "OfferInfoPopupFragment#onCreateView", null);
        }
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(new androidx.compose.runtime.internal.f(new b(this, 1), true, 270813128));
        composeView.setImportantForAccessibility(2);
        composeView.setContentDescription(null);
        composeView.setFocusable(0);
        TraceMachine.exitMethod();
        return composeView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        in.swiggy.android.dodineoutwidgets.di.a.r(this, new Function0() { // from class: in.swiggy.android.feature.offerPopup.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OfferInfoPopupFragment.u1(this.f49630a);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        i0 onBackPressedDispatcher;
        view.getClass();
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        onBackPressedDispatcher.b(new c(), viewLifecycleOwner);
    }

    public final g v1() {
        return (g) this.P.getF87262a();
    }
}
