package in.swiggy.matchhours.utils;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.viewmodels.l;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f85316a = new g();

    public static boolean a(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        if (l.b == null) {
            String value = iFeatureFlags.getValue("android_ipl_2025_config");
            try {
                kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                if (value == null) {
                    value = "";
                }
                aVar.getClass();
                l.b = (f) aVar.b(value, f.Companion.serializer());
            } catch (Exception unused) {
                l.b = null;
            }
        }
        f fVar = l.b;
        if (fVar != null) {
            return fVar.f85312e;
        }
        return false;
    }
}
