package in.swiggy.android.dash.view.dialogs;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.fragment.app.DialogFragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.swiggy.android.dash.databinding.d;
import in.swiggy.android.dash.i;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/dash/view/dialogs/DoubleActionDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "dash"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class DoubleActionDialog extends DialogFragment implements TraceFieldInterface {
    public d N;
    public String O;
    public String P;
    public String Q;
    public String R;
    public Function0 S;
    public Function0 T;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        TraceMachine.startTracing("DoubleActionDialog");
        try {
            TraceMachine.enterMethod(null, "DoubleActionDialog#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "DoubleActionDialog#onCreate", null);
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.O = arguments != null ? arguments.getString(EntityTileTextContainer.TITLE) : null;
        Bundle arguments2 = getArguments();
        this.P = arguments2 != null ? arguments2.getString("message") : null;
        Bundle arguments3 = getArguments();
        this.Q = arguments3 != null ? arguments3.getString("positive_text") : null;
        Bundle arguments4 = getArguments();
        this.R = arguments4 != null ? arguments4.getString("negative_text") : null;
        setCancelable(false);
        TraceMachine.exitMethod();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(null, "DoubleActionDialog#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "DoubleActionDialog#onCreateView", null);
        }
        layoutInflater.getClass();
        z zVarD = h.d(layoutInflater, i.dialog_two_action, viewGroup, false, null);
        zVarD.getClass();
        d dVar = (d) zVarD;
        this.N = dVar;
        if (dVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        View view = dVar.f10142e;
        TraceMachine.exitMethod();
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        try {
            super.onStart();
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
        view.getClass();
        super.onViewCreated(view, bundle);
        d dVar = this.N;
        if (dVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        dVar.z.setText(this.O);
        d dVar2 = this.N;
        if (dVar2 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        dVar2.w.setText(this.P);
        d dVar3 = this.N;
        if (dVar3 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        dVar3.y.setText(this.Q);
        d dVar4 = this.N;
        if (dVar4 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        dVar4.x.setText(this.R);
        d dVar5 = this.N;
        if (dVar5 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        final int i2 = 0;
        dVar5.y.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.dash.view.dialogs.a
            public final /* synthetic */ DoubleActionDialog b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                DoubleActionDialog doubleActionDialog = this.b;
                switch (i3) {
                    case 0:
                        Function0 function0 = doubleActionDialog.S;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        doubleActionDialog.dismiss();
                        break;
                    default:
                        Function0 function1 = doubleActionDialog.T;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        doubleActionDialog.dismiss();
                        break;
                }
            }
        });
        d dVar6 = this.N;
        if (dVar6 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        final int i3 = 1;
        dVar6.x.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.dash.view.dialogs.a
            public final /* synthetic */ DoubleActionDialog b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i4 = i3;
                DoubleActionDialog doubleActionDialog = this.b;
                switch (i4) {
                    case 0:
                        Function0 function0 = doubleActionDialog.S;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        doubleActionDialog.dismiss();
                        break;
                    default:
                        Function0 function1 = doubleActionDialog.T;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        doubleActionDialog.dismiss();
                        break;
                }
            }
        });
    }
}
