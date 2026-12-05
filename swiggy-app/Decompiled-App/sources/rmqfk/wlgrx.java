package rmqfk;

import org.json.JSONArray;

/* JADX INFO: loaded from: classes8.dex */
public final class wlgrx extends rmqfk {
    @Override // rmqfk.rmqfk, rmqfk.irjuc, jmjou.rmqfk
    public final void init(jmjou.jmjou jmjouVar, jmjou.jmjou.chmha chmhaVar) {
        super.init(jmjouVar, chmhaVar);
        put("currentSdkTime", Long.valueOf(System.currentTimeMillis()));
        jmjouVar.getClass();
        put("events", new JSONArray());
    }
}
