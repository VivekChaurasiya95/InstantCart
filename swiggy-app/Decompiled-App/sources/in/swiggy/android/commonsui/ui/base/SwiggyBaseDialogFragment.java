package in.swiggy.android.commonsui.ui.base;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.swiggy.android.commons.room.f;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Metadata;
import kotlin.d;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/commonsui/ui/base/SwiggyBaseDialogFragment;", "Landroidx/appcompat/app/AppCompatDialogFragment;", "<init>", "()V", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
@Instrumented
public abstract class SwiggyBaseDialogFragment extends AppCompatDialogFragment implements TraceFieldInterface {
    public View N;
    public f O;
    public Trace P;

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public final void _nr_setTrace(Trace trace) {
        try {
            this.P = trace;
        } catch (Exception unused) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        try {
            TraceMachine.enterMethod(this.P, "SwiggyBaseDialogFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "SwiggyBaseDialogFragment#onCreateView", null);
        }
        layoutInflater.getClass();
        Context context = getF30397e();
        if (context != null) {
            this.O = f.b(context.getApplicationContext());
        }
        this.N = u1(layoutInflater, viewGroup);
        if (getDialog() != null) {
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                window.requestFeature(1);
            }
            Dialog dialog2 = getDialog();
            if (dialog2 != null) {
                dialog2.setCanceledOnTouchOutside(false);
            }
        }
        View view = this.N;
        if (view != null) {
            view.setOnTouchListener(new in.swiggy.android.a(4));
        }
        w1();
        View view2 = this.N;
        if (view2 != null) {
            in.swiggy.android.widget.grid.meals.view.di.a.C(view2, Haptic.Weak);
        }
        View view3 = this.N;
        TraceMachine.exitMethod();
        return view3;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        View view = getView();
        if (view != null) {
            in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        try {
            super.onStart();
        } catch (Exception unused) {
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void setArguments(Bundle bundle) {
        Bundle bundleC;
        f fVar = this.O;
        if (fVar != null && (bundleC = fVar.c(bundle)) != null) {
            bundle = bundleC;
        }
        super.setArguments(bundle);
    }

    public abstract View u1(LayoutInflater layoutInflater, ViewGroup viewGroup);

    public final Bundle v1() {
        Bundle bundleA;
        f fVar = this.O;
        return (fVar == null || (bundleA = fVar.a(getArguments())) == null) ? getArguments() : bundleA;
    }

    public abstract void w1();
}
