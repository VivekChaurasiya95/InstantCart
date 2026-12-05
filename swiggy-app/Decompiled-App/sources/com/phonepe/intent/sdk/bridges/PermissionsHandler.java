package com.phonepe.intent.sdk.bridges;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.webkit.JavascriptInterface;
import androidx.core.app.d;
import chmha.irjuc;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import java.util.ArrayList;
import java.util.Iterator;
import jmjou.jmjou;
import jmjou.rmqfk;
import krrvc.auttf;
import org.json.JSONArray;
import org.json.JSONException;
import rmqfk.adjic;
import rmqfk.oohtx;
import rmqfk.rcibs;

/* JADX INFO: loaded from: classes4.dex */
public class PermissionsHandler implements rmqfk {
    public static final int JS_PERMISSIONS = 1011;
    public static final String PERMISSION_NOT_GRANTED = "PERMISSION_NOT_GRANTED";
    public static final String TAG = "PermissionManager";

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public String f25362chmha;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public irjuc f25363cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public Activity f25364irjuc;

    /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
    public String f25365jmjou;

    /* JADX INFO: renamed from: rmqfk, reason: collision with root package name */
    public jmjou f25366rmqfk;

    @Override // jmjou.rmqfk
    public void init(jmjou jmjouVar, jmjou.chmha chmhaVar) {
        this.f25364irjuc = (Activity) chmhaVar.irjuc("activity", null);
        this.f25363cqqlq = (irjuc) chmhaVar.irjuc("bridgeCallback", null);
        this.f25366rmqfk = jmjouVar;
    }

    @Override // jmjou.rmqfk
    public boolean isCachingAllowed() {
        return false;
    }

    public void onPermissionReceived(String[] strArr, int[] iArr) {
        jmjou jmjouVar;
        this.f25366rmqfk.getClass();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int length = iArr.length;
            jmjouVar = this.f25366rmqfk;
            if (i2 >= length) {
                break;
            }
            adjic adjicVar = (adjic) jmjouVar.irjuc(adjic.class);
            adjicVar.put("permissionType", strArr[i2]);
            adjicVar.put("permissionGranted", Boolean.valueOf(iArr[i2] == 0));
            adjicVar.put("shouldShowRationale", Boolean.valueOf(d.y(this.f25364irjuc, strArr[i2])));
            arrayList.add(adjicVar);
            i2++;
        }
        rmqfk.jmjou jmjouVar2 = (rmqfk.jmjou) jmjouVar.irjuc(rmqfk.jmjou.class);
        oohtx oohtxVar = (oohtx) this.f25366rmqfk.irjuc(oohtx.class);
        oohtxVar.getClass();
        if (!krrvc.oohtx.irjuc(arrayList, "PermissionsBody", "permissions") && !krrvc.oohtx.irjuc(oohtxVar.getJsonObject(), "PermissionsBody", "jsonObject")) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put(((adjic) it.next()).getJsonObject());
            }
            oohtxVar.put(Labels.System.PERMISSION, jSONArray);
        }
        jmjouVar2.getClass();
        jmjouVar2.put("data", oohtxVar.toJsonObject());
        this.f25363cqqlq.irjuc(this.f25365jmjou, null, this.f25366rmqfk.jmjou("SUCCESS").toJsonString(), this.f25362chmha, jmjouVar2.toJsonString());
    }

    @JavascriptInterface
    public void openSettingsPageForPermission(String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts(Constants.PACKAGE_DIR_NAME, this.f25364irjuc.getPackageName(), null));
        this.f25364irjuc.startActivity(intent);
    }

    @JavascriptInterface
    public void seekPermission(String str, String str2, String str3) {
        this.f25362chmha = str;
        this.f25365jmjou = str3;
        rcibs rcibsVar = (rcibs) rmqfk.irjuc.fromJsonString(str2, this.f25366rmqfk, rcibs.class);
        rcibsVar.getObjectFactory().getClass();
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArrayIrjuc = auttf.irjuc(rcibsVar.getJsonObject(), "permissions");
            for (int i2 = 0; i2 < jSONArrayIrjuc.length(); i2++) {
                arrayList.add("android.permission." + jSONArrayIrjuc.get(i2).toString());
            }
        } catch (JSONException e2) {
            krrvc.rcibs.cqqlq("PermissionData", "JSONException with msg = {" + e2.getMessage() + "} for the key {permission}");
        }
        d.v(this.f25364irjuc, (String[]) arrayList.toArray(new String[arrayList.size()]), JS_PERMISSIONS);
    }

    @JavascriptInterface
    public void seekPermissions(String str, String str2, String str3) {
        this.f25362chmha = str;
        this.f25365jmjou = str3;
        rcibs rcibsVar = (rcibs) rmqfk.irjuc.fromJsonString(str2, this.f25366rmqfk, rcibs.class);
        rcibsVar.getObjectFactory().getClass();
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArrayIrjuc = auttf.irjuc(rcibsVar.getJsonObject(), "permissions");
            for (int i2 = 0; i2 < jSONArrayIrjuc.length(); i2++) {
                arrayList.add(jSONArrayIrjuc.get(i2).toString());
            }
        } catch (JSONException e2) {
            krrvc.rcibs.cqqlq("PermissionData", "JSONException with msg = {" + e2.getMessage() + "} for the key {permission}");
        }
        d.v(this.f25364irjuc, (String[]) arrayList.toArray(new String[arrayList.size()]), JS_PERMISSIONS);
    }
}
