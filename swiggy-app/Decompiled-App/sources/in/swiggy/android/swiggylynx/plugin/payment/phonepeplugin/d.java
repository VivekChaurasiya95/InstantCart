package in.swiggy.android.swiggylynx.plugin.payment.phonepeplugin;

import android.content.Intent;
import android.os.Bundle;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.lynx.webinterface.f;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.swiggylynx.plugin.payment.phonepeplugin.payusingphonepe.PhonePeMakePaymentResponsePayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.a0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements b {

    @NotNull
    public static final c Companion = new c();
    public final in.swiggy.android.swiggylynx.ui.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f65595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f65596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f65597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SwiggyLynxWebView f65598f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f65599g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f65600h;

    public d(in.swiggy.android.swiggylynx.ui.c cVar, in.swiggy.android.analytics.newrelic.b bVar, boolean z, in.swiggy.android.base.services.uicomponent.a aVar) {
        bVar.getClass();
        this.b = cVar;
        this.f65595c = bVar;
        this.f65596d = z;
        this.f65597e = aVar;
        this.f65599g = "";
        this.f65600h = "";
    }

    public final void D(Exception exc) {
        w.e("PhonePePlugin", exc.getMessage());
        HashMap map = new HashMap();
        String message = exc.getMessage();
        if (message == null) {
            message = "";
        }
        map.put("error_message", message);
        map.put("payment_platform", "web");
        this.f65595c.h("phone_pe_init_error", map);
        w.l("PhonePePlugin", exc);
        SwiggyLynxWebView swiggyLynxWebView = this.f65598f;
        if (swiggyLynxWebView != null) {
            swiggyLynxWebView.b(this.f65600h, 1002, null, new PhonePeMakePaymentResponsePayload(APIConstants.FAILURE, this.f65599g), PhonePeMakePaymentResponsePayload.INSTANCE.serializer());
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        b.Companion.getClass();
        return a0.e(a.b, a.f65594c);
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.d, com.swiggy.lynx.plugin.a
    public final void onActivityResult(int i2, int i3, Intent intent) {
        Bundle extras;
        Bundle extras2;
        if (i2 == 977) {
            if (i3 != -1) {
                String string = null;
                String string2 = (intent == null || (extras2 = intent.getExtras()) == null) ? null : extras2.getString("key_txn_result");
                if (intent != null && (extras = intent.getExtras()) != null) {
                    string = extras.getString("response");
                }
                if (string2 == null) {
                    string2 = string;
                }
                HashMap map = new HashMap();
                if (string2 == null) {
                    string2 = "";
                }
                map.put("error_message", string2);
                map.put("result_code", Integer.valueOf(i3));
                map.put("payment_platform", "web");
                this.f65595c.h("phone_pe_init_error", map);
            }
            SwiggyLynxWebView swiggyLynxWebView = this.f65598f;
            if (swiggyLynxWebView != null) {
                f.b(swiggyLynxWebView, this.f65600h, null, new PhonePeMakePaymentResponsePayload("SUCCESS", this.f65599g), PhonePeMakePaymentResponsePayload.INSTANCE.serializer(), 2);
            }
        }
    }
}
