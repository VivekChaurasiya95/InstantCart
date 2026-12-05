package krrvc;

import android.util.Base64;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import rmqfk.uauho;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public final class cqqlq implements jmjou.rmqfk {

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public qwsnv.jmjou f88718chmha;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public qwsnv.irjuc f88719cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public jmjou.jmjou f88720irjuc;

    /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
    public C0145cqqlq f88721jmjou;

    /* JADX INFO: renamed from: krrvc.cqqlq$cqqlq, reason: collision with other inner class name */
    public static class C0145cqqlq extends jmjou.irjuc {
        @Override // jmjou.irjuc
        public final String cqqlq() {
            return "1bca992e-c98b-4ab7-a789-737ec20fd436";
        }
    }

    @Instrumented
    public class irjuc implements qwsnv.irjuc.InterfaceC0148irjuc {

        /* JADX INFO: renamed from: chmha, reason: collision with root package name */
        public final /* synthetic */ qwsnv.qwsnv f88722chmha;

        /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
        public final /* synthetic */ JSONObject f88723cqqlq;

        /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
        public final /* synthetic */ String f88724irjuc;

        public irjuc(String str, JSONObject jSONObject, qwsnv.qwsnv qwsnvVar) {
            this.f88724irjuc = str;
            this.f88723cqqlq = jSONObject;
            this.f88722chmha = qwsnvVar;
        }

        @Override // qwsnv.irjuc.InterfaceC0148irjuc
        public final void irjuc(Map<String, String> map) {
            qwsnv.jmjou jmjouVar = cqqlq.this.f88718chmha;
            String str = this.f88724irjuc;
            JSONObject jSONObject = this.f88723cqqlq;
            jmjouVar.irjuc(str, map, jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject), this.f88722chmha);
        }
    }

    public final void cqqlq(rmqfk.qwsnv qwsnvVar) {
        if (((rmqfk.npzhg) this.f88720irjuc.irjuc(rmqfk.npzhg.class)).f90953irjuc.irjuc().getBoolean("event_batching_event_ingestion_enabled", true) && ((rmqfk.npzhg) this.f88720irjuc.irjuc(rmqfk.npzhg.class)).f90953irjuc.irjuc().getBoolean("event_batching_enabled", true)) {
            irjuc(qwsnvVar);
            return;
        }
        if (((rmqfk.npzhg) this.f88720irjuc.irjuc(rmqfk.npzhg.class)).f90953irjuc.irjuc().getBoolean("event_batching_event_ingestion_enabled", true)) {
            this.f88720irjuc.getClass();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(qwsnvVar.toJsonObject());
            if (jSONArray.length() != 0) {
                String string = JSONArrayInstrumentation.toString(jSONArray);
                irjuc(string, new chmha(this, string));
            }
        }
    }

    @Override // jmjou.rmqfk
    public final void init(jmjou.jmjou jmjouVar, jmjou.jmjou.chmha chmhaVar) {
        this.f88720irjuc = jmjouVar;
        this.f88721jmjou = (C0145cqqlq) jmjouVar.irjuc(C0145cqqlq.class);
        this.f88719cqqlq = (qwsnv.irjuc) this.f88720irjuc.irjuc(qwsnv.irjuc.class);
        this.f88718chmha = (qwsnv.chmha) jmjouVar.irjuc(qwsnv.chmha.class);
    }

    public final void irjuc(String str, qwsnv.qwsnv qwsnvVar) {
        this.f88720irjuc.getClass();
        HashMap map = new HashMap();
        try {
            rmqfk.wlgrx wlgrxVar = (rmqfk.wlgrx) this.f88720irjuc.irjuc(rmqfk.wlgrx.class);
            wlgrxVar.getObjectFactory().getClass();
            wlgrxVar.put("events", jmjou.jmjou.cqqlq(str));
            wlgrxVar.put("sdkContext", ((uauho) this.f88720irjuc.irjuc(uauho.class)).toJsonObject());
            this.f88720irjuc.getClass();
            wlgrxVar.put(PaymentConstants.MERCHANT_ID_CAMEL, (String) jmjou.jmjou.irjuc("com.phonepe.android.sdk.MerchantId"));
            this.f88720irjuc.getClass();
            wlgrxVar.put("transactionId", (String) jmjou.jmjou.irjuc("transactionId"));
            String jsonString = wlgrxVar.toJsonString();
            jsonString.replace("\n", "");
            String strEncodeToString = Base64.encodeToString(jsonString.getBytes("UTF-8"), 2);
            String strIrjuc = oohtx.irjuc(this.f88720irjuc, "/apis/v2/sdk/event", strEncodeToString);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("request", strEncodeToString);
            rcibs.irjuc("AnalyticsManager", wlgrxVar.toJsonString());
            map.put("X-SDK-CHECKSUM", strIrjuc);
            this.f88720irjuc.getClass();
            this.f88719cqqlq.irjuc(map, new irjuc(qwsnv.wlgrx.irjuc(oohtx.irjuc((Boolean) jmjou.jmjou.irjuc("com.phonepe.android.sdk.isUAT"))) + "/apis/v2/sdk/event", jSONObject, qwsnvVar));
        } catch (Exception e2) {
            rcibs.irjuc("AnalyticsManager", e2.getMessage(), e2);
        }
    }

    @Override // jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return true;
    }

    public final rmqfk.qwsnv irjuc(String str) {
        rcibs.jmjou("AnalyticsManager", "preparing event with name : {" + str + "}");
        rmqfk.qwsnv qwsnvVar = (rmqfk.qwsnv) this.f88720irjuc.irjuc(rmqfk.qwsnv.class);
        qwsnvVar.put(EntityTileTextContainer.EVENT_NAME, str);
        return qwsnvVar;
    }

    public final void irjuc(rmqfk.qwsnv qwsnvVar) {
        if (qwsnvVar != null) {
            C0145cqqlq c0145cqqlq = this.f88721jmjou;
            String jsonString = qwsnvVar.toJsonString();
            String string = c0145cqqlq.irjuc().getString("1bca992e", null);
            if (string != null) {
                rcibs.chmha("AnalyticsManager", "events for previous sessions are available in db");
                jsonString = string + "@%#" + jsonString;
                rcibs.jmjou("AnalyticsManager", "event json string = {" + jsonString + "} .");
            }
            rcibs.chmha("AnalyticsManager", "saving events in local db ...");
            c0145cqqlq.irjuc("1bca992e", jsonString);
        }
    }
}
