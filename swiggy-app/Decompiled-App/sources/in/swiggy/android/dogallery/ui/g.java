package in.swiggy.android.dogallery.ui;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DineoutMenuFragment f47107a;

    public g(DineoutMenuFragment dineoutMenuFragment) {
        this.f47107a = dineoutMenuFragment;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        DineoutMenuFragment dineoutMenuFragment = this.f47107a;
        u1 u1Var = dineoutMenuFragment.A0;
        if (u1Var != null) {
            u1Var.e(null);
        }
        if (editable == null || StringsKt.T(editable)) {
            dineoutMenuFragment.A1(false, dineoutMenuFragment.p1);
            return;
        }
        dineoutMenuFragment.F1();
        LifecycleOwner viewLifecycleOwner = dineoutMenuFragment.getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        dineoutMenuFragment.A0 = n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new DineoutMenuFragment$setUpSearch$2$1(dineoutMenuFragment, null), 3);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }
}
