package in.swiggy.android.feature.address.alertDialog;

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
import in.swiggy.android.commonapp.databinding.n4;
import in.swiggy.android.commonapp.i;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/feature/address/alertDialog/AddressAlertDialog;", "Landroidx/fragment/app/DialogFragment;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class AddressAlertDialog extends DialogFragment implements TraceFieldInterface {
    public Function0 N;
    public Function0 O;
    public n4 P;

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        AddressDialogData addressDialogData;
        try {
            TraceMachine.enterMethod(null, "AddressAlertDialog#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "AddressAlertDialog#onCreateView", null);
        }
        layoutInflater.getClass();
        final int i2 = 0;
        z zVarD = h.d(layoutInflater, i.layout_address_dialog, viewGroup, false, null);
        zVarD.getClass();
        this.P = (n4) zVarD;
        Bundle arguments = getArguments();
        if (arguments == null || (addressDialogData = (AddressDialogData) arguments.getParcelable("AddressAlertDialog.data")) == null) {
            addressDialogData = new AddressDialogData("", null, null, "");
        }
        n4 n4Var = this.P;
        if (n4Var == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        n4Var.x.setText(addressDialogData.f47623a);
        String str = addressDialogData.b;
        n4 n4Var2 = this.P;
        if (str == null) {
            if (n4Var2 == null) {
                Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                throw null;
            }
            n4Var2.w.setVisibility(8);
        } else {
            if (n4Var2 == null) {
                Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                throw null;
            }
            n4Var2.w.setText(str);
        }
        String str2 = addressDialogData.f47624c;
        n4 n4Var3 = this.P;
        if (str2 == null) {
            if (n4Var3 == null) {
                Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                throw null;
            }
            n4Var3.z.setVisibility(8);
        } else {
            if (n4Var3 == null) {
                Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                throw null;
            }
            n4Var3.z.setText(str2);
            n4 n4Var4 = this.P;
            if (n4Var4 == null) {
                Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
                throw null;
            }
            n4Var4.z.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.feature.address.alertDialog.a
                public final /* synthetic */ AddressAlertDialog b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = i2;
                    AddressAlertDialog addressAlertDialog = this.b;
                    switch (i3) {
                        case 0:
                            addressAlertDialog.dismiss();
                            addressAlertDialog.N.invoke();
                            break;
                        default:
                            addressAlertDialog.dismiss();
                            addressAlertDialog.O.invoke();
                            break;
                    }
                }
            });
        }
        n4 n4Var5 = this.P;
        if (n4Var5 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        n4Var5.y.setText(addressDialogData.f47625d);
        n4 n4Var6 = this.P;
        if (n4Var6 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        final int i3 = 1;
        n4Var6.y.setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.android.feature.address.alertDialog.a
            public final /* synthetic */ AddressAlertDialog b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                AddressAlertDialog addressAlertDialog = this.b;
                switch (i4) {
                    case 0:
                        addressAlertDialog.dismiss();
                        addressAlertDialog.N.invoke();
                        break;
                    default:
                        addressAlertDialog.dismiss();
                        addressAlertDialog.O.invoke();
                        break;
                }
            }
        });
        n4 n4Var7 = this.P;
        if (n4Var7 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        View view = n4Var7.f10142e;
        view.getClass();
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
}
