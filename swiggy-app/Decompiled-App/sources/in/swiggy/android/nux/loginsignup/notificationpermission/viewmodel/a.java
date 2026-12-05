package in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel;

import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.differentialapps.b;
import in.swiggy.android.differentialapps.c;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.home.bookinghud.f;
import in.swiggy.android.nux.loginsignup.notificationpermission.model.DialogOptions;
import in.swiggy.android.nux.onboarding.ProgressAnimation$Progress;
import in.swiggy.android.nux.onboarding.i;
import in.swiggy.android.nux.onboarding.k;
import in.swiggy.android.nux.onboarding.x;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f60746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f60747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f60748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f60749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f60750h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData f60751i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MutableLiveData f60752j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData f60753k;

    public a(in.swiggy.android.commons.utils.a aVar, b bVar) {
        aVar.getClass();
        bVar.getClass();
        this.f60746d = new ObservableField();
        this.f60747e = new ObservableField(ThemeType.DEFAULT);
        this.f60748f = new ObservableField(Integer.valueOf(((c) bVar).a().f41490d));
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f60750h = mutableLiveData;
        this.f60751i = mutableLiveData;
        this.f60752j = new MutableLiveData(Boolean.FALSE);
        this.f60753k = new MutableLiveData(ProgressAnimation$Progress.FOUR);
    }

    public final MutableLiveData R3() {
        return this.f60751i;
    }

    public final MutableLiveData S3() {
        return this.f60753k;
    }

    public final in.swiggy.android.analytics.interfaces.a T3() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f60749g;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U3() {
        boolean zE = Intrinsics.e((Boolean) this.f60752j.getValue(), Boolean.TRUE);
        MutableLiveData mutableLiveData = this.f60750h;
        if (zE) {
            mutableLiveData.setValue(new l(new i()));
        } else {
            mutableLiveData.postValue(new l(k.f60881a));
            mutableLiveData.setValue(new l(x.f60997a));
        }
    }

    public final void V3() {
        in.swiggy.android.analytics.gtm.c cVarT = T3().t("pn-permission", "impression-allow-pn", "-", 9999);
        cVarT.getClass();
        in.swiggy.android.analytics.gtm.c cVarT2 = T3().t("pn-permission", "impression-dismiss-pn", "-", 9999);
        cVarT2.getClass();
        T3().h("pn-permission");
        T3().a(cVarT);
        T3().a(cVarT2);
    }

    public final void W3(DialogOptions dialogOptions) {
        dialogOptions.getClass();
        T3().d(T3().f(9999, "pn-permission", "click-allow-pn", "-", f.t(dialogOptions)));
    }

    public final void X3(boolean z) {
        this.f60752j.setValue(Boolean.valueOf(z));
    }
}
