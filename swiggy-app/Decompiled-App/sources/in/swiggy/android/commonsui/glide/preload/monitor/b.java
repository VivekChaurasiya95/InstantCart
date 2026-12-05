package in.swiggy.android.commonsui.glide.preload.monitor;

import in.swiggy.android.feature.featureFlags.v2.validation.c;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f32269a = new HashMap();
    public static c b;

    public static void a(String str) {
        String str2;
        str.getClass();
        HashMap map = f32269a;
        a aVar = (a) map.get(str);
        if (aVar != null) {
            if (aVar.b() == 0) {
                aVar.d(System.currentTimeMillis());
            }
            str2 = str;
        } else {
            str2 = str;
            aVar = new a(4, str2, System.currentTimeMillis(), 0L);
        }
        map.put(str2, aVar);
    }
}
