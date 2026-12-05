package org.jose4j.json.internal.json_simple;

import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public abstract class JSONObject extends HashMap implements Map, a, b {
    private static final long serialVersionUID = -503443796854799292L;

    public static void c(Map map, StringWriter stringWriter) {
        if (map == null) {
            stringWriter.write("null");
            return;
        }
        stringWriter.write(BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU);
        boolean z = true;
        for (Map.Entry entry : map.entrySet()) {
            if (z) {
                z = false;
            } else {
                stringWriter.write(44);
            }
            stringWriter.write(34);
            stringWriter.write(h.s(String.valueOf(entry.getKey())));
            stringWriter.write(34);
            stringWriter.write(58);
            h.M(entry.getValue(), stringWriter);
        }
        stringWriter.write(125);
    }
}
