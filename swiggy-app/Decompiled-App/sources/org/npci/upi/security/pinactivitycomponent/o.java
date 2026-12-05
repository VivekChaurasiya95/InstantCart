package org.npci.upi.security.pinactivitycomponent;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.security.keystore.UserNotAuthenticatedException;
import android.util.Base64;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.org.npci.commonlibrary.Message;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public class o {
    private JSONObject b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f90703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Activity f90704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f90705e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private JSONArray f90707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f90708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private JSONObject f90709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f90710j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private JSONObject f90711k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private JSONObject f90712l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f90713m;
    private z p;
    private String r;
    private KeyguardManager s;
    private String t;
    private Boolean n = Boolean.FALSE;
    private String o = "SHA512withRSA/PSS";
    private String q = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    HashMap<String, String> f90702a = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f90706f = new f();

    public o(Context context, JSONObject jSONObject, JSONArray jSONArray, JSONObject jSONObject2) {
        this.f90703c = context;
        this.b = jSONObject;
        this.f90707g = jSONArray;
        this.f90709i = jSONObject2;
        this.f90704d = (Activity) context;
    }

    private void b(String str) throws JSONException {
        JSONArray jSONArray;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(CLConstants.SALT_FIELD_TXN_ID, (String) this.b.getJSONArray(CLConstants.SALT_FIELD_TXN_ID).get(0));
        jSONObject.put("txnAmount", this.b.getString("txnAmount"));
        jSONObject.put("isCredit", str);
        try {
            jSONArray = new JSONArray(this.p.a(CLConstants.PENDING_TXN_VAULT_KEY));
        } catch (Exception unused) {
            jSONArray = new JSONArray();
        }
        jSONArray.put(jSONObject);
        this.p.a(JSONArrayInstrumentation.toString(jSONArray), CLConstants.PENDING_TXN_VAULT_KEY);
    }

    private static X509Certificate c(String str) throws Throwable {
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(str.getBytes());
            try {
                X509Certificate x509Certificate = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream2);
                byteArrayInputStream2.close();
                return x509Certificate;
            } catch (Throwable th) {
                th = th;
                byteArrayInputStream = byteArrayInputStream2;
                if (byteArrayInputStream != null) {
                    byteArrayInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private String f() throws JSONException {
        String strA = this.p.a(CLConstants.AES_KEY_VAULT_KEY);
        JSONObject jSONObject = this.f90712l;
        JSONObject jSONObject2 = new JSONObject(jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
        JSONObject jSONObject3 = this.f90711k;
        jSONObject2.put(CLConstants.CLIENT_RISK_RULES, Base64.encodeToString((jSONObject3 == null ? jSONObject3.toString() : JSONObjectInstrumentation.toString(jSONObject3)).getBytes("UTF-8"), 2));
        return this.f90706f.b(JSONObjectInstrumentation.toString(jSONObject2), strA);
    }

    private String g() throws JSONException {
        JSONObject jSONObject = this.f90712l;
        String strP = defpackage.w.p(new StringBuilder(), this.r, CLConstants.SALT_DELIMETER, Base64.encodeToString((jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject)).getBytes("UTF-8"), 2));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("signature", a(strP, this.t, CLConstants.FIELD_LITE_PAY_FLOW.intValue()));
        jSONObject2.put(CLConstants.DYNAMIC_DATA_FIELD, strP);
        jSONObject2.put(CLConstants.DEVICE_CERTIFICATE_FIELD, this.f90710j);
        return Base64.encodeToString(JSONObjectInstrumentation.toString(jSONObject2).getBytes("UTF8"), 2);
    }

    private void h() throws Exception {
        if (!this.f90703c.getPackageName().equals(this.b.optString("appId"))) {
            throw new Exception();
        }
    }

    private boolean i() {
        try {
            String strA = this.p.a(CLConstants.DEVICE_CERTIFICATE_VAULT_KEY);
            this.f90710j = strA;
            c(strA).checkValidity();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean j() throws JSONException {
        if (a(this.f90712l).booleanValue()) {
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(this.f90712l.getString(CLConstants.RISK_RULES_FIELD), 2), "UTF-8"));
            this.f90713m = Float.parseFloat(this.b.getString("txnAmount"));
            float f2 = Float.parseFloat(jSONObject.getString(CLConstants.LITE_TRANSACTION_LIMIT_FIELD));
            float f3 = Float.parseFloat(jSONObject.getString(CLConstants.ACCOUNT_BALANCE_FIELD));
            String string = jSONObject.getString(CLConstants.LITE_ACCOUNT_STATUS);
            if (this.n.booleanValue()) {
                boolean z = Boolean.parseBoolean(jSONObject.getString(CLConstants.ENABLE_OFFLINE_TXN));
                float f4 = Float.parseFloat(jSONObject.getString(CLConstants.OFFLINE_TRANSACTION_LIMIT_FIELD));
                int i2 = Integer.parseInt(this.f90711k.getString(CLConstants.OFFLINE_TRANSACTION_COUNTER_FIELD));
                int i3 = Integer.parseInt(jSONObject.getString(CLConstants.MAX_OFFLINE_TRANSACTION_COUNTER_FIELD));
                float f5 = Float.parseFloat(this.f90711k.getString(CLConstants.CUMULATIVE_OFFLINE_TRANSACTION_AMOUNT_FIELD));
                float f6 = Float.parseFloat(jSONObject.getString(CLConstants.CUMULATIVE_OFFLINE_TRANSACTION_AMOUNT_LIMIT_FIELD));
                float f7 = this.f90713m;
                if ((f5 + f7 <= f6) & (f7 <= f2) & (f7 <= f3) & (f7 <= f4) & (i2 < i3) & z & string.equals("A")) {
                    return true;
                }
            } else {
                float f8 = this.f90713m;
                if (((f8 <= f2) & (f8 <= f3)) && string.equals("A")) {
                    return true;
                }
                if (this.b.getString(CLConstants.SALT_FIELD_PAYER_ADDR).equals(this.b.getString(CLConstants.SALT_FIELD_PAYEE_ADDR)) & (this.f90713m == f3) & string.equals("A")) {
                    return true;
                }
            }
        }
        return false;
    }

    private void k() throws JSONException {
        boolean zBooleanValue = this.n.booleanValue();
        JSONObject jSONObject = this.f90711k;
        if (zBooleanValue) {
            jSONObject.put(CLConstants.APPLICATION_TRANSACTION_COUNTER_FIELD, String.valueOf(Integer.parseInt(jSONObject.getString(CLConstants.APPLICATION_TRANSACTION_COUNTER_FIELD)) + 1));
            JSONObject jSONObject2 = this.f90711k;
            jSONObject2.put(CLConstants.OFFLINE_TRANSACTION_COUNTER_FIELD, String.valueOf(Integer.parseInt(jSONObject2.getString(CLConstants.OFFLINE_TRANSACTION_COUNTER_FIELD)) + 1));
            JSONObject jSONObject3 = this.f90711k;
            jSONObject3.put(CLConstants.CUMULATIVE_OFFLINE_TRANSACTION_AMOUNT_FIELD, String.format(ComposeSessionReplayConstants.Formats.FLOAT_TWO_DECIMAL, Float.valueOf(Float.parseFloat(jSONObject3.getString(CLConstants.CUMULATIVE_OFFLINE_TRANSACTION_AMOUNT_FIELD)) + this.f90713m)));
        } else {
            jSONObject.put(CLConstants.APPLICATION_TRANSACTION_COUNTER_FIELD, String.valueOf(Integer.parseInt(jSONObject.getString(CLConstants.APPLICATION_TRANSACTION_COUNTER_FIELD)) + 1));
        }
        z zVar = this.p;
        JSONObject jSONObject4 = this.f90711k;
        zVar.a(jSONObject4 == null ? jSONObject4.toString() : JSONObjectInstrumentation.toString(jSONObject4), CLConstants.CLIENT_RISK_RULES_VAULT_KEY);
    }

    public void a(String[] strArr) throws JSONException {
        for (int i2 = 0; i2 < strArr.length; i2++) {
            String strOptString = ((JSONObject) this.f90707g.get(i2)).optString("subtype", "");
            String strOptString2 = ((JSONObject) this.f90707g.get(i2)).optString("type", "");
            Boolean bool = Boolean.TRUE;
            if (strOptString.equals(CLConstants.CREDTYPE_MPIN)) {
                bool = Boolean.FALSE;
            }
            Boolean bool2 = bool;
            this.b.put(CLConstants.SALT_FIELD_CREDENTIAL, strArr[i2]);
            JSONObject jSONObject = this.b;
            JSONObject jSONObject2 = new JSONObject(jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject));
            JSONObject jSONObject3 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = this.b.getJSONArray(CLConstants.OUTPUT_CRED_TYPE);
            for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                jSONObject2.put(CLConstants.SALT_FIELD_TXN_ID, this.b.getJSONArray(CLConstants.SALT_FIELD_TXN_ID).get(i3));
                jSONObject2.put(CLConstants.OUTPUT_CRED_TYPE, this.b.getJSONArray(CLConstants.OUTPUT_CRED_TYPE).get(i3));
                b bVarG = ((GetCredential) this.f90703c).getCredBlockBuilder().g();
                this.f90705e = bVarG;
                jSONArray.put(bVarG.a().a(jSONObject2));
                Message messageA = this.f90705e.b().a(jSONArray.getString(i3), strOptString2, strOptString, jSONObject2, bool2);
                if (this.n.booleanValue()) {
                    messageA.getData().setOda(this.q);
                }
                jSONObject3.put(jSONArray2.getString(i3), m.a(messageA));
            }
            this.f90702a.put(strOptString, JSONObjectInstrumentation.toString(jSONObject3));
        }
        Boolean boolValueOf = Boolean.FALSE;
        JSONObject jSONObject4 = this.f90709i;
        if (jSONObject4 != null) {
            boolValueOf = Boolean.valueOf(Boolean.parseBoolean(jSONObject4.optString(CLConstants.FIELD_GET_DEVICE_DETAILS, in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)));
        }
        if (boolValueOf.booleanValue()) {
            this.f90702a.put(CLConstants.OUTPUT_CRED_DEV_DET_TAG, this.f90705e.b().a(this.b, new h(this.f90703c).a()));
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable(CLConstants.OUTPUT_CRED_CREDBLOCK_TAG, this.f90702a);
        this.f90705e.c().send(1, bundle);
        ((GetCredential) this.f90703c).finish();
    }

    public void d() {
        a(this.f90708h);
    }

    public void e() {
        String strA = a(CLConstants.FIELD_LITE_PAY_FLOW.intValue());
        if (strA != null) {
            k();
            if (this.n.booleanValue()) {
                this.q = g();
            }
            b(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            a(new String[]{strA});
        }
    }

    private String a(int i2) throws JSONException, NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, KeyStoreException, CertificateException {
        String string = this.b.getString("txnAmount");
        String str = (String) this.b.getJSONArray(CLConstants.SALT_FIELD_TXN_ID).get(0);
        String string2 = this.b.getString(CLConstants.SALT_FIELD_TXN_TIMESTAMP);
        String string3 = this.b.getString(CLConstants.SALT_FIELD_LITE_ACC_NUMBER);
        String string4 = this.b.getString(CLConstants.SALT_FIELD_PAYEE_ADDR);
        String string5 = this.b.getString("appId");
        String string6 = this.b.getString("mobileNumber");
        String string7 = this.b.getString(CLConstants.SALT_FIELD_DEVICE_ID);
        String strF = f();
        StringBuilder sbW = defpackage.w.w("1.0|", string, CLConstants.SALT_DELIMETER, str, CLConstants.SALT_DELIMETER);
        androidx.compose.ui.unit.a.z(sbW, string2, CLConstants.SALT_DELIMETER, string3, CLConstants.SALT_DELIMETER);
        androidx.compose.ui.unit.a.z(sbW, string4, CLConstants.SALT_DELIMETER, string5, CLConstants.SALT_DELIMETER);
        this.r = defpackage.w.p(sbW, string6, CLConstants.SALT_DELIMETER, string7);
        String strA = a(Base64.encodeToString((this.r + CLConstants.SALT_DELIMETER + strF).getBytes("UTF-8"), 2), this.t, i2);
        if (strA == null) {
            return strA;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("riskParams", strF);
        jSONObject.put("signature", strA);
        return Base64.encodeToString(JSONObjectInstrumentation.toString(jSONObject).getBytes("UTF-8"), 2);
    }

    private void b(int i2) {
        KeyguardManager keyguardManager = (KeyguardManager) this.f90703c.getSystemService("keyguard");
        this.s = keyguardManager;
        Intent intentCreateConfirmDeviceCredentialIntent = keyguardManager.createConfirmDeviceCredentialIntent(null, null);
        if (intentCreateConfirmDeviceCredentialIntent != null) {
            this.f90704d.startActivityForResult(intentCreateConfirmDeviceCredentialIntent, i2);
        }
    }

    public String c() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        return Base64.encodeToString(keyStore.getCertificateChain(this.t)[0].getEncoded(), 2);
    }

    public void b(Boolean bool) {
        h();
        a();
        a(new String[]{com.airbnb.lottie.compose.a.n(b(), CLConstants.DOT_SALT_DELIMETER, a(bool), CLConstants.DOT_SALT_DELIMETER, c())});
    }

    public String b() {
        String strEncodeToString = Base64.encodeToString(this.f90706f.a().getEncoded(), 2);
        this.p.a(strEncodeToString, CLConstants.AES_KEY_VAULT_KEY);
        return strEncodeToString;
    }

    public String a(Boolean bool) {
        return this.f90706f.a(this.t, bool);
    }

    private String a(String str, String str2, int i2) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, KeyStoreException, CertificateException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            PrivateKey privateKey = (PrivateKey) keyStore.getKey(str2, null);
            Signature signature = Signature.getInstance(this.o);
            signature.initSign(privateKey);
            signature.update(str.getBytes("UTF8"));
            return Base64.encodeToString(signature.sign(), 2);
        } catch (UserNotAuthenticatedException unused) {
            b(i2);
            return null;
        }
    }

    public void a() throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        String strEncodeToString = Base64.encodeToString(this.f90706f.a(this.b.getString(CLConstants.SALT_FIELD_DEVICE_ID) + this.b.getString("mobileNumber") + this.b.getString(CLConstants.SALT_FIELD_ACCOUNT_REF_ID)), 2);
        this.t = strEncodeToString;
        this.p = z.a(strEncodeToString, this.f90703c);
        try {
            this.f90711k = new JSONObject(this.p.a(CLConstants.CLIENT_RISK_RULES_VAULT_KEY));
        } catch (JSONException unused) {
            this.f90711k = new JSONObject(CLConstants.LITE_DEFAULT_CLIENT_RISKRULES);
        }
        this.p.a();
        z zVar = this.p;
        JSONObject jSONObject = this.f90711k;
        zVar.a(jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject), CLConstants.CLIENT_RISK_RULES_VAULT_KEY);
    }

    public void a(String str) {
        try {
            this.f90708h = str;
            String strA = a(CLConstants.FIELD_LOAD_MONEY_FLOW.intValue());
            if (strA != null) {
                k();
                b("true");
                a(new String[]{str, strA});
            }
        } catch (Exception unused) {
            ((GetCredential) this.f90703c).showError(CLConstants.ERROR_TECHNICAL_ERROR);
        }
    }

    private Boolean a(JSONObject jSONObject) {
        try {
            return this.f90706f.a(jSONObject.getString(CLConstants.RISK_RULES_FIELD), jSONObject.getString("signature"), in.org.npci.commonlibrary.e.a(new String(Base64.decode("c2lnbmVyLmNydA==", 2))).getPublicKey());
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    public boolean a(Integer num) throws JSONException, CertificateException {
        JSONObject jSONObject = this.f90709i;
        if (jSONObject != null) {
            this.n = Boolean.valueOf(Boolean.parseBoolean(jSONObject.optString(CLConstants.FIELD_IS_AUTH_OFFLINE, in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)));
        }
        String strEncodeToString = Base64.encodeToString(this.f90706f.a(defpackage.w.m(this.b.getString(CLConstants.SALT_FIELD_DEVICE_ID), this.b.getString("mobileNumber"), this.b.getString(CLConstants.SALT_FIELD_ACCOUNT_REF_ID))), 2);
        this.t = strEncodeToString;
        z zVarA = z.a(strEncodeToString, this.f90703c);
        this.p = zVarA;
        if (!zVarA.a(CLConstants.PENDING_TXN_VAULT_KEY).equals("")) {
            defpackage.e.f("Pending transaction for Sync");
            return false;
        }
        this.f90711k = new JSONObject(this.p.a(CLConstants.CLIENT_RISK_RULES_VAULT_KEY));
        this.f90712l = new JSONObject(this.p.a(CLConstants.SERVER_RISK_PARAMS_VAULT_KEY));
        if (!i()) {
            throw new CertificateException("Device Certificate Expired");
        }
        if (num.equals(CLConstants.FIELD_LOAD_MONEY_FLOW) || j()) {
            return true;
        }
        com.google.gson.internal.c.t("Lite validation Failed");
        return false;
    }
}
