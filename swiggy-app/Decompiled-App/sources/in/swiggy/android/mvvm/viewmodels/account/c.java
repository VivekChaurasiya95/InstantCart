package in.swiggy.android.mvvm.viewmodels.account;

import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.e0;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.base.h {
    public final e0 v;
    public final ObservableField w = new ObservableField();

    public c(f fVar) {
        this.v = fVar;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        AppType appType = AppType.Toing;
        in.swiggy.android.mvvm.services.k kVar = this.f30505m;
        ObservableField observableField = this.w;
        if (appType == null) {
            observableField.f(kVar.f(in.swiggy.android.commonapp.g.v2_button_transparent_bg_special_positive_border_toing));
        } else {
            observableField.f(kVar.f(in.swiggy.android.commonapp.g.v2_button_transparent_bg_special_positive_border));
        }
    }
}
