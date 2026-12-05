package in.swiggy.android.swiggylynx.plugin.contactsplugin;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dependencyconfig.g;
import in.swiggy.android.swiggylynx.model.address.contacts.ContactData;
import in.swiggy.android.swiggylynx.model.address.contacts.GetContactsListRequestPayload;
import in.swiggy.android.swiggylynx.model.address.contacts.GetContactsListResponsePayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements f {

    @NotNull
    public static final a Companion = new a();
    public final AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f65140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.permission.d f65141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f65142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f65143f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f65144g;

    public d(AppCompatActivity appCompatActivity, g gVar, in.swiggy.android.permission.d dVar, in.swiggy.android.analytics.interfaces.a aVar) {
        this.b = appCompatActivity;
        this.f65140c = gVar;
        this.f65141d = dVar;
        this.f65142e = aVar;
    }

    public static final void D(d dVar, GetContactsListRequestPayload getContactsListRequestPayload, boolean z) {
        dVar.getClass();
        Pair pairG = G(getContactsListRequestPayload);
        String str = (String) pairG.f87263a;
        String str2 = (String) pairG.b;
        in.swiggy.android.analytics.interfaces.a aVar = dVar.f65142e;
        aVar.d(aVar.q(str, "contact-permission-popup", z ? "allow" : "deny", "-", str2));
    }

    public static final void E(d dVar, GetContactsListRequestPayload getContactsListRequestPayload, boolean z) {
        dVar.getClass();
        Pair pairG = G(getContactsListRequestPayload);
        String str = (String) pairG.f87263a;
        String str2 = (String) pairG.b;
        in.swiggy.android.analytics.interfaces.a aVar = dVar.f65142e;
        aVar.d(aVar.q(str, "contact-permission-popup", z ? "cancel" : "open_settings", "-", str2));
    }

    public static Pair G(GetContactsListRequestPayload getContactsListRequestPayload) {
        String str = getContactsListRequestPayload.f64873g;
        if (str == null || StringsKt.T(str)) {
            return new Pair("DO-PaymentSuccess", "{}");
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("screenName", "DO-PaymentSuccess");
            strOptString.getClass();
            if (StringsKt.T(strOptString)) {
                strOptString = null;
            }
            if (strOptString == null) {
                strOptString = "DO-PaymentSuccess";
            }
            jSONObject.remove("screenName");
            return new Pair(strOptString, JSONObjectInstrumentation.toString(jSONObject));
        } catch (Exception unused) {
            return new Pair("DO-PaymentSuccess", str);
        }
    }

    public final void F(String str, List list) {
        b bVar = (b) this.f65143f.remove(str);
        if (bVar != null) {
            SwiggyLynxWebView swiggyLynxWebView = bVar.f65136a;
            if (Intrinsics.e(this.f65144g, str)) {
                this.f65144g = null;
            }
            com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str, null, new GetContactsListResponsePayload(list), GetContactsListResponsePayload.INSTANCE.serializer(), 6);
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        f.Companion.getClass();
        return a0.e(e.b);
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.d, com.swiggy.lynx.plugin.a
    public final void onActivityResult(int i2, int i3, Intent intent) {
        String str;
        List list;
        if (i2 == 160 && (str = this.f65144g) != null) {
            Object objB = null;
            this.f65144g = null;
            if (i3 != -1 || intent == null) {
                b bVar = (b) this.f65143f.get(str);
                if (bVar == null || (list = bVar.b) == null) {
                    list = EmptyList.f87280a;
                }
            } else {
                r rVar = t.f32023a;
                Bundle extras = intent.getExtras();
                String string = extras != null ? extras.getString("split_bill_selected_result") : null;
                if (string != null && !StringsKt.T(string)) {
                    try {
                        r rVar2 = t.f32023a;
                        rVar2.getClass();
                        objB = rVar2.b(string, new kotlinx.serialization.internal.e(ContactData.INSTANCE.serializer(), 0));
                    } catch (Throwable th) {
                        w.l(t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                    }
                }
                list = (List) objB;
                if (list == null) {
                    list = EmptyList.f87280a;
                }
            }
            F(str, list);
        }
    }
}
