package in.swiggy.android.commons.liteListing;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile h f31891a = new h(new f(), false);
    public static final kotlinx.coroutines.t b = new kotlinx.coroutines.t();

    public static f a(IFeatureFlags iFeatureFlags) {
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        String value = iFeatureFlags.getValue("lite_listing_behavior_config");
        Object objB = null;
        if (value != null && !StringsKt.T(value)) {
            try {
                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                rVar2.getClass();
                objB = rVar2.b(value, f.Companion.serializer());
            } catch (Throwable th) {
                w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
            }
        }
        f fVar = (f) objB;
        return fVar == null ? new f() : fVar;
    }

    public static boolean b() {
        h hVar = f31891a;
        return hVar.b && hVar.f31892a.b.f31885a;
    }

    public static boolean c() {
        h hVar = f31891a;
        return hVar.b && hVar.f31892a.f31888c.f31896a;
    }
}
