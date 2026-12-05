package in.swiggy.android.commonsui.utils;

import android.os.Build;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Lazy;
import kotlin.LazyKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f32682a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f32683c;

    public w(IFeatureFlags iFeatureFlags, in.swiggy.android.mvvm.services.k kVar) {
        iFeatureFlags.getClass();
        kVar.getClass();
        this.f32682a = iFeatureFlags;
        this.b = kVar;
        this.f32683c = LazyKt.lazy(new in.swiggy.android.accounts.components.ui.header.c(this, 26));
    }

    public final boolean a() {
        return b() && com.facebook.appevents.j.O(this.f32682a.getValue("android_enable_lower_end_lottie_handling"), false);
    }

    public final boolean b() {
        JSONObject jSONObject;
        double dLongValue = ((Number) this.f32683c.getF87262a()).longValue() / 1.073741824E9d;
        int i2 = Build.VERSION.SDK_INT;
        try {
            jSONObject = new JSONObject(this.f32682a.getValue("low_range_device_config_map"));
        } catch (Exception unused) {
            jSONObject = new JSONObject("{\"max_ram\":2.0,\"max_android_sdk_version\":27}");
        }
        return i2 <= jSONObject.optInt("max_android_sdk_version") || dLongValue <= jSONObject.optDouble("max_ram");
    }
}
