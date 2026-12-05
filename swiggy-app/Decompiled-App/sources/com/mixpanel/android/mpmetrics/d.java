package com.mixpanel.android.mpmetrics;

import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d extends c {
    public final JSONObject b;

    public d(String str, JSONObject jSONObject) {
        super(str);
        if (jSONObject.length() > 0) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    jSONObject.get(next).toString();
                } catch (AssertionError e2) {
                    jSONObject.remove(next);
                    coil3.svg.internal.a.x("MixpanelAPI.Messages", "Removing people profile property from update (see https://github.com/mixpanel/mixpanel-android/issues/567)", e2);
                } catch (JSONException unused) {
                }
            }
        }
        this.b = jSONObject;
    }
}
