package in.swiggy.android.logincommon.viewmodels;

import androidx.databinding.ObservableField;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.mvvm.services.k;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f55596a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f55597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f55598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f55599e;

    public d(l lVar, TextColor textColor, k kVar, in.swiggy.android.commons.utils.a aVar, boolean z, Function1 function1, int i2) {
        boolean z2 = (i2 & 16) == 0;
        z = (i2 & 32) != 0 ? false : z;
        lVar.getClass();
        textColor.getClass();
        kVar.getClass();
        aVar.getClass();
        this.f55596a = lVar;
        this.b = z;
        this.f55597c = function1;
        this.f55598d = 91;
        ObservableField observableField = new ObservableField("");
        this.f55599e = observableField;
        if (!com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a())) {
            observableField.f(kVar.getString(in.swiggy.android.nux_kit.c.login_policy_consent_description_text));
        } else if (z2) {
            observableField.f(kVar.getString(in.swiggy.android.nux_kit.c.login_policy_consent_description_text_toing_shared_login));
        } else {
            observableField.f(kVar.getString(in.swiggy.android.nux_kit.c.login_policy_consent_description_text_toing));
        }
    }
}
