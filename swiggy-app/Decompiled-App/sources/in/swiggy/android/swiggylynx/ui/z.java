package in.swiggy.android.swiggylynx.ui;

import java.util.HashMap;
import java.util.Map;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes7.dex */
public final class z {
    public static HashMap a(Map map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                z zVar = SwiggyLynxWebView.Companion;
                String str = (String) entry.getKey();
                zVar.getClass();
                String strReplace = new Regex("([\\n\\r])").replace(str, "");
                if (entry.getValue() != null) {
                    map2.put(strReplace, new Regex("([\\n\\r])").replace((String) entry.getValue(), ""));
                }
            }
        }
        return map2;
    }
}
