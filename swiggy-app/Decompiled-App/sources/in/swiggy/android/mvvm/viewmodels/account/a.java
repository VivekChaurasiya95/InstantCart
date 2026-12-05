package in.swiggy.android.mvvm.viewmodels.account;

import androidx.databinding.ObservableField;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.base.g {
    public in.swiggy.android.fragmentservices.impl.f D;
    public ObservableField E;
    public ObservableField F;
    public ObservableField G;

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        boolean zE0 = com.bumptech.glide.d.e0(this.f30503k.getString("android_survey_text_header", ""));
        ObservableField observableField = this.E;
        if (zE0) {
            observableField.f(this.f30503k.getString("android_survey_text_header", ""));
        } else {
            observableField.f(f4().getString(in.swiggy.android.accounts.h.nps_header_text));
        }
        boolean zE1 = com.bumptech.glide.d.e0(this.f30503k.getString("android_survey_text_description", ""));
        ObservableField observableField2 = this.F;
        if (zE1) {
            observableField2.f(this.f30503k.getString("android_survey_text_description", ""));
        } else {
            observableField2.f(f4().getString(in.swiggy.android.accounts.h.nps_body_text));
        }
        boolean zE2 = com.bumptech.glide.d.e0(this.f30503k.getString("android_cta_text", ""));
        ObservableField observableField3 = this.G;
        if (zE2) {
            observableField3.f(this.f30503k.getString("android_cta_text", ""));
        } else {
            observableField3.f(f4().getString(in.swiggy.android.accounts.h.nps_button_text));
        }
        this.n.a(this.n.t(CLConstants.LABEL_ACCOUNT, "impression-nps-hud", "-", 9999));
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
    }
}
