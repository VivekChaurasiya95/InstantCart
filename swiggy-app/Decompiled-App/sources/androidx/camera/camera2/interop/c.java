package androidx.camera.camera2.interop;

import android.app.Activity;
import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.app.h1;
import androidx.core.app.t;
import androidx.core.app.z;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.material.snackbar.g;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.nimbusds.jose.JOSEException;
import com.payu.threedsbase.constants.APIConstants;
import com.wibmo.threeds2.sdk.cfg.ConfigParameters;
import com.wibmo.threeds2.sdk.cfg.UiCustomization;
import com.wibmo.threeds2.sdk.error.InvalidInputException;
import com.wibmo.threeds2.sdk.error.SDKAlreadyInitializedException;
import com.wibmo.threeds2.sdk.error.SDKRuntimeException;
import com.wibmo.threeds2.sdk.h;
import com.wibmo.threeds2.sdk.impl.e;
import com.wibmo.threeds2.sdk.pojo.DeviceInfo;
import com.wibmo.threeds2.sdk.ui.s;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import java.text.ParseException;
import java.util.ArrayList;
import org.jose4j.lang.JoseException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1283a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f1288g;

    public c(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle) {
        this.f1283a = true;
        this.b = true;
        this.f1284c = iconCompat;
        this.f1285d = z.d(charSequence);
        this.f1286e = pendingIntent;
        this.f1287f = bundle;
        this.f1288g = null;
        this.f1283a = true;
        this.b = true;
    }

    public t a() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<h1> arrayList3 = (ArrayList) this.f1288g;
        if (arrayList3 != null) {
            for (h1 h1Var : arrayList3) {
                h1Var.getClass();
                arrayList2.add(h1Var);
            }
        }
        if (!arrayList.isEmpty()) {
        }
        return new t((IconCompat) this.f1284c, (CharSequence) this.f1285d, (PendingIntent) this.f1286e, (Bundle) this.f1287f, arrayList2.isEmpty() ? null : (h1[]) arrayList2.toArray(new h1[arrayList2.size()]), this.f1283a, this.b);
    }

    public e b(String str, String str2) {
        if (!this.b) {
            throw new InvalidInputException(((Activity) this.f1284c).getResources().getString(h.sdk_license_key_invalid));
        }
        if (str2 != null && !str2.isEmpty()) {
            in.swiggy.android.widgetlist.menufooter.di.a.f79550a = str2;
        }
        try {
            Activity activity = (Activity) this.f1284c;
            e eVar = new e();
            eVar.f27237l = 0;
            eVar.f27238m = 0;
            eVar.x = Boolean.FALSE;
            eVar.y = 0;
            eVar.f27228c = activity;
            eVar.f27227a = this;
            eVar.b = str;
            ConfigParameters configParameters = (ConfigParameters) this.f1287f;
            eVar.n = configParameters;
            eVar.r = (String) configParameters.f27186a.get(str);
            eVar.o = (UiCustomization) this.f1288g;
            return eVar;
        } catch (Exception e2) {
            LogInstrumentation.e("WibmoThreeDS2ServiceImp", "Error: " + e2, e2);
            throw new SDKRuntimeException(e2.getMessage(), e2.getCause());
        }
    }

    public void c(Activity activity, ConfigParameters configParameters, UiCustomization uiCustomization) {
        boolean z;
        ArrayList arrayList;
        com.google.net.cronet.okhttptransport.b.e(activity, configParameters.f27187c, " before checkLicence", "ANDROID35CHECK", "info", "low");
        if (this.f1283a) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            this.b = com.wibmo.threeds2.sdk.util.crypto.a.g(activity, configParameters.b, configParameters.f27187c);
        } catch (JOSEException e2) {
            e = e2;
            com.google.net.cronet.okhttptransport.b.e(activity, configParameters.f27187c, "initialize InvalidKeySpecException", "error_integrity_check_" + com.wibmo.threeds2.sdk.ui.t.e(e), "error", "high");
            e.toString();
        } catch (ExceptionInInitializerError e3) {
            com.google.net.cronet.okhttptransport.b.e(activity, configParameters.f27187c, "initialize ExceptionInInitializerError", "error_integrity_check_" + com.wibmo.threeds2.sdk.ui.t.e(e3), "error", "high");
            e3.toString();
        } catch (InvalidKeyException e4) {
            e = e4;
            com.google.net.cronet.okhttptransport.b.e(activity, configParameters.f27187c, "initialize InvalidKeySpecException", "error_integrity_check_" + com.wibmo.threeds2.sdk.ui.t.e(e), "error", "high");
            e.toString();
        } catch (NoSuchAlgorithmException e5) {
            com.google.net.cronet.okhttptransport.b.e(activity, configParameters.f27187c, "initialize NoSuchAlgorithmException", "error_integrity_check_" + com.wibmo.threeds2.sdk.ui.t.e(e5), "error", "high");
            e5.toString();
        } catch (NoSuchProviderException e6) {
            e = e6;
            com.google.net.cronet.okhttptransport.b.e(activity, configParameters.f27187c, "initialize InvalidKeySpecException", "error_integrity_check_" + com.wibmo.threeds2.sdk.ui.t.e(e), "error", "high");
            e.toString();
        } catch (SignatureException e7) {
            e = e7;
            com.google.net.cronet.okhttptransport.b.e(activity, configParameters.f27187c, "initialize InvalidKeySpecException", "error_integrity_check_" + com.wibmo.threeds2.sdk.ui.t.e(e), "error", "high");
            e.toString();
        } catch (CertificateException e8) {
            e = e8;
            com.google.net.cronet.okhttptransport.b.e(activity, configParameters.f27187c, "initialize InvalidKeySpecException", "error_integrity_check_" + com.wibmo.threeds2.sdk.ui.t.e(e), "error", "high");
            e.toString();
        } catch (InvalidKeySpecException e9) {
            e = e9;
            com.google.net.cronet.okhttptransport.b.e(activity, configParameters.f27187c, "initialize InvalidKeySpecException", "error_integrity_check_" + com.wibmo.threeds2.sdk.ui.t.e(e), "error", "high");
            e.toString();
        } catch (ParseException e10) {
            e = e10;
            com.google.net.cronet.okhttptransport.b.e(activity, configParameters.f27187c, "initialize InvalidKeySpecException", "error_integrity_check_" + com.wibmo.threeds2.sdk.ui.t.e(e), "error", "high");
            e.toString();
        } catch (JoseException e11) {
            e = e11;
            com.google.net.cronet.okhttptransport.b.e(activity, configParameters.f27187c, "initialize InvalidKeySpecException", "error_integrity_check_" + com.wibmo.threeds2.sdk.ui.t.e(e), "error", "high");
            e.toString();
        } catch (JSONException e12) {
            e = e12;
            com.google.net.cronet.okhttptransport.b.e(activity, configParameters.f27187c, "initialize InvalidKeySpecException", "error_integrity_check_" + com.wibmo.threeds2.sdk.ui.t.e(e), "error", "high");
            e.toString();
        } catch (Exception e13) {
            com.google.net.cronet.okhttptransport.b.e(activity, configParameters.f27187c, "initialize Exception", "error_integrity_check_" + com.wibmo.threeds2.sdk.ui.t.e(e13), "error", "high");
            e13.toString();
        }
        com.google.net.cronet.okhttptransport.b.e(activity, configParameters.f27187c, " after checkLicence", "ANDROID35CHECK", "info", "low");
        if (!this.b) {
            throw new InvalidInputException(activity.getResources().getString(h.sdk_license_key_invalid));
        }
        this.f1284c = activity;
        this.f1287f = configParameters;
        this.f1288g = uiCustomization;
        com.google.net.cronet.okhttptransport.b.f(activity, configParameters.f27187c, APIConstants.INITIAILIZE, "sdk_initialize_" + activity.getResources().getString(h.kibana_sdk_initialization_started), "info", "medium", com.google.net.cronet.okhttptransport.b.d(jCurrentTimeMillis));
        if (this.f1283a) {
            throw new SDKAlreadyInitializedException();
        }
        if (configParameters.f27192h) {
            if (configParameters.f27193i == null) {
                throw new InvalidInputException("Merchant Name was null");
            }
            if (configParameters.f27194j == null) {
                throw new InvalidInputException("Transaction Amount was null");
            }
        }
        try {
            Thread thread = new Thread(new g(this, 3));
            thread.setDaemon(true);
            thread.start();
            in.swiggy.android.widgetlist.menufooter.di.a.f79551c = configParameters;
            s sVar = new s();
            sVar.setName("UIUtil - Looper");
            sVar.setDaemon(true);
            sVar.start();
            this.f1285d = androidx.camera.core.c.f((Activity) this.f1284c);
            this.f1286e = androidx.compose.foundation.text.contextmenu.internal.z.j((Activity) this.f1284c);
            z = false;
            try {
                com.google.net.cronet.okhttptransport.b.f(activity, configParameters.f27187c, APIConstants.INITIAILIZE, "device_details_info_" + activity.getResources().getString(h.kibana_device_details_captured), "info", "medium", com.google.net.cronet.okhttptransport.b.d(jCurrentTimeMillis));
                if (((DeviceInfo) this.f1286e) != null && (arrayList = (ArrayList) this.f1285d) != null && !arrayList.isEmpty()) {
                    LogInstrumentation.w("WibmoThreeDS2ServiceImp", "We have Warnings: " + ((ArrayList) this.f1285d));
                    ArrayList arrayList2 = new ArrayList(((ArrayList) this.f1285d).size());
                    for (int i2 = 0; i2 < ((ArrayList) this.f1285d).size(); i2++) {
                        arrayList2.add(((com.wibmo.threeds2.sdk.cfg.b) ((ArrayList) this.f1285d).get(i2)).f27215a);
                    }
                    ((DeviceInfo) this.f1286e).setSW(arrayList2);
                }
                com.wibmo.threeds2.sdk.util.b.a((Activity) this.f1284c);
                com.google.net.cronet.okhttptransport.b.f(activity, configParameters.f27187c, APIConstants.INITIAILIZE, "sdk_initialize_" + activity.getResources().getString(h.kibana_sdk_initialized), "info", "medium", com.google.net.cronet.okhttptransport.b.d(jCurrentTimeMillis));
                this.f1283a = true;
            } catch (Exception e14) {
                e = e14;
                LogInstrumentation.e("WibmoThreeDS2ServiceImp", "Error: " + e, e);
                this.f1283a = z;
                throw new SDKRuntimeException(e.getMessage(), e.getCause());
            }
        } catch (Exception e15) {
            e = e15;
            z = false;
        }
    }

    public c(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
        this(iconCompat, charSequence, pendingIntent, new Bundle());
    }
}
