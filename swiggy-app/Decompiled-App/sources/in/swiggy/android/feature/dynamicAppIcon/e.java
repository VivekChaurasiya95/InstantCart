package in.swiggy.android.feature.dynamicAppIcon;

import in.swiggy.android.commons.utils.w;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e {
    public static boolean a(Map map) {
        return Intrinsics.e(map.get("push_type"), "app_icon_change");
    }

    public static void b(Map map, d dVar) {
        dVar.getClass();
        w.e("AppIconPushHandler", "Received app icon change push notification");
        if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) dVar.f48628d.get())).a())) {
            u1 u1Var = dVar.f48634j;
            if (u1Var != null) {
                u1Var.e(null);
            }
            dVar.f48634j = n.w(dVar.f48630f, null, null, new AppIconController$handlePushTriggeredIconChange$1(dVar, map, null), 3);
        }
    }
}
