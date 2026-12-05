package rmqfk;

import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class qwsnv extends rmqfk {
    public static qwsnv irjuc(jmjou.jmjou jmjouVar, String str) {
        qwsnv qwsnvVar = (qwsnv) jmjouVar.irjuc(qwsnv.class);
        try {
            JSONObject jSONObject = new JSONObject(str);
            qwsnvVar.put(EntityTileTextContainer.EVENT_NAME, !jSONObject.isNull(EntityTileTextContainer.EVENT_NAME) ? jSONObject.getString(EntityTileTextContainer.EVENT_NAME) : null);
            JSONObject jSONObjectIrjuc = krrvc.auttf.irjuc(jSONObject, "data", false, false);
            if (jSONObjectIrjuc != null) {
                Iterator<String> itKeys = jSONObjectIrjuc.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (jSONObjectIrjuc.opt(next) != null) {
                        qwsnvVar.irjuc(next, jSONObjectIrjuc.opt(next));
                    }
                }
            }
            return qwsnvVar;
        } catch (JSONException e2) {
            krrvc.rcibs.irjuc("Event", "JSONException caught, message = {" + e2.getMessage() + "}", e2);
            return qwsnvVar;
        }
    }

    @Override // rmqfk.rmqfk, rmqfk.irjuc, jmjou.rmqfk
    public final void init(jmjou.jmjou jmjouVar, jmjou.jmjou.chmha chmhaVar) {
        super.init(jmjouVar, chmhaVar);
        jmjouVar.getClass();
        put("data", new JSONObject());
        put("eventTime", Long.valueOf(System.currentTimeMillis()));
        irjuc("intentSupported", String.valueOf(true));
    }

    public final <T> qwsnv irjuc(String str, T t) {
        irjuc.put((JSONObject) get("data"), getObjectFactory(), str, t);
        return this;
    }
}
