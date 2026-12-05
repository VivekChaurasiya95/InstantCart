package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import android.util.Base64;
import androidx.appcompat.app.AppCompatActivity;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.tracing.Trace;
import in.juspay.hypersdk.core.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.List;
import javax.crypto.KeyGenerator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public class d extends AppCompatActivity implements TraceFieldInterface {
    public Trace _nr_trace;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f90663a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f90664c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private z f90667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private JSONObject f90668g;
    private String b = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f90666e = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f90665d = new f();

    public d(Context context) {
        this.f90664c = null;
        this.f90663a = context;
        this.f90664c = new g(context);
    }

    private void b(String str) throws Exception {
        String strA = this.f90667f.a(CLConstants.SERVER_RISK_PARAMS_VAULT_KEY);
        String strA2 = this.f90667f.a(CLConstants.CLIENT_RISK_RULES_VAULT_KEY);
        if (strA.equals("")) {
            this.f90667f.a(str, CLConstants.SERVER_RISK_PARAMS_VAULT_KEY);
            if (strA2.equals("")) {
                this.f90667f.a(CLConstants.LITE_DEFAULT_CLIENT_RISKRULES, CLConstants.CLIENT_RISK_RULES_VAULT_KEY);
            }
            i();
            return;
        }
        if (!a(strA).booleanValue()) {
            throw new Exception("Could not update State");
        }
        Date date = new Date(Long.parseLong(new JSONObject(new String(Base64.decode(new JSONObject(strA).getString(CLConstants.RISK_RULES_FIELD), 2), "UTF-8")).getString("timestamp")));
        this.f90668g = new JSONObject(new String(Base64.decode(new JSONObject(str).getString(CLConstants.RISK_RULES_FIELD), 2), "UTF-8"));
        if (!new Date(Long.parseLong(this.f90668g.getString("timestamp"))).after(date)) {
            throw new Exception("Could not update State");
        }
        this.f90667f.a(str, CLConstants.SERVER_RISK_PARAMS_VAULT_KEY);
        if (strA2.equals("")) {
            strA2 = CLConstants.LITE_DEFAULT_CLIENT_RISKRULES;
        }
        JSONObject jSONObject = new JSONObject(strA2);
        jSONObject.put(CLConstants.OFFLINE_TRANSACTION_COUNTER_FIELD, "0");
        jSONObject.put(CLConstants.CUMULATIVE_OFFLINE_TRANSACTION_AMOUNT_FIELD, "0");
        this.f90667f.a(JSONObjectInstrumentation.toString(jSONObject), CLConstants.CLIENT_RISK_RULES_VAULT_KEY);
        i();
    }

    private static boolean d() {
        return e() || f() || g();
    }

    private static boolean e() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    private static boolean f() {
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
        for (int i2 = 0; i2 < 10; i2++) {
            if (new File(strArr[i2]).exists()) {
                return true;
            }
        }
        return false;
    }

    private static boolean g() {
        Process processExec = null;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"/system/xbin/which", "su"});
            String line = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine();
            processExec.destroy();
            return line != null;
        } catch (Throwable unused) {
            if (processExec != null) {
                processExec.destroy();
            }
            return false;
        }
    }

    private static boolean h() {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(Constants.ALG_RSA, "AndroidKeyStore");
            keyPairGenerator.initialize(new KeyGenParameterSpec.Builder("demo_key", 1).build());
            PrivateKey privateKey = keyPairGenerator.generateKeyPair().getPrivate();
            return ((KeyInfo) KeyFactory.getInstance(privateKey.getAlgorithm(), "AndroidKeyStore").getKeySpec(privateKey, KeyInfo.class)).isInsideSecureHardware();
        } catch (Exception unused) {
            return false;
        }
    }

    private void i() {
        this.f90667f.a("", CLConstants.PENDING_TXN_VAULT_KEY);
    }

    public String a(String str, String str2) {
        String strA;
        String strA2 = "";
        String str3 = new SimpleDateFormat("dd/MM/yyyy").format((java.util.Date) new Date(System.currentTimeMillis()));
        try {
            this.b = b();
            strA = a();
        } catch (Exception unused) {
            q.a("Challenge", "Exception while generating token and k0 in getChallenge");
            strA = "";
        }
        try {
            f fVar = new f();
            boolean zEqualsIgnoreCase = str.equalsIgnoreCase(CLConstants.MODE_INITIAL);
            g gVar = this.f90664c;
            if (zEqualsIgnoreCase) {
                gVar.c();
                int size = this.f90664c.a().size();
                g gVar2 = this.f90664c;
                if (size > 0) {
                    gVar2.b(new y(strA, this.b, str3));
                } else {
                    gVar2.a(new y(strA, this.b, str3));
                }
                strA2 = fVar.a(this.b + CLConstants.SALT_DELIMETER + strA + CLConstants.SALT_DELIMETER + str2, in.org.npci.commonlibrary.i.a());
                q.b("K0 in Challenge", strA);
                q.b("token in Challenge", this.b);
            } else {
                String strB = gVar.a().get(0).b();
                String str4 = this.b + CLConstants.SALT_DELIMETER + strA + CLConstants.SALT_DELIMETER + str2;
                q.b("K0 in Challenge", strA);
                q.b("token in Challenge", this.b);
                byte[] bArrB = fVar.b();
                String strEncodeToString = Base64.encodeToString(bArrB, 2);
                strA2 = Base64.encodeToString(fVar.a(str4.getBytes(), fVar.c(strB), bArrB), 2) + CLConstants.SALT_DELIMETER + strEncodeToString;
                this.f90664c.c();
                this.f90664c.a(new y(strA, this.b, str3));
            }
        } catch (Exception unused2) {
            q.a("Challenge", "Exception while handling database calls in getChallenge");
        }
        return defpackage.w.k("2.3-v1.8|", strA2);
    }

    public String c(String str, String str2, String str3) {
        try {
            z zVarA = z.a(Base64.encodeToString(this.f90665d.a(defpackage.w.m(str2, str, str3)), 2), this.f90663a);
            this.f90667f = zVarA;
            String strA = zVarA.a(CLConstants.SERVER_RISK_PARAMS_VAULT_KEY);
            if (a(strA).booleanValue()) {
                String strOptString = new JSONObject(new String(Base64.decode(new JSONObject(strA).getString(CLConstants.RISK_RULES_FIELD), 2), "UTF-8")).optString(CLConstants.ACCOUNT_BALANCE_FIELD, "");
                String strA2 = this.f90667f.a(CLConstants.PENDING_TXN_VAULT_KEY);
                if (strA2.equals("")) {
                    return String.format(ComposeSessionReplayConstants.Formats.FLOAT_TWO_DECIMAL, Float.valueOf(Float.parseFloat(strOptString)));
                }
                JSONArray jSONArray = new JSONArray(strA2);
                float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    if (jSONArray.getJSONObject(i2).getString("isCredit").equals(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                        f2 += Float.parseFloat(jSONArray.getJSONObject(i2).getString("txnAmount"));
                    }
                }
                return String.format(ComposeSessionReplayConstants.Formats.FLOAT_TWO_DECIMAL, Float.valueOf(Float.parseFloat(strOptString) - f2));
            }
        } catch (Exception unused) {
        }
        return "";
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
    }

    public String b() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(CLConstants.AES_KEY_VAULT_KEY);
            keyGenerator.init(256);
            return this.f90665d.a(keyGenerator.generateKey().getEncoded());
        } catch (Exception unused) {
            q.a("Challenge", "Exception while generating Token");
            return null;
        }
    }

    public boolean b(String str, String str2, String str3) {
        String strEncodeToString = Base64.encodeToString(this.f90665d.a(defpackage.w.m(str2, str, str3)), 2);
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            keyStore.deleteEntry(strEncodeToString);
            z zVarA = z.a(strEncodeToString, this.f90663a);
            this.f90667f = zVarA;
            zVarA.a();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean b(String str, String str2, String str3, String str4) {
        try {
            z zVarA = z.a(Base64.encodeToString(this.f90665d.a(defpackage.w.m(str2, str, str3)), 2), this.f90663a);
            this.f90667f = zVarA;
            String strC = f.c(str4, zVarA.a(CLConstants.AES_KEY_VAULT_KEY));
            if (a(strC).booleanValue()) {
                b(strC);
                if (!this.f90668g.getString(CLConstants.LITE_ACCOUNT_STATUS).equals("DA")) {
                    return true;
                }
                b(str, str2, str3);
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    private boolean b(String str, String str2, String str3, String str4, String str5) {
        String localizedMessage;
        try {
            String strB = this.f90664c.b();
            q.b("Token in CL", strB);
            String strEncodeToString = Base64.encodeToString(this.f90665d.b(Base64.decode(str, 0), this.f90665d.c(strB), Base64.decode(str5, 2)), 0);
            String str6 = str2 + CLConstants.SALT_DELIMETER + str3 + CLConstants.SALT_DELIMETER + str4;
            q.b("CL Hmac Msg", str6);
            String strEncodeToString2 = Base64.encodeToString(this.f90665d.a(str6, str5), 0);
            q.b("CL Hash", strEncodeToString2);
            return strEncodeToString2.equalsIgnoreCase(strEncodeToString);
        } catch (NoSuchAlgorithmException e2) {
            localizedMessage = "" + e2.getLocalizedMessage();
            q.a("validateHMAC", localizedMessage);
            return false;
        } catch (Exception e3) {
            localizedMessage = e3.getLocalizedMessage();
            q.a("validateHMAC", localizedMessage);
            return false;
        }
    }

    public boolean c() {
        return (d() ^ true) & h();
    }

    public String a() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(CLConstants.AES_KEY_VAULT_KEY);
            keyGenerator.init(256);
            return this.f90665d.a(keyGenerator.generateKey().getEncoded());
        } catch (Exception unused) {
            q.a("Challenge", "Exception while generating K0");
            return null;
        }
    }

    private Boolean a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return this.f90665d.a(jSONObject.getString(CLConstants.RISK_RULES_FIELD), jSONObject.getString("signature"), in.org.npci.commonlibrary.e.a(new String(Base64.decode("c2lnbmVyLmNydA==", 2))).getPublicKey());
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    public String a(String str, String str2, String str3) {
        try {
            String strEncodeToString = Base64.encodeToString(this.f90665d.a(defpackage.w.m(str2, str, str3)), 2);
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (!keyStore.containsAlias(strEncodeToString)) {
                return "{\"status\":\"NO_BIND\"}";
            }
            z zVarA = z.a(strEncodeToString, this.f90663a);
            this.f90667f = zVarA;
            if (!zVarA.a(CLConstants.SERVER_RISK_PARAMS_VAULT_KEY).equals("")) {
                String strA = this.f90667f.a(CLConstants.PENDING_TXN_VAULT_KEY);
                String str4 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                if (!strA.equals("")) {
                    str4 = "true";
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", "BOUND");
                jSONObject.put("syncRequired", str4);
                return JSONObjectInstrumentation.toString(jSONObject);
            }
        } catch (Exception unused) {
        }
        return "{\"status\":\"NO_BIND\"}";
    }

    public boolean a(String str, String str2, String str3, String str4) {
        try {
            if (new in.org.npci.commonlibrary.a.b().a(str4)) {
                List<in.org.npci.commonlibrary.j> listB = new in.org.npci.commonlibrary.h(str4).b();
                z zVarA = z.a(Base64.encodeToString(this.f90665d.a(str2 + str + str3), 2), this.f90663a);
                this.f90667f = zVarA;
                String strA = zVarA.a(CLConstants.AES_KEY_VAULT_KEY);
                if (listB.size() != 0) {
                    for (int i2 = 0; i2 < listB.size(); i2++) {
                        in.org.npci.commonlibrary.j jVar = listB.get(i2);
                        if (jVar.a().equals(CLConstants.STATE_FIELD)) {
                            b(f.c(jVar.b(), strA));
                        } else if (jVar.a().equals(CLConstants.XML_DEVICE_CERTIFICATE_FIELD)) {
                            this.f90667f.a(f.c(jVar.b(), strA), CLConstants.DEVICE_CERTIFICATE_VAULT_KEY);
                        }
                    }
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public boolean a(String str, String str2, String str3, String str4, String str5) {
        q.b("hmac", str4);
        return b(str4, str, str2, str3, str5);
    }
}
