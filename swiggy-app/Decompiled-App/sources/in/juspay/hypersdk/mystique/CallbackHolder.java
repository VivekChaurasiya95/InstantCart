package in.juspay.hypersdk.mystique;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
class CallbackHolder {
    private static final String ON_ANIMATION_END = "onAnimationEnd";
    private static final String ON_ANIMATION_START = "onAnimationStart";
    private static final String ON_ANIMATION_UPDATE = "onAnimationUpdate";
    private String onEnd;
    private String onStart;
    private String onUpdate;

    private String getString(JSONObject jSONObject, String str, String str2) {
        try {
            return jSONObject.getString(str);
        } catch (JSONException unused) {
            return str2;
        }
    }

    public String getOnEnd() {
        return this.onEnd;
    }

    public String getOnStart() {
        return this.onStart;
    }

    public String getOnUpdate() {
        return this.onUpdate;
    }

    public void updateCallbacks(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.onEnd = getString(jSONObject, ON_ANIMATION_END, this.onEnd);
        this.onStart = getString(jSONObject, ON_ANIMATION_START, this.onStart);
        this.onUpdate = getString(jSONObject, ON_ANIMATION_UPDATE, this.onUpdate);
    }
}
