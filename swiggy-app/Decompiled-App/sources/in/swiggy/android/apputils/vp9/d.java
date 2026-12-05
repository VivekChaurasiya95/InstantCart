package in.swiggy.android.apputils.vp9;

import in.swiggy.android.analytics.newrelic.h;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f30425a = s.a(new h(3));

    public static final c a(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        try {
            r rVar = f30425a;
            String value = iFeatureFlags.getValue("min_resolution_for_vp9_v2");
            if (value == null) {
                value = "{\"width\":1800,\"height\":3200,\"enable_vp9_for_all_users_in_xp\":true,\"enable_decoder_checking\":true,\"enable_fallback_to_mp4\":true}";
            }
            rVar.getClass();
            return (c) rVar.b(value, c.Companion.serializer());
        } catch (Exception unused) {
            return new c();
        }
    }
}
