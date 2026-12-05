package qwsnv;

import com.phonepe.intent.sdk.api.PhonePe;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import krrvc.rcibs;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import rmqfk.lupsq;

/* JADX INFO: loaded from: classes8.dex */
public final class npzhg implements qwsnv {

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public final /* synthetic */ rmqfk.npzhg f90908cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public final /* synthetic */ jmjou.jmjou f90909irjuc;

    public npzhg(jmjou.jmjou jmjouVar, rmqfk.npzhg npzhgVar) {
        this.f90909irjuc = jmjouVar;
        this.f90908cqqlq = npzhgVar;
    }

    @Override // qwsnv.qwsnv
    public final void cqqlq(@NotNull String str) {
        str.getClass();
        rcibs.irjuc("checkAvailability", Intrinsics.i(str, "onSuccess "));
        lupsq lupsqVar = (lupsq) rmqfk.irjuc.fromJsonString(str, this.f90909irjuc, lupsq.class);
        if (lupsqVar == null) {
            return;
        }
        rmqfk.npzhg npzhgVar = this.f90908cqqlq;
        String str2 = (String) lupsqVar.get("code");
        if (str2 == null ? false : str2.equals("SUCCESS")) {
            rcibs.irjuc("checkAvailability", Intrinsics.i((JSONObject) lupsqVar.get("data"), "data "));
            JSONObject jSONObject = (JSONObject) lupsqVar.get("data");
            npzhgVar.getClass();
            if (jSONObject != null) {
                try {
                    if (jSONObject.has("sdkStartupConfig")) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("sdkStartupConfig");
                        if (jSONObject2.has("availabilityCheck")) {
                            JSONObject jSONObject3 = jSONObject2.getJSONObject("availabilityCheck");
                            if (jSONObject3.has("enabled")) {
                                npzhgVar.f90953irjuc.irjuc("availability_check_enabled", jSONObject3.getBoolean("enabled"));
                            }
                            if (jSONObject3.has("timeoutMs")) {
                                npzhgVar.f90953irjuc.irjuc("availability_check_timeout_ms", jSONObject3.getLong("timeoutMs"));
                            }
                        }
                        if (jSONObject2.has("eventBatching")) {
                            JSONObject jSONObject4 = jSONObject2.getJSONObject("eventBatching");
                            if (jSONObject4.has("enabled")) {
                                npzhgVar.f90953irjuc.irjuc("event_batching_enabled", jSONObject4.getBoolean("enabled"));
                            }
                            if (jSONObject4.has("eventIngestionEnabled")) {
                                npzhgVar.f90953irjuc.irjuc("event_batching_event_ingestion_enabled", jSONObject4.getBoolean("eventIngestionEnabled"));
                            }
                            if (jSONObject4.has("timeoutMs")) {
                                npzhgVar.f90953irjuc.irjuc("event_batching_timeout_ms", jSONObject4.getLong("timeoutMs"));
                            }
                            if (jSONObject4.has("delayMs")) {
                                npzhgVar.f90953irjuc.irjuc("event_batching_delay_ms", jSONObject4.getLong("delayMs"));
                            }
                            if (jSONObject4.has("batchSize")) {
                                npzhgVar.f90953irjuc.irjuc("event_batching_batch_size", jSONObject4.getLong("batchSize"));
                            }
                        }
                        if (jSONObject2.has("validForMs")) {
                            npzhgVar.f90953irjuc.irjuc("sdk_config_valid_for_ms", jSONObject2.getLong("validForMs"));
                            npzhgVar.f90953irjuc.irjuc("sdk_config_valid_till_ms", jSONObject2.getLong("validForMs") + System.currentTimeMillis());
                        }
                    }
                } catch (Exception e2) {
                    HashMap map = new HashMap();
                    map.put("error", e2.getLocalizedMessage());
                    krrvc.cqqlq cqqlqVar = (krrvc.cqqlq) PhonePe.getObjectFactory().irjuc(krrvc.cqqlq.class);
                    rmqfk.qwsnv qwsnvVarIrjuc = cqqlqVar.irjuc("SDK_SYNC_CONFIG_STORE_FAILED");
                    for (Map.Entry entry : map.entrySet()) {
                        qwsnvVarIrjuc.irjuc((String) entry.getKey(), entry.getValue());
                    }
                    cqqlqVar.cqqlq(qwsnvVarIrjuc);
                    rcibs.irjuc("IntentSDKConfig", e2.getMessage(), e2);
                }
            }
        }
    }

    @Override // qwsnv.qwsnv
    public final void irjuc(@NotNull String str, int i2) {
        str.getClass();
        rmqfk.npzhg npzhgVar = this.f90908cqqlq;
        npzhgVar.f90953irjuc.irjuc("sdk_config_valid_till_ms", System.currentTimeMillis() + npzhgVar.f90953irjuc.irjuc().getLong("sdk_config_valid_for_ms", 0L));
        rcibs.irjuc("checkAvailability", Intrinsics.i(str, "onFailure "));
        Pair pair = new Pair("responseCode", Integer.valueOf(i2));
        Pair pair2 = new Pair("error", str);
        Pair pair3 = new Pair("currentTime", new Date(System.currentTimeMillis()));
        Pair pair4 = new Pair("expiresAt", new Date(this.f90908cqqlq.f90953irjuc.irjuc().getLong("sdk_config_valid_till_ms", 0L)));
        rmqfk.npzhg npzhgVar2 = this.f90908cqqlq;
        HashMap mapE = p0.e(pair, pair2, pair3, pair4, new Pair("lastUpdateTime", new Date(npzhgVar2.f90953irjuc.irjuc().getLong("sdk_config_valid_till_ms", 0L) - npzhgVar2.f90953irjuc.irjuc().getLong("sdk_config_valid_for_ms", 0L))));
        krrvc.cqqlq cqqlqVar = (krrvc.cqqlq) PhonePe.getObjectFactory().irjuc(krrvc.cqqlq.class);
        rmqfk.qwsnv qwsnvVarIrjuc = cqqlqVar.irjuc("SDK_SYNC_CONFIG_FAILED");
        for (Map.Entry entry : mapE.entrySet()) {
            qwsnvVarIrjuc.irjuc((String) entry.getKey(), entry.getValue());
        }
        cqqlqVar.cqqlq(qwsnvVarIrjuc);
    }
}
