package krrvc;

import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public final class irjuc implements qwsnv.qwsnv {

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public final /* synthetic */ cqqlq f88730cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public final /* synthetic */ String f88731irjuc;

    public irjuc(cqqlq cqqlqVar, String str) {
        this.f88730cqqlq = cqqlqVar;
        this.f88731irjuc = str;
    }

    @Override // qwsnv.qwsnv
    public final void cqqlq(String str) {
        jmjou.jmjou jmjouVar = this.f88730cqqlq.f88720irjuc;
        String str2 = this.f88731irjuc;
        jmjouVar.getClass();
        rcibs.jmjou("AnalyticsManager", String.format("events!!! ingestion succeeded. count = {%d}, payload = {%s}", Integer.valueOf(jmjou.jmjou.cqqlq(str2).length()), this.f88731irjuc));
    }

    @Override // qwsnv.qwsnv
    public final void irjuc(String str, int i2) {
        jmjou.jmjou jmjouVar = this.f88730cqqlq.f88720irjuc;
        String str2 = this.f88731irjuc;
        jmjouVar.getClass();
        rcibs.cqqlq("AnalyticsManager", String.format("Failed to inject events!!!, count = {%d},responseCode = {%d}, response = {%s} for payload = {%s}", Integer.valueOf(jmjou.jmjou.cqqlq(str2).length()), Integer.valueOf(i2), str, this.f88731irjuc));
        cqqlq cqqlqVar = this.f88730cqqlq;
        jmjou.jmjou jmjouVar2 = cqqlqVar.f88720irjuc;
        String str3 = this.f88731irjuc;
        jmjouVar2.getClass();
        JSONArray jSONArrayCqqlq = jmjou.jmjou.cqqlq(str3);
        for (int i3 = 0; i3 < jSONArrayCqqlq.length(); i3++) {
            try {
                cqqlqVar.irjuc(rmqfk.qwsnv.irjuc(cqqlqVar.f88720irjuc, jSONArrayCqqlq.get(i3).toString()));
            } catch (JSONException unused) {
            }
        }
    }
}
