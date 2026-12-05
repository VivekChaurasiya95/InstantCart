package com.facebook.appevents.gps.pa;

import android.adservices.common.AdData;
import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import android.adservices.customaudience.CustomAudience;
import android.adservices.customaudience.CustomAudienceManager;
import android.adservices.customaudience.JoinCustomAudienceRequest;
import android.adservices.customaudience.TrustedBiddingData;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.gps.ara.b;
import com.facebook.k;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.concurrent.Executors;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16046a = new a();
    public static final String b = "Fledge: ".concat(a.class.getSimpleName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f16047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f16048d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static CustomAudienceManager f16049e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static com.facebook.appevents.gps.a f16050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f16051g;

    public static final void a() {
        String string;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(a.class)) {
            return;
        }
        try {
            f16048d = true;
            Context contextA = k.a();
            f16050f = new com.facebook.appevents.gps.a(contextA);
            f16051g = "https://www." + k.f16358m + "/privacy_sandbox/pa/logic";
            try {
                CustomAudienceManager customAudienceManager = CustomAudienceManager.get(contextA);
                f16049e = customAudienceManager;
                if (customAudienceManager != null) {
                    f16047c = true;
                }
                string = null;
            } catch (Error e2) {
                string = e2.toString();
                LogInstrumentation.w(b, "Failed to get CustomAudienceManager: " + e2);
            } catch (Exception e3) {
                string = e3.toString();
                LogInstrumentation.w(b, "Failed to get CustomAudienceManager: " + e3);
            }
            if (f16047c) {
                return;
            }
            com.facebook.appevents.gps.a aVar = f16050f;
            if (aVar == null) {
                Intrinsics.l("gpsDebugLogger");
                throw null;
            }
            Bundle bundle = new Bundle();
            bundle.putString("gps_pa_failed_reason", string);
            aVar.a(bundle, "gps_pa_failed");
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, a.class);
        }
    }

    public final void b(String str) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            if (!f16048d) {
                a();
            }
            if (f16047c) {
                d(str, "fb_mobile_app_install");
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final void c(String str, AppEvent appEvent) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            if (!f16048d) {
                a();
            }
            if (f16047c) {
                String string = null;
                try {
                    JSONObject jSONObject = appEvent.f15930a;
                    if (jSONObject != null) {
                        string = jSONObject.getString("_eventName");
                    }
                } catch (JSONException unused) {
                    LogInstrumentation.w(b, "Failed to get event name from event.");
                }
                d(str, string);
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final void d(String str, String str2) {
        String str3 = b;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            String strE = e(str, str2);
            if (strE == null) {
                return;
            }
            try {
                try {
                    b bVar = new b(1);
                    AdData.Builder builder = new AdData.Builder();
                    String str4 = f16051g;
                    if (str4 == null) {
                        Intrinsics.l("baseUri");
                        throw null;
                    }
                    Uri uri = Uri.parse(str4.concat("/ad"));
                    uri.getClass();
                    AdData adDataBuild = builder.setRenderUri(uri).setMetadata("{'isRealAd': false}").build();
                    adDataBuild.getClass();
                    TrustedBiddingData.Builder builder2 = new TrustedBiddingData.Builder();
                    String str5 = f16051g;
                    if (str5 == null) {
                        Intrinsics.l("baseUri");
                        throw null;
                    }
                    Uri uri2 = Uri.parse(str5.concat("?trusted_bidding"));
                    uri2.getClass();
                    TrustedBiddingData trustedBiddingDataBuild = builder2.setTrustedBiddingUri(uri2).setTrustedBiddingKeys(z.c("")).build();
                    trustedBiddingDataBuild.getClass();
                    CustomAudience.Builder buyer = new CustomAudience.Builder().setName(strE).setBuyer(AdTechIdentifier.fromString("facebook.com"));
                    StringBuilder sb = new StringBuilder();
                    String str6 = f16051g;
                    if (str6 == null) {
                        Intrinsics.l("baseUri");
                        throw null;
                    }
                    sb.append(str6);
                    sb.append("?daily&app_id=");
                    sb.append(str);
                    Uri uri3 = Uri.parse(sb.toString());
                    uri3.getClass();
                    CustomAudience.Builder dailyUpdateUri = buyer.setDailyUpdateUri(uri3);
                    String str7 = f16051g;
                    if (str7 == null) {
                        Intrinsics.l("baseUri");
                        throw null;
                    }
                    Uri uri4 = Uri.parse(str7.concat("?bidding"));
                    uri4.getClass();
                    CustomAudience customAudienceBuild = dailyUpdateUri.setBiddingLogicUri(uri4).setTrustedBiddingData(trustedBiddingDataBuild).setUserBiddingSignals(AdSelectionSignals.fromString("{}")).setAds(z.c(adDataBuild)).build();
                    customAudienceBuild.getClass();
                    JoinCustomAudienceRequest joinCustomAudienceRequestBuild = new JoinCustomAudienceRequest.Builder().setCustomAudience(customAudienceBuild).build();
                    joinCustomAudienceRequestBuild.getClass();
                    CustomAudienceManager customAudienceManager = f16049e;
                    if (customAudienceManager != null) {
                        customAudienceManager.joinCustomAudience(joinCustomAudienceRequestBuild, Executors.newSingleThreadExecutor(), bVar);
                    }
                } catch (Exception e2) {
                    LogInstrumentation.w(str3, "Failed to join Custom Audience: " + e2);
                    com.facebook.appevents.gps.a aVar = f16050f;
                    if (aVar == null) {
                        Intrinsics.l("gpsDebugLogger");
                        throw null;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("gps_pa_failed_reason", e2.toString());
                    aVar.a(bundle, "gps_pa_failed");
                }
            } catch (Error e3) {
                LogInstrumentation.w(str3, "Failed to join Custom Audience: " + e3);
                com.facebook.appevents.gps.a aVar2 = f16050f;
                if (aVar2 == null) {
                    Intrinsics.l("gpsDebugLogger");
                    throw null;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("gps_pa_failed_reason", e3.toString());
                aVar2.a(bundle2, "gps_pa_failed");
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    public final String e(String str, String str2) {
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this) && str2 != null) {
            try {
                if (!str2.equals("_removed_") && !StringsKt.K(str2, "gps", false)) {
                    return str + '@' + str2 + '@' + (System.currentTimeMillis() / 1000) + "@1";
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
                return null;
            }
        }
        return null;
    }
}
