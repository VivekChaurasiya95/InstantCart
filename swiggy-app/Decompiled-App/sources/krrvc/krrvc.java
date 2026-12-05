package krrvc;

import android.os.Handler;
import android.os.SystemClock;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.phonepe.intent.sdk.api.PhonePe;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public final class krrvc implements Runnable {

    /* JADX INFO: renamed from: chmha, reason: collision with root package name */
    public final /* synthetic */ Long f88737chmha;

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public final /* synthetic */ Long f88738cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public final /* synthetic */ long f88739irjuc;

    /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
    public final /* synthetic */ Handler f88740jmjou;

    /* JADX INFO: renamed from: rmqfk, reason: collision with root package name */
    public final /* synthetic */ Long f88741rmqfk;

    public krrvc(long j2, Long l2, Long l3, Handler handler, Long l4) {
        this.f88739irjuc = j2;
        this.f88738cqqlq = l2;
        this.f88737chmha = l3;
        this.f88740jmjou = handler;
        this.f88741rmqfk = l4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j2 = this.f88739irjuc;
        Long l2 = this.f88738cqqlq;
        l2.getClass();
        long jLongValue = l2.longValue();
        Long l3 = this.f88737chmha;
        l3.getClass();
        long jLongValue2 = l3.longValue();
        Handler handler = this.f88740jmjou;
        Long l4 = this.f88741rmqfk;
        l4.getClass();
        long jLongValue3 = l4.longValue();
        if (SystemClock.elapsedRealtime() - j2 > jLongValue) {
            rcibs.irjuc("events", "timedout");
            handler.removeCallbacks(this);
            return;
        }
        cqqlq cqqlqVar = (cqqlq) PhonePe.getObjectFactory().irjuc(cqqlq.class);
        String string = cqqlqVar.f88721jmjou.irjuc().getString("1bca992e", null);
        if (string == null) {
            rcibs.chmha("AnalyticsManager", "event database is empty");
        } else {
            cqqlqVar.f88721jmjou.irjuc().edit().clear().commit();
            String[] strArrSplit = string.split("@%#");
            rcibs.irjuc("events", String.format("persisted {%d} events in previous sessions are fetched", Integer.valueOf(strArrSplit.length)));
            cqqlqVar.f88720irjuc.getClass();
            JSONArray jSONArray = new JSONArray();
            int i2 = 0;
            if (strArrSplit.length >= jLongValue2) {
                int length = strArrSplit.length;
                while (i2 < length) {
                    rmqfk.qwsnv qwsnvVarIrjuc = rmqfk.qwsnv.irjuc(cqqlqVar.f88720irjuc, strArrSplit[i2]);
                    if (qwsnvVarIrjuc == null || jSONArray.length() >= jLongValue2) {
                        cqqlqVar.irjuc(qwsnvVarIrjuc);
                    } else {
                        jSONArray.put(qwsnvVarIrjuc.toJsonObject());
                    }
                    i2++;
                }
            } else if (strArrSplit.length > 0) {
                int length2 = strArrSplit.length;
                while (i2 < length2) {
                    rmqfk.qwsnv qwsnvVarIrjuc2 = rmqfk.qwsnv.irjuc(cqqlqVar.f88720irjuc, strArrSplit[i2]);
                    if (qwsnvVarIrjuc2 != null) {
                        jSONArray.put(qwsnvVarIrjuc2.toJsonObject());
                    }
                    i2++;
                }
            }
            if (jSONArray.length() > 0) {
                String string2 = JSONArrayInstrumentation.toString(jSONArray);
                cqqlqVar.irjuc(string2, new irjuc(cqqlqVar, string2));
            }
        }
        handler.postDelayed(this, jLongValue3);
    }
}
