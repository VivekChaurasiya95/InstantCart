package com.mixpanel.android.mpmetrics;

import android.os.HandlerThread;
import com.mixpanel.android.util.RemoteService$HttpMethod;
import com.newrelic.agent.android.distributedtracing.TraceParent;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f23514a;
    public final com.google.android.gms.dynamic.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.navigation.i f23516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.appcompat.app.f f23517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ExecutorService f23518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f23519g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile Map f23520h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f23521i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Map f23522j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Set f23523k;

    public l(t tVar, androidx.navigation.i iVar, com.google.android.gms.dynamic.d dVar) {
        new HashSet();
        this.f23521i = new ArrayList();
        this.f23522j = Collections.synchronizedMap(new HashMap());
        this.f23523k = Collections.synchronizedSet(new HashSet());
        this.f23514a = new WeakReference(tVar);
        o oVar = tVar.f23557c;
        String str = oVar.f23541l;
        this.f23515c = oVar.f23542m;
        this.f23516d = iVar;
        this.b = dVar;
        try {
            new JSONObject(JSONObjectInstrumentation.toString((JSONObject) dVar.b));
        } catch (JSONException unused) {
            new JSONObject();
        }
        HandlerThread handlerThread = new HandlerThread("com.mixpanel.android.FeatureFlagManagerWorker", 1);
        handlerThread.start();
        this.f23517e = new androidx.appcompat.app.f(2, handlerThread.getLooper(), this);
        this.f23518f = Executors.newSingleThreadExecutor();
    }

    public static HashMap c(JSONObject jSONObject) {
        HashMap map = new HashMap();
        try {
            if (jSONObject.has("pending_first_time_events")) {
                JSONArray jSONArray = jSONObject.getJSONArray("pending_first_time_events");
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                        n nVar = new n(jSONObject2.getString("flag_key"), jSONObject2.getString("flag_id"), Long.valueOf(jSONObject2.getLong(PaymentConstants.PROJECT_ID)), jSONObject2.getString("first_time_event_hash"), jSONObject2.getString("event_name"), jSONObject2.optJSONObject("property_filters"), coil3.network.g.P(jSONObject2.getJSONObject("pending_variant")));
                        map.put(nVar.a(), nVar);
                    } catch (Exception e2) {
                        coil3.svg.internal.a.w("MixpanelAPI.FeatureFlagManager", "Failed to parse pending first-time event at index " + i2 + ComposeSessionReplayConstants.Formats.COLON_SPACE + e2.getMessage());
                    }
                }
                coil3.svg.internal.a.r("MixpanelAPI.FeatureFlagManager", "Parsed " + map.size() + " pending first-time events");
            }
        } catch (JSONException e3) {
            coil3.svg.internal.a.w("MixpanelAPI.FeatureFlagManager", "Failed to parse pending_first_time_events array: " + e3.getMessage());
        }
        return map;
    }

    public final void a(n nVar) {
        SSLSocketFactory sSLSocketFactory;
        k kVar = (k) this.f23514a.get();
        if (kVar == null) {
            coil3.svg.internal.a.a0("MixpanelAPI.FeatureFlagManager", "Delegate is null, cannot record first-time event");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f23515c);
        String strV = androidx.camera.camera2.internal.l.v(sb, nVar.b, "/first-time-events");
        JSONObject jSONObject = new JSONObject();
        t tVar = (t) kVar;
        o oVar = tVar.f23557c;
        jSONObject.put("distinct_id", tVar.f23561g.a());
        jSONObject.put(PaymentConstants.PROJECT_ID, nVar.f23526c);
        jSONObject.put("first_time_event_hash", nVar.f23527d);
        byte[] bytes = JSONObjectInstrumentation.toString(jSONObject).getBytes(StandardCharsets.UTF_8);
        String strA = com.mixpanel.android.util.a.a(tVar.f23559e + ":");
        HashMap map = new HashMap();
        map.put("Authorization", "Basic ".concat(strA));
        map.put(Constants.Network.CONTENT_TYPE_HEADER, "application/json; charset=utf-8");
        SecureRandom secureRandom = com.mixpanel.android.util.c.f23840a;
        StringBuilder sb2 = new StringBuilder("00-");
        byte[] bArr = new byte[16];
        SecureRandom secureRandom2 = com.mixpanel.android.util.c.f23840a;
        secureRandom2.nextBytes(bArr);
        sb2.append(com.mixpanel.android.util.c.a(bArr));
        sb2.append("-");
        byte[] bArr2 = new byte[8];
        secureRandom2.nextBytes(bArr2);
        sb2.append(com.mixpanel.android.util.c.a(bArr2));
        sb2.append("-01");
        map.put(TraceParent.TRACE_PARENT_HEADER, sb2.toString());
        androidx.navigation.i iVar = this.f23516d;
        RemoteService$HttpMethod remoteService$HttpMethod = RemoteService$HttpMethod.POST;
        oVar.getClass();
        synchronized (oVar) {
            sSLSocketFactory = oVar.u;
        }
        iVar.d(remoteService$HttpMethod, strV, null, map, bytes, sSLSocketFactory);
    }

    public final void b(HashMap map, HashMap map2) {
        for (String str : this.f23523k) {
            int iIndexOf = str.indexOf(":");
            if (iIndexOf == -1) {
                coil3.svg.internal.a.a0("MixpanelAPI.FeatureFlagManager", "Malformed composite key (missing colon): ".concat(str));
            } else {
                String strSubstring = str.substring(0, iIndexOf);
                synchronized (this.f23519g) {
                    if (this.f23520h != null && this.f23520h.containsKey(strSubstring)) {
                        map.put(strSubstring, (v) this.f23520h.get(strSubstring));
                        map2.remove(str);
                    }
                }
            }
        }
    }
}
