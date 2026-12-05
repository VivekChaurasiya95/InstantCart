package in.swiggy.android.feature.userConsent.viewModel;

import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.feature.userConsent.ui.ConsentSnackBarUiState;
import in.swiggy.android.mvvm.services.k;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.userConsent.repository.a f50563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.differentialapps.b f50564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f50565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f50566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k f50567h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f50568i = LazyKt.lazy(new in.swiggy.android.feature.rating.sampling.ui.c(16));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f50569j = new ObservableBoolean(false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f50570k = LazyKt.lazy(new in.swiggy.android.feature.rating.sampling.ui.c(17));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q0 f50571l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e0 f50572m;
    public final q0 n;
    public final e0 o;

    public c(in.swiggy.android.tejas.feature.userConsent.repository.a aVar) {
        this.f50563d = aVar;
        q0 q0VarA = i.a(new in.swiggy.android.feature.userConsent.ui.c("", "", false, null, true));
        this.f50571l = q0VarA;
        this.f50572m = i.d(q0VarA);
        q0 q0VarA2 = i.a(null);
        this.n = q0VarA2;
        this.o = i.d(q0VarA2);
    }

    public final void R3() {
        q0 q0Var;
        Object value;
        do {
            q0Var = this.f50571l;
            value = q0Var.getValue();
        } while (!q0Var.j(value, in.swiggy.android.feature.userConsent.ui.c.a((in.swiggy.android.feature.userConsent.ui.c) value, false, null, false, 15)));
    }

    public final in.swiggy.android.analytics.interfaces.a S3() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f50565f;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final void T3() {
        X3();
        n.w(ViewModelKt.getViewModelScope(this), null, null, new UserPhoneConsentViewModel$getUserConsentDetails$1(this, null), 3);
    }

    public final void U3() {
        S3().d(S3().g("cx_phone_consent_Screen", "click_back_arrow", "-", "-"));
    }

    public final void V3(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = "-";
        }
        linkedHashMap.put("source", str);
        S3().a(S3().l("cx_phone_consent_Screen", "cx_phone_consent_Screen", "-", "-", linkedHashMap));
    }

    public final void W3(ConsentSnackBarUiState consentSnackBarUiState) {
        q0 q0Var;
        Object value;
        Object value2;
        consentSnackBarUiState.getClass();
        do {
            q0Var = this.n;
            value = q0Var.getValue();
        } while (!q0Var.j(value, ConsentSnackBarUiState.IDLE));
        do {
            value2 = q0Var.getValue();
        } while (!q0Var.j(value2, consentSnackBarUiState));
    }

    public final void X3() {
        q0 q0Var;
        Object value;
        this.f50569j.f(false);
        do {
            q0Var = this.f50571l;
            value = q0Var.getValue();
        } while (!q0Var.j(value, in.swiggy.android.feature.userConsent.ui.c.a((in.swiggy.android.feature.userConsent.ui.c) value, false, null, true, 15)));
    }

    public final void Y3(boolean z) {
        X3();
        n.w(ViewModelKt.getViewModelScope(this), null, null, new UserPhoneConsentViewModel$updateUserConsent$1(this, z, null), 3);
    }
}
