package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public class BottomSheetDialogFragment extends AppCompatDialogFragment implements TraceFieldInterface {
    public boolean N;

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (v1(false)) {
            return;
        }
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        if (v1(true)) {
            return;
        }
        super.dismissAllowingStateLoss();
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return new g(getContext(), getTheme());
    }

    public final void u1() {
        if (this.N) {
            super.dismissAllowingStateLoss();
        } else {
            super.dismiss();
        }
    }

    public final boolean v1(boolean z) {
        Dialog dialog = getDialog();
        if (!(dialog instanceof g)) {
            return false;
        }
        g gVar = (g) dialog;
        BottomSheetBehavior bottomSheetBehaviorH = gVar.h();
        if (!bottomSheetBehaviorH.C() || !gVar.i()) {
            return false;
        }
        this.N = z;
        int i2 = 1;
        if (bottomSheetBehaviorH.B() == 5) {
            u1();
        } else {
            if (getDialog() instanceof g) {
                ((g) getDialog()).j();
            }
            bottomSheetBehaviorH.s(new e(this, i2));
            bottomSheetBehaviorH.L(5);
        }
        return true;
    }
}
