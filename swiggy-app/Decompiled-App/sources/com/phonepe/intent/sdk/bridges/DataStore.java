package com.phonepe.intent.sdk.bridges;

import android.webkit.JavascriptInterface;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import chmha.irjuc;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import defpackage.w;
import jmjou.cqqlq;
import jmjou.jmjou;
import jmjou.rmqfk;
import krrvc.oohtx;
import krrvc.rcibs;
import rmqfk.jmbjl;
import rmqfk.omuiv;
import rmqfk.qdqbc;

/* JADX INFO: loaded from: classes4.dex */
public class DataStore implements rmqfk {
    public static final String TAG = "NativeStore";

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public jmjou f25359chmha;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public irjuc f25360cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public cqqlq f25361irjuc;

    @JavascriptInterface
    public void clearDataStore() {
        rcibs.jmjou(TAG, "clearDataStore is called to clear all data");
        this.f25361irjuc.irjuc().edit().clear().commit();
    }

    @JavascriptInterface
    public void getBool(String str, String str2, String str3) {
        StringBuilder sbW = w.w("getBool is called with parameters context = {", str, "}, data = {", str2, "}, callback = {");
        sbW.append(str3);
        sbW.append("}.");
        rcibs.jmjou(TAG, sbW.toString());
        String str4 = (String) ((omuiv) rmqfk.irjuc.fromJsonString(str2, this.f25359chmha, omuiv.class)).get(PayU3DS2Constants.KEY);
        irjuc(str, str4, str3, this.f25361irjuc.irjuc().contains(str4) ? Boolean.valueOf(this.f25361irjuc.irjuc().getBoolean(str4, false)) : null);
    }

    @JavascriptInterface
    public void getFloat(String str, String str2, String str3) {
        StringBuilder sbW = w.w("getFloat is called with parameters context = {", str, "}, data = {", str2, "}, callback = {");
        sbW.append(str3);
        sbW.append("}.");
        rcibs.jmjou(TAG, sbW.toString());
        String str4 = (String) ((omuiv) rmqfk.irjuc.fromJsonString(str2, this.f25359chmha, omuiv.class)).get(PayU3DS2Constants.KEY);
        irjuc(str, str4, str3, this.f25361irjuc.irjuc().contains(str4) ? Float.valueOf(this.f25361irjuc.irjuc().getFloat(str4, -1.0f)) : null);
    }

    @JavascriptInterface
    public void getInt(String str, String str2, String str3) {
        StringBuilder sbW = w.w("getInt is called with parameters context = {", str, "}, data = {", str2, "}, callback = {");
        sbW.append(str3);
        sbW.append("}.");
        rcibs.jmjou(TAG, sbW.toString());
        String str4 = (String) ((omuiv) rmqfk.irjuc.fromJsonString(str2, this.f25359chmha, omuiv.class)).get(PayU3DS2Constants.KEY);
        irjuc(str, str4, str3, this.f25361irjuc.irjuc().contains(str4) ? Integer.valueOf(this.f25361irjuc.irjuc().getInt(str4, 0)) : null);
    }

    @JavascriptInterface
    public void getString(String str, String str2, String str3) {
        StringBuilder sbW = w.w("getString is called with parameters context = {", str, "}, data = {", str2, "}, callback = {");
        sbW.append(str3);
        sbW.append("}.");
        rcibs.jmjou(TAG, sbW.toString());
        String str4 = (String) ((omuiv) rmqfk.irjuc.fromJsonString(str2, this.f25359chmha, omuiv.class)).get(PayU3DS2Constants.KEY);
        try {
            if (this.f25361irjuc.irjuc().contains(str4)) {
                irjuc(str, str4, str3, this.f25361irjuc.irjuc().getString(str4, ""));
            } else {
                irjuc(str, str4, str3, null);
            }
        } catch (Exception e2) {
            rcibs.irjuc("Real11test", e2.getMessage());
        }
    }

    @Override // jmjou.rmqfk
    public void init(jmjou jmjouVar, jmjou.chmha chmhaVar) {
        this.f25359chmha = jmjouVar;
        cqqlq cqqlqVar = (cqqlq) jmjouVar.irjuc(cqqlq.class);
        this.f25361irjuc = cqqlqVar;
        oohtx.irjuc(cqqlqVar, "Real11test", "dC");
        this.f25360cqqlq = (irjuc) chmhaVar.irjuc("bridgeCallback", null);
    }

    public final <T> void irjuc(String str, String str2, String str3, T t) {
        jmbjl jmbjlVar;
        qdqbc qdqbcVar;
        rmqfk.jmjou jmjouVar = (rmqfk.jmjou) this.f25359chmha.irjuc(rmqfk.jmjou.class);
        jmjou jmjouVar2 = this.f25359chmha;
        if (t != null) {
            omuiv omuivVar = (omuiv) jmjouVar2.irjuc(omuiv.class);
            omuivVar.put(PayU3DS2Constants.KEY, str2);
            omuivVar.put("value", t);
            qdqbc qdqbcVarJmjou = this.f25359chmha.jmjou("SUCCESS");
            jmjouVar.getClass();
            jmjouVar.put("data", omuivVar.toJsonObject());
            qdqbcVar = qdqbcVarJmjou;
            jmbjlVar = null;
        } else {
            jmbjlVar = (jmbjl) jmjouVar2.irjuc(jmbjl.class);
            jmbjlVar.put("code", "KEY_NOT_FOUND_ERROR");
            jmbjlVar.put("message", "Key not found");
            qdqbcVar = null;
        }
        String jsonString = jmbjlVar == null ? "null" : jmbjlVar.toJsonString();
        String jsonString2 = qdqbcVar != null ? qdqbcVar.toJsonString() : "null";
        String jsonString3 = jmjouVar.toJsonString();
        StringBuilder sbW = w.w("onBridgeCallback triggered with callback = {", str3, "}, error = {", jsonString, "}, response = {");
        a.z(sbW, jsonString2, "}, context = {", str, "}, body = {");
        sbW.append(jsonString3);
        sbW.append("}.");
        rcibs.jmjou(TAG, sbW.toString());
        this.f25360cqqlq.irjuc(str3, jmbjlVar == null ? null : jmbjlVar.toJsonString(), qdqbcVar != null ? qdqbcVar.toJsonString() : null, str, jmjouVar.toJsonString());
    }

    @Override // jmjou.rmqfk
    public boolean isCachingAllowed() {
        return false;
    }

    @JavascriptInterface
    public void removeKey(String str) {
        rcibs.jmjou(TAG, "removeKey is called with parameters key = {" + str + "}.");
        this.f25361irjuc.irjuc().edit().remove(str).commit();
    }

    @JavascriptInterface
    public void setBool(String str, boolean z) {
        rcibs.jmjou(TAG, com.google.android.gms.internal.ads.a.g("setBool is called with parameters key = {", str, "}, value = {", z, "}."));
        this.f25361irjuc.irjuc(str, z);
    }

    @JavascriptInterface
    public void setFloat(String str, float f2) {
        rcibs.jmjou(TAG, "setFloat is called with parameters key = {" + str + "}, value = {" + f2 + "}.");
        this.f25361irjuc.irjuc(str, f2);
    }

    @JavascriptInterface
    public void setInt(String str, int i2) {
        rcibs.jmjou(TAG, a.j(i2, "setInt is called with parameters key = {", str, "}, value = {", "}."));
        this.f25361irjuc.irjuc(str, i2);
    }

    @JavascriptInterface
    public void setString(String str, String str2) {
        rcibs.jmjou(TAG, l.q("setString is called with parameters key = {", str, "}, value = {", str2, "}."));
        this.f25361irjuc.irjuc(str, str2);
    }
}
