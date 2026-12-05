package in.swiggy.android.mvvm.adapters;

import android.view.View;
import androidx.databinding.ObservableField;
import in.swiggy.android.commonapp.databinding.c6;
import in.swiggy.android.feature.rating.viewmodel.i;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c6 f57520a;

    public a(c6 c6Var) {
        this.f57520a = c6Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        i iVar = (i) this.f57520a.f31317a.F;
        if (iVar != null) {
            ObservableField observableField = iVar.t;
            if (z) {
                observableField.f("Share additional details");
                return;
            }
            CharSequence charSequence = (CharSequence) iVar.y.b;
            if (charSequence == null || charSequence.length() == 0) {
                observableField.f(null);
            }
        }
    }
}
