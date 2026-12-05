package in.swiggy.android.swiggylynx.plugin.payment.upiplugin;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.appevents.j;
import com.payu.otpparser.Constants;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.swiggylynx.plugin.payment.upiplugin.upitransaction.UpiTransactionResponsePayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements b {

    @NotNull
    public static final c Companion = new c();
    public final in.swiggy.android.swiggylynx.ui.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f65629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f65630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f65631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f65632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d0 f65633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SwiggyLynxWebView f65634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f65635i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f65636j;

    public d(in.swiggy.android.swiggylynx.ui.c cVar, SharedPreferences sharedPreferences, in.swiggy.android.analytics.newrelic.b bVar, boolean z, in.swiggy.android.base.services.uicomponent.a aVar, in.swiggy.android.repositories.interfaces.b bVar2, LifecycleCoroutineScope lifecycleCoroutineScope) {
        sharedPreferences.getClass();
        bVar.getClass();
        lifecycleCoroutineScope.getClass();
        this.b = cVar;
        this.f65629c = sharedPreferences;
        this.f65630d = bVar;
        this.f65631e = z;
        this.f65632f = aVar;
        this.f65633g = lifecycleCoroutineScope;
    }

    public final boolean D(String str) {
        String string = this.f65629c.getString("is_app_upi_ready", "true");
        if (string == null) {
            string = "";
        }
        boolean z = false;
        if (!j.O(string, false)) {
            return true;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("upi://pay"));
            Context contextP0 = this.b.P0();
            PackageManager packageManager = contextP0 != null ? contextP0.getPackageManager() : null;
            List<ResolveInfo> listQueryIntentActivities = packageManager != null ? packageManager.queryIntentActivities(intent, 0) : null;
            if (listQueryIntentActivities != null) {
                Iterator<T> it = listQueryIntentActivities.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.e(((ResolveInfo) it.next()).activityInfo.packageName, str)) {
                        z = true;
                    }
                }
            }
            return z;
        } catch (PackageManager.NameNotFoundException e2) {
            HashMap map = new HashMap();
            String message = e2.getMessage();
            if (message == null) {
                message = "";
            }
            map.put("excp_error_message", message);
            if (str == null) {
                str = "";
            }
            map.put(Constants.PACKAGE_NAME, str);
            map.put("payment_platform", "web");
            this.f65630d.h("upi_app_name_not_found_exception", map);
            return z;
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        b.Companion.getClass();
        return a0.e(a.b, a.f65624c, a.f65625d);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00fa  */
    @Override // com.swiggy.lynx.plugin.a
    public final void onActivityResult(int i2, int i3, Intent intent) {
        Collection collectionW0;
        Collection collectionW1;
        Bundle extras;
        if (i2 == 877) {
            String str = this.f65635i;
            SwiggyLynxWebView swiggyLynxWebView = this.f65634h;
            SharedPreferences sharedPreferences = this.f65629c;
            String str2 = null;
            if (i3 != -1) {
                String str3 = this.f65636j;
                this.f65635i = null;
                this.f65634h = null;
                this.f65636j = null;
                if (str == null || swiggyLynxWebView == null || str3 == null) {
                    return;
                }
                UpiTransactionResponsePayload upiTransactionResponsePayload = new UpiTransactionResponsePayload(APIConstants.FAILURE, str);
                if ("true".equals(sharedPreferences.getString("enable_upi_intent_cancellation_improvement", "true"))) {
                    swiggyLynxWebView.a(str3, 1, null, upiTransactionResponsePayload, UpiTransactionResponsePayload.INSTANCE.serializer());
                    return;
                } else {
                    swiggyLynxWebView.b(str3, 1, null, upiTransactionResponsePayload, UpiTransactionResponsePayload.INSTANCE.serializer());
                    return;
                }
            }
            String str4 = this.f65636j;
            this.f65635i = null;
            this.f65634h = null;
            this.f65636j = null;
            boolean zEquals = "true".equals(sharedPreferences.getString("enable_upi_intent_cancellation_improvement", "true"));
            if (zEquals) {
                String string = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.getString("Status");
                if (string == null || StringsKt.T(string)) {
                    String strF = p.f(intent != null ? intent.getStringExtra("response") : null);
                    if (strF != null) {
                        try {
                            List listI = new Regex("&").i(strF);
                            if (listI.isEmpty()) {
                                collectionW0 = EmptyList.f87280a;
                                break;
                            }
                            ListIterator listIterator = listI.listIterator(listI.size());
                            while (true) {
                                if (listIterator.hasPrevious()) {
                                    if (((String) listIterator.previous()).length() != 0) {
                                        collectionW0 = CollectionsKt.w0(listI, listIterator.nextIndex() + 1);
                                        break;
                                    }
                                } else {
                                    collectionW0 = EmptyList.f87280a;
                                    break;
                                }
                            }
                            for (String str5 : (String[]) collectionW0.toArray(new String[0])) {
                                List listI2 = new Regex("=").i(str5);
                                if (listI2.isEmpty()) {
                                    collectionW1 = EmptyList.f87280a;
                                    break;
                                }
                                ListIterator listIterator2 = listI2.listIterator(listI2.size());
                                while (true) {
                                    if (listIterator2.hasPrevious()) {
                                        if (((String) listIterator2.previous()).length() != 0) {
                                            collectionW1 = CollectionsKt.w0(listI2, listIterator2.nextIndex() + 1);
                                            break;
                                        }
                                    } else {
                                        collectionW1 = EmptyList.f87280a;
                                        break;
                                    }
                                }
                                String[] strArr = (String[]) collectionW1.toArray(new String[0]);
                                if (strArr.length >= 2 && x.q(strArr[0], "Status", true)) {
                                    str2 = strArr[1];
                                    break;
                                }
                            }
                        } catch (Exception e2) {
                            w.l("UpiPlugin", e2);
                        }
                    } else {
                        str2 = string;
                    }
                } else {
                    str2 = string;
                }
            }
            if (!zEquals || str2 == null || StringsKt.T(str2) || !str2.equalsIgnoreCase(APIConstants.FAILURE) || str == null || swiggyLynxWebView == null || str4 == null) {
                if (str == null || swiggyLynxWebView == null || str4 == null) {
                    return;
                }
                swiggyLynxWebView.b(str4, 0, null, new UpiTransactionResponsePayload("SUCCESS", str), UpiTransactionResponsePayload.INSTANCE.serializer());
            } else {
                swiggyLynxWebView.a(str4, 1, null, new UpiTransactionResponsePayload(APIConstants.FAILURE, str), UpiTransactionResponsePayload.INSTANCE.serializer());
            }
        }
    }
}
