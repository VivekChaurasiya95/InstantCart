package in.swiggy.android.couponlessoffers.ui;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.DialogFragment;
import com.google.android.gms.dynamite.f;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commonsui.ui.o;
import in.swiggy.android.compose.search.result.filters.j0;
import in.swiggy.android.dagger.j9;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/couponlessoffers/ui/CouponLessOfferSuccessFragment;", "Landroidx/fragment/app/DialogFragment;", "Lin/swiggy/android/mvvm/injection/a;", "<init>", "()V", "couponless-offers"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class CouponLessOfferSuccessFragment extends DialogFragment implements in.swiggy.android.mvvm.injection.a, TraceFieldInterface {
    public j9 N;
    public javax.inject.a O;
    public final Lazy P;

    public CouponLessOfferSuccessFragment() {
        b bVar = new b(this, q.a(in.swiggy.android.couponlessoffers.viewmodel.a.class), this);
        Lazy lazy = p.f32020a;
        this.P = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) bVar);
    }

    public static Unit u1(CouponLessOfferSuccessFragment couponLessOfferSuccessFragment) {
        super.onStart();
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
        TraceMachine.startTracing("CouponLessOfferSuccessFragment");
        try {
            TraceMachine.enterMethod(null, "CouponLessOfferSuccessFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "CouponLessOfferSuccessFragment#onCreate", null);
        }
        super.onCreate(bundle);
        setStyle(0, o.DialogStyle);
        setCancelable(true);
        ((in.swiggy.android.couponlessoffers.viewmodel.a) this.P.getF87262a()).J3(getArguments());
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        Window window2;
        try {
            TraceMachine.enterMethod(null, "CouponLessOfferSuccessFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "CouponLessOfferSuccessFragment#onCreateView", null);
        }
        layoutInflater.getClass();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(true);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window2 = dialog3.getWindow()) != null) {
            window2.setStatusBarColor(0);
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null && (window = dialog4.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(requireContext().getColor(in.swiggy.android.commonsui.ui.f.transparent)));
        }
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(new androidx.compose.runtime.internal.f(new j0(27, this, composeView), true, -44346196));
        TraceMachine.exitMethod();
        return composeView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        in.swiggy.android.dodineoutwidgets.di.a.r(this, new a(this, 0));
    }
}
