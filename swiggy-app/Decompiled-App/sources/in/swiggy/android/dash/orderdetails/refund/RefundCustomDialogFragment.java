package in.swiggy.android.dash.orderdetails.refund;

import android.app.Dialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.Html;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.exoplayer2.ui.b0;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.TraceMachine;
import in.swiggy.android.dash.databinding.o0;
import in.swiggy.android.dash.i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/dash/orderdetails/refund/RefundCustomDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "dash"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class RefundCustomDialogFragment extends DialogFragment implements TraceFieldInterface {
    public o0 N;
    public int O = -1;

    public static Unit u1(RefundCustomDialogFragment refundCustomDialogFragment) {
        Window window;
        Window window2;
        WindowManager windowManager;
        Display defaultDisplay;
        super.onStart();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        FragmentActivity activity = refundCustomDialogFragment.getActivity();
        if (activity != null && (windowManager = activity.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        Dialog dialog = refundCustomDialogFragment.getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setLayout((int) (((double) displayMetrics.widthPixels) * 0.77d), -2);
        }
        Dialog dialog2 = refundCustomDialogFragment.getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setBackgroundDrawableResource(in.swiggy.android.commonsui.ui.f.transparent);
        }
        return Unit.f87273a;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(null, "RefundCustomDialogFragment#onCreateView", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "RefundCustomDialogFragment#onCreateView", null);
        }
        layoutInflater.getClass();
        int i2 = o0.A;
        DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
        o0 o0Var = (o0) z.s(layoutInflater, i.refund_custom_dialog_layout, viewGroup, false, null);
        o0Var.getClass();
        o0Var.getClass();
        this.N = o0Var;
        Bundle arguments = getArguments();
        this.O = arguments != null ? arguments.getInt("mode") : -1;
        View view = v1().f10142e;
        view.getClass();
        TraceMachine.exitMethod();
        return view;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        try {
            u1(this);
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

    /* JADX WARN: Code duplicated, block: B:11:0x0041 A[PHI: r4
  0x0041: PHI (r4v13 java.lang.String) = (r4v5 java.lang.String), (r4v14 java.lang.String) binds: [B:22:0x006e, B:9:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        view.getClass();
        super.onViewCreated(view, bundle);
        v1().w.setOnClickListener(new b0(this, 13));
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(getActivity());
        Bundle arguments = getArguments();
        String string2 = arguments != null ? arguments.getString("rrn") : null;
        String strT = "";
        if (this.O == 1) {
            defaultSharedPreferences.getClass();
            string = defaultSharedPreferences.getString("android_rrn_dialog", "<span><b>Refund Reference Number (RRN)</b> is given to us by your bank, after confirming that they have received the refund amount from Swiggy. Your bank may take some time to credit this amount to your account. Please call your bank's call center, to understand why it is not showing in your account.<br> <br> If the bank is unable to find the RRN, please raise a 'chargeback dispute' against that transaction.</span>");
            if (string != null) {
                strT = string;
            }
        } else if (string2 == null || string2.length() == 0) {
            defaultSharedPreferences.getClass();
            string = defaultSharedPreferences.getString("android_refund_not_received_dialog_rrn_unavailable", "<span>Refunds usually take a few working days to reflect in your bank account, depending on the processing speed of your bank/wallet. If you don’t see the money in your account, please connect with your bank/wallet, over customer support. <br><br>If they cannot find your transaction, please raise a ‘chargeback dispute’ against that transaction.</span>");
            if (string != null) {
                strT = string;
            }
        } else {
            defaultSharedPreferences.getClass();
            String string3 = defaultSharedPreferences.getString("android_refund_not_received_dialog_rrn_available", "<span>Refunds usually take a few working days to reflect in your account, depending on the processing speed of your bank/wallet. If you don’t see the money in your account, please connect with your bank/wallet, over customer support and give them the <b>Refund Reference number (RRN):</b> <font color = '#e46d47'>{0}</font> <br><br>If they still can’t find the RRN please raise a ‘chargeback dispute’ against this transaction.</span>");
            strT = x.t(string3 != null ? string3 : "", "{0}", string2, false);
        }
        v1().x.setText(Html.fromHtml(strT, 63));
        if (this.O == 2) {
            v1().y.setBackgroundResource(in.swiggy.android.dash.g.rupee_icon);
        } else {
            v1().y.setBackgroundResource(in.swiggy.android.dash.g.rrn_info_drawable);
        }
    }

    public final o0 v1() {
        o0 o0Var = this.N;
        if (o0Var != null) {
            return o0Var;
        }
        Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
        throw null;
    }
}
