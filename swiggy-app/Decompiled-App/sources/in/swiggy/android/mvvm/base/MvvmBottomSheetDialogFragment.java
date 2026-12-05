package in.swiggy.android.mvvm.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import com.google.android.play.core.appupdate.b;
import com.google.gson.internal.c;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.mvvm.view.bottomsheet.CustomBottomSheetDialogFragment;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MvvmBottomSheetDialogFragment extends CustomBottomSheetDialogFragment implements m {
    public z W;

    @Override // in.swiggy.android.mvvm.services.m
    public final void I0() {
        View currentFocus = getActivity().getCurrentFocus();
        if (currentFocus != null) {
            ((InputMethodManager) getF30397e().getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final FragmentManager getSupportFragmentManager() {
        return getActivity().getSupportFragmentManager();
    }

    @Override // in.swiggy.android.mvvm.services.m
    public final View i0() {
        return this.W.f10142e;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        z zVarD = h.d(layoutInflater, y1(), viewGroup, false, null);
        this.W = zVarD;
        c cVar = b.f22621d;
        a aVarX1 = x1();
        cVar.getClass();
        zVarD.getClass();
        zVarD.N(225, aVarX1);
        return this.W.f10142e;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        z zVar = this.W;
        if (zVar != null && b.f22621d != null) {
            zVar.N(225, null);
        }
        this.W = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(FragmentManager fragmentManager, String str) {
        try {
            q1 q1VarBeginTransaction = fragmentManager.beginTransaction();
            q1VarBeginTransaction.g(0, this, str, 1);
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        } catch (IllegalStateException unused) {
        }
    }

    public abstract a x1();

    public abstract int y1();
}
