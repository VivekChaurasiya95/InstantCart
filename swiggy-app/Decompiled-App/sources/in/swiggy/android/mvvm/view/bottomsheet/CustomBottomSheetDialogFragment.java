package in.swiggy.android.mvvm.view.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;

/* JADX INFO: loaded from: classes6.dex */
@Instrumented
public abstract class CustomBottomSheetDialogFragment extends AppCompatDialogFragment implements TraceFieldInterface {
    public static final String T = l.o("CustomBottomSheetDialogFragment", ".swipeable");
    public static final String U = l.o("CustomBottomSheetDialogFragment", ".darkBg");
    public static final String V = l.o("CustomBottomSheetDialogFragment", ".cancellable");
    public boolean N;
    public boolean O;
    public boolean P;
    public b Q;
    public in.swiggy.android.searchpagecommons.l R;
    public in.swiggy.android.tejas.payment.manager.b S;

    public static Bundle u1(boolean z, boolean z2, boolean z3) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(T, z);
        bundle.putBoolean(U, z2);
        bundle.putBoolean(V, z3);
        return bundle;
    }

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public final void _nr_setTrace(Trace trace) {
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.N = arguments.getBoolean(T);
            this.O = arguments.getBoolean(U);
            this.P = arguments.getBoolean(V);
        }
        b bVar = new b(this, super.getContext(), getTheme(), this.N, this.O, this.P);
        this.Q = bVar;
        in.swiggy.android.tejas.payment.manager.b bVar2 = this.S;
        if (bVar2 != null) {
            bVar.n = bVar2;
        }
        if (bVar.getWindow() != null) {
            this.Q.getWindow().addFlags(67108864);
        }
        return this.Q;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        try {
            super.onStart();
            v1();
        } catch (Exception unused) {
            dismissAllowingStateLoss();
        }
    }

    public void v1() {
    }

    public final void w1() {
        b bVar = this.Q;
        if (bVar != null) {
            bVar.f57962g = true;
            CustomBottomSheetBehaviour customBottomSheetBehaviour = bVar.f57963h;
            if (customBottomSheetBehaviour != null) {
                customBottomSheetBehaviour.L(3);
            }
        }
    }
}
