package com.google.android.gms.common;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import com.google.android.gms.common.internal.c0;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public class ErrorDialogFragment extends DialogFragment implements TraceFieldInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Dialog f20570a;
    public DialogInterface.OnCancelListener b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AlertDialog f20571c;

    public static ErrorDialogFragment a(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        ErrorDialogFragment errorDialogFragment = new ErrorDialogFragment();
        c0.j(dialog, "Cannot display null dialog");
        dialog.setOnCancelListener(null);
        dialog.setOnDismissListener(null);
        errorDialogFragment.f20570a = dialog;
        if (onCancelListener != null) {
            errorDialogFragment.b = onCancelListener;
        }
        return errorDialogFragment;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f20570a;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f20571c == null) {
            Activity activity = getActivity();
            c0.i(activity);
            this.f20571c = new AlertDialog.Builder(activity).create();
        }
        return this.f20571c;
    }
}
