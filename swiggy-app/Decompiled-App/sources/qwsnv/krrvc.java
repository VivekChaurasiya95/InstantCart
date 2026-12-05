package qwsnv;

import com.phonepe.intent.sdk.api.PhonePe;
import com.phonepe.intent.sdk.api.PhonePeInitException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import krrvc.rcibs;
import rmqfk.uauho;

/* JADX INFO: loaded from: classes8.dex */
public final class krrvc {
    public static final void irjuc() {
        uauho uauhoVar;
        jmjou.jmjou objectFactory = PhonePe.getObjectFactory();
        jmjou.rmqfk rmqfkVarIrjuc = objectFactory.irjuc((Class<jmjou.rmqfk>) rmqfk.npzhg.class);
        rmqfkVarIrjuc.getClass();
        rmqfk.npzhg npzhgVar = (rmqfk.npzhg) rmqfkVarIrjuc;
        npzhgVar.getClass();
        if (System.currentTimeMillis() > npzhgVar.f90953irjuc.irjuc().getLong("sdk_config_valid_till_ms", 0L)) {
            rcibs.irjuc("checkAvailability", "Starting syncSDKConfig call");
            irjuc irjucVar = (irjuc) objectFactory.irjuc(irjuc.class);
            wlgrx.zihjx zihjxVar = null;
            try {
                uauhoVar = (uauho) PhonePe.getObjectFactory().irjuc(uauho.class);
            } catch (PhonePeInitException unused) {
                uauhoVar = null;
            }
            try {
                zihjxVar = (wlgrx.zihjx) PhonePe.getObjectFactory().irjuc(wlgrx.zihjx.class);
            } catch (PhonePeInitException unused2) {
            }
            irjucVar.irjuc(uauhoVar, zihjxVar, new npzhg(objectFactory, npzhgVar));
            return;
        }
        rcibs.irjuc(PhonePe.TAG, "SDK Config refresh not required");
        HashMap mapE = p0.e(new Pair("currentTime", new Date(System.currentTimeMillis())), new Pair("expiresAt", new Date(npzhgVar.f90953irjuc.irjuc().getLong("sdk_config_valid_till_ms", 0L))), new Pair("lastUpdateTime", new Date(npzhgVar.f90953irjuc.irjuc().getLong("sdk_config_valid_till_ms", 0L) - npzhgVar.f90953irjuc.irjuc().getLong("sdk_config_valid_for_ms", 0L))));
        krrvc.cqqlq cqqlqVar = (krrvc.cqqlq) PhonePe.getObjectFactory().irjuc(krrvc.cqqlq.class);
        rmqfk.qwsnv qwsnvVarIrjuc = cqqlqVar.irjuc("SDK_SYNC_CONFIG_NOT_REQUIRED");
        for (Map.Entry entry : mapE.entrySet()) {
            qwsnvVarIrjuc.irjuc((String) entry.getKey(), entry.getValue());
        }
        cqqlqVar.cqqlq(qwsnvVarIrjuc);
    }
}
