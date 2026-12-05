package in.swiggy.android.dodineoutwidgets.viewmodels;

import android.content.SharedPreferences;
import android.net.Uri;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.PaymentSuccessData;
import in.swiggy.dls.componentkit.basecrouton.models.t;
import in.swiggy.dls.componentkit.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f46791a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f46792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f46793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f46794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.a f46795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f46796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q0 f46797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0 f46798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f46799j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f46800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f46801l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f46802m;
    public String n;
    public final ObservableField o;
    public final ObservableField p;
    public final boolean q;

    public h(dagger.a aVar, dagger.a aVar2, dagger.a aVar3) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.f46791a = aVar;
        this.b = aVar2;
        this.f46792c = aVar3;
        q0 q0VarA = i.a(new in.swiggy.dls.componentkit.basecrouton.ui.a(false));
        this.f46797h = q0VarA;
        this.f46798i = q0VarA;
        this.f46799j = new ObservableBoolean(false);
        this.f46800k = new ObservableBoolean(false);
        this.f46801l = new ObservableField("");
        this.f46802m = "";
        this.o = new ObservableField("");
        this.p = new ObservableField();
        this.q = j.O(((IFeatureFlags) aVar3.get()).getValue("is_revamped_do_payment_success_crouton_enabled"), j.O("true", false));
    }

    public final void a() {
        boolean z = this.q;
        q0 q0Var = this.f46797h;
        ObservableField observableField = this.p;
        if (!z || !this.f46799j.b || !this.f46800k.b) {
            observableField.f(null);
            in.swiggy.dls.componentkit.basecrouton.ui.a aVar = new in.swiggy.dls.componentkit.basecrouton.ui.a(false);
            q0Var.getClass();
            q0Var.l(null, aVar);
            return;
        }
        dagger.a aVar2 = this.f46796g;
        if (aVar2 == null) {
            Intrinsics.l("croutonProvider");
            throw null;
        }
        in.swiggy.android.croutonFramework.a aVar3 = (in.swiggy.android.croutonFramework.a) aVar2.get();
        k kVar = this.f46794e;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        String string = kVar.getString(l.dls_ck_do_payment_success_message);
        String str = (String) this.o.b;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        int i2 = in.swiggy.dls.componentkit.f.dls_ck_small_green_tick;
        in.swiggy.dls.componentkit.basecrouton.models.i iVarA = aVar3.a(new in.swiggy.dls.componentkit.basecrouton.models.l(string, str2, Integer.valueOf(i2), Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_bg_dinersone_rx_placeholder), t.f80151c, new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(this, 3)));
        observableField.f(iVarA);
        if (iVarA != null) {
            q0Var.getClass();
            q0Var.l(null, in.swiggy.dls.componentkit.basecrouton.ui.b.f80207a);
        }
    }

    public final void b() {
        String str;
        dagger.a aVar = this.b;
        String string = ((SharedPreferences) this.f46791a.get()).getString("lastPaymentData", null);
        if (string != null) {
            try {
                PaymentSuccessData paymentSuccessData = (PaymentSuccessData) m.t().a(string, PaymentSuccessData.class);
                ((in.swiggy.android.analytics.interfaces.a) aVar.get()).d(((in.swiggy.android.analytics.interfaces.a) aVar.get()).t(this.f46802m, "payment-success-shortcut", "payment-success-shortcut-click", 9999));
                String webViewUrl = paymentSuccessData.getWebViewUrl();
                if (webViewUrl == null || webViewUrl.length() == 0) {
                    str = "swiggydiners://payment/" + paymentSuccessData.getOrderId();
                } else {
                    str = "swiggy://webviewV2?webview_url=" + Uri.encode(paymentSuccessData.getWebViewUrl()) + "&payment_plugin=true&cart_plugin=true";
                }
                dagger.a aVar2 = this.f46793d;
                if (aVar2 == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                Object obj = aVar2.get();
                obj.getClass();
                in.swiggy.android.listingkit.interfaces.k.v((in.swiggy.android.listingkit.interfaces.k) obj, "DEEPLINK", str, null, 4);
            } catch (Exception unused) {
            }
        }
    }
}
