package com.facebook;

import android.content.SharedPreferences;
import com.facebook.appevents.cloudbridge.SettingsAPIFields;
import com.facebook.internal.x;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16360a;

    public /* synthetic */ n(int i2) {
        this.f16360a = i2;
    }

    @Override // com.facebook.m
    public final void a(s sVar) {
        switch (this.f16360a) {
            case 0:
                sVar.getClass();
                break;
            case 1:
                sVar.getClass();
                FacebookRequestError facebookRequestError = sVar.f16396c;
                boolean zBooleanValue = false;
                Object obj = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                linkedHashMap = null;
                LinkedHashMap linkedHashMap = null;
                if (facebookRequestError != null) {
                    com.moengage.pushbase.a aVar = com.facebook.internal.r.f16328d;
                    LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
                    com.moengage.pushbase.a.J(loggingBehavior, "com.facebook.appevents.cloudbridge.c", " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", facebookRequestError.toString(), String.valueOf(facebookRequestError.f15917i));
                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.cloudbridge.c.class)) {
                        try {
                            SharedPreferences sharedPreferences = k.a().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
                            if (sharedPreferences != null) {
                                SettingsAPIFields settingsAPIFields = SettingsAPIFields.DATASETID;
                                String string = sharedPreferences.getString(settingsAPIFields.getRawValue(), null);
                                SettingsAPIFields settingsAPIFields2 = SettingsAPIFields.URL;
                                String string2 = sharedPreferences.getString(settingsAPIFields2.getRawValue(), null);
                                SettingsAPIFields settingsAPIFields3 = SettingsAPIFields.ACCESSKEY;
                                String string3 = sharedPreferences.getString(settingsAPIFields3.getRawValue(), null);
                                if (string != null && !StringsKt.T(string) && string2 != null && !StringsKt.T(string2) && string3 != null && !StringsKt.T(string3)) {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    linkedHashMap2.put(settingsAPIFields2.getRawValue(), string2);
                                    linkedHashMap2.put(settingsAPIFields.getRawValue(), string);
                                    linkedHashMap2.put(settingsAPIFields3.getRawValue(), string3);
                                    com.moengage.pushbase.a.J(loggingBehavior, "com.facebook.appevents.cloudbridge.c".toString(), " \n\nLoading Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", string, string2, string3);
                                    linkedHashMap = linkedHashMap2;
                                }
                            }
                        } catch (Throwable th) {
                            com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.cloudbridge.c.class);
                        }
                    }
                    if (linkedHashMap != null) {
                        URL url = new URL(String.valueOf(linkedHashMap.get(SettingsAPIFields.URL.getRawValue())));
                        com.facebook.appevents.cloudbridge.l.a(String.valueOf(linkedHashMap.get(SettingsAPIFields.DATASETID.getRawValue())), url.getProtocol() + "://" + url.getHost(), String.valueOf(linkedHashMap.get(SettingsAPIFields.ACCESSKEY.getRawValue())));
                        com.facebook.appevents.cloudbridge.c.f15952a = true;
                    }
                } else {
                    com.moengage.pushbase.a aVar2 = com.facebook.internal.r.f16328d;
                    LoggingBehavior loggingBehavior2 = LoggingBehavior.APP_EVENTS;
                    com.moengage.pushbase.a.J(loggingBehavior2, "com.facebook.appevents.cloudbridge.c", " \n\nGraph Response Received: \n================\n%s\n\n ", sVar);
                    JSONObject jSONObject = sVar.b;
                    if (jSONObject != null) {
                        try {
                            obj = jSONObject.get("data");
                        } catch (NullPointerException e2) {
                            com.moengage.pushbase.a aVar3 = com.facebook.internal.r.f16328d;
                            com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, "com.facebook.appevents.cloudbridge.c", "CloudBridge Settings API response is not a valid json: \n%s ", kotlin.e.b(e2));
                            return;
                        } catch (JSONException e3) {
                            com.moengage.pushbase.a aVar4 = com.facebook.internal.r.f16328d;
                            com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, "com.facebook.appevents.cloudbridge.c", "CloudBridge Settings API response is not a valid json: \n%s ", kotlin.e.b(e3));
                            return;
                        }
                    }
                    obj.getClass();
                    HashMap mapI = x.I(new JSONObject((String) CollectionsKt.firstOrNull(x.H((JSONArray) obj))));
                    String str = (String) mapI.get(SettingsAPIFields.URL.getRawValue());
                    String str2 = (String) mapI.get(SettingsAPIFields.DATASETID.getRawValue());
                    String str3 = (String) mapI.get(SettingsAPIFields.ACCESSKEY.getRawValue());
                    if (str == null || str2 == null || str3 == null) {
                        com.moengage.pushbase.a.K(loggingBehavior2, "com.facebook.appevents.cloudbridge.c", "CloudBridge Settings API response doesn't have valid data");
                    } else {
                        try {
                            com.facebook.appevents.cloudbridge.l.a(str2, str, str3);
                            com.facebook.appevents.cloudbridge.c.d0(mapI);
                            SettingsAPIFields settingsAPIFields4 = SettingsAPIFields.ENABLED;
                            if (mapI.get(settingsAPIFields4.getRawValue()) != null) {
                                Object obj2 = mapI.get(settingsAPIFields4.getRawValue());
                                obj2.getClass();
                                zBooleanValue = ((Boolean) obj2).booleanValue();
                            }
                            com.facebook.appevents.cloudbridge.c.f15952a = zBooleanValue;
                        } catch (MalformedURLException e4) {
                            com.moengage.pushbase.a aVar5 = com.facebook.internal.r.f16328d;
                            com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, "com.facebook.appevents.cloudbridge.c", "CloudBridge Settings API response doesn't have valid url\n %s ", kotlin.e.b(e4));
                            return;
                        }
                    }
                }
                break;
            default:
                sVar.getClass();
                com.moengage.pushbase.a aVar6 = com.facebook.internal.r.f16328d;
                com.moengage.pushbase.a.I(LoggingBehavior.APP_EVENTS, com.facebook.appevents.codeless.k.a(), "App index sent to FB!");
                break;
        }
    }
}
