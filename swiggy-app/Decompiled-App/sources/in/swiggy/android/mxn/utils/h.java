package in.swiggy.android.mxn.utils;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mvvm.services.k;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f60108a;
    public final k b;

    public h(IFeatureFlags iFeatureFlags, k kVar) {
        iFeatureFlags.getClass();
        kVar.getClass();
        this.f60108a = iFeatureFlags;
        this.b = kVar;
    }

    public final boolean a() {
        JSONObject jSONObject;
        k kVar = this.b;
        int iH = (int) (kVar.h() / 1.073741824E9d);
        int iQ = kVar.q();
        String value = this.f60108a.getValue("mid_range_device_config_map");
        if (value == null) {
            value = "{\n    \"min_ram\": 2,\n    \"max_ram\": 7,\n    \"min_resolution\": 720,\n    \"max_resolution\": 1080\n}";
        }
        try {
            jSONObject = new JSONObject(value);
        } catch (Exception unused) {
            jSONObject = new JSONObject("{\n    \"min_ram\": 2,\n    \"max_ram\": 7,\n    \"min_resolution\": 720,\n    \"max_resolution\": 1080\n}");
        }
        return jSONObject.optInt("min_ram", 2) + 1 <= iH && iH <= jSONObject.optInt("max_ram", 7) && jSONObject.optInt("min_resolution", 720) + 1 <= iQ && iQ <= jSONObject.optInt("max_resolution", 1080);
    }
}
