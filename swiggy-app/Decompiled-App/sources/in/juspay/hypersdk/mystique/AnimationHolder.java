package in.juspay.hypersdk.mystique;

import android.view.View;
import in.juspay.hypersdk.core.DuiCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class AnimationHolder {
    private static final String NAME = "name";
    private final WeakHashMap<View, HashMap<String, InlineAnimation>> animatorHashMap = new WeakHashMap<>();
    private final WeakHashMap<View, CallbackHolder> callbackHashMap = new WeakHashMap<>();
    private final float density;
    private final DuiCallback duiCallback;

    public AnimationHolder(DuiCallback duiCallback, float f2) {
        this.density = f2;
        this.duiCallback = duiCallback;
    }

    private void assertView(Object obj) {
        if (!(obj instanceof View)) {
            throw new Error("Instance object is not a view");
        }
    }

    private ArrayList<String> getJSONKeys(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        ArrayList<String> arrayList = new ArrayList<>();
        while (itKeys.hasNext()) {
            arrayList.add(itKeys.next());
        }
        return arrayList;
    }

    private JSONObject getJSONObject(JSONArray jSONArray, int i2) {
        try {
            return jSONArray.getJSONObject(i2);
        } catch (JSONException unused) {
            return null;
        }
    }

    private String getString(JSONObject jSONObject, String str, String str2) {
        try {
            return jSONObject.getString(str);
        } catch (JSONException unused) {
            return str2;
        }
    }

    private void setupAnimation(View view, JSONArray jSONArray, Boolean bool) {
        InlineAnimation inlineAnimation;
        HashMap<String, InlineAnimation> map = this.animatorHashMap.get(view);
        if (map == null) {
            map = new HashMap<>();
            this.animatorHashMap.put(view, map);
        }
        HashMap map2 = new HashMap();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject = getJSONObject(jSONArray, i2);
            if (jSONObject != null) {
                String string = getString(jSONObject, "name", "");
                if (!map.containsKey(string) || (inlineAnimation = map.get(string)) == null) {
                    startNewAnimation(view, jSONObject, map, string);
                } else {
                    inlineAnimation.update(jSONObject, bool);
                }
                map2.put(string, Boolean.TRUE);
            }
        }
        for (String str : new ArrayList(map.keySet())) {
            if (!map2.containsKey(str)) {
                InlineAnimation inlineAnimation2 = map.get(str);
                if (inlineAnimation2 != null) {
                    inlineAnimation2.remove();
                }
                map.remove(str);
            }
        }
    }

    private void startNewAnimation(View view, JSONObject jSONObject, HashMap<String, InlineAnimation> map, String str) {
        InlineAnimation inlineAnimation = new InlineAnimation(jSONObject, view, this.duiCallback, this.density, this.callbackHashMap);
        inlineAnimation.start();
        map.put(str, inlineAnimation);
    }

    private Boolean toResetAnimation(JSONObject jSONObject) {
        if (!jSONObject.has("resetAnimation")) {
            return Boolean.FALSE;
        }
        try {
            return Boolean.valueOf(jSONObject.getBoolean("resetAnimation"));
        } catch (JSONException unused) {
            return Boolean.FALSE;
        }
    }

    private void updateViewCallbacks(View view, JSONObject jSONObject) {
        CallbackHolder callbackHolder = this.callbackHashMap.get(view);
        if (callbackHolder == null) {
            callbackHolder = new CallbackHolder();
        }
        callbackHolder.updateCallbacks(jSONObject);
        this.callbackHashMap.put(view, callbackHolder);
    }

    public void applyAnimation(Object obj, JSONArray jSONArray, JSONObject jSONObject) {
        if (obj instanceof View) {
            assertView(obj);
            View view = (View) obj;
            updateViewCallbacks(view, jSONObject);
            setupAnimation(view, jSONArray, toResetAnimation(jSONObject));
        }
    }
}
